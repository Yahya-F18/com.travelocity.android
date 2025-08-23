package p423m3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;
import androidx.annotation.NonNull;

/* compiled from: PointerIconCompat.java */
/* renamed from: m3.n0 */
/* loaded from: classes.dex */
public final class C46066n0 {

    /* renamed from: a */
    public final PointerIcon f185029a;

    /* compiled from: PointerIconCompat.java */
    /* renamed from: m3.n0$a */
    public static class a {
        /* renamed from: a */
        public static PointerIcon m145346a(Bitmap bitmap, float f14, float f15) {
            return PointerIcon.create(bitmap, f14, f15);
        }

        /* renamed from: b */
        public static PointerIcon m145347b(Context context, int i14) {
            return PointerIcon.getSystemIcon(context, i14);
        }

        /* renamed from: c */
        public static PointerIcon m145348c(Resources resources, int i14) {
            return PointerIcon.load(resources, i14);
        }
    }

    public C46066n0(PointerIcon pointerIcon) {
        this.f185029a = pointerIcon;
    }

    @NonNull
    /* renamed from: b */
    public static C46066n0 m145344b(@NonNull Context context, int i14) {
        return new C46066n0(a.m145347b(context, i14));
    }

    /* renamed from: a */
    public Object m145345a() {
        return this.f185029a;
    }
}
