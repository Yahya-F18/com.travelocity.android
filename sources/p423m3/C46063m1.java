package p423m3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* compiled from: ViewPropertyAnimatorCompat.java */
/* renamed from: m3.m1 */
/* loaded from: classes.dex */
public final class C46063m1 {

    /* renamed from: a */
    public final WeakReference<View> f185025a;

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* renamed from: m3.m1$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC46067n1 f185026d;

        /* renamed from: e */
        public final /* synthetic */ View f185027e;

        public a(InterfaceC46067n1 interfaceC46067n1, View view) {
            this.f185026d = interfaceC46067n1;
            this.f185027e = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f185026d.mo5333a(this.f185027e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f185026d.mo4978b(this.f185027e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f185026d.mo4979c(this.f185027e);
        }
    }

    public C46063m1(View view) {
        this.f185025a = new WeakReference<>(view);
    }

    @NonNull
    /* renamed from: b */
    public C46063m1 m145331b(float f14) {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().alpha(f14);
        }
        return this;
    }

    /* renamed from: c */
    public void m145332c() {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* renamed from: d */
    public long m145333d() {
        View view = this.f185025a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    @NonNull
    /* renamed from: e */
    public C46063m1 m145334e(long j14) {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().setDuration(j14);
        }
        return this;
    }

    @NonNull
    /* renamed from: f */
    public C46063m1 m145335f(Interpolator interpolator) {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    @NonNull
    /* renamed from: g */
    public C46063m1 m145336g(InterfaceC46067n1 interfaceC46067n1) {
        View view = this.f185025a.get();
        if (view != null) {
            m145337h(view, interfaceC46067n1);
        }
        return this;
    }

    /* renamed from: h */
    public final void m145337h(View view, InterfaceC46067n1 interfaceC46067n1) {
        if (interfaceC46067n1 != null) {
            view.animate().setListener(new a(interfaceC46067n1, view));
        } else {
            view.animate().setListener(null);
        }
    }

    @NonNull
    /* renamed from: i */
    public C46063m1 m145338i(long j14) {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().setStartDelay(j14);
        }
        return this;
    }

    @NonNull
    /* renamed from: j */
    public C46063m1 m145339j(final InterfaceC46075p1 interfaceC46075p1) {
        final View view = this.f185025a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC46075p1 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: m3.l1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC46075p1.mo5129a(view);
                }
            } : null);
        }
        return this;
    }

    /* renamed from: k */
    public void m145340k() {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    @NonNull
    /* renamed from: l */
    public C46063m1 m145341l(float f14) {
        View view = this.f185025a.get();
        if (view != null) {
            view.animate().translationY(f14);
        }
        return this;
    }
}
