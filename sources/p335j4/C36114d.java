package p335j4;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import com.expedia.p125lx.common.MapConstants;
import p335j4.AbstractC36112b;

/* compiled from: SpringAnimation.java */
/* renamed from: j4.d */
/* loaded from: classes.dex */
public final class C36114d extends AbstractC36112b<C36114d> {

    /* renamed from: A */
    public C36115e f138569A;

    /* renamed from: B */
    public float f138570B;

    /* renamed from: C */
    public boolean f138571C;

    public <K> C36114d(K k14, AbstractC36113c<K> abstractC36113c) {
        super(k14, abstractC36113c);
        this.f138569A = null;
        this.f138570B = Float.MAX_VALUE;
        this.f138571C = false;
    }

    @Override // p335j4.AbstractC36112b
    /* renamed from: i */
    public void mo108099i() {
        m108135o();
        this.f138569A.m108144g(m108095d());
        super.mo108099i();
    }

    @Override // p335j4.AbstractC36112b
    /* renamed from: k */
    public boolean mo108101k(long j14) {
        if (this.f138571C) {
            float f14 = this.f138570B;
            if (f14 != Float.MAX_VALUE) {
                this.f138569A.m108142e(f14);
                this.f138570B = Float.MAX_VALUE;
            }
            this.f138555b = this.f138569A.m108138a();
            this.f138554a = 0.0f;
            this.f138571C = false;
            return true;
        }
        if (this.f138570B != Float.MAX_VALUE) {
            this.f138569A.m108138a();
            long j15 = j14 / 2;
            AbstractC36112b.o oVarM108145h = this.f138569A.m108145h(this.f138555b, this.f138554a, j15);
            this.f138569A.m108142e(this.f138570B);
            this.f138570B = Float.MAX_VALUE;
            AbstractC36112b.o oVarM108145h2 = this.f138569A.m108145h(oVarM108145h.f138566a, oVarM108145h.f138567b, j15);
            this.f138555b = oVarM108145h2.f138566a;
            this.f138554a = oVarM108145h2.f138567b;
        } else {
            AbstractC36112b.o oVarM108145h3 = this.f138569A.m108145h(this.f138555b, this.f138554a, j14);
            this.f138555b = oVarM108145h3.f138566a;
            this.f138554a = oVarM108145h3.f138567b;
        }
        float fMax = Math.max(this.f138555b, this.f138561h);
        this.f138555b = fMax;
        float fMin = Math.min(fMax, this.f138560g);
        this.f138555b = fMin;
        if (!m108134n(fMin, this.f138554a)) {
            return false;
        }
        this.f138555b = this.f138569A.m108138a();
        this.f138554a = 0.0f;
        return true;
    }

    /* renamed from: l */
    public void m108132l(float f14) {
        if (m108096e()) {
            this.f138570B = f14;
            return;
        }
        if (this.f138569A == null) {
            this.f138569A = new C36115e(f14);
        }
        this.f138569A.m108142e(f14);
        mo108099i();
    }

    /* renamed from: m */
    public boolean m108133m() {
        return this.f138569A.f138573b > MapConstants.DEFAULT_COORDINATE;
    }

    /* renamed from: n */
    public boolean m108134n(float f14, float f15) {
        return this.f138569A.m108140c(f14, f15);
    }

    /* renamed from: o */
    public final void m108135o() {
        C36115e c36115e = this.f138569A;
        if (c36115e == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM108138a = c36115e.m108138a();
        if (dM108138a > this.f138560g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM108138a < this.f138561h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    /* renamed from: p */
    public C36114d m108136p(C36115e c36115e) {
        this.f138569A = c36115e;
        return this;
    }

    /* renamed from: q */
    public void m108137q() {
        if (!m108133m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f138559f) {
            this.f138571C = true;
        }
    }
}
