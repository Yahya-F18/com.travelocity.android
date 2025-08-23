package hl3;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;

/* compiled from: MotionTiming.java */
/* renamed from: hl3.i */
/* loaded from: classes10.dex */
public class C32377i {

    /* renamed from: a */
    public long f121755a;

    /* renamed from: b */
    public long f121756b;

    /* renamed from: c */
    public TimeInterpolator f121757c;

    /* renamed from: d */
    public int f121758d;

    /* renamed from: e */
    public int f121759e;

    public C32377i(long j14, long j15) {
        this.f121757c = null;
        this.f121758d = 0;
        this.f121759e = 1;
        this.f121755a = j14;
        this.f121756b = j15;
    }

    @NonNull
    /* renamed from: b */
    public static C32377i m95849b(@NonNull ValueAnimator valueAnimator) {
        C32377i c32377i = new C32377i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), m95850f(valueAnimator));
        c32377i.f121758d = valueAnimator.getRepeatCount();
        c32377i.f121759e = valueAnimator.getRepeatMode();
        return c32377i;
    }

    /* renamed from: f */
    public static TimeInterpolator m95850f(@NonNull ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? C32369a.f121741b : interpolator instanceof AccelerateInterpolator ? C32369a.f121742c : interpolator instanceof DecelerateInterpolator ? C32369a.f121743d : interpolator;
    }

    /* renamed from: a */
    public void m95851a(@NonNull Animator animator) {
        animator.setStartDelay(m95852c());
        animator.setDuration(m95853d());
        animator.setInterpolator(m95854e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(m95855g());
            valueAnimator.setRepeatMode(m95856h());
        }
    }

    /* renamed from: c */
    public long m95852c() {
        return this.f121755a;
    }

    /* renamed from: d */
    public long m95853d() {
        return this.f121756b;
    }

    /* renamed from: e */
    public TimeInterpolator m95854e() {
        TimeInterpolator timeInterpolator = this.f121757c;
        return timeInterpolator != null ? timeInterpolator : C32369a.f121741b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C32377i)) {
            return false;
        }
        C32377i c32377i = (C32377i) obj;
        if (m95852c() == c32377i.m95852c() && m95853d() == c32377i.m95853d() && m95855g() == c32377i.m95855g() && m95856h() == c32377i.m95856h()) {
            return m95854e().getClass().equals(c32377i.m95854e().getClass());
        }
        return false;
    }

    /* renamed from: g */
    public int m95855g() {
        return this.f121758d;
    }

    /* renamed from: h */
    public int m95856h() {
        return this.f121759e;
    }

    public int hashCode() {
        return (((((((((int) (m95852c() ^ (m95852c() >>> 32))) * 31) + ((int) (m95853d() ^ (m95853d() >>> 32)))) * 31) + m95854e().getClass().hashCode()) * 31) + m95855g()) * 31) + m95856h();
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m95852c() + " duration: " + m95853d() + " interpolator: " + m95854e().getClass() + " repeatCount: " + m95855g() + " repeatMode: " + m95856h() + "}\n";
    }

    public C32377i(long j14, long j15, @NonNull TimeInterpolator timeInterpolator) {
        this.f121758d = 0;
        this.f121759e = 1;
        this.f121755a = j14;
        this.f121756b = j15;
        this.f121757c = timeInterpolator;
    }
}
