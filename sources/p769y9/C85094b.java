package p769y9;

import java.util.List;
import p315ia.C33938b;
import p315ia.C33943g;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: ColorKeyframeAnimation.java */
/* renamed from: y9.b */
/* loaded from: classes12.dex */
public class C85094b extends AbstractC85099g<Integer> {
    public C85094b(List<C36308a<Integer>> list) {
        super(list);
    }

    /* renamed from: p */
    public int m267565p() {
        return m267566q(m267546b(), m267548d());
    }

    /* renamed from: q */
    public int m267566q(C36308a<Integer> c36308a, float f14) {
        float f15;
        if (c36308a.f139356b == null || c36308a.f139357c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C36310c<A> c36310c = this.f350327e;
        if (c36310c != 0) {
            f15 = f14;
            Integer num = (Integer) c36310c.m108602b(c36308a.f139361g, c36308a.f139362h.floatValue(), c36308a.f139356b, c36308a.f139357c, f15, m267549e(), m267550f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f15 = f14;
        }
        return C33938b.m100962c(C33943g.m100994b(f15, 0.0f, 1.0f), c36308a.f139356b.intValue(), c36308a.f139357c.intValue());
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer mo267553i(C36308a<Integer> c36308a, float f14) {
        return Integer.valueOf(m267566q(c36308a, f14));
    }
}
