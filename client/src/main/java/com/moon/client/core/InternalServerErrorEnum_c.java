package com.moon.client.core;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public enum InternalServerErrorEnum_c implements MoonClass_d {
    INTERNAL_SERVER_ERROR(2),
    RATE_LIMITED(3),
    INVALID_PACKET_VERSION(4);

    private static final Map<Integer, InternalServerErrorEnum_c> BY_ID = Arrays.stream(values())
        .collect(Collectors.toMap(InternalServerErrorEnum_c::getId, Function.identity()));
    private final int id;

    static InternalServerErrorEnum_c getById(int id) {
        return BY_ID.get(id);
    }

    InternalServerErrorEnum_c(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return this.id;
    }
}
