package com.tosin_prime.sweettechmod;

import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public class Fluids {
    private static final CreateRegistrate REGISTRATE = sweet.REGISTRATE;

    public static final FluidEntry<BaseFlowingFluid.Flowing> Liquid_caramel =
            REGISTRATE.fluid("liquid_caramel",
                            ResourceLocation.fromNamespaceAndPath("sweettech",
                                    "block/caramel_still"),
                            ResourceLocation.fromNamespaceAndPath("sweettech",
                                    "block/caramel_flow")
                    )
                    .properties(p -> p
                            .density(2000)
                            .motionScale(0.002)
                            .canSwim(false)
                            .canDrown(true)
                    )
                    .fluidProperties(p -> p
                            .levelDecreasePerBlock(2)
                            .tickRate(25)
                            .slopeFindDistance(3)
                            .explosionResistance(100F)
                    )
                    .source(BaseFlowingFluid.Source::new)
                     .bucket()
                    .removeTab(CreativeModeTabs.SEARCH)
                    .build()
                   .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> Drinkable_caramel =
            REGISTRATE.fluid("drinkable_caramel",
                            ResourceLocation.fromNamespaceAndPath("sweettech",
                                    "block/drinkable_caramel_still"),
                            ResourceLocation.fromNamespaceAndPath("sweettech",
                                    "block/drinkable_caramel_flow")
                    )
                    .properties(p -> p
                            .density(2000)
                            .motionScale(0.006)
                            .canSwim(false)
                            .canDrown(true)
                    )
                    .fluidProperties(p -> p
                            .levelDecreasePerBlock(1)
                            .tickRate(8)
                            .slopeFindDistance(4)
                            .explosionResistance(100F)
                    )
                    .source(BaseFlowingFluid.Source::new)
                    .bucket()
                    .removeTab(CreativeModeTabs.SEARCH)
                    .build()
                    .register();

        public static final FluidEntry<BaseFlowingFluid.Flowing> Cocoa =
                    REGISTRATE.fluid("cocoa",
                                    ResourceLocation.fromNamespaceAndPath("sweettech",
                                            "block/cocoa_still"),
                                    ResourceLocation.fromNamespaceAndPath("sweettech",
                                            "block/cocoa_flow")
                            )
                            .properties(p -> p
                                    .density(2000)
                                    .motionScale(0.006)
                                    .canSwim(false)
                                    .canDrown(true)
                            )
                            .fluidProperties(p -> p
                                    .levelDecreasePerBlock(1)
                                    .tickRate(8)
                                    .slopeFindDistance(4)
                                    .explosionResistance(100F)
                            )
                            .source(BaseFlowingFluid.Source::new)
                            .bucket()
                            .removeTab(CreativeModeTabs.SEARCH)
                            .build()
                            .register();

            public static final FluidEntry<BaseFlowingFluid.Flowing> Berry_jam =
                        REGISTRATE.fluid("berry_jam",
                                        ResourceLocation.fromNamespaceAndPath("sweettech",
                                                "block/berry_jam_still"),
                                        ResourceLocation.fromNamespaceAndPath("sweettech",
                                                "block/berry_jam_flow")
                                )
                                .properties(p -> p
                                        .density(2000)
                                        .motionScale(0.001)
                                        .canSwim(false)
                                        .canDrown(true)
                                )
                                .fluidProperties(p -> p
                                        .levelDecreasePerBlock(1)
                                        .tickRate(40)
                                        .slopeFindDistance(2)
                                        .explosionResistance(100F)
                                )
                                .source(BaseFlowingFluid.Source::new)
                                .bucket()
                                .removeTab(CreativeModeTabs.SEARCH)
                                .build()
                                .register();

                public static final FluidEntry<BaseFlowingFluid.Flowing> Berry_milkshake =
                            REGISTRATE.fluid("berry_milkshake",
                                            ResourceLocation.fromNamespaceAndPath("sweettech",
                                                    "block/berry_milkshake_still"),
                                            ResourceLocation.fromNamespaceAndPath("sweettech",
                                                    "block/berry_milkshake_flow")
                                    )
                                    .properties(p -> p
                                            .density(2000)
                                            .motionScale(0.003)
                                            .canSwim(false)
                                            .canDrown(true)
                                    )
                                    .fluidProperties(p -> p
                                            .levelDecreasePerBlock(1)
                                            .tickRate(16)
                                            .slopeFindDistance(4)
                                            .explosionResistance(100F)
                                    )
                                    .source(BaseFlowingFluid.Source::new)
                                    .bucket()
                                    .removeTab(CreativeModeTabs.SEARCH)
                                    .build()
                                    .register();

    public static void register() {

    }

}
