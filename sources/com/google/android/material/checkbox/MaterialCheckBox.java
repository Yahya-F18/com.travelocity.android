package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.C1689f0;
import androidx.core.widget.C3772c;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import cm3.C8393a;
import com.expedia.cars.utils.CarConstants;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import java.util.Iterator;
import java.util.LinkedHashSet;
import nl3.C55414a;
import p167d3.C21209a;
import p203e8.AbstractC24302b;
import p273h.C31123a;
import pl3.C60556a;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* renamed from: B */
    public static final int f61799B = C18818R.style.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* renamed from: C */
    public static final int[] f61800C = {C18818R.attr.state_indeterminate};

    /* renamed from: D */
    public static final int[] f61801D;

    /* renamed from: E */
    public static final int[][] f61802E;

    /* renamed from: F */
    @SuppressLint({"DiscouragedApi"})
    public static final int f61803F;

    /* renamed from: A */
    public final AbstractC24302b f61804A;

    /* renamed from: h */
    @NonNull
    public final LinkedHashSet<InterfaceC18896c> f61805h;

    /* renamed from: i */
    @NonNull
    public final LinkedHashSet<InterfaceC18895b> f61806i;

    /* renamed from: j */
    public ColorStateList f61807j;

    /* renamed from: k */
    public boolean f61808k;

    /* renamed from: l */
    public boolean f61809l;

    /* renamed from: m */
    public boolean f61810m;

    /* renamed from: n */
    public CharSequence f61811n;

    /* renamed from: o */
    public Drawable f61812o;

    /* renamed from: p */
    public Drawable f61813p;

    /* renamed from: q */
    public boolean f61814q;

    /* renamed from: r */
    public ColorStateList f61815r;

    /* renamed from: s */
    public ColorStateList f61816s;

    /* renamed from: t */
    @NonNull
    public PorterDuff.Mode f61817t;

    /* renamed from: u */
    public int f61818u;

    /* renamed from: v */
    public int[] f61819v;

    /* renamed from: w */
    public boolean f61820w;

    /* renamed from: x */
    public CharSequence f61821x;

    /* renamed from: y */
    public CompoundButton.OnCheckedChangeListener f61822y;

    /* renamed from: z */
    public final AnimatedVectorDrawableCompat f61823z;

    public static class SavedState extends View.BaseSavedState {

        @NonNull
        public static final Parcelable.Creator<SavedState> CREATOR = new C18893a();

        /* renamed from: d */
        public int f61824d;

        /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$SavedState$a */
        public class C18893a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C18894a c18894a) {
            this(parcel);
        }

        @NonNull
        /* renamed from: a */
        public final String m50421a() {
            int i14 = this.f61824d;
            return i14 != 1 ? i14 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        @NonNull
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m50421a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeValue(Integer.valueOf(this.f61824d));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f61824d = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$a */
    public class C18894a extends AbstractC24302b {
        public C18894a() {
        }

        @Override // p203e8.AbstractC24302b
        /* renamed from: b */
        public void mo50424b(Drawable drawable) {
            super.mo50424b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f61815r;
            if (colorStateList != null) {
                C21209a.m62332o(drawable, colorStateList);
            }
        }

        @Override // p203e8.AbstractC24302b
        /* renamed from: c */
        public void mo50425c(Drawable drawable) {
            super.mo50425c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f61815r;
            if (colorStateList != null) {
                C21209a.m62331n(drawable, colorStateList.getColorForState(materialCheckBox.f61819v, MaterialCheckBox.this.f61815r.getDefaultColor()));
            }
        }
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$b */
    public interface InterfaceC18895b {
        /* renamed from: a */
        void m50426a(@NonNull MaterialCheckBox materialCheckBox, int i14);
    }

    /* renamed from: com.google.android.material.checkbox.MaterialCheckBox$c */
    public interface InterfaceC18896c {
        /* renamed from: a */
        void m50427a(@NonNull MaterialCheckBox materialCheckBox, boolean z14);
    }

    static {
        int i14 = C18818R.attr.state_error;
        f61801D = new int[]{i14};
        f61802E = new int[][]{new int[]{R.attr.state_enabled, i14}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f61803F = Resources.getSystem().getIdentifier("btn_check_material_anim", CarConstants.KEY_DRAWABLE, "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.checkboxStyle);
    }

    @NonNull
    private String getButtonStateDescription() {
        int i14 = this.f61818u;
        return i14 == 1 ? getResources().getString(C18818R.string.mtrl_checkbox_state_description_checked) : i14 == 0 ? getResources().getString(C18818R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(C18818R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f61807j == null) {
            int[][] iArr = f61802E;
            int[] iArr2 = new int[iArr.length];
            int iM172601d = C55414a.m172601d(this, C18818R.attr.colorControlActivated);
            int iM172601d2 = C55414a.m172601d(this, C18818R.attr.colorError);
            int iM172601d3 = C55414a.m172601d(this, C18818R.attr.colorSurface);
            int iM172601d4 = C55414a.m172601d(this, C18818R.attr.colorOnSurface);
            iArr2[0] = C55414a.m172606i(iM172601d3, iM172601d2, 1.0f);
            iArr2[1] = C55414a.m172606i(iM172601d3, iM172601d, 1.0f);
            iArr2[2] = C55414a.m172606i(iM172601d3, iM172601d4, 0.54f);
            iArr2[3] = C55414a.m172606i(iM172601d3, iM172601d4, 0.38f);
            iArr2[4] = C55414a.m172606i(iM172601d3, iM172601d4, 0.38f);
            this.f61807j = new ColorStateList(iArr, iArr2);
        }
        return this.f61807j;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f61815r;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* renamed from: c */
    public final boolean m50414c(C1689f0 c1689f0) {
        return c1689f0.m5671n(C18818R.styleable.MaterialCheckBox_android_button, 0) == f61803F && c1689f0.m5671n(C18818R.styleable.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    /* renamed from: d */
    public boolean m50415d() {
        return this.f61810m;
    }

    /* renamed from: e */
    public final void m50416e() {
        this.f61812o = C60556a.m189139b(this.f61812o, this.f61815r, C3772c.m16593c(this));
        this.f61813p = C60556a.m189139b(this.f61813p, this.f61816s, this.f61817t);
        m50418g();
        m50419h();
        super.setButtonDrawable(C60556a.m189138a(this.f61812o, this.f61813p));
        refreshDrawableState();
    }

    /* renamed from: f */
    public final void m50417f() {
        if (Build.VERSION.SDK_INT < 30 || this.f61821x != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* renamed from: g */
    public final void m50418g() {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat;
        if (this.f61814q) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat2 = this.f61823z;
            if (animatedVectorDrawableCompat2 != null) {
                animatedVectorDrawableCompat2.m23071f(this.f61804A);
                this.f61823z.m23068b(this.f61804A);
            }
            Drawable drawable = this.f61812o;
            if (!(drawable instanceof AnimatedStateListDrawable) || (animatedVectorDrawableCompat = this.f61823z) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(C18818R.id.checked, C18818R.id.unchecked, animatedVectorDrawableCompat, false);
            ((AnimatedStateListDrawable) this.f61812o).addTransition(C18818R.id.indeterminate, C18818R.id.unchecked, this.f61823z, false);
        }
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f61812o;
    }

    public Drawable getButtonIconDrawable() {
        return this.f61813p;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f61816s;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f61817t;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f61815r;
    }

    public int getCheckedState() {
        return this.f61818u;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f61811n;
    }

    /* renamed from: h */
    public final void m50419h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f61812o;
        if (drawable != null && (colorStateList2 = this.f61815r) != null) {
            C21209a.m62332o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f61813p;
        if (drawable2 == null || (colorStateList = this.f61816s) == null) {
            return;
        }
        C21209a.m62332o(drawable2, colorStateList);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f61818u == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f61808k && this.f61815r == null && this.f61816s == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i14) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i14 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f61800C);
        }
        if (m50415d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f61801D);
        }
        this.f61819v = C60556a.m189141d(iArrOnCreateDrawableState);
        m50420i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableM16591a;
        if (!this.f61809l || !TextUtils.isEmpty(getText()) || (drawableM16591a = C3772c.m16591a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM16591a.getIntrinsicWidth()) / 2) * (C18977o.m51125i(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM16591a.getBounds();
            C21209a.m62329l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m50415d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f61811n));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f61824d);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f61824d = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i14) {
        setButtonDrawable(C31123a.m92802b(getContext(), i14));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f61813p = drawable;
        m50416e();
    }

    public void setButtonIconDrawableResource(int i14) {
        setButtonIconDrawable(C31123a.m92802b(getContext(), i14));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f61816s == colorStateList) {
            return;
        }
        this.f61816s = colorStateList;
        m50416e();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f61817t == mode) {
            return;
        }
        this.f61817t = mode;
        m50416e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f61815r == colorStateList) {
            return;
        }
        this.f61815r = colorStateList;
        m50416e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m50416e();
    }

    public void setCenterIfNoTextEnabled(boolean z14) {
        this.f61809l = z14;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z14) {
        setCheckedState(z14 ? 1 : 0);
    }

    public void setCheckedState(int i14) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f61818u != i14) {
            this.f61818u = i14;
            super.setChecked(i14 == 1);
            refreshDrawableState();
            m50417f();
            if (this.f61820w) {
                return;
            }
            this.f61820w = true;
            LinkedHashSet<InterfaceC18895b> linkedHashSet = this.f61806i;
            if (linkedHashSet != null) {
                Iterator<InterfaceC18895b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().m50426a(this, this.f61818u);
                }
            }
            if (this.f61818u != 2 && (onCheckedChangeListener = this.f61822y) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f61820w = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z14) {
        super.setEnabled(z14);
        m50420i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f61811n = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i14) {
        setErrorAccessibilityLabel(i14 != 0 ? getResources().getText(i14) : null);
    }

    public void setErrorShown(boolean z14) {
        if (this.f61810m == z14) {
            return;
        }
        this.f61810m = z14;
        refreshDrawableState();
        Iterator<InterfaceC18896c> it = this.f61805h.iterator();
        while (it.hasNext()) {
            it.next().m50427a(this, this.f61810m);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f61822y = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f61821x = charSequence;
        if (charSequence == null) {
            m50417f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z14) {
        this.f61808k = z14;
        if (z14) {
            C3772c.m16594d(this, getMaterialThemeColorsTintList());
        } else {
            C3772c.m16594d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i14) {
        int i15 = f61799B;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f61805h = new LinkedHashSet<>();
        this.f61806i = new LinkedHashSet<>();
        this.f61823z = AnimatedVectorDrawableCompat.m23065a(getContext(), C18818R.drawable.mtrl_checkbox_button_checked_unchecked);
        this.f61804A = new C18894a();
        Context context2 = getContext();
        this.f61812o = C3772c.m16591a(this);
        this.f61815r = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C1689f0 c1689f0M51109j = C18975m.m51109j(context2, attributeSet, C18818R.styleable.MaterialCheckBox, i14, i15, new int[0]);
        this.f61813p = c1689f0M51109j.m5664g(C18818R.styleable.MaterialCheckBox_buttonIcon);
        if (this.f61812o != null && C18975m.m51106g(context2) && m50414c(c1689f0M51109j)) {
            super.setButtonDrawable((Drawable) null);
            this.f61812o = C31123a.m92802b(context2, C18818R.drawable.mtrl_checkbox_button);
            this.f61814q = true;
            if (this.f61813p == null) {
                this.f61813p = C31123a.m92802b(context2, C18818R.drawable.mtrl_checkbox_button_icon);
            }
        }
        this.f61816s = C78028c.m245191b(context2, c1689f0M51109j, C18818R.styleable.MaterialCheckBox_buttonIconTint);
        this.f61817t = C18977o.m51126j(c1689f0M51109j.m5668k(C18818R.styleable.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f61808k = c1689f0M51109j.m5658a(C18818R.styleable.MaterialCheckBox_useMaterialThemeColors, false);
        this.f61809l = c1689f0M51109j.m5658a(C18818R.styleable.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.f61810m = c1689f0M51109j.m5658a(C18818R.styleable.MaterialCheckBox_errorShown, false);
        this.f61811n = c1689f0M51109j.m5673p(C18818R.styleable.MaterialCheckBox_errorAccessibilityLabel);
        if (c1689f0M51109j.m5676s(C18818R.styleable.MaterialCheckBox_checkedState)) {
            setCheckedState(c1689f0M51109j.m5668k(C18818R.styleable.MaterialCheckBox_checkedState, 0));
        }
        c1689f0M51109j.m5678x();
        m50416e();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f61812o = drawable;
        this.f61814q = false;
        m50416e();
    }

    /* renamed from: i */
    public final void m50420i() {
    }
}
