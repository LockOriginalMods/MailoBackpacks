package com.mailo.mailobackpacks;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.InteractionHand;
import net.minecraft.network.chat.Component;

public class BackpackItem extends Item {
    private static final Component CONTAINER_TITLE = Component.translatable("container.mailobackpacks.backpack");

    public BackpackItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            player.openMenu(new SimpleMenuProvider(
                    (containerId, playerInventory, playerEntity) ->
                            new BackpackMenu(containerId, playerInventory, stack),
                    CONTAINER_TITLE
            ));
        }

        return InteractionResult.SUCCESS;
    }
}