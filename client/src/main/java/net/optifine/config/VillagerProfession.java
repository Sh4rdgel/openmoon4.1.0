package net.optifine.config;

import net.minecraft.src.Config;

public class VillagerProfession {
    private final int profession;
    private int[] careers;

    public VillagerProfession(int var1) {
        this(var1, null);
    }

    public VillagerProfession(int var1, int var2) {
        this(var1, new int[]{var2});
    }

    public VillagerProfession(int var1, int[] var2) {
        this.profession = var1;
        this.careers = var2;
    }

    public boolean matches(int inv, int worldIn) {
        return this.profession == inv && (this.careers == null || Config.equalsOne(worldIn, this.careers));
    }

    private boolean hasCareer(int var1) {
        return this.careers != null && Config.equalsOne(var1, this.careers);
    }

    public boolean addCareer(int var1) {
        if (this.careers == null) {
            this.careers = new int[]{var1};
            return true;
        }

        if (this.hasCareer(var1)) {
            return false;
        }

        this.careers = Config.addIntToArray(this.careers, var1);
        return true;
    }

    public int getProfession() {
        return this.profession;
    }

    public int[] getCareers() {
        return this.careers;
    }

    @Override
    public String toString() {
        return this.careers == null ? this.profession + "" : this.profession + ":" + Config.arrayToString(this.careers);
    }
}
