package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSchema.java */
/* renamed from: androidx.datastore.preferences.protobuf.k1 */
/* loaded from: classes.dex */
public abstract class AbstractC3897k1<T, B> {
    /* renamed from: a */
    public abstract void mo17507a(B b14, int i14, int i15);

    /* renamed from: b */
    public abstract void mo17508b(B b14, int i14, long j14);

    /* renamed from: c */
    public abstract void mo17509c(B b14, int i14, T t14);

    /* renamed from: d */
    public abstract void mo17510d(B b14, int i14, AbstractC3886h abstractC3886h);

    /* renamed from: e */
    public abstract void mo17511e(B b14, int i14, long j14);

    /* renamed from: f */
    public abstract B mo17512f(Object obj);

    /* renamed from: g */
    public abstract T mo17513g(Object obj);

    /* renamed from: h */
    public abstract int mo17514h(T t14);

    /* renamed from: i */
    public abstract int mo17515i(T t14);

    /* renamed from: j */
    public abstract void mo17516j(Object obj);

    /* renamed from: k */
    public abstract T mo17517k(T t14, T t15);

    /* renamed from: l */
    public final void m17518l(B b14, InterfaceC3876d1 interfaceC3876d1) throws IOException {
        while (interfaceC3876d1.mo17153m() != Integer.MAX_VALUE && m17519m(b14, interfaceC3876d1)) {
        }
    }

    /* renamed from: m */
    public final boolean m17519m(B b14, InterfaceC3876d1 interfaceC3876d1) throws IOException {
        int tag = interfaceC3876d1.getTag();
        int iM17704a = C3915q1.m17704a(tag);
        int iM17705b = C3915q1.m17705b(tag);
        if (iM17705b == 0) {
            mo17511e(b14, iM17704a, interfaceC3876d1.mo17159s());
            return true;
        }
        if (iM17705b == 1) {
            mo17508b(b14, iM17704a, interfaceC3876d1.mo17160t());
            return true;
        }
        if (iM17705b == 2) {
            mo17510d(b14, iM17704a, interfaceC3876d1.mo17147g());
            return true;
        }
        if (iM17705b != 3) {
            if (iM17705b == 4) {
                return false;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            mo17507a(b14, iM17704a, interfaceC3876d1.mo17129D());
            return true;
        }
        B bMo17520n = mo17520n();
        int iM17706c = C3915q1.m17706c(iM17704a, 4);
        m17518l(bMo17520n, interfaceC3876d1);
        if (iM17706c != interfaceC3876d1.getTag()) {
            throw InvalidProtocolBufferException.m17055a();
        }
        mo17509c(b14, iM17704a, mo17524r(bMo17520n));
        return true;
    }

    /* renamed from: n */
    public abstract B mo17520n();

    /* renamed from: o */
    public abstract void mo17521o(Object obj, B b14);

    /* renamed from: p */
    public abstract void mo17522p(Object obj, T t14);

    /* renamed from: q */
    public abstract boolean mo17523q(InterfaceC3876d1 interfaceC3876d1);

    /* renamed from: r */
    public abstract T mo17524r(B b14);

    /* renamed from: s */
    public abstract void mo17525s(T t14, InterfaceC3918r1 interfaceC3918r1) throws IOException;

    /* renamed from: t */
    public abstract void mo17526t(T t14, InterfaceC3918r1 interfaceC3918r1) throws IOException;
}
