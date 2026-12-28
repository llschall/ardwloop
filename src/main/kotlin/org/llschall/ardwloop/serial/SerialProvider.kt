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
package org.llschall.ardwloop.serial

import com.fazecast.jSerialComm.SerialPort
import org.llschall.ardwloop.serial.port.ISerialPort
import org.llschall.ardwloop.serial.port.ISerialProvider
import org.llschall.ardwloop.serial.port.SerialComPort
import org.llschall.ardwloop.structure.utils.Logger.err
import org.llschall.ardwloop.structure.utils.Logger.msg
import org.llschall.ardwloop.structure.utils.Timer
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.util.Arrays
import java.util.stream.Collectors

class SerialProvider : ISerialProvider {

    val timer = Timer()

    override fun listPorts(): List<ISerialPort> {

        val list = tryRfcomm()
        if (list.isNotEmpty()) {
            return list
        }

        val ports = SerialPort.getCommPorts()
        return Arrays.stream(ports)
            .map { port: SerialPort ->
                SerialComPort(
                    port, timer
                )
            }
            .collect(Collectors.toList())
    }

    private fun tryRfcomm(): List<SerialComPort> {

        val os = System.getProperty("os.name")
        if (!os.contains("Linux")) {
            return emptyList()
        }

        msg("Linux detected.")

        try {
            val proc = Runtime.getRuntime().exec(arrayOf("rfcomm", "-a"))
            val `in` = proc.inputStream
            val reader = BufferedReader(InputStreamReader(`in`))
            val list = reader.lines().toList()
            `in`.close()

            if (list.isEmpty()) {
                return emptyList()
            }

            val line = list[0]
            if (!line.endsWith("clean ")) {
                err(line)
            }
            msg("Bluetooth: $line")
            val ports = arrayOf(
                SerialPort.getCommPort("/dev/rfcomm0")
            )
            return Arrays.stream(ports)
                .map { port: SerialPort ->
                    SerialComPort(
                        port, timer
                    )
                }.collect(Collectors.toList())

        } catch (e: IOException) {
            err(e.message.toString())
            return emptyList()
        }
    }

}
