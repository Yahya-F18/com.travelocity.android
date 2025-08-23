package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p315ia.C33940d;

/* compiled from: LottieTask.java */
/* renamed from: com.airbnb.lottie.n0 */
/* loaded from: classes12.dex */
public class C8632n0<T> {

    /* renamed from: e */
    public static Executor f43713e = Executors.newCachedThreadPool();

    /* renamed from: a */
    public final Set<InterfaceC8620h0<T>> f43714a;

    /* renamed from: b */
    public final Set<InterfaceC8620h0<Throwable>> f43715b;

    /* renamed from: c */
    public final Handler f43716c;

    /* renamed from: d */
    public volatile C8628l0<T> f43717d;

    /* compiled from: LottieTask.java */
    /* renamed from: com.airbnb.lottie.n0$a */
    public class a extends FutureTask<C8628l0<T>> {
        public a(Callable<C8628l0<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                C8632n0.this.m34884j(get());
            } catch (InterruptedException | ExecutionException e14) {
                C8632n0.this.m34884j(new C8628l0(e14));
            }
        }
    }

    public C8632n0(Callable<C8628l0<T>> callable) {
        this(callable, false);
    }

    /* renamed from: a */
    public static /* synthetic */ void m34875a(C8632n0 c8632n0) {
        C8628l0<T> c8628l0 = c8632n0.f43717d;
        if (c8628l0 == null) {
            return;
        }
        if (c8628l0.m34874b() != null) {
            c8632n0.m34881g(c8628l0.m34874b());
        } else {
            c8632n0.m34879e(c8628l0.m34873a());
        }
    }

    /* renamed from: c */
    public synchronized C8632n0<T> m34877c(InterfaceC8620h0<Throwable> interfaceC8620h0) {
        try {
            C8628l0<T> c8628l0 = this.f43717d;
            if (c8628l0 != null && c8628l0.m34873a() != null) {
                interfaceC8620h0.onResult(c8628l0.m34873a());
            }
            this.f43715b.add(interfaceC8620h0);
        } catch (Throwable th4) {
            throw th4;
        }
        return this;
    }

    /* renamed from: d */
    public synchronized C8632n0<T> m34878d(InterfaceC8620h0<T> interfaceC8620h0) {
        try {
            C8628l0<T> c8628l0 = this.f43717d;
            if (c8628l0 != null && c8628l0.m34874b() != null) {
                interfaceC8620h0.onResult(c8628l0.m34874b());
            }
            this.f43714a.add(interfaceC8620h0);
        } catch (Throwable th4) {
            throw th4;
        }
        return this;
    }

    /* renamed from: e */
    public final synchronized void m34879e(Throwable th4) {
        ArrayList arrayList = new ArrayList(this.f43715b);
        if (arrayList.isEmpty()) {
            C33940d.m100967d("Lottie encountered an error but no failure listener was added:", th4);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC8620h0) it.next()).onResult(th4);
        }
    }

    /* renamed from: f */
    public final void m34880f() {
        this.f43716c.post(new Runnable() { // from class: com.airbnb.lottie.m0
            @Override // java.lang.Runnable
            public final void run() {
                C8632n0.m34875a(this.f43711d);
            }
        });
    }

    /* renamed from: g */
    public final synchronized void m34881g(T t14) {
        Iterator it = new ArrayList(this.f43714a).iterator();
        while (it.hasNext()) {
            ((InterfaceC8620h0) it.next()).onResult(t14);
        }
    }

    /* renamed from: h */
    public synchronized C8632n0<T> m34882h(InterfaceC8620h0<Throwable> interfaceC8620h0) {
        this.f43715b.remove(interfaceC8620h0);
        return this;
    }

    /* renamed from: i */
    public synchronized C8632n0<T> m34883i(InterfaceC8620h0<T> interfaceC8620h0) {
        this.f43714a.remove(interfaceC8620h0);
        return this;
    }

    /* renamed from: j */
    public final void m34884j(C8628l0<T> c8628l0) {
        if (this.f43717d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f43717d = c8628l0;
        m34880f();
    }

    public C8632n0(Callable<C8628l0<T>> callable, boolean z14) {
        this.f43714a = new LinkedHashSet(1);
        this.f43715b = new LinkedHashSet(1);
        this.f43716c = new Handler(Looper.getMainLooper());
        this.f43717d = null;
        if (!z14) {
            f43713e.execute(new a(callable));
            return;
        }
        try {
            m34884j(callable.call());
        } catch (Throwable th4) {
            m34884j(new C8628l0<>(th4));
        }
    }
}
