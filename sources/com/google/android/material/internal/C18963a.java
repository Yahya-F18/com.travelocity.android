package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import hl3.C32369a;
import nl3.C55414a;
import p259g3.C28834a;
import p369k3.C38637f;
import p397l3.C42826i;
import p423m3.C46023c1;
import p423m3.C46089t;
import vl3.C78026a;
import vl3.C78029d;
import vl3.C78032g;

/* compiled from: CollapsingTextHelper.java */
/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes10.dex */
public final class C18963a {

    /* renamed from: r0 */
    public static final boolean f62300r0 = false;

    /* renamed from: s0 */
    @NonNull
    public static final Paint f62301s0 = null;

    /* renamed from: A */
    public Typeface f62302A;

    /* renamed from: B */
    public C78026a f62303B;

    /* renamed from: C */
    public C78026a f62304C;

    /* renamed from: E */
    public CharSequence f62306E;

    /* renamed from: F */
    public CharSequence f62307F;

    /* renamed from: G */
    public boolean f62308G;

    /* renamed from: I */
    public boolean f62310I;

    /* renamed from: J */
    public Bitmap f62311J;

    /* renamed from: K */
    public Paint f62312K;

    /* renamed from: L */
    public float f62313L;

    /* renamed from: M */
    public float f62314M;

    /* renamed from: N */
    public float f62315N;

    /* renamed from: O */
    public float f62316O;

    /* renamed from: P */
    public float f62317P;

    /* renamed from: Q */
    public int f62318Q;

    /* renamed from: R */
    public int[] f62319R;

    /* renamed from: S */
    public boolean f62320S;

    /* renamed from: T */
    @NonNull
    public final TextPaint f62321T;

    /* renamed from: U */
    @NonNull
    public final TextPaint f62322U;

    /* renamed from: V */
    public TimeInterpolator f62323V;

    /* renamed from: W */
    public TimeInterpolator f62324W;

    /* renamed from: X */
    public float f62325X;

    /* renamed from: Y */
    public float f62326Y;

    /* renamed from: Z */
    public float f62327Z;

    /* renamed from: a */
    public final View f62328a;

    /* renamed from: a0 */
    public ColorStateList f62329a0;

    /* renamed from: b */
    public float f62330b;

    /* renamed from: b0 */
    public float f62331b0;

    /* renamed from: c */
    public boolean f62332c;

    /* renamed from: c0 */
    public float f62333c0;
    private float collapsedDrawX;
    private float collapsedDrawY;

    /* renamed from: d */
    public float f62334d;

    /* renamed from: d0 */
    public float f62335d0;

    /* renamed from: e */
    public float f62336e;

    /* renamed from: e0 */
    public ColorStateList f62337e0;

    /* renamed from: f */
    public int f62338f;

    /* renamed from: f0 */
    public float f62339f0;

    /* renamed from: g */
    @NonNull
    public final Rect f62340g;

    /* renamed from: g0 */
    public float f62341g0;

    /* renamed from: h */
    @NonNull
    public final Rect f62342h;

    /* renamed from: h0 */
    public float f62343h0;

    /* renamed from: i */
    @NonNull
    public final RectF f62344i;

    /* renamed from: i0 */
    public StaticLayout f62345i0;

    /* renamed from: j0 */
    public float f62347j0;

    /* renamed from: k0 */
    public float f62349k0;

    /* renamed from: l0 */
    public float f62351l0;

    /* renamed from: m0 */
    public CharSequence f62353m0;

    /* renamed from: n */
    public ColorStateList f62354n;

    /* renamed from: o */
    public ColorStateList f62356o;

    /* renamed from: p */
    public int f62358p;

    /* renamed from: q */
    public float f62360q;

    /* renamed from: r */
    public float f62362r;

    /* renamed from: s */
    public float f62363s;

    /* renamed from: t */
    public float f62364t;

    /* renamed from: u */
    public Typeface f62365u;

    /* renamed from: v */
    public Typeface f62366v;

    /* renamed from: w */
    public Typeface f62367w;

    /* renamed from: x */
    public Typeface f62368x;

    /* renamed from: y */
    public Typeface f62369y;

    /* renamed from: z */
    public Typeface f62370z;

    /* renamed from: j */
    public int f62346j = 16;

    /* renamed from: k */
    public int f62348k = 16;

    /* renamed from: l */
    public float f62350l = 15.0f;

    /* renamed from: m */
    public float f62352m = 15.0f;

