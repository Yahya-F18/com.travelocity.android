package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3778i;
import java.lang.ref.WeakReference;
import p034b3.C5939h;
import p397l3.C42828k;
import p423m3.C46023c1;
import p562r3.C63605a;

/* compiled from: AppCompatTextHelper.java */
/* renamed from: androidx.appcompat.widget.n */
/* loaded from: classes.dex */
public class C1704n {

    /* renamed from: a */
    @NonNull
    public final TextView f8340a;

    /* renamed from: b */
    public C1685d0 f8341b;

    /* renamed from: c */
    public C1685d0 f8342c;

    /* renamed from: d */
    public C1685d0 f8343d;

    /* renamed from: e */
    public C1685d0 f8344e;

    /* renamed from: f */
    public C1685d0 f8345f;

    /* renamed from: g */
    public C1685d0 f8346g;

    /* renamed from: h */
    public C1685d0 f8347h;

    /* renamed from: i */
    @NonNull
    public final C1706o f8348i;

    /* renamed from: j */
    public int f8349j = 0;

    /* renamed from: k */
    public int f8350k = -1;

    /* renamed from: l */
    public Typeface f8351l;

    /* renamed from: m */
    public boolean f8352m;

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: androidx.appcompat.widget.n$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ TextView f8357d;

        /* renamed from: e */
        public final /* synthetic */ Typeface f8358e;

        /* renamed from: f */
        public final /* synthetic */ int f8359f;

