package nn3;

import android.annotation.SuppressLint;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kn3.C40948g;

/* compiled from: ExecutorUtils.java */
/* renamed from: nn3.h0 */
/* loaded from: classes10.dex */
public final class C55697h0 {

    /* compiled from: ExecutorUtils.java */
    /* renamed from: nn3.h0$a */
    public class a implements ThreadFactory {

        /* renamed from: d */
        public final /* synthetic */ String f220767d;

        /* renamed from: e */
        public final /* synthetic */ AtomicLong f220768e;

        /* compiled from: ExecutorUtils.java */
        /* renamed from: nn3.h0$a$a, reason: collision with other inner class name */
        public class C90008a extends AbstractRunnableC55688d {

            /* renamed from: d */
            public final /* synthetic */ Runnable f220769d;

            public C90008a(Runnable runnable) {
                this.f220769d = runnable;
            }

            @Override // nn3.AbstractRunnableC55688d
            /* renamed from: a */
            public void mo173689a() {
                this.f220769d.run();
            }
        }

        public a(String str, AtomicLong atomicLong) {
            this.f220767d = str;
            this.f220768e = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C90008a(runnable));
            threadNewThread.setName(this.f220767d + this.f220768e.getAndIncrement());
            return threadNewThread;
        }
    }

    /* compiled from: ExecutorUtils.java */
    /* renamed from: nn3.h0$b */
    public class b extends AbstractRunnableC55688d {

        /* renamed from: d */
        public final /* synthetic */ String f220771d;

        /* renamed from: e */
        public final /* synthetic */ ExecutorService f220772e;

        /* renamed from: f */
        public final /* synthetic */ long f220773f;

        /* renamed from: g */
        public final /* synthetic */ TimeUnit f220774g;

        public b(String str, ExecutorService executorService, long j14, TimeUnit timeUnit) {
            this.f220771d = str;
            this.f220772e = executorService;
            this.f220773f = j14;
            this.f220774g = timeUnit;
        }

        @Override // nn3.AbstractRunnableC55688d
        /* renamed from: a */
        public void mo173689a() {
            try {
                C40948g.m122788f().m122790b("Executing shutdown hook for " + this.f220771d);
                this.f220772e.shutdown();
                if (this.f220772e.awaitTermination(this.f220773f, this.f220774g)) {
                    return;
                }
                C40948g.m122788f().m122790b(this.f220771d + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f220772e.shutdownNow();
            } catch (InterruptedException unused) {
                C40948g.m122788f().m122790b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f220771d));
                this.f220772e.shutdownNow();
            }
        }
    }

    /* renamed from: a */
    public static void m173726a(String str, ExecutorService executorService) {
        m173727b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: b */
    public static void m173727b(String str, ExecutorService executorService, long j14, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j14, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    /* renamed from: c */
    public static ExecutorService m173728c(String str) {
        ExecutorService executorServiceM173730e = m173730e(m173729d(str), new ThreadPoolExecutor.DiscardPolicy());
        m173726a(str, executorServiceM173730e);
        return executorServiceM173730e;
    }

    /* renamed from: d */
    public static ThreadFactory m173729d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* renamed from: e */
    public static ExecutorService m173730e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
