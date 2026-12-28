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

import org.llschall.ardwloop.structure.data.SerialWrap;
import org.llschall.ardwloop.value.SerialData;

import static org.llschall.ardwloop.structure.utils.Logger.msg;

/**
 * {@link IArdwProgram} should be implemented to create the Java program that communicates
 * with the Arduino program loaded on the Arduino board.
 * <p>
 * See <a href="https://llschall.github.io/ardwloop">ardwloop pages</a>
 */
public interface IArdwProgram {

    /**
     * The size of the received and sent messages.
     */
    int SC_RC = 9;

    /**
     * setup() is called by the Ardwloop framework on startup, in the same way the setup() function
     * of the C program running in the Arduino board.
     *
     * @param s The {@link SerialData} sent from the Arduino setup() call
     * @return The {@link SerialData} that the Arduino board will receive in its first loop()
     */
    SerialData ardwSetup(SerialData s);

    /**
     * loop() is called by the Ardwloop framework in the same cyclic way as the loop() function
     * of the C program running in the Arduino board.
     *
     * @param s The {@link SerialData} received by the Arduino board
     * @return The {@link SerialData} that will be sent to the Arduino board
     */
    SerialData ardwLoop(SerialData s);

    /**
     * post() is called by the Ardwloop framework each time the Arduino board sent a post {@link SerialWrap}
     *
     * @param p The received post {@link SerialWrap}
     */
    default void ardwPost(SerialData p) {
        msg("post ignored");
    }

    /**
     * To be notified of status changes of the Ardwloop connection.
     *
     * @param status The new {@link ArdwloopStatus}
     */
    default void fireStatusChanged(ArdwloopStatus status) {
        msg("Status changed: " + status);
    }

    /**
     * The program id enables to upload a program wrapping several ones on the Arduino board.
     *
     * @return An identifier that can reference the program to be run by the Arduino board,
     */
    default char getProgramId() {
        return 'a';
    }

    /**
     * To be adapted to the Arduino project requirements.
     *
     * @return The size of the data array exchanged with the Arduino board
     */
    default int getArraySize() {
        return 0;
    }

    /**
     * To be adapted to the Arduino project requirements.
     *
     * @return The polling delay of the Arduino board when it checks if the Java program sent a {@link SerialWrap}
     */
    default int getReadDelayMs() {
        return 99;
    }

    /**
     * To be adapted to the Arduino project requirements.
     *
     * @return The delay the Arduino board will wait before sending a post {@link SerialWrap}
     */
    default int getPostDelayMs() {
        return 9999;
    }

}
