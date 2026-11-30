package com.moon.client.module;
import lombok.Getter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class MoonClass_mg {
    @Getter
    private final List<String> pf = new ArrayList<>();
    @Getter
    private final List<String> pg = new ArrayList<>();
    @Getter
    private File ph;
    @Getter
    private File pi;

    public void h(File file) {
        this.pf.clear();
        this.pf.addAll(this.j(file));
        this.ph = file;
    }

    public void i(File file) {
        this.pg.clear();
        this.pg.addAll(this.j(file));
        this.pi = file;
    }

    public void jL() {
        if (this.ph != null && this.pi != null && this.ph.exists() && this.pi.exists()) {
            this.h(this.ph);
            this.i(this.pi);
        }
    }

    private List<String> j(File file) {
        try {
            return Files.lines(file.toPath()).toList();
        } catch (IOException exception) {
            return List.of();
        }
    }
}
