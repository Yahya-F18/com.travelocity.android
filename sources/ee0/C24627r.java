package ee0;

import ce0.InterfaceC8013e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Jobs.java */
/* renamed from: ee0.r */
/* loaded from: classes17.dex */
public final class C24627r {

    /* renamed from: a */
    public final Map<InterfaceC8013e, C24621l<?>> f87916a = new HashMap();

    /* renamed from: b */
    public final Map<InterfaceC8013e, C24621l<?>> f87917b = new HashMap();

    /* renamed from: a */
    public C24621l<?> m72836a(InterfaceC8013e interfaceC8013e, boolean z14) {
        return m72837b(z14).get(interfaceC8013e);
    }

    /* renamed from: b */
    public final Map<InterfaceC8013e, C24621l<?>> m72837b(boolean z14) {
        return z14 ? this.f87917b : this.f87916a;
    }

    /* renamed from: c */
    public void m72838c(InterfaceC8013e interfaceC8013e, C24621l<?> c24621l) {
        m72837b(c24621l.m72820p()).put(interfaceC8013e, c24621l);
    }

    /* renamed from: d */
    public void m72839d(InterfaceC8013e interfaceC8013e, C24621l<?> c24621l) {
        Map<InterfaceC8013e, C24621l<?>> mapM72837b = m72837b(c24621l.m72820p());
        if (c24621l.equals(mapM72837b.get(interfaceC8013e))) {
            mapM72837b.remove(interfaceC8013e);
        }
    }
}
