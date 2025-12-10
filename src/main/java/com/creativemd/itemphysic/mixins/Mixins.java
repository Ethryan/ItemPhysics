package com.creativemd.itemphysic.mixins;

import javax.annotation.Nonnull;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    // spotless:off
    MODIFY_ITEM_RENDERER(new MixinBuilder().addClientMixins("minecraft.ItemRendererMixin")),
    MODIFY_ENTITY_ITEM(new MixinBuilder().addCommonMixins("minecraft.EntityItemMixin"));
    // spotless:on
    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder.setPhase(Phase.EARLY);
    }

    @Nonnull
    @Override
    public MixinBuilder getBuilder() {
        return this.builder;
    }
}
