package com.mailo.mailobackpacks;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.SimpleContainer;
import net.minecraft.network.FriendlyByteBuf;
import java.util.ArrayList;

public class BackpackMenu extends AbstractContainerMenu {
    private final SimpleContainer backpackInventory;
    private final ItemStack backpackStack;

    public BackpackMenu(int containerId, Inventory playerInventory, ItemStack backpackStack) {
        super(MenuTypesClass.BACKPACK_MENU.get(), containerId);
        this.backpackStack = backpackStack;

        // Создаем инвентарь рюкзака (27 слотов = 3 ряда по 9)
        this.backpackInventory = new SimpleContainer(27) {
            @Override
            public void setChanged() {
                super.setChanged();
                saveToComponents();
            }
        };

        // Загружаем данные
        loadFromComponents();

        // Добавляем слоты рюкзака
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(backpackInventory, col + row * 9, 8 + col * 18, 18 + row * 18));
            }
        }

        // Добавляем слоты инвентаря игрока
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }

        // Хотбар
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    // Конструктор для клиента
    public BackpackMenu(int containerId, Inventory playerInventory, FriendlyByteBuf buffer) {
        this(containerId, playerInventory, playerInventory.player.getMainHandItem());
    }

    private void loadFromComponents() {
        // Загружаем из компонентов
        var inventoryData = backpackStack.get(MailoBackpacks.BACKPACK_INVENTORY_COMPONENT);
        if (inventoryData != null) {
            for (int i = 0; i < Math.min(inventoryData.size(), backpackInventory.getContainerSize()); i++) {
                backpackInventory.setItem(i, inventoryData.get(i).copy());
            }
        }
    }

    private void saveToComponents() {
        // Сохраняем в компоненты
        var items = new ArrayList<ItemStack>();
        for (int i = 0; i < backpackInventory.getContainerSize(); i++) {
            items.add(backpackInventory.getItem(i).copy());
        }
        backpackStack.set(MailoBackpacks.BACKPACK_INVENTORY_COMPONENT, items);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();

            if (index < 27) {
                if (!this.moveItemStackTo(itemstack1, 27, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(itemstack1, 0, 27, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (itemstack1.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemstack;
    }

    @Override
    public boolean stillValid(Player player) {
        return !backpackStack.isEmpty();
    }
}