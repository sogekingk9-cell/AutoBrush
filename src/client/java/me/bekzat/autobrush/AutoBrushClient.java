package me.bekzat.autobrush;

import net.fabricmc.api.ClientModInitializer;

public class AutoBrushClient implements ClientModInitializer {

    public static boolean enabled = false;

    @Override
    public void onInitializeClient() {
        System.out.println("[AutoBrush] Loaded!");
    }
}
