package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3915q1;
import java.io.IOException;
import java.util.List;

/* compiled from: CodedInputStreamReader.java */
/* renamed from: androidx.datastore.preferences.protobuf.j */
/* loaded from: classes.dex */
public final class C3892j implements InterfaceC3876d1 {

    /* renamed from: a */
    public final AbstractC3889i f21601a;

    /* renamed from: b */
    public int f21602b;

    /* renamed from: c */
    public int f21603c;

    /* renamed from: d */
    public int f21604d = 0;

    /* compiled from: CodedInputStreamReader.java */
    /* renamed from: androidx.datastore.preferences.protobuf.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21605a;

        static {
            int[] iArr = new int[C3915q1.b.values().length];
            f21605a = iArr;
            try {
                iArr[C3915q1.b.f21674m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21605a[C3915q1.b.f21678q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21605a[C3915q1.b.f21667f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21605a[C3915q1.b.f21680s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21605a[C3915q1.b.f21673l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21605a[C3915q1.b.f21672k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21605a[C3915q1.b.f21668g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21605a[C3915q1.b.f21671j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21605a[C3915q1.b.f21669h.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21605a[C3915q1.b.f21677p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21605a[C3915q1.b.f21681t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21605a[C3915q1.b.f21682u.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21605a[C3915q1.b.f21683v.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21605a[C3915q1.b.f21684w.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21605a[C3915q1.b.f21675n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21605a[C3915q1.b.f21679r.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21605a[C3915q1.b.f21670i.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C3892j(AbstractC3889i abstractC3889i) {
        AbstractC3889i abstractC3889i2 = (AbstractC3889i) C3933z.m17878b(abstractC3889i, "input");
        this.f21601a = abstractC3889i2;
        abstractC3889i2.f21570d = this;
    }

    /* renamed from: P */
    public static C3892j m17427P(AbstractC3889i abstractC3889i) {
        C3892j c3892j = abstractC3889i.f21570d;
        return c3892j != null ? c3892j : new C3892j(abstractC3889i);
    }

