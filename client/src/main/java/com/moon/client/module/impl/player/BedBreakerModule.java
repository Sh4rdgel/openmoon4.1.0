package com.moon.client.module.impl.player;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.BlockGetPlayerRelativeBlockHardnessEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.gtEvent;
import com.moon.client.event.impl.niRenderEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sy;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yr;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.util.Color_acm;
import com.moon.client.util.MoonClass_ace;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.Vec3f;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Tuple;
import org.lwjgl.util.vector.Vector2f;

public class BedBreakerModule extends Module {
    private final MoonClass_yk_yv lh = MoonClass_yk_yv.bu("radius").a("Search Radius", 4, 1, 6, 1).yY();
    private final MoonClass_yk_yp li = MoonClass_yk_yp.bj("only-rotate-on-packet").b("Only rotate on action", true).yK();
    private final MoonClass_yk_yp lj = MoonClass_yk_yp.bj("show-swing").b("Show swing", false).yK();
    private final MoonClass_yk_yp lk = MoonClass_yk_yp.bj("packet-break").b("Packet break", true).yK();
    private final MoonClass_yk_yp ll = MoonClass_yk_yp.bj("break-block-above").b("Break surrounding (Hypixel)", true).yK();
    private final MoonClass_yk_yp lm = MoonClass_yk_yp.bj("maintain-ground-speed").b("Maintain ground speed", true).yK();
    private final MoonClass_yk_yp ln = MoonClass_yk_yp.bj("mark-breaking-block").b("Mark breaking block", true).yK();
    private final MoonClass_yk_yp lo = MoonClass_yk_yp.bj("color-by-progress").b("Color by progress", true).e(this.ln::value).yK();
    private final MoonClass_yk_yr lp = MoonClass_yk_yr.bo("progress-color").c("Progress color", -1).g(() -> !this.lo.value() && this.ln.value()).yM();
    private BlockPos lq;
    private BlockPos lr;
    private boolean ls;
    private boolean lt;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double lu;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private BlockPos lv;
    private boolean lw;
    private BlockPos lx;
    private int jS = 0;
    private boolean ly;
    private boolean lz;
    private int lA;
    private final MoonClass_ada lB = new MoonClass_ada();
    private final MoonClass_ada lC = new MoonClass_ada();

    public BedBreakerModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Override
    public void dW() {
        if (!MoonClass_ah.aJ().ak().<Module>f(AutoToolModule.class).cT()) {
            MoonClass_ace.ci("It is not recommended to use Bed Breaker without AutoTool enabled! Use at your own risk.");
        }

        this.lq = null;
        this.lr = null;
        this.ls = false;
        this.lv = null;
        this.lt = false;
        this.lz = false;
        super.dW();
    }

    @Override
    public void disable() {
        if (eb.thePlayer != null && eb.theWorld != null) {
            if (this.lt && this.lv != null) {
                this.a(this.lv, true);
            }

            if (this.lz && this.lA <= 2) {
                AutoToolModule autoTool = MoonClass_ah.aJ().ak().f(AutoToolModule.class);
                autoTool.hE();
            }

            this.lu = 0.0;
            this.lq = null;
            this.lr = null;
            this.ls = false;
            this.lv = null;
            this.lt = false;
            this.lz = false;
        }
    }

    @Subscribe
    public void b(gtEvent event) {
        if (this.lz) {
            if (this.lq != null && this.lA <= 1) {
                event.cP(true);
            }
        } else {
            if (this.lq != null) {
                event.cP(true);
            }
        }
    }

