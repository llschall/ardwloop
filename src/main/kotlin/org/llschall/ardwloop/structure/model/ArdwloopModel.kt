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

import org.llschall.ardwloop.motor.ProgramContainer
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference

class ArdwloopModel(program: ProgramContainer?) {
    @JvmField
    val monitorMdl: MonitorModel = MonitorModel()

    @JvmField
    val serialMdl: SerialModel = SerialModel()

    @JvmField
    val reboot: AtomicBoolean = AtomicBoolean(false)

    @JvmField
    val clock: AtomicInteger = AtomicInteger()

    @JvmField
    val loop: AtomicInteger = AtomicInteger()

    @JvmField
    val program: AtomicReference<ProgramContainer> = AtomicReference()

    @JvmField
    val eventQueue: AtomicReference<EventQueue> = AtomicReference()

    init {
        eventQueue.set(EventQueue())
        program?.let { this.program.set(it) }
    }
}
