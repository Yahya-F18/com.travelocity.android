package p769y9;

import android.graphics.Path;
import java.util.List;
import p174da.C21402n;
import p315ia.C33943g;
import p341ja.C36308a;
import p732x9.InterfaceC81846s;

/* compiled from: ShapeKeyframeAnimation.java */
/* renamed from: y9.m */
/* loaded from: classes12.dex */
public class C85105m extends AbstractC85093a<C21402n, Path> {

    /* renamed from: i */
    public final C21402n f350358i;

    /* renamed from: j */
    public final Path f350359j;

    /* renamed from: k */
    public List<InterfaceC81846s> f350360k;

    public C85105m(List<C36308a<C21402n>> list) {
        super(list);
        this.f350358i = new C21402n();
        this.f350359j = new Path();
    }

    @Override // p769y9.AbstractC85093a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path mo267553i(C36308a<C21402n> c36308a, float f14) {
        this.f350358i.m62846c(c36308a.f139356b, c36308a.f139357c, f14);
        C21402n c21402nMo259240b = this.f350358i;
        List<InterfaceC81846s> list = this.f350360k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c21402nMo259240b = this.f350360k.get(size).mo259240b(c21402nMo259240b);
            }
        }
        C33943g.m101000h(c21402nMo259240b, this.f350359j);
        return this.f350359j;
    }

    /* renamed from: q */
    public void m267592q(List<InterfaceC81846s> list) {
        this.f350360k = list;
    }
}
