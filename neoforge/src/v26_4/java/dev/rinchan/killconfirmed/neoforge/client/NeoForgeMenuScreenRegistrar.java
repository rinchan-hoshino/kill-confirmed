package dev.rinchan.killconfirmed.neoforge.client;

import dev.rinchan.killconfirmed.KillConfirmed;
import dev.rinchan.killconfirmed.client.DogTagCaseScreen;
import dev.rinchan.killconfirmed.neoforge.KillConfirmedNeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

final class NeoForgeMenuScreenRegistrar {
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(KillConfirmed.MOD_ID);

    static {
        MENU_SCREENS.registerScreen(KillConfirmedNeoForge.dogTagCaseMenuHolder(), DogTagCaseScreen::new);
    }

    private NeoForgeMenuScreenRegistrar() {}

    static void register(IEventBus modBus) {
        MENU_SCREENS.register(modBus);
    }
}
