package aj3;

import aj3.AbstractC1147k0;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SimpleObjectIdResolver.java */
/* renamed from: aj3.r0 */
/* loaded from: classes3.dex */
public class C1161r0 implements InterfaceC1155o0 {

    /* renamed from: a */
    public Map<AbstractC1147k0.a, Object> f5958a;

    @Override // aj3.InterfaceC1155o0
    /* renamed from: a */
    public boolean mo3678a(InterfaceC1155o0 interfaceC1155o0) {
        return interfaceC1155o0.getClass() == getClass();
    }

    @Override // aj3.InterfaceC1155o0
    /* renamed from: b */
    public InterfaceC1155o0 mo3679b(Object obj) {
        return new C1161r0();
    }

    @Override // aj3.InterfaceC1155o0
    /* renamed from: c */
    public Object mo3680c(AbstractC1147k0.a aVar) {
        Map<AbstractC1147k0.a, Object> map = this.f5958a;
        if (map == null) {
            return null;
        }
        return map.get(aVar);
    }

    @Override // aj3.InterfaceC1155o0
    /* renamed from: d */
    public void mo3681d(AbstractC1147k0.a aVar, Object obj) {
        Map<AbstractC1147k0.a, Object> map = this.f5958a;
        if (map == null) {
            this.f5958a = new HashMap();
        } else {
            Object obj2 = map.get(aVar);
            if (obj2 != null) {
                if (obj2 == obj) {
                    return;
                }
                throw new IllegalStateException("Already had POJO for id (" + aVar.f5924f.getClass().getName() + ") [" + aVar + "]");
            }
        }
        this.f5958a.put(aVar, obj);
    }
}
