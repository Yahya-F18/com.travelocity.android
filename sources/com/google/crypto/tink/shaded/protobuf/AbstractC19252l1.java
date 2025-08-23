package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* compiled from: UnknownFieldSchema.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.l1 */
/* loaded from: classes10.dex */
public abstract class AbstractC19252l1<T, B> {
    /* renamed from: a */
    public abstract void mo52863a(B b14, int i14, int i15);

    /* renamed from: b */
    public abstract void mo52864b(B b14, int i14, long j14);

    /* renamed from: c */
    public abstract void mo52865c(B b14, int i14, T t14);

    /* renamed from: d */
    public abstract void mo52866d(B b14, int i14, AbstractC19241i abstractC19241i);

    /* renamed from: e */
    public abstract void mo52867e(B b14, int i14, long j14);

    /* renamed from: f */
    public abstract B mo52868f(Object obj);

    /* renamed from: g */
    public abstract T mo52869g(Object obj);

    /* renamed from: h */
    public abstract int mo52870h(T t14);

    /* renamed from: i */
    public abstract int mo52871i(T t14);

    /* renamed from: j */
    public abstract void mo52872j(Object obj);

    /* renamed from: k */
    public abstract T mo52873k(T t14, T t15);

    /* renamed from: l */
    public final void m52874l(B b14, InterfaceC19231e1 interfaceC19231e1) throws IOException {
        while (interfaceC19231e1.mo52535m() != Integer.MAX_VALUE && m52875m(b14, interfaceC19231e1)) {
        }
    }

    /* renamed from: m */
    public final boolean m52875m(B b14, InterfaceC19231e1 interfaceC19231e1) throws IOException {
        int tag = interfaceC19231e1.getTag();
        int iM53059a = C19270r1.m53059a(tag);
        int iM53060b = C19270r1.m53060b(tag);
        if (iM53060b == 0) {
            mo52867e(b14, iM53059a, interfaceC19231e1.mo52541s());
            return true;
        }
        if (iM53060b == 1) {
            mo52864b(b14, iM53059a, interfaceC19231e1.mo52542t());
            return true;
        }
        if (iM53060b == 2) {
            mo52866d(b14, iM53059a, interfaceC19231e1.mo52529g());
            return true;
        }
        if (iM53060b != 3) {
            if (iM53060b == 4) {
                return false;
            }
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            mo52863a(b14, iM53059a, interfaceC19231e1.mo52511D());
            return true;
        }
        B bMo52876n = mo52876n();
        int iM53061c = C19270r1.m53061c(iM53059a, 4);
        m52874l(bMo52876n, interfaceC19231e1);
        if (iM53061c != interfaceC19231e1.getTag()) {
            throw InvalidProtocolBufferException.m52392a();
        }
        mo52865c(b14, iM53059a, mo52880r(bMo52876n));
        return true;
    }

    /* renamed from: n */
    public abstract B mo52876n();

    /* renamed from: o */
    public abstract void mo52877o(Object obj, B b14);

    /* renamed from: p */
    public abstract void mo52878p(Object obj, T t14);

    /* renamed from: q */
    public abstract boolean mo52879q(InterfaceC19231e1 interfaceC19231e1);

    /* renamed from: r */
    public abstract T mo52880r(B b14);

    /* renamed from: s */
    public abstract void mo52881s(T t14, InterfaceC19273s1 interfaceC19273s1) throws IOException;

    /* renamed from: t */
    public abstract void mo52882t(T t14, InterfaceC19273s1 interfaceC19273s1) throws IOException;
}
