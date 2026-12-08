package dev.framelen.module;

import net.minecraft.client.MinecraftClient;

public abstract class Module {

    public enum Category {
        COMBAT,
        MOVEMENT,
        RENDER,
        PLAYER,
        MISC,
        CLIENT
    }

    private final String name;
    private final String description;
    private final Category category;
    private boolean enabled;

    protected Module(String name, String description) {
        this(name, description, Category.CLIENT);
    }

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public Category category() {
        return category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;

        this.enabled = enabled;

        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void tick(MinecraftClient client) {
        if (enabled) {
            onTick(client);
        }
    }

    protected void onEnable() {}
    protected void onDisable() {}
    protected void onTick(MinecraftClient client) {}
}
