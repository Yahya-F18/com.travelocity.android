package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import mm3.C52609q;

/* compiled from: ForwardingFluentFuture.java */
/* renamed from: com.google.common.util.concurrent.h */
/* loaded from: classes10.dex */
public final class C19200h<V> extends AbstractC19199g<V> {

    /* renamed from: d */
    public final InterfaceFutureC19207o<V> f63403d;

    public C19200h(InterfaceFutureC19207o<V> interfaceFutureC19207o) {
        this.f63403d = (InterfaceFutureC19207o) C52609q.m165296q(interfaceFutureC19207o);
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b, com.google.common.util.concurrent.InterfaceFutureC19207o
    public void addListener(Runnable runnable, Executor executor) {
        this.f63403d.addListener(runnable, executor);
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
    public boolean cancel(boolean z14) {
        return this.f63403d.cancel(z14);
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return this.f63403d.get();
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f63403d.isCancelled();
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
    public boolean isDone() {
        return this.f63403d.isDone();
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public String toString() {
        return this.f63403d.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
    public V get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f63403d.get(j14, timeUnit);
    }
}
