package androidx.appcompat.graphics.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import p167d3.C21209a;

/* loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {

    /* renamed from: m */
    public static final float f7644m = (float) Math.toRadians(45.0d);

    /* renamed from: a */
    public final Paint f7645a;

    /* renamed from: b */
    public float f7646b;

    /* renamed from: c */
    public float f7647c;

    /* renamed from: d */
    public float f7648d;

    /* renamed from: e */
    public float f7649e;

    /* renamed from: f */
    public boolean f7650f;

    /* renamed from: g */
    public final Path f7651g;

    /* renamed from: h */
    public final int f7652h;

    /* renamed from: i */
    public boolean f7653i;

    /* renamed from: j */
    public float f7654j;

    /* renamed from: k */
    public float f7655k;

    /* renamed from: l */
    public int f7656l;

    /* renamed from: b */
    public static float m5146b(float f14, float f15, float f16) {
        return f14 + ((f15 - f14) * f16);
    }

    /* renamed from: a */
    public float m5147a() {
        return this.f7654j;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int i14 = this.f7656l;
        boolean z14 = false;
        if (i14 != 0 && (i14 == 1 || (i14 == 3 ? C21209a.m62323f(this) == 0 : C21209a.m62323f(this) == 1))) {
            z14 = true;
        }
        float f14 = this.f7646b;
        float fM5146b = m5146b(this.f7647c, (float) Math.sqrt(f14 * f14 * 2.0f), this.f7654j);
        float fM5146b2 = m5146b(this.f7647c, this.f7648d, this.f7654j);
        float fRound = Math.round(m5146b(0.0f, this.f7655k, this.f7654j));
        float fM5146b3 = m5146b(0.0f, f7644m, this.f7654j);
        float fM5146b4 = m5146b(z14 ? 0.0f : -180.0f, z14 ? 180.0f : 0.0f, this.f7654j);
        double d14 = fM5146b;
        double d15 = fM5146b3;
        boolean z15 = z14;
        float fRound2 = Math.round(Math.cos(d15) * d14);
        float fRound3 = Math.round(d14 * Math.sin(d15));
        this.f7651g.rewind();
        float fM5146b5 = m5146b(this.f7649e + this.f7645a.getStrokeWidth(), -this.f7655k, this.f7654j);
        float f15 = (-fM5146b2) / 2.0f;
        this.f7651g.moveTo(f15 + fRound, 0.0f);
        this.f7651g.rLineTo(fM5146b2 - (fRound * 2.0f), 0.0f);
        this.f7651g.moveTo(f15, fM5146b5);
        this.f7651g.rLineTo(fRound2, fRound3);
        this.f7651g.moveTo(f15, -fM5146b5);
        this.f7651g.rLineTo(fRound2, -fRound3);
        this.f7651g.close();
        canvas.save();
        float strokeWidth = this.f7645a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (r5 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f7649e);
        if (this.f7650f) {
            canvas.rotate(fM5146b4 * (this.f7653i ^ z15 ? -1 : 1));
        } else if (z15) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f7651g, this.f7645a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f7652h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f7652h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        if (i14 != this.f7645a.getAlpha()) {
            this.f7645a.setAlpha(i14);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7645a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f14) {
        if (this.f7654j != f14) {
            this.f7654j = f14;
            invalidateSelf();
        }
    }
}
