package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.swiperefreshlayout.C4771R;
import p423m3.C46023c1;

/* loaded from: classes12.dex */
class CircleImageView extends ImageView {

    /* renamed from: d */
    public Animation.AnimationListener f26298d;

    /* renamed from: e */
    public int f26299e;

    /* renamed from: f */
    public int f26300f;

    /* renamed from: androidx.swiperefreshlayout.widget.CircleImageView$a */
    public static class C4772a extends OvalShape {

        /* renamed from: d */
        public Paint f26301d = new Paint();

        /* renamed from: e */
        public int f26302e;

        /* renamed from: f */
        public CircleImageView f26303f;

        public C4772a(CircleImageView circleImageView, int i14) {
            this.f26303f = circleImageView;
            this.f26302e = i14;
            m22849a((int) rect().width());
        }

        /* renamed from: a */
        public final void m22849a(int i14) {
            float f14 = i14 / 2;
            this.f26301d.setShader(new RadialGradient(f14, f14, this.f26302e, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = this.f26303f.getWidth() / 2;
            float height = this.f26303f.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.f26301d);
            canvas.drawCircle(width, height, r0 - this.f26302e, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f14, float f15) {
            super.onResize(f14, f15);
            m22849a((int) f14);
        }
    }

    public CircleImageView(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f14 = getContext().getResources().getDisplayMetrics().density;
        int i14 = (int) (1.75f * f14);
        int i15 = (int) (0.0f * f14);
        this.f26299e = (int) (3.5f * f14);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(C4771R.styleable.SwipeRefreshLayout);
        this.f26300f = typedArrayObtainStyledAttributes.getColor(C4771R.styleable.f26297xaa980688, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (m22847a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            C46023c1.m145037v0(this, f14 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C4772a(this, this.f26299e));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f26299e, i15, i14, 503316480);
            int i16 = this.f26299e;
            setPadding(i16, i16, i16, i16);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f26300f);
        C46023c1.m145029r0(this, shapeDrawable);
    }

    /* renamed from: a */
    public final boolean m22847a() {
        return true;
    }

    /* renamed from: b */
    public void m22848b(Animation.AnimationListener animationListener) {
        this.f26298d = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f26298d;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f26298d;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        if (m22847a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f26299e * 2), getMeasuredHeight() + (this.f26299e * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i14) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i14);
            this.f26300f = i14;
        }
    }
}
