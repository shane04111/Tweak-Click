/*
 * MIT License
 *
 * Copyright (c) 2026 Shane0411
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
import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.hotkeys.KeybindSettings;

import java.util.List;

public class HotkeyExtend {
    public static final ConfigHotkey HOLD_EASY_PLACE_TOGGLE = InitialHotkey("holdEasyPlaceToggle");
    public static final ConfigHotkey BREAK_LIMIT_INCREASE = InitialHotkey("breakLimitIncrease");
    public static final ConfigHotkey BREAK_LIMIT_DECREASE = InitialHotkey("breakLimitDecrease");

    public static final List<ConfigHotkey> EXTENDED_HOTKEY_LIST = ImmutableList.of(
        BREAK_LIMIT_INCREASE,
        BREAK_LIMIT_DECREASE
    );

    private static ConfigHotkey InitialHotkey(String hotkey) {
        //#if MC<12100
        final String base_name = "tweakclick.hotkey.";
        return new ConfigHotkey(base_name + "name." + hotkey, "", KeybindSettings.MODIFIER_INGAME, base_name + "comment." + hotkey);
        //#else
        //$$ return new ConfigHotkey(hotkey, "", KeybindSettings.MODIFIER_INGAME).apply("tweakclick.hotkey");
        //#endif
    }
}
