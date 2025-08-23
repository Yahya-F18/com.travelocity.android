package p007a5;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ModernAsyncTask.java */
/* renamed from: a5.c */
/* loaded from: classes.dex */
public abstract class AbstractC0243c<Result> {

    /* renamed from: h */
    public static Handler f1134h;

    /* renamed from: e */
    public volatile e f1136e = e.PENDING;

    /* renamed from: f */
    public final AtomicBoolean f1137f = new AtomicBoolean();

    /* renamed from: g */
    public final AtomicBoolean f1138g = new AtomicBoolean();

    /* renamed from: d */
    public final FutureTask<Result> f1135d = new b(new a());

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: a5.c$a */
    public class a implements Callable<Result> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public Result call() {
            AbstractC0243c.this.f1138g.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) AbstractC0243c.this.mo706b();
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: a5.c$b */
    public class b extends FutureTask<Result> {
        public b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                AbstractC0243c.this.m716j(get());
            } catch (InterruptedException e14) {
                Log.w("AsyncTask", e14);
            } catch (CancellationException unused) {
                AbstractC0243c.this.m716j(null);
            } catch (ExecutionException e15) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e15.getCause());
            } catch (Throwable th4) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th4);
            }
        }
    }

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: a5.c$c */
    public class c implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Object f1141d;

        public c(Object obj) {
            this.f1141d = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC0243c.this.m713d(this.f1141d);
        }
    }

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: a5.c$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f1143a;

        static {
            int[] iArr = new int[e.values().length];
            f1143a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1143a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: a5.c$e */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: e */
    public static Handler m710e() {
        Handler handler;
        synchronized (AbstractC0243c.class) {
            try {
                if (f1134h == null) {
                    f1134h = new Handler(Looper.getMainLooper());
                }
                handler = f1134h;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return handler;
    }

    /* renamed from: a */
    public final boolean m711a(boolean z14) {
        this.f1137f.set(true);
        return this.f1135d.cancel(z14);
    }

    /* renamed from: b */
    public abstract Result mo706b();

    /* renamed from: c */
    public final void m712c(@NonNull Executor executor) {
        if (this.f1136e == e.PENDING) {
            this.f1136e = e.RUNNING;
            executor.execute(this.f1135d);
            return;
        }
        int i14 = d.f1143a[this.f1136e.ordinal()];
        if (i14 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i14 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* renamed from: d */
    public void m713d(Result result) {
        if (m714f()) {
            mo707g(result);
        } else {
            mo708h(result);
        }
        this.f1136e = e.FINISHED;
    }

    /* renamed from: f */
    public final boolean m714f() {
        return this.f1137f.get();
    }

    /* renamed from: i */
    public void m715i(Result result) {
        m710e().post(new c(result));
    }

    /* renamed from: j */
    public void m716j(Result result) {
        if (this.f1138g.get()) {
            return;
        }
        m715i(result);
    }

    /* renamed from: g */
    public void mo707g(Result result) {
    }

    /* renamed from: h */
    public void mo708h(Result result) {
    }
}
