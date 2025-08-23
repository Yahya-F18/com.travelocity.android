package rs3;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import ks3.InterfaceC41706b;
import ns3.InterfaceC56001a;

/* compiled from: ScheduledRunnable.java */
/* renamed from: rs3.h */
/* loaded from: classes11.dex */
public final class RunnableC65947h extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, InterfaceC41706b {

    /* renamed from: e */
    public static final Object f264916e = new Object();

    /* renamed from: f */
    public static final Object f264917f = new Object();

    /* renamed from: g */
    public static final Object f264918g = new Object();

    /* renamed from: h */
    public static final Object f264919h = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* renamed from: d */
    public final Runnable f264920d;

    public RunnableC65947h(Runnable runnable, InterfaceC56001a interfaceC56001a) {
        super(3);
        this.f264920d = runnable;
        lazySet(0, interfaceC56001a);
    }

    /* renamed from: a */
    public void m206986a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f264919h) {
                return;
            }
            if (obj == f264917f) {
                future.cancel(false);
                return;
            } else if (obj == f264918g) {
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

    @Override // ks3.InterfaceC41706b
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f264919h || obj5 == (obj3 = f264917f) || obj5 == (obj4 = f264918g)) {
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
            if (obj == f264919h || obj == (obj2 = f264916e) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((InterfaceC56001a) obj).mo131449b(this);
    }

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        Object obj = get(0);
        return obj == f264916e || obj == f264919h;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zCompareAndSet;
        Object obj4;
        Object obj5;
        lazySet(2, Thread.currentThread());
        try {
            this.f264920d.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != f264916e) {
                    ((InterfaceC56001a) obj4).mo131449b(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 != f264917f) {
                        return;
                    } else {
                        return;
                    }
                } while (!compareAndSet(1, obj5, f264919h));
            } catch (Throwable th4) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        obj4 = get(0);
        if (obj4 != f264916e && compareAndSet(0, obj4, f264919h) && obj4 != null) {
            ((InterfaceC56001a) obj4).mo131449b(this);
        }
        do {
            obj5 = get(1);
            if (obj5 != f264917f || obj5 == f264918g) {
                return;
            }
        } while (!compareAndSet(1, obj5, f264919h));
    }
}
