package com.moon.client.core;

public interface MoonClass_d {
    int getId();

    static MoonClass_d a(int id) {
        InternalServerErrorEnum_c reason = InternalServerErrorEnum_c.getById(id);
        return reason != null ? reason : new MoonClass_dImpl_f(id);
    }
}
