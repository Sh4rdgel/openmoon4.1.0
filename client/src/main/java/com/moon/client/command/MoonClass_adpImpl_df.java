package com.moon.client.command;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import com.moon.client.module.ModuleManager;
import com.moon.client.util.MoonClass_adp;
import java.util.Collection;

public class MoonClass_adpImpl_df implements MoonClass_adp {
    @Override
    public String content() {
        ModuleManager moduleManager = MoonClass_ah.aJ().ak();
        Collection<Module> modules = moduleManager.ee().values();
        int enabledCount = (int)modules.stream().filter(Module::cT).count();
        return enabledCount + "/" + modules.size() + " modules enabled";
    }
}
