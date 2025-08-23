package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19245j0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: CodedInputStreamReader.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.k */
/* loaded from: classes10.dex */
public final class C19247k implements InterfaceC19231e1 {

    /* renamed from: a */
    public final AbstractC19244j f63562a;

    /* renamed from: b */
    public int f63563b;

    /* renamed from: c */
    public int f63564c;

    /* renamed from: d */
    public int f63565d = 0;

    public C19247k(AbstractC19244j abstractC19244j) {
        AbstractC19244j abstractC19244j2 = (AbstractC19244j) C19218a0.m52413b(abstractC19244j, "input");
        this.f63562a = abstractC19244j2;
        abstractC19244j2.f63546d = this;
    }

    /* renamed from: P */
    public static C19247k m52788P(AbstractC19244j abstractC19244j) {
        C19247k c19247k = abstractC19244j.f63546d;
        return c19247k != null ? c19247k : new C19247k(abstractC19244j);
    }

    /* renamed from: Q */
    private <T> T m52789Q(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
        int i14 = this.f63564c;
        this.f63564c = C19270r1.m53061c(C19270r1.m53059a(this.f63563b), 4);
        try {
            T tMo52577f = interfaceC19234f1.mo52577f();
            interfaceC19234f1.mo52580i(tMo52577f, this, c19262p);
            interfaceC19234f1.mo52575d(tMo52577f);
            if (this.f63563b == this.f63564c) {
                return tMo52577f;
            }
            throw InvalidProtocolBufferException.m52398g();
        } finally {
            this.f63564c = i14;
        }
    }

    /* renamed from: R */
    private <T> T m52790R(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
        int iMo52745A = this.f63562a.mo52745A();
        AbstractC19244j abstractC19244j = this.f63562a;
        if (abstractC19244j.f63543a >= abstractC19244j.f63544b) {
            throw InvalidProtocolBufferException.m52399h();
        }
        int iMo52752j = abstractC19244j.mo52752j(iMo52745A);
        T tMo52577f = interfaceC19234f1.mo52577f();
        this.f63562a.f63543a++;
        interfaceC19234f1.mo52580i(tMo52577f, this, c19262p);
        interfaceC19234f1.mo52575d(tMo52577f);
        this.f63562a.mo52748a(0);
        r4.f63543a--;
        this.f63562a.mo52751i(iMo52752j);
        return tMo52577f;
    }

    /* renamed from: T */
    private void m52791T(int i14) throws IOException {
        if (this.f63562a.mo52749d() != i14) {
            throw InvalidProtocolBufferException.m52400j();
        }
    }

    /* renamed from: U */
    private void m52792U(int i14) throws IOException {
        if (C19270r1.m53060b(this.f63563b) != i14) {
            throw InvalidProtocolBufferException.m52395d();
        }
    }

    /* renamed from: V */
    private void m52793V(int i14) throws IOException {
        if ((i14 & 3) != 0) {
            throw InvalidProtocolBufferException.m52398g();
        }
    }

