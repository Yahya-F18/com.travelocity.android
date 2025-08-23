package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p423m3.C46023c1;

/* compiled from: AppCompatBackgroundHelper.java */
/* renamed from: androidx.appcompat.widget.a */
/* loaded from: classes.dex */
public class C1678a {

    /* renamed from: a */
    @NonNull
    public final View f8242a;

    /* renamed from: d */
    public C1685d0 f8245d;

    /* renamed from: e */
    public C1685d0 f8246e;

    /* renamed from: f */
    public C1685d0 f8247f;

    /* renamed from: c */
    public int f8244c = -1;

    /* renamed from: b */
    public final C1684d f8243b = C1684d.m5621b();

    public C1678a(@NonNull View view) {
        this.f8242a = view;
    }

    /* renamed from: a */
    public final boolean m5587a(@NonNull Drawable drawable) {
        if (this.f8247f == null) {
            this.f8247f = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8247f;
        c1685d0.m5642a();
        ColorStateList colorStateListM145026q = C46023c1.m145026q(this.f8242a);
        if (colorStateListM145026q != null) {
            c1685d0.f8286d = true;
            c1685d0.f8283a = colorStateListM145026q;
        }
        PorterDuff.Mode modeM145028r = C46023c1.m145028r(this.f8242a);
        if (modeM145028r != null) {
            c1685d0.f8285c = true;
            c1685d0.f8284b = modeM145028r;
        }
        if (!c1685d0.f8286d && !c1685d0.f8285c) {
            return false;
        }
        C1684d.m5624i(drawable, c1685d0, this.f8242a.getDrawableState());
        return true;
    }

    /* renamed from: b */
    public void m5588b() {
        Drawable background = this.f8242a.getBackground();
        if (background != null) {
            if (m5597k() && m5587a(background)) {
                return;
            }
            C1685d0 c1685d0 = this.f8246e;
            if (c1685d0 != null) {
                C1684d.m5624i(background, c1685d0, this.f8242a.getDrawableState());
                return;
            }
            C1685d0 c1685d02 = this.f8245d;
            if (c1685d02 != null) {
                C1684d.m5624i(background, c1685d02, this.f8242a.getDrawableState());
            }
        }
    }

    /* renamed from: c */
    public ColorStateList m5589c() {
        C1685d0 c1685d0 = this.f8246e;
        if (c1685d0 != null) {
            return c1685d0.f8283a;
        }
        return null;
    }

    /* renamed from: d */
    public PorterDuff.Mode m5590d() {
        C1685d0 c1685d0 = this.f8246e;
        if (c1685d0 != null) {
            return c1685d0.f8284b;
        }
        return null;
    }

    /* renamed from: e */
    public void m5591e(AttributeSet attributeSet, int i14) {
        C1689f0 c1689f0M5657v = C1689f0.m5657v(this.f8242a.getContext(), attributeSet, C1533R.styleable.ViewBackgroundHelper, i14, 0);
        View view = this.f8242a;
        C46023c1.m145017l0(view, view.getContext(), C1533R.styleable.ViewBackgroundHelper, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        try {
            if (c1689f0M5657v.m5676s(C1533R.styleable.ViewBackgroundHelper_android_background)) {
                this.f8244c = c1689f0M5657v.m5671n(C1533R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListM5627f = this.f8243b.m5627f(this.f8242a.getContext(), this.f8244c);
                if (colorStateListM5627f != null) {
                    m5594h(colorStateListM5627f);
                }
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.ViewBackgroundHelper_backgroundTint)) {
                C46023c1.m145031s0(this.f8242a, c1689f0M5657v.m5660c(C1533R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                C46023c1.m145033t0(this.f8242a, C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
            c1689f0M5657v.m5678x();
        } catch (Throwable th4) {
            c1689f0M5657v.m5678x();
            throw th4;
        }
    }

    /* renamed from: f */
    public void m5592f(Drawable drawable) {
        this.f8244c = -1;
        m5594h(null);
        m5588b();
    }

    /* renamed from: g */
    public void m5593g(int i14) {
        this.f8244c = i14;
        C1684d c1684d = this.f8243b;
        m5594h(c1684d != null ? c1684d.m5627f(this.f8242a.getContext(), i14) : null);
        m5588b();
    }

    /* renamed from: h */
    public void m5594h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f8245d == null) {
                this.f8245d = new C1685d0();
            }
            C1685d0 c1685d0 = this.f8245d;
            c1685d0.f8283a = colorStateList;
            c1685d0.f8286d = true;
        } else {
            this.f8245d = null;
        }
        m5588b();
    }

    /* renamed from: i */
    public void m5595i(ColorStateList colorStateList) {
        if (this.f8246e == null) {
            this.f8246e = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8246e;
        c1685d0.f8283a = colorStateList;
        c1685d0.f8286d = true;
        m5588b();
    }

    /* renamed from: j */
    public void m5596j(PorterDuff.Mode mode) {
        if (this.f8246e == null) {
            this.f8246e = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8246e;
        c1685d0.f8284b = mode;
        c1685d0.f8285c = true;
        m5588b();
    }

    /* renamed from: k */
    public final boolean m5597k() {
        return this.f8245d != null;
    }
}
