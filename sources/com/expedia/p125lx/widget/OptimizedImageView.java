package com.expedia.p125lx.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes6.dex */
public class OptimizedImageView extends AppCompatImageView {
    private boolean mBlockMeasurement;
    private boolean mIsFixedSize;
    private boolean mMeasuredExactly;

    public OptimizedImageView(Context context) {
        super(context);
        this.mIsFixedSize = false;
        this.mMeasuredExactly = false;
        this.mBlockMeasurement = false;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i14, int i15) {
        this.mMeasuredExactly = View.MeasureSpec.getMode(i14) == 1073741824 && View.MeasureSpec.getMode(i15) == 1073741824;
        super.onMeasure(i14, i15);
    }

    @Override // android.view.View
    public void requestLayout() {
        if (this.mBlockMeasurement && (this.mMeasuredExactly || this.mIsFixedSize)) {
            return;
        }
        super.requestLayout();
    }

    public void setFixedSize(boolean z14) {
        this.mIsFixedSize = z14;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.mBlockMeasurement = true;
        super.setImageBitmap(bitmap);
        this.mBlockMeasurement = false;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.mBlockMeasurement = true;
        super.setImageDrawable(drawable);
        this.mBlockMeasurement = false;
    }

    public OptimizedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsFixedSize = false;
        this.mMeasuredExactly = false;
        this.mBlockMeasurement = false;
    }

    public OptimizedImageView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.mIsFixedSize = false;
        this.mMeasuredExactly = false;
        this.mBlockMeasurement = false;
    }
}
