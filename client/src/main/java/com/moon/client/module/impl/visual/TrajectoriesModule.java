package com.moon.client.module.impl.visual;

import com.moon.client.event.impl.niRenderEvent2;
import com.moon.client.mc.Item_bqd;
import com.moon.client.mc.Item_bqh;
import com.moon.client.mc.Item_brr;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_sf;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemExpBottle;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vector3d;
import org.lwjgl.opengl.GL11;

public class TrajectoriesModule extends Module {
    private MoonClass_yk_yr hu = MoonClass_yk_yr.bo("color").c("Color", -1).yM();

    public TrajectoriesModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void a(niRenderEvent2 event) {
        EntityPlayerSP player = eb.thePlayer;
        if (eb.thePlayer.getCurrentEquippedItem() != null && this.b(eb.thePlayer.getCurrentEquippedItem().getItem())) {
            double renderPosX = eb.getRenderManager().renderPosX();
            double renderPosY = eb.getRenderManager().renderPosY();
            double renderPosZ = eb.getRenderManager().renderPosZ();
            GL11.glEnable(2848);
            MoonClass_qg lineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.WORLD).tk().J(3).tm();
            MoonClass_qg landingRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.WORLD).tk().J(3).tm();
            ItemStack heldStack = eb.thePlayer.getCurrentEquippedItem();
            float yaw = eb.thePlayer.rotationYaw;
            float pitch = eb.thePlayer.rotationPitch;
            double posX = player.lastTickPosX
                + (player.posX - player.lastTickPosX) * eb.timer.renderPartialTicks
                - MathHelper.cos((float)Math.toRadians(yaw)) * 0.16F;
            double posY = player.lastTickPosY + (player.posY - player.lastTickPosY) * eb.timer.renderPartialTicks + player.getEyeHeight() - 0.100149011612;
            double posZ = player.lastTickPosZ
                + (player.posZ - player.lastTickPosZ) * eb.timer.renderPartialTicks
                - MathHelper.sin((float)Math.toRadians(yaw)) * 0.16F;
            float initialSpeedScale = 1.0F;
            if (!(player.inventory.getCurrentItem().getItem() instanceof ItemBow)) {
                initialSpeedScale = 0.4F;
            }

            double motionX = -MathHelper.sin((float)Math.toRadians(yaw)) * MathHelper.cos((float)Math.toRadians(pitch)) * initialSpeedScale;
            double motionZ = MathHelper.cos((float)Math.toRadians(yaw)) * MathHelper.cos((float)Math.toRadians(pitch)) * initialSpeedScale;
            double motionY = -MathHelper.sin((float)Math.toRadians(pitch)) * initialSpeedScale;
            double velocityNorm = Math.sqrt(motionX * motionX + motionY * motionY + motionZ * motionZ);
            motionX /= velocityNorm;
            motionY /= velocityNorm;
            motionZ /= velocityNorm;
            float launchPower = this.a(heldStack, eb.thePlayer);
            motionX *= launchPower;
            motionY *= launchPower;
            motionZ *= launchPower;
            double gravity = this.a(player.inventory.getCurrentItem().getItem());
            Vec3 originVec = new Vec3(player.posX, player.posY + player.getEyeHeight(), player.posZ);
            float projectileSize = 0.3F;
            Vector3d landingPos = null;
            MovingObjectPosition landingHit = null;
            boolean hitEntity = false;
            boolean hasLanded = false;
            MoonClass_sf buffer = lineRenderer.Dq().Dv();
            int color = this.hu.value();

