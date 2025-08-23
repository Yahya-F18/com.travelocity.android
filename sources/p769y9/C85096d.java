package p769y9;

import java.util.List;
import p315ia.C33943g;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: FloatKeyframeAnimation.java */
/* renamed from: y9.d */
/* loaded from: classes12.dex */
public class C85096d extends AbstractC85099g<Float> {
    public C85096d(List<C36308a<Float>> list) {
        super(list);
    }

    /* renamed from: p */
    public float m267575p() {
        return m267576q(m267546b(), m267548d());
    }

    /* renamed from: q */
    public float m267576q(C36308a<Float> c36308a, float f14) {
        float f15;
        if (c36308a.f139356b == null || c36308a.f139357c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C36310c<A> c36310c = this.f350327e;
        if (c36310c != 0) {
            f15 = f14;
            Float f16 = (Float) c36310c.m108602b(c36308a.f139361g, c36308a.f139362h.floatValue(), c36308a.f139356b, c36308a.f139357c, f15, m267549e(), m267550f());
            if (f16 != null) {
                return f16.floatValue();
            }
        } else {
            f15 = f14;
        }
        return C33943g.m101001i(c36308a.m108590g(), c36308a.m108587d(), f15);
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float mo267553i(C36308a<Float> c36308a, float f14) {
        return Float.valueOf(m267576q(c36308a, f14));
    }
}
