package dev.rinchan.killconfirmed.neoforge.client;

import dev.rinchan.killconfirmed.DogTagCaseMenu;
import dev.rinchan.killconfirmed.KillConfirmed;
import dev.rinchan.killconfirmed.client.DogTagCaseScreen;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

final class NeoForgeMenuScreenRegistrar {
    private NeoForgeMenuScreenRegistrar() {}

    static void register(IEventBus modBus) {
        modBus.addListener(NeoForgeMenuScreenRegistrar::onRegisterMenuScreens);
    }

    @SuppressWarnings("unchecked")
    private static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(
                (MenuType<DogTagCaseMenu>) KillConfirmed.dogTagCaseMenuType(),
                DogTagCaseScreen::new);
    }
}
