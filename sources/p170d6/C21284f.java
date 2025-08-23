package p170d6;

import androidx.media3.common.util.C4212y;
import nm3.AbstractC55477b2;
import nm3.AbstractC55507l0;

/* compiled from: ListChunk.java */
/* renamed from: d6.f */
/* loaded from: classes12.dex */
public final class C21284f implements InterfaceC21279a {

    /* renamed from: a */
    public final AbstractC55507l0<InterfaceC21279a> f73384a;

    /* renamed from: b */
    public final int f73385b;

    public C21284f(int i14, AbstractC55507l0<InterfaceC21279a> abstractC55507l0) {
        this.f73385b = i14;
        this.f73384a = abstractC55507l0;
    }

    /* renamed from: a */
    public static InterfaceC21279a m62512a(int i14, int i15, C4212y c4212y) {
        switch (i14) {
            case 1718776947:
                return C21285g.m62518d(i15, c4212y);
            case 1751742049:
                return C21281c.m62492b(c4212y);
            case 1752331379:
                return C21282d.m62494c(c4212y);
            case 1852994675:
                return C21286h.m62520a(c4212y);
            default:
                return null;
        }
    }

    /* renamed from: c */
    public static C21284f m62513c(int i14, C4212y c4212y) {
        AbstractC55507l0.a aVar = new AbstractC55507l0.a();
        int iM19410g = c4212y.m19410g();
        int iM62496b = -2;
        while (c4212y.m19404a() > 8) {
            int iM19424u = c4212y.m19424u();
            int iM19409f = c4212y.m19409f() + c4212y.m19424u();
            c4212y.m19400T(iM19409f);
            InterfaceC21279a interfaceC21279aM62513c = iM19424u == 1414744396 ? m62513c(c4212y.m19424u(), c4212y) : m62512a(iM19424u, iM62496b, c4212y);
            if (interfaceC21279aM62513c != null) {
                if (interfaceC21279aM62513c.getType() == 1752331379) {
                    iM62496b = ((C21282d) interfaceC21279aM62513c).m62496b();
                }
                aVar.mo172869a(interfaceC21279aM62513c);
            }
            c4212y.m19401U(iM19409f);
            c4212y.m19400T(iM19410g);
        }
        return new C21284f(i14, aVar.m172910k());
    }

    /* renamed from: b */
    public <T extends InterfaceC21279a> T m62514b(Class<T> cls) {
        AbstractC55477b2<InterfaceC21279a> it = this.f73384a.iterator();
        while (it.hasNext()) {
            T t14 = (T) it.next();
            if (t14.getClass() == cls) {
                return t14;
            }
        }
        return null;
    }

    @Override // p170d6.InterfaceC21279a
    public int getType() {
        return this.f73385b;
    }
}
