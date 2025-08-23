package p423m3;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;

/* compiled from: WindowCompat.java */
/* renamed from: m3.q1 */
/* loaded from: classes.dex */
public final class C46079q1 {

    /* compiled from: WindowCompat.java */
    /* renamed from: m3.q1$a */
    public static class a {
        /* renamed from: a */
        public static void m145381a(@NonNull Window window, boolean z14) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z14 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* compiled from: WindowCompat.java */
    /* renamed from: m3.q1$b */
    public static class b {
        /* renamed from: a */
        public static void m145382a(@NonNull Window window, boolean z14) {
            window.setDecorFitsSystemWindows(z14);
        }
    }

    @NonNull
    /* renamed from: a */
    public static C46084r2 m145379a(@NonNull Window window, @NonNull View view) {
        return new C46084r2(window, view);
    }

    /* renamed from: b */
    public static void m145380b(@NonNull Window window, boolean z14) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m145382a(window, z14);
        } else {
            a.m145381a(window, z14);
        }
    }
}
