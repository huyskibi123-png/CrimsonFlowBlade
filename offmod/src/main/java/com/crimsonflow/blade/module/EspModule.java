package com.crimsonflow.blade.module;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;

public class EspModule {
    private boolean enabled = false;
    private double scale = 1.0;

    public void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            if (!enabled) return;
            // Thêm logic vẽ ESP tại đây
        });
    }
    public void toggle() { enabled = !enabled; }
    public boolean isEnabled() { return enabled; }
    public double getScale() { return scale; }
}
