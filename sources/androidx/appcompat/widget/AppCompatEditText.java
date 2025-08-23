package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3778i;
import androidx.core.widget.C3779j;
import p423m3.C46023c1;
import p423m3.C46025d;
import p423m3.InterfaceC46058l0;
import p562r3.C63605a;
import p562r3.C63607c;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements InterfaceC46058l0 {

    @NonNull
    private final C1686e mAppCompatEmojiEditTextHelper;
    private final C1678a mBackgroundTintHelper;
    private final C3779j mDefaultOnReceiveContentListener;
    private C1623a mSuperCaller;
    private final C1702m mTextClassifierHelper;
    private final C1704n mTextHelper;

    /* renamed from: androidx.appcompat.widget.AppCompatEditText$a */
    public class C1623a {
        public C1623a() {
        }

        /* renamed from: a */
        public TextClassifier m5414a() {
            return AppCompatEditText.super.getTextClassifier();
        }

        /* renamed from: b */
        public void m5415b(TextClassifier textClassifier) {
            AppCompatEditText.super.setTextClassifier(textClassifier);
        }
    }

    public AppCompatEditText(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    private C1623a getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new C1623a();
        }
        return this.mSuperCaller;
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

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        return getSuperCaller().m5414a();
    }

    public void initEmojiKeyListener(C1686e c1686e) {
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

    public boolean isEmojiCompatEnabled() {
        return this.mAppCompatEmojiEditTextHelper.m5645c();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(@NonNull EditorInfo editorInfo) {
        String[] strArrM144959C;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.m5775r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM5679a = C1690g.m5679a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM5679a != null && Build.VERSION.SDK_INT <= 30 && (strArrM144959C = C46023c1.m144959C(this)) != null) {
            C63605a.m198044c(editorInfo, strArrM144959C);
            inputConnectionM5679a = C63607c.m198053c(this, inputConnectionM5679a, editorInfo);
        }
        return this.mAppCompatEmojiEditTextHelper.m5647e(inputConnectionM5679a, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i14 = Build.VERSION.SDK_INT;
        if (i14 < 30 || i14 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C1698k.m5737a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // p423m3.InterfaceC46058l0
    public C46025d onReceiveContent(@NonNull C46025d c46025d) {
        return this.mDefaultOnReceiveContentListener.mo16665a(this, c46025d);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i14) {
        if (C1698k.m5738b(this, i14)) {
            return true;
        }
        return super.onTextContextMenuItem(i14);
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3778i.m16642r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z14) {
        this.mAppCompatEmojiEditTextHelper.m5648f(z14);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.m5643a(keyListener));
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
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().m5415b(textClassifier);
    }

    public AppCompatEditText(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }

    public AppCompatEditText(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        C1679a0.m5598a(this, getContext());
        C1678a c1678a = new C1678a(this);
        this.mBackgroundTintHelper = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1704n c1704n = new C1704n(this);
        this.mTextHelper = c1704n;
        c1704n.m5770m(attributeSet, i14);
        c1704n.m5760b();
        this.mTextClassifierHelper = new C1702m(this);
        this.mDefaultOnReceiveContentListener = new C3779j();
        C1686e c1686e = new C1686e(this);
        this.mAppCompatEmojiEditTextHelper = c1686e;
        c1686e.m5646d(attributeSet, i14);
        initEmojiKeyListener(c1686e);
    }
}
