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

public class Serial1Test {
    @BeforeEach
    void setup() {/* do nothing */ }

    @AfterEach
    void close() {
        BackEntry.close();
    }

    @Test
    void setupTest() {

        MsgEntry back = new MsgEntry('T', 21, 5, 7, 0);
        BackEntry.setup(back);

        NativeEntry entry = new NativeEntry();
        entry.setup(IArdwConfig.BAUD_4800);
        Assertions.assertEquals('T', entry.prg());
        Assertions.assertEquals(5, entry.rc());
        Assertions.assertEquals(7, entry.sc());
    }

    @Test
    void setupTest2() {

        MsgEntry back = new MsgEntry('T', 26, 3, 2, 7, 217, 19);
        BackEntry.setup(back);

        NativeEntry entry = new NativeEntry();
        entry.setup(IArdwConfig.BAUD_4800);
        Assertions.assertEquals('T', entry.prg());
        Assertions.assertEquals(3, entry.rc());
        Assertions.assertEquals(2, entry.sc());
        Assertions.assertEquals(7, entry.arrc());
        Assertions.assertEquals(217, entry.delayRead());
        Assertions.assertEquals(19, entry.delayPost());
    }

    @Test
    void setupTest3() {

        MsgEntry back = new MsgEntry('T', 26, 3, 2, 56, 217, 19);
        BackEntry.setup(back);

        NativeEntry entry = new NativeEntry();
        entry.setup(IArdwConfig.BAUD_4800);
        Assertions.assertEquals('T', entry.prg());
        Assertions.assertEquals(3, entry.rc());
        Assertions.assertEquals(2, entry.sc());
        Assertions.assertEquals(56, entry.arrc());
        Assertions.assertEquals(217, entry.delayRead());
        Assertions.assertEquals(19, entry.delayPost());
    }
}