    @Subscribe
    public void a(BlockGetPlayerRelativeBlockHardnessEvent event) {
        if (this.lz && this.lv != null) {
            int bestSlot = this.a(this.lv);
            event.currentItem(bestSlot);
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            this.hF();
            if (this.lq != null) {
                if (this.lk.value()) {
                    if (!this.lz) {
                        BlockPos targetPos = this.ls ? this.lr : this.lq;
                        IBlockState targetState = eb.theWorld.getBlockState(targetPos);
                        Block targetBlock = targetState.getBlock();
                        if (targetBlock instanceof BlockAir) {
                            if (this.ls) {
                                this.lr = null;
                                this.ls = false;
                            } else {
                                this.lq = null;
                            }

                            return;
                        }

                        eb.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, targetPos, EnumFacing.UP));
                        if (this.lj.value()) {
                            eb.thePlayer.swingItem();
                        } else {
                            eb.thePlayer.sendQueue.l(new C0APacketAnimation());
                        }

                        eb.thePlayer
                            .sendQueue
                            .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, targetPos, EnumFacing.UP));
                        this.lw = true;
                        this.lv = targetPos;
                        this.lx = targetPos;
                        this.jS = 10;
                        this.lz = true;
                        this.lA = 0;
                    } else if (this.lv != null) {
                        IBlockState packetBreakingState = eb.theWorld.getBlockState(this.lv);
                        Block packetBreakingBlock = packetBreakingState.getBlock();
                        this.lu = this.lu + packetBreakingBlock.a(eb.thePlayer, eb.thePlayer.worldObj, this.lv, this.lm.value());
                        if (this.lu >= 1.0) {
                            if (packetBreakingBlock instanceof BlockAir) {
                                this.lu = 0.0;
                                this.lv = null;
                                this.lz = false;
                                if (this.ls) {
                                    this.lr = null;
                                    this.ls = false;
                                } else {
                                    this.lq = null;
                                }

                                AutoToolModule autoToolFinished = MoonClass_ah.aJ().ak().f(AutoToolModule.class);
                                autoToolFinished.hE();
                            } else if (++this.jS >= 10) {
                                eb.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, this.lv, EnumFacing.UP));
                                if (this.lj.value()) {
                                    eb.thePlayer.swingItem();
                                } else {
                                    eb.thePlayer.sendQueue.l(new C0APacketAnimation());
                                }

                                eb.thePlayer
                                    .sendQueue
                                    .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, this.lv, EnumFacing.UP));
                                this.lw = true;
                                this.jS = 0;
                                this.lA = 0;
                            }
                        }

                        if (this.lA == 1) {
                            AutoToolModule autoToolTick = MoonClass_ah.aJ().ak().f(AutoToolModule.class);
                            autoToolTick.hE();
                        }

                        this.lA++;
                    }
                } else if (!this.lt) {
                    BlockPos initialPos = this.ls ? this.lr : this.lq;
                    IBlockState initialState = eb.theWorld.getBlockState(initialPos);
                    Block initialBlock = initialState.getBlock();
                    if (initialBlock instanceof BlockAir) {
                        if (this.ls) {
                            this.lr = null;
                            this.ls = false;
                        } else {
                            this.lq = null;
                        }

                        return;
                    }

                    this.b(initialPos);
                    this.jS = 15;
                    this.ly = false;
                } else if (this.lv != null) {
                    IBlockState breakingState = eb.theWorld.getBlockState(this.lv);
                    Block breakingBlock = breakingState.getBlock();
                    this.lu = this.lu + breakingBlock.a(eb.thePlayer, eb.thePlayer.worldObj, this.lv, this.lm.value());
                    if (this.lu >= 1.0) {
                        if (breakingBlock instanceof BlockAir) {
                            this.lu = 0.0;
                            this.lv = null;
                            this.lt = false;
                            if (this.ls) {
                                this.lr = null;
                                this.ls = false;
                            } else {
                                this.lq = null;
                            }

                            AutoToolModule autoToolNormal = MoonClass_ah.aJ().ak().f(AutoToolModule.class);
                            autoToolNormal.hE();
                            this.ly = false;
                            this.jS = 15;
                        } else {
                            if (++this.jS >= 15 && this.ly) {
                                eb.thePlayer
                                    .sendQueue
                                    .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, this.lv, EnumFacing.UP));
                                this.lu = 0.0;
                                this.jS = 0;
                                this.ly = false;
                                return;
                            }

                            if (!this.ly) {
                                this.a(this.lv, false);
                                this.ly = true;
                            }
                        }
                    }
                }
            }
        } else if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && (this.lt && !this.li.value() || this.lw) && this.lx != null) {
            Vec3f eyePos = new Vec3f((float)eb.thePlayer.posX, (float)eb.thePlayer.posY + eb.thePlayer.getEyeHeight(), (float)eb.thePlayer.posZ);
            Vec3f blockCenter = new Vec3f(this.lx.getX() + 0.5F, this.lx.getY() + 0.5F, this.lx.getZ() + 0.5F);
            Vector2f rotations = this.a(eyePos, blockCenter);
            event.yaw(rotations.x);
            event.pitch(MathHelper.clamp_float(rotations.y, -90.0F, 90.0F));
            this.lw = false;
        }
    }

    @Subscribe
    public void a(niRenderEvent event) {
        float alpha = this.lB.getAaj();
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float barWidth = 150.0F;
        float barX = scaledResolution.getScaledWidth() / 2.0F - barWidth / 2.0F;
        float barY = scaledResolution.getScaledHeight() - 60 - 10.0F * alpha;
        float barHeight = 10.0F;
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        renderer.a(MoonClass_sjImpl_sq.a(barX, barY, barWidth, barHeight, 4.0F, new Color_acm(Color.BLACK.getRGB()).cs(1.0F * alpha).getRGB()));
        renderer.a(MoonClass_sjImpl_sq.a(barX, barY, Math.max(barWidth * this.lC.getAaj(), 12.0F), barHeight, 4.0F, new Color_acm(-7196417).cs(alpha).getRGB()));
        renderer.render();
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent4 event) {
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.POST) {
            if (this.ln.value() && this.lv != null) {
                GlStateManager.enableRescaleNormal();
                GlStateManager.enableBlend();
                int progressColorRgb = Color.HSBtoRGB((float)(Math.max(0.0, this.lu) / 3.0), 1.0F, 1.0F) | 0xFF000000;
                double renderPosX = eb.getRenderManager().renderPosX();
                double renderPosY = eb.getRenderManager().renderPosY();
                double renderPosZ = eb.getRenderManager().renderPosZ();
                double boxMinX = this.lv.getX() - renderPosX;
                double boxMinY = this.lv.getY() - renderPosY;
                double boxMinZ = this.lv.getZ() - renderPosZ;
                AxisAlignedBB boundingBox = new AxisAlignedBB(boxMinX, boxMinY, boxMinZ, boxMinX + 1.0, boxMinY + 1.0, boxMinZ + 1.0);
                MoonClass_qg fillRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.WORLD).tk().tm();
                MoonClass_qg outlineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.WORLD).J(1).tk().tm();
                int highlightColor = new Color_acm(this.lo.value() ? progressColorRgb : this.lp.value()).cs(0.25F).getRGB();
                fillRenderer.a(MoonClass_sjImpl_sy.a(boundingBox, highlightColor));
                outlineRenderer.a(MoonClass_sjImpl_sy.a(boundingBox, highlightColor));
                fillRenderer.render();
                outlineRenderer.render();
            }

            float alpha = this.lB.getAaj();
            if (alpha > 0.01) {
                GlStateManager.enableBlend();
                MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
                ScaledResolution scaledResolution = MoonClass_acv.getAaf();
                float barWidth = 150.0F;
                float barX = scaledResolution.getScaledWidth() / 2.0F - barWidth / 2.0F;
                float barY = scaledResolution.getScaledHeight() - 60 - 10.0F * alpha;
                float barHeight = 10.0F;
                float clampedProgress = MathHelper.clamp_float((float)this.lu, 0.0F, 1.0F);
                String progressText = String.format("%.2f%%", clampedProgress * 100.0F);
                float textWidth = font.a(progressText, 7.25F);
                if (this.lq != null) {
                    this.lC.d(clampedProgress, 0.4F);
                }

                MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
                MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
                rectRenderer.a(MoonClass_sjImpl_sq.a(barX, barY, barWidth, barHeight, 4.0F, new Color_acm(Color.BLACK.getRGB()).cs(0.4F * alpha).getRGB()));
                rectRenderer.a(MoonClass_sjImpl_sq.a(barX, barY, Math.max(barWidth * this.lC.getAaj(), 12.0F), barHeight, 4.0F, new Color_acm(-7196417).cs(alpha).getRGB()));
                font.c(
                    textRenderer,
                    progressText,
                    7.25F,
                    barX + barWidth / 2.0F - textWidth / 2.0F,
                    barY + barHeight / 2.0F - font.M(7.25F) / 2.0F + 0.5F,
                    new Color_acm(Color.WHITE.getRGB()).cs(alpha).getRGB()
                );
                rectRenderer.render();
                textRenderer.render();
            }

            this.lB.d(this.lq != null ? 1.0F : 0.0F, 0.3F);
            GlStateManager.disableRescaleNormal();
        }
    }

    private void b(BlockPos pos) {
        eb.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.START_DESTROY_BLOCK, pos, EnumFacing.UP));
        if (this.lj.value()) {
            eb.thePlayer.swingItem();
        } else {
            eb.thePlayer.sendQueue.l(new C0APacketAnimation());
        }

        Block block = eb.theWorld.getBlockState(pos).getBlock();
        boolean isNotAir = block.getMaterial() != Material.air;
        if (isNotAir && block.getPlayerRelativeBlockHardness(eb.thePlayer, eb.thePlayer.worldObj, pos) >= 1.0F) {
            eb.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP));
        } else {
            this.lv = pos;
            this.lx = pos;
            this.lt = true;
        }

        this.lu = 0.0;
        this.lw = true;
    }

    private void a(BlockPos pos, boolean abort) {
        C07PacketPlayerDigging packet = new C07PacketPlayerDigging(
            abort ? C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK : C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, pos, EnumFacing.UP
        );
        if (abort) {
            eb.thePlayer.sendQueue.l(packet);
        } else {
            eb.thePlayer.sendQueue.addToSendQueue(packet);
            this.lw = true;
        }
    }

    private void hF() {
        if (this.lq != null) {
            double currentDist = eb.thePlayer.getDistance(this.lq.getX(), this.lq.getY(), this.lq.getZ());
            if (currentDist > this.lh.value().intValue()) {
                if (this.lt && this.lv != null) {
                    this.a(this.lv, true);
                }

                this.lu = 0.0;
                this.lq = null;
                this.lr = null;
                this.ls = false;
                this.lv = null;
                this.lt = false;
                this.lz = false;
            }
        } else {
            int radius = this.lh.value();
            double playerX = eb.thePlayer.posX;
            double playerY = eb.thePlayer.posY;
            double playerZ = eb.thePlayer.posZ;

            for (int dx = -radius; dx < radius; dx++) {
                for (int dy = -radius; dy < radius; dy++) {
                    for (int dz = -radius; dz < radius; dz++) {
                        int blockX = (int)playerX + dx;
                        int blockY = (int)playerY + dy;
                        int blockZ = (int)playerZ + dz;
                        BlockPos candidatePos = new BlockPos(blockX, blockY, blockZ);
                        IBlockState blockState = eb.theWorld.getBlockState(candidatePos);
                        Block block = blockState.getBlock();
                        double distance = eb.thePlayer.getDistance(candidatePos.getX(), candidatePos.getY(), candidatePos.getZ());
                        if (distance < radius && block instanceof BlockBed) {
                            if (this.ll.value() && !this.a(candidatePos, candidatePos)) {
                                this.ls = true;
                                this.lr = this.b(candidatePos, candidatePos).getFirst();
                            }

                            this.lq = candidatePos;
                            return;
                        }
                    }
                }
            }
        }
    }

    private boolean a(BlockPos pos, BlockPos originPos) {
        BlockPos[] offsets = new BlockPos[]{new BlockPos(0, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};

        for (BlockPos offset : offsets) {
            BlockPos neighborPos = pos.subtract(offset);
            if (!neighborPos.equals(originPos)) {
                IBlockState neighborState = eb.theWorld.getBlockState(neighborPos);
                Block neighborBlock = neighborState.getBlock();
                if (neighborBlock instanceof BlockBed) {
                    boolean exposed = this.a(neighborPos, originPos);
                    if (exposed) {
                        return true;
                    }
                } else if (neighborBlock instanceof BlockAir) {
                    return true;
                }
            }
        }

        return false;
    }

    private Tuple<BlockPos, Double> b(BlockPos pos, BlockPos originPos) {
        BlockPos[] offsets = new BlockPos[]{new BlockPos(0, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1)};
        BlockPos bestPos = null;
        double bestSpeed = 0.0;

        for (BlockPos offset : offsets) {
            BlockPos neighborPos = pos.subtract(offset);
            if (!neighborPos.equals(originPos)) {
                IBlockState neighborState = eb.theWorld.getBlockState(neighborPos);
                Block neighborBlock = neighborState.getBlock();
                if (neighborBlock instanceof BlockBed) {
                    Tuple subResult = this.b(neighborPos, originPos);
                    Double subSpeed = (Double)subResult.getSecond();
                    if (subSpeed > bestSpeed) {
                        bestPos = (BlockPos)subResult.getFirst();
                        bestSpeed = subSpeed;
                    }
                } else {
                    int bestSlot = this.a(neighborPos);
                    float breakSpeed = neighborBlock.a(eb.thePlayer, eb.theWorld, neighborPos, this.lm.value(), bestSlot);
                    if (breakSpeed > bestSpeed) {
                        bestPos = neighborPos;
                        bestSpeed = breakSpeed;
                    }
                }
            }
        }

        return new Tuple<>(bestPos, bestSpeed);
    }

    private int a(BlockPos pos) {
        int bestSlot = eb.thePlayer.inventory.currentItem;
        Block block = eb.theWorld.getBlockState(pos).getBlock();
        if (block == null) {
            return bestSlot;
        }

        float bestSpeed = 1.0F;

        for (int slotIndex = 36; slotIndex < 45; slotIndex++) {
            ItemStack stack = eb.thePlayer.inventoryContainer.getSlot(slotIndex).getStack();
            if (stack != null) {
                float breakSpeed = stack.getItem().getStrVsBlock(stack, block);
                if (breakSpeed > bestSpeed) {
                    bestSlot = slotIndex - 36;
                    bestSpeed = breakSpeed;
                }
            }
        }

        return bestSlot;
    }

    private Vector2f a(Vec3f from, Vec3f to) {
        Vec3f delta = to.sub(from);
        float horizontalDist = MathHelper.sqrt_float(delta.x() * delta.x() + delta.z() * delta.z());
        float yaw = MathHelper.O(delta.z(), delta.x()) * AntiFireballModule.gz - 90.0F;
        float pitch = -MathHelper.O(delta.y(), horizontalDist) * AntiFireballModule.gz;
        return new Vector2f(yaw, pitch);
    }
}
