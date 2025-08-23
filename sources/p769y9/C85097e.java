package p769y9;

import java.util.List;
import p174da.C21392d;
import p341ja.C36308a;

/* compiled from: GradientColorKeyframeAnimation.java */
/* renamed from: y9.e */
/* loaded from: classes12.dex */
public class C85097e extends AbstractC85099g<C21392d> {

    /* renamed from: i */
    public final C21392d f350346i;

    public C85097e(List<C36308a<C21392d>> list) {
        super(list);
        C21392d c21392d = list.get(0).f139356b;
        int iM62785e = c21392d != null ? c21392d.m62785e() : 0;
        this.f350346i = new C21392d(new float[iM62785e], new int[iM62785e]);
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C21392d mo267553i(C36308a<C21392d> c36308a, float f14) {
        this.f350346i.m62786f(c36308a.f139356b, c36308a.f139357c, f14);
        return this.f350346i;
    }
}
