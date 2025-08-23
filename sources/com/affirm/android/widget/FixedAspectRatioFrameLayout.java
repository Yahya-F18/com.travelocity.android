package com.affirm.android.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.affirm.android.C8555R;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FixedAspectRatioFrameLayout.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0014J\u0018\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/affirm/android/widget/FixedAspectRatioFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "aspectRatioFixedWidth", "", "aspectRatioHeight", "", "aspectRatioWidth", "getAspectRatioWidth", "()I", "setAspectRatioWidth", "(I)V", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "updateLayoutParams", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "scale", "", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public class FixedAspectRatioFrameLayout extends FrameLayout {
    private boolean aspectRatioFixedWidth;
    private int aspectRatioHeight;
    private int aspectRatioWidth;

    public /* synthetic */ FixedAspectRatioFrameLayout(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    public final int getAspectRatioWidth() {
        return this.aspectRatioWidth;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        float f14 = this.aspectRatioHeight / this.aspectRatioWidth;
        if (this.aspectRatioFixedWidth) {
            size2 = C38171b.m114355d(size * f14);
        } else {
            size = C38171b.m114355d(size2 / f14);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public final void setAspectRatioWidth(int i14) {
        this.aspectRatioWidth = i14;
    }

    public final void updateLayoutParams(ViewGroup.LayoutParams layoutParams, float scale) {
        if (layoutParams == null) {
            return;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).setMargins((int) (r4.leftMargin * scale), (int) (r4.topMargin * scale), (int) (r4.rightMargin * scale), (int) (r4.bottomMargin * scale));
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).setMargins((int) (r4.leftMargin * scale), (int) (r4.topMargin * scale), (int) (r4.rightMargin * scale), (int) (r4.bottomMargin * scale));
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).setMargins((int) (r4.leftMargin * scale), (int) (r4.topMargin * scale), (int) (r4.rightMargin * scale), (int) (r4.bottomMargin * scale));
        }
        int i14 = layoutParams.height;
        int i15 = layoutParams.width;
        if (i14 > 0) {
            layoutParams.height = (int) (i14 * scale);
        }
        if (i15 > 0) {
            layoutParams.width = (int) (i15 * scale);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedAspectRatioFrameLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8555R.styleable.FixedAspectRatioFrameLayout);
        setAspectRatioWidth(typedArrayObtainStyledAttributes.getInt(C8555R.styleable.FixedAspectRatioFrameLayout_aspectRatioWidth, 1));
        this.aspectRatioHeight = typedArrayObtainStyledAttributes.getInt(C8555R.styleable.FixedAspectRatioFrameLayout_aspectRatioHeight, 1);
        this.aspectRatioFixedWidth = typedArrayObtainStyledAttributes.getBoolean(C8555R.styleable.FixedAspectRatioFrameLayout_aspectRatioFixedWidth, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void _$_clearFindViewByIdCache() {
    }
}
