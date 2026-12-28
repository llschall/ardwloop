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
package org.llschall.ardwloop.serial.bus;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.llschall.ardwloop.JTestProgram;
import org.llschall.ardwloop.SkipNext;
import org.llschall.ardwloop.jni.BackEntry;
import org.llschall.ardwloop.jni.NativeEntry;
import org.llschall.ardwloop.motor.ProgramContainer;
import org.llschall.ardwloop.serial.Bus;
import org.llschall.ardwloop.serial.DefaultPortSelector;
import org.llschall.ardwloop.serial.Serial;
import org.llschall.ardwloop.serial.SerialLongReadException;
import org.llschall.ardwloop.serial.SerialWriteException;
import org.llschall.ardwloop.serial.SerialWrongReadException;
import org.llschall.ardwloop.serial.misc.FakeProvider;
import org.llschall.ardwloop.serial.misc.IArduino;
import org.llschall.ardwloop.serial.port.GotJException;
import org.llschall.ardwloop.structure.StructureTimer;
import org.llschall.ardwloop.structure.data.ProgramCfg;
import org.llschall.ardwloop.structure.data.SerialWrap;
import org.llschall.ardwloop.structure.model.ArdwloopModel;
import org.llschall.ardwloop.structure.utils.Logger;
import org.llschall.ardwloop.value.SerialData;

import static org.llschall.ardwloop.serial.Serial.T;

public class Bus1Test extends AbstractBusTest {

    @BeforeEach
    void setUp() {
        StructureTimer.FAKE = true;
        BackEntry.setup(new BusEntry(this));
    }

    @AfterEach
    void close() {
        Logger.msg("*** Closing ***");
        BackEntry.close();
        Logger.msg("*** Closed ***");
    }

    @ParameterizedTest
    @ValueSource(ints = {1})
    void testConnect() {

        // Arduino <<>> Computer

        ProgramCfg cfg = new ProgramCfg('T', 0, 1, 999);

        ArdwloopModel model = new ArdwloopModel(
                new ProgramContainer(new JTestProgram()));
        model.serialMdl.program.set(cfg);

        IArduino arduino = new Arduino(this);

        FakeProvider provider = new FakeProvider(arduino);
        Bus bus = new Bus(model, provider);

        Assertions.assertEquals("N/A", model.serialMdl.status.get());

        Thread computerThd = new Thread(() -> {
            Logger.msg("Loop 1");
            try {
                bus.reset(cfg, new DefaultPortSelector());
                bus.connect();

                SerialWrap s = bus.readS();
                Assertions.assertEquals(0, s.chk);
                bus.writeR(new SerialWrap(0, new SerialData(7, 7, 7, 7, 7)));
                s = bus.readS();
                Assertions.assertEquals(1, s.chk);
                bus.writeR(new SerialWrap(0, new SerialData(1, 5, 78, -7, 11)));
            } catch (SerialLongReadException | SerialWrongReadException |
                     GotJException | SerialWriteException e) {
                throw new RuntimeException(e);
            }

        }, "= Computer =");

        NativeEntry entry = new NativeEntry();
        entry.init();

        Thread arduinoThd = new Thread(() -> {
            Logger.msg("Loop 1");
            entry.loop();
            Logger.msg("Loop 2");
            entry.loop();
            Logger.msg("Finished");
        }, ARDUINO_THD);

        arduinoThd.start();
        computerThd.start();

        // >> S >>
        Assertions.assertEquals(Serial.S + "000" + T, cableA2C.check(5), dumpThd());
        cableA2C.releaseAll();
        if (SkipNext.get().skip()) return;

        // << R <<
        delayMs(99);
        Assertions.assertEquals(Serial.R_ + "av7+aw7+ax7+ay7+az7+" + T, cableC2A.check());
        cableC2A.releaseAll();

        // >> S >>
        delayMs(99);
        Assertions.assertEquals(Serial.S + "001" + T, cableA2C.check());
        cableA2C.releaseAll();

        // << R <<
        delayMs(99);
        Assertions.assertEquals(Serial.R + "av1+aw5+ax78+ay7-az11+" + T, cableC2A.check());
        cableC2A.releaseAll();

        delayMs(999);

        dump();
        Logger.msg("*** Finished ***");
    }

}

