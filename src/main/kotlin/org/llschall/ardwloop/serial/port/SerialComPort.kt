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

import com.fazecast.jSerialComm.SerialPort
import org.llschall.ardwloop.structure.StructureException
import org.llschall.ardwloop.structure.utils.Timer

data class SerialComPort(val delegate: SerialPort, val timer: Timer) : ISerialPort {
    override fun bytesAvailable(): Int {
        val i = delegate.bytesAvailable()
        if (i > 0) timer.restart()
        return i
    }

    override fun readBytes(bytes: ByteArray?, n: Long) {
        if (n == 0L) {
            throw StructureException("No byte available for read")
        }
        delegate.readBytes(bytes, n.toInt())
    }

    override val descriptivePortName: String
        get() = delegate.descriptivePortName

    override val systemPortName: String
        get() = delegate.systemPortName

    override val portDescription: String
        get() = delegate.portDescription

    override var baudRate: Int
        get() = delegate.baudRate
        set(baud) {
            delegate.setBaudRate(baud)
        }

    override fun closePort() {
        delegate.closePort()
    }

    override fun openPort(): Boolean {
        return delegate.openPort()
    }

    override fun writeBytes(bytes: ByteArray?, size: Int): Int {
        return delegate.writeBytes(bytes, size)
    }
}
