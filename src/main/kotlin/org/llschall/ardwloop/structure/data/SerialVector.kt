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
package org.llschall.ardwloop.structure.data

class SerialVector @JvmOverloads constructor(
    @JvmField val v: Int = 0,
    @JvmField val w: Int = 0,
    @JvmField val x: Int = 0,
    @JvmField val y: Int = 0,
    @JvmField val z: Int = 0,
) {
    
    override fun toString(): String {
        return "" +
                "v" + v +
                "w" + w +
                "x" + x +
                "y" + y +
                "z" + z +
                ""
    }
}
