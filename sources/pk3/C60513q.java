package pk3;

import java.util.Set;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import mk3.InterfaceC52416i;
import mk3.InterfaceC52417j;

/* compiled from: TransportFactoryImpl.java */
/* renamed from: pk3.q */
/* loaded from: classes10.dex */
public final class C60513q implements InterfaceC52417j {

    /* renamed from: a */
    public final Set<C52410c> f240617a;

    /* renamed from: b */
    public final AbstractC60512p f240618b;

    /* renamed from: c */
    public final InterfaceC60516t f240619c;

    public C60513q(Set<C52410c> set, AbstractC60512p abstractC60512p, InterfaceC60516t interfaceC60516t) {
        this.f240617a = set;
        this.f240618b = abstractC60512p;
        this.f240619c = interfaceC60516t;
    }

    @Override // mk3.InterfaceC52417j
    /* renamed from: a */
    public <T> InterfaceC52416i<T> mo164866a(String str, Class<T> cls, C52410c c52410c, InterfaceC52415h<T, byte[]> interfaceC52415h) {
        if (this.f240617a.contains(c52410c)) {
            return new C60515s(this.f240618b, str, c52410c, interfaceC52415h, this.f240619c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c52410c, this.f240617a));
    }

    @Override // mk3.InterfaceC52417j
    /* renamed from: b */
    public <T> InterfaceC52416i<T> mo164867b(String str, Class<T> cls, InterfaceC52415h<T, byte[]> interfaceC52415h) {
        return mo164866a(str, cls, C52410c.m164858b("proto"), interfaceC52415h);
    }
}
