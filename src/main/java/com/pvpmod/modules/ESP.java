package com.pvpmod.modules;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class ESP {

    private static final float FILL_R = 0.20f, FILL_G = 0.55f, FILL_B = 1.00f, FILL_A = 0.70f;
    private static final float LINE_R = 0.45f, LINE_G = 0.80f, LINE_B = 1.00f, LINE_A = 1.00f;

    public static void init() {
        WorldRenderEvents.AFTER_TRANSLUCENT.register(ESP::onWorldRender);
    }

    private static void onWorldRender(WorldRenderContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;
        MatrixStack matrices = ctx.matrixStack();
        if (matrices == null) return;
        VertexConsumerProvider provider = ctx.consumers();
        if (!(provider instanceof VertexConsumerProvider.Immediate consumers)) return;

        Vec3d cameraPos = ctx.camera().getPos();

        for (PlayerEntity player : client.world.getPlayers()) {
            if (player == client.player) continue;
            renderPlayerBox(matrices, consumers, cameraPos, player);
        }

        consumers.draw(RenderLayer.getDebugFilledBox());
        consumers.draw(RenderLayer.LINES);
    }

    private static void renderPlayerBox(MatrixStack matrices,
                                        VertexConsumerProvider.Immediate consumers,
                                        Vec3d cameraPos, PlayerEntity player) {
        Box box = player.getBoundingBox().expand(0.02);
        float x1 = (float)(box.minX - cameraPos.x), y1 = (float)(box.minY - cameraPos.y), z1 = (float)(box.minZ - cameraPos.z);
        float x2 = (float)(box.maxX - cameraPos.x), y2 = (float)(box.maxY - cameraPos.y), z2 = (float)(box.maxZ - cameraPos.z);
        Matrix4f m = matrices.peek().getPositionMatrix();

        VertexConsumer fill = consumers.getBuffer(RenderLayer.getDebugFilledBox());
        fillFace(fill, m, x1,y2,z1, x2,y2,z1, x1,y1,z1, x2,y1,z1);
        fillFace(fill, m, x2,y2,z2, x1,y2,z2, x2,y1,z2, x1,y1,z2);
        fillFace(fill, m, x1,y2,z2, x1,y2,z1, x1,y1,z2, x1,y1,z1);
        fillFace(fill, m, x2,y2,z1, x2,y2,z2, x2,y1,z1, x2,y1,z2);
        fillFace(fill, m, x1,y1,z2, x2,y1,z2, x1,y1,z1, x2,y1,z1);
        fillFace(fill, m, x1,y2,z1, x2,y2,z1, x1,y2,z2, x2,y2,z2);

        VertexConsumer lines = consumers.getBuffer(RenderLayer.LINES);
        drawLine(lines, m, x1,y1,z1, x2,y1,z1); drawLine(lines, m, x2,y1,z1, x2,y1,z2);
        drawLine(lines, m, x2,y1,z2, x1,y1,z2); drawLine(lines, m, x1,y1,z2, x1,y1,z1);
        drawLine(lines, m, x1,y2,z1, x2,y2,z1); drawLine(lines, m, x2,y2,z1, x2,y2,z2);
        drawLine(lines, m, x2,y2,z2, x1,y2,z2); drawLine(lines, m, x1,y2,z2, x1,y2,z1);
        drawLine(lines, m, x1,y1,z1, x1,y2,z1); drawLine(lines, m, x2,y1,z1, x2,y2,z1);
        drawLine(lines, m, x2,y1,z2, x2,y2,z2); drawLine(lines, m, x1,y1,z2, x1,y2,z2);
    }

    private static void fillFace(VertexConsumer c, Matrix4f m,
                                  float v0x,float v0y,float v0z, float v1x,float v1y,float v1z,
                                  float v2x,float v2y,float v2z, float v3x,float v3y,float v3z) {
        c.vertex(m,v0x,v0y,v0z).color(FILL_R,FILL_G,FILL_B,FILL_A);
        c.vertex(m,v1x,v1y,v1z).color(FILL_R,FILL_G,FILL_B,FILL_A);
        c.vertex(m,v2x,v2y,v2z).color(FILL_R,FILL_G,FILL_B,FILL_A);
        c.vertex(m,v3x,v3y,v3z).color(FILL_R,FILL_G,FILL_B,FILL_A);
    }

    private static void drawLine(VertexConsumer c, Matrix4f m,
                                  float x1,float y1,float z1, float x2,float y2,float z2) {
        float dx=x2-x1, dy=y2-y1, dz=z2-z1;
        float len=(float)Math.sqrt(dx*dx+dy*dy+dz*dz);
        if (len==0) return;
        c.vertex(m,x1,y1,z1).color(LINE_R,LINE_G,LINE_B,LINE_A).normal(dx/len,dy/len,dz/len);
        c.vertex(m,x2,y2,z2).color(LINE_R,LINE_G,LINE_B,LINE_A).normal(dx/len,dy/len,dz/len);
    }
}
