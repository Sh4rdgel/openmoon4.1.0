package com.moon.client.hud;
import lombok.Getter;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MoonClass_pb {
    @Getter
    private final List<Notification> Be = new CopyOnWriteArrayList<>();

    public void a(Notification notification) {
        notification.rF();
        this.Be.add(notification);
    }

    public void b(Notification notification) {
        this.Be.remove(notification);
    }
}
