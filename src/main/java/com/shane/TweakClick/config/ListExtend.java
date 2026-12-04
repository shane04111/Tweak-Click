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
import fi.dy.masa.malilib.config.options.ConfigStringList;

public class ListExtend {
    public static final ConfigStringList PERIMETER_OUTLINE_BLOCKS_LIST = StringList("perimeterOutlineBlocks");
    public static final ConfigStringList BREAK_BLOCK_BLACK_LIST = StringList("breakBlockBlackList");
    public static final ConfigStringList BREAK_SCAFFOLDING_WHITE_LIST = StringList("breakScaffoldingWhiteList", ImmutableList.of("minecraft:air"));
    public static final ImmutableList<IConfigBase> OPTIONS = ImmutableList.of(
        PERIMETER_OUTLINE_BLOCKS_LIST,
        BREAK_BLOCK_BLACK_LIST,
        BREAK_SCAFFOLDING_WHITE_LIST
    );

    private static ConfigStringList StringList(String name) {
        return StringList(name, ImmutableList.of());
    }

    private static ConfigStringList StringList(String name, ImmutableList<String> defaultValue) {
        return new ConfigStringList(name, defaultValue, name + ".comment");
    }
}
