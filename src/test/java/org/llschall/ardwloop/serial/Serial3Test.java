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
package org.llschall.ardwloop.serial;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.llschall.ardwloop.IArdwConfig;
import org.llschall.ardwloop.jni.BackEntry;
import org.llschall.ardwloop.jni.NativeEntry;

import static org.llschall.ardwloop.serial.Serial.P;
import static org.llschall.ardwloop.serial.Serial.P_;
import static org.llschall.ardwloop.serial.Serial.R;
import static org.llschall.ardwloop.serial.Serial.S;
import static org.llschall.ardwloop.serial.Serial.T;

public class Serial3Test {
    @BeforeEach
    void setup() {/* do nothing */ }

    @AfterEach
    void close() {
        BackEntry.close();
    }

    @Test
    void test11() {

        MsgEntry back = new MsgEntry('J', 77, 1, 1, 0);
        BackEntry.setup(back);

        NativeEntry entry = new NativeEntry();
        entry.setup(IArdwConfig.BAUD_300);
        Assertions.assertEquals('J', entry.prg());
        Assertions.assertEquals(1, entry.sc());
        Assertions.assertEquals(1, entry.rc());
        entry.loop();

        entry.importS("", 0, 'a', 0, 0, 54, 0, 0);
        back.addMsg(S + "001ax54+" + T, R + "av67+aw+ax+ay+az68+" + T);
        entry.loop();
        Assertions.assertEquals(67, entry.exportR('a', 'v'));
        Assertions.assertEquals(68, entry.exportR('a', 'z'));

        back.addMsg(S + "002" + T, "");
        back.addMsg(P + "000" + T, R + Msg.EMPTY_A + T);
        entry.importS("", 0, 'a', 0, 0, 0, 0, 0);
        entry.loop();
        Assertions.assertEquals(0, entry.exportR('a', 'v'));
        Assertions.assertEquals(0, entry.exportR('a', 'z'));

        entry.importS("", 0, 'a', 0, 0, 57, 0, 0);
        back.addMsg(S + "003ax57+" + T, R + "av+aw+ax+ay+az62+" + T);
        entry.loop();
        Assertions.assertEquals(62, entry.exportR('a', 'z'));

        back.addMsg(S + "004" + T, "");

        for (int i = 1; i < 10; i++) {
            back.addMsg(P + "00" + i + T, "");
        }
        for (int i = 10; i < 100; i++) {
            back.addMsg(P + "0" + i + T, "");
        }
        for (int i = 100; i < 1000; i++) {
            back.addMsg(P_ + i + T, "");
        }
        back.addMsg(P + "000" + T, "");
        back.addMsg(P + "001" + T, "");
        back.addMsg(P + "002" + T, R + Msg.EMPTY_A + T);

        entry.importS("", 0, 'a', 0, 0, 0, 0, 0);
        entry.loop();
        Assertions.assertEquals(0, entry.exportR('a', 'v'));
        Assertions.assertEquals(0, entry.exportR('a', 'z'));
    }

    @Test
    void test1000() {

        MsgEntry back = new MsgEntry('J', 52, 1, 1, 0);
        BackEntry.setup(back);

        NativeEntry entry = new NativeEntry();
        entry.setup(IArdwConfig.BAUD_300);
        Assertions.assertEquals('J', entry.prg());
        Assertions.assertEquals(1, entry.sc());
        Assertions.assertEquals(1, entry.rc());

        back.addMsg(S + "001" + T, "");

        for (int i = 0; i < 10; i++) {
            back.addMsg(P + "00" + i + T, "");
        }
        for (int i = 10; i < 100; i++) {
            back.addMsg(P + "0" + i + T, "");
        }
        for (int i = 100; i < 998; i++) {
            back.addMsg(P_ + i + T, "");
        }
        back.addMsg(P + "998" + T, "");
        back.addMsg(P + "999" + T, "");
        back.addMsg(P + "000" + T, "");
        back.addMsg(P + "001" + T, "");
        back.addMsg(P + "002" + T, R + Msg.EMPTY_A + T);

        entry.importS("", 0, 'a', 0, 0, 0, 0, 0);
        entry.loop();
        Assertions.assertEquals(0, entry.exportR('a', 'v'));
        Assertions.assertEquals(0, entry.exportR('a', 'z'));

    }
}
