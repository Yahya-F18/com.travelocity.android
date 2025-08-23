package p393l;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DefaultTaskExecutor.java */
/* renamed from: l.d */
/* loaded from: classes.dex */
public class C42537d extends AbstractC42538e {

    /* renamed from: a */
    public final Object f169018a = new Object();

    /* renamed from: b */
    public final ExecutorService f169019b = Executors.newFixedThreadPool(4, new a());

    /* renamed from: c */
    public volatile Handler f169020c;

    /* compiled from: DefaultTaskExecutor.java */
    /* renamed from: l.d$a */
    public class a implements ThreadFactory {

        /* renamed from: d */
        public final AtomicInteger f169021d = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f169021d.getAndIncrement());
            return thread;
        }
    }

    /* compiled from: DefaultTaskExecutor.java */
    /* renamed from: l.d$b */
    public static class b {
        @NonNull
        /* renamed from: a */
        public static Handler m133911a(@NonNull Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @NonNull
    /* renamed from: e */
    public static Handler m133910e(@NonNull Looper looper) {
        return b.m133911a(looper);
    }

    @Override // p393l.AbstractC42538e
    /* renamed from: a */
    public void mo133907a(@NonNull Runnable runnable) {
        this.f169019b.execute(runnable);
    }

    @Override // p393l.AbstractC42538e
    /* renamed from: c */
    public boolean mo133908c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p393l.AbstractC42538e
    /* renamed from: d */
    public void mo133909d(@NonNull Runnable runnable) {
        if (this.f169020c == null) {
            synchronized (this.f169018a) {
                try {
                    if (this.f169020c == null) {
                        this.f169020c = m133910e(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f169020c.post(runnable);
    }
}
