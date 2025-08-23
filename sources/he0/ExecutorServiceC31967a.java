package he0;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: GlideExecutor.java */
/* renamed from: he0.a */
/* loaded from: classes17.dex */
public final class ExecutorServiceC31967a implements ExecutorService {

    /* renamed from: e */
    public static final long f120152e = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: f */
    public static volatile int f120153f;

    /* renamed from: d */
    public final ExecutorService f120154d;

    /* compiled from: GlideExecutor.java */
    /* renamed from: he0.a$b */
    public static final class b {

        /* renamed from: a */
        public final boolean f120155a;

        /* renamed from: b */
        public int f120156b;

        /* renamed from: c */
        public int f120157c;

        /* renamed from: d */
        @NonNull
        public final ThreadFactory f120158d = new c();

        /* renamed from: e */
        @NonNull
        public e f120159e = e.f120173d;

        /* renamed from: f */
        public String f120160f;

        /* renamed from: g */
        public long f120161g;

        public b(boolean z14) {
            this.f120155a = z14;
        }

        /* renamed from: a */
        public ExecutorServiceC31967a m94663a() {
            if (TextUtils.isEmpty(this.f120160f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f120160f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f120156b, this.f120157c, this.f120161g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f120158d, this.f120160f, this.f120159e, this.f120155a));
            if (this.f120161g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new ExecutorServiceC31967a(threadPoolExecutor);
        }

        /* renamed from: b */
        public b m94664b(String str) {
            this.f120160f = str;
            return this;
        }

        /* renamed from: c */
        public b m94665c(int i14) {
            this.f120156b = i14;
            this.f120157c = i14;
            return this;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* renamed from: he0.a$c */
    public static final class c implements ThreadFactory {

        /* compiled from: GlideExecutor.java */
        /* renamed from: he0.a$c$a */
        public class a extends Thread {
            public a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new a(runnable);
        }
    }

    /* compiled from: GlideExecutor.java */
    /* renamed from: he0.a$d */
    public static final class d implements ThreadFactory {

        /* renamed from: d */
        public final ThreadFactory f120163d;

        /* renamed from: e */
        public final String f120164e;

        /* renamed from: f */
        public final e f120165f;

        /* renamed from: g */
        public final boolean f120166g;

        /* renamed from: h */
        public final AtomicInteger f120167h = new AtomicInteger();

        /* compiled from: GlideExecutor.java */
        /* renamed from: he0.a$d$a */
        public class a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Runnable f120168d;

            public a(Runnable runnable) {
                this.f120168d = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f120166g) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f120168d.run();
                } catch (Throwable th4) {
                    d.this.f120165f.mo94666a(th4);
                }
            }
        }

        public d(ThreadFactory threadFactory, String str, e eVar, boolean z14) {
            this.f120163d = threadFactory;
            this.f120164e = str;
            this.f120165f = eVar;
            this.f120166g = z14;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread threadNewThread = this.f120163d.newThread(new a(runnable));
            threadNewThread.setName("glide-" + this.f120164e + "-thread-" + this.f120167h.getAndIncrement());
            return threadNewThread;
        }
    }

    public ExecutorServiceC31967a(ExecutorService executorService) {
        this.f120154d = executorService;
    }

    /* renamed from: a */
    public static int m94654a() {
        return m94655b() >= 4 ? 2 : 1;
    }

    /* renamed from: b */
    public static int m94655b() {
        if (f120153f == 0) {
            f120153f = Math.min(4, C31968b.m94667a());
        }
        return f120153f;
    }

    /* renamed from: c */
    public static b m94656c() {
        return new b(true).m94665c(m94654a()).m94664b(DialogElement.JSON_PROPERTY_ANIMATION);
    }

    /* renamed from: d */
    public static ExecutorServiceC31967a m94657d() {
        return m94656c().m94663a();
    }

    /* renamed from: e */
    public static b m94658e() {
        return new b(true).m94665c(1).m94664b("disk-cache");
    }

    /* renamed from: f */
    public static ExecutorServiceC31967a m94659f() {
        return m94658e().m94663a();
    }

    /* renamed from: g */
    public static b m94660g() {
        return new b(false).m94665c(m94655b()).m94664b("source");
    }

    /* renamed from: h */
    public static ExecutorServiceC31967a m94661h() {
        return m94660g().m94663a();
    }

    /* renamed from: i */
    public static ExecutorServiceC31967a m94662i() {
        return new ExecutorServiceC31967a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f120152e, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f120173d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j14, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f120154d.awaitTermination(j14, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f120154d.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f120154d.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f120154d.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f120154d.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f120154d.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f120154d.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f120154d.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f120154d.submit(runnable);
    }

    public String toString() {
        return this.f120154d.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j14, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f120154d.invokeAll(collection, j14, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j14, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f120154d.invokeAny(collection, j14, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t14) {
        return this.f120154d.submit(runnable, t14);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f120154d.submit(callable);
    }

    /* compiled from: GlideExecutor.java */
    /* renamed from: he0.a$e */
    public interface e {

        /* renamed from: a */
        public static final e f120170a = new a();

        /* renamed from: b */
        public static final e f120171b;

        /* renamed from: c */
        public static final e f120172c;

        /* renamed from: d */
        public static final e f120173d;

        /* compiled from: GlideExecutor.java */
        /* renamed from: he0.a$e$b */
        public class b implements e {
            @Override // he0.ExecutorServiceC31967a.e
            /* renamed from: a */
            public void mo94666a(Throwable th4) {
                if (th4 == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th4);
            }
        }

        /* compiled from: GlideExecutor.java */
        /* renamed from: he0.a$e$c */
        public class c implements e {
            @Override // he0.ExecutorServiceC31967a.e
            /* renamed from: a */
            public void mo94666a(Throwable th4) {
                if (th4 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th4);
                }
            }
        }

        static {
            b bVar = new b();
            f120171b = bVar;
            f120172c = new c();
            f120173d = bVar;
        }

        /* renamed from: a */
        void mo94666a(Throwable th4);

        /* compiled from: GlideExecutor.java */
        /* renamed from: he0.a$e$a */
        public class a implements e {
            @Override // he0.ExecutorServiceC31967a.e
            /* renamed from: a */
            public void mo94666a(Throwable th4) {
            }
        }
    }
}
