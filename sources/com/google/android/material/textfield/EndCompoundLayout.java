package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C1689f0;
import androidx.core.widget.C3778i;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18974l;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p167d3.C21209a;
import p273h.C31123a;
import p423m3.C46023c1;
import p423m3.C46100w;
import p438n3.C53638c;
import vl3.C78028c;

@SuppressLint({"ViewConstructor"})
/* loaded from: classes10.dex */
class EndCompoundLayout extends LinearLayout {

    /* renamed from: d */
    public final TextInputLayout f62909d;

    /* renamed from: e */
    @NonNull
    public final FrameLayout f62910e;

    /* renamed from: f */
    @NonNull
    public final CheckableImageButton f62911f;

    /* renamed from: g */
    public ColorStateList f62912g;

    /* renamed from: h */
    public PorterDuff.Mode f62913h;

    /* renamed from: i */
    public View.OnLongClickListener f62914i;

    /* renamed from: j */
    @NonNull
    public final CheckableImageButton f62915j;

    /* renamed from: k */
    public final C19055d f62916k;

    /* renamed from: l */
    public int f62917l;

    /* renamed from: m */
    public final LinkedHashSet<TextInputLayout.InterfaceC19066h> f62918m;

    /* renamed from: n */
    public ColorStateList f62919n;

    /* renamed from: o */
    public PorterDuff.Mode f62920o;

    /* renamed from: p */
    public int f62921p;

    /* renamed from: q */
    @NonNull
    public ImageView.ScaleType f62922q;

    /* renamed from: r */
    public View.OnLongClickListener f62923r;

    /* renamed from: s */
    public CharSequence f62924s;

    /* renamed from: t */
    @NonNull
    public final TextView f62925t;

    /* renamed from: u */
    public boolean f62926u;

    /* renamed from: v */
    public EditText f62927v;

    /* renamed from: w */
    public final AccessibilityManager f62928w;

    /* renamed from: x */
    public C53638c.a f62929x;

    /* renamed from: y */
    public final TextWatcher f62930y;

    /* renamed from: z */
    public final TextInputLayout.InterfaceC19065g f62931z;

    /* renamed from: com.google.android.material.textfield.EndCompoundLayout$a */
    public class C19052a extends C18974l {
        public C19052a() {
        }

        @Override // com.google.android.material.internal.C18974l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EndCompoundLayout.this.m51775m().mo51937a(editable);
        }

