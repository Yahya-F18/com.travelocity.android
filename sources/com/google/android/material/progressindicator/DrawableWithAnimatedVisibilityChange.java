package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import hl3.C32369a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p203e8.AbstractC24302b;
import ul3.AbstractC75962b;
import ul3.C75961a;

/* loaded from: classes10.dex */
abstract class DrawableWithAnimatedVisibilityChange extends Drawable implements Animatable {

    /* renamed from: r */
    public static final Property<DrawableWithAnimatedVisibilityChange, Float> f62479r = new C18994c(Float.class, "growFraction");

    /* renamed from: d */
    public final Context f62480d;

    /* renamed from: e */
    public final AbstractC75962b f62481e;

    /* renamed from: g */
    public ValueAnimator f62483g;

    /* renamed from: h */
    public ValueAnimator f62484h;

    /* renamed from: i */
    public boolean f62485i;

    /* renamed from: j */
    public boolean f62486j;

    /* renamed from: k */
    public float f62487k;

    /* renamed from: l */
    public List<AbstractC24302b> f62488l;

    /* renamed from: m */
    public AbstractC24302b f62489m;

    /* renamed from: n */
    public boolean f62490n;

    /* renamed from: o */
    public float f62491o;

    /* renamed from: q */
    public int f62493q;

    /* renamed from: p */
    public final Paint f62492p = new Paint();

    /* renamed from: f */
    public C75961a f62482f = new C75961a();

    /* renamed from: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$a */
    public class C18992a extends AnimatorListenerAdapter {
        public C18992a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            DrawableWithAnimatedVisibilityChange.this.m51207f();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$b */
    public class C18993b extends AnimatorListenerAdapter {
        public C18993b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            DrawableWithAnimatedVisibilityChange.super.setVisible(false, false);
            DrawableWithAnimatedVisibilityChange.this.m51206e();
        }
    }

    /* renamed from: com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange$c */
    public class C18994c extends Property<DrawableWithAnimatedVisibilityChange, Float> {
        public C18994c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
            return Float.valueOf(drawableWithAnimatedVisibilityChange.m51209h());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange, Float f14) {
            drawableWithAnimatedVisibilityChange.m51211n(f14.floatValue());
        }
    }

    public DrawableWithAnimatedVisibilityChange(@NonNull Context context, @NonNull AbstractC75962b abstractC75962b) {
        this.f62480d = context;
        this.f62481e = abstractC75962b;
        setAlpha(SuggestionResultType.REGION);
    }

    /* renamed from: d */
    public final void m51205d(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z14 = this.f62490n;
        this.f62490n = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f62490n = z14;
    }

    /* renamed from: e */
    public final void m51206e() {
        AbstractC24302b abstractC24302b = this.f62489m;
        if (abstractC24302b != null) {
            abstractC24302b.mo50424b(this);
        }
        List<AbstractC24302b> list = this.f62488l;
        if (list == null || this.f62490n) {
            return;
        }
        Iterator<AbstractC24302b> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo50424b(this);
        }
    }

    /* renamed from: f */
    public final void m51207f() {
        AbstractC24302b abstractC24302b = this.f62489m;
        if (abstractC24302b != null) {
            abstractC24302b.mo50425c(this);
        }
        List<AbstractC24302b> list = this.f62488l;
        if (list == null || this.f62490n) {
            return;
        }
        Iterator<AbstractC24302b> it = list.iterator();
        while (it.hasNext()) {
            it.next().mo50425c(this);
        }
    }

    /* renamed from: g */
    public final void m51208g(@NonNull ValueAnimator... valueAnimatorArr) {
        boolean z14 = this.f62490n;
        this.f62490n = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f62490n = z14;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f62493q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public float m51209h() {
        if (this.f62481e.m238002b() || this.f62481e.m238001a()) {
            return (this.f62486j || this.f62485i) ? this.f62487k : this.f62491o;
        }
        return 1.0f;
    }

    /* renamed from: i */
    public boolean mo51187i() {
        return mo51191q(false, false, false);
    }

    public boolean isRunning() {
        return mo51189k() || mo51188j();
    }

    /* renamed from: j */
    public boolean mo51188j() {
        ValueAnimator valueAnimator = this.f62484h;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f62486j;
    }

    /* renamed from: k */
    public boolean mo51189k() {
        ValueAnimator valueAnimator = this.f62483g;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f62485i;
    }

    /* renamed from: l */
    public final void m51210l() {
        if (this.f62483g == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f62479r, 0.0f, 1.0f);
            this.f62483g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f62483g.setInterpolator(C32369a.f121741b);
            m51213p(this.f62483g);
        }
        if (this.f62484h == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f62479r, 1.0f, 0.0f);
            this.f62484h = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f62484h.setInterpolator(C32369a.f121741b);
            m51212o(this.f62484h);
        }
    }

    /* renamed from: m */
    public void mo51190m(@NonNull AbstractC24302b abstractC24302b) {
        if (this.f62488l == null) {
            this.f62488l = new ArrayList();
        }
        if (this.f62488l.contains(abstractC24302b)) {
            return;
        }
        this.f62488l.add(abstractC24302b);
    }

    /* renamed from: n */
    public void m51211n(float f14) {
        if (this.f62491o != f14) {
            this.f62491o = f14;
            invalidateSelf();
        }
    }

    /* renamed from: o */
    public final void m51212o(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f62484h;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f62484h = valueAnimator;
        valueAnimator.addListener(new C18993b());
    }

    /* renamed from: p */
    public final void m51213p(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f62483g;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f62483g = valueAnimator;
        valueAnimator.addListener(new C18992a());
    }

    /* renamed from: q */
    public boolean mo51191q(boolean z14, boolean z15, boolean z16) {
        return mo51192r(z14, z15, z16 && this.f62482f.m238000a(this.f62480d.getContentResolver()) > 0.0f);
    }

    /* renamed from: r */
    public boolean mo51192r(boolean z14, boolean z15, boolean z16) {
        m51210l();
        if (!isVisible() && !z14) {
            return false;
        }
        ValueAnimator valueAnimator = z14 ? this.f62483g : this.f62484h;
        ValueAnimator valueAnimator2 = z14 ? this.f62484h : this.f62483g;
        if (!z16) {
            if (valueAnimator2.isRunning()) {
                m51205d(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                m51208g(valueAnimator);
            }
            return super.setVisible(z14, false);
        }
        if (z16 && valueAnimator.isRunning()) {
            return false;
        }
        boolean z17 = !z14 || super.setVisible(z14, false);
        if (!(z14 ? this.f62481e.m238002b() : this.f62481e.m238001a())) {
            m51208g(valueAnimator);
            return z17;
        }
        if (z15 || !valueAnimator.isPaused()) {
            valueAnimator.start();
            return z17;
        }
        valueAnimator.resume();
        return z17;
    }

    /* renamed from: s */
    public boolean mo51193s(@NonNull AbstractC24302b abstractC24302b) {
        List<AbstractC24302b> list = this.f62488l;
        if (list == null || !list.contains(abstractC24302b)) {
            return false;
        }
        this.f62488l.remove(abstractC24302b);
        if (!this.f62488l.isEmpty()) {
            return true;
        }
        this.f62488l = null;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f62493q = i14;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f62492p.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z14, boolean z15) {
        return mo51191q(z14, z15, true);
    }

    public void start() {
        mo51192r(true, true, false);
    }

    public void stop() {
        mo51192r(false, true, false);
    }
}