    /* renamed from: D */
    public TextUtils.TruncateAt f62305D = TextUtils.TruncateAt.END;

    /* renamed from: H */
    public boolean f62309H = true;

    /* renamed from: n0 */
    public int f62355n0 = 1;

    /* renamed from: o0 */
    public float f62357o0 = 0.0f;

    /* renamed from: p0 */
    public float f62359p0 = 1.0f;

    /* renamed from: q0 */
    public int f62361q0 = C18971i.f62382n;

    /* compiled from: CollapsingTextHelper.java */
    /* renamed from: com.google.android.material.internal.a$a */
    public class a implements C78026a.a {
        public a() {
        }

        @Override // vl3.C78026a.a
        /* renamed from: a */
        public void mo51063a(Typeface typeface) {
            C18963a.this.m51034l0(typeface);
        }
    }

    /* compiled from: CollapsingTextHelper.java */
    /* renamed from: com.google.android.material.internal.a$b */
    public class b implements C78026a.a {
        public b() {
        }

        @Override // vl3.C78026a.a
        /* renamed from: a */
        public void mo51063a(Typeface typeface) {
            C18963a.this.m51056w0(typeface);
        }
    }

    public C18963a(View view) {
        this.f62328a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f62321T = textPaint;
        this.f62322U = new TextPaint(textPaint);
        this.f62342h = new Rect();
        this.f62340g = new Rect();
        this.f62344i = new RectF();
        this.f62336e = m51019e();
        m51011Y(view.getContext().getResources().getConfiguration());
    }

    /* renamed from: T */
    public static boolean m50970T(float f14, float f15) {
        return Math.abs(f14 - f15) < 1.0E-5f;
    }

