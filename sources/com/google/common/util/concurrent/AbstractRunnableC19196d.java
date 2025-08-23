package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC19199g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import mm3.C52609q;
import mm3.InterfaceC52600h;

/* compiled from: AbstractTransformFuture.java */
/* renamed from: com.google.common.util.concurrent.d */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC19196d<I, O, F, T> extends AbstractC19199g.a<O> implements Runnable {

    /* renamed from: d */
    public InterfaceFutureC19207o<? extends I> f63399d;

    /* renamed from: e */
    public F f63400e;

    /* compiled from: AbstractTransformFuture.java */
    /* renamed from: com.google.common.util.concurrent.d$a */
    public static final class a<I, O> extends AbstractRunnableC19196d<I, O, InterfaceC19197e<? super I, ? extends O>, InterfaceFutureC19207o<? extends O>> {
        public a(InterfaceFutureC19207o<? extends I> interfaceFutureC19207o, InterfaceC19197e<? super I, ? extends O> interfaceC19197e) {
            super(interfaceFutureC19207o, interfaceC19197e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractRunnableC19196d
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public InterfaceFutureC19207o<? extends O> mo52261f(InterfaceC19197e<? super I, ? extends O> interfaceC19197e, I i14) throws Exception {
            InterfaceFutureC19207o<? extends O> interfaceFutureC19207oApply = interfaceC19197e.apply(i14);
            C52609q.m165298s(interfaceFutureC19207oApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC19197e);
            return interfaceFutureC19207oApply;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractRunnableC19196d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo52262g(InterfaceFutureC19207o<? extends O> interfaceFutureC19207o) {
            setFuture(interfaceFutureC19207o);
        }
    }

    /* compiled from: AbstractTransformFuture.java */
    /* renamed from: com.google.common.util.concurrent.d$b */
    public static final class b<I, O> extends AbstractRunnableC19196d<I, O, InterfaceC52600h<? super I, ? extends O>, O> {
        public b(InterfaceFutureC19207o<? extends I> interfaceFutureC19207o, InterfaceC52600h<? super I, ? extends O> interfaceC52600h) {
            super(interfaceFutureC19207o, interfaceC52600h);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC19196d
        /* renamed from: g */
        public void mo52262g(O o14) {
            set(o14);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractRunnableC19196d
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public O mo52261f(InterfaceC52600h<? super I, ? extends O> interfaceC52600h, I i14) {
            return interfaceC52600h.apply(i14);
        }
    }

    public AbstractRunnableC19196d(InterfaceFutureC19207o<? extends I> interfaceFutureC19207o, F f14) {
        this.f63399d = (InterfaceFutureC19207o) C52609q.m165296q(interfaceFutureC19207o);
        this.f63400e = (F) C52609q.m165296q(f14);
    }

    /* renamed from: d */
    public static <I, O> InterfaceFutureC19207o<O> m52259d(InterfaceFutureC19207o<I> interfaceFutureC19207o, InterfaceC52600h<? super I, ? extends O> interfaceC52600h, Executor executor) {
        C52609q.m165296q(interfaceC52600h);
        b bVar = new b(interfaceFutureC19207o, interfaceC52600h);
        interfaceFutureC19207o.addListener(bVar, C19208p.m52278b(executor, bVar));
        return bVar;
    }

    /* renamed from: e */
    public static <I, O> InterfaceFutureC19207o<O> m52260e(InterfaceFutureC19207o<I> interfaceFutureC19207o, InterfaceC19197e<? super I, ? extends O> interfaceC19197e, Executor executor) {
        C52609q.m165296q(executor);
        a aVar = new a(interfaceFutureC19207o, interfaceC19197e);
        interfaceFutureC19207o.addListener(aVar, C19208p.m52278b(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public final void afterDone() {
        maybePropagateCancellationTo(this.f63399d);
        this.f63399d = null;
        this.f63400e = null;
    }

    /* renamed from: f */
    public abstract T mo52261f(F f14, I i14) throws Exception;

    /* renamed from: g */
    public abstract void mo52262g(T t14);

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public String pendingToString() {
        String str;
        InterfaceFutureC19207o<? extends I> interfaceFutureC19207o = this.f63399d;
        F f14 = this.f63400e;
        String strPendingToString = super.pendingToString();
        if (interfaceFutureC19207o != null) {
            str = "inputFuture=[" + interfaceFutureC19207o + "], ";
        } else {
            str = "";
        }
        if (f14 != null) {
            return str + "function=[" + f14 + "]";
        }
        if (strPendingToString == null) {
            return null;
        }
        return str + strPendingToString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC19207o<? extends I> interfaceFutureC19207o = this.f63399d;
        F f14 = this.f63400e;
        if ((isCancelled() | (interfaceFutureC19207o == null)) || (f14 == null)) {
            return;
        }
        this.f63399d = null;
        if (interfaceFutureC19207o.isCancelled()) {
            setFuture(interfaceFutureC19207o);
            return;
        }
        try {
            try {
                Object objMo52261f = mo52261f(f14, C19202j.m52272c(interfaceFutureC19207o));
                this.f63400e = null;
                mo52262g(objMo52261f);
            } catch (Throwable th4) {
                try {
                    C19211s.m52283b(th4);
                    setException(th4);
                } finally {
                    this.f63400e = null;
                }
            }
        } catch (Error e14) {
            setException(e14);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e15) {
            setException(e15.getCause());
        } catch (Exception e16) {
            setException(e16);
        }
    }
}
