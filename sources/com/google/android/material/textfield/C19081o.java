package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.C18818R;
import hl3.C32369a;
import p423m3.C46023c1;
import p438n3.C53638c;
import p438n3.C53645j;
import tl3.C73236a;

/* compiled from: DropdownMenuEndIconDelegate.java */
/* renamed from: com.google.android.material.textfield.o */
/* loaded from: classes10.dex */
public class C19081o extends AbstractC19083q {

    /* renamed from: s */
    public static final boolean f63063s = true;

    /* renamed from: e */
    public final int f63064e;

    /* renamed from: f */
    public final int f63065f;

    /* renamed from: g */
    @NonNull
    public final TimeInterpolator f63066g;

    /* renamed from: h */
    public AutoCompleteTextView f63067h;

    /* renamed from: i */
    public final View.OnClickListener f63068i;

    /* renamed from: j */
    public final View.OnFocusChangeListener f63069j;

    /* renamed from: k */
    public final C53638c.a f63070k;

    /* renamed from: l */
    public boolean f63071l;

    /* renamed from: m */
    public boolean f63072m;

    /* renamed from: n */
    public boolean f63073n;

    /* renamed from: o */
    public long f63074o;

    /* renamed from: p */
    public AccessibilityManager f63075p;

    /* renamed from: q */
    public ValueAnimator f63076q;

    /* renamed from: r */
    public ValueAnimator f63077r;

    /* compiled from: DropdownMenuEndIconDelegate.java */
    /* renamed from: com.google.android.material.textfield.o$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C19081o.this.m51974r();
            C19081o.this.f63077r.start();
        }
    }

    public C19081o(@NonNull EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
        this.f63068i = new View.OnClickListener() { // from class: com.google.android.material.textfield.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f63059d.m51961J();
            }
        };
        this.f63069j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                C19081o.m51955y(this.f63060d, view, z14);
            }
        };
        this.f63070k = new C53638c.a() { // from class: com.google.android.material.textfield.m
            @Override // p438n3.C53638c.a
            public final void onTouchExplorationStateChanged(boolean z14) {
                C19081o.m51953w(this.f63061a, z14);
            }
        };
        this.f63074o = Long.MAX_VALUE;
        this.f63065f = C73236a.m230851f(endCompoundLayout.getContext(), C18818R.attr.motionDurationShort3, 67);
        this.f63064e = C73236a.m230851f(endCompoundLayout.getContext(), C18818R.attr.motionDurationShort3, 50);
        this.f63066g = C73236a.m230852g(endCompoundLayout.getContext(), C18818R.attr.motionEasingLinearInterpolator, C32369a.f121740a);
    }

    /* renamed from: A */
    public static /* synthetic */ void m51947A(C19081o c19081o) {
        c19081o.m51962K();
        c19081o.m51959H(false);
    }

    @NonNull
    /* renamed from: D */
    public static AutoCompleteTextView m51950D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* renamed from: F */
    private void m51951F() {
        this.f63077r = m51957E(this.f63065f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM51957E = m51957E(this.f63064e, 1.0f, 0.0f);
        this.f63076q = valueAnimatorM51957E;
        valueAnimatorM51957E.addListener(new a());
    }

    /* renamed from: v */
    public static /* synthetic */ void m51952v(C19081o c19081o) {
        boolean zIsPopupShowing = c19081o.f63067h.isPopupShowing();
        c19081o.m51959H(zIsPopupShowing);
        c19081o.f63072m = zIsPopupShowing;
    }

    /* renamed from: w */
    public static /* synthetic */ void m51953w(C19081o c19081o, boolean z14) {
        AutoCompleteTextView autoCompleteTextView = c19081o.f63067h;
        if (autoCompleteTextView == null || C19082p.m51972a(autoCompleteTextView)) {
            return;
        }
        C46023c1.m145043y0(c19081o.f63082d, z14 ? 2 : 1);
    }

    /* renamed from: x */
    public static /* synthetic */ void m51954x(C19081o c19081o, ValueAnimator valueAnimator) {
        c19081o.getClass();
        c19081o.f63082d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: y */
    public static /* synthetic */ void m51955y(C19081o c19081o, View view, boolean z14) {
        c19081o.f63071l = z14;
        c19081o.m51974r();
        if (z14) {
            return;
        }
        c19081o.m51959H(false);
        c19081o.f63072m = false;
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m51956z(C19081o c19081o, View view, MotionEvent motionEvent) {
        c19081o.getClass();
        if (motionEvent.getAction() == 1) {
            if (c19081o.m51958G()) {
                c19081o.f63072m = false;
            }
            c19081o.m51961J();
            c19081o.m51962K();
        }
        return false;
    }

    /* renamed from: E */
    public final ValueAnimator m51957E(int i14, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f63066g);
        valueAnimatorOfFloat.setDuration(i14);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C19081o.m51954x(this.f63056d, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: G */
    public final boolean m51958G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f63074o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* renamed from: H */
    public final void m51959H(boolean z14) {
        if (this.f63073n != z14) {
            this.f63073n = z14;
            this.f63077r.cancel();
            this.f63076q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: I */
    public final void m51960I() {
        this.f63067h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C19081o.m51956z(this.f63057d, view, motionEvent);
            }
        });
        if (f63063s) {
            this.f63067h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.j
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    C19081o.m51947A(this.f63058a);
                }
            });
        }
        this.f63067h.setThreshold(0);
    }

