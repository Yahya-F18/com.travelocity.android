package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3778i;

/* loaded from: classes.dex */
public class AppCompatButton extends Button {

    @NonNull
    private C1688f mAppCompatEmojiTextHelper;
    private final C1678a mBackgroundTintHelper;
    private final C1704n mTextHelper;

    public AppCompatButton(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    private C1688f getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C1688f(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5588b();
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5760b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (C1703m0.f8339a) {
            return super.getAutoSizeMaxTextSize();
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            return c1704n.m5762e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (C1703m0.f8339a) {
            return super.getAutoSizeMinTextSize();
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            return c1704n.m5763f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (C1703m0.f8339a) {
            return super.getAutoSizeStepGranularity();
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            return c1704n.m5764g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (C1703m0.f8339a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1704n c1704n = this.mTextHelper;
        return c1704n != null ? c1704n.m5765h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C1703m0.f8339a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            return c1704n.m5766i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3778i.m16641q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            return c1678a.m5589c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            return c1678a.m5590d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.m5767j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.m5768k();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().m5650b();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5772o(z14, i14, i15, i16, i17);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
        super.onTextChanged(charSequence, i14, i15, i16);
        C1704n c1704n = this.mTextHelper;
        if (c1704n == null || C1703m0.f8339a || !c1704n.m5769l()) {
            return;
        }
        this.mTextHelper.m5761c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z14) {
        super.setAllCaps(z14);
        getEmojiTextViewHelper().m5652d(z14);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        if (C1703m0.f8339a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i14, i15, i16, i17);
            return;
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5777t(i14, i15, i16, i17);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i14) throws IllegalArgumentException {
        if (C1703m0.f8339a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i14);
            return;
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5778u(iArr, i14);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i14) {
        if (C1703m0.f8339a) {
            super.setAutoSizeTextTypeWithDefaults(i14);
            return;
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5779v(i14);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5592f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i14) {
        super.setBackgroundResource(i14);
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5593g(i14);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3778i.m16642r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z14) {
        getEmojiTextViewHelper().m5653e(z14);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m5649a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z14) {
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5776s(z14);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5595i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5596j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.m5780w(colorStateList);
        this.mTextHelper.m5760b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m5781x(mode);
        this.mTextHelper.m5760b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i14) {
        super.setTextAppearance(context, i14);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5774q(context, i14);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i14, float f14) {
        if (C1703m0.f8339a) {
            super.setTextSize(i14, f14);
            return;
        }
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5756A(i14, f14);
        }
    }

    public AppCompatButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.buttonStyle);
    }

    public AppCompatButton(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        C1679a0.m5598a(this, getContext());
        C1678a c1678a = new C1678a(this);
        this.mBackgroundTintHelper = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1704n c1704n = new C1704n(this);
        this.mTextHelper = c1704n;
        c1704n.m5770m(attributeSet, i14);
        c1704n.m5760b();
        getEmojiTextViewHelper().m5651c(attributeSet, i14);
    }
}
