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

package com.shane.TweakClick.tweak;

import com.shane.TweakClick.config.FeatureToggleExtended;

public class OneBlockModeTweaks {
    private static boolean limitReached = false;

    public static void onBlockDestroyed() {
        limitReached = true;
    }

    public static boolean isLimitReached() {
        return limitReached;
    }

    public static boolean shouldBlockBreaking() {
        return FeatureToggleExtended.SINGLE_BREAK.getBooleanValue() && limitReached;
    }

    public static void update(boolean attackDown) {
        if (!FeatureToggleExtended.SINGLE_BREAK.getBooleanValue()) {
            limitReached = false;
            return;
        }
        if (!attackDown) limitReached = false;
    }
}