    /* renamed from: Q */
    private Object m17428Q(C3915q1.b bVar, Class<?> cls, C3907o c3907o) throws IOException {
        switch (a.f21605a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo17162v());
            case 2:
                return mo17147g();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo17144d());
            case 5:
                return Integer.valueOf(mo17129D());
            case 6:
                return Long.valueOf(mo17160t());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo17126A());
            case 9:
                return Long.valueOf(mo17159s());
            case 10:
                return mo17135J(cls, c3907o);
            case 11:
                return Integer.valueOf(mo17132G());
            case 12:
                return Long.valueOf(mo17142b());
            case 13:
                return Integer.valueOf(mo17145e());
            case 14:
                return Long.valueOf(mo17130E());
            case 15:
                return mo17133H();
            case 16:
                return Integer.valueOf(mo17143c());
            case 17:
                return Long.valueOf(mo17149i());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: R */
    private <T> T m17429R(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
        int i14 = this.f21603c;
        this.f21603c = C3915q1.m17706c(C3915q1.m17704a(this.f21602b), 4);
        try {
            T tMo17196f = interfaceC3879e1.mo17196f();
            interfaceC3879e1.mo17199i(tMo17196f, this, c3907o);
            interfaceC3879e1.mo17194d(tMo17196f);
            if (this.f21602b == this.f21603c) {
                return tMo17196f;
            }
            throw InvalidProtocolBufferException.m17061g();
        } finally {
            this.f21603c = i14;
        }
    }

    /* renamed from: S */
    private <T> T m17430S(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
        int iMo17366C = this.f21601a.mo17366C();
        AbstractC3889i abstractC3889i = this.f21601a;
        if (abstractC3889i.f21567a >= abstractC3889i.f21568b) {
            throw InvalidProtocolBufferException.m17062h();
        }
        int iMo17373l = abstractC3889i.mo17373l(iMo17366C);
        T tMo17196f = interfaceC3879e1.mo17196f();
        this.f21601a.f21567a++;
        interfaceC3879e1.mo17199i(tMo17196f, this, c3907o);
        interfaceC3879e1.mo17194d(tMo17196f);
        this.f21601a.mo17369a(0);
        r4.f21567a--;
        this.f21601a.mo17372k(iMo17373l);
        return tMo17196f;
    }

    /* renamed from: U */
    private void m17431U(int i14) throws IOException {
        if (this.f21601a.mo17370d() != i14) {
            throw InvalidProtocolBufferException.m17064l();
        }
    }

    /* renamed from: V */
    private void m17432V(int i14) throws IOException {
        if (C3915q1.m17705b(this.f21602b) != i14) {
            throw InvalidProtocolBufferException.m17058d();
        }
    }

    /* renamed from: W */
    private void m17433W(int i14) throws IOException {
        if ((i14 & 3) != 0) {
            throw InvalidProtocolBufferException.m17061g();
        }
    }

    /* renamed from: X */
    private void m17434X(int i14) throws IOException {
        if ((i14 & 7) != 0) {
            throw InvalidProtocolBufferException.m17061g();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: A */
    public int mo17126A() throws IOException {
        m17432V(0);
        return this.f21601a.mo17381t();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: B */
    public void mo17127B(List<Long> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3884g0)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 1) {
                do {
                    list.add(Long.valueOf(this.f21601a.mo17379r()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17366C = this.f21601a.mo17366C();
            m17434X(iMo17366C);
            int iMo17370d = this.f21601a.mo17370d() + iMo17366C;
            do {
                list.add(Long.valueOf(this.f21601a.mo17379r()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            return;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 1) {
            do {
                c3884g0.m17226l(this.f21601a.mo17379r());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17366C2 = this.f21601a.mo17366C();
        m17434X(iMo17366C2);
        int iMo17370d2 = this.f21601a.mo17370d() + iMo17366C2;
        do {
            c3884g0.m17226l(this.f21601a.mo17379r());
        } while (this.f21601a.mo17370d() < iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: C */
    public void mo17128C(List<Integer> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3931y)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Integer.valueOf(this.f21601a.mo17366C()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Integer.valueOf(this.f21601a.mo17366C()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3931y c3931y = (C3931y) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3931y.m17868C0(this.f21601a.mo17366C());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3931y.m17868C0(this.f21601a.mo17366C());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: D */
    public int mo17129D() throws IOException {
        m17432V(5);
        return this.f21601a.mo17378q();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: E */
    public long mo17130E() throws IOException {
        m17432V(0);
        return this.f21601a.mo17386y();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: F */
    public String mo17131F() throws IOException {
        m17432V(2);
        return this.f21601a.mo17387z();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: G */
    public int mo17132G() throws IOException {
        m17432V(5);
        return this.f21601a.mo17383v();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: H */
    public String mo17133H() throws IOException {
        m17432V(2);
        return this.f21601a.mo17364A();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: I */
    public <T> T mo17134I(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
        m17432V(3);
        return (T) m17429R(interfaceC3879e1, c3907o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: J */
    public <T> T mo17135J(Class<T> cls, C3907o c3907o) throws IOException {
        m17432V(2);
        return (T) m17430S(C3867a1.m17081a().m17084d(cls), c3907o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: K */
    public <T> T mo17136K(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
        m17432V(2);
        return (T) m17430S(interfaceC3879e1, c3907o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: L */
    public <T> void mo17137L(List<T> list, InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
        int iMo17365B;
        if (C3915q1.m17705b(this.f21602b) != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int i14 = this.f21602b;
        do {
            list.add(m17430S(interfaceC3879e1, c3907o));
            if (this.f21601a.mo17371e() || this.f21604d != 0) {
                return;
            } else {
                iMo17365B = this.f21601a.mo17365B();
            }
        } while (iMo17365B == i14);
        this.f21604d = iMo17365B;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: M */
    public <T> T mo17138M(Class<T> cls, C3907o c3907o) throws IOException {
        m17432V(3);
        return (T) m17429R(C3867a1.m17081a().m17084d(cls), c3907o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f21601a.mo17372k(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <K, V> void mo17139N(java.util.Map<K, V> r8, androidx.datastore.preferences.protobuf.C3890i0.a<K, V> r9, androidx.datastore.preferences.protobuf.C3907o r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.m17432V(r0)
            androidx.datastore.preferences.protobuf.i r1 = r7.f21601a
            int r1 = r1.mo17366C()
            androidx.datastore.preferences.protobuf.i r2 = r7.f21601a
            int r1 = r2.mo17373l(r1)
            K r2 = r9.f21593b
            V r3 = r9.f21595d
        L14:
            int r4 = r7.mo17153m()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            androidx.datastore.preferences.protobuf.i r5 = r7.f21601a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.mo17371e()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.mo17156p()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            androidx.datastore.preferences.protobuf.q1$b r4 = r9.f21594c     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            V r5 = r9.f21595d     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.m17428Q(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            androidx.datastore.preferences.protobuf.q1$b r4 = r9.f21592a     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.m17428Q(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.mo17156p()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r8 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            androidx.datastore.preferences.protobuf.i r7 = r7.f21601a
            r7.mo17372k(r1)
            return
        L67:
            androidx.datastore.preferences.protobuf.i r7 = r7.f21601a
            r7.mo17372k(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3892j.mo17139N(java.util.Map, androidx.datastore.preferences.protobuf.i0$a, androidx.datastore.preferences.protobuf.o):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: O */
    public <T> void mo17140O(List<T> list, InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
        int iMo17365B;
        if (C3915q1.m17705b(this.f21602b) != 3) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int i14 = this.f21602b;
        do {
            list.add(m17429R(interfaceC3879e1, c3907o));
            if (this.f21601a.mo17371e() || this.f21604d != 0) {
                return;
            } else {
                iMo17365B = this.f21601a.mo17365B();
            }
        } while (iMo17365B == i14);
        this.f21604d = iMo17365B;
    }

    /* renamed from: T */
    public void m17435T(List<String> list, boolean z14) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (C3915q1.m17705b(this.f21602b) != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        if (!(list instanceof InterfaceC3878e0) || z14) {
            do {
                list.add(z14 ? mo17133H() : mo17131F());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B = this.f21601a.mo17365B();
                }
            } while (iMo17365B == this.f21602b);
            this.f21604d = iMo17365B;
            return;
        }
        InterfaceC3878e0 interfaceC3878e0 = (InterfaceC3878e0) list;
        do {
            interfaceC3878e0.mo17125x(mo17147g());
            if (this.f21601a.mo17371e()) {
                return;
            } else {
                iMo17365B2 = this.f21601a.mo17365B();
            }
        } while (iMo17365B2 == this.f21602b);
        this.f21604d = iMo17365B2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: a */
    public void mo17141a(List<Long> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3884g0)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Long.valueOf(this.f21601a.mo17386y()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Long.valueOf(this.f21601a.mo17386y()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3884g0.m17226l(this.f21601a.mo17386y());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3884g0.m17226l(this.f21601a.mo17386y());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: b */
    public long mo17142b() throws IOException {
        m17432V(1);
        return this.f21601a.mo17384w();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: c */
    public int mo17143c() throws IOException {
        m17432V(0);
        return this.f21601a.mo17366C();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: d */
    public int mo17144d() throws IOException {
        m17432V(0);
        return this.f21601a.mo17377p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: e */
    public int mo17145e() throws IOException {
        m17432V(0);
        return this.f21601a.mo17385x();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: f */
    public void mo17146f(List<Boolean> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3880f)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f21601a.mo17374m()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Boolean.valueOf(this.f21601a.mo17374m()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3880f c3880f = (C3880f) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3880f.m17203l(this.f21601a.mo17374m());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3880f.m17203l(this.f21601a.mo17374m());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: g */
    public AbstractC3886h mo17147g() throws IOException {
        m17432V(2);
        return this.f21601a.mo17375n();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    public int getTag() {
        return this.f21602b;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: h */
    public void mo17148h(List<Integer> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3931y)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Integer.valueOf(this.f21601a.mo17385x()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Integer.valueOf(this.f21601a.mo17385x()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3931y c3931y = (C3931y) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3931y.m17868C0(this.f21601a.mo17385x());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3931y.m17868C0(this.f21601a.mo17385x());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: i */
    public long mo17149i() throws IOException {
        m17432V(0);
        return this.f21601a.mo17367D();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: j */
    public void mo17150j(List<Long> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3884g0)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 1) {
                do {
                    list.add(Long.valueOf(this.f21601a.mo17384w()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17366C = this.f21601a.mo17366C();
            m17434X(iMo17366C);
            int iMo17370d = this.f21601a.mo17370d() + iMo17366C;
            do {
                list.add(Long.valueOf(this.f21601a.mo17384w()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            return;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 1) {
            do {
                c3884g0.m17226l(this.f21601a.mo17384w());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17366C2 = this.f21601a.mo17366C();
        m17434X(iMo17366C2);
        int iMo17370d2 = this.f21601a.mo17370d() + iMo17366C2;
        do {
            c3884g0.m17226l(this.f21601a.mo17384w());
        } while (this.f21601a.mo17370d() < iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: k */
    public void mo17151k(List<Integer> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3931y)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Integer.valueOf(this.f21601a.mo17381t()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Integer.valueOf(this.f21601a.mo17381t()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3931y c3931y = (C3931y) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3931y.m17868C0(this.f21601a.mo17381t());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3931y.m17868C0(this.f21601a.mo17381t());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: l */
    public void mo17152l(List<Integer> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3931y)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 2) {
                int iMo17366C = this.f21601a.mo17366C();
                m17433W(iMo17366C);
                int iMo17370d = this.f21601a.mo17370d() + iMo17366C;
                do {
                    list.add(Integer.valueOf(this.f21601a.mo17378q()));
                } while (this.f21601a.mo17370d() < iMo17370d);
                return;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                list.add(Integer.valueOf(this.f21601a.mo17378q()));
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B = this.f21601a.mo17365B();
                }
            } while (iMo17365B == this.f21602b);
            this.f21604d = iMo17365B;
            return;
        }
        C3931y c3931y = (C3931y) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 2) {
            int iMo17366C2 = this.f21601a.mo17366C();
            m17433W(iMo17366C2);
            int iMo17370d2 = this.f21601a.mo17370d() + iMo17366C2;
            do {
                c3931y.m17868C0(this.f21601a.mo17378q());
            } while (this.f21601a.mo17370d() < iMo17370d2);
            return;
        }
        if (iM17705b2 != 5) {
            throw InvalidProtocolBufferException.m17058d();
        }
        do {
            c3931y.m17868C0(this.f21601a.mo17378q());
            if (this.f21601a.mo17371e()) {
                return;
            } else {
                iMo17365B2 = this.f21601a.mo17365B();
            }
        } while (iMo17365B2 == this.f21602b);
        this.f21604d = iMo17365B2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: m */
    public int mo17153m() throws IOException {
        int i14 = this.f21604d;
        if (i14 != 0) {
            this.f21602b = i14;
            this.f21604d = 0;
        } else {
            this.f21602b = this.f21601a.mo17365B();
        }
        int i15 = this.f21602b;
        if (i15 == 0 || i15 == this.f21603c) {
            return Integer.MAX_VALUE;
        }
        return C3915q1.m17704a(i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: n */
    public void mo17154n(List<String> list) throws IOException {
        m17435T(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: o */
    public void mo17155o(List<Float> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3925v)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 2) {
                int iMo17366C = this.f21601a.mo17366C();
                m17433W(iMo17366C);
                int iMo17370d = this.f21601a.mo17370d() + iMo17366C;
                do {
                    list.add(Float.valueOf(this.f21601a.mo17380s()));
                } while (this.f21601a.mo17370d() < iMo17370d);
                return;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                list.add(Float.valueOf(this.f21601a.mo17380s()));
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B = this.f21601a.mo17365B();
                }
            } while (iMo17365B == this.f21602b);
            this.f21604d = iMo17365B;
            return;
        }
        C3925v c3925v = (C3925v) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 2) {
            int iMo17366C2 = this.f21601a.mo17366C();
            m17433W(iMo17366C2);
            int iMo17370d2 = this.f21601a.mo17370d() + iMo17366C2;
            do {
                c3925v.m17818k(this.f21601a.mo17380s());
            } while (this.f21601a.mo17370d() < iMo17370d2);
            return;
        }
        if (iM17705b2 != 5) {
            throw InvalidProtocolBufferException.m17058d();
        }
        do {
            c3925v.m17818k(this.f21601a.mo17380s());
            if (this.f21601a.mo17371e()) {
                return;
            } else {
                iMo17365B2 = this.f21601a.mo17365B();
            }
        } while (iMo17365B2 == this.f21602b);
        this.f21604d = iMo17365B2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: p */
    public boolean mo17156p() throws IOException {
        int i14;
        if (this.f21601a.mo17371e() || (i14 = this.f21602b) == this.f21603c) {
            return false;
        }
        return this.f21601a.mo17368E(i14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: q */
    public void mo17157q(List<AbstractC3886h> list) throws IOException {
        int iMo17365B;
        if (C3915q1.m17705b(this.f21602b) != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        do {
            list.add(mo17147g());
            if (this.f21601a.mo17371e()) {
                return;
            } else {
                iMo17365B = this.f21601a.mo17365B();
            }
        } while (iMo17365B == this.f21602b);
        this.f21604d = iMo17365B;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: r */
    public void mo17158r(List<Double> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3898l)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 1) {
                do {
                    list.add(Double.valueOf(this.f21601a.mo17376o()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17366C = this.f21601a.mo17366C();
            m17434X(iMo17366C);
            int iMo17370d = this.f21601a.mo17370d() + iMo17366C;
            do {
                list.add(Double.valueOf(this.f21601a.mo17376o()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            return;
        }
        C3898l c3898l = (C3898l) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 1) {
            do {
                c3898l.m17531k(this.f21601a.mo17376o());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17366C2 = this.f21601a.mo17366C();
        m17434X(iMo17366C2);
        int iMo17370d2 = this.f21601a.mo17370d() + iMo17366C2;
        do {
            c3898l.m17531k(this.f21601a.mo17376o());
        } while (this.f21601a.mo17370d() < iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    public double readDouble() throws IOException {
        m17432V(1);
        return this.f21601a.mo17376o();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    public float readFloat() throws IOException {
        m17432V(5);
        return this.f21601a.mo17380s();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: s */
    public long mo17159s() throws IOException {
        m17432V(0);
        return this.f21601a.mo17382u();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: t */
    public long mo17160t() throws IOException {
        m17432V(1);
        return this.f21601a.mo17379r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: u */
    public void mo17161u(List<Integer> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3931y)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 2) {
                int iMo17366C = this.f21601a.mo17366C();
                m17433W(iMo17366C);
                int iMo17370d = this.f21601a.mo17370d() + iMo17366C;
                do {
                    list.add(Integer.valueOf(this.f21601a.mo17383v()));
                } while (this.f21601a.mo17370d() < iMo17370d);
                return;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                list.add(Integer.valueOf(this.f21601a.mo17383v()));
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B = this.f21601a.mo17365B();
                }
            } while (iMo17365B == this.f21602b);
            this.f21604d = iMo17365B;
            return;
        }
        C3931y c3931y = (C3931y) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 2) {
            int iMo17366C2 = this.f21601a.mo17366C();
            m17433W(iMo17366C2);
            int iMo17370d2 = this.f21601a.mo17370d() + iMo17366C2;
            do {
                c3931y.m17868C0(this.f21601a.mo17383v());
            } while (this.f21601a.mo17370d() < iMo17370d2);
            return;
        }
        if (iM17705b2 != 5) {
            throw InvalidProtocolBufferException.m17058d();
        }
        do {
            c3931y.m17868C0(this.f21601a.mo17383v());
            if (this.f21601a.mo17371e()) {
                return;
            } else {
                iMo17365B2 = this.f21601a.mo17365B();
            }
        } while (iMo17365B2 == this.f21602b);
        this.f21604d = iMo17365B2;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: v */
    public boolean mo17162v() throws IOException {
        m17432V(0);
        return this.f21601a.mo17374m();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: w */
    public void mo17163w(List<Long> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3884g0)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Long.valueOf(this.f21601a.mo17367D()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Long.valueOf(this.f21601a.mo17367D()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3884g0.m17226l(this.f21601a.mo17367D());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3884g0.m17226l(this.f21601a.mo17367D());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: x */
    public void mo17164x(List<Long> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3884g0)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Long.valueOf(this.f21601a.mo17382u()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Long.valueOf(this.f21601a.mo17382u()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3884g0.m17226l(this.f21601a.mo17382u());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3884g0.m17226l(this.f21601a.mo17382u());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: y */
    public void mo17165y(List<Integer> list) throws IOException {
        int iMo17365B;
        int iMo17365B2;
        if (!(list instanceof C3931y)) {
            int iM17705b = C3915q1.m17705b(this.f21602b);
            if (iM17705b == 0) {
                do {
                    list.add(Integer.valueOf(this.f21601a.mo17377p()));
                    if (this.f21601a.mo17371e()) {
                        return;
                    } else {
                        iMo17365B = this.f21601a.mo17365B();
                    }
                } while (iMo17365B == this.f21602b);
                this.f21604d = iMo17365B;
                return;
            }
            if (iM17705b != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iMo17370d = this.f21601a.mo17370d() + this.f21601a.mo17366C();
            do {
                list.add(Integer.valueOf(this.f21601a.mo17377p()));
            } while (this.f21601a.mo17370d() < iMo17370d);
            m17431U(iMo17370d);
            return;
        }
        C3931y c3931y = (C3931y) list;
        int iM17705b2 = C3915q1.m17705b(this.f21602b);
        if (iM17705b2 == 0) {
            do {
                c3931y.m17868C0(this.f21601a.mo17377p());
                if (this.f21601a.mo17371e()) {
                    return;
                } else {
                    iMo17365B2 = this.f21601a.mo17365B();
                }
            } while (iMo17365B2 == this.f21602b);
            this.f21604d = iMo17365B2;
            return;
        }
        if (iM17705b2 != 2) {
            throw InvalidProtocolBufferException.m17058d();
        }
        int iMo17370d2 = this.f21601a.mo17370d() + this.f21601a.mo17366C();
        do {
            c3931y.m17868C0(this.f21601a.mo17377p());
        } while (this.f21601a.mo17370d() < iMo17370d2);
        m17431U(iMo17370d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
    /* renamed from: z */
    public void mo17166z(List<String> list) throws IOException {
        m17435T(list, true);
    }
}
