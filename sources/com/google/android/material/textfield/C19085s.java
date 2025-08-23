package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.C3778i;
import com.google.android.material.C18818R;
import hl3.C32369a;
import hl3.C32370b;
import java.util.ArrayList;
import java.util.List;
import p423m3.C46023c1;
import tl3.C73236a;
import vl3.C78028c;

/* compiled from: IndicatorViewController.java */
/* renamed from: com.google.android.material.textfield.s */
/* loaded from: classes10.dex */
public final class C19085s {

    /* renamed from: A */
    public ColorStateList f63083A;

    /* renamed from: B */
    public Typeface f63084B;

    /* renamed from: a */
    public final int f63085a;

    /* renamed from: b */
    public final int f63086b;

    /* renamed from: c */
    public final int f63087c;

    /* renamed from: d */
    @NonNull
    public final TimeInterpolator f63088d;

    /* renamed from: e */
    @NonNull
    public final TimeInterpolator f63089e;

    /* renamed from: f */
    @NonNull
    public final TimeInterpolator f63090f;

    /* renamed from: g */
    public final Context f63091g;

    /* renamed from: h */
    @NonNull
    public final TextInputLayout f63092h;

    /* renamed from: i */
    public LinearLayout f63093i;

    /* renamed from: j */
    public int f63094j;

    /* renamed from: k */
    public FrameLayout f63095k;

    /* renamed from: l */
    public Animator f63096l;

    /* renamed from: m */
    public final float f63097m;

    /* renamed from: n */
    public int f63098n;

    /* renamed from: o */
    public int f63099o;

    /* renamed from: p */
    public CharSequence f63100p;

    /* renamed from: q */
    public boolean f63101q;

    /* renamed from: r */
    public TextView f63102r;

    /* renamed from: s */
    public CharSequence f63103s;

    /* renamed from: t */
    public int f63104t;

    /* renamed from: u */
    public int f63105u;

    /* renamed from: v */
    public ColorStateList f63106v;

    /* renamed from: w */
    public CharSequence f63107w;

    /* renamed from: x */
    public boolean f63108x;

    /* renamed from: y */
    public TextView f63109y;

    /* renamed from: z */
    public int f63110z;

    /* compiled from: IndicatorViewController.java */
    /* renamed from: com.google.android.material.textfield.s$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ int f63111d;

        /* renamed from: e */
        public final /* synthetic */ TextView f63112e;

        /* renamed from: f */
        public final /* synthetic */ int f63113f;

        /* renamed from: g */
        public final /* synthetic */ TextView f63114g;

