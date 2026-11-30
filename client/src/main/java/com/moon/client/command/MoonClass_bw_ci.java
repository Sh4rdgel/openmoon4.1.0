package com.moon.client.command;

import java.util.Arrays;
import java.util.Comparator;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.util.Tuple;

public class MoonClass_bw_ci<T extends Enum<?>> extends MoonClass_bw<T> {
    private AnnotationImpl_by cg;

    public static <T extends Enum<?>> MoonClass_bx_cb<T> d(Class<T> enumClass) {
        return new MoonClass_bx_cb<>(enumClass);
    }

    @Override
    public boolean Q(String input) {
        String[] options = this.cg.cl();
        String normalizedInput = input.toLowerCase();

        for (int i = 0; i < options.length; i++) {
            String option = options[i];
            if (option.equalsIgnoreCase(normalizedInput)) {
                this.value = this.cg().getEnumConstants()[i];
                return true;
            }
        }

        return false;
    }

    @Override
    public String R(String input) {
        String[] options = this.cg.cl();
        String normalizedInput = input.toLowerCase();
        Tuple bestMatch = Arrays.stream(options)
            .map(option -> new Tuple<>(option, FuzzySearch.ratio(normalizedInput, option.toLowerCase())))
            .max(Comparator.comparing(Tuple::getSecond))
            .orElse(null);
        return bestMatch != null ? (String)bestMatch.getFirst() : "";
    }

    public void co() {
        if (!this.cg().isAnnotationPresent(AnnotationImpl_by.class)) {
            throw new RuntimeException("Missing mapping annotation on type argument " + this.cg().getSimpleName());
        }

        this.cg = this.cg().getAnnotation(AnnotationImpl_by.class);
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
