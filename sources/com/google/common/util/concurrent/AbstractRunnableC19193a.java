package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC19199g;
import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import mm3.C52609q;
import mm3.InterfaceC52600h;
import rm3.AbstractC65727a;
import rm3.C65728b;

/* compiled from: AbstractCatchingFuture.java */
/* renamed from: com.google.common.util.concurrent.a */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC19193a<V, X extends Throwable, F, T> extends AbstractC19199g.a<V> implements Runnable {

    /* renamed from: d */
    public InterfaceFutureC19207o<? extends V> f63373d;

    /* renamed from: e */
    public Class<X> f63374e;

    /* renamed from: f */
    public F f63375f;

    /* compiled from: AbstractCatchingFuture.java */
    /* renamed from: com.google.common.util.concurrent.a$a */
    public static final class a<V, X extends Throwable> extends AbstractRunnableC19193a<V, X, InterfaceC52600h<? super X, ? extends V>, V> {
        public a(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o, Class<X> cls, InterfaceC52600h<? super X, ? extends V> interfaceC52600h) {
            super(interfaceFutureC19207o, cls, interfaceC52600h);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC19193a
        /* renamed from: f */
        public void mo52246f(V v14) {
            set(v14);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractRunnableC19193a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public V mo52245e(InterfaceC52600h<? super X, ? extends V> interfaceC52600h, X x14) throws Exception {
            return interfaceC52600h.apply(x14);
        }
    }

    public AbstractRunnableC19193a(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o, Class<X> cls, F f14) {
        this.f63373d = (InterfaceFutureC19207o) C52609q.m165296q(interfaceFutureC19207o);
        this.f63374e = (Class) C52609q.m165296q(cls);
        this.f63375f = (F) C52609q.m165296q(f14);
    }

    /* renamed from: d */
    public static <V, X extends Throwable> InterfaceFutureC19207o<V> m52244d(InterfaceFutureC19207o<? extends V> interfaceFutureC19207o, Class<X> cls, InterfaceC52600h<? super X, ? extends V> interfaceC52600h, Executor executor) {
        a aVar = new a(interfaceFutureC19207o, cls, interfaceC52600h);
        interfaceFutureC19207o.addListener(aVar, C19208p.m52278b(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public final void afterDone() {
        maybePropagateCancellationTo(this.f63373d);
        this.f63373d = null;
        this.f63374e = null;
        this.f63375f = null;
    }

    /* renamed from: e */
    public abstract T mo52245e(F f14, X x14) throws Exception;

    /* renamed from: f */
    public abstract void mo52246f(T t14);

    @Override // com.google.common.util.concurrent.AbstractC19194b
    public String pendingToString() {
        String str;
        InterfaceFutureC19207o<? extends V> interfaceFutureC19207o = this.f63373d;
        Class<X> cls = this.f63374e;
        F f14 = this.f63375f;
        String strPendingToString = super.pendingToString();
        if (interfaceFutureC19207o != null) {
            str = "inputFuture=[" + interfaceFutureC19207o + "], ";
        } else {
            str = "";
        }
        if (cls == null || f14 == null) {
            if (strPendingToString == null) {
                return null;
            }
            return str + strPendingToString;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + f14 + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC19207o<? extends V> interfaceFutureC19207o = this.f63373d;
        Class<X> cls = this.f63374e;
        F f14 = this.f63375f;
        if (((f14 == null) || ((interfaceFutureC19207o == null) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r34 = (Class<X>) null;
        this.f63373d = null;
        try {
            th = interfaceFutureC19207o instanceof AbstractC65727a ? C65728b.m206032a((AbstractC65727a) interfaceFutureC19207o) : null;
        } catch (ExecutionException e14) {
            Throwable cause = e14.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + interfaceFutureC19207o.getClass() + " threw " + e14.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th4) {
            th = th4;
        }
        Object objM52272c = th == null ? C19202j.m52272c(interfaceFutureC19207o) : null;
        if (th == null) {
            set(C19209q.m52279a(objM52272c));
            return;
        }
        if (!C19211s.m52282a(th, cls)) {
            setFuture(interfaceFutureC19207o);
            return;
        }
        try {
            Object objMo52245e = mo52245e(f14, th);
            this.f63374e = null;
            this.f63375f = null;
            mo52246f(objMo52245e);
        } catch (Throwable th5) {
            try {
                C19211s.m52283b(th5);
                setException(th5);
            } finally {
                this.f63374e = null;
                this.f63375f = null;
            }
        }
    }
}
