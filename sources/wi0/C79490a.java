package wi0;

import java.util.concurrent.TimeUnit;

/* compiled from: Clock.java */
/* renamed from: wi0.a */
/* loaded from: classes17.dex */
public class C79490a {
    /* renamed from: a */
    public static long m250649a() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    /* renamed from: b */
    public static long m250650b() {
        return System.nanoTime();
    }

    /* renamed from: c */
    public static long m250651c() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }
}