    /* renamed from: W */
    private void m52794W(int i14) throws IOException {
        if ((i14 & 7) != 0) {
            throw InvalidProtocolBufferException.m52398g();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: A */
    public int mo52508A() throws IOException {
        m52792U(0);
        return this.f63562a.mo52760r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: B */
    public void mo52509B(List<Long> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19239h0)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 1) {
                do {
                    list.add(Long.valueOf(this.f63562a.mo52758p()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52745A = this.f63562a.mo52745A();
            m52794W(iMo52745A);
            int iMo52749d = this.f63562a.mo52749d() + iMo52745A;
            do {
                list.add(Long.valueOf(this.f63562a.mo52758p()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            return;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 1) {
            do {
                c19239h0.m52608l(this.f63562a.mo52758p());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52745A2 = this.f63562a.mo52745A();
        m52794W(iMo52745A2);
        int iMo52749d2 = this.f63562a.mo52749d() + iMo52745A2;
        do {
            c19239h0.m52608l(this.f63562a.mo52758p());
        } while (this.f63562a.mo52749d() < iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: C */
    public void mo52510C(List<Integer> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19286z)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Integer.valueOf(this.f63562a.mo52745A()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Integer.valueOf(this.f63562a.mo52745A()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19286z c19286z = (C19286z) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19286z.m53231C0(this.f63562a.mo52745A());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19286z.m53231C0(this.f63562a.mo52745A());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: D */
    public int mo52511D() throws IOException {
        m52792U(5);
        return this.f63562a.mo52757o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: E */
    public long mo52512E() throws IOException {
        m52792U(0);
        return this.f63562a.mo52765w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: F */
    public String mo52513F() throws IOException {
        m52792U(2);
        return this.f63562a.mo52766x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: G */
    public int mo52514G() throws IOException {
        m52792U(5);
        return this.f63562a.mo52762t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: H */
    public String mo52515H() throws IOException {
        m52792U(2);
        return this.f63562a.mo52767y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: I */
    public <T> T mo52516I(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
        m52792U(3);
        return (T) m52789Q(interfaceC19234f1, c19262p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: J */
    public <T> T mo52517J(Class<T> cls, C19262p c19262p) throws IOException {
        m52792U(3);
        return (T) m52789Q(C19222b1.m52431a().m52434d(cls), c19262p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: K */
    public <K, V> void mo52518K(Map<K, V> map, C19245j0.a<K, V> aVar, C19262p c19262p) throws IOException {
        m52792U(2);
        this.f63562a.mo52752j(this.f63562a.mo52745A());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: L */
    public <T> void mo52519L(List<T> list, InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
        int iMo52768z;
        if (C19270r1.m53060b(this.f63563b) != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int i14 = this.f63563b;
        do {
            list.add(m52790R(interfaceC19234f1, c19262p));
            if (this.f63562a.mo52750e() || this.f63565d != 0) {
                return;
            } else {
                iMo52768z = this.f63562a.mo52768z();
            }
        } while (iMo52768z == i14);
        this.f63565d = iMo52768z;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: M */
    public <T> T mo52520M(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
        m52792U(2);
        return (T) m52790R(interfaceC19234f1, c19262p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: N */
    public <T> T mo52521N(Class<T> cls, C19262p c19262p) throws IOException {
        m52792U(2);
        return (T) m52790R(C19222b1.m52431a().m52434d(cls), c19262p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: O */
    public <T> void mo52522O(List<T> list, InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
        int iMo52768z;
        if (C19270r1.m53060b(this.f63563b) != 3) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int i14 = this.f63563b;
        do {
            list.add(m52789Q(interfaceC19234f1, c19262p));
            if (this.f63562a.mo52750e() || this.f63565d != 0) {
                return;
            } else {
                iMo52768z = this.f63562a.mo52768z();
            }
        } while (iMo52768z == i14);
        this.f63565d = iMo52768z;
    }

    /* renamed from: S */
    public void m52795S(List<String> list, boolean z14) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (C19270r1.m53060b(this.f63563b) != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        if (!(list instanceof InterfaceC19233f0) || z14) {
            do {
                list.add(z14 ? mo52515H() : mo52513F());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z = this.f63562a.mo52768z();
                }
            } while (iMo52768z == this.f63563b);
            this.f63565d = iMo52768z;
            return;
        }
        InterfaceC19233f0 interfaceC19233f0 = (InterfaceC19233f0) list;
        do {
            interfaceC19233f0.mo52499I(mo52529g());
            if (this.f63562a.mo52750e()) {
                return;
            } else {
                iMo52768z2 = this.f63562a.mo52768z();
            }
        } while (iMo52768z2 == this.f63563b);
        this.f63565d = iMo52768z2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: a */
    public void mo52523a(List<Long> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19239h0)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Long.valueOf(this.f63562a.mo52765w()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Long.valueOf(this.f63562a.mo52765w()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19239h0.m52608l(this.f63562a.mo52765w());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19239h0.m52608l(this.f63562a.mo52765w());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: b */
    public long mo52524b() throws IOException {
        m52792U(1);
        return this.f63562a.mo52763u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: c */
    public int mo52525c() throws IOException {
        m52792U(0);
        return this.f63562a.mo52745A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: d */
    public int mo52526d() throws IOException {
        m52792U(0);
        return this.f63562a.mo52756n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: e */
    public int mo52527e() throws IOException {
        m52792U(0);
        return this.f63562a.mo52764v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: f */
    public void mo52528f(List<Boolean> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19235g)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f63562a.mo52753k()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Boolean.valueOf(this.f63562a.mo52753k()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19235g c19235g = (C19235g) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19235g.m52585l(this.f63562a.mo52753k());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19235g.m52585l(this.f63562a.mo52753k());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: g */
    public AbstractC19241i mo52529g() throws IOException {
        m52792U(2);
        return this.f63562a.mo52754l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    public int getTag() {
        return this.f63563b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: h */
    public void mo52530h(List<Integer> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19286z)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Integer.valueOf(this.f63562a.mo52764v()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Integer.valueOf(this.f63562a.mo52764v()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19286z c19286z = (C19286z) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19286z.m53231C0(this.f63562a.mo52764v());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19286z.m53231C0(this.f63562a.mo52764v());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: i */
    public long mo52531i() throws IOException {
        m52792U(0);
        return this.f63562a.mo52746B();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: j */
    public void mo52532j(List<Long> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19239h0)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 1) {
                do {
                    list.add(Long.valueOf(this.f63562a.mo52763u()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52745A = this.f63562a.mo52745A();
            m52794W(iMo52745A);
            int iMo52749d = this.f63562a.mo52749d() + iMo52745A;
            do {
                list.add(Long.valueOf(this.f63562a.mo52763u()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            return;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 1) {
            do {
                c19239h0.m52608l(this.f63562a.mo52763u());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52745A2 = this.f63562a.mo52745A();
        m52794W(iMo52745A2);
        int iMo52749d2 = this.f63562a.mo52749d() + iMo52745A2;
        do {
            c19239h0.m52608l(this.f63562a.mo52763u());
        } while (this.f63562a.mo52749d() < iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: k */
    public void mo52533k(List<Integer> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19286z)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Integer.valueOf(this.f63562a.mo52760r()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Integer.valueOf(this.f63562a.mo52760r()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19286z c19286z = (C19286z) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19286z.m53231C0(this.f63562a.mo52760r());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19286z.m53231C0(this.f63562a.mo52760r());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: l */
    public void mo52534l(List<Integer> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19286z)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 2) {
                int iMo52745A = this.f63562a.mo52745A();
                m52793V(iMo52745A);
                int iMo52749d = this.f63562a.mo52749d() + iMo52745A;
                do {
                    list.add(Integer.valueOf(this.f63562a.mo52757o()));
                } while (this.f63562a.mo52749d() < iMo52749d);
                return;
            }
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                list.add(Integer.valueOf(this.f63562a.mo52757o()));
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z = this.f63562a.mo52768z();
                }
            } while (iMo52768z == this.f63563b);
            this.f63565d = iMo52768z;
            return;
        }
        C19286z c19286z = (C19286z) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 2) {
            int iMo52745A2 = this.f63562a.mo52745A();
            m52793V(iMo52745A2);
            int iMo52749d2 = this.f63562a.mo52749d() + iMo52745A2;
            do {
                c19286z.m53231C0(this.f63562a.mo52757o());
            } while (this.f63562a.mo52749d() < iMo52749d2);
            return;
        }
        if (iM53060b2 != 5) {
            throw InvalidProtocolBufferException.m52395d();
        }
        do {
            c19286z.m53231C0(this.f63562a.mo52757o());
            if (this.f63562a.mo52750e()) {
                return;
            } else {
                iMo52768z2 = this.f63562a.mo52768z();
            }
        } while (iMo52768z2 == this.f63563b);
        this.f63565d = iMo52768z2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: m */
    public int mo52535m() throws IOException {
        int i14 = this.f63565d;
        if (i14 != 0) {
            this.f63563b = i14;
            this.f63565d = 0;
        } else {
            this.f63563b = this.f63562a.mo52768z();
        }
        int i15 = this.f63563b;
        if (i15 == 0 || i15 == this.f63564c) {
            return Integer.MAX_VALUE;
        }
        return C19270r1.m53059a(i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: n */
    public void mo52536n(List<String> list) throws IOException {
        m52795S(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: o */
    public void mo52537o(List<Float> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19280w)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 2) {
                int iMo52745A = this.f63562a.mo52745A();
                m52793V(iMo52745A);
                int iMo52749d = this.f63562a.mo52749d() + iMo52745A;
                do {
                    list.add(Float.valueOf(this.f63562a.mo52759q()));
                } while (this.f63562a.mo52749d() < iMo52749d);
                return;
            }
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                list.add(Float.valueOf(this.f63562a.mo52759q()));
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z = this.f63562a.mo52768z();
                }
            } while (iMo52768z == this.f63563b);
            this.f63565d = iMo52768z;
            return;
        }
        C19280w c19280w = (C19280w) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 2) {
            int iMo52745A2 = this.f63562a.mo52745A();
            m52793V(iMo52745A2);
            int iMo52749d2 = this.f63562a.mo52749d() + iMo52745A2;
            do {
                c19280w.m53177k(this.f63562a.mo52759q());
            } while (this.f63562a.mo52749d() < iMo52749d2);
            return;
        }
        if (iM53060b2 != 5) {
            throw InvalidProtocolBufferException.m52395d();
        }
        do {
            c19280w.m53177k(this.f63562a.mo52759q());
            if (this.f63562a.mo52750e()) {
                return;
            } else {
                iMo52768z2 = this.f63562a.mo52768z();
            }
        } while (iMo52768z2 == this.f63563b);
        this.f63565d = iMo52768z2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: p */
    public boolean mo52538p() throws IOException {
        int i14;
        if (this.f63562a.mo52750e() || (i14 = this.f63563b) == this.f63564c) {
            return false;
        }
        return this.f63562a.mo52747C(i14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: q */
    public void mo52539q(List<AbstractC19241i> list) throws IOException {
        int iMo52768z;
        if (C19270r1.m53060b(this.f63563b) != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        do {
            list.add(mo52529g());
            if (this.f63562a.mo52750e()) {
                return;
            } else {
                iMo52768z = this.f63562a.mo52768z();
            }
        } while (iMo52768z == this.f63563b);
        this.f63565d = iMo52768z;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: r */
    public void mo52540r(List<Double> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19253m)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 1) {
                do {
                    list.add(Double.valueOf(this.f63562a.mo52755m()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52745A = this.f63562a.mo52745A();
            m52794W(iMo52745A);
            int iMo52749d = this.f63562a.mo52749d() + iMo52745A;
            do {
                list.add(Double.valueOf(this.f63562a.mo52755m()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            return;
        }
        C19253m c19253m = (C19253m) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 1) {
            do {
                c19253m.m52887k(this.f63562a.mo52755m());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52745A2 = this.f63562a.mo52745A();
        m52794W(iMo52745A2);
        int iMo52749d2 = this.f63562a.mo52749d() + iMo52745A2;
        do {
            c19253m.m52887k(this.f63562a.mo52755m());
        } while (this.f63562a.mo52749d() < iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    public double readDouble() throws IOException {
        m52792U(1);
        return this.f63562a.mo52755m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    public float readFloat() throws IOException {
        m52792U(5);
        return this.f63562a.mo52759q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: s */
    public long mo52541s() throws IOException {
        m52792U(0);
        return this.f63562a.mo52761s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: t */
    public long mo52542t() throws IOException {
        m52792U(1);
        return this.f63562a.mo52758p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: u */
    public void mo52543u(List<Integer> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19286z)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 2) {
                int iMo52745A = this.f63562a.mo52745A();
                m52793V(iMo52745A);
                int iMo52749d = this.f63562a.mo52749d() + iMo52745A;
                do {
                    list.add(Integer.valueOf(this.f63562a.mo52762t()));
                } while (this.f63562a.mo52749d() < iMo52749d);
                return;
            }
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                list.add(Integer.valueOf(this.f63562a.mo52762t()));
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z = this.f63562a.mo52768z();
                }
            } while (iMo52768z == this.f63563b);
            this.f63565d = iMo52768z;
            return;
        }
        C19286z c19286z = (C19286z) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 2) {
            int iMo52745A2 = this.f63562a.mo52745A();
            m52793V(iMo52745A2);
            int iMo52749d2 = this.f63562a.mo52749d() + iMo52745A2;
            do {
                c19286z.m53231C0(this.f63562a.mo52762t());
            } while (this.f63562a.mo52749d() < iMo52749d2);
            return;
        }
        if (iM53060b2 != 5) {
            throw InvalidProtocolBufferException.m52395d();
        }
        do {
            c19286z.m53231C0(this.f63562a.mo52762t());
            if (this.f63562a.mo52750e()) {
                return;
            } else {
                iMo52768z2 = this.f63562a.mo52768z();
            }
        } while (iMo52768z2 == this.f63563b);
        this.f63565d = iMo52768z2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: v */
    public boolean mo52544v() throws IOException {
        m52792U(0);
        return this.f63562a.mo52753k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: w */
    public void mo52545w(List<Long> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19239h0)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Long.valueOf(this.f63562a.mo52746B()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Long.valueOf(this.f63562a.mo52746B()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19239h0.m52608l(this.f63562a.mo52746B());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19239h0.m52608l(this.f63562a.mo52746B());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: x */
    public void mo52546x(List<Long> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19239h0)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Long.valueOf(this.f63562a.mo52761s()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Long.valueOf(this.f63562a.mo52761s()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19239h0.m52608l(this.f63562a.mo52761s());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19239h0.m52608l(this.f63562a.mo52761s());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: y */
    public void mo52547y(List<Integer> list) throws IOException {
        int iMo52768z;
        int iMo52768z2;
        if (!(list instanceof C19286z)) {
            int iM53060b = C19270r1.m53060b(this.f63563b);
            if (iM53060b == 0) {
                do {
                    list.add(Integer.valueOf(this.f63562a.mo52756n()));
                    if (this.f63562a.mo52750e()) {
                        return;
                    } else {
                        iMo52768z = this.f63562a.mo52768z();
                    }
                } while (iMo52768z == this.f63563b);
                this.f63565d = iMo52768z;
                return;
            }
            if (iM53060b != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iMo52749d = this.f63562a.mo52749d() + this.f63562a.mo52745A();
            do {
                list.add(Integer.valueOf(this.f63562a.mo52756n()));
            } while (this.f63562a.mo52749d() < iMo52749d);
            m52791T(iMo52749d);
            return;
        }
        C19286z c19286z = (C19286z) list;
        int iM53060b2 = C19270r1.m53060b(this.f63563b);
        if (iM53060b2 == 0) {
            do {
                c19286z.m53231C0(this.f63562a.mo52756n());
                if (this.f63562a.mo52750e()) {
                    return;
                } else {
                    iMo52768z2 = this.f63562a.mo52768z();
                }
            } while (iMo52768z2 == this.f63563b);
            this.f63565d = iMo52768z2;
            return;
        }
        if (iM53060b2 != 2) {
            throw InvalidProtocolBufferException.m52395d();
        }
        int iMo52749d2 = this.f63562a.mo52749d() + this.f63562a.mo52745A();
        do {
            c19286z.m53231C0(this.f63562a.mo52756n());
        } while (this.f63562a.mo52749d() < iMo52749d2);
        m52791T(iMo52749d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
    /* renamed from: z */
    public void mo52548z(List<String> list) throws IOException {
        m52795S(list, true);
    }
}
