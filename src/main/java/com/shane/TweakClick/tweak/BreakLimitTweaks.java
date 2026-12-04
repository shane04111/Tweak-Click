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

import com.shane.TweakClick.config.ConfigExtend;
import com.shane.TweakClick.config.FeatureToggleExtended;

public class BreakLimitTweaks {
    /** 本輪(從按下到放開)已破壞的方塊數。 */
    private static int brokenThisRound = 0;

    /** 方塊真的被破壞時呼叫。 */
    public static void onBlockDestroyed() {
        brokenThisRound++;
    }

    /** 本輪是否已達上限。 */
    public static boolean isLimitReached() {
        int limit = ConfigExtend.BREAK_LIMIT_COUNT.getIntegerValue();
        if (limit <= 0) return false;
        return brokenThisRound >= limit;
    }

    /** 破壞入口是否應該被攔下(含功能開關)。 */
    public static boolean shouldBlockBreaking() {
        return FeatureToggleExtended.BREAK_LIMIT.getBooleanValue() && isLimitReached();
    }

    /** 每 tick 由 Minecraft 更新;attackInputDown = mc.options.keyAttack.isDown()。 */
    public static void update(boolean attackInputDown) {
        if (!FeatureToggleExtended.BREAK_LIMIT.getBooleanValue() || !attackInputDown) {
            brokenThisRound = 0;
        }
    }
}
