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
package org.llschall.ardwloop.serial.port

interface ISerialPort {
    fun bytesAvailable(): Int

    fun readBytes(bytes: ByteArray?, n: Long)

    val descriptivePortName: String

    val systemPortName: String

    val portDescription: String

    var baudRate: Int

    fun closePort()

    fun openPort(): Boolean

    fun writeBytes(bytes: ByteArray?, size: Int): Int
}
