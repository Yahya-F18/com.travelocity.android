package mt3;

import bt3.C7014a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import tt3.C74134a;
import xs3.InterfaceC83962c;

/* compiled from: InstantPeriodicTask.java */
/* renamed from: mt3.e */
/* loaded from: classes11.dex */
public final class CallableC53191e implements Callable<Void>, InterfaceC83962c {

    /* renamed from: i */
    public static final FutureTask<Void> f213311i = new FutureTask<>(C7014a.f36613b, null);

    /* renamed from: d */
    public final Runnable f213312d;

    /* renamed from: g */
    public final ExecutorService f213315g;

    /* renamed from: h */
    public Thread f213316h;

    /* renamed from: f */
    public final AtomicReference<Future<?>> f213314f = new AtomicReference<>();

    /* renamed from: e */
    public final AtomicReference<Future<?>> f213313e = new AtomicReference<>();

    public CallableC53191e(Runnable runnable, ExecutorService executorService) {
        this.f213312d = runnable;
        this.f213315g = executorService;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f213316h = Thread.currentThread();
        try {
            this.f213312d.run();
            this.f213316h = null;
            m166895c(this.f213315g.submit(this));
            return null;
        } catch (Throwable th4) {
            this.f213316h = null;
            C74134a.m233755t(th4);
            throw th4;
        }
    }

    /* renamed from: b */
    public void m166894b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f213314f.get();
            if (future2 == f213311i) {
                future.cancel(this.f213316h != Thread.currentThread());
                return;
            }
        } while (!C76896e1.m240924a(this.f213314f, future2, future));
    }

    /* renamed from: c */
    public void m166895c(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f213313e.get();
            if (future2 == f213311i) {
                future.cancel(this.f213316h != Thread.currentThread());
                return;
            }
        } while (!C76896e1.m240924a(this.f213313e, future2, future));
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f213314f;
        FutureTask<Void> futureTask = f213311i;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f213316h != Thread.currentThread());
        }
        Future<?> andSet2 = this.f213313e.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f213316h != Thread.currentThread());
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f213314f.get() == f213311i;
    }
}
