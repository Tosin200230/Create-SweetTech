package com.tosin_prime.sweettechmod;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.List;

import java.util.Collections;
import java.util.Optional;

public class Items {

    public static final DeferredRegister<Item> Items = DeferredRegister.create(BuiltInRegistries.ITEM , sweet.MODID);

    public static final DeferredHolder<Item, Item> CaramelItem = Items.register(
            "caramel",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties(
                            2,
                            0.3F,
                            false,
                            3,
                            Optional.empty(),
                            Collections.emptyList()

                    ))
            )
    );


    public static final DeferredHolder<Item, Item> Butter = Items.register("butter", () -> new Item(new Item.Properties()
            .stacksTo(64)
            .food(new FoodProperties(
                    1,
                    1F,
                    false,
                    1,
                    Optional.empty(),
                    Collections.emptyList()
            ))
    ));

    public static final DeferredHolder<Item, Item> AplleStick = Items.register("apple_on_stick", () -> new Item(new Item.Properties()
            .stacksTo(64)
            .food(new FoodProperties(
                    2,
                    0.3F,
                    false,
                    2,
                    Optional.of(new ItemStack(net.minecraft.world.item.Items.STICK)),
                    Collections.emptyList()
            ))
    ));

    public static final DeferredHolder<Item, Item> CandyAplle = Items.register("candy_apple", () -> new Item(new Item.Properties()
            .stacksTo(64)
            .food(new FoodProperties(
                    4,
                    0.6F,
                    false,
                    3,
                    Optional.of(new ItemStack(net.minecraft.world.item.Items.STICK)),
                    Collections.emptyList()
            ))
    ));

    public static final DeferredHolder<Item, Item> Choco_caramel = Items.register(
            "choco_caramel",
            () -> new Item(new Item.Properties()
                    .food(new FoodProperties(
                            5,
                            1F,
                            false,
                            2,
                            Optional.empty(),
                            Collections.emptyList()
                    ))
            )
    );
public static final DeferredHolder<Item, Item> Candy = Items.register(
        "candy",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties(
                        2,
                        0.5F,
                        false,
                        3,
                        Optional.of(new ItemStack(net.minecraft.world.item.Items.STICK)),
                        Collections.emptyList()
                ))
        )
);

public static final DeferredHolder<Item, Item> Incopmlete_candy = Items.register(
        "incomplete_candy",
        () -> new Item(new Item.Properties()
        )
);

public static final DeferredHolder<Item, Item> Candy_cane = Items.register(
        "candy_cane",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties(
                        4,
                        2F,
                        false,
                        2,
                        Optional.empty(),
                        Collections.emptyList()
                )))
);

public static final DeferredHolder<Item, Item> Candy_cane_mold = Items.register(
        "candy_cane_mold",
        () -> new Item(new Item.Properties())
);

public static final DeferredHolder<Item, Item> Incomplete_candy_cane = Items.register(
        "incomplete_candy_cane",
        () -> new Item(new Item.Properties())
);

public static final DeferredHolder<Item, Item> Filled_caramel_cane_mold = Items.register(
        "filled_candy_cane_mold",
        () -> new Item(new Item.Properties())
);

    public static final DeferredHolder<Item, Item> Caramel_drink_can = Items.register(
            "caramel_drink_can",
            () -> new Item(new Item.Properties())
    );


public static final DeferredHolder<Item, Item> Caramel_drink = Items.register(
        "caramel_drink",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties(
                        3,
                        4F,
                        true,
                        1,
                        Optional.of(new ItemStack(Caramel_drink_can.get())),
                        List.of(
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1000, 1),
                                        1.0F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.REGENERATION, 500, 2),
                                        1.0F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300, 2),
                                        0.2F
                                )
                        )

                ))

        )
        { @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; } }

);

public static final DeferredHolder<Item, Item> Incomplete_caramel_drink = Items.register(
        "incomplete_caramel_drink",
        () -> new Item(new Item.Properties())
);

public static final DeferredHolder<Item, Item> Drink_can = Items.register(
        "drink_can",
        () -> new Item(new Item.Properties())
);

public static final DeferredHolder<Item, Item> Cocoa_powder = Items.register(
        "cocoa_powder",
        () -> new Item(new Item.Properties())
);

public static final DeferredHolder<Item, Item> Milk_bottle = Items.register(
        "milk_bottle",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties(
                        3,
                        0.5F,
                        true,
                        1,
                        Optional.of(new ItemStack(net.minecraft.world.item.Items.GLASS_BOTTLE)),
                        Collections.emptyList()

                ))
        )
        { @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; } }
);

public static final DeferredHolder<Item, Item> Cocoa_bottle = Items.register(
        "cocoa_bottle",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties(
                        3,
                        1.5F,
                        true,
                        1,
                        Optional.of(new ItemStack(net.minecraft.world.item.Items.GLASS_BOTTLE)),
                        List.of(
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200),
                                        1.0F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.REGENERATION, 100),
                                        0.2F
                                )
                        )
                ))
        )
        { @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; } }
);

public static final DeferredHolder<Item, Item> Cocoa_surge_can = Items.register(
        "cocoa_surge_can",
        () -> new Item(new Item.Properties())
);

public static final DeferredHolder<Item, Item> Cocoa_surge = Items.register(
        "cocoa_surge",
        () -> new Item(new Item.Properties()
                .food(new FoodProperties(
                        3,
                        1F,
                        true,
                        1,
                        Optional.of(new ItemStack(Cocoa_surge_can.get())),
                        List.of(
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800,2),
                                        1.0F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.DIG_SPEED, 1600,2),
                                        1.0F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.JUMP, 1800, 1),
                                        0.7F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.NIGHT_VISION, 2400),
                                        0.2F
                                ),
                                new FoodProperties.PossibleEffect(
                                        () -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1200),
                                        0.4F
                                )
                        )
                ))
        )
        { @Override public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.DRINK; } }
);

public static final DeferredHolder<Item, Item> Incomplete_cocoa_surge = Items.register(
        "incomplete_cocoa_surge",
        () -> new Item(new Item.Properties())
);

    public static void register(IEventBus EventBus) {
        Items.register(EventBus);
    }
}
