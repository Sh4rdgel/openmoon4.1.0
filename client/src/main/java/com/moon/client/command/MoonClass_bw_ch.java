package com.moon.client.command;

import com.moon.client.account.MoonClass_ah;
import java.util.Collection;
import java.util.Comparator;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class MoonClass_bw_ch extends MoonClass_bw<String> {
    public static MoonClass_bx_ca cn() {
        return new MoonClass_bx_ca();
    }

    @Override
    public boolean Q(String input) {
        this.value = input;
        return true;
    }

    @Override
    public String R(String input) {
        Collection<MoonClass_db> configs = MoonClass_ah.aJ().aR().getConfigMap().values();
        Tuple<MoonClass_db, Integer> bestMatch = configs.stream()
            .map(config -> new Tuple<>(config, FuzzySearch.ratio(input, config.name())))
            .max(Comparator.comparing(Tuple::getSecond))
            .orElse(null);
        return bestMatch != null ? bestMatch.getFirst().name() : "[<text>]";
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
