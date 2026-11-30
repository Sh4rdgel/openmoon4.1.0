package com.moon.client.command;

import com.moon.events.EventBus;
import com.moon.events.priority.PrioritySet;
import com.moon.events.subscription.Subscription;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class EventBus_dg<T> extends EventBus<T> {
    private static final Subscription<?>[] cN = new Subscription[0];
    private final ConcurrentHashMap<Class<?>, Subscription<T>[]> cO = new ConcurrentHashMap<>();

    @Override
    public synchronized void subscribe(Object subscriber) {
        super.subscribe(subscriber);
        this.cO.clear();
    }

    @Override
    public synchronized void unsubscribe(Object subscriber) {
        super.unsubscribe(subscriber);
        this.cO.clear();
    }

    @Override
    public void publish(T event) {
        Class eventClass = event.getClass();
        Subscription[] cachedSubscriptions = this.cO.get(eventClass);
        if (cachedSubscriptions == null) {
            cachedSubscriptions = this.e(eventClass);
        }

        for (Subscription subscription : cachedSubscriptions) {
            subscription.receive(event);
        }
    }

    private synchronized Subscription<T>[] e(Class<?> eventClass) {
        Subscription<T>[] cached = this.cO.get(eventClass);
        if (cached != null) {
            return cached;
        }

        PrioritySet<Subscription<T>> prioritySet = this.subscriptions.get(eventClass);
        Subscription<T>[] resolved;
        if (prioritySet != null && !prioritySet.isEmpty()) {
            List<Subscription<T>> list = new ArrayList<>(prioritySet.size());

            for (Subscription<T> subscription : prioritySet) {
                list.add(subscription);
            }

            resolved = (Subscription<T>[])list.toArray(cN);
        } else {
            resolved = (Subscription<T>[])cN;
        }

        this.cO.put(eventClass, resolved);
        return resolved;
    }
}
