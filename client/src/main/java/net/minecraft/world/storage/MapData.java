package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec4b;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;

public class MapData extends WorldSavedData {
    public int xCenter;
    public int zCenter;
    public byte dimension;
    public byte scale;
    public byte[] colors = new byte[16384];
    public List<MapData.MapInfo> playersArrayList = Lists.newArrayList();
    private final Map<EntityPlayer, MapData.MapInfo> playersHashMap = Maps.newHashMap();
    public Map<String, Vec4b> mapDecorations = Maps.newLinkedHashMap();

    public MapData(String mapname) {
        super(mapname);
    }

    public void calculateMapCenter(double x, double z, int mapScale) {
        int i = 128 * (1 << mapScale);
        int j = MathHelper.func_154353_e((x + 64.0) / i);
        int k = MathHelper.func_154353_e((z + 64.0) / i);
        this.xCenter = j * i + i / 2 - 64;
        this.zCenter = k * i + i / 2 - 64;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        this.dimension = nbt.getByte("dimension");
        this.xCenter = nbt.getInteger("xCenter");
        this.zCenter = nbt.getInteger("zCenter");
        this.scale = nbt.getByte("scale");
        this.scale = (byte)MathHelper.clamp_int(this.scale, 0, 4);
        short width = nbt.getShort("width");
        short height = nbt.getShort("height");
        if (width == 128 && height == 128) {
            this.colors = nbt.getByteArray("colors");
        } else {
            byte[] abyte = nbt.getByteArray("colors");
            this.colors = new byte[16384];
            int i = (128 - width) / 2;
            int j = (128 - height) / 2;

            for (int i1 = 0; i1 < height; i1++) {
                int k = i1 + j;
                if (k >= 0 || k < 128) {
                    for (int k1 = 0; k1 < width; k1++) {
                        int l = k1 + i;
                        if (l >= 0 || l < 128) {
                            this.colors[l + k * 128] = abyte[k1 + i1 * width];
                        }
                    }
                }
            }
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        nbt.setByte("dimension", this.dimension);
        nbt.setInteger("xCenter", this.xCenter);
        nbt.setInteger("zCenter", this.zCenter);
        nbt.setByte("scale", this.scale);
        nbt.setShort("width", (short)128);
        nbt.setShort("height", (short)128);
        nbt.setByteArray("colors", this.colors);
    }

    public void updateVisiblePlayers(EntityPlayer player, ItemStack mapStack) {
        if (!this.playersHashMap.containsKey(player)) {
            MapData.MapInfo mapdata$mapinfo = new MapData.MapInfo(player);
            this.playersHashMap.put(player, mapdata$mapinfo);
            this.playersArrayList.add(mapdata$mapinfo);
        }

        if (!player.inventory.hasItemStack(mapStack)) {
            this.mapDecorations.remove(player.getName());
        }

        for (int i = 0; i < this.playersArrayList.size(); i++) {
            MapData.MapInfo mapdata$mapinfo1 = this.playersArrayList.get(i);
            if (!mapdata$mapinfo1.entityplayerObj.isDead && (mapdata$mapinfo1.entityplayerObj.inventory.hasItemStack(mapStack) || mapStack.isItemEnchantable())) {
                if (!mapStack.isItemEnchantable() && mapdata$mapinfo1.entityplayerObj.dimension == this.dimension) {
                    this.updateDecorations(
                        0,
                        mapdata$mapinfo1.entityplayerObj.worldObj,
                        mapdata$mapinfo1.entityplayerObj.getName(),
                        mapdata$mapinfo1.entityplayerObj.posX,
                        mapdata$mapinfo1.entityplayerObj.posZ,
                        mapdata$mapinfo1.entityplayerObj.rotationYaw
                    );
                }
            } else {
                this.playersHashMap.remove(mapdata$mapinfo1.entityplayerObj);
                this.playersArrayList.remove(mapdata$mapinfo1);
            }
        }

        if (mapStack.isItemEnchantable()) {
            EntityItemFrame entityitemframe = mapStack.getItemFrame();
            BlockPos blockpos = entityitemframe.getHangingPosition();
            this.updateDecorations(
                1, player.worldObj, "frame-" + entityitemframe.getMaxFallHeight(), blockpos.getX(), blockpos.getZ(), entityitemframe.facingDirection.getHorizontalIndex() * 90
            );
        }

        if (mapStack.isOnItemFrame() && mapStack.getTagCompound().hasKey("Decorations", 9)) {
            NBTTagList nbttaglist = mapStack.getTagCompound().getTagList("Decorations", 10);

            for (int j = 0; j < nbttaglist.tagCount(); j++) {
                NBTTagCompound nbttagcompound = nbttaglist.getCompoundTagAt(j);
                if (!this.mapDecorations.containsKey(nbttagcompound.getString("id"))) {
                    this.updateDecorations(
                        nbttagcompound.getByte("type"), player.worldObj, nbttagcompound.getString("id"), nbttagcompound.getDouble("x"), nbttagcompound.getDouble("z"), nbttagcompound.getDouble("rot")
                    );
                }
            }
        }
    }

    private void updateDecorations(int type, World worldIn, String entityIdentifier, double worldX, double worldZ, double rotation) {
        int i = 1 << this.scale;
        float f = (float)(worldX - this.xCenter) / i;
        float f1 = (float)(worldZ - this.zCenter) / i;
        byte b0 = (byte)(f * 2.0F + 0.5);
        byte b1 = (byte)(f1 * 2.0F + 0.5);
        byte b2 = 63;
        byte rotationByte;
        if (f >= -b2 && f1 >= -b2 && f <= b2 && f1 <= b2) {
            rotation += rotation < 0.0 ? -8.0 : 8.0;
            rotationByte = (byte)(rotation * 16.0 / 360.0);
            if (this.dimension < 0) {
                int k = (int)(worldIn.getWorldInfo().getWorldTime() / 10L);
                rotationByte = (byte)(k * k * 34187121 + k * 121 >> 15 & 15);
            }
        } else {
            if (Math.abs(f) >= 320.0F || Math.abs(f1) >= 320.0F) {
                this.mapDecorations.remove(entityIdentifier);
                return;
            }

            type = 6;
            rotationByte = 0;
            if (f <= -b2) {
                b0 = (byte)(b2 * 2 + 2.5);
            }

            if (f1 <= -b2) {
                b1 = (byte)(b2 * 2 + 2.5);
            }

            if (f >= b2) {
                b0 = (byte)(b2 * 2 + 1);
            }

            if (f1 >= b2) {
                b1 = (byte)(b2 * 2 + 1);
            }
        }

        this.mapDecorations.put(entityIdentifier, new Vec4b((byte)type, b0, b1, rotationByte));
    }

    public Packet getMapPacket(ItemStack mapStack, World worldIn, EntityPlayer player) {
        MapData.MapInfo mapdata$mapinfo = this.playersHashMap.get(player);
        return mapdata$mapinfo == null ? null : mapdata$mapinfo.getPacket(mapStack);
    }

    public void updateMapData(int x, int y) {
        super.markDirty();

        for (MapData.MapInfo mapdata$mapinfo : this.playersArrayList) {
            mapdata$mapinfo.update(x, y);
        }
    }

    public MapData.MapInfo getMapInfo(EntityPlayer player) {
        MapData.MapInfo mapdata$mapinfo = this.playersHashMap.get(player);
        if (mapdata$mapinfo == null) {
            mapdata$mapinfo = new MapData.MapInfo(player);
            this.playersHashMap.put(player, mapdata$mapinfo);
            this.playersArrayList.add(mapdata$mapinfo);
        }

        return mapdata$mapinfo;
    }

    public class MapInfo {
        public final EntityPlayer entityplayerObj;
        private boolean field_176105_d = true;
        private int minX = 0;
        private int minY = 0;
        private int maxX = 127;
        private int maxY = 127;
        private int field_176109_i;
        public int field_82569_d;

        public MapInfo(EntityPlayer player) {
            this.entityplayerObj = player;
        }

        public Packet getPacket(ItemStack stack) {
            if (this.field_176105_d) {
                this.field_176105_d = false;
                return new S34PacketMaps(
                    stack.getMetadata(),
                    MapData.this.scale,
                    MapData.this.mapDecorations.values(),
                    MapData.this.colors,
                    this.minX,
                    this.minY,
                    this.maxX + 1 - this.minX,
                    this.maxY + 1 - this.minY
                );
            } else {
                return this.field_176109_i++ % 5 == 0
                    ? new S34PacketMaps(stack.getMetadata(), MapData.this.scale, MapData.this.mapDecorations.values(), MapData.this.colors, 0, 0, 0, 0)
                    : null;
            }
        }

        public void update(int x, int y) {
            if (this.field_176105_d) {
                this.minX = Math.min(this.minX, x);
                this.minY = Math.min(this.minY, y);
                this.maxX = Math.max(this.maxX, x);
                this.maxY = Math.max(this.maxY, y);
            } else {
                this.field_176105_d = true;
                this.minX = x;
                this.minY = y;
                this.maxX = x;
                this.maxY = y;
            }
        }
    }
}
