package com.moon.client.core;

import java.util.Optional;
import net.hypixel.data.rank.MonthlyPackageRank;
import net.hypixel.data.rank.PackageRank;
import net.hypixel.data.rank.PlayerRank;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_r extends MoonClass_mImpl_n_s {
    private static final int M = 1;
    private PlayerRank N;
    private PackageRank O;
    private MonthlyPackageRank P;
    @Nullable
    private String prefix;

    @Internal
    public MoonClass_r(PlayerRank playerRank, PackageRank packageRank, MonthlyPackageRank monthlyPackageRank, @Nullable String prefix) {
        super(1);
        this.N = playerRank;
        this.O = packageRank;
        this.P = monthlyPackageRank;
        this.prefix = prefix;
    }

    @Internal
    public MoonClass_r(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.N = PlayerRank.getById(buffer.aa()).orElse(PlayerRank.NORMAL);
        this.O = PackageRank.getById(buffer.aa()).orElse(PackageRank.NONE);
        this.P = MonthlyPackageRank.getById(buffer.aa()).orElse(MonthlyPackageRank.NONE);
        this.prefix = buffer.b(MoonClass_ae::ab);
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.b(this.N.getId());
        buffer.b(this.O.getId());
        buffer.b(this.P.getId());
        buffer.a(this.prefix, MoonClass_ae::g);
    }

    @Override
    protected int t() {
        return 1;
    }

    public PlayerRank E() {
        return this.N;
    }

    public PackageRank F() {
        return this.O;
    }

    public MonthlyPackageRank G() {
        return this.P;
    }

    public Optional<String> H() {
        return Optional.ofNullable(this.prefix);
    }

    @Override
    public String toString() {
        return "ClientboundPlayerInfoPacket{playerRank="
            + this.N
            + ", packageRank="
            + this.O
            + ", monthlyPackageRank="
            + this.P
            + ", prefix='"
            + this.prefix
            + "'} "
            + super.toString();
    }
}
