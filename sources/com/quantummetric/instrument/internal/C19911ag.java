package com.quantummetric.instrument.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.quantummetric.instrument.internal.C20008dt;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.quantummetric.instrument.internal.ag */
/* loaded from: classes11.dex */
public final class C19911ag {

    /* renamed from: c */
    private static Handler f66573c;

    /* renamed from: a */
    private static final ExecutorService f66571a = Executors.newFixedThreadPool(6);

    /* renamed from: b */
    private static final ExecutorService f66572b = Executors.newSingleThreadExecutor();

    /* renamed from: d */
    private static final Handler f66574d = new Handler(Looper.getMainLooper());

    /* renamed from: com.quantummetric.instrument.internal.ag$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private final Runnable f66575a;

        public a(Runnable runnable) {
            this.f66575a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f66575a.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m56193a(a aVar) {
        f66574d.removeCallbacks(aVar);
    }

    /* renamed from: b */
    public static a m56198b(Runnable runnable, int i14) {
        a aVar = new a(runnable);
        f66574d.postDelayed(aVar, i14);
        return aVar;
    }

    /* renamed from: c */
    public static void m56200c(Runnable runnable) {
        f66574d.post(new a(runnable));
    }

    /* renamed from: a */
    public static void m56194a(C20008dt.a aVar) {
        f66572b.execute(aVar);
    }

    /* renamed from: b */
    public static void m56199b(Runnable runnable) {
        if (f66573c == null) {
            HandlerThread handlerThread = new HandlerThread("HandlerThread");
            handlerThread.start();
            f66573c = new Handler(handlerThread.getLooper());
        }
        f66573c.post(new a(runnable));
    }

    /* renamed from: a */
    public static void m56195a(Runnable runnable) {
        f66571a.execute(new a(runnable));
    }

    /* renamed from: a */
    public static void m56196a(Runnable runnable, int i14) {
        if (f66573c == null) {
            HandlerThread handlerThread = new HandlerThread("HandlerThread");
            handlerThread.start();
            f66573c = new Handler(handlerThread.getLooper());
        }
        f66573c.postDelayed(new a(runnable), i14);
    }

    /* renamed from: a */
    public static boolean m56197a() {
        return Thread.currentThread().getName().equals(CommunicationCenterScreenKt.MAIN_DESTINATION);
    }
}
