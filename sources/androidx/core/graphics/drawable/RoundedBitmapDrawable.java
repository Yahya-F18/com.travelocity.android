package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public abstract class RoundedBitmapDrawable extends Drawable {

    /* renamed from: a */
    public final Bitmap f21212a;

    /* renamed from: b */
    public int f21213b;

    /* renamed from: c */
    public final Paint f21214c;

    /* renamed from: d */
    public final BitmapShader f21215d;

    /* renamed from: e */
    public final Matrix f21216e;

    /* renamed from: f */
    public float f21217f;

    /* renamed from: g */
    public final Rect f21218g;

    /* renamed from: h */
    public final RectF f21219h;

    /* renamed from: i */
    public boolean f21220i;

    /* renamed from: j */
    public boolean f21221j;

    /* renamed from: k */
    public int f21222k;

    /* renamed from: l */
    public int f21223l;

    /* renamed from: c */
    public static boolean m16540c(float f14) {
        return f14 > 0.05f;
    }

    /* renamed from: a */
    public final Bitmap m16541a() {
        return this.f21212a;
    }

    /* renamed from: b */
    public void m16542b(int i14, int i15, int i16, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public final void m16543d() {
        this.f21217f = Math.min(this.f21223l, this.f21222k) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Bitmap bitmap = this.f21212a;
        if (bitmap == null) {
            return;
        }
        m16544e();
        if (this.f21214c.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f21218g, this.f21214c);
            return;
        }
        RectF rectF = this.f21219h;
        float f14 = this.f21217f;
        canvas.drawRoundRect(rectF, f14, f14, this.f21214c);
    }

    /* renamed from: e */
    public void m16544e() {
        RoundedBitmapDrawable roundedBitmapDrawable;
        if (this.f21220i) {
            if (this.f21221j) {
                int iMin = Math.min(this.f21222k, this.f21223l);
                roundedBitmapDrawable = this;
                roundedBitmapDrawable.m16542b(this.f21213b, iMin, iMin, getBounds(), this.f21218g);
                int iMin2 = Math.min(roundedBitmapDrawable.f21218g.width(), roundedBitmapDrawable.f21218g.height());
                roundedBitmapDrawable.f21218g.inset(Math.max(0, (roundedBitmapDrawable.f21218g.width() - iMin2) / 2), Math.max(0, (roundedBitmapDrawable.f21218g.height() - iMin2) / 2));
                roundedBitmapDrawable.f21217f = iMin2 * 0.5f;
            } else {
                roundedBitmapDrawable = this;
                roundedBitmapDrawable.m16542b(roundedBitmapDrawable.f21213b, roundedBitmapDrawable.f21222k, roundedBitmapDrawable.f21223l, roundedBitmapDrawable.getBounds(), roundedBitmapDrawable.f21218g);
            }
            roundedBitmapDrawable.f21219h.set(roundedBitmapDrawable.f21218g);
            if (roundedBitmapDrawable.f21215d != null) {
                Matrix matrix = roundedBitmapDrawable.f21216e;
                RectF rectF = roundedBitmapDrawable.f21219h;
                matrix.setTranslate(rectF.left, rectF.top);
                roundedBitmapDrawable.f21216e.preScale(roundedBitmapDrawable.f21219h.width() / roundedBitmapDrawable.f21212a.getWidth(), roundedBitmapDrawable.f21219h.height() / roundedBitmapDrawable.f21212a.getHeight());
                roundedBitmapDrawable.f21215d.setLocalMatrix(roundedBitmapDrawable.f21216e);
                roundedBitmapDrawable.f21214c.setShader(roundedBitmapDrawable.f21215d);
            }
            roundedBitmapDrawable.f21220i = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f21214c.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f21214c.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f21223l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f21222k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f21213b != 119 || this.f21221j || (bitmap = this.f21212a) == null || bitmap.hasAlpha() || this.f21214c.getAlpha() < 255 || m16540c(this.f21217f)) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        if (this.f21221j) {
            m16543d();
        }
        this.f21220i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        if (i14 != this.f21214c.getAlpha()) {
            this.f21214c.setAlpha(i14);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f21214c.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z14) {
        this.f21214c.setDither(z14);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z14) {
        this.f21214c.setFilterBitmap(z14);
        invalidateSelf();
    }
}
