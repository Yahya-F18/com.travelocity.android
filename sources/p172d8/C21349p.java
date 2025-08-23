package p172d8;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.transition.C4810i;
import p423m3.C46023c1;

/* compiled from: ViewUtils.java */
/* renamed from: d8.p */
/* loaded from: classes12.dex */
public class C21349p {

    /* renamed from: a */
    public static final C4810i f73638a = new C21354u();

    /* renamed from: b */
    public static final Property<View, Float> f73639b = new a(Float.class, "translationAlpha");

    /* renamed from: c */
    public static final Property<View, Rect> f73640c = new b(Rect.class, "clipBounds");

    /* compiled from: ViewUtils.java */
    /* renamed from: d8.p$a */
    public class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(C21349p.m62722c(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f14) {
            C21349p.m62726g(view, f14.floatValue());
        }
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: d8.p$b */
    public class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return C46023c1.m145030s(view);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            C46023c1.m145035u0(view, rect);
        }
    }

    /* renamed from: a */
    public static void m62720a(@NonNull View view) {
        f73638a.mo23050a(view);
    }

    /* renamed from: b */
    public static InterfaceC21348o m62721b(@NonNull View view) {
        return new C21347n(view);
    }

    /* renamed from: c */
    public static float m62722c(@NonNull View view) {
        return f73638a.mo23051b(view);
    }

    /* renamed from: d */
    public static InterfaceC21356w m62723d(@NonNull View view) {
        return new C21355v(view);
    }

    /* renamed from: e */
    public static void m62724e(@NonNull View view) {
        f73638a.mo23052c(view);
    }

    /* renamed from: f */
    public static void m62725f(@NonNull View view, int i14, int i15, int i16, int i17) {
        f73638a.mo23053d(view, i14, i15, i16, i17);
    }

    /* renamed from: g */
    public static void m62726g(@NonNull View view, float f14) {
        f73638a.mo23054e(view, f14);
    }

    /* renamed from: h */
    public static void m62727h(@NonNull View view, int i14) {
        f73638a.mo23055f(view, i14);
    }

    /* renamed from: i */
    public static void m62728i(@NonNull View view, @NonNull Matrix matrix) {
        f73638a.mo23056g(view, matrix);
    }

    /* renamed from: j */
    public static void m62729j(@NonNull View view, @NonNull Matrix matrix) {
        f73638a.mo23057h(view, matrix);
    }
}
