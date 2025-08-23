package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3778i;
import p273h.C31123a;

/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: d */
    public final C1680b f7996d;

    /* renamed from: e */
    public final C1678a f7997e;

    /* renamed from: f */
    public final C1704n f7998f;

    /* renamed from: g */
    @NonNull
    public C1688f f7999g;

    public AppCompatCheckedTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.checkedTextViewStyle);
    }

    @NonNull
    private C1688f getEmojiTextViewHelper() {
        if (this.f7999g == null) {
            this.f7999g = new C1688f(this);
        }
        return this.f7999g;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1704n c1704n = this.f7998f;
        if (c1704n != null) {
            c1704n.m5760b();
        }
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            c1678a.m5588b();
        }
        C1680b c1680b = this.f7996d;
        if (c1680b != null) {
            c1680b.m5604a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3778i.m16641q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            return c1678a.m5589c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            return c1678a.m5590d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C1680b c1680b = this.f7996d;
        if (c1680b != null) {
            return c1680b.m5605b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C1680b c1680b = this.f7996d;
        if (c1680b != null) {
            return c1680b.m5606c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7998f.m5767j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7998f.m5768k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        return C1690g.m5679a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z14) {
        super.setAllCaps(z14);
        getEmojiTextViewHelper().m5652d(z14);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            c1678a.m5592f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i14) {
        super.setBackgroundResource(i14);
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            c1678a.m5593g(i14);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C1680b c1680b = this.f7996d;
        if (c1680b != null) {
            c1680b.m5608e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.f7998f;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.f7998f;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3778i.m16642r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z14) {
        getEmojiTextViewHelper().m5653e(z14);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            c1678a.m5595i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1678a c1678a = this.f7997e;
        if (c1678a != null) {
            c1678a.m5596j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C1680b c1680b = this.f7996d;
        if (c1680b != null) {
            c1680b.m5609f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C1680b c1680b = this.f7996d;
        if (c1680b != null) {
            c1680b.m5610g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7998f.m5780w(colorStateList);
        this.f7998f.m5760b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7998f.m5781x(mode);
        this.f7998f.m5760b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(@NonNull Context context, int i14) {
        super.setTextAppearance(context, i14);
        C1704n c1704n = this.f7998f;
        if (c1704n != null) {
            c1704n.m5774q(context, i14);
        }
    }

    public AppCompatCheckedTextView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        C1679a0.m5598a(this, getContext());
        C1704n c1704n = new C1704n(this);
        this.f7998f = c1704n;
        c1704n.m5770m(attributeSet, i14);
        c1704n.m5760b();
        C1678a c1678a = new C1678a(this);
        this.f7997e = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1680b c1680b = new C1680b(this);
        this.f7996d = c1680b;
        c1680b.m5607d(attributeSet, i14);
        getEmojiTextViewHelper().m5651c(attributeSet, i14);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i14) {
        setCheckMarkDrawable(C31123a.m92802b(getContext(), i14));
    }
}
