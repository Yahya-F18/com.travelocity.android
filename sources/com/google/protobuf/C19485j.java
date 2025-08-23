package com.google.protobuf;

import com.google.protobuf.C19523v1;
import java.io.IOException;
import java.util.List;

/* compiled from: CodedInputStreamReader.java */
/* renamed from: com.google.protobuf.j */
/* loaded from: classes11.dex */
public final class C19485j implements InterfaceC19481h1 {

    /* renamed from: a */
    public final AbstractC19482i f64485a;

    /* renamed from: b */
    public int f64486b;

    /* renamed from: c */
    public int f64487c;

    /* renamed from: d */
    public int f64488d = 0;

    /* compiled from: CodedInputStreamReader.java */
    /* renamed from: com.google.protobuf.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64489a;

        static {
            int[] iArr = new int[C19523v1.b.values().length];
            f64489a = iArr;
            try {
                iArr[C19523v1.b.f64699m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64489a[C19523v1.b.f64703q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64489a[C19523v1.b.f64692f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64489a[C19523v1.b.f64705s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64489a[C19523v1.b.f64698l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64489a[C19523v1.b.f64697k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64489a[C19523v1.b.f64693g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64489a[C19523v1.b.f64696j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64489a[C19523v1.b.f64694h.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f64489a[C19523v1.b.f64702p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f64489a[C19523v1.b.f64706t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f64489a[C19523v1.b.f64707u.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f64489a[C19523v1.b.f64708v.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f64489a[C19523v1.b.f64709w.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f64489a[C19523v1.b.f64700n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f64489a[C19523v1.b.f64704r.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f64489a[C19523v1.b.f64695i.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C19485j(AbstractC19482i abstractC19482i) {
        AbstractC19482i abstractC19482i2 = (AbstractC19482i) C19531z.m55060b(abstractC19482i, "input");
        this.f64485a = abstractC19482i2;
        abstractC19482i2.f64426d = this;
    }

    /* renamed from: P */
    public static C19485j m54469P(AbstractC19482i abstractC19482i) {
        C19485j c19485j = abstractC19482i.f64426d;
        return c19485j != null ? c19485j : new C19485j(abstractC19482i);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: A */
    public int mo54304A() throws IOException {
        m54477X(0);
        return this.f64485a.mo54380x();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: B */
    public void mo54305B(List<Long> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19486j0)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 1) {
                do {
                    list.add(Long.valueOf(this.f64485a.mo54378v()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54363H = this.f64485a.mo54363H();
            m54479Z(iMo54363H);
            int iMo54369e = this.f64485a.mo54369e() + iMo54363H;
            do {
                list.add(Long.valueOf(this.f64485a.mo54378v()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            return;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 1) {
            do {
                c19486j0.m54486l(this.f64485a.mo54378v());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54363H2 = this.f64485a.mo54363H();
        m54479Z(iMo54363H2);
        int iMo54369e2 = this.f64485a.mo54369e() + iMo54363H2;
        do {
            c19486j0.m54486l(this.f64485a.mo54378v());
        } while (this.f64485a.mo54369e() < iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: C */
    public void mo54306C(List<Integer> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19529y)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Integer.valueOf(this.f64485a.mo54363H()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Integer.valueOf(this.f64485a.mo54363H()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19529y c19529y = (C19529y) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19529y.mo55051C0(this.f64485a.mo54363H());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19529y.mo55051C0(this.f64485a.mo54363H());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: D */
    public int mo54307D() throws IOException {
        m54477X(5);
        return this.f64485a.mo54377u();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: E */
    public long mo54308E() throws IOException {
        m54477X(0);
        return this.f64485a.mo54359D();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: F */
    public String mo54309F() throws IOException {
        m54477X(2);
        return this.f64485a.mo54360E();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: G */
    public int mo54310G() throws IOException {
        m54477X(5);
        return this.f64485a.mo54356A();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: H */
    public String mo54311H() throws IOException {
        m54477X(2);
        return this.f64485a.mo54361F();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f64485a.mo54371o(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <K, V> void mo54312I(java.util.Map<K, V> r8, com.google.protobuf.C19492l0.a<K, V> r9, com.google.protobuf.C19500o r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.m54477X(r0)
            com.google.protobuf.i r1 = r7.f64485a
            int r1 = r1.mo54363H()
            com.google.protobuf.i r2 = r7.f64485a
            int r1 = r2.mo54372p(r1)
            K r2 = r9.f64506b
            V r3 = r9.f64508d
        L14:
            int r4 = r7.mo54331m()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            com.google.protobuf.i r5 = r7.f64485a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.mo54370f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.mo54334p()     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            com.google.protobuf.InvalidProtocolBufferException r4 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            com.google.protobuf.v1$b r4 = r9.f64507c     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            V r5 = r9.f64508d     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.m54472S(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            com.google.protobuf.v1$b r4 = r9.f64505a     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.m54472S(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.mo54334p()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            com.google.protobuf.InvalidProtocolBufferException r8 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            com.google.protobuf.i r7 = r7.f64485a
            r7.mo54371o(r1)
            return
        L67:
            com.google.protobuf.i r7 = r7.f64485a
            r7.mo54371o(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19485j.mo54312I(java.util.Map, com.google.protobuf.l0$a, com.google.protobuf.o):void");
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: J */
    public <T> void mo54313J(T t14, InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        m54477X(3);
        m54470Q(t14, interfaceC19487j1, c19500o);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: K */
    public <T> void mo54314K(T t14, InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        m54477X(2);
        m54471R(t14, interfaceC19487j1, c19500o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.InterfaceC19481h1
    @Deprecated
    /* renamed from: L */
    public <T> void mo54315L(List<T> list, InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        int iMo54362G;
        if (C19523v1.m55029b(this.f64486b) != 3) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int i14 = this.f64486b;
        do {
            list.add(m54473T(interfaceC19487j1, c19500o));
            if (this.f64485a.mo54370f() || this.f64488d != 0) {
                return;
            } else {
                iMo54362G = this.f64485a.mo54362G();
            }
        } while (iMo54362G == i14);
        this.f64488d = iMo54362G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: M */
    public <T> void mo54316M(List<T> list, InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        int iMo54362G;
        if (C19523v1.m55029b(this.f64486b) != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int i14 = this.f64486b;
        do {
            list.add(m54474U(interfaceC19487j1, c19500o));
            if (this.f64485a.mo54370f() || this.f64488d != 0) {
                return;
            } else {
                iMo54362G = this.f64485a.mo54362G();
            }
        } while (iMo54362G == i14);
        this.f64488d = iMo54362G;
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    @Deprecated
    /* renamed from: N */
    public <T> T mo54317N(Class<T> cls, C19500o c19500o) throws IOException {
        m54477X(3);
        return (T) m54473T(C19472e1.m54229a().m54231c(cls), c19500o);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: O */
    public <T> T mo54318O(Class<T> cls, C19500o c19500o) throws IOException {
        m54477X(2);
        return (T) m54474U(C19472e1.m54229a().m54231c(cls), c19500o);
    }

    /* renamed from: Q */
    public final <T> void m54470Q(T t14, InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        int i14 = this.f64487c;
        this.f64487c = C19523v1.m55030c(C19523v1.m55028a(this.f64486b), 4);
        try {
            interfaceC19487j1.mo54501j(t14, this, c19500o);
            if (this.f64486b == this.f64487c) {
            } else {
                throw InvalidProtocolBufferException.m54140h();
            }
        } finally {
            this.f64487c = i14;
        }
    }

    /* renamed from: R */
    public final <T> void m54471R(T t14, InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        int iMo54363H = this.f64485a.mo54363H();
        AbstractC19482i abstractC19482i = this.f64485a;
        if (abstractC19482i.f64423a >= abstractC19482i.f64424b) {
            throw InvalidProtocolBufferException.m54141i();
        }
        int iMo54372p = abstractC19482i.mo54372p(iMo54363H);
        this.f64485a.f64423a++;
        interfaceC19487j1.mo54501j(t14, this, c19500o);
        this.f64485a.mo54367a(0);
        r4.f64423a--;
        this.f64485a.mo54371o(iMo54372p);
    }

    /* renamed from: S */
    public final Object m54472S(C19523v1.b bVar, Class<?> cls, C19500o c19500o) throws IOException {
        switch (a.f64489a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo54340v());
            case 2:
                return mo54325g();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo54322d());
            case 5:
                return Integer.valueOf(mo54307D());
            case 6:
                return Long.valueOf(mo54338t());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo54304A());
            case 9:
                return Long.valueOf(mo54337s());
            case 10:
                return mo54318O(cls, c19500o);
            case 11:
                return Integer.valueOf(mo54310G());
            case 12:
                return Long.valueOf(mo54320b());
            case 13:
                return Integer.valueOf(mo54323e());
            case 14:
                return Long.valueOf(mo54308E());
            case 15:
                return mo54311H();
            case 16:
                return Integer.valueOf(mo54321c());
            case 17:
                return Long.valueOf(mo54327i());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* renamed from: T */
    public final <T> T m54473T(InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        T tMo54497f = interfaceC19487j1.mo54497f();
        m54470Q(tMo54497f, interfaceC19487j1, c19500o);
        interfaceC19487j1.mo54495d(tMo54497f);
        return tMo54497f;
    }

    /* renamed from: U */
    public final <T> T m54474U(InterfaceC19487j1<T> interfaceC19487j1, C19500o c19500o) throws IOException {
        T tMo54497f = interfaceC19487j1.mo54497f();
        m54471R(tMo54497f, interfaceC19487j1, c19500o);
        interfaceC19487j1.mo54495d(tMo54497f);
        return tMo54497f;
    }

    /* renamed from: V */
    public void m54475V(List<String> list, boolean z14) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (C19523v1.m55029b(this.f64486b) != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        if (!(list instanceof InterfaceC19480h0) || z14) {
            do {
                list.add(z14 ? mo54311H() : mo54309F());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G = this.f64485a.mo54362G();
                }
            } while (iMo54362G == this.f64486b);
            this.f64488d = iMo54362G;
            return;
        }
        InterfaceC19480h0 interfaceC19480h0 = (InterfaceC19480h0) list;
        do {
            interfaceC19480h0.mo54265r(mo54325g());
            if (this.f64485a.mo54370f()) {
                return;
            } else {
                iMo54362G2 = this.f64485a.mo54362G();
            }
        } while (iMo54362G2 == this.f64486b);
        this.f64488d = iMo54362G2;
    }

    /* renamed from: W */
    public final void m54476W(int i14) throws IOException {
        if (this.f64485a.mo54369e() != i14) {
            throw InvalidProtocolBufferException.m54143n();
        }
    }

    /* renamed from: X */
    public final void m54477X(int i14) throws IOException {
        if (C19523v1.m55029b(this.f64486b) != i14) {
            throw InvalidProtocolBufferException.m54137e();
        }
    }

    /* renamed from: Y */
    public final void m54478Y(int i14) throws IOException {
        if ((i14 & 3) != 0) {
            throw InvalidProtocolBufferException.m54140h();
        }
    }

    /* renamed from: Z */
    public final void m54479Z(int i14) throws IOException {
        if ((i14 & 7) != 0) {
            throw InvalidProtocolBufferException.m54140h();
        }
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: a */
    public void mo54319a(List<Long> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19486j0)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Long.valueOf(this.f64485a.mo54359D()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Long.valueOf(this.f64485a.mo54359D()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19486j0.m54486l(this.f64485a.mo54359D());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19486j0.m54486l(this.f64485a.mo54359D());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: b */
    public long mo54320b() throws IOException {
        m54477X(1);
        return this.f64485a.mo54357B();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: c */
    public int mo54321c() throws IOException {
        m54477X(0);
        return this.f64485a.mo54363H();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: d */
    public int mo54322d() throws IOException {
        m54477X(0);
        return this.f64485a.mo54376t();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: e */
    public int mo54323e() throws IOException {
        m54477X(0);
        return this.f64485a.mo54358C();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: f */
    public void mo54324f(List<Boolean> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19473f)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f64485a.mo54373q()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Boolean.valueOf(this.f64485a.mo54373q()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19473f c19473f = (C19473f) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19473f.m54238l(this.f64485a.mo54373q());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19473f.m54238l(this.f64485a.mo54373q());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: g */
    public AbstractC19479h mo54325g() throws IOException {
        m54477X(2);
        return this.f64485a.mo54374r();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    public int getTag() {
        return this.f64486b;
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: h */
    public void mo54326h(List<Integer> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19529y)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Integer.valueOf(this.f64485a.mo54358C()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Integer.valueOf(this.f64485a.mo54358C()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19529y c19529y = (C19529y) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19529y.mo55051C0(this.f64485a.mo54358C());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19529y.mo55051C0(this.f64485a.mo54358C());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: i */
    public long mo54327i() throws IOException {
        m54477X(0);
        return this.f64485a.mo54364I();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: j */
    public void mo54328j(List<Long> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19486j0)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 1) {
                do {
                    list.add(Long.valueOf(this.f64485a.mo54357B()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54363H = this.f64485a.mo54363H();
            m54479Z(iMo54363H);
            int iMo54369e = this.f64485a.mo54369e() + iMo54363H;
            do {
                list.add(Long.valueOf(this.f64485a.mo54357B()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            return;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 1) {
            do {
                c19486j0.m54486l(this.f64485a.mo54357B());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54363H2 = this.f64485a.mo54363H();
        m54479Z(iMo54363H2);
        int iMo54369e2 = this.f64485a.mo54369e() + iMo54363H2;
        do {
            c19486j0.m54486l(this.f64485a.mo54357B());
        } while (this.f64485a.mo54369e() < iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: k */
    public void mo54329k(List<Integer> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19529y)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Integer.valueOf(this.f64485a.mo54380x()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Integer.valueOf(this.f64485a.mo54380x()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19529y c19529y = (C19529y) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19529y.mo55051C0(this.f64485a.mo54380x());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19529y.mo55051C0(this.f64485a.mo54380x());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: l */
    public void mo54330l(List<Integer> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19529y)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 2) {
                int iMo54363H = this.f64485a.mo54363H();
                m54478Y(iMo54363H);
                int iMo54369e = this.f64485a.mo54369e() + iMo54363H;
                do {
                    list.add(Integer.valueOf(this.f64485a.mo54377u()));
                } while (this.f64485a.mo54369e() < iMo54369e);
                return;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            do {
                list.add(Integer.valueOf(this.f64485a.mo54377u()));
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G = this.f64485a.mo54362G();
                }
            } while (iMo54362G == this.f64486b);
            this.f64488d = iMo54362G;
            return;
        }
        C19529y c19529y = (C19529y) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 2) {
            int iMo54363H2 = this.f64485a.mo54363H();
            m54478Y(iMo54363H2);
            int iMo54369e2 = this.f64485a.mo54369e() + iMo54363H2;
            do {
                c19529y.mo55051C0(this.f64485a.mo54377u());
            } while (this.f64485a.mo54369e() < iMo54369e2);
            return;
        }
        if (iM55029b2 != 5) {
            throw InvalidProtocolBufferException.m54137e();
        }
        do {
            c19529y.mo55051C0(this.f64485a.mo54377u());
            if (this.f64485a.mo54370f()) {
                return;
            } else {
                iMo54362G2 = this.f64485a.mo54362G();
            }
        } while (iMo54362G2 == this.f64486b);
        this.f64488d = iMo54362G2;
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: m */
    public int mo54331m() throws IOException {
        int i14 = this.f64488d;
        if (i14 != 0) {
            this.f64486b = i14;
            this.f64488d = 0;
        } else {
            this.f64486b = this.f64485a.mo54362G();
        }
        int i15 = this.f64486b;
        if (i15 == 0 || i15 == this.f64487c) {
            return Integer.MAX_VALUE;
        }
        return C19523v1.m55028a(i15);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: n */
    public void mo54332n(List<String> list) throws IOException {
        m54475V(list, false);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: o */
    public void mo54333o(List<Float> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19521v)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 2) {
                int iMo54363H = this.f64485a.mo54363H();
                m54478Y(iMo54363H);
                int iMo54369e = this.f64485a.mo54369e() + iMo54363H;
                do {
                    list.add(Float.valueOf(this.f64485a.mo54379w()));
                } while (this.f64485a.mo54369e() < iMo54369e);
                return;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            do {
                list.add(Float.valueOf(this.f64485a.mo54379w()));
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G = this.f64485a.mo54362G();
                }
            } while (iMo54362G == this.f64486b);
            this.f64488d = iMo54362G;
            return;
        }
        C19521v c19521v = (C19521v) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 2) {
            int iMo54363H2 = this.f64485a.mo54363H();
            m54478Y(iMo54363H2);
            int iMo54369e2 = this.f64485a.mo54369e() + iMo54363H2;
            do {
                c19521v.m54952k(this.f64485a.mo54379w());
            } while (this.f64485a.mo54369e() < iMo54369e2);
            return;
        }
        if (iM55029b2 != 5) {
            throw InvalidProtocolBufferException.m54137e();
        }
        do {
            c19521v.m54952k(this.f64485a.mo54379w());
            if (this.f64485a.mo54370f()) {
                return;
            } else {
                iMo54362G2 = this.f64485a.mo54362G();
            }
        } while (iMo54362G2 == this.f64486b);
        this.f64488d = iMo54362G2;
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: p */
    public boolean mo54334p() throws IOException {
        int i14;
        if (this.f64485a.mo54370f() || (i14 = this.f64486b) == this.f64487c) {
            return false;
        }
        return this.f64485a.mo54365J(i14);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: q */
    public void mo54335q(List<AbstractC19479h> list) throws IOException {
        int iMo54362G;
        if (C19523v1.m55029b(this.f64486b) != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        do {
            list.add(mo54325g());
            if (this.f64485a.mo54370f()) {
                return;
            } else {
                iMo54362G = this.f64485a.mo54362G();
            }
        } while (iMo54362G == this.f64486b);
        this.f64488d = iMo54362G;
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: r */
    public void mo54336r(List<Double> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19491l)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 1) {
                do {
                    list.add(Double.valueOf(this.f64485a.mo54375s()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54363H = this.f64485a.mo54363H();
            m54479Z(iMo54363H);
            int iMo54369e = this.f64485a.mo54369e() + iMo54363H;
            do {
                list.add(Double.valueOf(this.f64485a.mo54375s()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            return;
        }
        C19491l c19491l = (C19491l) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 1) {
            do {
                c19491l.m54562k(this.f64485a.mo54375s());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54363H2 = this.f64485a.mo54363H();
        m54479Z(iMo54363H2);
        int iMo54369e2 = this.f64485a.mo54369e() + iMo54363H2;
        do {
            c19491l.m54562k(this.f64485a.mo54375s());
        } while (this.f64485a.mo54369e() < iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    public double readDouble() throws IOException {
        m54477X(1);
        return this.f64485a.mo54375s();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    public float readFloat() throws IOException {
        m54477X(5);
        return this.f64485a.mo54379w();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: s */
    public long mo54337s() throws IOException {
        m54477X(0);
        return this.f64485a.mo54381y();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: t */
    public long mo54338t() throws IOException {
        m54477X(1);
        return this.f64485a.mo54378v();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: u */
    public void mo54339u(List<Integer> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19529y)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 2) {
                int iMo54363H = this.f64485a.mo54363H();
                m54478Y(iMo54363H);
                int iMo54369e = this.f64485a.mo54369e() + iMo54363H;
                do {
                    list.add(Integer.valueOf(this.f64485a.mo54356A()));
                } while (this.f64485a.mo54369e() < iMo54369e);
                return;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            do {
                list.add(Integer.valueOf(this.f64485a.mo54356A()));
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G = this.f64485a.mo54362G();
                }
            } while (iMo54362G == this.f64486b);
            this.f64488d = iMo54362G;
            return;
        }
        C19529y c19529y = (C19529y) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 2) {
            int iMo54363H2 = this.f64485a.mo54363H();
            m54478Y(iMo54363H2);
            int iMo54369e2 = this.f64485a.mo54369e() + iMo54363H2;
            do {
                c19529y.mo55051C0(this.f64485a.mo54356A());
            } while (this.f64485a.mo54369e() < iMo54369e2);
            return;
        }
        if (iM55029b2 != 5) {
            throw InvalidProtocolBufferException.m54137e();
        }
        do {
            c19529y.mo55051C0(this.f64485a.mo54356A());
            if (this.f64485a.mo54370f()) {
                return;
            } else {
                iMo54362G2 = this.f64485a.mo54362G();
            }
        } while (iMo54362G2 == this.f64486b);
        this.f64488d = iMo54362G2;
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: v */
    public boolean mo54340v() throws IOException {
        m54477X(0);
        return this.f64485a.mo54373q();
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: w */
    public void mo54341w(List<Long> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19486j0)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Long.valueOf(this.f64485a.mo54364I()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Long.valueOf(this.f64485a.mo54364I()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19486j0.m54486l(this.f64485a.mo54364I());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19486j0.m54486l(this.f64485a.mo54364I());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: x */
    public void mo54342x(List<Long> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19486j0)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Long.valueOf(this.f64485a.mo54381y()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Long.valueOf(this.f64485a.mo54381y()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19486j0.m54486l(this.f64485a.mo54381y());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19486j0.m54486l(this.f64485a.mo54381y());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: y */
    public void mo54343y(List<Integer> list) throws IOException {
        int iMo54362G;
        int iMo54362G2;
        if (!(list instanceof C19529y)) {
            int iM55029b = C19523v1.m55029b(this.f64486b);
            if (iM55029b == 0) {
                do {
                    list.add(Integer.valueOf(this.f64485a.mo54376t()));
                    if (this.f64485a.mo54370f()) {
                        return;
                    } else {
                        iMo54362G = this.f64485a.mo54362G();
                    }
                } while (iMo54362G == this.f64486b);
                this.f64488d = iMo54362G;
                return;
            }
            if (iM55029b != 2) {
                throw InvalidProtocolBufferException.m54137e();
            }
            int iMo54369e = this.f64485a.mo54369e() + this.f64485a.mo54363H();
            do {
                list.add(Integer.valueOf(this.f64485a.mo54376t()));
            } while (this.f64485a.mo54369e() < iMo54369e);
            m54476W(iMo54369e);
            return;
        }
        C19529y c19529y = (C19529y) list;
        int iM55029b2 = C19523v1.m55029b(this.f64486b);
        if (iM55029b2 == 0) {
            do {
                c19529y.mo55051C0(this.f64485a.mo54376t());
                if (this.f64485a.mo54370f()) {
                    return;
                } else {
                    iMo54362G2 = this.f64485a.mo54362G();
                }
            } while (iMo54362G2 == this.f64486b);
            this.f64488d = iMo54362G2;
            return;
        }
        if (iM55029b2 != 2) {
            throw InvalidProtocolBufferException.m54137e();
        }
        int iMo54369e2 = this.f64485a.mo54369e() + this.f64485a.mo54363H();
        do {
            c19529y.mo55051C0(this.f64485a.mo54376t());
        } while (this.f64485a.mo54369e() < iMo54369e2);
        m54476W(iMo54369e2);
    }

    @Override // com.google.protobuf.InterfaceC19481h1
    /* renamed from: z */
    public void mo54344z(List<String> list) throws IOException {
        m54475V(list, true);
    }
}
