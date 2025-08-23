package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.C3778i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p052c3.C7445f;
import p273h.C31123a;
import p369k3.C38635d;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView {
    private final C1678a mBackgroundTintHelper;

    @NonNull
    private C1688f mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<C38635d> mPrecomputedTextFuture;
    private InterfaceC1632a mSuperCaller;
    private final C1702m mTextClassifierHelper;
    private final C1704n mTextHelper;

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$a */
    public interface InterfaceC1632a {
        /* renamed from: a */
        int mo5436a();

        /* renamed from: b */
        TextClassifier mo5437b();

        /* renamed from: c */
        int mo5438c();

        /* renamed from: d */
        void mo5439d(int i14, int i15, int i16, int i17);

        /* renamed from: e */
        void mo5440e(int i14);

        /* renamed from: f */
        int mo5441f();

        /* renamed from: g */
        void mo5442g(int i14);

        /* renamed from: h */
        void mo5443h(int[] iArr, int i14);

        /* renamed from: i */
        void mo5444i(int i14);

        /* renamed from: j */
        int mo5445j();

        /* renamed from: k */
        void mo5446k(int i14, float f14);

        /* renamed from: l */
        int[] mo5447l();

        /* renamed from: m */
        void mo5448m(TextClassifier textClassifier);
    }

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$c */
    public class C1634c extends C1633b {
        public C1634c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: e */
        public void mo5440e(int i14) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i14);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: i */
        public void mo5444i(int i14) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i14);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$d */
    public class C1635d extends C1634c {
        public C1635d() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C1633b, androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: k */
        public void mo5446k(int i14, float f14) {
            AppCompatTextView.super.setLineHeight(i14, f14);
        }
    }

    public AppCompatTextView(@NonNull Context context) {
        this(context, null);
    }

    private void consumeTextFutureAndSetBlocking() {
        Future<C38635d> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                C3778i.m16638n(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @NonNull
    private C1688f getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C1688f(this);
        }
        return this.mEmojiTextViewHelper;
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
            return getSuperCaller().mo5438c();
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
            return getSuperCaller().mo5436a();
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
            return getSuperCaller().mo5441f();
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
            return getSuperCaller().mo5447l();
        }
        C1704n c1704n = this.mTextHelper;
        return c1704n != null ? c1704n.m5765h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C1703m0.f8339a) {
            return getSuperCaller().mo5445j() == 1 ? 1 : 0;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C3778i.m16626b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C3778i.m16627c(this);
    }

    public InterfaceC1632a getSuperCaller() {
        if (this.mSuperCaller == null) {
            if (Build.VERSION.SDK_INT >= 34) {
                this.mSuperCaller = new C1635d();
            } else {
                this.mSuperCaller = new C1634c();
            }
        }
        return this.mSuperCaller;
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
    public CharSequence getText() {
        consumeTextFutureAndSetBlocking();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        return getSuperCaller().mo5437b();
    }

    @NonNull
    public C38635d.a getTextMetricsParamsCompat() {
        return C3778i.m16630f(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().m5650b();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.m5775r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C1690g.m5679a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i14 = Build.VERSION.SDK_INT;
        if (i14 < 30 || i14 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5772o(z14, i14, i15, i16, i17);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i14, int i15) {
        consumeTextFutureAndSetBlocking();
        super.onMeasure(i14, i15);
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
            getSuperCaller().mo5439d(i14, i15, i16, i17);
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
            getSuperCaller().mo5443h(iArr, i14);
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
            getSuperCaller().mo5442g(i14);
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
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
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
        getEmojiTextViewHelper().m5653e(z14);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m5649a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i14) {
        getSuperCaller().mo5440e(i14);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i14) {
        getSuperCaller().mo5444i(i14);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i14) {
        C3778i.m16636l(this, i14);
    }

    public void setPrecomputedText(@NonNull C38635d c38635d) {
        C3778i.m16638n(this, c38635d);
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
        getSuperCaller().mo5448m(textClassifier);
    }

    public void setTextFuture(Future<C38635d> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull C38635d.a aVar) {
        C3778i.m16640p(this, aVar);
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

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i14) {
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        Typeface typefaceM31307a = (typeface == null || i14 <= 0) ? null : C7445f.m31307a(getContext(), typeface, i14);
        this.mIsSetTypefaceProcessing = true;
        if (typefaceM31307a != null) {
            typeface = typefaceM31307a;
        }
        try {
            super.setTypeface(typeface, i14);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    public AppCompatTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i14, float f14) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo5446k(i14, f14);
        } else {
            C3778i.m16637m(this, i14, f14);
        }
    }

    public AppCompatTextView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        C1679a0.m5598a(this, getContext());
        C1678a c1678a = new C1678a(this);
        this.mBackgroundTintHelper = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1704n c1704n = new C1704n(this);
        this.mTextHelper = c1704n;
        c1704n.m5770m(attributeSet, i14);
        c1704n.m5760b();
        this.mTextClassifierHelper = new C1702m(this);
        getEmojiTextViewHelper().m5651c(attributeSet, i14);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i14, int i15, int i16, int i17) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i14 != 0 ? C31123a.m92802b(context, i14) : null, i15 != 0 ? C31123a.m92802b(context, i15) : null, i16 != 0 ? C31123a.m92802b(context, i16) : null, i17 != 0 ? C31123a.m92802b(context, i17) : null);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i14, int i15, int i16, int i17) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i14 != 0 ? C31123a.m92802b(context, i14) : null, i15 != 0 ? C31123a.m92802b(context, i15) : null, i16 != 0 ? C31123a.m92802b(context, i16) : null, i17 != 0 ? C31123a.m92802b(context, i17) : null);
        C1704n c1704n = this.mTextHelper;
        if (c1704n != null) {
            c1704n.m5773p();
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$b */
    public class C1633b implements InterfaceC1632a {
        public C1633b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: a */
        public int mo5436a() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: b */
        public TextClassifier mo5437b() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: c */
        public int mo5438c() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: d */
        public void mo5439d(int i14, int i15, int i16, int i17) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i14, i15, i16, i17);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: f */
        public int mo5441f() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: g */
        public void mo5442g(int i14) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i14);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: h */
        public void mo5443h(int[] iArr, int i14) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i14);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: j */
        public int mo5445j() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: l */
        public int[] mo5447l() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: m */
        public void mo5448m(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC1632a
        /* renamed from: k */
        public void mo5446k(int i14, float f14) {
        }
    }
}
