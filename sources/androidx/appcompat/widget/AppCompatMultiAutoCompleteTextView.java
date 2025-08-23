package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p273h.C31123a;

/* loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView {

    /* renamed from: g */
    public static final int[] f8004g = {R.attr.popupBackground};

    /* renamed from: d */
    public final C1678a f8005d;

    /* renamed from: e */
    public final C1704n f8006e;

    /* renamed from: f */
    @NonNull
    public final C1686e f8007f;

    public AppCompatMultiAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.autoCompleteTextViewStyle);
    }

    /* renamed from: a */
    public void m5416a(C1686e c1686e) {
        KeyListener keyListener = getKeyListener();
        if (c1686e.m5644b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM5643a = c1686e.m5643a(keyListener);
            if (keyListenerM5643a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM5643a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            c1678a.m5588b();
        }
        C1704n c1704n = this.f8006e;
        if (c1704n != null) {
            c1704n.m5760b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            return c1678a.m5589c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            return c1678a.m5590d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f8006e.m5767j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f8006e.m5768k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f8007f.m5647e(C1690g.m5679a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            c1678a.m5592f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i14) {
        super.setBackgroundResource(i14);
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            c1678a.m5593g(i14);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.f8006e;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.f8006e;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i14) {
        setDropDownBackgroundDrawable(C31123a.m92802b(getContext(), i14));
    }

    public void setEmojiCompatEnabled(boolean z14) {
        this.f8007f.m5648f(z14);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f8007f.m5643a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            c1678a.m5595i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1678a c1678a = this.f8005d;
        if (c1678a != null) {
            c1678a.m5596j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f8006e.m5780w(colorStateList);
        this.f8006e.m5760b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f8006e.m5781x(mode);
        this.f8006e.m5760b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i14) {
        super.setTextAppearance(context, i14);
        C1704n c1704n = this.f8006e;
        if (c1704n != null) {
            c1704n.m5774q(context, i14);
        }
    }

    public AppCompatMultiAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        C1679a0.m5598a(this, getContext());
        C1689f0 c1689f0M5657v = C1689f0.m5657v(getContext(), attributeSet, f8004g, i14, 0);
        if (c1689f0M5657v.m5676s(0)) {
            setDropDownBackgroundDrawable(c1689f0M5657v.m5664g(0));
        }
        c1689f0M5657v.m5678x();
        C1678a c1678a = new C1678a(this);
        this.f8005d = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1704n c1704n = new C1704n(this);
        this.f8006e = c1704n;
        c1704n.m5770m(attributeSet, i14);
        c1704n.m5760b();
        C1686e c1686e = new C1686e(this);
        this.f8007f = c1686e;
        c1686e.m5646d(attributeSet, i14);
        m5416a(c1686e);
    }
}
