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
package org.llschall.ardwloop.motor

import org.llschall.ardwloop.serial.IArdwPortSelector
import org.llschall.ardwloop.serial.port.ISerialProvider
import org.llschall.ardwloop.structure.StructureShutdownException
import org.llschall.ardwloop.structure.StructureThread
import org.llschall.ardwloop.structure.StructureTimer.Companion.get
import org.llschall.ardwloop.structure.model.ArdwloopModel
import org.llschall.ardwloop.structure.model.Event
import org.llschall.ardwloop.structure.model.EventQueue
import org.llschall.ardwloop.structure.utils.Logger

class Clock(
    private val provider: ISerialProvider,
    private val loops: MutableList<AbstractLoop>,
    val model: ArdwloopModel,
    private val selector: IArdwPortSelector,
) {
    private val events: EventQueue = model.eventQueue.get()

    fun start() {
        Runtime.getRuntime().addShutdownHook(
            StructureThread({ this.stop() }, "SHUTDOWN")
        )
        StructureThread({
            try {
                this.launch()
            } catch (_: StructureShutdownException) {
                Logger.msg("Shut down internally requested.")
            }
        }, "CLOCK").start()
    }

    private fun stop() {
        get().stop()
        get().sleep(2000)
    }

    private fun launch() {

        val motor = Motor(model, provider, selector)

        loops.add(motor)

        for (loop in loops) {
            loop.launch()
        }

        while (!get().interrupted()) {
            for (loop in loops) {
                loop.push()
            }
            model.clock.incrementAndGet()
            get().delayMs(10)

            val next = events.next()
            if (next == Event.REBOOT_CARD) {
                reboot()
            }
        }
    }

    private fun reboot() {
        model.reboot.set(true)
    }
}