        public a(int i14, TextView textView, int i15, TextView textView2) {
            this.f63111d = i14;
            this.f63112e = textView;
            this.f63113f = i15;
            this.f63114g = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C19085s.this.f63098n = this.f63111d;
            C19085s.this.f63096l = null;
            TextView textView = this.f63112e;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f63113f == 1 && C19085s.this.f63102r != null) {
                    C19085s.this.f63102r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f63114g;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f63114g.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f63114g;
            if (textView != null) {
                textView.setVisibility(0);
                this.f63114g.setAlpha(0.0f);
            }
        }
    }

    /* compiled from: IndicatorViewController.java */
    /* renamed from: com.google.android.material.textfield.s$b */
    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C19085s.this.f63092h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C19085s(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f63091g = context;
        this.f63092h = textInputLayout;
        this.f63097m = context.getResources().getDimensionPixelSize(C18818R.dimen.design_textinput_caption_translate_y);
        this.f63085a = C73236a.m230851f(context, C18818R.attr.motionDurationShort4, 217);
        this.f63086b = C73236a.m230851f(context, C18818R.attr.motionDurationMedium4, 167);
        this.f63087c = C73236a.m230851f(context, C18818R.attr.motionDurationShort4, 167);
        this.f63088d = C73236a.m230852g(context, C18818R.attr.motionEasingEmphasizedDecelerateInterpolator, C32369a.f121743d);
        int i14 = C18818R.attr.motionEasingEmphasizedDecelerateInterpolator;
        TimeInterpolator timeInterpolator = C32369a.f121740a;
        this.f63089e = C73236a.m230852g(context, i14, timeInterpolator);
        this.f63090f = C73236a.m230852g(context, C18818R.attr.motionEasingLinearInterpolator, timeInterpolator);
    }

    /* renamed from: A */
    public boolean m51989A() {
        return this.f63101q;
    }

    /* renamed from: B */
    public boolean m51990B() {
        return this.f63108x;
    }

    /* renamed from: C */
    public void m51991C(TextView textView, int i14) {
        FrameLayout frameLayout;
        if (this.f63093i == null) {
            return;
        }
        if (!m52029z(i14) || (frameLayout = this.f63095k) == null) {
            this.f63093i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i15 = this.f63094j - 1;
        this.f63094j = i15;
        m52003O(this.f63093i, i15);
    }

    /* renamed from: D */
    public final void m51992D(int i14, int i15) {
        TextView textViewM52016m;
        TextView textViewM52016m2;
        if (i14 == i15) {
            return;
        }
        if (i15 != 0 && (textViewM52016m2 = m52016m(i15)) != null) {
            textViewM52016m2.setVisibility(0);
            textViewM52016m2.setAlpha(1.0f);
        }
        if (i14 != 0 && (textViewM52016m = m52016m(i14)) != null) {
            textViewM52016m.setVisibility(4);
            if (i14 == 1) {
                textViewM52016m.setText((CharSequence) null);
            }
        }
        this.f63098n = i15;
    }

    /* renamed from: E */
    public void m51993E(int i14) {
        this.f63104t = i14;
        TextView textView = this.f63102r;
        if (textView != null) {
            C46023c1.m145025p0(textView, i14);
        }
    }

    /* renamed from: F */
    public void m51994F(CharSequence charSequence) {
        this.f63103s = charSequence;
        TextView textView = this.f63102r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* renamed from: G */
    public void m51995G(boolean z14) {
        if (this.f63101q == z14) {
            return;
        }
        m52011h();
        if (z14) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f63091g);
            this.f63102r = appCompatTextView;
            appCompatTextView.setId(C18818R.id.textinput_error);
            this.f63102r.setTextAlignment(5);
            Typeface typeface = this.f63084B;
            if (typeface != null) {
                this.f63102r.setTypeface(typeface);
            }
            m51996H(this.f63105u);
            m51997I(this.f63106v);
            m51994F(this.f63103s);
            m51993E(this.f63104t);
            this.f63102r.setVisibility(4);
            m52008e(this.f63102r, 0);
        } else {
            m52026w();
            m51991C(this.f63102r, 0);
            this.f63102r = null;
            this.f63092h.m51897l0();
            this.f63092h.m51917v0();
        }
        this.f63101q = z14;
    }

    /* renamed from: H */
    public void m51996H(int i14) {
        this.f63105u = i14;
        TextView textView = this.f63102r;
        if (textView != null) {
            this.f63092h.m51880Y(textView, i14);
        }
    }

    /* renamed from: I */
    public void m51997I(ColorStateList colorStateList) {
        this.f63106v = colorStateList;
        TextView textView = this.f63102r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* renamed from: J */
    public void m51998J(int i14) {
        this.f63110z = i14;
        TextView textView = this.f63109y;
        if (textView != null) {
            C3778i.m16639o(textView, i14);
        }
    }

    /* renamed from: K */
    public void m51999K(boolean z14) {
        if (this.f63108x == z14) {
            return;
        }
        m52011h();
        if (z14) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f63091g);
            this.f63109y = appCompatTextView;
            appCompatTextView.setId(C18818R.id.textinput_helper_text);
            this.f63109y.setTextAlignment(5);
            Typeface typeface = this.f63084B;
            if (typeface != null) {
                this.f63109y.setTypeface(typeface);
            }
            this.f63109y.setVisibility(4);
            C46023c1.m145025p0(this.f63109y, 1);
            m51998J(this.f63110z);
            m52000L(this.f63083A);
            m52008e(this.f63109y, 1);
            this.f63109y.setAccessibilityDelegate(new b());
        } else {
            m52027x();
            m51991C(this.f63109y, 1);
            this.f63109y = null;
            this.f63092h.m51897l0();
            this.f63092h.m51917v0();
        }
        this.f63108x = z14;
    }

    /* renamed from: L */
    public void m52000L(ColorStateList colorStateList) {
        this.f63083A = colorStateList;
        TextView textView = this.f63109y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* renamed from: M */
    public final void m52001M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: N */
    public void m52002N(Typeface typeface) {
        if (typeface != this.f63084B) {
            this.f63084B = typeface;
            m52001M(this.f63102r, typeface);
            m52001M(this.f63109y, typeface);
        }
    }

    /* renamed from: O */
    public final void m52003O(@NonNull ViewGroup viewGroup, int i14) {
        if (i14 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: P */
    public final boolean m52004P(TextView textView, @NonNull CharSequence charSequence) {
        if (C46023c1.m144986S(this.f63092h) && this.f63092h.isEnabled()) {
            return (this.f63099o == this.f63098n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* renamed from: Q */
    public void m52005Q(CharSequence charSequence) {
        m52011h();
        this.f63100p = charSequence;
        this.f63102r.setText(charSequence);
        int i14 = this.f63098n;
        if (i14 != 1) {
            this.f63099o = 1;
        }
        m52007S(i14, this.f63099o, m52004P(this.f63102r, charSequence));
    }

    /* renamed from: R */
    public void m52006R(CharSequence charSequence) {
        m52011h();
        this.f63107w = charSequence;
        this.f63109y.setText(charSequence);
        int i14 = this.f63098n;
        if (i14 != 2) {
            this.f63099o = 2;
        }
        m52007S(i14, this.f63099o, m52004P(this.f63109y, charSequence));
    }

    /* renamed from: S */
    public final void m52007S(int i14, int i15, boolean z14) {
        C19085s c19085s;
        if (i14 == i15) {
            return;
        }
        if (z14) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f63096l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c19085s = this;
            c19085s.m52012i(arrayList, this.f63108x, this.f63109y, 2, i14, i15);
            c19085s.m52012i(arrayList, c19085s.f63101q, c19085s.f63102r, 1, i14, i15);
            C32370b.m95831a(animatorSet, arrayList);
            animatorSet.addListener(c19085s.new a(i15, c19085s.m52016m(i14), i14, c19085s.m52016m(i15)));
            animatorSet.start();
        } else {
            c19085s = this;
            c19085s.m51992D(i14, i15);
        }
        c19085s.f63092h.m51897l0();
        c19085s.f63092h.m51905p0(z14);
        c19085s.f63092h.m51917v0();
    }

    /* renamed from: e */
    public void m52008e(TextView textView, int i14) {
        if (this.f63093i == null && this.f63095k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f63091g);
            this.f63093i = linearLayout;
            linearLayout.setOrientation(0);
            this.f63092h.addView(this.f63093i, -1, -2);
            this.f63095k = new FrameLayout(this.f63091g);
            this.f63093i.addView(this.f63095k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f63092h.getEditText() != null) {
                m52009f();
            }
        }
        if (m52029z(i14)) {
            this.f63095k.setVisibility(0);
            this.f63095k.addView(textView);
        } else {
            this.f63093i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f63093i.setVisibility(0);
        this.f63094j++;
    }

    /* renamed from: f */
    public void m52009f() {
        if (m52010g()) {
            EditText editText = this.f63092h.getEditText();
            boolean zM245198i = C78028c.m245198i(this.f63091g);
            C46023c1.m144962D0(this.f63093i, m52025v(zM245198i, C18818R.dimen.material_helper_text_font_1_3_padding_horizontal, C46023c1.m144963E(editText)), m52025v(zM245198i, C18818R.dimen.material_helper_text_font_1_3_padding_top, this.f63091g.getResources().getDimensionPixelSize(C18818R.dimen.material_helper_text_default_padding_top)), m52025v(zM245198i, C18818R.dimen.material_helper_text_font_1_3_padding_horizontal, C46023c1.m144961D(editText)), 0);
        }
    }

    /* renamed from: g */
    public final boolean m52010g() {
        return (this.f63093i == null || this.f63092h.getEditText() == null) ? false : true;
    }

    /* renamed from: h */
    public void m52011h() {
        Animator animator = this.f63096l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: i */
    public final void m52012i(@NonNull List<Animator> list, boolean z14, TextView textView, int i14, int i15, int i16) {
        if (textView == null || !z14) {
            return;
        }
        if (i14 == i16 || i14 == i15) {
            ObjectAnimator objectAnimatorM52013j = m52013j(textView, i16 == i14);
            if (i14 == i16 && i15 != 0) {
                objectAnimatorM52013j.setStartDelay(this.f63087c);
            }
            list.add(objectAnimatorM52013j);
            if (i16 != i14 || i15 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM52014k = m52014k(textView);
            objectAnimatorM52014k.setStartDelay(this.f63087c);
            list.add(objectAnimatorM52014k);
        }
    }

    /* renamed from: j */
    public final ObjectAnimator m52013j(TextView textView, boolean z14) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z14 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z14 ? this.f63086b : this.f63087c);
        objectAnimatorOfFloat.setInterpolator(z14 ? this.f63089e : this.f63090f);
        return objectAnimatorOfFloat;
    }

    /* renamed from: k */
    public final ObjectAnimator m52014k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f63097m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f63085a);
        objectAnimatorOfFloat.setInterpolator(this.f63088d);
        return objectAnimatorOfFloat;
    }

    /* renamed from: l */
    public boolean m52015l() {
        return m52028y(this.f63099o);
    }

    /* renamed from: m */
    public final TextView m52016m(int i14) {
        if (i14 == 1) {
            return this.f63102r;
        }
        if (i14 != 2) {
            return null;
        }
        return this.f63109y;
    }

    /* renamed from: n */
    public int m52017n() {
        return this.f63104t;
    }

    /* renamed from: o */
    public CharSequence m52018o() {
        return this.f63103s;
    }

    /* renamed from: p */
    public CharSequence m52019p() {
        return this.f63100p;
    }

    /* renamed from: q */
    public int m52020q() {
        TextView textView = this.f63102r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: r */
    public ColorStateList m52021r() {
        TextView textView = this.f63102r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* renamed from: s */
    public CharSequence m52022s() {
        return this.f63107w;
    }

    /* renamed from: t */
    public View m52023t() {
        return this.f63109y;
    }

    /* renamed from: u */
    public int m52024u() {
        TextView textView = this.f63109y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: v */
    public final int m52025v(boolean z14, int i14, int i15) {
        return z14 ? this.f63091g.getResources().getDimensionPixelSize(i14) : i15;
    }

    /* renamed from: w */
    public void m52026w() {
        this.f63100p = null;
        m52011h();
        if (this.f63098n == 1) {
            if (!this.f63108x || TextUtils.isEmpty(this.f63107w)) {
                this.f63099o = 0;
            } else {
                this.f63099o = 2;
            }
        }
        m52007S(this.f63098n, this.f63099o, m52004P(this.f63102r, ""));
    }

    /* renamed from: x */
    public void m52027x() {
        m52011h();
        int i14 = this.f63098n;
        if (i14 == 2) {
            this.f63099o = 0;
        }
        m52007S(i14, this.f63099o, m52004P(this.f63109y, ""));
    }

    /* renamed from: y */
    public final boolean m52028y(int i14) {
        return (i14 != 1 || this.f63102r == null || TextUtils.isEmpty(this.f63100p)) ? false : true;
    }

    /* renamed from: z */
    public boolean m52029z(int i14) {
        return i14 == 0 || i14 == 1;
    }
}
