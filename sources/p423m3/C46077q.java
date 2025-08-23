package p423m3;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import androidx.annotation.NonNull;
import java.util.List;
import p052c3.C7442c;
import p397l3.C42821d;

/* compiled from: DisplayCutoutCompat.java */
/* renamed from: m3.q */
/* loaded from: classes.dex */
public final class C46077q {

    /* renamed from: a */
    public final DisplayCutout f185041a;

    /* compiled from: DisplayCutoutCompat.java */
    /* renamed from: m3.q$a */
    public static class a {
        /* renamed from: a */
        public static DisplayCutout m145365a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        /* renamed from: b */
        public static List<Rect> m145366b(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        /* renamed from: c */
        public static int m145367c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        /* renamed from: d */
        public static int m145368d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        /* renamed from: e */
        public static int m145369e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        /* renamed from: f */
        public static int m145370f(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    /* compiled from: DisplayCutoutCompat.java */
    /* renamed from: m3.q$b */
    public static class b {
        /* renamed from: a */
        public static DisplayCutout m145371a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        /* renamed from: b */
        public static Insets m145372b(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    public C46077q(DisplayCutout displayCutout) {
        this.f185041a = displayCutout;
    }

    /* renamed from: f */
    public static C46077q m145359f(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C46077q(displayCutout);
    }

    /* renamed from: a */
    public int m145360a() {
        return a.m145367c(this.f185041a);
    }

    /* renamed from: b */
    public int m145361b() {
        return a.m145368d(this.f185041a);
    }

    /* renamed from: c */
    public int m145362c() {
        return a.m145369e(this.f185041a);
    }

    /* renamed from: d */
    public int m145363d() {
        return a.m145370f(this.f185041a);
    }

    @NonNull
    /* renamed from: e */
    public C7442c m145364e() {
        return Build.VERSION.SDK_INT >= 30 ? C7442c.m31283d(b.m145372b(this.f185041a)) : C7442c.f38451e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C46077q.class != obj.getClass()) {
            return false;
        }
        return C42821d.m135045a(this.f185041a, ((C46077q) obj).f185041a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f185041a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    @NonNull
    public String toString() {
        return "DisplayCutoutCompat{" + this.f185041a + "}";
    }
}
