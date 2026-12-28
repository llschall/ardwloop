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
package org.llschall.ardwloop.structure.model

import java.util.concurrent.atomic.AtomicInteger

class MonitorSample {

    @JvmField
    val loopMs: Long

    @JvmField
    val readMs: Long

    @JvmField
    val writeMs: Long

    @JvmField
    val id = nextId.incrementAndGet()

    constructor() {
        loopMs = -1
        readMs = -1
        writeMs = -1
    }

    constructor(loopMs: Long, readMs: Long, writeMs: Long) {
        this.loopMs = loopMs
        this.readMs = readMs
        this.writeMs = writeMs
    }

    companion object {
        val nextId: AtomicInteger = AtomicInteger()
    }
}
