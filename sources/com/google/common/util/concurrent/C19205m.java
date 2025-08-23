package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import mm3.C52609q;

/* compiled from: ImmediateFuture.java */
/* renamed from: com.google.common.util.concurrent.m */
/* loaded from: classes10.dex */
public class C19205m<V> implements InterfaceFutureC19207o<V> {

    /* renamed from: e */
    public static final InterfaceFutureC19207o<?> f63406e = new C19205m(null);

    /* renamed from: f */
    public static final C19206n f63407f = new C19206n(C19205m.class);

    /* renamed from: d */
    public final V f63408d;

    public C19205m(V v14) {
        this.f63408d = v14;
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC19207o
    public void addListener(Runnable runnable, Executor executor) {
        C52609q.m165297r(runnable, "Runnable was null.");
        C52609q.m165297r(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e14) {
            f63407f.m52276a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e14);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z14) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.f63408d;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f63408d + "]]";
    }

    @Override // java.util.concurrent.Future
    public V get(long j14, TimeUnit timeUnit) throws ExecutionException {
        C52609q.m165296q(timeUnit);
        return get();
    }
}
