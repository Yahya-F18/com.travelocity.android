package androidx.preference.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.preference.C4628R;

/* loaded from: classes12.dex */
public class PreferenceImageView extends ImageView {

    /* renamed from: d */
    public int f25650d;

    /* renamed from: e */
    public int f25651e;

    public PreferenceImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.ImageView
    public int getMaxHeight() {
        return this.f25651e;
    }

    @Override // android.widget.ImageView
    public int getMaxWidth() {
        return this.f25650d;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i14, int i15) {
        int mode = View.MeasureSpec.getMode(i14);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int size = View.MeasureSpec.getSize(i14);
            int maxWidth = getMaxWidth();
            if (maxWidth != Integer.MAX_VALUE && (maxWidth < size || mode == 0)) {
                i14 = View.MeasureSpec.makeMeasureSpec(maxWidth, Integer.MIN_VALUE);
            }
        }
        int mode2 = View.MeasureSpec.getMode(i15);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int size2 = View.MeasureSpec.getSize(i15);
            int maxHeight = getMaxHeight();
            if (maxHeight != Integer.MAX_VALUE && (maxHeight < size2 || mode2 == 0)) {
                i15 = View.MeasureSpec.makeMeasureSpec(maxHeight, Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i14, i15);
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int i14) {
        this.f25651e = i14;
        super.setMaxHeight(i14);
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int i14) {
        this.f25650d = i14;
        super.setMaxWidth(i14);
    }

    public PreferenceImageView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f25650d = Integer.MAX_VALUE;
        this.f25651e = Integer.MAX_VALUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.PreferenceImageView, i14, 0);
        setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(C4628R.styleable.PreferenceImageView_maxWidth, Integer.MAX_VALUE));
        setMaxHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(C4628R.styleable.PreferenceImageView_maxHeight, Integer.MAX_VALUE));
        typedArrayObtainStyledAttributes.recycle();
    }
}
