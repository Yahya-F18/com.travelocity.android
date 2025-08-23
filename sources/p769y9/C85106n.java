package p769y9;

import android.graphics.PointF;
import java.util.Collections;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: SplitDimensionPathKeyframeAnimation.java */
/* renamed from: y9.n */
/* loaded from: classes12.dex */
public class C85106n extends AbstractC85093a<PointF, PointF> {

    /* renamed from: i */
    public final PointF f350361i;

    /* renamed from: j */
    public final PointF f350362j;

    /* renamed from: k */
    public final AbstractC85093a<Float, Float> f350363k;

    /* renamed from: l */
    public final AbstractC85093a<Float, Float> f350364l;

    /* renamed from: m */
    public C36310c<Float> f350365m;

    /* renamed from: n */
    public C36310c<Float> f350366n;

    public C85106n(AbstractC85093a<Float, Float> abstractC85093a, AbstractC85093a<Float, Float> abstractC85093a2) {
        super(Collections.EMPTY_LIST);
        this.f350361i = new PointF();
        this.f350362j = new PointF();
        this.f350363k = abstractC85093a;
        this.f350364l = abstractC85093a2;
        mo267557m(m267550f());
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: m */
    public void mo267557m(float f14) {
        this.f350363k.mo267557m(f14);
        this.f350364l.mo267557m(f14);
        this.f350361i.set(this.f350363k.mo267552h().floatValue(), this.f350364l.mo267552h().floatValue());
        for (int i14 = 0; i14 < this.f350323a.size(); i14++) {
            this.f350323a.get(i14).mo71954f();
        }
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo267552h() {
        return mo267553i(null, 0.0f);
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo267553i(C36308a<PointF> c36308a, float f14) {
        float f15;
        Float fM108602b;
        C36308a<Float> c36308aM267546b;
        C36308a<Float> c36308aM267546b2;
        Float fM108602b2 = null;
        if (this.f350365m == null || (c36308aM267546b2 = this.f350363k.m267546b()) == null) {
            f15 = f14;
            fM108602b = null;
        } else {
            float fM267548d = this.f350363k.m267548d();
            Float f16 = c36308aM267546b2.f139362h;
            C36310c<Float> c36310c = this.f350365m;
            float f17 = c36308aM267546b2.f139361g;
            f15 = f14;
            fM108602b = c36310c.m108602b(f17, f16 == null ? f17 : f16.floatValue(), c36308aM267546b2.f139356b, c36308aM267546b2.f139357c, f14, f14, fM267548d);
        }
        if (this.f350366n != null && (c36308aM267546b = this.f350364l.m267546b()) != null) {
            float fM267548d2 = this.f350364l.m267548d();
            Float f18 = c36308aM267546b.f139362h;
            C36310c<Float> c36310c2 = this.f350366n;
            float f19 = c36308aM267546b.f139361g;
            fM108602b2 = c36310c2.m108602b(f19, f18 == null ? f19 : f18.floatValue(), c36308aM267546b.f139356b, c36308aM267546b.f139357c, f15, f15, fM267548d2);
        }
        if (fM108602b == null) {
            this.f350362j.set(this.f350361i.x, 0.0f);
        } else {
            this.f350362j.set(fM108602b.floatValue(), 0.0f);
        }
        if (fM108602b2 == null) {
            PointF pointF = this.f350362j;
            pointF.set(pointF.x, this.f350361i.y);
        } else {
            PointF pointF2 = this.f350362j;
            pointF2.set(pointF2.x, fM108602b2.floatValue());
        }
        return this.f350362j;
    }

    /* renamed from: r */
    public void m267595r(C36310c<Float> c36310c) {
        C36310c<Float> c36310c2 = this.f350365m;
        if (c36310c2 != null) {
            c36310c2.m108603c(null);
        }
        this.f350365m = c36310c;
        if (c36310c != null) {
            c36310c.m108603c(this);
        }
    }

    /* renamed from: s */
    public void m267596s(C36310c<Float> c36310c) {
        C36310c<Float> c36310c2 = this.f350366n;
        if (c36310c2 != null) {
            c36310c2.m108603c(null);
        }
        this.f350366n = c36310c;
        if (c36310c != null) {
            c36310c.m108603c(this);
        }
    }
}
