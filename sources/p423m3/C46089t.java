package p423m3;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;

/* compiled from: GravityCompat.java */
/* renamed from: m3.t */
/* loaded from: classes.dex */
public final class C46089t {
    /* renamed from: a */
    public static void m145445a(int i14, int i15, int i16, @NonNull Rect rect, @NonNull Rect rect2, int i17) {
        Gravity.apply(i14, i15, i16, rect, rect2, i17);
    }

    /* renamed from: b */
    public static int m145446b(int i14, int i15) {
        return Gravity.getAbsoluteGravity(i14, i15);
    }
}
