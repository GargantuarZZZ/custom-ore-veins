package io.github.orlouge.customoreveins;

import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.world.biome.source.BiomeAccess;

import java.nio.file.Path;

public class PlatformHelper {
    @ExpectPlatform
    public static Path getConfigDirectory() {
        throw new AssertionError();
    }

    @ExpectPlatform
    public static CustomOreVeinManager getCustomOreVeinManager() {
        throw new AssertionError();
    }
    private static final ThreadLocal<BiomeAccess> currentBiomeAccess = new ThreadLocal<>();

    public static void setCurrentBiomeAccess(BiomeAccess biomeAccess) {
        currentBiomeAccess.set(biomeAccess);
    }

    public static BiomeAccess getCurrentBiomeAccess() {
        return currentBiomeAccess.get();
    }
}
