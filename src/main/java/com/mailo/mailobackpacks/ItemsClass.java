package com.mailo.mailobackpacks;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemsClass {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MailoBackpacks.MOD_ID);

    public static final DeferredItem<Item> BACKPACK = ITEMS.register("backpack",
            () -> new BackpackItem(new Item.Properties().stacksTo(1)));
}