        public b(TextView textView, Typeface typeface, int i14) {
            this.f8357d = textView;
            this.f8358e = typeface;
            this.f8359f = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8357d.setTypeface(this.f8358e, this.f8359f);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: androidx.appcompat.widget.n$c */
    public static class c {
        /* renamed from: a */
        public static LocaleList m5786a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* renamed from: b */
        public static void m5787b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: androidx.appcompat.widget.n$d */
    public static class d {
        /* renamed from: a */
        public static int m5788a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* renamed from: b */
        public static void m5789b(TextView textView, int i14, int i15, int i16, int i17) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i14, i15, i16, i17);
        }

        /* renamed from: c */
        public static void m5790c(TextView textView, int[] iArr, int i14) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i14);
        }

        /* renamed from: d */
        public static boolean m5791d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: androidx.appcompat.widget.n$e */
    public static class e {
        /* renamed from: a */
        public static Typeface m5792a(Typeface typeface, int i14, boolean z14) {
            return Typeface.create(typeface, i14, z14);
        }
    }

    public C1704n(@NonNull TextView textView) {
        this.f8340a = textView;
        this.f8348i = new C1706o(textView);
    }

    /* renamed from: d */
    public static C1685d0 m5755d(Context context, C1684d c1684d, int i14) {
        ColorStateList colorStateListM5627f = c1684d.m5627f(context, i14);
        if (colorStateListM5627f == null) {
            return null;
        }
        C1685d0 c1685d0 = new C1685d0();
        c1685d0.f8286d = true;
        c1685d0.f8283a = colorStateListM5627f;
        return c1685d0;
    }

    /* renamed from: A */
    public void m5756A(int i14, float f14) {
        if (C1703m0.f8339a || m5769l()) {
            return;
        }
        m5757B(i14, f14);
    }

    /* renamed from: B */
    public final void m5757B(int i14, float f14) {
        this.f8348i.m5813t(i14, f14);
    }

    /* renamed from: C */
    public final void m5758C(Context context, C1689f0 c1689f0) {
        String strM5672o;
        this.f8349j = c1689f0.m5668k(C1533R.styleable.TextAppearance_android_textStyle, this.f8349j);
        int iM5668k = c1689f0.m5668k(C1533R.styleable.TextAppearance_android_textFontWeight, -1);
        this.f8350k = iM5668k;
        if (iM5668k != -1) {
            this.f8349j &= 2;
        }
        if (!c1689f0.m5676s(C1533R.styleable.TextAppearance_android_fontFamily) && !c1689f0.m5676s(C1533R.styleable.TextAppearance_fontFamily)) {
            if (c1689f0.m5676s(C1533R.styleable.TextAppearance_android_typeface)) {
                this.f8352m = false;
                int iM5668k2 = c1689f0.m5668k(C1533R.styleable.TextAppearance_android_typeface, 1);
                if (iM5668k2 == 1) {
                    this.f8351l = Typeface.SANS_SERIF;
                    return;
                } else if (iM5668k2 == 2) {
                    this.f8351l = Typeface.SERIF;
                    return;
                } else {
                    if (iM5668k2 != 3) {
                        return;
                    }
                    this.f8351l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f8351l = null;
        int i14 = c1689f0.m5676s(C1533R.styleable.TextAppearance_fontFamily) ? C1533R.styleable.TextAppearance_fontFamily : C1533R.styleable.TextAppearance_android_fontFamily;
        int i15 = this.f8350k;
        int i16 = this.f8349j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM5667j = c1689f0.m5667j(i14, this.f8349j, new a(i15, i16, new WeakReference(this.f8340a)));
                if (typefaceM5667j != null) {
                    if (this.f8350k != -1) {
                        this.f8351l = e.m5792a(Typeface.create(typefaceM5667j, 0), this.f8350k, (this.f8349j & 2) != 0);
                    } else {
                        this.f8351l = typefaceM5667j;
                    }
                }
                this.f8352m = this.f8351l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f8351l != null || (strM5672o = c1689f0.m5672o(i14)) == null) {
            return;
        }
        if (this.f8350k != -1) {
            this.f8351l = e.m5792a(Typeface.create(strM5672o, 0), this.f8350k, (this.f8349j & 2) != 0);
        } else {
            this.f8351l = Typeface.create(strM5672o, this.f8349j);
        }
    }

    /* renamed from: a */
    public final void m5759a(Drawable drawable, C1685d0 c1685d0) {
        if (drawable == null || c1685d0 == null) {
            return;
        }
        C1684d.m5624i(drawable, c1685d0, this.f8340a.getDrawableState());
    }

    /* renamed from: b */
    public void m5760b() {
        if (this.f8341b != null || this.f8342c != null || this.f8343d != null || this.f8344e != null) {
            Drawable[] compoundDrawables = this.f8340a.getCompoundDrawables();
            m5759a(compoundDrawables[0], this.f8341b);
            m5759a(compoundDrawables[1], this.f8342c);
            m5759a(compoundDrawables[2], this.f8343d);
            m5759a(compoundDrawables[3], this.f8344e);
        }
        if (this.f8345f == null && this.f8346g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f8340a.getCompoundDrawablesRelative();
        m5759a(compoundDrawablesRelative[0], this.f8345f);
        m5759a(compoundDrawablesRelative[2], this.f8346g);
    }

    /* renamed from: c */
    public void m5761c() {
        this.f8348i.m5796a();
    }

    /* renamed from: e */
    public int m5762e() {
        return this.f8348i.m5801f();
    }

    /* renamed from: f */
    public int m5763f() {
        return this.f8348i.m5802g();
    }

    /* renamed from: g */
    public int m5764g() {
        return this.f8348i.m5803h();
    }

    /* renamed from: h */
    public int[] m5765h() {
        return this.f8348i.m5804i();
    }

    /* renamed from: i */
    public int m5766i() {
        return this.f8348i.m5805j();
    }

    /* renamed from: j */
    public ColorStateList m5767j() {
        C1685d0 c1685d0 = this.f8347h;
        if (c1685d0 != null) {
            return c1685d0.f8283a;
        }
        return null;
    }

    /* renamed from: k */
    public PorterDuff.Mode m5768k() {
        C1685d0 c1685d0 = this.f8347h;
        if (c1685d0 != null) {
            return c1685d0.f8284b;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m5769l() {
        return this.f8348i.m5807n();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: m */
    public void m5770m(AttributeSet attributeSet, int i14) {
        boolean zM5658a;
        boolean z14;
        String strM5672o;
        String strM5672o2;
        int iM135063a;
        float fM5663f;
        Context context = this.f8340a.getContext();
        C1684d c1684dM5621b = C1684d.m5621b();
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, C1533R.styleable.AppCompatTextHelper, i14, 0);
        TextView textView = this.f8340a;
        C46023c1.m145017l0(textView, textView.getContext(), C1533R.styleable.AppCompatTextHelper, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        int iM5671n = c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f8341b = m5755d(context, c1684dM5621b, c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f8342c = m5755d(context, c1684dM5621b, c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f8343d = m5755d(context, c1684dM5621b, c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f8344e = m5755d(context, c1684dM5621b, c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f8345f = m5755d(context, c1684dM5621b, c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.f8346g = m5755d(context, c1684dM5621b, c1689f0M5657v.m5671n(C1533R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        c1689f0M5657v.m5678x();
        boolean z15 = this.f8340a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z16 = true;
        if (iM5671n != -1) {
            C1689f0 c1689f0M5655t = C1689f0.m5655t(context, iM5671n, C1533R.styleable.TextAppearance);
            if (z15 || !c1689f0M5655t.m5676s(C1533R.styleable.TextAppearance_textAllCaps)) {
                zM5658a = false;
                z14 = false;
            } else {
                zM5658a = c1689f0M5655t.m5658a(C1533R.styleable.TextAppearance_textAllCaps, false);
                z14 = true;
            }
            m5758C(context, c1689f0M5655t);
            strM5672o = c1689f0M5655t.m5676s(C1533R.styleable.TextAppearance_textLocale) ? c1689f0M5655t.m5672o(C1533R.styleable.TextAppearance_textLocale) : null;
            strM5672o2 = c1689f0M5655t.m5676s(C1533R.styleable.TextAppearance_fontVariationSettings) ? c1689f0M5655t.m5672o(C1533R.styleable.TextAppearance_fontVariationSettings) : null;
            c1689f0M5655t.m5678x();
        } else {
            zM5658a = false;
            z14 = false;
            strM5672o = null;
            strM5672o2 = null;
        }
        C1689f0 c1689f0M5657v2 = C1689f0.m5657v(context, attributeSet, C1533R.styleable.TextAppearance, i14, 0);
        if (z15 || !c1689f0M5657v2.m5676s(C1533R.styleable.TextAppearance_textAllCaps)) {
            z16 = z14;
        } else {
            zM5658a = c1689f0M5657v2.m5658a(C1533R.styleable.TextAppearance_textAllCaps, false);
        }
        if (c1689f0M5657v2.m5676s(C1533R.styleable.TextAppearance_textLocale)) {
            strM5672o = c1689f0M5657v2.m5672o(C1533R.styleable.TextAppearance_textLocale);
        }
        if (c1689f0M5657v2.m5676s(C1533R.styleable.TextAppearance_fontVariationSettings)) {
            strM5672o2 = c1689f0M5657v2.m5672o(C1533R.styleable.TextAppearance_fontVariationSettings);
        }
        if (c1689f0M5657v2.m5676s(C1533R.styleable.TextAppearance_android_textSize) && c1689f0M5657v2.m5663f(C1533R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f8340a.setTextSize(0, 0.0f);
        }
        m5758C(context, c1689f0M5657v2);
        c1689f0M5657v2.m5678x();
        if (!z15 && z16) {
            m5776s(zM5658a);
        }
        Typeface typeface = this.f8351l;
        if (typeface != null) {
            if (this.f8350k == -1) {
                this.f8340a.setTypeface(typeface, this.f8349j);
            } else {
                this.f8340a.setTypeface(typeface);
            }
        }
        if (strM5672o2 != null) {
            d.m5791d(this.f8340a, strM5672o2);
        }
        if (strM5672o != null) {
            c.m5787b(this.f8340a, c.m5786a(strM5672o));
        }
        this.f8348i.m5808o(attributeSet, i14);
        if (C1703m0.f8339a && this.f8348i.m5805j() != 0) {
            int[] iArrM5804i = this.f8348i.m5804i();
            if (iArrM5804i.length > 0) {
                if (d.m5788a(this.f8340a) != -1.0f) {
                    d.m5789b(this.f8340a, this.f8348i.m5802g(), this.f8348i.m5801f(), this.f8348i.m5803h(), 0);
                } else {
                    d.m5790c(this.f8340a, iArrM5804i, 0);
                }
            }
        }
        C1689f0 c1689f0M5656u = C1689f0.m5656u(context, attributeSet, C1533R.styleable.AppCompatTextView);
        int iM5671n2 = c1689f0M5656u.m5671n(C1533R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableM5625c = iM5671n2 != -1 ? c1684dM5621b.m5625c(context, iM5671n2) : null;
        int iM5671n3 = c1689f0M5656u.m5671n(C1533R.styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableM5625c2 = iM5671n3 != -1 ? c1684dM5621b.m5625c(context, iM5671n3) : null;
        int iM5671n4 = c1689f0M5656u.m5671n(C1533R.styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableM5625c3 = iM5671n4 != -1 ? c1684dM5621b.m5625c(context, iM5671n4) : null;
        int iM5671n5 = c1689f0M5656u.m5671n(C1533R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableM5625c4 = iM5671n5 != -1 ? c1684dM5621b.m5625c(context, iM5671n5) : null;
        int iM5671n6 = c1689f0M5656u.m5671n(C1533R.styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableM5625c5 = iM5671n6 != -1 ? c1684dM5621b.m5625c(context, iM5671n6) : null;
        int iM5671n7 = c1689f0M5656u.m5671n(C1533R.styleable.AppCompatTextView_drawableEndCompat, -1);
        m5782y(drawableM5625c, drawableM5625c2, drawableM5625c3, drawableM5625c4, drawableM5625c5, iM5671n7 != -1 ? c1684dM5621b.m5625c(context, iM5671n7) : null);
        if (c1689f0M5656u.m5676s(C1533R.styleable.AppCompatTextView_drawableTint)) {
            C3778i.m16631g(this.f8340a, c1689f0M5656u.m5660c(C1533R.styleable.AppCompatTextView_drawableTint));
        }
        if (c1689f0M5656u.m5676s(C1533R.styleable.AppCompatTextView_drawableTintMode)) {
            C3778i.m16632h(this.f8340a, C1709r.m5827e(c1689f0M5656u.m5668k(C1533R.styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int iM5663f = c1689f0M5656u.m5663f(C1533R.styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iM5663f2 = c1689f0M5656u.m5663f(C1533R.styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        if (c1689f0M5656u.m5676s(C1533R.styleable.AppCompatTextView_lineHeight)) {
            TypedValue typedValueM5677w = c1689f0M5656u.m5677w(C1533R.styleable.AppCompatTextView_lineHeight);
            if (typedValueM5677w == null || typedValueM5677w.type != 5) {
                fM5663f = c1689f0M5656u.m5663f(C1533R.styleable.AppCompatTextView_lineHeight, -1);
                iM135063a = -1;
            } else {
                iM135063a = C42828k.m135063a(typedValueM5677w.data);
                fM5663f = TypedValue.complexToFloat(typedValueM5677w.data);
            }
        } else {
            iM135063a = -1;
            fM5663f = -1.0f;
        }
        c1689f0M5656u.m5678x();
        if (iM5663f != -1) {
            C3778i.m16634j(this.f8340a, iM5663f);
        }
        if (iM5663f2 != -1) {
            C3778i.m16635k(this.f8340a, iM5663f2);
        }
        if (fM5663f != -1.0f) {
            if (iM135063a == -1) {
                C3778i.m16636l(this.f8340a, (int) fM5663f);
            } else {
                C3778i.m16637m(this.f8340a, iM135063a, fM5663f);
            }
        }
    }

    /* renamed from: n */
    public void m5771n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f8352m) {
            this.f8351l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f8349j));
                } else {
                    textView.setTypeface(typeface, this.f8349j);
                }
            }
        }
    }

    /* renamed from: o */
    public void m5772o(boolean z14, int i14, int i15, int i16, int i17) {
        if (C1703m0.f8339a) {
            return;
        }
        m5761c();
    }

    /* renamed from: p */
    public void m5773p() {
        m5760b();
    }

    /* renamed from: q */
    public void m5774q(Context context, int i14) {
        String strM5672o;
        C1689f0 c1689f0M5655t = C1689f0.m5655t(context, i14, C1533R.styleable.TextAppearance);
        if (c1689f0M5655t.m5676s(C1533R.styleable.TextAppearance_textAllCaps)) {
            m5776s(c1689f0M5655t.m5658a(C1533R.styleable.TextAppearance_textAllCaps, false));
        }
        if (c1689f0M5655t.m5676s(C1533R.styleable.TextAppearance_android_textSize) && c1689f0M5655t.m5663f(C1533R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f8340a.setTextSize(0, 0.0f);
        }
        m5758C(context, c1689f0M5655t);
        if (c1689f0M5655t.m5676s(C1533R.styleable.TextAppearance_fontVariationSettings) && (strM5672o = c1689f0M5655t.m5672o(C1533R.styleable.TextAppearance_fontVariationSettings)) != null) {
            d.m5791d(this.f8340a, strM5672o);
        }
        c1689f0M5655t.m5678x();
        Typeface typeface = this.f8351l;
        if (typeface != null) {
            this.f8340a.setTypeface(typeface, this.f8349j);
        }
    }

    /* renamed from: r */
    public void m5775r(@NonNull TextView textView, InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        C63605a.m198046e(editorInfo, textView.getText());
    }

    /* renamed from: s */
    public void m5776s(boolean z14) {
        this.f8340a.setAllCaps(z14);
    }

    /* renamed from: t */
    public void m5777t(int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        this.f8348i.m5809p(i14, i15, i16, i17);
    }

    /* renamed from: u */
    public void m5778u(@NonNull int[] iArr, int i14) throws IllegalArgumentException {
        this.f8348i.m5810q(iArr, i14);
    }

    /* renamed from: v */
    public void m5779v(int i14) {
        this.f8348i.m5811r(i14);
    }

    /* renamed from: w */
    public void m5780w(ColorStateList colorStateList) {
        if (this.f8347h == null) {
            this.f8347h = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8347h;
        c1685d0.f8283a = colorStateList;
        c1685d0.f8286d = colorStateList != null;
        m5783z();
    }

    /* renamed from: x */
    public void m5781x(PorterDuff.Mode mode) {
        if (this.f8347h == null) {
            this.f8347h = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8347h;
        c1685d0.f8284b = mode;
        c1685d0.f8285c = mode != null;
        m5783z();
    }

    /* renamed from: y */
    public final void m5782y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f8340a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f8340a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f8340a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f8340a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f8340a.getCompoundDrawables();
        TextView textView2 = this.f8340a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: z */
    public final void m5783z() {
        C1685d0 c1685d0 = this.f8347h;
        this.f8341b = c1685d0;
        this.f8342c = c1685d0;
        this.f8343d = c1685d0;
        this.f8344e = c1685d0;
        this.f8345f = c1685d0;
        this.f8346g = c1685d0;
    }

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: androidx.appcompat.widget.n$a */
    public class a extends C5939h.e {

        /* renamed from: a */
        public final /* synthetic */ int f8353a;

        /* renamed from: b */
        public final /* synthetic */ int f8354b;

        /* renamed from: c */
        public final /* synthetic */ WeakReference f8355c;

        public a(int i14, int i15, WeakReference weakReference) {
            this.f8353a = i14;
            this.f8354b = i15;
            this.f8355c = weakReference;
        }

        @Override // p034b3.C5939h.e
        /* renamed from: g */
        public void mo5785g(@NonNull Typeface typeface) {
            int i14 = this.f8353a;
            if (i14 != -1) {
                typeface = e.m5792a(typeface, i14, (this.f8354b & 2) != 0);
            }
            C1704n.this.m5771n(this.f8355c, typeface);
        }

        @Override // p034b3.C5939h.e
        /* renamed from: f */
        public void mo5784f(int i14) {
        }
    }
}
