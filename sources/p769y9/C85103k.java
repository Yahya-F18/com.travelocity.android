package p769y9;

import android.graphics.PointF;
import java.util.List;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: PointKeyframeAnimation.java */
/* renamed from: y9.k */
/* loaded from: classes12.dex */
public class C85103k extends AbstractC85099g<PointF> {

    /* renamed from: i */
    public final PointF f350356i;

    public C85103k(List<C36308a<PointF>> list) {
        super(list);
        this.f350356i = new PointF();
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo267553i(C36308a<PointF> c36308a, float f14) {
        return mo267554j(c36308a, f14, f14, f14);
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo267554j(C36308a<PointF> c36308a, float f14, float f15, float f16) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = c36308a.f139356b;
        if (pointF3 == null || (pointF = c36308a.f139357c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        C36310c<A> c36310c = this.f350327e;
        if (c36310c != 0 && (pointF2 = (PointF) c36310c.m108602b(c36308a.f139361g, c36308a.f139362h.floatValue(), pointF4, pointF5, f14, m267549e(), m267550f())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.f350356i;
        float f17 = pointF4.x;
        float f18 = f17 + (f15 * (pointF5.x - f17));
        float f19 = pointF4.y;
        pointF6.set(f18, f19 + (f16 * (pointF5.y - f19)));
        return this.f350356i;
    }
}
