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
package org.llschall.ardwloop.structure.model.keyboard

import java.util.*

enum class Keys {
    A, Z, E, R, T, Y,
    Q, S, D, F, G, H,
    W, X, C, V, B, N,
    SPACE;

    companion object {
        @JvmStatic
        fun fromChar(c: Char): Keys? {
            if (c == ' ') {
                return SPACE
            }
            val name = c.toString().uppercase(Locale.getDefault())
            for (key in entries) {
                if (key.name == name) {
                    return key
                }
            }
            return null
        }
    }
}
