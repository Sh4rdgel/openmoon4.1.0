package net.optifine.config;

import net.minecraft.block.state.BlockStateBase;
import net.minecraft.src.Config;

public class MatchBlock {
    private int blockId = -1;
    private int[] metadatas = null;

    public MatchBlock(int var1) {
        this.blockId = var1;
    }

    public MatchBlock(int var1, int var2) {
        this.blockId = var1;
        if (var2 >= 0 && var2 <= 15) {
            this.metadatas = new int[]{var2};
        }
    }

    public MatchBlock(int var1, int[] var2) {
        this.blockId = var1;
        this.metadatas = var2;
    }

    public int getBlockId() {
        return this.blockId;
    }

    public int[] getMetadatas() {
        return this.metadatas;
    }

    public boolean matches(BlockStateBase inv) {
        return inv.getBlockId() == this.blockId && Matches.metadata(inv.getMetadata(), this.metadatas);
    }

    public boolean matches(int inv, int worldIn) {
        return inv == this.blockId && Matches.metadata(worldIn, this.metadatas);
    }

    public void addMetadata(int var1) {
        if (this.metadatas != null && var1 >= 0 && var1 <= 15) {
            for (int var5 : this.metadatas) {
                if (var5 == var1) {
                    return;
                }
            }

            this.metadatas = Config.addIntToArray(this.metadatas, var1);
        }
    }

    @Override
    public String toString() {
        return this.blockId + ":" + Config.arrayToString(this.metadatas);
    }
}
