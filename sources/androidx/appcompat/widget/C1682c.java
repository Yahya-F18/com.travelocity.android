package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3772c;
import p167d3.C21209a;
import p273h.C31123a;
import p423m3.C46023c1;

/* compiled from: AppCompatCompoundButtonHelper.java */
/* renamed from: androidx.appcompat.widget.c */
/* loaded from: classes.dex */
public class C1682c {

    /* renamed from: a */
    @NonNull
    public final CompoundButton f8264a;

    /* renamed from: b */
    public ColorStateList f8265b = null;

    /* renamed from: c */
    public PorterDuff.Mode f8266c = null;

    /* renamed from: d */
    public boolean f8267d = false;

    /* renamed from: e */
    public boolean f8268e = false;

    /* renamed from: f */
    public boolean f8269f;

    public C1682c(@NonNull CompoundButton compoundButton) {
        this.f8264a = compoundButton;
    }

    /* renamed from: a */
    public void m5611a() {
        Drawable drawableM16591a = C3772c.m16591a(this.f8264a);
        if (drawableM16591a != null) {
            if (this.f8267d || this.f8268e) {
                Drawable drawableMutate = C21209a.m62335r(drawableM16591a).mutate();
                if (this.f8267d) {
                    C21209a.m62332o(drawableMutate, this.f8265b);
                }
                if (this.f8268e) {
                    C21209a.m62333p(drawableMutate, this.f8266c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f8264a.getDrawableState());
                }
                this.f8264a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* renamed from: b */
    public ColorStateList m5612b() {
        return this.f8265b;
    }

    /* renamed from: c */
    public PorterDuff.Mode m5613c() {
        return this.f8266c;
    }

    /* renamed from: d */
    public void m5614d(AttributeSet attributeSet, int i14) {
        int iM5671n;
        int iM5671n2;
        C1689f0 c1689f0M5657v = C1689f0.m5657v(this.f8264a.getContext(), attributeSet, C1533R.styleable.CompoundButton, i14, 0);
        CompoundButton compoundButton = this.f8264a;
        C46023c1.m145017l0(compoundButton, compoundButton.getContext(), C1533R.styleable.CompoundButton, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        try {
            if (c1689f0M5657v.m5676s(C1533R.styleable.CompoundButton_buttonCompat) && (iM5671n2 = c1689f0M5657v.m5671n(C1533R.styleable.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f8264a;
                    compoundButton2.setButtonDrawable(C31123a.m92802b(compoundButton2.getContext(), iM5671n2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (c1689f0M5657v.m5676s(C1533R.styleable.CompoundButton_android_button) && (iM5671n = c1689f0M5657v.m5671n(C1533R.styleable.CompoundButton_android_button, 0)) != 0) {
                CompoundButton compoundButton3 = this.f8264a;
                compoundButton3.setButtonDrawable(C31123a.m92802b(compoundButton3.getContext(), iM5671n));
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.CompoundButton_buttonTint)) {
                C3772c.m16594d(this.f8264a, c1689f0M5657v.m5660c(C1533R.styleable.CompoundButton_buttonTint));
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.CompoundButton_buttonTintMode)) {
                C3772c.m16595e(this.f8264a, C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.CompoundButton_buttonTintMode, -1), null));
            }
            c1689f0M5657v.m5678x();
        } catch (Throwable th4) {
            c1689f0M5657v.m5678x();
            throw th4;
        }
    }

    /* renamed from: e */
    public void m5615e() {
        if (this.f8269f) {
            this.f8269f = false;
        } else {
            this.f8269f = true;
            m5611a();
        }
    }

    /* renamed from: f */
    public void m5616f(ColorStateList colorStateList) {
        this.f8265b = colorStateList;
        this.f8267d = true;
        m5611a();
    }

    /* renamed from: g */
    public void m5617g(PorterDuff.Mode mode) {
        this.f8266c = mode;
        this.f8268e = true;
        m5611a();
    }
}
