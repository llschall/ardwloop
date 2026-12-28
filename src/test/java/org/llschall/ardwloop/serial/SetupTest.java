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

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.llschall.ardwloop.jni.NativeEntry;

import java.util.ArrayList;
import java.util.SequencedCollection;

public class SetupTest {

    @Test
    public void testJava() {
        // SequencedCollection require at least Java 21
        SequencedCollection<String> collection = new ArrayList<>();
        collection.addFirst("test");
        Assertions.assertEquals("test", collection.getFirst());
    }

    @Test
    public void testProperty() {
        String property = System.getProperty("test.setup");
        Assertions.assertEquals("Allschwil", property);
    }

    @Test
    public void testJni() {
        NativeEntry entry = new NativeEntry(true);
        int ping = entry.ping(2023);
        Assertions.assertEquals(2023, ping);
        int pong = entry.pong(2024);
        Assertions.assertEquals(2024, pong);
    }
}
