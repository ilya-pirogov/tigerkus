package dev.pirogov.tigerkus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

/** Entry point on Fabric, named in fabric.mod.json. */
public class TigerKusFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        TigerKus.init(FabricLoader.getInstance().getConfigDir());
    }
}
