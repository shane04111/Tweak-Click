/*
 * MIT License
 *
 * Copyright (c) 2025 Shane0411
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package com.shane.TweakClick.config;

import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.malilib.config.options.ConfigBoolean;
import fi.dy.masa.malilib.config.options.ConfigInteger;

public class ConfigExtend {
    public static final ConfigBoolean MOVEMENT_WILL_HOLD = Boolean("movementWillHold");
    public static final ConfigInteger BREAK_LIMIT_COUNT = Integer("breakLimitCount", 1, 0, 1024);
    public static final ImmutableList<IConfigBase> OPTIONS = ImmutableList.of(MOVEMENT_WILL_HOLD, BREAK_LIMIT_COUNT);

    private static ConfigBoolean Boolean(String name) {
        return new ConfigBoolean(name, false, name + ".comment");
    }

    private static ConfigInteger Integer(String name, Integer defaultValue, Integer minValue, Integer maxValue) {
        return new ConfigInteger(name, defaultValue, minValue, maxValue, false, name + ".comment");
    }
}

