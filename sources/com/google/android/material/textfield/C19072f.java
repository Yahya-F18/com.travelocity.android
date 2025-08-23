package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import hl3.C32369a;
import tl3.C73236a;

/* compiled from: ClearTextEndIconDelegate.java */
/* renamed from: com.google.android.material.textfield.f */
/* loaded from: classes10.dex */
public class C19072f extends AbstractC19083q {

    /* renamed from: e */
    public final int f63045e;

    /* renamed from: f */
    public final int f63046f;

    /* renamed from: g */
    @NonNull
    public final TimeInterpolator f63047g;

    /* renamed from: h */
    @NonNull
    public final TimeInterpolator f63048h;

    /* renamed from: i */
    public EditText f63049i;

    /* renamed from: j */
    public final View.OnClickListener f63050j;

    /* renamed from: k */
    public final View.OnFocusChangeListener f63051k;

    /* renamed from: l */
    public AnimatorSet f63052l;

    /* renamed from: m */
    public ValueAnimator f63053m;

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: com.google.android.material.textfield.f$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C19072f.this.f63080b.m51756Z(true);
        }
    }

    /* compiled from: ClearTextEndIconDelegate.java */
    /* renamed from: com.google.android.material.textfield.f$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C19072f.this.f63080b.m51756Z(false);
        }
    }

    public C19072f(@NonNull EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
        this.f63050j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C19072f.m51927v(this.f63040d, view);
            }
        };
        this.f63051k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                C19072f c19072f = this.f63041d;
                c19072f.m51932A(c19072f.m51936E());
            }
        };
        this.f63045e = C73236a.m230851f(endCompoundLayout.getContext(), C18818R.attr.motionDurationShort3, 100);
        this.f63046f = C73236a.m230851f(endCompoundLayout.getContext(), C18818R.attr.motionDurationShort3, 150);
        this.f63047g = C73236a.m230852g(endCompoundLayout.getContext(), C18818R.attr.motionEasingLinearInterpolator, C32369a.f121740a);
        this.f63048h = C73236a.m230852g(endCompoundLayout.getContext(), C18818R.attr.motionEasingEmphasizedInterpolator, C32369a.f121743d);
    }

    /* renamed from: v */
    public static /* synthetic */ void m51927v(C19072f c19072f, View view) {
        EditText editText = c19072f.f63049i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c19072f.m51974r();
    }

    /* renamed from: x */
    public static /* synthetic */ void m51929x(C19072f c19072f, ValueAnimator valueAnimator) {
        c19072f.getClass();
        c19072f.f63082d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* renamed from: y */
    public static /* synthetic */ void m51930y(C19072f c19072f, ValueAnimator valueAnimator) {
        c19072f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c19072f.f63082d.setScaleX(fFloatValue);
        c19072f.f63082d.setScaleY(fFloatValue);
    }

    /* renamed from: A */
    public final void m51932A(boolean z14) {
        boolean z15 = this.f63080b.m51735E() == z14;
        if (z14 && !this.f63052l.isRunning()) {
            this.f63053m.cancel();
            this.f63052l.start();
            if (z15) {
                this.f63052l.end();
                return;
            }
            return;
        }
        if (z14) {
            return;
        }
        this.f63052l.cancel();
        this.f63053m.start();
        if (z15) {
            this.f63053m.end();
        }
    }

    /* renamed from: B */
    public final ValueAnimator m51933B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f63047g);
        valueAnimatorOfFloat.setDuration(this.f63045e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C19072f.m51929x(this.f63042d, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: C */
    public final ValueAnimator m51934C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f63048h);
        valueAnimatorOfFloat.setDuration(this.f63046f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C19072f.m51930y(this.f63044d, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* renamed from: D */
    public final void m51935D() {
        ValueAnimator valueAnimatorM51934C = m51934C();
        ValueAnimator valueAnimatorM51933B = m51933B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f63052l = animatorSet;
        animatorSet.playTogether(valueAnimatorM51934C, valueAnimatorM51933B);
        this.f63052l.addListener(new a());
        ValueAnimator valueAnimatorM51933B2 = m51933B(1.0f, 0.0f);
        this.f63053m = valueAnimatorM51933B2;
        valueAnimatorM51933B2.addListener(new b());
    }

    /* renamed from: E */
    public final boolean m51936E() {
        EditText editText = this.f63049i;
        if (editText != null) {
            return (editText.hasFocus() || this.f63082d.hasFocus()) && this.f63049i.getText().length() > 0;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: a */
    public void mo51937a(@NonNull Editable editable) {
        if (this.f63080b.m51795w() != null) {
            return;
        }
        m51932A(m51936E());
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: c */
    public int mo51938c() {
        return C18818R.string.clear_text_end_icon_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: d */
    public int mo51939d() {
        return C18818R.drawable.mtrl_ic_cancel;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: e */
    public View.OnFocusChangeListener mo51940e() {
        return this.f63051k;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: f */
    public View.OnClickListener mo51941f() {
        return this.f63050j;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: g */
    public View.OnFocusChangeListener mo51942g() {
        return this.f63051k;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: n */
    public void mo51943n(EditText editText) {
        this.f63049i = editText;
        this.f63079a.setEndIconVisible(m51936E());
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: q */
    public void mo51944q(boolean z14) {
        if (this.f63080b.m51795w() == null) {
            return;
        }
        m51932A(z14);
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: s */
    public void mo51945s() {
        m51935D();
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: u */
    public void mo51946u() {
        EditText editText = this.f63049i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f63043d.m51932A(true);
                }
            });
        }
    }
}
