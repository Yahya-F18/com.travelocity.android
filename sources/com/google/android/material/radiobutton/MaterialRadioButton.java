package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.C3772c;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import nl3.C55414a;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: f */
    public static final int f62505f = C18818R.style.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* renamed from: g */
    public static final int[][] f62506g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: d */
    public ColorStateList f62507d;

    /* renamed from: e */
    public boolean f62508e;

    public MaterialRadioButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.radioButtonStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f62507d == null) {
            int iM172601d = C55414a.m172601d(this, C18818R.attr.colorControlActivated);
            int iM172601d2 = C55414a.m172601d(this, C18818R.attr.colorOnSurface);
            int iM172601d3 = C55414a.m172601d(this, C18818R.attr.colorSurface);
            int[][] iArr = f62506g;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C55414a.m172606i(iM172601d3, iM172601d, 1.0f);
            iArr2[1] = C55414a.m172606i(iM172601d3, iM172601d2, 0.54f);
            iArr2[2] = C55414a.m172606i(iM172601d3, iM172601d2, 0.38f);
            iArr2[3] = C55414a.m172606i(iM172601d3, iM172601d2, 0.38f);
            this.f62507d = new ColorStateList(iArr, iArr2);
        }
        return this.f62507d;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f62508e && C3772c.m16592b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z14) {
        this.f62508e = z14;
        if (z14) {
            C3772c.m16594d(this, getMaterialThemeColorsTintList());
        } else {
            C3772c.m16594d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@NonNull Context context, AttributeSet attributeSet, int i14) {
        int i15 = f62505f;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        Context context2 = getContext();
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.MaterialRadioButton, i14, i15, new int[0]);
        if (typedArrayM51108i.hasValue(C18818R.styleable.MaterialRadioButton_buttonTint)) {
            C3772c.m16594d(this, C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.MaterialRadioButton_buttonTint));
        }
        this.f62508e = typedArrayM51108i.getBoolean(C18818R.styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayM51108i.recycle();
    }
}
