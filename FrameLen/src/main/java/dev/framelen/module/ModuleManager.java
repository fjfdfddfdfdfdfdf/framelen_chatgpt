package dev.framelen.module;

import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    public void registerDefaults() {
        // Игровые модули пока не добавлены.
    }

    public void register(Module module) {
        if (module != null && !modules.contains(module)) {
            modules.add(module);
        }
    }

    public List<Module> all() {
        return Collections.unmodifiableList(modules);
    }

    public List<Module> byCategory(Module.Category category) {
        return modules.stream()
            .filter(module -> module.category() == category)
            .toList();
    }

    public void tick(MinecraftClient client) {
        for (Module module : modules) {
            module.tick(client);
        }
    }
}
