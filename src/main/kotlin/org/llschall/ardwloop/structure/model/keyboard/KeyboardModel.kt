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
package org.llschall.ardwloop.structure.model.keyboard

import java.util.*
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.collections.set

class KeyboardModel {
    @JvmField
    val focused: AtomicBoolean = AtomicBoolean(false)

    @JvmField
    val events: ArrayBlockingQueue<Event> = ArrayBlockingQueue(10000)

    @JvmField
    val map: MutableMap<Keys, AtomicBoolean> = EnumMap(Keys::class.java)

    init {
        for (key in Keys.entries) {
            map[key] = AtomicBoolean(false)
        }
    }

    fun isPressed(key: Keys): Boolean {
        return map[key]!!.get()
    }
}
