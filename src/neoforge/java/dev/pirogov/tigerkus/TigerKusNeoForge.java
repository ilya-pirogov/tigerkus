package dev.pirogov.tigerkus;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

/** Entry point on NeoForge, which finds the class by its annotation and calls the constructor. */
@Mod(TigerKus.MOD_ID)
public class TigerKusNeoForge {
    public TigerKusNeoForge() {
        TigerKus.init(FMLPaths.CONFIGDIR.get());
    }
}
