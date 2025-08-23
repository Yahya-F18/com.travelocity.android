package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.C19007b;
import p052c3.C7441b;
import pl3.C60556a;

/* loaded from: classes10.dex */
class BorderDrawable extends Drawable {

    /* renamed from: b */
    @NonNull
    public final Paint f62120b;

    /* renamed from: h */
    public float f62126h;

    /* renamed from: i */
    public int f62127i;

    /* renamed from: j */
    public int f62128j;

    /* renamed from: k */
    public int f62129k;

    /* renamed from: l */
    public int f62130l;

    /* renamed from: m */
    public int f62131m;

    /* renamed from: o */
    public C19006a f62133o;

    /* renamed from: p */
    public ColorStateList f62134p;

    /* renamed from: a */
    public final C19007b f62119a = C19007b.m51378k();

    /* renamed from: c */
    public final Path f62121c = new Path();

    /* renamed from: d */
    public final Rect f62122d = new Rect();

    /* renamed from: e */
    public final RectF f62123e = new RectF();

    /* renamed from: f */
    public final RectF f62124f = new RectF();

    /* renamed from: g */
    public final C18945b f62125g = new C18945b();

    /* renamed from: n */
    public boolean f62132n = true;

    /* renamed from: com.google.android.material.floatingactionbutton.BorderDrawable$b */
    public class C18945b extends Drawable.ConstantState {
        public C18945b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return BorderDrawable.this;
        }
    }

    public BorderDrawable(C19006a c19006a) {
        this.f62133o = c19006a;
        Paint paint = new Paint(1);
        this.f62120b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @NonNull
    /* renamed from: a */
    public final Shader m50817a() {
        copyBounds(this.f62122d);
        float fHeight = this.f62126h / r1.height();
        return new LinearGradient(0.0f, r1.top, 0.0f, r1.bottom, new int[]{C7441b.m31274l(this.f62127i, this.f62131m), C7441b.m31274l(this.f62128j, this.f62131m), C7441b.m31274l(C7441b.m31279q(this.f62128j, 0), this.f62131m), C7441b.m31274l(C7441b.m31279q(this.f62130l, 0), this.f62131m), C7441b.m31274l(this.f62130l, this.f62131m), C7441b.m31274l(this.f62129k, this.f62131m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @NonNull
    /* renamed from: b */
    public RectF m50818b() {
        this.f62124f.set(getBounds());
        return this.f62124f;
    }

    /* renamed from: c */
    public void m50819c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f62131m = colorStateList.getColorForState(getState(), this.f62131m);
        }
        this.f62134p = colorStateList;
        this.f62132n = true;
        invalidateSelf();
    }

    /* renamed from: d */
    public void m50820d(float f14) {
        if (this.f62126h != f14) {
            this.f62126h = f14;
            this.f62120b.setStrokeWidth(f14 * 1.3333f);
            this.f62132n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f62132n) {
            this.f62120b.setShader(m50817a());
            this.f62132n = false;
        }
        float strokeWidth = this.f62120b.getStrokeWidth() / 2.0f;
        copyBounds(this.f62122d);
        this.f62123e.set(this.f62122d);
        float fMin = Math.min(this.f62133o.m51338r().mo269158a(m50818b()), this.f62123e.width() / 2.0f);
        if (this.f62133o.m51341u(m50818b())) {
            this.f62123e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f62123e, fMin, fMin, this.f62120b);
        }
    }

    /* renamed from: e */
    public void m50821e(int i14, int i15, int i16, int i17) {
        this.f62127i = i14;
        this.f62128j = i15;
        this.f62129k = i16;
        this.f62130l = i17;
    }

    /* renamed from: f */
    public void m50822f(C19006a c19006a) {
        this.f62133o = c19006a;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f62125g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f62126h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f62133o.m51341u(m50818b())) {
            outline.setRoundRect(getBounds(), this.f62133o.m51338r().mo269158a(m50818b()));
        } else {
            copyBounds(this.f62122d);
            this.f62123e.set(this.f62122d);
            this.f62119a.m51382d(this.f62133o, 1.0f, this.f62123e, this.f62121c);
            C60556a.m189143f(outline, this.f62121c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        if (!this.f62133o.m51341u(m50818b())) {
            return true;
        }
        int iRound = Math.round(this.f62126h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f62134p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f62132n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f62134p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f62131m)) != this.f62131m) {
            this.f62132n = true;
            this.f62131m = colorForState;
        }
        if (this.f62132n) {
            invalidateSelf();
        }
        return this.f62132n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f62120b.setAlpha(i14);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f62120b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
