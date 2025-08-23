package ul3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import java.util.Arrays;
import nl3.C55414a;
import p203e8.AbstractC24302b;
import p203e8.C24303c;

/* compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
/* renamed from: ul3.e */
/* loaded from: classes10.dex */
public final class C75965e extends AbstractC75963c<ObjectAnimator> {

    /* renamed from: l */
    public static final int[] f307841l = {533, 567, 850, 750};

    /* renamed from: m */
    public static final int[] f307842m = {1267, 1000, 333, 0};

    /* renamed from: n */
    public static final Property<C75965e, Float> f307843n = new c(Float.class, "animationFraction");

    /* renamed from: d */
    public ObjectAnimator f307844d;

    /* renamed from: e */
    public ObjectAnimator f307845e;

    /* renamed from: f */
    public final Interpolator[] f307846f;

    /* renamed from: g */
    public final AbstractC75962b f307847g;

    /* renamed from: h */
    public int f307848h;

    /* renamed from: i */
    public boolean f307849i;

    /* renamed from: j */
    public float f307850j;

    /* renamed from: k */
    public AbstractC24302b f307851k;

    /* compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    /* renamed from: ul3.e$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C75965e c75965e = C75965e.this;
            c75965e.f307848h = (c75965e.f307848h + 1) % C75965e.this.f307847g.f307826c.length;
            C75965e.this.f307849i = true;
        }
    }

    /* compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    /* renamed from: ul3.e$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C75965e.this.mo238006a();
            C75965e c75965e = C75965e.this;
            AbstractC24302b abstractC24302b = c75965e.f307851k;
            if (abstractC24302b != null) {
                abstractC24302b.mo50424b(c75965e.f307830a);
            }
        }
    }

    /* compiled from: LinearIndeterminateDisjointAnimatorDelegate.java */
    /* renamed from: ul3.e$c */
    public class c extends Property<C75965e, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C75965e c75965e) {
            return Float.valueOf(c75965e.m238032n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C75965e c75965e, Float f14) {
            c75965e.m238037r(f14.floatValue());
        }
    }

    public C75965e(@NonNull Context context, @NonNull C75966f c75966f) {
        super(2);
        this.f307848h = 0;
        this.f307851k = null;
        this.f307847g = c75966f;
        this.f307846f = new Interpolator[]{C24303c.m71720a(context, C18818R.anim.linear_indeterminate_line1_head_interpolator), C24303c.m71720a(context, C18818R.anim.linear_indeterminate_line1_tail_interpolator), C24303c.m71720a(context, C18818R.anim.linear_indeterminate_line2_head_interpolator), C24303c.m71720a(context, C18818R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m238032n() {
        return this.f307850j;
    }

    /* renamed from: o */
    private void m238033o() {
        if (this.f307844d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f307843n, 0.0f, 1.0f);
            this.f307844d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f307844d.setInterpolator(null);
            this.f307844d.setRepeatCount(-1);
            this.f307844d.addListener(new a());
        }
        if (this.f307845e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f307843n, 1.0f);
            this.f307845e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f307845e.setInterpolator(null);
            this.f307845e.addListener(new b());
        }
    }

    /* renamed from: p */
    private void m238034p() {
        if (this.f307849i) {
            Arrays.fill(this.f307832c, C55414a.m172598a(this.f307847g.f307826c[this.f307848h], this.f307830a.getAlpha()));
            this.f307849i = false;
        }
    }

    /* renamed from: s */
    private void m238035s(int i14) {
        for (int i15 = 0; i15 < 4; i15++) {
            this.f307831b[i15] = Math.max(0.0f, Math.min(1.0f, this.f307846f[i15].getInterpolation(m238007b(i14, f307842m[i15], f307841l[i15]))));
        }
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: a */
    public void mo238006a() {
        ObjectAnimator objectAnimator = this.f307844d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: c */
    public void mo238008c() {
        m238036q();
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: d */
    public void mo238009d(@NonNull AbstractC24302b abstractC24302b) {
        this.f307851k = abstractC24302b;
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: f */
    public void mo238011f() {
        ObjectAnimator objectAnimator = this.f307845e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo238006a();
        if (this.f307830a.isVisible()) {
            this.f307845e.setFloatValues(this.f307850j, 1.0f);
            this.f307845e.setDuration((long) ((1.0f - this.f307850j) * 1800.0f));
            this.f307845e.start();
        }
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: g */
    public void mo238012g() {
        m238033o();
        m238036q();
        this.f307844d.start();
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: h */
    public void mo238013h() {
        this.f307851k = null;
    }

    /* renamed from: q */
    public void m238036q() {
        this.f307848h = 0;
        int iM172598a = C55414a.m172598a(this.f307847g.f307826c[0], this.f307830a.getAlpha());
        int[] iArr = this.f307832c;
        iArr[0] = iM172598a;
        iArr[1] = iM172598a;
    }

    /* renamed from: r */
    public void m238037r(float f14) {
        this.f307850j = f14;
        m238035s((int) (f14 * 1800.0f));
        m238034p();
        this.f307830a.invalidateSelf();
    }
}
