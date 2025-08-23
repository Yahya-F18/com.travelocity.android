package pj3;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import pj3.AbstractC60363u;
import zj3.C87915b;

/* compiled from: SimpleMixInResolver.java */
/* renamed from: pj3.g0 */
/* loaded from: classes10.dex */
public class C60346g0 implements AbstractC60363u.a, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final AbstractC60363u.a f239996d;

    /* renamed from: e */
    public Map<C87915b, Class<?>> f239997e;

    public C60346g0(AbstractC60363u.a aVar) {
        this.f239996d = aVar;
    }

    @Override // pj3.AbstractC60363u.a
    /* renamed from: a */
    public Class<?> mo122030a(Class<?> cls) {
        Map<C87915b, Class<?>> map;
        AbstractC60363u.a aVar = this.f239996d;
        Class<?> clsMo122030a = aVar == null ? null : aVar.mo122030a(cls);
        return (clsMo122030a != null || (map = this.f239997e) == null) ? clsMo122030a : map.get(new C87915b(cls));
    }

    /* renamed from: b */
    public void m188465b(Class<?> cls, Class<?> cls2) {
        if (this.f239997e == null) {
            this.f239997e = new HashMap();
        }
        this.f239997e.put(new C87915b(cls), cls2);
    }

    /* renamed from: c */
    public boolean m188466c() {
        if (this.f239997e != null) {
            return true;
        }
        AbstractC60363u.a aVar = this.f239996d;
        if (aVar == null) {
            return false;
        }
        if (aVar instanceof C60346g0) {
            return ((C60346g0) aVar).m188466c();
        }
        return true;
    }
}
