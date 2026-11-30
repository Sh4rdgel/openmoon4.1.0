package net.minecraft.client.renderer.entity.layers;

import com.google.common.collect.Maps;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.LayerArmorBaseDoRenderLayerEvent;
import com.moon.client.misc.MoonClass_ayx;
import com.moon.client.module.impl.visual.GlintModule;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomItems;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;

public abstract class LayerArmorBase<T extends ModelBase> implements LayerRenderer<EntityLivingBase> {
    protected static final ResourceLocation ENCHANTED_ITEM_GLINT_RES = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    protected T modelLeggings;
    protected T modelArmor;
    private final RendererLivingEntity<?> renderer;
    private final float alpha = 1.0F;
    private final float colorR = 1.0F;
    private final float colorG = 1.0F;
    private final float colorB = 1.0F;
    private boolean skipRenderGlint;
    private static final Map<String, ResourceLocation> ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();
    private GlintModule glint;
    private static final ResourceLocation[][] apn = new ResourceLocation[ItemArmor.ArmorMaterial.values().length][4];

    public LayerArmorBase(RendererLivingEntity<?> rendererIn) {
        this.renderer = rendererIn;
        this.initArmor();
    }

    @Override
    public void doRenderLayer(EntityLivingBase entitylivingbaseIn, float p_177141_2_, float p_177141_3_, float partialTicks, float p_177141_5_, float p_177141_6_, float p_177141_7_, float scale) {
        LayerArmorBaseDoRenderLayerEvent event = new LayerArmorBaseDoRenderLayerEvent(entitylivingbaseIn);
        MoonClass_ah.aJ().aj().publish(event);
        if (!event.cP()) {
            int glintMask = 0;

            for (int slot = 4; slot >= 1; slot--) {
                if (this.a(entitylivingbaseIn, p_177141_2_, p_177141_3_, partialTicks, p_177141_5_, p_177141_6_, p_177141_7_, scale, slot)) {
                    glintMask |= 1 << slot;
                }
            }

            if (glintMask != 0 && !MoonClass_ayx.p(entitylivingbaseIn)) {
                this.a(entitylivingbaseIn, glintMask, p_177141_2_, p_177141_3_, partialTicks, p_177141_5_, p_177141_6_, p_177141_7_, scale);
            }
        }
    }

    private T a(EntityLivingBase entitylivingbaseIn, int armorSlot, float limbSwing, float limbSwingAmount, float partialTicks) {
        ModelBase model = this.getArmorModel(armorSlot);
        model.setModelAttributes(this.renderer.getMainModel());
        model.setLivingAnimations(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks);
        this.setModelPartVisible((T)model, armorSlot);
        return (T)model;
    }