    /* renamed from: X */
    public static float m50971X(float f14, float f15, float f16, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f16 = timeInterpolator.getInterpolation(f16);
        }
        return C32369a.m95828a(f14, f15, f16);
    }

    /* renamed from: a */
    public static int m50972a(int i14, int i15, float f14) {
        float f15 = 1.0f - f14;
        return Color.argb(Math.round((Color.alpha(i14) * f15) + (Color.alpha(i15) * f14)), Math.round((Color.red(i14) * f15) + (Color.red(i15) * f14)), Math.round((Color.green(i14) * f15) + (Color.green(i15) * f14)), Math.round((Color.blue(i14) * f15) + (Color.blue(i15) * f14)));
    }

    /* renamed from: c0 */
    public static boolean m50973c0(@NonNull Rect rect, int i14, int i15, int i16, int i17) {
        return rect.left == i14 && rect.top == i15 && rect.right == i16 && rect.bottom == i17;
    }

    /* renamed from: A */
    public float m50974A() {
        m51005Q(this.f62322U);
        return (-this.f62322U.ascent()) + this.f62322U.descent();
    }

    /* renamed from: A0 */
    public void m50975A0(float f14) {
        this.f62334d = f14;
        this.f62336e = m51019e();
    }

    /* renamed from: B */
    public int m50976B() {
        return this.f62346j;
    }

    /* renamed from: B0 */
    public void m50977B0(int i14) {
        this.f62361q0 = i14;
    }

    /* renamed from: C */
    public float m50978C() {
        m51005Q(this.f62322U);
        return -this.f62322U.ascent();
    }

    /* renamed from: C0 */
    public final void m50979C0(float f14) {
        m51025h(f14);
        boolean z14 = f62300r0 && this.f62313L != 1.0f;
        this.f62310I = z14;
        if (z14) {
            m51037n();
        }
        C46023c1.m145003e0(this.f62328a);
    }

    /* renamed from: D */
    public float m50980D() {
        return this.f62350l;
    }

    /* renamed from: D0 */
    public void m50981D0(float f14) {
        this.f62357o0 = f14;
    }

    /* renamed from: E */
    public Typeface m50982E() {
        Typeface typeface = this.f62368x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: E0 */
    public void m50983E0(float f14) {
        this.f62359p0 = f14;
    }

    /* renamed from: F */
    public float m50984F() {
        return this.f62330b;
    }

    /* renamed from: F0 */
    public void m50985F0(int i14) {
        if (i14 != this.f62355n0) {
            this.f62355n0 = i14;
            m51029j();
            m51013a0();
        }
    }

    /* renamed from: G */
    public float m50986G() {
        return this.f62336e;
    }

    /* renamed from: G0 */
    public void m50987G0(TimeInterpolator timeInterpolator) {
        this.f62323V = timeInterpolator;
        m51013a0();
    }

    /* renamed from: H */
    public int m50988H() {
        return this.f62361q0;
    }

    /* renamed from: H0 */
    public void m50989H0(boolean z14) {
        this.f62309H = z14;
    }

    /* renamed from: I */
    public int m50990I() {
        StaticLayout staticLayout = this.f62345i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    /* renamed from: I0 */
    public final boolean m50991I0(int[] iArr) {
        this.f62319R = iArr;
        if (!m51009V()) {
            return false;
        }
        m51013a0();
        return true;
    }

    /* renamed from: J */
    public float m50992J() {
        return this.f62345i0.getSpacingAdd();
    }

    /* renamed from: J0 */
    public void m50993J0(InterfaceC18972j interfaceC18972j) {
        if (interfaceC18972j != null) {
            m51015b0(true);
        }
    }

    /* renamed from: K */
    public float m50994K() {
        return this.f62345i0.getSpacingMultiplier();
    }

    /* renamed from: K0 */
    public void m50995K0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f62306E, charSequence)) {
            this.f62306E = charSequence;
            this.f62307F = null;
            m51029j();
            m51013a0();
        }
    }

    /* renamed from: L */
    public int m50996L() {
        return this.f62355n0;
    }

    /* renamed from: L0 */
    public void m50997L0(TimeInterpolator timeInterpolator) {
        this.f62324W = timeInterpolator;
        m51013a0();
    }

    /* renamed from: M */
    public final Layout.Alignment m50998M() {
        int iM145446b = C46089t.m145446b(this.f62346j, this.f62308G ? 1 : 0) & 7;
        return iM145446b != 1 ? iM145446b != 5 ? this.f62308G ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f62308G ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    /* renamed from: M0 */
    public void m50999M0(@NonNull TextUtils.TruncateAt truncateAt) {
        this.f62305D = truncateAt;
        m51013a0();
    }

    /* renamed from: N */
    public TimeInterpolator m51000N() {
        return this.f62323V;
    }

    /* renamed from: N0 */
    public void m51001N0(Typeface typeface) {
        boolean zM51036m0 = m51036m0(typeface);
        boolean zM51058x0 = m51058x0(typeface);
        if (zM51036m0 || zM51058x0) {
            m51013a0();
        }
    }

    /* renamed from: O */
    public CharSequence m51002O() {
        return this.f62306E;
    }

    /* renamed from: O0 */
    public final boolean m51003O0() {
        if (this.f62355n0 > 1) {
            return (!this.f62308G || this.f62332c) && !this.f62310I;
        }
        return false;
    }

    /* renamed from: P */
    public final void m51004P(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f62352m);
        textPaint.setTypeface(this.f62365u);
        textPaint.setLetterSpacing(this.f62339f0);
    }

    /* renamed from: Q */
    public final void m51005Q(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f62350l);
        textPaint.setTypeface(this.f62368x);
        textPaint.setLetterSpacing(this.f62341g0);
    }

    @NonNull
    /* renamed from: R */
    public TextUtils.TruncateAt m51006R() {
        return this.f62305D;
    }

    /* renamed from: S */
    public final void m51007S(float f14) {
        if (this.f62332c) {
            this.f62344i.set(f14 < this.f62336e ? this.f62340g : this.f62342h);
            return;
        }
        this.f62344i.left = m50971X(this.f62340g.left, this.f62342h.left, f14, this.f62323V);
        this.f62344i.top = m50971X(this.f62360q, this.collapsedDrawY, f14, this.f62323V);
        this.f62344i.right = m50971X(this.f62340g.right, this.f62342h.right, f14, this.f62323V);
        this.f62344i.bottom = m50971X(this.f62340g.bottom, this.f62342h.bottom, f14, this.f62323V);
    }

    /* renamed from: U */
    public final boolean m51008U() {
        return C46023c1.m145044z(this.f62328a) == 1;
    }

    /* renamed from: V */
    public final boolean m51009V() {
        ColorStateList colorStateList = this.f62356o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f62354n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* renamed from: W */
    public final boolean m51010W(@NonNull CharSequence charSequence, boolean z14) {
        return (z14 ? C38637f.f149443d : C38637f.f149442c).isRtl(charSequence, 0, charSequence.length());
    }

    /* renamed from: Y */
    public void m51011Y(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f62367w;
            if (typeface != null) {
                this.f62366v = C78032g.m245218b(configuration, typeface);
            }
            Typeface typeface2 = this.f62370z;
            if (typeface2 != null) {
                this.f62369y = C78032g.m245218b(configuration, typeface2);
            }
            Typeface typeface3 = this.f62366v;
            if (typeface3 == null) {
                typeface3 = this.f62367w;
            }
            this.f62365u = typeface3;
            Typeface typeface4 = this.f62369y;
            if (typeface4 == null) {
                typeface4 = this.f62370z;
            }
            this.f62368x = typeface4;
            m51015b0(true);
        }
    }

    /* renamed from: Z */
    public final float m51012Z(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: a0 */
    public void m51013a0() {
        m51015b0(false);
    }

    /* renamed from: b */
    public final void m51014b(boolean z14) {
        StaticLayout staticLayout;
        m51027i(1.0f, z14);
        CharSequence charSequence = this.f62307F;
        if (charSequence != null && (staticLayout = this.f62345i0) != null) {
            this.f62353m0 = TextUtils.ellipsize(charSequence, this.f62321T, staticLayout.getWidth(), this.f62305D);
        }
        CharSequence charSequence2 = this.f62353m0;
        float fM51012Z = 0.0f;
        if (charSequence2 != null) {
            this.f62347j0 = m51012Z(this.f62321T, charSequence2);
        } else {
            this.f62347j0 = 0.0f;
        }
        int iM145446b = C46089t.m145446b(this.f62348k, this.f62308G ? 1 : 0);
        int i14 = iM145446b & 112;
        if (i14 == 48) {
            this.collapsedDrawY = this.f62342h.top;
        } else if (i14 != 80) {
            this.collapsedDrawY = this.f62342h.centerY() - ((this.f62321T.descent() - this.f62321T.ascent()) / 2.0f);
        } else {
            this.collapsedDrawY = this.f62342h.bottom + this.f62321T.ascent();
        }
        int i15 = iM145446b & 8388615;
        if (i15 == 1) {
            this.collapsedDrawX = this.f62342h.centerX() - (this.f62347j0 / 2.0f);
        } else if (i15 != 5) {
            this.collapsedDrawX = this.f62342h.left;
        } else {
            this.collapsedDrawX = this.f62342h.right - this.f62347j0;
        }
        m51027i(0.0f, z14);
        float height = this.f62345i0 != null ? r10.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f62345i0;
        if (staticLayout2 == null || this.f62355n0 <= 1) {
            CharSequence charSequence3 = this.f62307F;
            if (charSequence3 != null) {
                fM51012Z = m51012Z(this.f62321T, charSequence3);
            }
        } else {
            fM51012Z = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f62345i0;
        this.f62358p = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int iM145446b2 = C46089t.m145446b(this.f62346j, this.f62308G ? 1 : 0);
        int i16 = iM145446b2 & 112;
        if (i16 == 48) {
            this.f62360q = this.f62340g.top;
        } else if (i16 != 80) {
            this.f62360q = this.f62340g.centerY() - (height / 2.0f);
        } else {
            this.f62360q = (this.f62340g.bottom - height) + this.f62321T.descent();
        }
        int i17 = iM145446b2 & 8388615;
        if (i17 == 1) {
            this.f62362r = this.f62340g.centerX() - (fM51012Z / 2.0f);
        } else if (i17 != 5) {
            this.f62362r = this.f62340g.left;
        } else {
            this.f62362r = this.f62340g.right - fM51012Z;
        }
        m51029j();
        m50979C0(this.f62330b);
    }

    /* renamed from: b0 */
    public void m51015b0(boolean z14) {
        if ((this.f62328a.getHeight() <= 0 || this.f62328a.getWidth() <= 0) && !z14) {
            return;
        }
        m51014b(z14);
        m51016c();
    }

    /* renamed from: c */
    public final void m51016c() {
        m51023g(this.f62330b);
    }

    /* renamed from: d */
    public final float m51017d(float f14) {
        float f15 = this.f62336e;
        return f14 <= f15 ? C32369a.m95829b(1.0f, 0.0f, this.f62334d, f15, f14) : C32369a.m95829b(0.0f, 1.0f, f15, 1.0f, f14);
    }

    /* renamed from: d0 */
    public void m51018d0(ColorStateList colorStateList) {
        if (this.f62356o == colorStateList && this.f62354n == colorStateList) {
            return;
        }
        this.f62356o = colorStateList;
        this.f62354n = colorStateList;
        m51013a0();
    }

    /* renamed from: e */
    public final float m51019e() {
        float f14 = this.f62334d;
        return f14 + ((1.0f - f14) * 0.5f);
    }

    /* renamed from: e0 */
    public void m51020e0(int i14, int i15, int i16, int i17) {
        if (m50973c0(this.f62342h, i14, i15, i16, i17)) {
            return;
        }
        this.f62342h.set(i14, i15, i16, i17);
        this.f62320S = true;
    }

    /* renamed from: f */
    public final boolean m51021f(@NonNull CharSequence charSequence) {
        boolean zM51008U = m51008U();
        return this.f62309H ? m51010W(charSequence, zM51008U) : zM51008U;
    }

    /* renamed from: f0 */
    public void m51022f0(@NonNull Rect rect) {
        m51020e0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g */
    public final void m51023g(float f14) {
        float f15;
        m51007S(f14);
        if (!this.f62332c) {
            this.f62363s = m50971X(this.f62362r, this.collapsedDrawX, f14, this.f62323V);
            this.f62364t = m50971X(this.f62360q, this.collapsedDrawY, f14, this.f62323V);
            m50979C0(f14);
            f15 = f14;
        } else if (f14 < this.f62336e) {
            this.f62363s = this.f62362r;
            this.f62364t = this.f62360q;
            m50979C0(0.0f);
            f15 = 0.0f;
        } else {
            this.f62363s = this.collapsedDrawX;
            this.f62364t = this.collapsedDrawY - Math.max(0, this.f62338f);
            m50979C0(1.0f);
            f15 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C32369a.f121741b;
        m51026h0(1.0f - m50971X(0.0f, 1.0f, 1.0f - f14, timeInterpolator));
        m51048s0(m50971X(1.0f, 0.0f, f14, timeInterpolator));
        if (this.f62356o != this.f62354n) {
            this.f62321T.setColor(m50972a(m51059y(), m51055w(), f15));
        } else {
            this.f62321T.setColor(m51055w());
        }
        float f16 = this.f62339f0;
        float f17 = this.f62341g0;
        if (f16 != f17) {
            this.f62321T.setLetterSpacing(m50971X(f17, f16, f14, timeInterpolator));
        } else {
            this.f62321T.setLetterSpacing(f16);
        }
        this.f62315N = m50971X(this.f62331b0, this.f62325X, f14, null);
        this.f62316O = m50971X(this.f62333c0, this.f62326Y, f14, null);
        this.f62317P = m50971X(this.f62335d0, this.f62327Z, f14, null);
        int iM50972a = m50972a(m51057x(this.f62337e0), m51057x(this.f62329a0), f14);
        this.f62318Q = iM50972a;
        this.f62321T.setShadowLayer(this.f62315N, this.f62316O, this.f62317P, iM50972a);
        if (this.f62332c) {
            this.f62321T.setAlpha((int) (m51017d(f14) * this.f62321T.getAlpha()));
        }
        C46023c1.m145003e0(this.f62328a);
    }

    /* renamed from: g0 */
    public void m51024g0(int i14) {
        C78029d c78029d = new C78029d(this.f62328a.getContext(), i14);
        if (c78029d.m245208i() != null) {
            this.f62356o = c78029d.m245208i();
        }
        if (c78029d.m245209j() != 0.0f) {
            this.f62352m = c78029d.m245209j();
        }
        ColorStateList colorStateList = c78029d.f319651c;
        if (colorStateList != null) {
            this.f62329a0 = colorStateList;
        }
        this.f62326Y = c78029d.f319656h;
        this.f62327Z = c78029d.f319657i;
        this.f62325X = c78029d.f319658j;
        this.f62339f0 = c78029d.f319660l;
        C78026a c78026a = this.f62304C;
        if (c78026a != null) {
            c78026a.m245182c();
        }
        this.f62304C = new C78026a(new a(), c78029d.m245204e());
        c78029d.m245207h(this.f62328a.getContext(), this.f62304C);
        m51013a0();
    }

    /* renamed from: h */
    public final void m51025h(float f14) {
        m51027i(f14, false);
    }

    /* renamed from: h0 */
    public final void m51026h0(float f14) {
        this.f62349k0 = f14;
        C46023c1.m145003e0(this.f62328a);
    }

    /* renamed from: i */
    public final void m51027i(float f14, boolean z14) {
        float f15;
        float f16;
        Typeface typeface;
        if (this.f62306E == null) {
            return;
        }
        float fWidth = this.f62342h.width();
        float fWidth2 = this.f62340g.width();
        if (m50970T(f14, 1.0f)) {
            f15 = this.f62352m;
            f16 = this.f62339f0;
            this.f62313L = 1.0f;
            typeface = this.f62365u;
        } else {
            float f17 = this.f62350l;
            float f18 = this.f62341g0;
            Typeface typeface2 = this.f62368x;
            if (m50970T(f14, 0.0f)) {
                this.f62313L = 1.0f;
            } else {
                this.f62313L = m50971X(this.f62350l, this.f62352m, f14, this.f62324W) / this.f62350l;
            }
            float f19 = this.f62352m / this.f62350l;
            fWidth = (!z14 && fWidth2 * f19 > fWidth) ? Math.min(fWidth / f19, fWidth2) : fWidth2;
            f15 = f17;
            f16 = f18;
            typeface = typeface2;
        }
        if (fWidth > 0.0f) {
            boolean z15 = this.f62314M != f15;
            boolean z16 = this.f62343h0 != f16;
            boolean z17 = this.f62302A != typeface;
            StaticLayout staticLayout = this.f62345i0;
            boolean z18 = z15 || z16 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z17 || this.f62320S;
            this.f62314M = f15;
            this.f62343h0 = f16;
            this.f62302A = typeface;
            this.f62320S = false;
            this.f62321T.setLinearText(this.f62313L != 1.0f);
            z = z18;
        }
        if (this.f62307F == null || z) {
            this.f62321T.setTextSize(this.f62314M);
            this.f62321T.setTypeface(this.f62302A);
            this.f62321T.setLetterSpacing(this.f62343h0);
            this.f62308G = m51021f(this.f62306E);
            StaticLayout staticLayoutM51031k = m51031k(m51003O0() ? this.f62355n0 : 1, fWidth, this.f62308G);
            this.f62345i0 = staticLayoutM51031k;
            this.f62307F = staticLayoutM51031k.getText();
        }
    }

    /* renamed from: i0 */
    public void m51028i0(ColorStateList colorStateList) {
        if (this.f62356o != colorStateList) {
            this.f62356o = colorStateList;
            m51013a0();
        }
    }

    /* renamed from: j */
    public final void m51029j() {
        Bitmap bitmap = this.f62311J;
        if (bitmap != null) {
            bitmap.recycle();
            this.f62311J = null;
        }
    }

    /* renamed from: j0 */
    public void m51030j0(int i14) {
        if (this.f62348k != i14) {
            this.f62348k = i14;
            m51013a0();
        }
    }

    /* renamed from: k */
    public final StaticLayout m51031k(int i14, float f14, boolean z14) {
        return (StaticLayout) C42826i.m135060g(C18971i.m51080b(this.f62306E, this.f62321T, (int) f14).m51083d(this.f62305D).m51086g(z14).m51082c(i14 == 1 ? Layout.Alignment.ALIGN_NORMAL : m50998M()).m51085f(false).m51088i(i14).m51087h(this.f62357o0, this.f62359p0).m51084e(this.f62361q0).m51089j(null).m51081a());
    }

    /* renamed from: k0 */
    public void m51032k0(float f14) {
        if (this.f62352m != f14) {
            this.f62352m = f14;
            m51013a0();
        }
    }

    /* renamed from: l */
    public void m51033l(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        if (this.f62307F == null || this.f62344i.width() <= 0.0f || this.f62344i.height() <= 0.0f) {
            return;
        }
        this.f62321T.setTextSize(this.f62314M);
        float f14 = this.f62363s;
        float f15 = this.f62364t;
        boolean z14 = this.f62310I && this.f62311J != null;
        float f16 = this.f62313L;
        if (f16 != 1.0f && !this.f62332c) {
            canvas.scale(f16, f16, f14, f15);
        }
        if (z14) {
            canvas.drawBitmap(this.f62311J, f14, f15, this.f62312K);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!m51003O0() || (this.f62332c && this.f62330b <= this.f62336e)) {
            canvas.translate(f14, f15);
            this.f62345i0.draw(canvas);
        } else {
            m51035m(canvas, this.f62363s - this.f62345i0.getLineStart(0), f15);
        }
        canvas.restoreToCount(iSave);
    }

    /* renamed from: l0 */
    public void m51034l0(Typeface typeface) {
        if (m51036m0(typeface)) {
            m51013a0();
        }
    }

    /* renamed from: m */
    public final void m51035m(@NonNull Canvas canvas, float f14, float f15) {
        int alpha = this.f62321T.getAlpha();
        canvas.translate(f14, f15);
        if (!this.f62332c) {
            this.f62321T.setAlpha((int) (this.f62351l0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f62321T;
                textPaint.setShadowLayer(this.f62315N, this.f62316O, this.f62317P, C55414a.m172598a(this.f62318Q, textPaint.getAlpha()));
            }
            this.f62345i0.draw(canvas);
        }
        if (!this.f62332c) {
            this.f62321T.setAlpha((int) (this.f62349k0 * alpha));
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 31) {
            TextPaint textPaint2 = this.f62321T;
            textPaint2.setShadowLayer(this.f62315N, this.f62316O, this.f62317P, C55414a.m172598a(this.f62318Q, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f62345i0.getLineBaseline(0);
        CharSequence charSequence = this.f62353m0;
        float f16 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f16, this.f62321T);
        if (i14 >= 31) {
            this.f62321T.setShadowLayer(this.f62315N, this.f62316O, this.f62317P, this.f62318Q);
        }
        if (this.f62332c) {
            return;
        }
        String strTrim = this.f62353m0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f62321T.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f62345i0.getLineEnd(0), str.length()), 0.0f, f16, (Paint) this.f62321T);
    }

    /* renamed from: m0 */
    public final boolean m51036m0(Typeface typeface) {
        C78026a c78026a = this.f62304C;
        if (c78026a != null) {
            c78026a.m245182c();
        }
        if (this.f62367w == typeface) {
            return false;
        }
        this.f62367w = typeface;
        Typeface typefaceM245218b = C78032g.m245218b(this.f62328a.getContext().getResources().getConfiguration(), typeface);
        this.f62366v = typefaceM245218b;
        if (typefaceM245218b == null) {
            typefaceM245218b = this.f62367w;
        }
        this.f62365u = typefaceM245218b;
        return true;
    }

    /* renamed from: n */
    public final void m51037n() {
        if (this.f62311J != null || this.f62340g.isEmpty() || TextUtils.isEmpty(this.f62307F)) {
            return;
        }
        m51023g(0.0f);
        int width = this.f62345i0.getWidth();
        int height = this.f62345i0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f62311J = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f62345i0.draw(new Canvas(this.f62311J));
        if (this.f62312K == null) {
            this.f62312K = new Paint(3);
        }
    }

    /* renamed from: n0 */
    public void m51038n0(int i14) {
        this.f62338f = i14;
    }

    /* renamed from: o */
    public void m51039o(@NonNull RectF rectF, int i14, int i15) {
        this.f62308G = m51021f(this.f62306E);
        rectF.left = Math.max(m51047s(i14, i15), this.f62342h.left);
        rectF.top = this.f62342h.top;
        rectF.right = Math.min(m51049t(rectF, i14, i15), this.f62342h.right);
        rectF.bottom = this.f62342h.top + m51045r();
    }

    /* renamed from: o0 */
    public void m51040o0(int i14, int i15, int i16, int i17) {
        if (m50973c0(this.f62340g, i14, i15, i16, i17)) {
            return;
        }
        this.f62340g.set(i14, i15, i16, i17);
        this.f62320S = true;
    }

    /* renamed from: p */
    public ColorStateList m51041p() {
        return this.f62356o;
    }

    /* renamed from: p0 */
    public void m51042p0(@NonNull Rect rect) {
        m51040o0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: q */
    public int m51043q() {
        return this.f62348k;
    }

    /* renamed from: q0 */
    public void m51044q0(float f14) {
        if (this.f62341g0 != f14) {
            this.f62341g0 = f14;
            m51013a0();
        }
    }

    /* renamed from: r */
    public float m51045r() {
        m51004P(this.f62322U);
        return -this.f62322U.ascent();
    }

    /* renamed from: r0 */
    public void m51046r0(int i14) {
        C78029d c78029d = new C78029d(this.f62328a.getContext(), i14);
        if (c78029d.m245208i() != null) {
            this.f62354n = c78029d.m245208i();
        }
        if (c78029d.m245209j() != 0.0f) {
            this.f62350l = c78029d.m245209j();
        }
        ColorStateList colorStateList = c78029d.f319651c;
        if (colorStateList != null) {
            this.f62337e0 = colorStateList;
        }
        this.f62333c0 = c78029d.f319656h;
        this.f62335d0 = c78029d.f319657i;
        this.f62331b0 = c78029d.f319658j;
        this.f62341g0 = c78029d.f319660l;
        C78026a c78026a = this.f62303B;
        if (c78026a != null) {
            c78026a.m245182c();
        }
        this.f62303B = new C78026a(new b(), c78029d.m245204e());
        c78029d.m245207h(this.f62328a.getContext(), this.f62303B);
        m51013a0();
    }

    /* renamed from: s */
    public final float m51047s(int i14, int i15) {
        float f14;
        float f15;
        int i16;
        if (i15 == 17 || (i15 & 7) == 1) {
            f14 = i14 / 2.0f;
            f15 = this.f62347j0 / 2.0f;
        } else if ((i15 & 8388613) == 8388613 || (i15 & 5) == 5) {
            if (this.f62308G) {
                i16 = this.f62342h.left;
                return i16;
            }
            f14 = this.f62342h.right;
            f15 = this.f62347j0;
        } else {
            if (!this.f62308G) {
                i16 = this.f62342h.left;
                return i16;
            }
            f14 = this.f62342h.right;
            f15 = this.f62347j0;
        }
        return f14 - f15;
    }

    /* renamed from: s0 */
    public final void m51048s0(float f14) {
        this.f62351l0 = f14;
        C46023c1.m145003e0(this.f62328a);
    }

    /* renamed from: t */
    public final float m51049t(@NonNull RectF rectF, int i14, int i15) {
        float f14;
        float f15;
        int i16;
        if (i15 == 17 || (i15 & 7) == 1) {
            f14 = i14 / 2.0f;
            f15 = this.f62347j0 / 2.0f;
        } else if ((i15 & 8388613) == 8388613 || (i15 & 5) == 5) {
            if (!this.f62308G) {
                i16 = this.f62342h.right;
                return i16;
            }
            f14 = rectF.left;
            f15 = this.f62347j0;
        } else {
            if (this.f62308G) {
                i16 = this.f62342h.right;
                return i16;
            }
            f14 = rectF.left;
            f15 = this.f62347j0;
        }
        return f14 + f15;
    }

    /* renamed from: t0 */
    public void m51050t0(ColorStateList colorStateList) {
        if (this.f62354n != colorStateList) {
            this.f62354n = colorStateList;
            m51013a0();
        }
    }

    /* renamed from: u */
    public float m51051u() {
        return this.f62352m;
    }

    /* renamed from: u0 */
    public void m51052u0(int i14) {
        if (this.f62346j != i14) {
            this.f62346j = i14;
            m51013a0();
        }
    }

    /* renamed from: v */
    public Typeface m51053v() {
        Typeface typeface = this.f62365u;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: v0 */
    public void m51054v0(float f14) {
        if (this.f62350l != f14) {
            this.f62350l = f14;
            m51013a0();
        }
    }

    /* renamed from: w */
    public int m51055w() {
        return m51057x(this.f62356o);
    }

    /* renamed from: w0 */
    public void m51056w0(Typeface typeface) {
        if (m51058x0(typeface)) {
            m51013a0();
        }
    }

    /* renamed from: x */
    public final int m51057x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f62319R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: x0 */
    public final boolean m51058x0(Typeface typeface) {
        C78026a c78026a = this.f62303B;
        if (c78026a != null) {
            c78026a.m245182c();
        }
        if (this.f62370z == typeface) {
            return false;
        }
        this.f62370z = typeface;
        Typeface typefaceM245218b = C78032g.m245218b(this.f62328a.getContext().getResources().getConfiguration(), typeface);
        this.f62369y = typefaceM245218b;
        if (typefaceM245218b == null) {
            typefaceM245218b = this.f62370z;
        }
        this.f62368x = typefaceM245218b;
        return true;
    }

    /* renamed from: y */
    public final int m51059y() {
        return m51057x(this.f62354n);
    }

    /* renamed from: y0 */
    public void m51060y0(float f14) {
        float fM85882a = C28834a.m85882a(f14, 0.0f, 1.0f);
        if (fM85882a != this.f62330b) {
            this.f62330b = fM85882a;
            m51016c();
        }
    }

    /* renamed from: z */
    public int m51061z() {
        return this.f62358p;
    }

    /* renamed from: z0 */
    public void m51062z0(boolean z14) {
        this.f62332c = z14;
    }
}
