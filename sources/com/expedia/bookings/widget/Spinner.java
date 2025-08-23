package com.expedia.bookings.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import com.expedia.android.design.C9671R;

/* loaded from: classes5.dex */
public class Spinner extends AppCompatSpinner {
    private ColorStateList mTextColor;

    public Spinner(Context context) {
        this(context, null, R.style.Widget.Spinner);
    }

    private void setTextColor(View view) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(this.mTextColor);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                setTextColor(viewGroup.getChildAt(i14));
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        if (this.mTextColor != null) {
            setTextColor(view);
        }
        return super.addViewInLayout(view, i14, layoutParams);
    }

    public Spinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.style.Widget.Spinner);
    }

    public Spinner(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C9671R.styleable.Spinner);
        this.mTextColor = typedArrayObtainStyledAttributes.getColorStateList(C9671R.styleable.Spinner_android_textColor);
        typedArrayObtainStyledAttributes.recycle();
    }
}
