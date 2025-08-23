package p769y9;

import java.util.List;
import p315ia.C33943g;
import p341ja.C36308a;
import p341ja.C36310c;
import p341ja.C36311d;

/* compiled from: ScaleKeyframeAnimation.java */
/* renamed from: y9.l */
/* loaded from: classes12.dex */
public class C85104l extends AbstractC85099g<C36311d> {

    /* renamed from: i */
    public final C36311d f350357i;

    public C85104l(List<C36308a<C36311d>> list) {
        super(list);
        this.f350357i = new C36311d();
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C36311d mo267553i(C36308a<C36311d> c36308a, float f14) {
        C36311d c36311d;
        float f15;
        C36311d c36311d2 = c36308a.f139356b;
        if (c36311d2 == null || (c36311d = c36308a.f139357c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C36311d c36311d3 = c36311d2;
        C36311d c36311d4 = c36311d;
        C36310c<A> c36310c = this.f350327e;
        if (c36310c != 0) {
            f15 = f14;
            C36311d c36311d5 = (C36311d) c36310c.m108602b(c36308a.f139361g, c36308a.f139362h.floatValue(), c36311d3, c36311d4, f15, m267549e(), m267550f());
            if (c36311d5 != null) {
                return c36311d5;
            }
        } else {
            f15 = f14;
        }
        this.f350357i.m108607d(C33943g.m101001i(c36311d3.m108605b(), c36311d4.m108605b(), f15), C33943g.m101001i(c36311d3.m108606c(), c36311d4.m108606c(), f15));
        return this.f350357i;
    }
}