        @Override // com.google.android.material.internal.C18974l, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
            EndCompoundLayout.this.m51775m().mo51973b(charSequence, i14, i15, i16);
        }
    }

    /* renamed from: com.google.android.material.textfield.EndCompoundLayout$b */
    public class C19053b implements TextInputLayout.InterfaceC19065g {
        public C19053b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC19065g
        /* renamed from: a */
        public void mo51801a(@NonNull TextInputLayout textInputLayout) {
            if (EndCompoundLayout.this.f62927v == textInputLayout.getEditText()) {
                return;
            }
            if (EndCompoundLayout.this.f62927v != null) {
                EndCompoundLayout.this.f62927v.removeTextChangedListener(EndCompoundLayout.this.f62930y);
                if (EndCompoundLayout.this.f62927v.getOnFocusChangeListener() == EndCompoundLayout.this.m51775m().mo51940e()) {
                    EndCompoundLayout.this.f62927v.setOnFocusChangeListener(null);
                }
            }
            EndCompoundLayout.this.f62927v = textInputLayout.getEditText();
            if (EndCompoundLayout.this.f62927v != null) {
                EndCompoundLayout.this.f62927v.addTextChangedListener(EndCompoundLayout.this.f62930y);
            }
            EndCompoundLayout.this.m51775m().mo51943n(EndCompoundLayout.this.f62927v);
            EndCompoundLayout endCompoundLayout = EndCompoundLayout.this;
            endCompoundLayout.m51764g0(endCompoundLayout.m51775m());
        }
    }

    /* renamed from: com.google.android.material.textfield.EndCompoundLayout$c */
    public class ViewOnAttachStateChangeListenerC19054c implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC19054c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            EndCompoundLayout.this.m51763g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            EndCompoundLayout.this.m51742L();
        }
    }

    /* renamed from: com.google.android.material.textfield.EndCompoundLayout$d */
    public static class C19055d {

        /* renamed from: a */
        public final SparseArray<AbstractC19083q> f62935a = new SparseArray<>();

        /* renamed from: b */
        public final EndCompoundLayout f62936b;

        /* renamed from: c */
        public final int f62937c;

        /* renamed from: d */
        public final int f62938d;

        public C19055d(EndCompoundLayout endCompoundLayout, C1689f0 c1689f0) {
            this.f62936b = endCompoundLayout;
            this.f62937c = c1689f0.m5671n(C18818R.styleable.TextInputLayout_endIconDrawable, 0);
            this.f62938d = c1689f0.m5671n(C18818R.styleable.TextInputLayout_passwordToggleDrawable, 0);
        }

        /* renamed from: b */
        public final AbstractC19083q m51803b(int i14) {
            if (i14 == -1) {
                return new C19073g(this.f62936b);
            }
            if (i14 == 0) {
                return new C19086t(this.f62936b);
            }
            if (i14 == 1) {
                return new C19088v(this.f62936b, this.f62938d);
            }
            if (i14 == 2) {
                return new C19072f(this.f62936b);
            }
            if (i14 == 3) {
                return new C19081o(this.f62936b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i14);
        }

        /* renamed from: c */
        public AbstractC19083q m51804c(int i14) {
            AbstractC19083q abstractC19083q = this.f62935a.get(i14);
            if (abstractC19083q != null) {
                return abstractC19083q;
            }
            AbstractC19083q abstractC19083qM51803b = m51803b(i14);
            this.f62935a.append(i14, abstractC19083qM51803b);
            return abstractC19083qM51803b;
        }
    }

    public EndCompoundLayout(TextInputLayout textInputLayout, C1689f0 c1689f0) {
        super(textInputLayout.getContext());
        this.f62917l = 0;
        this.f62918m = new LinkedHashSet<>();
        this.f62930y = new C19052a();
        C19053b c19053b = new C19053b();
        this.f62931z = c19053b;
        this.f62928w = (AccessibilityManager) getContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        this.f62909d = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f62910e = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM51767i = m51767i(this, layoutInflaterFrom, C18818R.id.text_input_error_icon);
        this.f62911f = checkableImageButtonM51767i;
        CheckableImageButton checkableImageButtonM51767i2 = m51767i(frameLayout, layoutInflaterFrom, C18818R.id.text_input_end_icon);
        this.f62915j = checkableImageButtonM51767i2;
        this.f62916k = new C19055d(this, c1689f0);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f62925t = appCompatTextView;
        m51732B(c1689f0);
        m51731A(c1689f0);
        m51733C(c1689f0);
        frameLayout.addView(checkableImageButtonM51767i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM51767i);
        textInputLayout.m51889h(c19053b);
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC19054c());
    }

    /* renamed from: A */
    public final void m51731A(C1689f0 c1689f0) {
        if (!c1689f0.m5676s(C18818R.styleable.TextInputLayout_passwordToggleEnabled)) {
            if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_endIconTint)) {
                this.f62919n = C78028c.m245191b(getContext(), c1689f0, C18818R.styleable.TextInputLayout_endIconTint);
            }
            if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_endIconTintMode)) {
                this.f62920o = C18977o.m51126j(c1689f0.m5668k(C18818R.styleable.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_endIconMode)) {
            m51750T(c1689f0.m5668k(C18818R.styleable.TextInputLayout_endIconMode, 0));
            if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_endIconContentDescription)) {
                m51746P(c1689f0.m5673p(C18818R.styleable.TextInputLayout_endIconContentDescription));
            }
            m51744N(c1689f0.m5658a(C18818R.styleable.TextInputLayout_endIconCheckable, true));
        } else if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_passwordToggleEnabled)) {
            if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_passwordToggleTint)) {
                this.f62919n = C78028c.m245191b(getContext(), c1689f0, C18818R.styleable.TextInputLayout_passwordToggleTint);
            }
            if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_passwordToggleTintMode)) {
                this.f62920o = C18977o.m51126j(c1689f0.m5668k(C18818R.styleable.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            m51750T(c1689f0.m5658a(C18818R.styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            m51746P(c1689f0.m5673p(C18818R.styleable.TextInputLayout_passwordToggleContentDescription));
        }
        m51749S(c1689f0.m5663f(C18818R.styleable.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(C18818R.dimen.mtrl_min_touch_target_size)));
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_endIconScaleType)) {
            m51753W(C19084r.m51976b(c1689f0.m5668k(C18818R.styleable.TextInputLayout_endIconScaleType, -1)));
        }
    }

    /* renamed from: B */
    public final void m51732B(C1689f0 c1689f0) {
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_errorIconTint)) {
            this.f62912g = C78028c.m245191b(getContext(), c1689f0, C18818R.styleable.TextInputLayout_errorIconTint);
        }
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_errorIconTintMode)) {
            this.f62913h = C18977o.m51126j(c1689f0.m5668k(C18818R.styleable.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_errorIconDrawable)) {
            m51758b0(c1689f0.m5664g(C18818R.styleable.TextInputLayout_errorIconDrawable));
        }
        this.f62911f.setContentDescription(getResources().getText(C18818R.string.error_icon_content_description));
        C46023c1.m145043y0(this.f62911f, 2);
        this.f62911f.setClickable(false);
        this.f62911f.setPressable(false);
        this.f62911f.setFocusable(false);
    }

    /* renamed from: C */
    public final void m51733C(C1689f0 c1689f0) {
        this.f62925t.setVisibility(8);
        this.f62925t.setId(C18818R.id.textinput_suffix_text);
        this.f62925t.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        C46023c1.m145025p0(this.f62925t, 1);
        m51782p0(c1689f0.m5671n(C18818R.styleable.TextInputLayout_suffixTextAppearance, 0));
        if (c1689f0.m5676s(C18818R.styleable.TextInputLayout_suffixTextColor)) {
            m51784q0(c1689f0.m5660c(C18818R.styleable.TextInputLayout_suffixTextColor));
        }
        m51780o0(c1689f0.m5673p(C18818R.styleable.TextInputLayout_suffixText));
    }

    /* renamed from: D */
    public boolean m51734D() {
        return m51800z() && this.f62915j.isChecked();
    }

    /* renamed from: E */
    public boolean m51735E() {
        return this.f62910e.getVisibility() == 0 && this.f62915j.getVisibility() == 0;
    }

    /* renamed from: F */
    public boolean m51736F() {
        return this.f62911f.getVisibility() == 0;
    }

    /* renamed from: G */
    public void m51737G(boolean z14) {
        this.f62926u = z14;
        m51798x0();
    }

    /* renamed from: H */
    public void m51738H() {
        m51794v0();
        m51740J();
        m51739I();
        if (m51775m().mo51971t()) {
            m51790t0(this.f62909d.m51881Z());
        }
    }

    /* renamed from: I */
    public void m51739I() {
        C19084r.m51978d(this.f62909d, this.f62915j, this.f62919n);
    }

    /* renamed from: J */
    public void m51740J() {
        C19084r.m51978d(this.f62909d, this.f62911f, this.f62912g);
    }

    /* renamed from: K */
    public void m51741K(boolean z14) {
        boolean z15;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC19083q abstractC19083qM51775m = m51775m();
        boolean z16 = true;
        if (!abstractC19083qM51775m.mo51967l() || (zIsChecked = this.f62915j.isChecked()) == abstractC19083qM51775m.mo51968m()) {
            z15 = false;
        } else {
            this.f62915j.setChecked(!zIsChecked);
            z15 = true;
        }
        if (!abstractC19083qM51775m.mo51965j() || (zIsActivated = this.f62915j.isActivated()) == abstractC19083qM51775m.mo51966k()) {
            z16 = z15;
        } else {
            m51743M(!zIsActivated);
        }
        if (z14 || z16) {
            m51739I();
        }
    }

    /* renamed from: L */
    public final void m51742L() {
        AccessibilityManager accessibilityManager;
        C53638c.a aVar = this.f62929x;
        if (aVar == null || (accessibilityManager = this.f62928w) == null) {
            return;
        }
        C53638c.m168114b(accessibilityManager, aVar);
    }

    /* renamed from: M */
    public void m51743M(boolean z14) {
        this.f62915j.setActivated(z14);
    }

    /* renamed from: N */
    public void m51744N(boolean z14) {
        this.f62915j.setCheckable(z14);
    }

    /* renamed from: O */
    public void m51745O(int i14) {
        m51746P(i14 != 0 ? getResources().getText(i14) : null);
    }

    /* renamed from: P */
    public void m51746P(CharSequence charSequence) {
        if (m51773l() != charSequence) {
            this.f62915j.setContentDescription(charSequence);
        }
    }

    /* renamed from: Q */
    public void m51747Q(int i14) {
        m51748R(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    /* renamed from: R */
    public void m51748R(Drawable drawable) {
        this.f62915j.setImageDrawable(drawable);
        if (drawable != null) {
            C19084r.m51975a(this.f62909d, this.f62915j, this.f62919n, this.f62920o);
            m51739I();
        }
    }

    /* renamed from: S */
    public void m51749S(int i14) {
        if (i14 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i14 != this.f62921p) {
            this.f62921p = i14;
            C19084r.m51981g(this.f62915j, i14);
            C19084r.m51981g(this.f62911f, i14);
        }
    }

    /* renamed from: T */
    public void m51750T(int i14) {
        if (this.f62917l == i14) {
            return;
        }
        m51788s0(m51775m());
        int i15 = this.f62917l;
        this.f62917l = i14;
        m51769j(i15);
        m51756Z(i14 != 0);
        AbstractC19083q abstractC19083qM51775m = m51775m();
        m51747Q(m51789t(abstractC19083qM51775m));
        m51745O(abstractC19083qM51775m.mo51938c());
        m51744N(abstractC19083qM51775m.mo51967l());
        if (!abstractC19083qM51775m.mo51964i(this.f62909d.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f62909d.getBoxBackgroundMode() + " is not supported by the end icon mode " + i14);
        }
        m51786r0(abstractC19083qM51775m);
        m51751U(abstractC19083qM51775m.mo51941f());
        EditText editText = this.f62927v;
        if (editText != null) {
            abstractC19083qM51775m.mo51943n(editText);
            m51764g0(abstractC19083qM51775m);
        }
        C19084r.m51975a(this.f62909d, this.f62915j, this.f62919n, this.f62920o);
        m51741K(true);
    }

    /* renamed from: U */
    public void m51751U(View.OnClickListener onClickListener) {
        C19084r.m51982h(this.f62915j, onClickListener, this.f62923r);
    }

    /* renamed from: V */
    public void m51752V(View.OnLongClickListener onLongClickListener) {
        this.f62923r = onLongClickListener;
        C19084r.m51983i(this.f62915j, onLongClickListener);
    }

    /* renamed from: W */
    public void m51753W(@NonNull ImageView.ScaleType scaleType) {
        this.f62922q = scaleType;
        C19084r.m51984j(this.f62915j, scaleType);
        C19084r.m51984j(this.f62911f, scaleType);
    }

    /* renamed from: X */
    public void m51754X(ColorStateList colorStateList) {
        if (this.f62919n != colorStateList) {
            this.f62919n = colorStateList;
            C19084r.m51975a(this.f62909d, this.f62915j, colorStateList, this.f62920o);
        }
    }

    /* renamed from: Y */
    public void m51755Y(PorterDuff.Mode mode) {
        if (this.f62920o != mode) {
            this.f62920o = mode;
            C19084r.m51975a(this.f62909d, this.f62915j, this.f62919n, mode);
        }
    }

    /* renamed from: Z */
    public void m51756Z(boolean z14) {
        if (m51735E() != z14) {
            this.f62915j.setVisibility(z14 ? 0 : 8);
            m51792u0();
            m51796w0();
            this.f62909d.m51895k0();
        }
    }

    /* renamed from: a0 */
    public void m51757a0(int i14) {
        m51758b0(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
        m51740J();
    }

    /* renamed from: b0 */
    public void m51758b0(Drawable drawable) {
        this.f62911f.setImageDrawable(drawable);
        m51794v0();
        C19084r.m51975a(this.f62909d, this.f62911f, this.f62912g, this.f62913h);
    }

    /* renamed from: c0 */
    public void m51759c0(View.OnClickListener onClickListener) {
        C19084r.m51982h(this.f62911f, onClickListener, this.f62914i);
    }

    /* renamed from: d0 */
    public void m51760d0(View.OnLongClickListener onLongClickListener) {
        this.f62914i = onLongClickListener;
        C19084r.m51983i(this.f62911f, onLongClickListener);
    }

    /* renamed from: e0 */
    public void m51761e0(ColorStateList colorStateList) {
        if (this.f62912g != colorStateList) {
            this.f62912g = colorStateList;
            C19084r.m51975a(this.f62909d, this.f62911f, colorStateList, this.f62913h);
        }
    }

    /* renamed from: f0 */
    public void m51762f0(PorterDuff.Mode mode) {
        if (this.f62913h != mode) {
            this.f62913h = mode;
            C19084r.m51975a(this.f62909d, this.f62911f, this.f62912g, mode);
        }
    }

    /* renamed from: g */
    public final void m51763g() {
        if (this.f62929x == null || this.f62928w == null || !C46023c1.m144985R(this)) {
            return;
        }
        C53638c.m168113a(this.f62928w, this.f62929x);
    }

    /* renamed from: g0 */
    public final void m51764g0(AbstractC19083q abstractC19083q) {
        if (this.f62927v == null) {
            return;
        }
        if (abstractC19083q.mo51940e() != null) {
            this.f62927v.setOnFocusChangeListener(abstractC19083q.mo51940e());
        }
        if (abstractC19083q.mo51942g() != null) {
            this.f62915j.setOnFocusChangeListener(abstractC19083q.mo51942g());
        }
    }

    /* renamed from: h */
    public void m51765h() {
        this.f62915j.performClick();
        this.f62915j.jumpDrawablesToCurrentState();
    }

    /* renamed from: h0 */
    public void m51766h0(int i14) {
        m51768i0(i14 != 0 ? getResources().getText(i14) : null);
    }

    /* renamed from: i */
    public final CheckableImageButton m51767i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i14) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(C18818R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i14);
        C19084r.m51979e(checkableImageButton);
        if (C78028c.m245198i(getContext())) {
            C46100w.m145461d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* renamed from: i0 */
    public void m51768i0(CharSequence charSequence) {
        this.f62915j.setContentDescription(charSequence);
    }

    /* renamed from: j */
    public final void m51769j(int i14) {
        Iterator<TextInputLayout.InterfaceC19066h> it = this.f62918m.iterator();
        while (it.hasNext()) {
            it.next().m51926a(this.f62909d, i14);
        }
    }

    /* renamed from: j0 */
    public void m51770j0(int i14) {
        m51772k0(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    /* renamed from: k */
    public CheckableImageButton m51771k() {
        if (m51736F()) {
            return this.f62911f;
        }
        if (m51800z() && m51735E()) {
            return this.f62915j;
        }
        return null;
    }

    /* renamed from: k0 */
    public void m51772k0(Drawable drawable) {
        this.f62915j.setImageDrawable(drawable);
    }

    /* renamed from: l */
    public CharSequence m51773l() {
        return this.f62915j.getContentDescription();
    }

    /* renamed from: l0 */
    public void m51774l0(boolean z14) {
        if (z14 && this.f62917l != 1) {
            m51750T(1);
        } else {
            if (z14) {
                return;
            }
            m51750T(0);
        }
    }

    /* renamed from: m */
    public AbstractC19083q m51775m() {
        return this.f62916k.m51804c(this.f62917l);
    }

    /* renamed from: m0 */
    public void m51776m0(ColorStateList colorStateList) {
        this.f62919n = colorStateList;
        C19084r.m51975a(this.f62909d, this.f62915j, colorStateList, this.f62920o);
    }

    /* renamed from: n */
    public Drawable m51777n() {
        return this.f62915j.getDrawable();
    }

    /* renamed from: n0 */
    public void m51778n0(PorterDuff.Mode mode) {
        this.f62920o = mode;
        C19084r.m51975a(this.f62909d, this.f62915j, this.f62919n, mode);
    }

    /* renamed from: o */
    public int m51779o() {
        return this.f62921p;
    }

    /* renamed from: o0 */
    public void m51780o0(CharSequence charSequence) {
        this.f62924s = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f62925t.setText(charSequence);
        m51798x0();
    }

    /* renamed from: p */
    public int m51781p() {
        return this.f62917l;
    }

    /* renamed from: p0 */
    public void m51782p0(int i14) {
        C3778i.m16639o(this.f62925t, i14);
    }

    @NonNull
    /* renamed from: q */
    public ImageView.ScaleType m51783q() {
        return this.f62922q;
    }

    /* renamed from: q0 */
    public void m51784q0(@NonNull ColorStateList colorStateList) {
        this.f62925t.setTextColor(colorStateList);
    }

    /* renamed from: r */
    public CheckableImageButton m51785r() {
        return this.f62915j;
    }

    /* renamed from: r0 */
    public final void m51786r0(@NonNull AbstractC19083q abstractC19083q) {
        abstractC19083q.mo51945s();
        this.f62929x = abstractC19083q.mo51963h();
        m51763g();
    }

    /* renamed from: s */
    public Drawable m51787s() {
        return this.f62911f.getDrawable();
    }

    /* renamed from: s0 */
    public final void m51788s0(@NonNull AbstractC19083q abstractC19083q) {
        m51742L();
        this.f62929x = null;
        abstractC19083q.mo51946u();
    }

    /* renamed from: t */
    public final int m51789t(AbstractC19083q abstractC19083q) {
        int i14 = this.f62916k.f62937c;
        return i14 == 0 ? abstractC19083q.mo51939d() : i14;
    }

    /* renamed from: t0 */
    public final void m51790t0(boolean z14) {
        if (!z14 || m51777n() == null) {
            C19084r.m51975a(this.f62909d, this.f62915j, this.f62919n, this.f62920o);
            return;
        }
        Drawable drawableMutate = C21209a.m62335r(m51777n()).mutate();
        C21209a.m62331n(drawableMutate, this.f62909d.getErrorCurrentTextColors());
        this.f62915j.setImageDrawable(drawableMutate);
    }

    /* renamed from: u */
    public CharSequence m51791u() {
        return this.f62915j.getContentDescription();
    }

    /* renamed from: u0 */
    public final void m51792u0() {
        this.f62910e.setVisibility((this.f62915j.getVisibility() != 0 || m51736F()) ? 8 : 0);
        setVisibility((m51735E() || m51736F() || !((this.f62924s == null || this.f62926u) ? 8 : false)) ? 0 : 8);
    }

    /* renamed from: v */
    public Drawable m51793v() {
        return this.f62915j.getDrawable();
    }

    /* renamed from: v0 */
    public final void m51794v0() {
        this.f62911f.setVisibility(m51787s() != null && this.f62909d.m51869M() && this.f62909d.m51881Z() ? 0 : 8);
        m51792u0();
        m51796w0();
        if (m51800z()) {
            return;
        }
        this.f62909d.m51895k0();
    }

    /* renamed from: w */
    public CharSequence m51795w() {
        return this.f62924s;
    }

    /* renamed from: w0 */
    public void m51796w0() {
        if (this.f62909d.f63007g == null) {
            return;
        }
        C46023c1.m144962D0(this.f62925t, getContext().getResources().getDimensionPixelSize(C18818R.dimen.material_input_text_to_prefix_suffix_padding), this.f62909d.f63007g.getPaddingTop(), (m51735E() || m51736F()) ? 0 : C46023c1.m144961D(this.f62909d.f63007g), this.f62909d.f63007g.getPaddingBottom());
    }

    /* renamed from: x */
    public ColorStateList m51797x() {
        return this.f62925t.getTextColors();
    }

    /* renamed from: x0 */
    public final void m51798x0() {
        int visibility = this.f62925t.getVisibility();
        int i14 = (this.f62924s == null || this.f62926u) ? 8 : 0;
        if (visibility != i14) {
            m51775m().mo51944q(i14 == 0);
        }
        m51792u0();
        this.f62925t.setVisibility(i14);
        this.f62909d.m51895k0();
    }

    /* renamed from: y */
    public TextView m51799y() {
        return this.f62925t;
    }

    /* renamed from: z */
    public boolean m51800z() {
        return this.f62917l != 0;
    }
}
