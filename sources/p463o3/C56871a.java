package p463o3;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;

/* compiled from: PathInterpolatorCompat.java */
/* renamed from: o3.a */
/* loaded from: classes.dex */
public final class C56871a {

    /* compiled from: PathInterpolatorCompat.java */
    /* renamed from: o3.a$a */
    public static class a {
        /* renamed from: a */
        public static Interpolator m177338a(float f14, float f15) {
            return new PathInterpolator(f14, f15);
        }

        /* renamed from: b */
        public static Interpolator m177339b(float f14, float f15, float f16, float f17) {
            return new PathInterpolator(f14, f15, f16, f17);
        }

        /* renamed from: c */
        public static Interpolator m177340c(Path path) {
            return new PathInterpolator(path);
        }
    }

    @NonNull
    /* renamed from: a */
    public static Interpolator m177336a(float f14, float f15, float f16, float f17) {
        return a.m177339b(f14, f15, f16, f17);
    }

    @NonNull
    /* renamed from: b */
    public static Interpolator m177337b(@NonNull Path path) {
        return a.m177340c(path);
    }
}
