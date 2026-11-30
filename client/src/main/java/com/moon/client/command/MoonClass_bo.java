package com.moon.client.command;

import com.moon.client.account.MoonClass_ah;
import java.util.ArrayList;
import java.util.List;

public class MoonClass_bo {
    private final List<MoonClass_bq> bT = new ArrayList<>();

    public MoonClass_bo() {
        MoonClass_ah.aJ().aj().subscribe(new MoonClass_bp(this.bT));
    }

    public void a(MoonClass_bq binding) {
        this.bT.add(binding);
    }

    public void b(MoonClass_bq binding) {
        this.bT.remove(binding);
    }
}
