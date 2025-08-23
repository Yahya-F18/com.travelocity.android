package io.ably.lib.util;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class Multicaster<T> {
    private final List<T> members = new ArrayList();

    public Multicaster(T... tArr) {
        for (T t14 : tArr) {
            this.members.add(t14);
        }
    }

    public synchronized void add(T t14) {
        this.members.add(t14);
    }

    public synchronized void clear() {
        this.members.clear();
    }

    public synchronized List<T> getMembers() {
        return new ArrayList(this.members);
    }

    public synchronized boolean isEmpty() {
        return this.members.isEmpty();
    }

    public synchronized void remove(T t14) {
        this.members.remove(t14);
    }

    public synchronized int size() {
        return this.members.size();
    }
}
