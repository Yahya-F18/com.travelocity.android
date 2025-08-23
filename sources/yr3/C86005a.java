package yr3;

/* compiled from: DelegateFactory.java */
/* renamed from: yr3.a */
/* loaded from: classes11.dex */
public final class C86005a<T> implements InterfaceC86007c<T> {

    /* renamed from: a */
    public InterfaceC86011g<T> f354814a;

    /* renamed from: a */
    public static <T> void m270106a(InterfaceC86011g<T> interfaceC86011g, InterfaceC86011g<T> interfaceC86011g2) {
        m270107b((C86005a) interfaceC86011g, interfaceC86011g2);
    }

    /* renamed from: b */
    public static <T> void m270107b(C86005a<T> c86005a, InterfaceC86011g<T> interfaceC86011g) {
        C86010f.m270119b(interfaceC86011g);
        if (c86005a.f354814a != null) {
            throw new IllegalStateException();
        }
        c86005a.f354814a = interfaceC86011g;
    }

    @Override // xt3.InterfaceC83974a
    public T get() {
        InterfaceC86011g<T> interfaceC86011g = this.f354814a;
        if (interfaceC86011g != null) {
            return interfaceC86011g.get();
        }
        throw new IllegalStateException();
    }
}
