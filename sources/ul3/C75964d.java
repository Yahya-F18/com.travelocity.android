package ul3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import java.util.Arrays;
import nl3.C55414a;
import p203e8.AbstractC24302b;
import p631u4.C74757b;

/* compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
/* renamed from: ul3.d */
/* loaded from: classes10.dex */
public final class C75964d extends AbstractC75963c<ObjectAnimator> {

    /* renamed from: j */
    public static final Property<C75964d, Float> f307833j = new b(Float.class, "animationFraction");

    /* renamed from: d */
    public ObjectAnimator f307834d;

    /* renamed from: e */
    public C74757b f307835e;

    /* renamed from: f */
    public final AbstractC75962b f307836f;

    /* renamed from: g */
    public int f307837g;

    /* renamed from: h */
    public boolean f307838h;

    /* renamed from: i */
    public float f307839i;

    /* compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    /* renamed from: ul3.d$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C75964d c75964d = C75964d.this;
            c75964d.f307837g = (c75964d.f307837g + 1) % C75964d.this.f307836f.f307826c.length;
            C75964d.this.f307838h = true;
        }
    }

    /* compiled from: LinearIndeterminateContiguousAnimatorDelegate.java */
    /* renamed from: ul3.d$b */
    public class b extends Property<C75964d, Float> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C75964d c75964d) {
            return Float.valueOf(c75964d.m238019n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C75964d c75964d, Float f14) {
            c75964d.m238023r(f14.floatValue());
        }
    }

    public C75964d(@NonNull C75966f c75966f) {
        super(3);
        this.f307837g = 1;
        this.f307836f = c75966f;
        this.f307835e = new C74757b();
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: a */
    public void mo238006a() {
        ObjectAnimator objectAnimator = this.f307834d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: c */
    public void mo238008c() {
        m238022q();
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: g */
    public void mo238012g() {
        m238020o();
        m238022q();
        this.f307834d.start();
    }

    /* renamed from: n */
    public final float m238019n() {
        return this.f307839i;
    }

    /* renamed from: o */
    public final void m238020o() {
        if (this.f307834d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f307833j, 0.0f, 1.0f);
            this.f307834d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f307834d.setInterpolator(null);
            this.f307834d.setRepeatCount(-1);
            this.f307834d.addListener(new a());
        }
    }

    /* renamed from: p */
    public final void m238021p() {
        if (!this.f307838h || this.f307831b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f307832c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = C55414a.m172598a(this.f307836f.f307826c[this.f307837g], this.f307830a.getAlpha());
        this.f307838h = false;
    }

    /* renamed from: q */
    public void m238022q() {
        this.f307838h = true;
        this.f307837g = 1;
        Arrays.fill(this.f307832c, C55414a.m172598a(this.f307836f.f307826c[0], this.f307830a.getAlpha()));
    }

    /* renamed from: r */
    public void m238023r(float f14) {
        this.f307839i = f14;
        m238024s((int) (f14 * 333.0f));
        m238021p();
        this.f307830a.invalidateSelf();
    }

    /* renamed from: s */
    public final void m238024s(int i14) {
        this.f307831b[0] = 0.0f;
        float fM238007b = m238007b(i14, 0, 667);
        float[] fArr = this.f307831b;
        float interpolation = this.f307835e.getInterpolation(fM238007b);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f307831b;
        float interpolation2 = this.f307835e.getInterpolation(fM238007b + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f307831b[5] = 1.0f;
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: f */
    public void mo238011f() {
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: h */
    public void mo238013h() {
    }

    @Override // ul3.AbstractC75963c
    /* renamed from: d */
    public void mo238009d(AbstractC24302b abstractC24302b) {
    }
}
