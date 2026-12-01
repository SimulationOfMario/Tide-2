package com.li64.tide.data.fishing.conditions.types;

import com.li64.tide.data.TideTags;
import com.li64.tide.data.fishing.FishingContext;
import com.li64.tide.data.fishing.conditions.FishingCondition;
import com.li64.tide.data.fishing.conditions.FishingConditionType;
import com.li64.tide.data.fishing.mediums.FishingMedium;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.material.Fluid;

import java.util.List;

public class FishingMediumCondition extends FishingCondition {
    public static final MapCodec<FishingMediumCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.STRING.fieldOf("fluid").forGetter(FishingMediumCondition::getMediumId),
            ExtraCodecs.TAG_OR_ELEMENT_ID.listOf().optionalFieldOf("pools", List.of()).forGetter(FishingMediumCondition::getPools)
    ).apply(instance, FishingMediumCondition::new));

    private final String mediumId;
    private final List<ExtraCodecs.TagOrElementLocation> pools;

    public FishingMediumCondition(FishingMedium medium) {
        this(medium.id().getPath());
    }

    public FishingMediumCondition(String mediumId) {
        this(mediumId, List.of());
    }

    public FishingMediumCondition(String mediumId, List<ExtraCodecs.TagOrElementLocation> pools) {
        this.mediumId = mediumId;
        this.pools = pools;
    }

    public String getMediumId() {
        return mediumId;
    }

    public List<ExtraCodecs.TagOrElementLocation> getPools() {
        return pools;
    }

    @Override
    public FishingConditionType<?> type() {
        return FishingConditionType.MEDIUM;
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean test(FishingContext context) {
        if (!context.medium().equals(mediumId)) return false;

        Holder<Fluid> fluid = context.getFluidState().getType().builtInRegistryHolder();

        if (pools.isEmpty()) {
            if (mediumId.equals(FishingMedium.WATER.id().getPath())) return fluid.is(TideTags.Fluids.WATER_POOL);
            if (mediumId.equals(FishingMedium.LAVA.id().getPath())) return fluid.is(TideTags.Fluids.LAVA_POOL);
            return true;
        }

        return pools.stream().anyMatch(pool ->
                pool.tag() ? fluid.is(TagKey.create(Registries.FLUID, pool.id())) : fluid.is(pool.id()));
    }
}
