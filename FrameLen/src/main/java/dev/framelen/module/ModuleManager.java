package dev.framelen.module;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public final class ModuleManager {
    public void registerDefaults() {
        // FrameLen is currently a visual-only build: modules will be added later.
    }

    public void tick(MinecraftClient client) {
        // Reserved for future modules.
    }

    public List<Module> all() {
        return Collections.emptyList();
    }
}
