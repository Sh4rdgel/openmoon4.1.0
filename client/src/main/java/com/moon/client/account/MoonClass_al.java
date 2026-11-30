package com.moon.client.account;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class MoonClass_al {
    @Getter
    private final List<MoonClass_aj> accounts = new ArrayList<>();

    public void b(MoonClass_aj account) {
        this.accounts.add(account);
    }
}
