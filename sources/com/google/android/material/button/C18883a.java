package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18977o;
import com.google.android.material.ripple.RippleDrawableCompat;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import nl3.C55414a;
import p167d3.C21209a;
import p423m3.C46023c1;
import vl3.C78028c;
import wl3.C80033a;
import yl3.InterfaceC85712j;

/* compiled from: MaterialButtonHelper.java */
/* renamed from: com.google.android.material.button.a */
/* loaded from: classes10.dex */
public class C18883a {

    /* renamed from: u */
    public static final boolean f61698u = true;

    /* renamed from: v */
    public static final boolean f61699v = false;

    /* renamed from: a */
    public final MaterialButton f61700a;

    /* renamed from: b */
    @NonNull
    public C19006a f61701b;

    /* renamed from: c */
    public int f61702c;

    /* renamed from: d */
    public int f61703d;

    /* renamed from: e */
    public int f61704e;

    /* renamed from: f */
    public int f61705f;

    /* renamed from: g */
    public int f61706g;

    /* renamed from: h */
    public int f61707h;

    /* renamed from: i */
    public PorterDuff.Mode f61708i;

    /* renamed from: j */
    public ColorStateList f61709j;

    /* renamed from: k */
    public ColorStateList f61710k;

    /* renamed from: l */
    public ColorStateList f61711l;

    /* renamed from: m */
    public Drawable f61712m;

    /* renamed from: q */
    public boolean f61716q;

    /* renamed from: s */
    public LayerDrawable f61718s;

    /* renamed from: t */
    public int f61719t;

    /* renamed from: n */
    public boolean f61713n = false;

    /* renamed from: o */
    public boolean f61714o = false;

    /* renamed from: p */
    public boolean f61715p = false;

    /* renamed from: r */
    public boolean f61717r = true;

    public C18883a(MaterialButton materialButton, @NonNull C19006a c19006a) {
        this.f61700a = materialButton;
        this.f61701b = c19006a;
    }

    /* renamed from: A */
    public void m50232A(boolean z14) {
        this.f61713n = z14;
        m50241J();
    }

    /* renamed from: B */
    public void m50233B(ColorStateList colorStateList) {
        if (this.f61710k != colorStateList) {
            this.f61710k = colorStateList;
            m50241J();
        }
    }

    /* renamed from: C */
    public void m50234C(int i14) {
        if (this.f61707h != i14) {
            this.f61707h = i14;
            m50241J();
        }
    }

    /* renamed from: D */
    public void m50235D(ColorStateList colorStateList) {
        if (this.f61709j != colorStateList) {
            this.f61709j = colorStateList;
            if (m50248f() != null) {
                C21209a.m62332o(m50248f(), this.f61709j);
            }
        }
    }

    /* renamed from: E */
    public void m50236E(PorterDuff.Mode mode) {
        if (this.f61708i != mode) {
            this.f61708i = mode;
            if (m50248f() == null || this.f61708i == null) {
                return;
            }
            C21209a.m62333p(m50248f(), this.f61708i);
        }
    }

    /* renamed from: F */
    public void m50237F(boolean z14) {
        this.f61717r = z14;
    }

    /* renamed from: G */
    public final void m50238G(int i14, int i15) {
        int iM144963E = C46023c1.m144963E(this.f61700a);
        int paddingTop = this.f61700a.getPaddingTop();
        int iM144961D = C46023c1.m144961D(this.f61700a);
        int paddingBottom = this.f61700a.getPaddingBottom();
        int i16 = this.f61704e;
        int i17 = this.f61705f;
        this.f61705f = i15;
        this.f61704e = i14;
        if (!this.f61714o) {
            m50239H();
        }
        C46023c1.m144962D0(this.f61700a, iM144963E, (paddingTop + i14) - i16, iM144961D, (paddingBottom + i15) - i17);
    }

    /* renamed from: H */
    public final void m50239H() {
        this.f61700a.setInternalBackground(m50243a());
        MaterialShapeDrawable materialShapeDrawableM50248f = m50248f();
        if (materialShapeDrawableM50248f != null) {
            materialShapeDrawableM50248f.m51284a0(this.f61719t);
            materialShapeDrawableM50248f.setState(this.f61700a.getDrawableState());
        }
    }

