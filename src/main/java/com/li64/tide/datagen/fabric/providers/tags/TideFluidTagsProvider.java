//? if fabric {
package com.li64.tide.datagen.fabric.providers.tags;

import com.li64.tide.data.TideTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class TideFluidTagsProvider extends FabricTagProvider<Fluid> {
    public TideFluidTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, Registries.FLUID, registries);
    }

    @Override
    public @NotNull String getName() {
        return "Tide Fluid Tags";
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        getOrCreateTagBuilder(TideTags.Fluids.WATER_FISHING)
                .add(Fluids.WATER)
                .add(Fluids.FLOWING_WATER);

        getOrCreateTagBuilder(TideTags.Fluids.LAVA_FISHING)
                .add(Fluids.LAVA)
                .add(Fluids.FLOWING_LAVA);

        getOrCreateTagBuilder(TideTags.Fluids.CAN_FISH_IN)
                .forceAddTag(TideTags.Fluids.WATER_FISHING)
                .forceAddTag(TideTags.Fluids.LAVA_FISHING);

        getOrCreateTagBuilder(TideTags.Fluids.WATER_POOL)
                .add(Fluids.WATER)
                .add(Fluids.FLOWING_WATER);

        getOrCreateTagBuilder(TideTags.Fluids.LAVA_POOL)
                .add(Fluids.LAVA)
                .add(Fluids.FLOWING_LAVA);
    }
}
//?}