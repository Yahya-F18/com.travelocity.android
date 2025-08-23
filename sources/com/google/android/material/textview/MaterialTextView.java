package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import cm3.C8393a;
import com.google.android.material.C18818R;
import vl3.C78027b;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* renamed from: f */
    public static boolean m52033f(Context context) {
        return C78027b.m245185b(context, C18818R.attr.textAppearanceLineHeightEnabled, true);
    }

    /* renamed from: g */
    public static int m52034g(@NonNull Resources.Theme theme, AttributeSet attributeSet, int i14, int i15) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C18818R.styleable.MaterialTextView, i14, i15);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: l */
    public static int m52035l(@NonNull Context context, @NonNull TypedArray typedArray, @NonNull int... iArr) {
        int iM245193d = -1;
        for (int i14 = 0; i14 < iArr.length && iM245193d < 0; i14++) {
            iM245193d = C78028c.m245193d(context, typedArray, iArr[i14], -1);
        }
        return iM245193d;
    }

    /* renamed from: m */
    public static boolean m52036m(@NonNull Context context, @NonNull Resources.Theme theme, AttributeSet attributeSet, int i14, int i15) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C18818R.styleable.MaterialTextView, i14, i15);
        int iM52035l = m52035l(context, typedArrayObtainStyledAttributes, C18818R.styleable.MaterialTextView_android_lineHeight, C18818R.styleable.MaterialTextView_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        return iM52035l != -1;
    }

    /* renamed from: e */
    public final void m52037e(@NonNull Resources.Theme theme, int i14) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i14, C18818R.styleable.MaterialTextAppearance);
        int iM52035l = m52035l(getContext(), typedArrayObtainStyledAttributes, C18818R.styleable.MaterialTextAppearance_android_lineHeight, C18818R.styleable.MaterialTextAppearance_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        if (iM52035l >= 0) {
            setLineHeight(iM52035l);
        }
    }

    /* renamed from: h */
    public final void m52038h(AttributeSet attributeSet, int i14, int i15) throws Resources.NotFoundException {
        int iM52034g;
        Context context = getContext();
        if (m52033f(context)) {
            Resources.Theme theme = context.getTheme();
            if (m52036m(context, theme, attributeSet, i14, i15) || (iM52034g = m52034g(theme, attributeSet, i14, i15)) == -1) {
                return;
            }
            m52037e(theme, iM52034g);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(@NonNull Context context, int i14) throws Resources.NotFoundException {
        super.setTextAppearance(context, i14);
        if (m52033f(context)) {
            m52037e(context.getTheme(), i14);
        }
    }

    public MaterialTextView(@NonNull Context context, AttributeSet attributeSet, int i14) throws Resources.NotFoundException {
        super(C8393a.m34298c(context, attributeSet, i14, 0), attributeSet, i14);
        m52038h(attributeSet, i14, 0);
    }
}
