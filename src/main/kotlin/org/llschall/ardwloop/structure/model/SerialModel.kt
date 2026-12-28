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

import org.llschall.ardwloop.structure.data.ProgramCfg
import org.llschall.ardwloop.structure.data.SerialWrap
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong
import java.util.concurrent.atomic.AtomicReference

class SerialModel {

    @JvmField
    val connected: AtomicBoolean = AtomicBoolean()

    @JvmField
    val serialRS: AtomicInteger = AtomicInteger()

    @JvmField
    val portName: AtomicReference<String> = AtomicReference("no port")

    @JvmField
    val status: AtomicReference<String> = AtomicReference("N/A")

    @JvmField
    val lastReadMs: AtomicLong = AtomicLong()

    @JvmField
    val baud: AtomicInteger = AtomicInteger(-1)

    @JvmField
    val resetPin: AtomicInteger = AtomicInteger(-1)

    @JvmField
    val retryConnection: AtomicBoolean = AtomicBoolean()

    @JvmField
    val program: AtomicReference<ProgramCfg> = AtomicReference()

    @JvmField
    val serialS: AtomicReference<SerialWrap?> = AtomicReference(null)

    @JvmField
    val serialR: AtomicReference<SerialWrap?> = AtomicReference(null)

    @JvmField
    val serialP: AtomicReference<SerialWrap?> = AtomicReference(null)

    @JvmField
    val serialCnt: AtomicInteger = AtomicInteger()
}


