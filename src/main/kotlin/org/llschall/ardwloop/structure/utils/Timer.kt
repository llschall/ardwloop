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

class Timer {
    var start: Long = System.nanoTime()

    private var last: Long = start

    fun restart() {
        start = System.nanoTime()
        last = start
    }

    val us: Long
        get() {
            val now = System.nanoTime()
            var duration = now - start
            duration /= 1000
            return duration
        }

    val ms: Long
        get() {
            var duration = us
            duration /= 1000
            return duration
        }

    fun checkMs(): Long {
        val now = System.nanoTime()
        val delta = now - last
        last = now
        return delta / 1000000
    }

    fun smallerThanMs(ms: Long): Boolean {
        return this.ms < ms
    }

    fun greaterThanMs(ms: Long): Boolean {
        return !smallerThanMs(ms)
    }
}
