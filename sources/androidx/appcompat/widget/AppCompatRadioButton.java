package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.InterfaceC3780k;
import p273h.C31123a;

/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements InterfaceC3780k {
    private C1688f mAppCompatEmojiTextHelper;
    private final C1678a mBackgroundTintHelper;
    private final C1682c mCompoundButtonHelper;
    private final C1704n mTextHelper;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    @NonNull
    private C1688f getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C1688f(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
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

    @Override // androidx.core.widget.InterfaceC3780k
    public ColorStateList getSupportButtonTintList() {
        C1682c c1682c = this.mCompoundButtonHelper;
        if (c1682c != null) {
            return c1682c.m5612b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1682c c1682c = this.mCompoundButtonHelper;
        if (c1682c != null) {
            return c1682c.m5613c();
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

    @Override // android.widget.TextView
    public void setAllCaps(boolean z14) {
        super.setAllCaps(z14);
        getEmojiTextViewHelper().m5652d(z14);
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

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1682c c1682c = this.mCompoundButtonHelper;
        if (c1682c != null) {
            c1682c.m5615e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    public void setEmojiCompatEnabled(boolean z14) {
        getEmojiTextViewHelper().m5653e(z14);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m5649a(inputFilterArr));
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

    @Override // androidx.core.widget.InterfaceC3780k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1682c c1682c = this.mCompoundButtonHelper;
        if (c1682c != null) {
            c1682c.m5616f(colorStateList);
        }
    }

    @Override // androidx.core.widget.InterfaceC3780k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1682c c1682c = this.mCompoundButtonHelper;
        if (c1682c != null) {
            c1682c.m5617g(mode);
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

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.radioButtonStyle);
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        C1679a0.m5598a(this, getContext());
        C1682c c1682c = new C1682c(this);
        this.mCompoundButtonHelper = c1682c;
        c1682c.m5614d(attributeSet, i14);
        C1678a c1678a = new C1678a(this);
        this.mBackgroundTintHelper = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1704n c1704n = new C1704n(this);
        this.mTextHelper = c1704n;
        c1704n.m5770m(attributeSet, i14);
        getEmojiTextViewHelper().m5651c(attributeSet, i14);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i14) {
        setButtonDrawable(C31123a.m92802b(getContext(), i14));
    }
}
