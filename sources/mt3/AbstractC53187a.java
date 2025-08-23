package mt3;

import bt3.C7014a;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import xs3.InterfaceC83962c;

/* compiled from: AbstractDirectTask.java */
/* renamed from: mt3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC53187a extends AtomicReference<Future<?>> implements InterfaceC83962c {

    /* renamed from: g */
    public static final FutureTask<Void> f213269g;

    /* renamed from: h */
    public static final FutureTask<Void> f213270h;
    private static final long serialVersionUID = 1811839108042568751L;

    /* renamed from: d */
    public final Runnable f213271d;

    /* renamed from: e */
    public final boolean f213272e;

    /* renamed from: f */
    public Thread f213273f;

    static {
        Runnable runnable = C7014a.f36613b;
        f213269g = new FutureTask<>(runnable, null);
        f213270h = new FutureTask<>(runnable, null);
    }

    public AbstractC53187a(Runnable runnable, boolean z14) {
        this.f213271d = runnable;
        this.f213272e = z14;
    }

    /* renamed from: a */
    public final void m166881a(Future<?> future) {
        if (this.f213273f == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f213272e);
        }
    }

    /* renamed from: b */
    public final void m166882b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f213269g) {
                return;
            }
            if (future2 == f213270h) {
                m166881a(future);
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f213269g || future == (futureTask = f213270h) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        m166881a(future);
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        Future<?> future = get();
        return future == f213269g || future == f213270h;
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        String str;
        Future<?> future = get();
        if (future == f213269g) {
            str = "Finished";
        } else if (future == f213270h) {
            str = "Disposed";
        } else if (this.f213273f != null) {
            str = "Running on " + this.f213273f;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
