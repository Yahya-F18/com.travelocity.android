package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.C19007b;
import com.google.android.material.shape.MaterialShapeDrawable;
import p273h.C31123a;
import vl3.C78028c;
import yl3.InterfaceC85712j;

/* loaded from: classes10.dex */
public class ShapeableImageView extends AppCompatImageView implements InterfaceC85712j {

    /* renamed from: v */
    public static final int f62243v = C18818R.style.Widget_MaterialComponents_ShapeableImageView;

    /* renamed from: d */
    public final C19007b f62244d;

    /* renamed from: e */
    public final RectF f62245e;

    /* renamed from: f */
    public final RectF f62246f;

    /* renamed from: g */
    public final Paint f62247g;

    /* renamed from: h */
    public final Paint f62248h;

    /* renamed from: i */
    public final Path f62249i;

    /* renamed from: j */
    public ColorStateList f62250j;

    /* renamed from: k */
    public MaterialShapeDrawable f62251k;

    /* renamed from: l */
    public C19006a f62252l;

    /* renamed from: m */
    public float f62253m;

    /* renamed from: n */
    public Path f62254n;

    /* renamed from: o */
    public int f62255o;

    /* renamed from: p */
    public int f62256p;

    /* renamed from: q */
    public int f62257q;

    /* renamed from: r */
    public int f62258r;

    /* renamed from: s */
    public int f62259s;

    /* renamed from: t */
    public int f62260t;

    /* renamed from: u */
    public boolean f62261u;

    @TargetApi(21)
    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    public class C18956a extends ViewOutlineProvider {

        /* renamed from: a */
        public final Rect f62262a = new Rect();

        public C18956a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f62252l == null) {
                return;
            }
            if (ShapeableImageView.this.f62251k == null) {
                ShapeableImageView.this.f62251k = new MaterialShapeDrawable(ShapeableImageView.this.f62252l);
            }
            ShapeableImageView.this.f62245e.round(this.f62262a);
            ShapeableImageView.this.f62251k.setBounds(this.f62262a);
            ShapeableImageView.this.f62251k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private boolean m50947i() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: g */
    public final void m50948g(Canvas canvas) {
        if (this.f62250j == null) {
            return;
        }
        this.f62247g.setStrokeWidth(this.f62253m);
        int colorForState = this.f62250j.getColorForState(getDrawableState(), this.f62250j.getDefaultColor());
        if (this.f62253m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f62247g.setColor(colorForState);
        canvas.drawPath(this.f62249i, this.f62247g);
    }

    public int getContentPaddingBottom() {
        return this.f62258r;
    }

    public final int getContentPaddingEnd() {
        int i14 = this.f62260t;
        return i14 != Integer.MIN_VALUE ? i14 : m50947i() ? this.f62255o : this.f62257q;
    }

    public int getContentPaddingLeft() {
        int i14;
        int i15;
        if (m50949h()) {
            if (m50947i() && (i15 = this.f62260t) != Integer.MIN_VALUE) {
                return i15;
            }
            if (!m50947i() && (i14 = this.f62259s) != Integer.MIN_VALUE) {
                return i14;
            }
        }
        return this.f62255o;
    }

    public int getContentPaddingRight() {
        int i14;
        int i15;
        if (m50949h()) {
            if (m50947i() && (i15 = this.f62259s) != Integer.MIN_VALUE) {
                return i15;
            }
            if (!m50947i() && (i14 = this.f62260t) != Integer.MIN_VALUE) {
                return i14;
            }
        }
        return this.f62257q;
    }

    public final int getContentPaddingStart() {
        int i14 = this.f62259s;
        return i14 != Integer.MIN_VALUE ? i14 : m50947i() ? this.f62257q : this.f62255o;
    }

    public int getContentPaddingTop() {
        return this.f62256p;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public C19006a getShapeAppearanceModel() {
        return this.f62252l;
    }

    public ColorStateList getStrokeColor() {
        return this.f62250j;
    }

    public float getStrokeWidth() {
        return this.f62253m;
    }

    /* renamed from: h */
    public final boolean m50949h() {
        return (this.f62259s == Integer.MIN_VALUE && this.f62260t == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: j */
    public final void m50950j(int i14, int i15) {
        this.f62245e.set(getPaddingLeft(), getPaddingTop(), i14 - getPaddingRight(), i15 - getPaddingBottom());
        this.f62244d.m51382d(this.f62252l, 1.0f, this.f62245e, this.f62249i);
        this.f62254n.rewind();
        this.f62254n.addPath(this.f62249i);
        this.f62246f.set(0.0f, 0.0f, i14, i15);
        this.f62254n.addRect(this.f62246f, Path.Direction.CCW);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f62254n, this.f62248h);
        m50948g(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        if (!this.f62261u && isLayoutDirectionResolved()) {
            this.f62261u = true;
            if (isPaddingRelative() || m50949h()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        m50950j(i14, i15);
    }

    @Override // android.view.View
    public void setPadding(int i14, int i15, int i16, int i17) {
        super.setPadding(i14 + getContentPaddingLeft(), i15 + getContentPaddingTop(), i16 + getContentPaddingRight(), i17 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i14, int i15, int i16, int i17) {
        super.setPaddingRelative(i14 + getContentPaddingStart(), i15 + getContentPaddingTop(), i16 + getContentPaddingEnd(), i17 + getContentPaddingBottom());
    }

    @Override // yl3.InterfaceC85712j
    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        this.f62252l = c19006a;
        MaterialShapeDrawable materialShapeDrawable = this.f62251k;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c19006a);
        }
        m50950j(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f62250j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i14) {
        setStrokeColor(C31123a.m92801a(getContext(), i14));
    }

    public void setStrokeWidth(float f14) {
        if (this.f62253m != f14) {
            this.f62253m = f14;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i14) {
        setStrokeWidth(getResources().getDimensionPixelSize(i14));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, AttributeSet attributeSet, int i14) {
        int i15 = f62243v;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f62244d = C19007b.m51378k();
        this.f62249i = new Path();
        this.f62261u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f62248h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f62245e = new RectF();
        this.f62246f = new RectF();
        this.f62254n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C18818R.styleable.ShapeableImageView, i14, i15);
        setLayerType(2, null);
        this.f62250j = C78028c.m245190a(context2, typedArrayObtainStyledAttributes, C18818R.styleable.ShapeableImageView_strokeColor);
        this.f62253m = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPadding, 0);
        this.f62255o = dimensionPixelSize;
        this.f62256p = dimensionPixelSize;
        this.f62257q = dimensionPixelSize;
        this.f62258r = dimensionPixelSize;
        this.f62255o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.f62256p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.f62257q = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.f62258r = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.f62259s = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.f62260t = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f62247g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f62252l = C19006a.m51325e(context2, attributeSet, i14, i15).m51365m();
        setOutlineProvider(new C18956a());
    }
}
