package com.expedia.p125lx.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.expedia.bookings.androidcommon.C10001R;

/* loaded from: classes6.dex */
public class RoundedCornerFrameLayout extends FrameLayout {
    private float mRadius;
    private Path roundedPath;

    public RoundedCornerFrameLayout(Context context) {
        this(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10001R.styleable.RoundedCornerFrameLayout);
            this.mRadius = typedArrayObtainStyledAttributes.getDimension(C10001R.styleable.RoundedCornerFrameLayout_radius, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        setRadius(this.mRadius);
        setLayerType(1, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.mRadius != 0.0f) {
            canvas.clipPath(this.roundedPath);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        if (i14 == i16 && i15 == i17) {
            return;
        }
        Path path = new Path();
        this.roundedPath = path;
        RectF rectF = new RectF(0.0f, 0.0f, i14, i15);
        float f14 = this.mRadius;
        path.addRoundRect(rectF, f14, f14, Path.Direction.CW);
    }

    public void setRadius(float f14) {
        this.mRadius = f14;
        Path path = new Path();
        this.roundedPath = path;
        path.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), f14, f14, Path.Direction.CW);
    }

    public RoundedCornerFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedCornerFrameLayout(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        init(context, attributeSet);
    }
}