    /* renamed from: I */
    public final void m50240I(@NonNull C19006a c19006a) {
        if (f61699v && !this.f61714o) {
            int iM144963E = C46023c1.m144963E(this.f61700a);
            int paddingTop = this.f61700a.getPaddingTop();
            int iM144961D = C46023c1.m144961D(this.f61700a);
            int paddingBottom = this.f61700a.getPaddingBottom();
            m50239H();
            C46023c1.m144962D0(this.f61700a, iM144963E, paddingTop, iM144961D, paddingBottom);
            return;
        }
        if (m50248f() != null) {
            m50248f().setShapeAppearanceModel(c19006a);
        }
        if (m50256n() != null) {
            m50256n().setShapeAppearanceModel(c19006a);
        }
        if (m50247e() != null) {
            m50247e().setShapeAppearanceModel(c19006a);
        }
    }

    /* renamed from: J */
    public final void m50241J() {
        MaterialShapeDrawable materialShapeDrawableM50248f = m50248f();
        MaterialShapeDrawable materialShapeDrawableM50256n = m50256n();
        if (materialShapeDrawableM50248f != null) {
            materialShapeDrawableM50248f.m51296i0(this.f61707h, this.f61710k);
            if (materialShapeDrawableM50256n != null) {
                materialShapeDrawableM50256n.m51294h0(this.f61707h, this.f61713n ? C55414a.m172601d(this.f61700a, C18818R.attr.colorSurface) : 0);
            }
        }
    }

