package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.C1533R;
import p167d3.C21209a;
import p423m3.C46023c1;

/* compiled from: AppCompatSeekBarHelper.java */
/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes.dex */
public class C1700l extends C1696j {

    /* renamed from: d */
    public final SeekBar f8330d;

    /* renamed from: e */
    public Drawable f8331e;

    /* renamed from: f */
    public ColorStateList f8332f;

    /* renamed from: g */
    public PorterDuff.Mode f8333g;

    /* renamed from: h */
    public boolean f8334h;

    /* renamed from: i */
    public boolean f8335i;

    public C1700l(SeekBar seekBar) {
        super(seekBar);
        this.f8332f = null;
        this.f8333g = null;
        this.f8334h = false;
        this.f8335i = false;
        this.f8330d = seekBar;
    }

    @Override // androidx.appcompat.widget.C1696j
    /* renamed from: c */
    public void mo5696c(AttributeSet attributeSet, int i14) {
        super.mo5696c(attributeSet, i14);
        C1689f0 c1689f0M5657v = C1689f0.m5657v(this.f8330d.getContext(), attributeSet, C1533R.styleable.AppCompatSeekBar, i14, 0);
        SeekBar seekBar = this.f8330d;
        C46023c1.m145017l0(seekBar, seekBar.getContext(), C1533R.styleable.AppCompatSeekBar, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        Drawable drawableM5665h = c1689f0M5657v.m5665h(C1533R.styleable.AppCompatSeekBar_android_thumb);
        if (drawableM5665h != null) {
            this.f8330d.setThumb(drawableM5665h);
        }
        m5748j(c1689f0M5657v.m5664g(C1533R.styleable.AppCompatSeekBar_tickMark));
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f8333g = C1709r.m5827e(c1689f0M5657v.m5668k(C1533R.styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f8333g);
            this.f8335i = true;
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f8332f = c1689f0M5657v.m5660c(C1533R.styleable.AppCompatSeekBar_tickMarkTint);
            this.f8334h = true;
        }
        c1689f0M5657v.m5678x();
        m5744f();
    }

    /* renamed from: f */
    public final void m5744f() {
        Drawable drawable = this.f8331e;
        if (drawable != null) {
            if (this.f8334h || this.f8335i) {
                Drawable drawableM62335r = C21209a.m62335r(drawable.mutate());
                this.f8331e = drawableM62335r;
                if (this.f8334h) {
                    C21209a.m62332o(drawableM62335r, this.f8332f);
                }
                if (this.f8335i) {
                    C21209a.m62333p(this.f8331e, this.f8333g);
                }
                if (this.f8331e.isStateful()) {
                    this.f8331e.setState(this.f8330d.getDrawableState());
                }
            }
        }
    }

    /* renamed from: g */
    public void m5745g(Canvas canvas) {
        if (this.f8331e != null) {
            int max = this.f8330d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f8331e.getIntrinsicWidth();
                int intrinsicHeight = this.f8331e.getIntrinsicHeight();
                int i14 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i15 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f8331e.setBounds(-i14, -i15, i14, i15);
                float width = ((this.f8330d.getWidth() - this.f8330d.getPaddingLeft()) - this.f8330d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f8330d.getPaddingLeft(), this.f8330d.getHeight() / 2);
                for (int i16 = 0; i16 <= max; i16++) {
                    this.f8331e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* renamed from: h */
    public void m5746h() {
        Drawable drawable = this.f8331e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f8330d.getDrawableState())) {
            this.f8330d.invalidateDrawable(drawable);
        }
    }

    /* renamed from: i */
    public void m5747i() {
        Drawable drawable = this.f8331e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: j */
    public void m5748j(Drawable drawable) {
        Drawable drawable2 = this.f8331e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8331e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f8330d);
            C21209a.m62330m(drawable, this.f8330d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f8330d.getDrawableState());
            }
            m5744f();
        }
        this.f8330d.invalidate();
    }
}
