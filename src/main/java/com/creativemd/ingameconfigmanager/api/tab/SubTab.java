package com.creativemd.ingameconfigmanager.api.tab;

import java.util.ArrayList;

import net.minecraft.item.ItemStack;

import com.creativemd.ingameconfigmanager.api.common.branch.ConfigBranch;

/** Unused! **/
public class SubTab extends Tab {

    public ArrayList<ConfigBranch> branches = new ArrayList<ConfigBranch>();

    public SubTab(String title, ItemStack stack) {
        super(title, stack);
    }

    public void addBranch(ConfigBranch branch) {
        branches.add(branch);
    }

}
