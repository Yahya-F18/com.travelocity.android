package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import mm3.C52603k;
import mm3.C52609q;
import mm3.InterfaceC52600h;
import rm3.AbstractC65727a;
import rm3.C65728b;

/* compiled from: Futures.java */
/* renamed from: com.google.common.util.concurrent.j */
/* loaded from: classes10.dex */
public final class C19202j extends AbstractC19204l {

    /* compiled from: Futures.java */
    /* renamed from: com.google.common.util.concurrent.j$a */
    public static final class a<V> implements Runnable {

        /* renamed from: d */
        public final Future<V> f63404d;

        /* renamed from: e */
        public final InterfaceC19201i<? super V> f63405e;

        public a(Future<V> future, InterfaceC19201i<? super V> interfaceC19201i) {
            this.f63404d = future;
            this.f63405e = interfaceC19201i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM206032a;
            Future<V> future = this.f63404d;
            if ((future instanceof AbstractC65727a) && (thM206032a = C65728b.m206032a((AbstractC65727a) future)) != null) {
                this.f63405e.onFailure(thM206032a);
                return;
            }
            try {
                this.f63405e.onSuccess(C19202j.m52272c(this.f63404d));
            } catch (ExecutionException e14) {
                this.f63405e.onFailure(e14.getCause());
            } catch (Throwable th4) {
                this.f63405e.onFailure(th4);
            }
        }

        public String toString() {
            return C52603k.m165256c(this).m165268k(this.f63405e).toString();
        }
    }

    /* renamed from: a */
    public static <V> void m52270a(InterfaceFutureC19207o<V> interfaceFutureC19207o, InterfaceC19201i<? super V> interfaceC19201i, Executor executor) {
        C52609q.m165296q(interfaceC19201i);
        interfaceFutureC19207o.addListener(new a(interfaceFutureC19207o, interfaceC19201i), executor);
    }

    /* renamed from: b */
    public static <V, X extends Throwable> InterfaceFutureC19207o<V> m52271b(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o, Class<X> cls, InterfaceC52600h<? super X, ? extends V> interfaceC52600h, Executor executor) {
        return AbstractRunnableC19193a.m52244d(interfaceFutureC19207o, cls, interfaceC52600h, executor);
    }

    /* renamed from: c */
    public static <V> V m52272c(Future<V> future) throws ExecutionException {
        C52609q.m165305z(future.isDone(), "Future was expected to be done: %s", future);
        return (V) C19214v.m52291a(future);
    }

    /* renamed from: d */
    public static <V> InterfaceFutureC19207o<V> m52273d(V v14) {
        return v14 == null ? (InterfaceFutureC19207o<V>) C19205m.f63406e : new C19205m(v14);
    }

    /* renamed from: e */
    public static <I, O> InterfaceFutureC19207o<O> m52274e(InterfaceFutureC19207o<I> interfaceFutureC19207o, InterfaceC52600h<? super I, ? extends O> interfaceC52600h, Executor executor) {
        return AbstractRunnableC19196d.m52259d(interfaceFutureC19207o, interfaceC52600h, executor);
    }

    /* renamed from: f */
    public static <I, O> InterfaceFutureC19207o<O> m52275f(InterfaceFutureC19207o<I> interfaceFutureC19207o, InterfaceC19197e<? super I, ? extends O> interfaceC19197e, Executor executor) {
        return AbstractRunnableC19196d.m52260e(interfaceFutureC19207o, interfaceC19197e, executor);
    }
}
