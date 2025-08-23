package in3;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: CustomThreadFactory.java */
/* renamed from: in3.b */
/* loaded from: classes10.dex */
public class ThreadFactoryC35037b implements ThreadFactory {

    /* renamed from: h */
    public static final ThreadFactory f133545h = Executors.defaultThreadFactory();

    /* renamed from: d */
    public final AtomicLong f133546d = new AtomicLong();

    /* renamed from: e */
    public final String f133547e;

    /* renamed from: f */
    public final int f133548f;

    /* renamed from: g */
    public final StrictMode.ThreadPolicy f133549g;

    public ThreadFactoryC35037b(String str, int i14, StrictMode.ThreadPolicy threadPolicy) {
        this.f133547e = str;
        this.f133548f = i14;
        this.f133549g = threadPolicy;
    }

    /* renamed from: a */
    public static /* synthetic */ void m104708a(ThreadFactoryC35037b threadFactoryC35037b, Runnable runnable) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(threadFactoryC35037b.f133548f);
        StrictMode.ThreadPolicy threadPolicy = threadFactoryC35037b.f133549g;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f133545h.newThread(new Runnable() { // from class: in3.a
            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                ThreadFactoryC35037b.m104708a(this.f133540d, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f133547e, Long.valueOf(this.f133546d.getAndIncrement())));
        return threadNewThread;
    }
}
