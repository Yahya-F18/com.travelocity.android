package p334j3;

import android.os.Handler;
import android.os.Process;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p397l3.InterfaceC42819b;

/* compiled from: RequestExecutor.java */
/* renamed from: j3.h */
/* loaded from: classes.dex */
public class C36089h {

    /* compiled from: RequestExecutor.java */
    /* renamed from: j3.h$a */
    public static class a implements ThreadFactory {

        /* renamed from: d */
        public String f138402d;

        /* renamed from: e */
        public int f138403e;

        /* compiled from: RequestExecutor.java */
        /* renamed from: j3.h$a$a, reason: collision with other inner class name */
        public static class C89829a extends Thread {

            /* renamed from: d */
            public final int f138404d;

            public C89829a(Runnable runnable, String str, int i14) {
                super(runnable, str);
                this.f138404d = i14;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(this.f138404d);
                super.run();
            }
        }

        public a(@NonNull String str, int i14) {
            this.f138402d = str;
            this.f138403e = i14;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C89829a(runnable, this.f138402d, this.f138403e);
        }
    }

    /* compiled from: RequestExecutor.java */
    /* renamed from: j3.h$b */
    public static class b<T> implements Runnable {

        /* renamed from: d */
        @NonNull
        public Callable<T> f138405d;

        /* renamed from: e */
        @NonNull
        public InterfaceC42819b<T> f138406e;

        /* renamed from: f */
        @NonNull
        public Handler f138407f;

        /* compiled from: RequestExecutor.java */
        /* renamed from: j3.h$b$a */
        public class a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC42819b f138408d;

            /* renamed from: e */
            public final /* synthetic */ Object f138409e;

            public a(InterfaceC42819b interfaceC42819b, Object obj) {
                this.f138408d = interfaceC42819b;
                this.f138409e = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f138408d.accept(this.f138409e);
            }
        }

        public b(@NonNull Handler handler, @NonNull Callable<T> callable, @NonNull InterfaceC42819b<T> interfaceC42819b) {
            this.f138405d = callable;
            this.f138406e = interfaceC42819b;
            this.f138407f = handler;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            T tCall;
            try {
                tCall = this.f138405d.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f138407f.post(new a(this.f138406e, tCall));
        }
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m107999a(@NonNull String str, int i14, int i15) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i15, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i14));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: b */
    public static <T> void m108000b(@NonNull Executor executor, @NonNull Callable<T> callable, @NonNull InterfaceC42819b<T> interfaceC42819b) {
        executor.execute(new b(C36083b.m107960a(), callable, interfaceC42819b));
    }

    /* renamed from: c */
    public static <T> T m108001c(@NonNull ExecutorService executorService, @NonNull Callable<T> callable, int i14) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i14, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e14) {
            throw e14;
        } catch (ExecutionException e15) {
            throw new RuntimeException(e15);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
