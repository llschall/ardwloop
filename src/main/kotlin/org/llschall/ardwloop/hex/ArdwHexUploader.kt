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
package org.llschall.ardwloop.hex

import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader

/**
 * An ArdwHexUploader uploads a program to an Arduino board using the avrdude command.
 *
 * See https://github.com/avrdudes/avrdude
 */
public class ArdwHexUploader() {

    private var avrdudePath: String = "avrdude"
    private var device: String = "atmega328p"
    private var baudRate: String = "57600"

    @Throws(IOException::class)
    fun upload(path: String, port: String) {
        val builder = ProcessBuilder(
            avrdudePath,
            "-p", device,
            "-c", "arduino",
            "-P", port,
            "-b", baudRate,
            "-U", "flash:w:$path:i"
        )
        val process = builder.start()
        BufferedReader(InputStreamReader(process.errorStream)).lines()
            .forEach(({ x: String -> System.err.println(x) }))
        BufferedReader(InputStreamReader(process.inputStream)).lines()
            .forEach(({ x: String -> println(x) }))
    }
}
