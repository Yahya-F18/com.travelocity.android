package si0;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: CommonTaskExecutor.java */
/* renamed from: si0.a */
/* loaded from: classes17.dex */
public final class C68760a extends AbstractExecutorService {

    /* renamed from: e */
    public static final C68760a f275574e = new C68760a();

    /* renamed from: d */
    public final ScheduledExecutorService f275575d;

    /* compiled from: CommonTaskExecutor.java */
    /* renamed from: si0.a$a */
    public static class a<T> implements Runnable {

        /* renamed from: d */
        public final WeakReference<T> f275576d;

        /* renamed from: e */
        public final c<T> f275577e;

        /* renamed from: f */
        public volatile ScheduledFuture<?> f275578f = null;

        public a(c<T> cVar, T t14) {
            this.f275576d = new WeakReference<>(t14);
            this.f275577e = cVar;
        }

        /* renamed from: a */
        public void m214921a(ScheduledFuture<?> scheduledFuture) {
            this.f275578f = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            T t14 = this.f275576d.get();
            if (t14 != null) {
                this.f275577e.mo214922a(t14);
            } else if (this.f275578f != null) {
                this.f275578f.cancel(false);
            }
        }
    }

    /* compiled from: CommonTaskExecutor.java */
    /* renamed from: si0.a$b */
    public static final class b extends Thread {

        /* renamed from: d */
        public final ScheduledExecutorService f275579d;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.f275579d.shutdown();
            try {
                if (this.f275579d.awaitTermination(5L, TimeUnit.SECONDS)) {
                    return;
                }
                this.f275579d.shutdownNow();
            } catch (InterruptedException unused) {
                this.f275579d.shutdownNow();
            }
        }

        public b(ScheduledExecutorService scheduledExecutorService) {
            super("dd-exec-shutdown-hook");
            this.f275579d = scheduledExecutorService;
        }
    }

    /* compiled from: CommonTaskExecutor.java */
    /* renamed from: si0.a$c */
    public interface c<T> {
        /* renamed from: a */
        void mo214922a(T t14);
    }

    /* compiled from: CommonTaskExecutor.java */
    /* renamed from: si0.a$d */
    public static class d implements ScheduledFuture<Object> {

        /* renamed from: d */
        public final String f275580d;

        public d(String str) {
            this.f275580d = str;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return 0;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z14) {
            return false;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return null;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public Object get(long j14, TimeUnit timeUnit) {
            return null;
        }
    }

    public C68760a() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(ThreadFactoryC68762c.f275583g);
        this.f275575d = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        try {
            Runtime.getRuntime().addShutdownHook(new b(scheduledExecutorServiceNewSingleThreadScheduledExecutor));
        } catch (IllegalStateException unused) {
        }
    }

    /* renamed from: a */
    public <T> ScheduledFuture<?> m214920a(c<T> cVar, T t14, long j14, long j15, TimeUnit timeUnit, String str) {
        if (!f275574e.isShutdown()) {
            try {
                a aVar = new a(cVar, t14);
                ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = this.f275575d.scheduleWithFixedDelay(new a(cVar, t14), j14, j15, timeUnit);
                aVar.m214921a(scheduledFutureScheduleWithFixedDelay);
                return scheduledFutureScheduleWithFixedDelay;
            } catch (RejectedExecutionException unused) {
            }
        }
        return new d(str);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j14, TimeUnit timeUnit) throws InterruptedException {
        return this.f275575d.awaitTermination(j14, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f275575d.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f275575d.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f275575d.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f275575d.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f275575d.shutdownNow();
    }
}
