package com.moon.client.account;

import lombok.Generated;

public enum MicrosoftEnum_as {
    MICROSOFT(MoonClass_aq_at.class, new MoonClass_anImpl_ap()),
    CRACKED(MoonClass_aq.class, new AccountLoginService());

    private final Class<? extends MoonClass_aq> dataType;
    private final MoonClass_an authenticator;

    @Generated
    public Class<? extends MoonClass_aq> dataType() {
        return this.dataType;
    }

    @Generated
    public MoonClass_an authenticator() {
        return this.authenticator;
    }

    @Generated
    MicrosoftEnum_as(Class<? extends MoonClass_aq> accountDataClass, MoonClass_an accountAuthenticator) {
        this.dataType = accountDataClass;
        this.authenticator = accountAuthenticator;
    }
}
