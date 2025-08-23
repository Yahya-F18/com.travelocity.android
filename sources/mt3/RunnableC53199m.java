package mt3;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import tt3.C74134a;
import xs3.InterfaceC83962c;
import xs3.InterfaceC83963d;

/* compiled from: ScheduledRunnable.java */
/* renamed from: mt3.m */
/* loaded from: classes11.dex */
public final class RunnableC53199m extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, InterfaceC83962c {

    /* renamed from: e */
    public static final Object f213344e = new Object();

    /* renamed from: f */
    public static final Object f213345f = new Object();

    /* renamed from: g */
    public static final Object f213346g = new Object();

    /* renamed from: h */
    public static final Object f213347h = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* renamed from: d */
    public final Runnable f213348d;

    public RunnableC53199m(Runnable runnable, InterfaceC83963d interfaceC83963d) {
        super(3);
        this.f213348d = runnable;
        lazySet(0, interfaceC83963d);
    }

    /* renamed from: a */
    public void m166909a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f213347h) {
                return;
            }
            if (obj == f213345f) {
                future.cancel(false);
                return;
            } else if (obj == f213346g) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f213347h || obj5 == (obj3 = f213345f) || obj5 == (obj4 = f213346g)) {
                break;
            }
            boolean z14 = get(2) != Thread.currentThread();
            if (z14) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z14);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f213347h || obj == (obj2 = f213344e) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((InterfaceC83963d) obj).mo25120c(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        Object obj = get(0);
        return obj == f213344e || obj == f213347h;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.f213348d.run();
            Object obj3 = get(0);
            if (obj3 != f213344e && compareAndSet(0, obj3, f213347h) && obj3 != null) {
                ((InterfaceC83963d) obj3).mo25120c(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == f213345f || obj2 == f213346g) {
                    break;
                }
            } while (!compareAndSet(1, obj2, f213347h));
            lazySet(2, null);
        } catch (Throwable th4) {
            try {
                C74134a.m233755t(th4);
                throw th4;
            } catch (Throwable th5) {
                Object obj4 = get(0);
                if (obj4 != f213344e && compareAndSet(0, obj4, f213347h) && obj4 != null) {
                    ((InterfaceC83963d) obj4).mo25120c(this);
                }
                do {
                    obj = get(1);
                    if (obj == f213345f || obj == f213346g) {
                        break;
                    }
                } while (!compareAndSet(1, obj, f213347h));
                lazySet(2, null);
                throw th5;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public String toString() {
        String str;
        Object obj = get(1);
        if (obj == f213347h) {
            str = "Finished";
        } else if (obj == f213345f) {
            str = "Disposed(Sync)";
        } else if (obj == f213346g) {
            str = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            if (obj2 == null) {
                str = "Waiting";
            } else {
                str = "Running on " + obj2;
            }
        }
        return RunnableC53199m.class.getSimpleName() + "[" + str + "]";
    }
}
