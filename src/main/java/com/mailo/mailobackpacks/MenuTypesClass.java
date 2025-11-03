package com.mailo.mailobackpacks;

import net.minecraft.world.inventory.MenuType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MenuTypesClass {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, MailoBackpacks.MOD_ID);

    public static final Supplier<MenuType<BackpackMenu>> BACKPACK_MENU = MENU_TYPES.register(
            "backpack",
            () -> IMenuTypeExtension.create((containerId, inventory, buffer) ->
                    new BackpackMenu(containerId, inventory, inventory.player.getMainHandItem()))
    );
}