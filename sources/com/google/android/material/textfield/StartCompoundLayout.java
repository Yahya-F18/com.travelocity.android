package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C1689f0;
import androidx.core.widget.C3778i;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.CheckableImageButton;
import p423m3.C46023c1;
import p423m3.C46100w;
import p438n3.C53645j;
import vl3.C78028c;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes10.dex */
class StartCompoundLayout extends LinearLayout {

    /* renamed from: d */
    public final TextInputLayout f62950d;

    /* renamed from: e */
    public final TextView f62951e;

    /* renamed from: f */
    public CharSequence f62952f;

    /* renamed from: g */
    public final CheckableImageButton f62953g;

    /* renamed from: h */
    public ColorStateList f62954h;

    /* renamed from: i */
    public PorterDuff.Mode f62955i;

    /* renamed from: j */
    public int f62956j;

    /* renamed from: k */
    @NonNull
    public ImageView.ScaleType f62957k;

    /* renamed from: l */
    public View.OnLongClickListener f62958l;

    /* renamed from: m */
    public boolean f62959m;

    public StartCompoundLayout(TextInputLayout textInputLayout, C1689f0 c1689f0) {
        super(textInputLayout.getContext());
        this.f62950d = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C18818R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f62953g = checkableImageButton;
        C19084r.m51979e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f62951e = appCompatTextView;
        m51830i(c1689f0);
        m51829h(c1689f0);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* renamed from: A */
    public void m51820A() {
        EditText editText = this.f62950d.f63007g;
        if (editText == null) {
            return;
        }
        C46023c1.m144962D0(this.f62951e, m51831j() ? 0 : C46023c1.m144963E(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C18818R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* renamed from: B */
    public final void m51821B() {
        int i14 = (this.f62952f == null || this.f62959m) ? 8 : 0;
        setVisibility((this.f62953g.getVisibility() == 0 || i14 == 0) ? 0 : 8);
        this.f62951e.setVisibility(i14);
        this.f62950d.m51895k0();
    }

    /* renamed from: a */
    public CharSequence m51822a() {
        return this.f62952f;
    }

    /* renamed from: b */
    public ColorStateList m51823b() {
        return this.f62951e.getTextColors();
    }

    @NonNull
    /* renamed from: c */
    public TextView m51824c() {
        return this.f62951e;
    }

    /* renamed from: d */
    public CharSequence m51825d() {
        return this.f62953g.getContentDescription();
    }

    /* renamed from: e */
    public Drawable m51826e() {
        return this.f62953g.getDrawable();
    }

    /* renamed from: f */
    public int m51827f() {
        return this.f62956j;
    }

    @NonNull
    /* renamed from: g */
    public ImageView.ScaleType m51828g() {
        return this.f62957k;
    }

    /* renamed from: h */
    public final void m51829h(C1689f0 c1689f0) {
        this.f62951e.setVisibility(8);
        this.f62951e.setId(C18818R.id.textinput_prefix_text);
        this.f62951e.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C46023c1.m145025p0(this.f62951e, 1);
        m51835n(c1689f0.m5671n(C18818R.styleable.TextInputLayout_prefixTextAppearance, 0));
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_prefixTextColor)) {
            m51836o(c1689f0.m5660c(C18818R.styleable.TextInputLayout_prefixTextColor));
        }
        m51834m(c1689f0.m5673p(C18818R.styleable.TextInputLayout_prefixText));
    }

    /* renamed from: i */
    public final void m51830i(C1689f0 c1689f0) {
        if (C78028c.m245198i(getContext())) {
            C46100w.m145460c((ViewGroup.MarginLayoutParams) this.f62953g.getLayoutParams(), 0);
        }
        m51841t(null);
        m51842u(null);
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_startIconTint)) {
            this.f62954h = C78028c.m245191b(getContext(), c1689f0, C18818R.styleable.TextInputLayout_startIconTint);
        }
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_startIconTintMode)) {
            this.f62955i = C18977o.m51126j(c1689f0.m5668k(C18818R.styleable.TextInputLayout_startIconTintMode, -1), null);
        }
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_startIconDrawable)) {
            m51839r(c1689f0.m5664g(C18818R.styleable.TextInputLayout_startIconDrawable));
            if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_startIconContentDescription)) {
                m51838q(c1689f0.m5673p(C18818R.styleable.TextInputLayout_startIconContentDescription));
            }
            m51837p(c1689f0.m5658a(C18818R.styleable.TextInputLayout_startIconCheckable, true));
        }
        m51840s(c1689f0.m5663f(C18818R.styleable.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(C18818R.dimen.mtrl_min_touch_target_size)));
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_startIconScaleType)) {
            m51843v(C19084r.m51976b(c1689f0.m5668k(C18818R.styleable.TextInputLayout_startIconScaleType, -1)));
        }
    }

    /* renamed from: j */
    public boolean m51831j() {
        return this.f62953g.getVisibility() == 0;
    }

    /* renamed from: k */
    public void m51832k(boolean z14) {
        this.f62959m = z14;
        m51821B();
    }

    /* renamed from: l */
    public void m51833l() {
        C19084r.m51978d(this.f62950d, this.f62953g, this.f62954h);
    }

    /* renamed from: m */
    public void m51834m(CharSequence charSequence) {
        this.f62952f = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f62951e.setText(charSequence);
        m51821B();
    }

    /* renamed from: n */
    public void m51835n(int i14) {
        C3778i.m16639o(this.f62951e, i14);
    }

    /* renamed from: o */
    public void m51836o(@NonNull ColorStateList colorStateList) {
        this.f62951e.setTextColor(colorStateList);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        m51820A();
    }

    /* renamed from: p */
    public void m51837p(boolean z14) {
        this.f62953g.setCheckable(z14);
    }

    /* renamed from: q */
    public void m51838q(CharSequence charSequence) {
        if (m51825d() != charSequence) {
            this.f62953g.setContentDescription(charSequence);
        }
    }

    /* renamed from: r */
    public void m51839r(Drawable drawable) {
        this.f62953g.setImageDrawable(drawable);
        if (drawable != null) {
            C19084r.m51975a(this.f62950d, this.f62953g, this.f62954h, this.f62955i);
            m51846y(true);
            m51833l();
        } else {
            m51846y(false);
            m51841t(null);
            m51842u(null);
            m51838q(null);
        }
    }

    /* renamed from: s */
    public void m51840s(int i14) {
        if (i14 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i14 != this.f62956j) {
            this.f62956j = i14;
            C19084r.m51981g(this.f62953g, i14);
        }
    }

    /* renamed from: t */
    public void m51841t(View.OnClickListener onClickListener) {
        C19084r.m51982h(this.f62953g, onClickListener, this.f62958l);
    }

    /* renamed from: u */
    public void m51842u(View.OnLongClickListener onLongClickListener) {
        this.f62958l = onLongClickListener;
        C19084r.m51983i(this.f62953g, onLongClickListener);
    }

    /* renamed from: v */
    public void m51843v(@NonNull ImageView.ScaleType scaleType) {
        this.f62957k = scaleType;
        C19084r.m51984j(this.f62953g, scaleType);
    }

    /* renamed from: w */
    public void m51844w(ColorStateList colorStateList) {
        if (this.f62954h != colorStateList) {
            this.f62954h = colorStateList;
            C19084r.m51975a(this.f62950d, this.f62953g, colorStateList, this.f62955i);
        }
    }

    /* renamed from: x */
    public void m51845x(PorterDuff.Mode mode) {
        if (this.f62955i != mode) {
            this.f62955i = mode;
            C19084r.m51975a(this.f62950d, this.f62953g, this.f62954h, mode);
        }
    }

    /* renamed from: y */
    public void m51846y(boolean z14) {
        if (m51831j() != z14) {
            this.f62953g.setVisibility(z14 ? 0 : 8);
            m51820A();
            m51821B();
        }
    }

    /* renamed from: z */
    public void m51847z(@NonNull C53645j c53645j) {
        if (this.f62951e.getVisibility() != 0) {
            c53645j.m168159P0(this.f62953g);
        } else {
            c53645j.m168214v0(this.f62951e);
            c53645j.m168159P0(this.f62951e);
        }
    }
}
