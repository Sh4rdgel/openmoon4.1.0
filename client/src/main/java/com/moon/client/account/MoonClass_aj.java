package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_aj {
    private static final Gson bi = new GsonBuilder().setPrettyPrinting().create();
    private static final TaggedLogger bj = Logger.tag("accounts/account");
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_aq data;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MicrosoftEnum_as type;

    public void aN() {
        MoonClass_an authenticator = this.type.authenticator();
        authenticator.c(this);
    }

    public JsonObject aO() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", this.type.name());
        jsonObject.add("data", bi.toJsonTree(this.data));
        return jsonObject;
    }

    public static MoonClass_aj a(JsonElement element) {
        if (element.isJsonObject()) {
            JsonObject jsonObject = element.getAsJsonObject();
            if (jsonObject.has("type") && jsonObject.has("data")) {
                MicrosoftEnum_as accountType = MicrosoftEnum_as.valueOf(jsonObject.get("type").getAsString());
                MoonClass_aq accountData = bi.fromJson(jsonObject.get("data"), accountType.dataType());
                return new MoonClass_aj(accountData, accountType);
            } else {
                bj.error("Invalid json object received to parse, continuing");
                return null;
            }
        } else {
            bj.error("Invalid json type received, continuing");
            return null;
        }
    }
}
