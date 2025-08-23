package rr3;

import android.os.Looper;

/* compiled from: ThreadUtil.java */
/* renamed from: rr3.b */
/* loaded from: classes11.dex */
public final class C65913b {

    /* renamed from: a */
    public static Thread f264790a;

    /* renamed from: a */
    public static void m206906a() {
        if (!m206907b()) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
    }

    /* renamed from: b */
    public static boolean m206907b() {
        if (f264790a == null) {
            f264790a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == f264790a;
    }
}
