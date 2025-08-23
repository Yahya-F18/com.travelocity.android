package yr3;

import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;

/* compiled from: DoubleCheck.java */
/* renamed from: yr3.b */
/* loaded from: classes11.dex */
public final class C86006b<T> implements InterfaceC86011g<T>, InterfaceC53109a<T> {

    /* renamed from: c */
    public static final Object f354815c = new Object();

    /* renamed from: a */
    public volatile InterfaceC86011g<T> f354816a;

    /* renamed from: b */
    public volatile Object f354817b = f354815c;

    public C86006b(InterfaceC86011g<T> interfaceC86011g) {
        this.f354816a = interfaceC86011g;
    }

    /* renamed from: a */
    public static <P extends InterfaceC83974a<T>, T> InterfaceC53109a<T> m270108a(P p14) {
        return m270109b(C86012h.m270123a(p14));
    }

    /* renamed from: b */
    public static <P extends InterfaceC86011g<T>, T> InterfaceC53109a<T> m270109b(P p14) {
        return p14 instanceof InterfaceC53109a ? (InterfaceC53109a) p14 : new C86006b((InterfaceC86011g) C86010f.m270119b(p14));
    }

    @Deprecated
    /* renamed from: c */
    public static <P extends InterfaceC83974a<T>, T> InterfaceC83974a<T> m270110c(P p14) {
        return m270111d(C86012h.m270123a(p14));
    }

    /* renamed from: d */
    public static <P extends InterfaceC86011g<T>, T> InterfaceC86011g<T> m270111d(P p14) {
        C86010f.m270119b(p14);
        return p14 instanceof C86006b ? p14 : new C86006b(p14);
    }

    /* renamed from: e */
    private static Object m270112e(Object obj, Object obj2) {
        if (obj == f354815c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // xt3.InterfaceC83974a
    public T get() {
        T t14;
        T t15 = (T) this.f354817b;
        Object obj = f354815c;
        if (t15 != obj) {
            return t15;
        }
        synchronized (this) {
            try {
                t14 = (T) this.f354817b;
                if (t14 == obj) {
                    t14 = this.f354816a.get();
                    this.f354817b = m270112e(this.f354817b, t14);
                    this.f354816a = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return t14;
    }
}
