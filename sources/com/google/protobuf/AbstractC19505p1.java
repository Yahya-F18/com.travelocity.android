package com.google.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSchema.java */
/* renamed from: com.google.protobuf.p1 */
/* loaded from: classes11.dex */
public abstract class AbstractC19505p1<T, B> {

    /* renamed from: a */
    public static volatile int f64550a = 100;

    /* renamed from: a */
    public abstract void mo54705a(B b14, int i14, int i15);

    /* renamed from: b */
    public abstract void mo54706b(B b14, int i14, long j14);

    /* renamed from: c */
    public abstract void mo54707c(B b14, int i14, T t14);

    /* renamed from: d */
    public abstract void mo54708d(B b14, int i14, AbstractC19479h abstractC19479h);

    /* renamed from: e */
    public abstract void mo54709e(B b14, int i14, long j14);

    /* renamed from: f */
    public abstract B mo54710f(Object obj);

    /* renamed from: g */
    public abstract T mo54711g(Object obj);

    /* renamed from: h */
    public abstract int mo54712h(T t14);

    /* renamed from: i */
    public abstract int mo54713i(T t14);

    /* renamed from: j */
    public abstract void mo54714j(Object obj);

    /* renamed from: k */
    public abstract T mo54715k(T t14, T t15);

    /* renamed from: l */
    public final void m54716l(B b14, InterfaceC19481h1 interfaceC19481h1, int i14) throws IOException {
        while (interfaceC19481h1.mo54331m() != Integer.MAX_VALUE && m54717m(b14, interfaceC19481h1, i14)) {
        }
    }

    /* renamed from: m */
    public final boolean m54717m(B b14, InterfaceC19481h1 interfaceC19481h1, int i14) throws IOException {
        int tag = interfaceC19481h1.getTag();
        int iM55028a = C19523v1.m55028a(tag);
        int iM55029b = C19523v1.m55029b(tag);
        if (iM55029b == 0) {
            mo54709e(b14, iM55028a, interfaceC19481h1.mo54337s());
            return true;
        }
        if (iM55029b == 1) {
            mo54706b(b14, iM55028a, interfaceC19481h1.mo54338t());
            return true;
        }
        if (iM55029b == 2) {
            mo54708d(b14, iM55028a, interfaceC19481h1.mo54325g());
            return true;
        }
        if (iM55029b != 3) {
            if (iM55029b == 4) {
                return false;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            mo54705a(b14, iM55028a, interfaceC19481h1.mo54307D());
            return true;
        }
        B bMo54718n = mo54718n();
        int iM55030c = C19523v1.m55030c(iM55028a, 4);
        int i15 = i14 + 1;
        if (i15 >= f64550a) {
            throw InvalidProtocolBufferException.m54141i();
        }
        m54716l(bMo54718n, interfaceC19481h1, i15);
        if (iM55030c != interfaceC19481h1.getTag()) {
            throw InvalidProtocolBufferException.m54134b();
        }
        mo54707c(b14, iM55028a, mo54722r(bMo54718n));
        return true;
    }

    /* renamed from: n */
    public abstract B mo54718n();

    /* renamed from: o */
    public abstract void mo54719o(Object obj, B b14);

    /* renamed from: p */
    public abstract void mo54720p(Object obj, T t14);

    /* renamed from: q */
    public abstract boolean mo54721q(InterfaceC19481h1 interfaceC19481h1);

    /* renamed from: r */
    public abstract T mo54722r(B b14);

    /* renamed from: s */
    public abstract void mo54723s(T t14, InterfaceC19526w1 interfaceC19526w1) throws IOException;

    /* renamed from: t */
    public abstract void mo54724t(T t14, InterfaceC19526w1 interfaceC19526w1) throws IOException;
}
