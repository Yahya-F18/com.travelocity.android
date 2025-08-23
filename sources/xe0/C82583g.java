package xe0;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* compiled from: LogTime.java */
/* renamed from: xe0.g */
/* loaded from: classes17.dex */
public final class C82583g {

    /* renamed from: a */
    public static final double f340878a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: a */
    public static double m260861a(long j14) {
        return (m260862b() - j14) * f340878a;
    }

    @TargetApi(17)
    /* renamed from: b */
    public static long m260862b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
