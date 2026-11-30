package com.moon.client.command;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.Module;
import java.util.Collection;
import java.util.Comparator;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class MoonClass_bw_cm extends MoonClass_bw<Module> {
    public static MoonClass_bx_cf cs() {
        return new MoonClass_bx_cf();
    }

    @Override
    public boolean Q(String input) {
        Module module = MoonClass_ah.aJ().ak().ah(input.toLowerCase());
        if (module == null) {
            return false;
        }

        this.value = module;
        return true;
    }

    @Override
    public String R(String input) {
        Collection<Module> modules = MoonClass_ah.aJ().ak().ee().eh().values();
        String query = input.toLowerCase();
        Tuple<Module, Integer> bestMatch = modules.stream()
            .map(module -> new Tuple<>(module, FuzzySearch.ratio(query, module.ec().toLowerCase())))
            .max(Comparator.comparing(Tuple::getSecond))
            .orElse(null);
        return bestMatch != null ? bestMatch.getFirst().ec().toLowerCase() : null;
    }

    @Override
    public AlwaysEnum_bz ce() {
        return AlwaysEnum_bz.ALWAYS;
    }

    @Override
    public boolean cf() {
        return false;
    }
}
