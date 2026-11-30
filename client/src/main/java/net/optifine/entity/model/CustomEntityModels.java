package net.optifine.entity.model;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.entity.model.anim.ModelResolver;
import net.optifine.entity.model.anim.ModelUpdater;

public class CustomEntityModels {
    private static boolean active = false;
    private static Map<Class, Render> originalEntityRenderMap = null;
    private static Map<Class, TileEntitySpecialRenderer> originalTileEntityRenderMap = null;

    public static void update() {
        Map var0 = getEntityRenderMap();
        Map var1 = getTileEntityRenderMap();
        if (var0 == null) {
            Config.error("Entity render map not found, custom entity models are DISABLED.");
        } else if (var1 == null) {
            Config.error("Tile entity render map not found, custom entity models are DISABLED.");
        } else {
            active = false;
            var0.clear();
            var1.clear();
            var0.putAll(originalEntityRenderMap);
            var1.putAll(originalTileEntityRenderMap);
            if (Config.isFastRender()) {
                ResourceLocation[] var2 = getModelLocations();

                for (ResourceLocation var6 : var2) {
                    Config.warn("CustomEntityModel: " + var6.getResourcePath());
                    IEntityRenderer var7 = parseEntityRender(var6);
                    if (var7 != null) {
                        Class var8 = var7.getEntityClass();
                        if (var8 != null) {
                            if (var7 instanceof Render) {
                                var0.put(var8, (Render)var7);
                            } else if (var7 instanceof TileEntitySpecialRenderer) {
                                var1.put(var8, (TileEntitySpecialRenderer)var7);
                            } else {
                                Config.error("Unknown renderer type: " + var7.getClass().getName());
                            }

                            active = true;
                        }
                    }
                }
            }
        }
    }

    private static Map<Class, Render> getEntityRenderMap() {
        RenderManager var0 = Minecraft.getMinecraft().getRenderManager();
        Map var1 = var0.getEntityRenderMap();
        if (var1 == null) {
            return null;
        }

        if (originalEntityRenderMap == null) {
            originalEntityRenderMap = new HashMap<>(var1);
        }

        return var1;
    }

    private static Map<Class, TileEntitySpecialRenderer> getTileEntityRenderMap() {
        Map var0 = TileEntityRendererDispatcher.instance.mapSpecialRenderers;
        if (originalTileEntityRenderMap == null) {
            originalTileEntityRenderMap = new HashMap<>(var0);
        }

        return var0;
    }

    private static ResourceLocation[] getModelLocations() {
        String var0 = "optifine/cem/";
        String var1 = ".jem";
        ArrayList var2 = new ArrayList();
        String[] var3 = CustomModelRegistry.getModelNames();

        for (String var7 : var3) {
            String var8 = var0 + var7 + var1;
            ResourceLocation var9 = new ResourceLocation(var8);
            if (Config.isFromDefaultResourcePack(var9)) {
                var2.add(var9);
            }
        }

        return (ResourceLocation[])var2.toArray(new ResourceLocation[0]);
    }

    private static IEntityRenderer parseEntityRender(ResourceLocation var0) {
        try {
            JsonObject var1 = CustomEntityModelParser.loadJson(var0);
            return parseEntityRender(var1, var0.getResourcePath());
        } catch (IOException | JsonParseException var2) {
            Config.detail(var2.getClass().getName() + ": " + var2.getMessage());
            return null;
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    private static IEntityRenderer parseEntityRender(JsonObject var0, String var1) {
        CustomEntityRenderer var2 = CustomEntityModelParser.parseEntityRender(var0, var1);
        String var3 = var2.getName();
        ModelAdapter var4 = CustomModelRegistry.getModelAdapter(var3);
        checkNull(var4, "Entity not found: " + var3);
        Class var5 = var4.getEntityClass();
        checkNull(var5, "Entity class not found: " + var3);
        IEntityRenderer var6 = makeEntityRender(var4, var2);
        if (var6 == null) {
            return null;
        }

        var6.setEntityClass(var5);
        return var6;
    }

    private static IEntityRenderer makeEntityRender(ModelAdapter var0, CustomEntityRenderer var1) {
        ResourceLocation var2 = var1.getTextureLocation();
        CustomModelRenderer[] var3 = var1.getCustomModelRenderers();
        float var4 = var1.getShadowSize();
        if (var4 < 0.0F) {
            var4 = var0.getShadowSize();
        }

        ModelBase var5 = var0.makeModel();
        if (var5 == null) {
            return null;
        }

        ModelResolver var6 = new ModelResolver(var0, var5, var3);
        if (!modifyModel(var0, var5, var3, var6)) {
            return null;
        }

        IEntityRenderer var7 = var0.makeEntityRender(var5, var4);
        if (var7 == null) {
            throw new JsonParseException("Entity renderer is null, model: " + var0.getName() + ", adapter: " + var0.getClass().getName());
        }

        if (var2 != null) {
            var7.setLocationTextureCustom(var2);
        }

        return var7;
    }

    private static boolean modifyModel(ModelAdapter var0, ModelBase var1, CustomModelRenderer[] var2, ModelResolver var3) {
        for (CustomModelRenderer var7 : var2) {
            if (!modifyModel(var0, var1, var7, var3)) {
                return false;
            }
        }

        return true;
    }

    private static boolean modifyModel(ModelAdapter var0, ModelBase var1, CustomModelRenderer var2, ModelResolver var3) {
        String var4 = var2.getModelPart();
        ModelRenderer var5 = var0.getModelRenderer(var1, var4);
        if (var5 == null) {
            Config.error("Model part not found: " + var4 + ", model: " + var1);
            return false;
        }

        if (!var2.isAttach()) {
            if (var5.cubeList != null) {
                var5.cubeList.clear();
            }

            if (var5.spriteList != null) {
                var5.spriteList.clear();
            }

            if (var5.childModels != null) {
                ModelRenderer[] var6 = var0.getModelRenderers(var1);
                Set var7 = Collections.newSetFromMap(new IdentityHashMap());
                var7.addAll(Arrays.asList(var6));
                List var8 = var5.childModels;
                Iterator var9 = var8.iterator();

                while (var9.hasNext()) {
                    ModelRenderer var10 = (ModelRenderer)var9.next();
                    if (!var7.contains(var10)) {
                        var9.remove();
                    }
                }
            }
        }

        var5.addChild(var2.getModelRenderer());
        ModelUpdater var11 = var2.getModelUpdater();
        if (var11 != null) {
            var3.setThisModelRenderer(var2.getModelRenderer());
            var3.setPartModelRenderer(var5);
            if (!var11.initialize(var3)) {
                return false;
            }

            var2.getModelRenderer().setModelUpdater(var11);
        }

        return true;
    }

    private static void checkNull(Object var0, String var1) {
        if (var0 == null) {
            throw new JsonParseException(var1);
        }
    }

    public static boolean isActive() {
        return active;
    }
}
