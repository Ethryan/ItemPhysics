package com.creativemd.ingameconfigmanager.mod.block;

import net.minecraft.item.ItemStack;

import com.creativemd.creativecore.common.recipe.GridRecipe;
import com.creativemd.creativecore.common.utils.stack.StackInfo;

public class AdvancedGridRecipe extends GridRecipe {

    public int duration;

    public AdvancedGridRecipe(ItemStack[] output, int width, int height, StackInfo[] input, int duration) {
        super(output, width, height, input);
        this.duration = duration;
    }

}
