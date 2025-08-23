package nj3;

import bj3.C6656g;
import ej3.C24963d;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.C44138k;

/* compiled from: JsonLocationInstantiator.java */
/* renamed from: nj3.q */
/* loaded from: classes10.dex */
public class C55342q extends AbstractC44150w.a {
    private static final long serialVersionUID = 1;

    public C55342q() {
        super((Class<?>) C6656g.class);
    }

    /* renamed from: H */
    public static final int m172327H(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ((Number) obj).intValue();
    }

    /* renamed from: I */
    public static final long m172328I(Object obj) {
        if (obj == null) {
            return 0L;
        }
        return ((Number) obj).longValue();
    }

    /* renamed from: J */
    public static C44138k m172329J(String str, AbstractC34821j abstractC34821j, int i14) {
        return C44138k.m138858Q(C34834w.m104186a(str), abstractC34821j, null, null, null, null, i14, null, C34833v.f132494k);
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: F */
    public AbstractC44148u[] mo138957F(C34817f c34817f) {
        AbstractC34821j abstractC34821jM121995e = c34817f.m121995e(Integer.TYPE);
        AbstractC34821j abstractC34821jM121995e2 = c34817f.m121995e(Long.TYPE);
        return new AbstractC44148u[]{m172329J("sourceRef", c34817f.m121995e(Object.class), 0), m172329J("byteOffset", abstractC34821jM121995e2, 1), m172329J("charOffset", abstractC34821jM121995e2, 2), m172329J("lineNr", abstractC34821jM121995e, 3), m172329J("columnNr", abstractC34821jM121995e, 4)};
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: g */
    public boolean mo138965g() {
        return true;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: u */
    public Object mo138978u(AbstractC34818g abstractC34818g, Object[] objArr) {
        return new C6656g(C24963d.m74145p(objArr[0]), m172328I(objArr[1]), m172328I(objArr[2]), m172327H(objArr[3]), m172327H(objArr[4]));
    }
}
