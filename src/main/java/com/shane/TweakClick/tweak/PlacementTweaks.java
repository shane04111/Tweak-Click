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

package com.shane.TweakClick.tweak;

import com.shane.TweakClick.config.FeatureToggleExtended;
import com.shane.TweakClick.config.ListExtend;
import fi.dy.masa.malilib.config.options.ConfigStringList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;

public class PlacementTweaks {

    public static boolean isPositionDisallowedByPerimeterOutlineList(BlockPos pos) {
        if (!FeatureToggleExtended.PERIMETER_WALL_DIGGER.getBooleanValue()) return false;
        ClientLevel world = Minecraft.getInstance().level;
        return world != null && isBlockInConfigList(
            world.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, pos).below(),
            ListExtend.PERIMETER_OUTLINE_BLOCKS_LIST
        );
    }

    public static boolean isDisableBreakBlock(BlockPos pos) {
        if (!FeatureToggleExtended.DISABLE_BREAK_BLOCK.getBooleanValue()) return false;
        return isBlockInConfigList(pos, ListExtend.BREAK_BLOCK_BLACK_LIST);
    }

    public static boolean isScaffolding(BlockPos pos) {
        if (!FeatureToggleExtended.DISABLE_BREAK_SCAFFOLDING.getBooleanValue()) return false;
        Level level = Minecraft.getInstance().level;
        Player player = Minecraft.getInstance().player;
        if (level == null || player == null) return false;
        //#if MC <= 11502
        //$$ boolean isScaffolding = level.getBlockState(pos).getBlock() == Blocks.SCAFFOLDING;
        //#else
        boolean isScaffolding = level.getBlockState(pos).is(Blocks.SCAFFOLDING);
        //#endif
        if (!isScaffolding) return false;
        //#if MC >= 11903
        //$$ String itemId = net.minecraft.core.registries.BuiltInRegistries.ITEM
        //$$     .getKey(player.getMainHandItem().getItem())
        //$$     .toString().toLowerCase();
        //#else
        String itemId = net.minecraft.core.Registry.ITEM
            .getKey(player.getMainHandItem().getItem())
            .toString().toLowerCase();
        //#endif
        //#if MC <=12101
        String itemName = player.getMainHandItem().getItem().getDescription().getString().toLowerCase();
        //#else
        //$$String itemName = player.getMainHandItem().getItem().getDescriptionId().toLowerCase();
        //#endif
        return ListExtend.BREAK_SCAFFOLDING_WHITE_LIST.getStrings().stream()
            .noneMatch(s -> {
                String q = s.trim().toLowerCase();
                if (q.isEmpty()) return false;
                return itemId.equalsIgnoreCase(q) || itemId.equalsIgnoreCase("minecraft:" + q) || itemName.equalsIgnoreCase(q);
            });
    }

    private static boolean isBlockInConfigList(BlockPos pos, ConfigStringList list) {
        Level level = Minecraft.getInstance().level;
        Player player = Minecraft.getInstance().player;
        if (level == null || player == null) return false;
        //#if MC >= 11903
        //$$ String blockId = net.minecraft.core.registries.BuiltInRegistries.BLOCK
        //$$    .getKey(level.getBlockState(pos).getBlock())
        //$$    .toString();
        //#else
        String blockId = net.minecraft.core.Registry.BLOCK
            .getKey(level.getBlockState(pos).getBlock())
            .toString();
        //#endif

        String blockName = level.getBlockState(pos).getBlock().getName().getString().toLowerCase();
        return list.getStrings().stream().anyMatch(s -> {
            String q = s.trim().toLowerCase();
            if (q.isEmpty()) return false;
            if (q.startsWith("=")) {
                String exact = q.substring(1).trim();
                if (exact.isEmpty()) return false;
                return blockId.equals(exact) || blockId.equals("minecraft:" + exact);
            }
            return blockId.contains(q) || blockName.contains(q);
        });
    }
}
