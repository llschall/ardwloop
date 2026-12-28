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
package org.llschall.ardwloop.structure.utils

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LoggerDateTest {

    @Test
    fun testFormat2() {
        val date = LoggerDate()
        assertEquals("00", date.addZero(2, 0))
        assertEquals("02", date.addZero(2, 2))
        assertEquals("10", date.addZero(2, 10))
        assertEquals("11", date.addZero(2, 11))
    }

    @Test
    fun testFormat3() {
        val date = LoggerDate()
        assertEquals("000", date.addZero(3, 0))
        assertEquals("002", date.addZero(3, 2))
        assertEquals("010", date.addZero(3, 10))
        assertEquals("011", date.addZero(3, 11))
        assertEquals("100", date.addZero(3, 100))
        assertEquals("123", date.addZero(3, 123))
    }
}