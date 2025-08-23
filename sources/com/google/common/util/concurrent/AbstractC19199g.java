package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC19194b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import mm3.InterfaceC52600h;

/* compiled from: FluentFuture.java */
/* renamed from: com.google.common.util.concurrent.g */
/* loaded from: classes10.dex */
public abstract class AbstractC19199g<V> extends AbstractC19203k<V> {

    /* compiled from: FluentFuture.java */
    /* renamed from: com.google.common.util.concurrent.g$a */
    public static abstract class a<V> extends AbstractC19199g<V> implements AbstractC19194b.i<V> {
        @Override // com.google.common.util.concurrent.AbstractC19194b, com.google.common.util.concurrent.InterfaceFutureC19207o
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final boolean cancel(boolean z14) {
            return super.cancel(z14);
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC19194b, java.util.concurrent.Future
        public final V get(long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j14, timeUnit);
        }
    }

    /* renamed from: b */
    public static <V> AbstractC19199g<V> m52267b(InterfaceFutureC19207o<V> interfaceFutureC19207o) {
        return interfaceFutureC19207o instanceof AbstractC19199g ? (AbstractC19199g) interfaceFutureC19207o : new C19200h(interfaceFutureC19207o);
    }

    /* renamed from: a */
    public final <X extends Throwable> AbstractC19199g<V> m52268a(Class<X> cls, InterfaceC52600h<? super X, ? extends V> interfaceC52600h, Executor executor) {
        return (AbstractC19199g) C19202j.m52271b(this, cls, interfaceC52600h, executor);
    }

    /* renamed from: c */
    public final <T> AbstractC19199g<T> m52269c(InterfaceC52600h<? super V, T> interfaceC52600h, Executor executor) {
        return (AbstractC19199g) C19202j.m52274e(this, interfaceC52600h, executor);
    }
}
