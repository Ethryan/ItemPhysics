package com.creativemd.ingameconfigmanager.mod.furnace;

import net.minecraft.item.ItemStack;

import com.creativemd.creativecore.common.recipe.Recipe;

public class FurnaceRecipe extends Recipe {

    public float experience;

    public FurnaceRecipe(ItemStack output, Object input, float experience) {
        super(output, input);
        this.experience = experience;
    }

}
