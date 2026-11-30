package com.moon.client.account;

import java.util.HashMap;

public class MoonClass_ak {
    public static MoonClass_aj a(String username, String secondToken, String firstToken) {
        MoonClass_aq_at accountData = new MoonClass_aq_at(firstToken, secondToken);
        accountData.name(username);
        return new MoonClass_aj(accountData, MicrosoftEnum_as.MICROSOFT);
    }

    public static MoonClass_aj i(String username) {
        return new MoonClass_aj(new MoonClass_aq(username, new HashMap<>()), MicrosoftEnum_as.CRACKED);
    }
}
