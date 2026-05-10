package me.jules.lumen.client;

import me.jules.lumen.network.LODPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;

public class LumenClient implements ClientModInitializer {
    private static final LODReceiver RECEIVER = new LODReceiver();
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(LODPayload.ID, (payload, context) -> {
            RECEIVER.handle(payload);
        });
        WorldRenderEvents.AFTER_ENTITIES.register(LumenRenderer::render);
    }
}
