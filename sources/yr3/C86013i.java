package yr3;

/* compiled from: SingleCheck.java */
/* renamed from: yr3.i */
/* loaded from: classes11.dex */
public final class C86013i<T> implements InterfaceC86011g<T> {

    /* renamed from: c */
    public static final Object f354822c = new Object();

    /* renamed from: a */
    public volatile InterfaceC86011g<T> f354823a;

    /* renamed from: b */
    public volatile Object f354824b = f354822c;

    public C86013i(InterfaceC86011g<T> interfaceC86011g) {
        this.f354823a = interfaceC86011g;
    }

    /* renamed from: a */
    public static <P extends InterfaceC86011g<T>, T> InterfaceC86011g<T> m270124a(P p14) {
        return ((p14 instanceof C86013i) || (p14 instanceof C86006b)) ? p14 : new C86013i((InterfaceC86011g) C86010f.m270119b(p14));
    }

    @Override // xt3.InterfaceC83974a
    public T get() {
        T t14 = (T) this.f354824b;
        if (t14 != f354822c) {
            return t14;
        }
        InterfaceC86011g<T> interfaceC86011g = this.f354823a;
        if (interfaceC86011g == null) {
            return (T) this.f354824b;
        }
        T t15 = interfaceC86011g.get();
        this.f354824b = t15;
        this.f354823a = null;
        return t15;
    }
}
