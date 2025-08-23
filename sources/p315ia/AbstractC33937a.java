package p315ia;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: BaseLottieAnimator.java */
/* renamed from: ia.a */
/* loaded from: classes12.dex */
public abstract class AbstractC33937a extends ValueAnimator {

    /* renamed from: d */
    public final Set<ValueAnimator.AnimatorUpdateListener> f128731d = new CopyOnWriteArraySet();

    /* renamed from: e */
    public final Set<Animator.AnimatorListener> f128732e = new CopyOnWriteArraySet();

    /* renamed from: f */
    public final Set<Animator.AnimatorPauseListener> f128733f = new CopyOnWriteArraySet();

    /* renamed from: a */
    public void mo100953a() {
        Iterator<Animator.AnimatorListener> it = this.f128732e.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.f128732e.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f128733f.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f128731d.add(animatorUpdateListener);
    }

    /* renamed from: c */
    public void m100954c(boolean z14) {
        Iterator<Animator.AnimatorListener> it = this.f128732e.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z14);
        }
    }

    /* renamed from: d */
    public void m100955d() {
        Iterator<Animator.AnimatorPauseListener> it = this.f128733f.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    /* renamed from: e */
    public void m100956e() {
        Iterator<Animator.AnimatorListener> it = this.f128732e.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    /* renamed from: f */
    public void m100957f() {
        Iterator<Animator.AnimatorPauseListener> it = this.f128733f.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }

    /* renamed from: g */
    public void m100958g(boolean z14) {
        Iterator<Animator.AnimatorListener> it = this.f128732e.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z14);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    /* renamed from: h */
    public void m100959h() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.f128731d.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f128732e.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f128731d.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.f128732e.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f128733f.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f128731d.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j14) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j14) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