    /* renamed from: J */
    public final void m51961J() {
        if (this.f63067h == null) {
            return;
        }
        if (m51958G()) {
            this.f63072m = false;
        }
        if (this.f63072m) {
            this.f63072m = false;
            return;
        }
        if (f63063s) {
            m51959H(!this.f63073n);
        } else {
            this.f63073n = !this.f63073n;
            m51974r();
        }
        if (!this.f63073n) {
            this.f63067h.dismissDropDown();
        } else {
            this.f63067h.requestFocus();
            this.f63067h.showDropDown();
        }
    }

    /* renamed from: K */
    public final void m51962K() {
        this.f63072m = true;
        this.f63074o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: a */
    public void mo51937a(Editable editable) {
        if (this.f63075p.isTouchExplorationEnabled() && C19082p.m51972a(this.f63067h) && !this.f63082d.hasFocus()) {
            this.f63067h.dismissDropDown();
        }
        this.f63067h.post(new Runnable() { // from class: com.google.android.material.textfield.n
            @Override // java.lang.Runnable
            public final void run() {
                C19081o.m51952v(this.f63062d);
            }
        });
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: c */
    public int mo51938c() {
        return C18818R.string.exposed_dropdown_menu_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: d */
    public int mo51939d() {
        return f63063s ? C18818R.drawable.mtrl_dropdown_arrow : C18818R.drawable.mtrl_ic_arrow_drop_down;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: e */
    public View.OnFocusChangeListener mo51940e() {
        return this.f63069j;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: f */
    public View.OnClickListener mo51941f() {
        return this.f63068i;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: h */
    public C53638c.a mo51963h() {
        return this.f63070k;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: i */
    public boolean mo51964i(int i14) {
        return i14 != 0;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: j */
    public boolean mo51965j() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: k */
    public boolean mo51966k() {
        return this.f63071l;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: l */
    public boolean mo51967l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: m */
    public boolean mo51968m() {
        return this.f63073n;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: n */
    public void mo51943n(EditText editText) {
        this.f63067h = m51950D(editText);
        m51960I();
        this.f63079a.setErrorIconDrawable((Drawable) null);
        if (!C19082p.m51972a(editText) && this.f63075p.isTouchExplorationEnabled()) {
            C46023c1.m145043y0(this.f63082d, 2);
        }
        this.f63079a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: o */
    public void mo51969o(View view, @NonNull C53645j c53645j) {
        if (!C19082p.m51972a(this.f63067h)) {
            c53645j.m168186g0(Spinner.class.getName());
        }
        if (c53645j.m168162R()) {
            c53645j.m168210t0(null);
        }
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    @SuppressLint({"WrongConstant"})
    /* renamed from: p */
    public void mo51970p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
        if (!this.f63075p.isEnabled() || C19082p.m51972a(this.f63067h)) {
            return;
        }
        boolean z14 = accessibilityEvent.getEventType() == 32768 && this.f63073n && !this.f63067h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z14) {
            m51961J();
            m51962K();
        }
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: s */
    public void mo51945s() {
        m51951F();
        this.f63075p = (AccessibilityManager) this.f63081c.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: t */
    public boolean mo51971t() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: u */
    public void mo51946u() {
        AutoCompleteTextView autoCompleteTextView = this.f63067h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f63063s) {
                this.f63067h.setOnDismissListener(null);
            }
        }
    }
}
