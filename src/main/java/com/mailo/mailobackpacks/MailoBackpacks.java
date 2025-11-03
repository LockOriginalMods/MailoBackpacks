package com.mailo.mailobackpacks;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.List;

@Mod(MailoBackpacks.MOD_ID)
public class MailoBackpacks {
    public static final String MOD_ID = "mailobackpacks";

    // Регистраторы
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, MOD_ID);

    // Компонент для хранения инвентаря рюкзака
    public static final DataComponentType<List<ItemStack>> BACKPACK_INVENTORY_COMPONENT =
            DataComponentType.<List<ItemStack>>builder()
                    .persistent(ItemStack.CODEC.listOf())
                    .build();

    public static final Logger LOGGER = LogUtils.getLogger();

    public MailoBackpacks(IEventBus modEventBus) {
        // Регистрируем ВСЕ DeferredRegister'ы
        ITEMS.register(modEventBus);
        MenuTypesClass.MENU_TYPES.register(modEventBus);
        DATA_COMPONENTS.register(modEventBus);

        // Регистрируем экраны
        modEventBus.addListener(this::registerScreens);

        // Добавляем рюкзак в творческую вкладку
        modEventBus.addListener(this::addCreative);

        LOGGER.info("MailoBackpacks mod initialized successfully!");
    }
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == net.minecraft.world.item.CreativeModeTabs.TOOLS_AND_UTILITIES) {
            // Безопасное добавление - проверяем, что предмет доступен
            try {
                event.accept(ItemsClass.BACKPACK);
                LOGGER.info("Added backpack to creative tab");
            } catch (Exception e) {
                LOGGER.error("Failed to add backpack to creative tab: {}", e.getMessage());
            }
        }
    }


    private void registerScreens(RegisterMenuScreensEvent event) {
        event.register(MenuTypesClass.BACKPACK_MENU.get(), BackpackScreen::new);
        LOGGER.info("Registered backpack screen");
    }
}