            for (int step = 0; step < 1000; step++) {
                buffer.a(posX - renderPosX, posY - renderPosY, posZ - renderPosZ).aa(color);
                lineRenderer.Dq().DI(lineRenderer.Dq().DI() + 1);
                Vec3 nextPosVec = new Vec3(posX, posY, posZ);
                landingHit = Minecraft.getMinecraft().theWorld.rayTraceBlocks(originVec, nextPosVec);
                if (landingHit != null) {
                    landingPos = new Vector3d(posX, posY, posZ);
                    hasLanded = true;
                }

                AxisAlignedBB stepBox = new AxisAlignedBB(posX - projectileSize, posY - projectileSize, posZ - projectileSize, posX + projectileSize, posY + projectileSize, posZ + projectileSize)
                    .addCoord(motionX, motionY, motionZ)
                    .expand(1.0, 1.0, 1.0);
                int minChunkX = (int)Math.floor((stepBox.minX - 2.0) / 16.0);
                int maxChunkX = (int)Math.floor((stepBox.maxX + 2.0) / 16.0);
                int minChunkZ = (int)Math.floor((stepBox.minZ - 2.0) / 16.0);
                int maxChunkZ = (int)Math.floor((stepBox.maxZ + 2.0) / 16.0);
                ArrayList entitiesInStep = new ArrayList();

                for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
                    for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                        eb.theWorld.getChunkFromChunkCoords(chunkX, chunkZ).getEntitiesWithinAABBForEntity(eb.thePlayer, stepBox, entitiesInStep, null);
                    }
                }

                for (Entity entity : (Iterable<Entity>)(Object)entitiesInStep) {
                    if (entity.canAttackWithItem() && entity != eb.thePlayer) {
                        AxisAlignedBB entityBox = entity.getCollisionBoundingBox().expand(projectileSize, projectileSize, projectileSize);
                        MovingObjectPosition intercept = entityBox.calculateIntercept(
                            new Vec3(posX, posY, posZ), new Vec3(posX + motionX, posY + motionY, posZ + motionZ)
                        );
                        if (intercept != null && !(eb.thePlayer.getDistance(posX, posY, posZ) < 3.0)) {
                            landingHit = intercept;
                            hitEntity = true;
                            hasLanded = true;
                            landingPos = new Vector3d(posX, posY, posZ);
                            break;
                        }
                    }
                }

                posX += motionX;
                posY += motionY;
                posZ += motionZ;
                motionX *= 0.99;
                motionY *= 0.99;
                motionZ *= 0.99;
                motionY -= gravity;
                if (hitEntity || hasLanded) {
                    break;
                }
            }

            if (landingPos != null) {
                buffer = landingRenderer.Dq().Dv();
                float impactX = (float)(landingPos.x - renderPosX);
                float impactY = (float)(landingPos.y - renderPosY);
                float impactZ = (float)(landingPos.z - renderPosZ);
                float outerRadius = 0.4F;
                Vector3d outerCorner1 = new Vector3d(impactX - outerRadius, impactY, impactZ - outerRadius);
                Vector3d outerCorner2 = new Vector3d(impactX - outerRadius, impactY, impactZ + outerRadius);
                Vector3d outerCorner3 = new Vector3d(impactX + outerRadius, impactY, impactZ + outerRadius);
                Vector3d outerCorner4 = new Vector3d(impactX + outerRadius, impactY, impactZ - outerRadius);
                float innerRadius = 0.2F;
                Vector3d innerCorner1 = new Vector3d(impactX - innerRadius, impactY, impactZ - innerRadius);
                Vector3d innerCorner2 = new Vector3d(impactX - innerRadius, impactY, impactZ + innerRadius);
                Vector3d innerCorner3 = new Vector3d(impactX + innerRadius, impactY, impactZ + innerRadius);
                Vector3d innerCorner4 = new Vector3d(impactX + innerRadius, impactY, impactZ - innerRadius);
                if (landingHit != null) {
                    Vector3d impactCenter = new Vector3d(impactX, impactY, impactZ);
                    switch (landingHit.sideHit.getAxis()) {
                        case X:
                            outerCorner1 = this.a(outerCorner1, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            outerCorner2 = this.a(outerCorner2, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            outerCorner3 = this.a(outerCorner3, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            outerCorner4 = this.a(outerCorner4, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            innerCorner1 = this.a(innerCorner1, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            innerCorner2 = this.a(innerCorner2, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            innerCorner3 = this.a(innerCorner3, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            innerCorner4 = this.a(innerCorner4, impactCenter, 90.0F, new Vector3d(0.0, 0.0, 1.0));
                            break;
                        case Z:
                            outerCorner1 = this.a(outerCorner1, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            outerCorner2 = this.a(outerCorner2, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            outerCorner3 = this.a(outerCorner3, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            outerCorner4 = this.a(outerCorner4, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            innerCorner1 = this.a(innerCorner1, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            innerCorner2 = this.a(innerCorner2, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            innerCorner3 = this.a(innerCorner3, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                            innerCorner4 = this.a(innerCorner4, impactCenter, 90.0F, new Vector3d(1.0, 0.0, 0.0));
                    }
                }

                buffer.a(outerCorner1.x, outerCorner1.y, outerCorner1.z).aa(color);
                buffer.a(outerCorner2.x, outerCorner2.y, outerCorner2.z).aa(color);
                buffer.a(outerCorner3.x, outerCorner3.y, outerCorner3.z).aa(color);
                buffer.a(outerCorner4.x, outerCorner4.y, outerCorner4.z).aa(color);
                buffer.a(outerCorner1.x, outerCorner1.y, outerCorner1.z).aa(color);
                buffer.a(innerCorner1.x, innerCorner1.y, innerCorner1.z).aa(color);
                buffer.a(innerCorner2.x, innerCorner2.y, innerCorner2.z).aa(color);
                buffer.a(innerCorner3.x, innerCorner3.y, innerCorner3.z).aa(color);
                buffer.a(innerCorner4.x, innerCorner4.y, innerCorner4.z).aa(color);
                buffer.a(innerCorner1.x, innerCorner1.y, innerCorner1.z).aa(color);
                buffer.a(outerCorner1.x, outerCorner1.y, outerCorner1.z).aa(color);
                buffer.a(outerCorner2.x, outerCorner2.y, outerCorner2.z).aa(color);
                buffer.a(innerCorner2.x, innerCorner2.y, innerCorner2.z).aa(color);
                buffer.a(innerCorner3.x, innerCorner3.y, innerCorner3.z).aa(color);
                buffer.a(outerCorner3.x, outerCorner3.y, outerCorner3.z).aa(color);
                buffer.a(outerCorner4.x, outerCorner4.y, outerCorner4.z).aa(color);
                buffer.a(innerCorner4.x, innerCorner4.y, innerCorner4.z).aa(color);
                landingRenderer.Dq().DI(landingRenderer.Dq().DI() + 17);
            }

            lineRenderer.render();
            landingRenderer.render();
            GL11.glDisable(2848);
        }
    }

    private float a(ItemStack stack, EntityPlayer player) {
        if (stack.getItem() instanceof ItemBow) {
            int itemInUseCount = player.getItemInUseCount();
            int chargeTicks = Items.bow.getMaxItemUseDuration(stack) - itemInUseCount;
            float arrowVelocity = ItemBow.gc(chargeTicks);
            return 3.0F * arrowVelocity;
        } else if (stack.getItem() instanceof Item_brr || stack.getItem() instanceof Item_bqh || stack.getItem() instanceof Item_bqd) {
            return 1.5F;
        } else if (stack.getItem() instanceof ItemExpBottle) {
            return 0.7F;
        } else {
            return stack.getItem() instanceof ItemPotion ? 0.5F : 0.0F;
        }
    }

    private double a(Item item) {
        return item instanceof ItemBow ? 0.05F : 0.03;
    }

    private boolean b(Item item) {
        if (item instanceof ItemBow && eb.thePlayer.getItemInUseCount() == 0) {
            return false;
        } else if (item instanceof ItemPotion && !ItemPotion.isSplash(eb.thePlayer.getCurrentEquippedItem().getItemDamage())) {
            return false;
        } else {
            return item instanceof ItemBow && !eb.thePlayer.inventory.hasItem(Items.arrow)
                ? false
                : item instanceof ItemBow
                    || item instanceof Item_brr
                    || item instanceof Item_bqd
                    || item instanceof Item_bqh
                    || item instanceof ItemPotion
                    || item instanceof ItemExpBottle;
        }
    }

    private Vector3d a(Vector3d point, Vector3d pivot, float angleDegrees, Vector3d axis) {
        double angleRadians = Math.toRadians(angleDegrees);
        double relX = point.x - pivot.x;
        double relY = point.y - pivot.y;
        double relZ = point.z - pivot.z;
        double crossX = axis.y * relZ - axis.z * relY;
        double crossY = axis.z * relX - axis.x * relZ;
        double crossZ = axis.x * relY - axis.y * relX;
        double dotProduct = axis.x * relX + axis.y * relY + axis.z * relZ;
        double rotatedX = relX * Math.cos(angleRadians) + crossX * Math.sin(angleRadians) + dotProduct * (1.0 - Math.cos(angleRadians)) * axis.x;
        double rotatedY = relY * Math.cos(angleRadians) + crossY * Math.sin(angleRadians) + dotProduct * (1.0 - Math.cos(angleRadians)) * axis.y;
        double rotatedZ = relZ * Math.cos(angleRadians) + crossZ * Math.sin(angleRadians) + dotProduct * (1.0 - Math.cos(angleRadians)) * axis.z;
        rotatedX += pivot.x;
        rotatedY += pivot.y;
        rotatedZ += pivot.z;
        return new Vector3d(rotatedX, rotatedY, rotatedZ);
    }
}
