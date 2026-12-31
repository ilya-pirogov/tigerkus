package dev.pirogov.tigerkus;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

/** Entry point on Forge, which finds the class by its annotation and calls the constructor. */
@Mod(TigerKus.MOD_ID)
public class TigerKusForge {
    public TigerKusForge() {
        TigerKus.init(FMLPaths.CONFIGDIR.get());
    }
}