    @NonNull
    /* renamed from: K */
    public final InsetDrawable m50242K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f61702c, this.f61704e, this.f61703d, this.f61705f);
    }

    /* renamed from: a */
    public final Drawable m50243a() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f61701b);
        materialShapeDrawable.m51275Q(this.f61700a.getContext());
        C21209a.m62332o(materialShapeDrawable, this.f61709j);
        PorterDuff.Mode mode = this.f61708i;
        if (mode != null) {
            C21209a.m62333p(materialShapeDrawable, mode);
        }
        materialShapeDrawable.m51296i0(this.f61707h, this.f61710k);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f61701b);
        materialShapeDrawable2.setTint(0);
        materialShapeDrawable2.m51294h0(this.f61707h, this.f61713n ? C55414a.m172601d(this.f61700a, C18818R.attr.colorSurface) : 0);
        if (f61698u) {
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.f61701b);
            this.f61712m = materialShapeDrawable3;
            C21209a.m62331n(materialShapeDrawable3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C80033a.m252421d(this.f61711l), m50242K(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f61712m);
            this.f61718s = rippleDrawable;
            return rippleDrawable;
        }
        RippleDrawableCompat rippleDrawableCompat = new RippleDrawableCompat(this.f61701b);
        this.f61712m = rippleDrawableCompat;
        C21209a.m62332o(rippleDrawableCompat, C80033a.m252421d(this.f61711l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable, this.f61712m});
        this.f61718s = layerDrawable;
        return m50242K(layerDrawable);
    }

    /* renamed from: b */
    public int m50244b() {
        return this.f61706g;
    }

    /* renamed from: c */
    public int m50245c() {
        return this.f61705f;
    }

    /* renamed from: d */
    public int m50246d() {
        return this.f61704e;
    }

    /* renamed from: e */
    public InterfaceC85712j m50247e() {
        LayerDrawable layerDrawable = this.f61718s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f61718s.getNumberOfLayers() > 2 ? (InterfaceC85712j) this.f61718s.getDrawable(2) : (InterfaceC85712j) this.f61718s.getDrawable(1);
    }

    /* renamed from: f */
    public MaterialShapeDrawable m50248f() {
        return m50249g(false);
    }

    /* renamed from: g */
    public final MaterialShapeDrawable m50249g(boolean z14) {
        LayerDrawable layerDrawable = this.f61718s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f61698u ? (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.f61718s.getDrawable(0)).getDrawable()).getDrawable(!z14 ? 1 : 0) : (MaterialShapeDrawable) this.f61718s.getDrawable(!z14 ? 1 : 0);
    }

    /* renamed from: h */
    public ColorStateList m50250h() {
        return this.f61711l;
    }

    @NonNull
    /* renamed from: i */
    public C19006a m50251i() {
        return this.f61701b;
    }

    /* renamed from: j */
    public ColorStateList m50252j() {
        return this.f61710k;
    }

    /* renamed from: k */
    public int m50253k() {
        return this.f61707h;
    }

    /* renamed from: l */
    public ColorStateList m50254l() {
        return this.f61709j;
    }

    /* renamed from: m */
    public PorterDuff.Mode m50255m() {
        return this.f61708i;
    }

    /* renamed from: n */
    public final MaterialShapeDrawable m50256n() {
        return m50249g(true);
    }

    /* renamed from: o */
    public boolean m50257o() {
        return this.f61714o;
    }

    /* renamed from: p */
    public boolean m50258p() {
        return this.f61716q;
    }

    /* renamed from: q */
    public boolean m50259q() {
        return this.f61717r;
    }

    /* renamed from: r */
    public void m50260r(@NonNull TypedArray typedArray) {
        this.f61702c = typedArray.getDimensionPixelOffset(C18818R.styleable.MaterialButton_android_insetLeft, 0);
        this.f61703d = typedArray.getDimensionPixelOffset(C18818R.styleable.MaterialButton_android_insetRight, 0);
        this.f61704e = typedArray.getDimensionPixelOffset(C18818R.styleable.MaterialButton_android_insetTop, 0);
        this.f61705f = typedArray.getDimensionPixelOffset(C18818R.styleable.MaterialButton_android_insetBottom, 0);
        if (typedArray.hasValue(C18818R.styleable.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(C18818R.styleable.MaterialButton_cornerRadius, -1);
            this.f61706g = dimensionPixelSize;
            m50268z(this.f61701b.m51343w(dimensionPixelSize));
            this.f61715p = true;
        }
        this.f61707h = typedArray.getDimensionPixelSize(C18818R.styleable.MaterialButton_strokeWidth, 0);
        this.f61708i = C18977o.m51126j(typedArray.getInt(C18818R.styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f61709j = C78028c.m245190a(this.f61700a.getContext(), typedArray, C18818R.styleable.MaterialButton_backgroundTint);
        this.f61710k = C78028c.m245190a(this.f61700a.getContext(), typedArray, C18818R.styleable.MaterialButton_strokeColor);
        this.f61711l = C78028c.m245190a(this.f61700a.getContext(), typedArray, C18818R.styleable.MaterialButton_rippleColor);
        this.f61716q = typedArray.getBoolean(C18818R.styleable.MaterialButton_android_checkable, false);
        this.f61719t = typedArray.getDimensionPixelSize(C18818R.styleable.MaterialButton_elevation, 0);
        this.f61717r = typedArray.getBoolean(C18818R.styleable.MaterialButton_toggleCheckedStateOnClick, true);
        int iM144963E = C46023c1.m144963E(this.f61700a);
        int paddingTop = this.f61700a.getPaddingTop();
        int iM144961D = C46023c1.m144961D(this.f61700a);
        int paddingBottom = this.f61700a.getPaddingBottom();
        if (typedArray.hasValue(C18818R.styleable.MaterialButton_android_background)) {
            m50262t();
        } else {
            m50239H();
        }
        C46023c1.m144962D0(this.f61700a, iM144963E + this.f61702c, paddingTop + this.f61704e, iM144961D + this.f61703d, paddingBottom + this.f61705f);
    }

    /* renamed from: s */
    public void m50261s(int i14) {
        if (m50248f() != null) {
            m50248f().setTint(i14);
        }
    }

    /* renamed from: t */
    public void m50262t() {
        this.f61714o = true;
        this.f61700a.setSupportBackgroundTintList(this.f61709j);
        this.f61700a.setSupportBackgroundTintMode(this.f61708i);
    }

    /* renamed from: u */
    public void m50263u(boolean z14) {
        this.f61716q = z14;
    }

    /* renamed from: v */
    public void m50264v(int i14) {
        if (this.f61715p && this.f61706g == i14) {
            return;
        }
        this.f61706g = i14;
        this.f61715p = true;
        m50268z(this.f61701b.m51343w(i14));
    }

    /* renamed from: w */
    public void m50265w(int i14) {
        m50238G(this.f61704e, i14);
    }

    /* renamed from: x */
    public void m50266x(int i14) {
        m50238G(i14, this.f61705f);
    }

    /* renamed from: y */
    public void m50267y(ColorStateList colorStateList) {
        if (this.f61711l != colorStateList) {
            this.f61711l = colorStateList;
            boolean z14 = f61698u;
            if (z14 && (this.f61700a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f61700a.getBackground()).setColor(C80033a.m252421d(colorStateList));
            } else {
                if (z14 || !(this.f61700a.getBackground() instanceof RippleDrawableCompat)) {
                    return;
                }
                ((RippleDrawableCompat) this.f61700a.getBackground()).setTintList(C80033a.m252421d(colorStateList));
            }
        }
    }

    /* renamed from: z */
    public void m50268z(@NonNull C19006a c19006a) {
        this.f61701b = c19006a;
        m50240I(c19006a);
    }
}
