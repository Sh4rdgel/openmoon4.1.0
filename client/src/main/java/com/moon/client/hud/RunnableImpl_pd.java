package com.moon.client.hud;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RunnableImpl_pd implements Runnable {
    private final RunnableImpl_nh Bf;

    @Override
    public void run() {
        while (true) {
            this.Bf.run();
        }
    }
}
