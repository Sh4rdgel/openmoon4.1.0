package net.optifine.shaders;

import java.util.ArrayList;
import java.util.HashSet;
import net.minecraft.src.Config;
import net.optifine.config.MatchBlock;

public class BlockAlias {
    private final int blockAliasId;
    private final MatchBlock[] matchBlocks;

    public BlockAlias(int var1, MatchBlock[] var2) {
        this.blockAliasId = var1;
        this.matchBlocks = var2;
    }

    public int getBlockAliasId() {
        return this.blockAliasId;
    }

    public boolean matches(int inv, int worldIn) {
        for (MatchBlock var6 : this.matchBlocks) {
            if (var6.matches(inv, worldIn)) {
                return true;
            }
        }

        return false;
    }

    public int[] getMatchBlockIds() {
        HashSet var1 = new HashSet();

        for (MatchBlock var5 : this.matchBlocks) {
            int var6 = var5.getBlockId();
            var1.add(var6);
        }

        Integer[] var7 = (Integer[])var1.toArray(new Integer[0]);
        return Config.toPrimitive(var7);
    }

    public MatchBlock[] getMatchBlocks(int var1) {
        ArrayList var2 = new ArrayList();

        for (MatchBlock var6 : this.matchBlocks) {
            if (var6.getBlockId() == var1) {
                var2.add(var6);
            }
        }

        return (MatchBlock[])var2.toArray(new MatchBlock[0]);
    }

    @Override
    public String toString() {
        return "block." + this.blockAliasId + "=" + Config.arrayToString(this.matchBlocks);
    }
}
