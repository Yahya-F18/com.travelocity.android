package p167d3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: DrawableCompat.java */
/* renamed from: d3.a */
/* loaded from: classes.dex */
public final class C21209a {

    /* compiled from: DrawableCompat.java */
    /* renamed from: d3.a$a */
    public static class a {
        /* renamed from: a */
        public static void m62336a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        /* renamed from: b */
        public static boolean m62337b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        /* renamed from: c */
        public static ColorFilter m62338c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        /* renamed from: d */
        public static void m62339d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        /* renamed from: e */
        public static void m62340e(Drawable drawable, float f14, float f15) {
            drawable.setHotspot(f14, f15);
        }

        /* renamed from: f */
        public static void m62341f(Drawable drawable, int i14, int i15, int i16, int i17) {
            drawable.setHotspotBounds(i14, i15, i16, i17);
        }

        /* renamed from: g */
        public static void m62342g(Drawable drawable, int i14) {
            drawable.setTint(i14);
        }

        /* renamed from: h */
        public static void m62343h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        /* renamed from: i */
        public static void m62344i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* compiled from: DrawableCompat.java */
    /* renamed from: d3.a$b */
    public static class b {
        /* renamed from: a */
        public static int m62345a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        /* renamed from: b */
        public static boolean m62346b(Drawable drawable, int i14) {
            return drawable.setLayoutDirection(i14);
        }
    }

    /* renamed from: a */
    public static void m62318a(@NonNull Drawable drawable, @NonNull Resources.Theme theme) {
        a.m62336a(drawable, theme);
    }

    /* renamed from: b */
    public static boolean m62319b(@NonNull Drawable drawable) {
        return a.m62337b(drawable);
    }

    /* renamed from: c */
    public static void m62320c(@NonNull Drawable drawable) {
        drawable.clearColorFilter();
    }

    /* renamed from: d */
    public static int m62321d(@NonNull Drawable drawable) {
        return drawable.getAlpha();
    }

    /* renamed from: e */
    public static ColorFilter m62322e(@NonNull Drawable drawable) {
        return a.m62338c(drawable);
    }

    /* renamed from: f */
    public static int m62323f(@NonNull Drawable drawable) {
        return b.m62345a(drawable);
    }

    /* renamed from: g */
    public static void m62324g(@NonNull Drawable drawable, @NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        a.m62339d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    /* renamed from: h */
    public static boolean m62325h(@NonNull Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    @Deprecated
    /* renamed from: i */
    public static void m62326i(@NonNull Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* renamed from: j */
    public static void m62327j(@NonNull Drawable drawable, boolean z14) {
        drawable.setAutoMirrored(z14);
    }

    /* renamed from: k */
    public static void m62328k(@NonNull Drawable drawable, float f14, float f15) {
        a.m62340e(drawable, f14, f15);
    }

    /* renamed from: l */
    public static void m62329l(@NonNull Drawable drawable, int i14, int i15, int i16, int i17) {
        a.m62341f(drawable, i14, i15, i16, i17);
    }

    /* renamed from: m */
    public static boolean m62330m(@NonNull Drawable drawable, int i14) {
        return b.m62346b(drawable, i14);
    }

    /* renamed from: n */
    public static void m62331n(@NonNull Drawable drawable, int i14) {
        a.m62342g(drawable, i14);
    }

    /* renamed from: o */
    public static void m62332o(@NonNull Drawable drawable, ColorStateList colorStateList) {
        a.m62343h(drawable, colorStateList);
    }

    /* renamed from: p */
    public static void m62333p(@NonNull Drawable drawable, PorterDuff.Mode mode) {
        a.m62344i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static <T extends Drawable> T m62334q(@NonNull Drawable drawable) {
        return drawable instanceof InterfaceC21211c ? (T) ((InterfaceC21211c) drawable).m62350b() : drawable;
    }

    @NonNull
    /* renamed from: r */
    public static Drawable m62335r(@NonNull Drawable drawable) {
        return drawable;
    }
}
