package rs3;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import ks3.InterfaceC41706b;
import os3.C58327a;

/* compiled from: AbstractDirectTask.java */
/* renamed from: rs3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC65940a extends AtomicReference<Future<?>> implements InterfaceC41706b {

    /* renamed from: f */
    public static final FutureTask<Void> f264872f;

    /* renamed from: g */
    public static final FutureTask<Void> f264873g;
    private static final long serialVersionUID = 1811839108042568751L;

    /* renamed from: d */
    public final Runnable f264874d;

    /* renamed from: e */
    public Thread f264875e;

    static {
        Runnable runnable = C58327a.f232111b;
        f264872f = new FutureTask<>(runnable, null);
        f264873g = new FutureTask<>(runnable, null);
    }

    public AbstractC65940a(Runnable runnable) {
        this.f264874d = runnable;
    }

    /* renamed from: a */
    public final void m206969a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f264872f) {
                return;
            }
            if (future2 == f264873g) {
                future.cancel(this.f264875e != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // ks3.InterfaceC41706b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f264872f || future == (futureTask = f264873g) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f264875e != Thread.currentThread());
    }

    @Override // ks3.InterfaceC41706b
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == f264872f || future == f264873g;
    }
}
