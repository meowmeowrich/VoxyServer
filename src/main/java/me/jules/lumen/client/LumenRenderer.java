package me.jules.lumen.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.Map;

public class LumenRenderer {
    public static void render(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) return;
        Vec3d cameraPos = context.camera().getPos();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        RenderSystem.enableDepthTest();
        RenderSystem.disableCull();

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        for (Map.Entry<BlockPos, byte[]> entry : LODReceiver.getCache().entrySet()) {
            BlockPos pos = entry.getKey();
            double dist = pos.getSquaredDistance(cameraPos);
            // Render LODs for chunks outside 8 chunks (128 blocks)
            if (dist > 128 * 128) {
                renderLODChunk(bufferBuilder, pos, entry.getValue(), cameraPos);
            }
        }
        try {
            BuiltBuffer mesh = bufferBuilder.end();
            if (mesh != null) {
                BufferRenderer.drawWithGlobalProgram(mesh);
            }
        } catch (Exception ignored) {
            // Buffer might be empty
        }
    }
    private static void renderLODChunk(BufferBuilder builder, BlockPos pos, byte[] data, Vec3d camera) {
        float startX = (float) (pos.getX() - camera.x);
        float startY = (float) (pos.getY() - camera.y);
        float startZ = (float) (pos.getZ() - camera.z);
        int i = 0;
        for (int dy = 0; dy < 8; dy++) {
            for (int dz = 0; dz < 8; dz++) {
                for (int dx = 0; dx < 8; dx++) {
                    if (i >= data.length) break;
                    if (data[i++] != 0) {
                        renderVoxel(builder, startX + dx*2, startY + dy*32, startZ + dz*2, 2, 32, 2);
                    }
                }
            }
        }
    }
    private static void renderVoxel(BufferBuilder builder, float x, float y, float z, float sx, float sy, float sz) {
        float r = 0.4f, g = 0.7f, b = 0.4f, a = 1.0f;

        builder.vertex(x, y + sy, z).color(r, g, b, a);
        builder.vertex(x, y + sy, z + sz).color(r, g, b, a);
        builder.vertex(x + sx, y + sy, z + sz).color(r, g, b, a);
        builder.vertex(x + sx, y + sy, z).color(r, g, b, a);

        builder.vertex(x, y, z).color(r*0.5f, g*0.5f, b*0.5f, a);
        builder.vertex(x + sx, y, z).color(r*0.5f, g*0.5f, b*0.5f, a);
        builder.vertex(x + sx, y, z + sz).color(r*0.5f, g*0.5f, b*0.5f, a);
        builder.vertex(x, y, z + sz).color(r*0.5f, g*0.5f, b*0.5f, a);

        builder.vertex(x, y, z).color(r*0.8f, g*0.8f, b*0.8f, a);
        builder.vertex(x, y + sy, z).color(r*0.8f, g*0.8f, b*0.8f, a);
        builder.vertex(x + sx, y + sy, z).color(r*0.8f, g*0.8f, b*0.8f, a);
        builder.vertex(x + sx, y, z).color(r*0.8f, g*0.8f, b*0.8f, a);

        builder.vertex(x, y, z + sz).color(r*0.8f, g*0.8f, b*0.8f, a);
        builder.vertex(x + sx, y, z + sz).color(r*0.8f, g*0.8f, b*0.8f, a);
        builder.vertex(x + sx, y + sy, z + sz).color(r*0.8f, g*0.8f, b*0.8f, a);
        builder.vertex(x, y + sy, z + sz).color(r*0.8f, g*0.8f, b*0.8f, a);

        builder.vertex(x, y, z).color(r*0.6f, g*0.6f, b*0.6f, a);
        builder.vertex(x, y, z + sz).color(r*0.6f, g*0.6f, b*0.6f, a);
        builder.vertex(x, y + sy, z + sz).color(r*0.6f, g*0.6f, b*0.6f, a);
        builder.vertex(x, y + sy, z).color(r*0.6f, g*0.6f, b*0.6f, a);

        builder.vertex(x + sx, y, z).color(r*0.6f, g*0.6f, b*0.6f, a);
        builder.vertex(x + sx, y + sy, z).color(r*0.6f, g*0.6f, b*0.6f, a);
        builder.vertex(x + sx, y + sy, z + sz).color(r*0.6f, g*0.6f, b*0.6f, a);
        builder.vertex(x + sx, y, z + sz).color(r*0.6f, g*0.6f, b*0.6f, a);
    }
}
