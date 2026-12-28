/*
 * Copyright 2024 Laurent Schall
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.llschall.ardwloop;

import kotlin.jvm.functions.Function1;
import org.llschall.ardwloop.motor.AbstractLoop;
import org.llschall.ardwloop.motor.ProgramContainer;
import org.llschall.ardwloop.serial.DefaultPortSelector;
import org.llschall.ardwloop.serial.IArdwPortSelector;
import org.llschall.ardwloop.serial.SerialProvider;
import org.llschall.ardwloop.serial.port.ISerialProvider;
import org.llschall.ardwloop.structure.model.ArdwloopModel;
import org.llschall.ardwloop.structure.model.SerialModel;
import org.llschall.ardwloop.structure.utils.Logger;

/**
 * The {@link ArdwloopStarter} starts the Java part of the Arduino program.
 * <p>
 * See <a href="https://llschall.github.io/ardwloop">ardwloop pages</a>
 */
@SuppressWarnings("unused")
public class ArdwloopStarter {

    /**
     * The version of the Ardwloop library
     */
    public static final String VERSION = "0.4.3";

    /**
     * An integer that might vary with the snapshot
     */
    public static final int VERSION_INT = 1001;

    private static final ArdwloopStarter INSTANCE = new ArdwloopStarter();
    ProgramContainer container;

    private IArdwPortSelector selector = new DefaultPortSelector();

    private int resetPin = -1;

    private boolean retryConnection = true;

    private ArdwloopStarter() {
        // Singleton pattern
    }

    /**
     * Access the singleton instance
     *
     * @return The {@link ArdwloopStarter} instance that can be used to start the Arduino program.
     */
    public static ArdwloopStarter get() {
        return INSTANCE;
    }


    /**
     * Sets the log level of the internal logger
     *
     * @param level The log level as defined in {@link Logger}
     */
    public void setLogLevel(int level) {
        Logger.setLevel(level);
    }

    /**
     * Sets a custom selector for the serial port
     *
     * @param selector The selector that would replace the default one
     */
    public void setSelector(IArdwPortSelector selector) {
        this.selector = selector;
    }

    /**
     * Required to enable board reset onl.
     *
     * @param resetPin The pin connected to the reset (RST) pin,
     *                 for instance with a 650 ohm resistor.
     */
    public void setResetPin(int resetPin) {
        this.resetPin = resetPin;
    }

    /**
     * Sets whether the connection should be retried until successful
     *
     * @param retryConnection true to retry connection until successful, false to try only once
     */
    public void setRetryConnection(boolean retryConnection) {
        this.retryConnection = retryConnection;
    }

    /**
     * Entry point of the Ardwloop API
     *
     * @param program The Arduino program to be started
     * @param baud    The baud value that should be the same as the one given on the Arduino side
     * @param loops   Some additional loops to be executed as well
     * @return The {@link ArdwloopModel} created by starting the program
     */
    public ArdwloopModel start(IArdwProgram program, int baud, AbstractLoop... loops) {
        return start(program, baud, ArdwloopStarter.get()::build, loops);
    }

    /**
     * An entry point for customized serial communication
     *
     * @param program The Arduino program to be started
     * @param baud    The baud value that should be the same as the one given on the Arduino side
     * @param builder A function that provides the serial communication material
     * @param loops   Some additional loops to be executed as well
     * @return The {@link ArdwloopModel} created by starting the program
     */
    public ArdwloopModel start(IArdwProgram program, int baud, Function1<SerialModel, ISerialProvider> builder, AbstractLoop... loops) {

        Logger.msg("Starting Ardwloop version " + VERSION);
        container = new ProgramContainer(program);
        for (AbstractLoop loop : loops) {
            container.addLoop(loop);
        }

        ISerialProvider provider = builder.invoke(container.model.serialMdl);
        container.start(provider, baud, resetPin, selector, retryConnection);
        return container.model;
    }

    private ISerialProvider build(SerialModel model) {
        return new SerialProvider();
    }

}
