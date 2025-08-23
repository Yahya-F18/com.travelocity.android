package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
class RoundRectDrawable extends Drawable {

    /* renamed from: a */
    public float f8483a;

    /* renamed from: c */
    public final RectF f8485c;

    /* renamed from: d */
    public final Rect f8486d;

    /* renamed from: e */
    public float f8487e;

    /* renamed from: h */
    public ColorStateList f8490h;

    /* renamed from: i */
    public PorterDuffColorFilter f8491i;

    /* renamed from: j */
    public ColorStateList f8492j;

    /* renamed from: f */
    public boolean f8488f = false;

    /* renamed from: g */
    public boolean f8489g = true;

    /* renamed from: k */
    public PorterDuff.Mode f8493k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public final Paint f8484b = new Paint(5);

    public RoundRectDrawable(ColorStateList colorStateList, float f14) {
        this.f8483a = f14;
        m5950e(colorStateList);
        this.f8485c = new RectF();
        this.f8486d = new Rect();
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m5946a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public ColorStateList m5947b() {
        return this.f8490h;
    }

    /* renamed from: c */
    public float m5948c() {
        return this.f8487e;
    }

    /* renamed from: d */
    public float m5949d() {
        return this.f8483a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z14;
        Paint paint = this.f8484b;
        if (this.f8491i == null || paint.getColorFilter() != null) {
            z14 = false;
        } else {
            paint.setColorFilter(this.f8491i);
            z14 = true;
        }
        RectF rectF = this.f8485c;
        float f14 = this.f8483a;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        if (z14) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: e */
    public final void m5950e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f8490h = colorStateList;
        this.f8484b.setColor(colorStateList.getColorForState(getState(), this.f8490h.getDefaultColor()));
    }

    /* renamed from: f */
    public void m5951f(ColorStateList colorStateList) {
        m5950e(colorStateList);
        invalidateSelf();
    }

    /* renamed from: g */
    public void m5952g(float f14, boolean z14, boolean z15) {
        if (f14 == this.f8487e && this.f8488f == z14 && this.f8489g == z15) {
            return;
        }
        this.f8487e = f14;
        this.f8488f = z14;
        this.f8489g = z15;
        m5954i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f8486d, this.f8483a);
    }

    /* renamed from: h */
    public void m5953h(float f14) {
        if (f14 == this.f8483a) {
            return;
        }
        this.f8483a = f14;
        m5954i(null);
        invalidateSelf();
    }

    /* renamed from: i */
    public final void m5954i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f8485c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f8486d.set(rect);
        if (this.f8488f) {
            this.f8486d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m5955a(this.f8487e, this.f8483a, this.f8489g)), (int) Math.ceil(RoundRectDrawableWithShadow.m5956b(this.f8487e, this.f8483a, this.f8489g)));
            this.f8485c.set(this.f8486d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f8492j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f8490h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m5954i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f8490h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z14 = colorForState != this.f8484b.getColor();
        if (z14) {
            this.f8484b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f8492j;
        if (colorStateList2 == null || (mode = this.f8493k) == null) {
            return z14;
        }
        this.f8491i = m5946a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f8484b.setAlpha(i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8484b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f8492j = colorStateList;
        this.f8491i = m5946a(colorStateList, this.f8493k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f8493k = mode;
        this.f8491i = m5946a(this.f8492j, mode);
        invalidateSelf();
    }
}
