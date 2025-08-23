package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3774e;
import p273h.C31123a;
import p423m3.C46023c1;

/* compiled from: AppCompatImageHelper.java */
/* renamed from: androidx.appcompat.widget.h */
/* loaded from: classes.dex */
public class C1692h {

    /* renamed from: a */
    @NonNull
    public final ImageView f8296a;

    /* renamed from: b */
    public C1685d0 f8297b;

    /* renamed from: c */
    public C1685d0 f8298c;

    /* renamed from: d */
    public C1685d0 f8299d;

    /* renamed from: e */
    public int f8300e = 0;

    public C1692h(@NonNull ImageView imageView) {
        this.f8296a = imageView;
    }

    /* renamed from: a */
    public final boolean m5680a(@NonNull Drawable drawable) {
        if (this.f8299d == null) {
            this.f8299d = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8299d;
        c1685d0.m5642a();
        ColorStateList colorStateListM16609a = C3774e.m16609a(this.f8296a);
        if (colorStateListM16609a != null) {
            c1685d0.f8286d = true;
            c1685d0.f8283a = colorStateListM16609a;
        }
        PorterDuff.Mode modeM16610b = C3774e.m16610b(this.f8296a);
        if (modeM16610b != null) {
            c1685d0.f8285c = true;
            c1685d0.f8284b = modeM16610b;
        }
        if (!c1685d0.f8286d && !c1685d0.f8285c) {
            return false;
        }
        C1684d.m5624i(drawable, c1685d0, this.f8296a.getDrawableState());
        return true;
    }

    /* renamed from: b */
    public void m5681b() {
        if (this.f8296a.getDrawable() != null) {
            this.f8296a.getDrawable().setLevel(this.f8300e);
        }
    }

    /* renamed from: c */
    public void m5682c() {
        Drawable drawable = this.f8296a.getDrawable();
        if (drawable != null) {
            C1709r.m5824b(drawable);
        }
        if (drawable != null) {
            if (m5691l() && m5680a(drawable)) {
                return;
            }
            C1685d0 c1685d0 = this.f8298c;
            if (c1685d0 != null) {
                C1684d.m5624i(drawable, c1685d0, this.f8296a.getDrawableState());
                return;
            }
            C1685d0 c1685d02 = this.f8297b;
            if (c1685d02 != null) {
                C1684d.m5624i(drawable, c1685d02, this.f8296a.getDrawableState());
            }
        }
    }

    /* renamed from: d */
    public ColorStateList m5683d() {
        C1685d0 c1685d0 = this.f8298c;
        if (c1685d0 != null) {
            return c1685d0.f8283a;
        }
        return null;
    }

    /* renamed from: e */
    public PorterDuff.Mode m5684e() {
        C1685d0 c1685d0 = this.f8298c;
        if (c1685d0 != null) {
            return c1685d0.f8284b;
        }
        return null;
    }

    /* renamed from: f */
    public boolean m5685f() {
        return !(this.f8296a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: g */
    public void m5686g(AttributeSet attributeSet, int i14) {
        int iM5671n;
        C1689f0 c1689f0M5657v = C1689f0.m5657v(this.f8296a.getContext(), attributeSet, C1533R.styleable.AppCompatImageView, i14, 0);
        ImageView imageView = this.f8296a;
        C46023c1.m145017l0(imageView, imageView.getContext(), C1533R.styleable.AppCompatImageView, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        try {
            Drawable drawable = this.f8296a.getDrawable();
            if (drawable == null && (iM5671n = c1689f0M5657v.m5671n(C1533R.styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = C31123a.m92802b(this.f8296a.getContext(), iM5671n)) != null) {
                this.f8296a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C1709r.m5824b(drawable);
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatImageView_tint)) {
                C3774e.m16611c(this.f8296a, c1689f0M5657v.m5660c(C1533R.styleable.AppCompatImageView_tint));
            }
            if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatImageView_tintMode)) {
                C3774e.m16612d(this.f8296a, C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.AppCompatImageView_tintMode, -1), null));
            }
            c1689f0M5657v.m5678x();
        } catch (Throwable th4) {
            c1689f0M5657v.m5678x();
            throw th4;
        }
    }

    /* renamed from: h */
    public void m5687h(@NonNull Drawable drawable) {
        this.f8300e = drawable.getLevel();
    }

    /* renamed from: i */
    public void m5688i(int i14) {
        if (i14 != 0) {
            Drawable drawableM92802b = C31123a.m92802b(this.f8296a.getContext(), i14);
            if (drawableM92802b != null) {
                C1709r.m5824b(drawableM92802b);
            }
            this.f8296a.setImageDrawable(drawableM92802b);
        } else {
            this.f8296a.setImageDrawable(null);
        }
        m5682c();
    }

    /* renamed from: j */
    public void m5689j(ColorStateList colorStateList) {
        if (this.f8298c == null) {
            this.f8298c = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8298c;
        c1685d0.f8283a = colorStateList;
        c1685d0.f8286d = true;
        m5682c();
    }

    /* renamed from: k */
    public void m5690k(PorterDuff.Mode mode) {
        if (this.f8298c == null) {
            this.f8298c = new C1685d0();
        }
        C1685d0 c1685d0 = this.f8298c;
        c1685d0.f8284b = mode;
        c1685d0.f8285c = true;
        m5682c();
    }

    /* renamed from: l */
    public final boolean m5691l() {
        return this.f8297b != null;
    }
}