    private void a(EntityLivingBase entitylivingbaseIn, int glintMask, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (Config.isEmissiveTextures()) {
            for (int slot = 4; slot >= 1; slot--) {
                if ((glintMask & 1 << slot) != 0) {
                    ItemStack itemstack = this.getCurrentArmor(entitylivingbaseIn, slot);
                    ModelBase model = this.a(entitylivingbaseIn, slot, limbSwing, limbSwingAmount, partialTicks);
                    if (CustomItems.renderCustomArmorEffect(entitylivingbaseIn, itemstack, model, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale)) {
                        glintMask &= ~(1 << slot);
                    }
                }
            }

            if (glintMask == 0) {
                return;
            }
        }

        this.b(entitylivingbaseIn, glintMask, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    private boolean a(EntityLivingBase entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale, int armorSlot) {
        ItemStack itemstack = this.getCurrentArmor(entitylivingbaseIn, armorSlot);
        if (itemstack != null && itemstack.getItem() instanceof ItemArmor itemarmor) {
            ModelBase t = this.getArmorModel(armorSlot);
            t.setModelAttributes(this.renderer.getMainModel());
            t.setLivingAnimations(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks);
            this.setModelPartVisible((T)t, armorSlot);
            boolean flag = this.isSlotForLeggings(armorSlot);
            if (!Config.isEmissiveTextures() || !CustomItems.bindCustomArmorTexture(itemstack, flag ? 2 : 1, null)) {
                this.renderer.bindTexture(this.getArmorResource(itemarmor, flag));
            }

            switch (itemarmor.getArmorMaterial()) {
                case LEATHER:
                    int i = itemarmor.getColor(itemstack);
                    float f = (i >> 16 & 0xFF) / 255.0F;
                    float f1 = (i >> 8 & 0xFF) / 255.0F;
                    float f2 = (i & 0xFF) / 255.0F;
                    GlStateManager.clearColor(1.0F * f, 1.0F * f1, 1.0F * f2, 1.0F);
                    t.render(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
                    if (!Config.isEmissiveTextures() || !CustomItems.bindCustomArmorTexture(itemstack, flag ? 2 : 1, "overlay")) {
                        this.renderer.bindTexture(this.a(itemarmor, flag, "overlay"));
                    }
                case CHAIN:
                case IRON:
                case GOLD:
                case DIAMOND:
                    GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
                    t.render(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            }

            return !this.skipRenderGlint && itemstack.isItemEnchanted();
        } else {
            return false;
        }
    }

    public ItemStack getCurrentArmor(EntityLivingBase entitylivingbaseIn, int armorSlot) {
        return entitylivingbaseIn.getCurrentArmor(armorSlot - 1);
    }

    public T getArmorModel(int armorSlot) {
        return this.isSlotForLeggings(armorSlot) ? this.modelLeggings : this.modelArmor;
    }

    private boolean isSlotForLeggings(int armorSlot) {
        return armorSlot == 2;
    }

    private void b(EntityLivingBase entitylivingbaseIn, int glintMask, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (Minecraft.getMinecraft().getRenderManager().renderEnchant()) {
            if (!Config.isShowGlErrors() || !Shaders.isShadowPass) {
                float f = entitylivingbaseIn.ticksExisted + partialTicks;
                this.renderer.bindTexture(ENCHANTED_ITEM_GLINT_RES);
                if (Config.isShowGlErrors()) {
                    ShadersRender.beaconBeamStartQuad2();
                }

                GlStateManager.enableBlend();
                GlStateManager.clear(514);
                GlStateManager.depthMask(false);
                float f1 = 0.5F;
                GlStateManager.clearColor(f1, f1, f1, 1.0F);
                if (this.glint == null) {
                    this.glint = MoonClass_ah.aJ().ak().f(GlintModule.class);
                }

                for (int i = 0; i < 2; i++) {
                    GlStateManager.disablePolygonOffset();
                    GlStateManager.blendFunc(768, 1);
                    if (this.glint.cT()) {
                        int glintColor = this.glint.sc.value();
                        float red = (glintColor >> 16 & 0xFF) / 255.0F;
                        float green = (glintColor >> 8 & 0xFF) / 255.0F;
                        float blue = (glintColor & 0xFF) / 255.0F;
                        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
                        GlStateManager.clearColor(red, green, blue, 1.0F);
                    } else {
                        float f2 = 0.76F;
                        GlStateManager.clearColor(0.5F * f2, 0.25F * f2, 0.8F * f2, 1.0F);
                    }

                    GlStateManager.cullFace(5890);
                    GlStateManager.loadIdentity();
                    float f3 = 0.33333334F;
                    GlStateManager.scale(f3, f3, f3);
                    GlStateManager.rotate(30.0F - i * 60.0F, 0.0F, 0.0F, 1.0F);
                    GlStateManager.translate(0.0F, f * (0.001F + i * 0.003F) * 20.0F, 0.0F);
                    GlStateManager.cullFace(5888);

                    for (int slot = 4; slot >= 1; slot--) {
                        if ((glintMask & 1 << slot) != 0) {
                            ModelBase model = this.a(entitylivingbaseIn, slot, limbSwing, limbSwingAmount, partialTicks);
                            model.render(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
                        }
                    }
                }

                GlStateManager.cullFace(5890);
                GlStateManager.loadIdentity();
                GlStateManager.cullFace(5888);
                GlStateManager.enablePolygonOffset();
                GlStateManager.depthMask(true);
                GlStateManager.clear(515);
                GlStateManager.disableBlend();
                if (Config.isShowGlErrors()) {
                    ShadersRender.beginBlockDamage();
                }
            }
        }
    }

    private ResourceLocation getArmorResource(ItemArmor p_177181_1_, boolean p_177181_2_) {
        return this.a(p_177181_1_, p_177181_2_, null);
    }

    private ResourceLocation a(ItemArmor armor, boolean isLeggings, String type) {
        if (type != null && !"overlay".equals(type)) {
            return this.getArmorResource(armor, isLeggings, type);
        }

        ResourceLocation[] textures = apn[armor.getArmorMaterial().ordinal()];
        int index = (isLeggings ? 1 : 0) | (type != null ? 2 : 0);
        ResourceLocation resourcelocation = textures[index];
        if (resourcelocation == null) {
            resourcelocation = this.getArmorResource(armor, isLeggings, type);
            textures[index] = resourcelocation;
        }

        return resourcelocation;
    }

    private ResourceLocation getArmorResource(ItemArmor p_177178_1_, boolean p_177178_2_, String p_177178_3_) {
        String s = String.format(
            "textures/models/armor/%s_layer_%d%s.png", p_177178_1_.getArmorMaterial().getName(), p_177178_2_ ? 2 : 1, p_177178_3_ == null ? "" : String.format("_%s", p_177178_3_)
        );
        ResourceLocation resourcelocation = ARMOR_TEXTURE_RES_MAP.get(s);
        if (resourcelocation == null) {
            resourcelocation = new ResourceLocation(s);
            ARMOR_TEXTURE_RES_MAP.put(s, resourcelocation);
        }

        return resourcelocation;
    }

    public abstract void initArmor();

    protected abstract void setModelPartVisible(T model, int armorSlot);

    protected T getArmorModelHook(EntityLivingBase entity, ItemStack itemStack, int slot, T model) {
        return (T)model;
    }

    public ResourceLocation getArmorResource(Entity entity, ItemStack stack, int slot, String type) {
        ItemArmor item = (ItemArmor)stack.getItem();
        String texture = item.getArmorMaterial().getName();
        String domain = "minecraft";
        int idx = texture.indexOf(58);
        if (idx != -1) {
            domain = texture.substring(0, idx);
            texture = texture.substring(idx + 1);
        }

        String s1 = String.format(
            "%s:textures/models/armor/%s_layer_%d%s.png", domain, texture, this.isSlotForLeggings(slot) ? 2 : 1, type == null ? "" : String.format("_%s", type)
        );
        ResourceLocation resourcelocation = ARMOR_TEXTURE_RES_MAP.get(s1);
        if (resourcelocation == null) {
            resourcelocation = new ResourceLocation(s1);
            ARMOR_TEXTURE_RES_MAP.put(s1, resourcelocation);
        }

        return resourcelocation;
    }
}
