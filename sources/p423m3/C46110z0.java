package p423m3;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: VelocityTrackerCompat.java */
/* renamed from: m3.z0 */
/* loaded from: classes.dex */
public final class C46110z0 {

    /* renamed from: a */
    public static Map<VelocityTracker, C46015a1> f185098a = Collections.synchronizedMap(new WeakHashMap());

    /* compiled from: VelocityTrackerCompat.java */
    /* renamed from: m3.z0$a */
    public static class a {
        /* renamed from: a */
        public static float m145472a(VelocityTracker velocityTracker, int i14) {
            return velocityTracker.getAxisVelocity(i14);
        }

        /* renamed from: b */
        public static float m145473b(VelocityTracker velocityTracker, int i14, int i15) {
            return velocityTracker.getAxisVelocity(i14, i15);
        }

        /* renamed from: c */
        public static boolean m145474c(VelocityTracker velocityTracker, int i14) {
            return velocityTracker.isAxisSupported(i14);
        }
    }

    /* renamed from: a */
    public static void m145467a(@NonNull VelocityTracker velocityTracker, @NonNull MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f185098a.containsKey(velocityTracker)) {
                f185098a.put(velocityTracker, new C46015a1());
            }
            f185098a.get(velocityTracker).m144925a(motionEvent);
        }
    }

    /* renamed from: b */
    public static void m145468b(@NonNull VelocityTracker velocityTracker, int i14) {
        m145469c(velocityTracker, i14, Float.MAX_VALUE);
    }

    /* renamed from: c */
    public static void m145469c(@NonNull VelocityTracker velocityTracker, int i14, float f14) {
        velocityTracker.computeCurrentVelocity(i14, f14);
        C46015a1 c46015a1M145471e = m145471e(velocityTracker);
        if (c46015a1M145471e != null) {
            c46015a1M145471e.m144927c(i14, f14);
        }
    }

    /* renamed from: d */
    public static float m145470d(@NonNull VelocityTracker velocityTracker, int i14) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.m145472a(velocityTracker, i14);
        }
        if (i14 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i14 == 1) {
            return velocityTracker.getYVelocity();
        }
        C46015a1 c46015a1M145471e = m145471e(velocityTracker);
        if (c46015a1M145471e != null) {
            return c46015a1M145471e.m144928d(i14);
        }
        return 0.0f;
    }

    /* renamed from: e */
    public static C46015a1 m145471e(VelocityTracker velocityTracker) {
        return f185098a.get(velocityTracker);
    }
}
