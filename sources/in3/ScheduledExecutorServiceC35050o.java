package in3;

import in3.ScheduledFutureC35051p;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: DelegatingScheduledExecutorService.java */
/* renamed from: in3.o */
/* loaded from: classes10.dex */
public class ScheduledExecutorServiceC35050o implements ScheduledExecutorService {

    /* renamed from: d */
    public final ExecutorService f133588d;

    /* renamed from: e */
    public final ScheduledExecutorService f133589e;

    public ScheduledExecutorServiceC35050o(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f133588d = executorService;
        this.f133589e = scheduledExecutorService;
    }

    /* renamed from: d */
    public static /* synthetic */ void m104713d(Callable callable, ScheduledFutureC35051p.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e14) {
            bVar.mo104726a(e14);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m104714e(Runnable runnable, ScheduledFutureC35051p.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e14) {
            bVar.mo104726a(e14);
            throw e14;
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m104717h(Runnable runnable, ScheduledFutureC35051p.b bVar) {
        try {
            runnable.run();
        } catch (Exception e14) {
            bVar.mo104726a(e14);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m104719j(Runnable runnable, ScheduledFutureC35051p.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e14) {
            bVar.mo104726a(e14);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j14, TimeUnit timeUnit) throws InterruptedException {
        return this.f133588d.awaitTermination(j14, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f133588d.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f133588d.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f133588d.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f133588d.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f133588d.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(final Runnable runnable, final long j14, final TimeUnit timeUnit) {
        return new ScheduledFutureC35051p(new ScheduledFutureC35051p.c() { // from class: in3.c
            @Override // in3.ScheduledFutureC35051p.c
            /* renamed from: a */
            public final ScheduledFuture mo104709a(ScheduledFutureC35051p.b bVar) {
                ScheduledExecutorServiceC35050o scheduledExecutorServiceC35050o = this.f133550a;
                return scheduledExecutorServiceC35050o.f133589e.schedule(new Runnable() { // from class: in3.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC35050o.f133588d.execute(new Runnable() { // from class: in3.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC35050o.m104719j(runnable, bVar);
                            }
                        });
                    }
                }, j14, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j14, final long j15, final TimeUnit timeUnit) {
        return new ScheduledFutureC35051p(new ScheduledFutureC35051p.c() { // from class: in3.f
            @Override // in3.ScheduledFutureC35051p.c
            /* renamed from: a */
            public final ScheduledFuture mo104709a(ScheduledFutureC35051p.b bVar) {
                ScheduledExecutorServiceC35050o scheduledExecutorServiceC35050o = this.f133558a;
                return scheduledExecutorServiceC35050o.f133589e.scheduleAtFixedRate(new Runnable() { // from class: in3.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC35050o.f133588d.execute(new Runnable() { // from class: in3.d
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ScheduledExecutorServiceC35050o.m104714e(runnable, bVar);
                            }
                        });
                    }
                }, j14, j15, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j14, final long j15, final TimeUnit timeUnit) {
        return new ScheduledFutureC35051p(new ScheduledFutureC35051p.c() { // from class: in3.g
            @Override // in3.ScheduledFutureC35051p.c
            /* renamed from: a */
            public final ScheduledFuture mo104709a(ScheduledFutureC35051p.b bVar) {
                ScheduledExecutorServiceC35050o scheduledExecutorServiceC35050o = this.f133563a;
                return scheduledExecutorServiceC35050o.f133589e.scheduleWithFixedDelay(new Runnable() { // from class: in3.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC35050o.f133588d.execute(new Runnable() { // from class: in3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC35050o.m104717h(runnable, bVar);
                            }
                        });
                    }
                }, j14, j15, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f133588d.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j14, TimeUnit timeUnit) throws InterruptedException {
        return this.f133588d.invokeAll(collection, j14, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j14, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f133588d.invokeAny(collection, j14, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j14, final TimeUnit timeUnit) {
        return new ScheduledFutureC35051p(new ScheduledFutureC35051p.c() { // from class: in3.h
            @Override // in3.ScheduledFutureC35051p.c
            /* renamed from: a */
            public final ScheduledFuture mo104709a(ScheduledFutureC35051p.b bVar) {
                ScheduledExecutorServiceC35050o scheduledExecutorServiceC35050o = this.f133568a;
                return scheduledExecutorServiceC35050o.f133589e.schedule(new Callable() { // from class: in3.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return scheduledExecutorServiceC35050o.f133588d.submit(new Runnable() { // from class: in3.n
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC35050o.m104713d(callable, bVar);
                            }
                        });
                    }
                }, j14, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t14) {
        return this.f133588d.submit(runnable, t14);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f133588d.submit(runnable);
    }
}
