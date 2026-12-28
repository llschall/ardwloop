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

import org.llschall.ardwloop.ArdwloopStatus
import org.llschall.ardwloop.IArdwProgram
import org.llschall.ardwloop.serial.IArdwPortSelector
import org.llschall.ardwloop.serial.port.ISerialProvider
import org.llschall.ardwloop.structure.data.ProgramCfg
import org.llschall.ardwloop.structure.model.ArdwloopModel
import org.llschall.ardwloop.value.SerialData

class ProgramContainer(private val program: IArdwProgram) {

    @JvmField
    val model: ArdwloopModel
    private val loops: MutableList<AbstractLoop> = ArrayList()

    init {
        val model = ArdwloopModel(this)
        model.serialMdl.program.set(
            ProgramCfg(
                program.programId,
                program.arraySize,
                program.readDelayMs,
                program.postDelayMs,
            )
        )

        this.model = model
    }

    fun addLoop(loop: AbstractLoop) {
        loops.add(loop)
    }

    fun start(
        provider: ISerialProvider,
        baud: Int,
        resetPin: Int,
        selector: IArdwPortSelector,
        retryConnection: Boolean
    ) {
        program.fireStatusChanged(ArdwloopStatus.STARTED)
        val clock = Clock(provider, loops, model, selector)
        model.serialMdl.baud.set(baud)
        model.serialMdl.resetPin.set(resetPin)
        model.serialMdl.retryConnection.set(retryConnection)
        clock.start()
    }

    fun setupPrg(s: SerialData): SerialData {
        return program.ardwSetup(s)
    }

    fun loopPrg(r: SerialData?): SerialData {
        return program.ardwLoop(r)
    }

    fun postPrg(p: SerialData?) {
        program.ardwPost(p)
    }

    fun fireStatusChanged(status: ArdwloopStatus) {
        program.fireStatusChanged(status)
    }

}
