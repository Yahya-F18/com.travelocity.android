package com.google.protobuf;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19523v1;
import com.google.protobuf.C19531z;
import java.io.IOException;

/* compiled from: ArrayDecoders.java */
/* renamed from: com.google.protobuf.e */
/* loaded from: classes11.dex */
public final class C19470e {

    /* renamed from: a */
    public static volatile int f64379a = 100;

    /* compiled from: ArrayDecoders.java */
    /* renamed from: com.google.protobuf.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64380a;

        static {
            int[] iArr = new int[C19523v1.b.values().length];
            f64380a = iArr;
            try {
                iArr[C19523v1.b.f64692f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64380a[C19523v1.b.f64693g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64380a[C19523v1.b.f64694h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64380a[C19523v1.b.f64695i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64380a[C19523v1.b.f64696j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64380a[C19523v1.b.f64704r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64380a[C19523v1.b.f64697k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64380a[C19523v1.b.f64707u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64380a[C19523v1.b.f64698l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f64380a[C19523v1.b.f64706t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f64380a[C19523v1.b.f64699m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f64380a[C19523v1.b.f64708v.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f64380a[C19523v1.b.f64709w.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f64380a[C19523v1.b.f64705s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f64380a[C19523v1.b.f64703q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f64380a[C19523v1.b.f64700n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f64380a[C19523v1.b.f64701o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f64380a[C19523v1.b.f64702p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* compiled from: ArrayDecoders.java */
    /* renamed from: com.google.protobuf.e$b */
    public static final class b {

        /* renamed from: a */
        public int f64381a;

        /* renamed from: b */
        public long f64382b;

        /* renamed from: c */
        public Object f64383c;

        /* renamed from: d */
        public final C19500o f64384d;

        /* renamed from: e */
        public int f64385e;

        public b(C19500o c19500o) {
            c19500o.getClass();
            this.f64384d = c19500o;
        }
    }

    /* renamed from: A */
    public static int m54183A(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19486j0 c19486j0 = (C19486j0) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            iM54192J = m54195M(bArr, iM54192J, bVar);
            c19486j0.m54486l(bVar.f64382b);
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: B */
    public static int m54184B(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19529y c19529y = (C19529y) iVar;
        int iM54192J = m54192J(bArr, i15, bVar);
        c19529y.mo55051C0(AbstractC19482i.m54345c(bVar.f64381a));
        while (iM54192J < i16) {
            int iM54192J2 = m54192J(bArr, iM54192J, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54192J = m54192J(bArr, iM54192J2, bVar);
            c19529y.mo55051C0(AbstractC19482i.m54345c(bVar.f64381a));
        }
        return iM54192J;
    }

    /* renamed from: C */
    public static int m54185C(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19486j0 c19486j0 = (C19486j0) iVar;
        int iM54195M = m54195M(bArr, i15, bVar);
        c19486j0.m54486l(AbstractC19482i.m54346d(bVar.f64382b));
        while (iM54195M < i16) {
            int iM54192J = m54192J(bArr, iM54195M, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54195M = m54195M(bArr, iM54192J, bVar);
            c19486j0.m54486l(AbstractC19482i.m54346d(bVar.f64382b));
        }
        return iM54195M;
    }

    /* renamed from: D */
    public static int m54186D(byte[] bArr, int i14, b bVar) throws InvalidProtocolBufferException {
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a;
        if (i15 < 0) {
            throw InvalidProtocolBufferException.m54139g();
        }
        if (i15 == 0) {
            bVar.f64383c = "";
            return iM54192J;
        }
        bVar.f64383c = new String(bArr, iM54192J, i15, C19531z.f64754b);
        return iM54192J + i15;
    }

    /* renamed from: E */
    public static int m54187E(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM54192J = m54192J(bArr, i15, bVar);
        int i17 = bVar.f64381a;
        if (i17 < 0) {
            throw InvalidProtocolBufferException.m54139g();
        }
        if (i17 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, iM54192J, i17, C19531z.f64754b));
            iM54192J += i17;
        }
        while (iM54192J < i16) {
            int iM54192J2 = m54192J(bArr, iM54192J, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54192J = m54192J(bArr, iM54192J2, bVar);
            int i18 = bVar.f64381a;
            if (i18 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            if (i18 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, iM54192J, i18, C19531z.f64754b));
                iM54192J += i18;
            }
        }
        return iM54192J;
    }

    /* renamed from: F */
    public static int m54188F(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM54192J = m54192J(bArr, i15, bVar);
        int i17 = bVar.f64381a;
        if (i17 < 0) {
            throw InvalidProtocolBufferException.m54139g();
        }
        if (i17 == 0) {
            iVar.add("");
        } else {
            int i18 = iM54192J + i17;
            if (!C19520u1.m54905t(bArr, iM54192J, i18)) {
                throw InvalidProtocolBufferException.m54136d();
            }
            iVar.add(new String(bArr, iM54192J, i17, C19531z.f64754b));
            iM54192J = i18;
        }
        while (iM54192J < i16) {
            int iM54192J2 = m54192J(bArr, iM54192J, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54192J = m54192J(bArr, iM54192J2, bVar);
            int i19 = bVar.f64381a;
            if (i19 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            if (i19 == 0) {
                iVar.add("");
            } else {
                int i24 = iM54192J + i19;
                if (!C19520u1.m54905t(bArr, iM54192J, i24)) {
                    throw InvalidProtocolBufferException.m54136d();
                }
                iVar.add(new String(bArr, iM54192J, i19, C19531z.f64754b));
                iM54192J = i24;
            }
        }
        return iM54192J;
    }

    /* renamed from: G */
    public static int m54189G(byte[] bArr, int i14, b bVar) throws InvalidProtocolBufferException {
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a;
        if (i15 < 0) {
            throw InvalidProtocolBufferException.m54139g();
        }
        if (i15 == 0) {
            bVar.f64383c = "";
            return iM54192J;
        }
        bVar.f64383c = C19520u1.m54893h(bArr, iM54192J, i15);
        return iM54192J + i15;
    }

    /* renamed from: H */
    public static int m54190H(int i14, byte[] bArr, int i15, int i16, C19508q1 c19508q1, b bVar) throws InvalidProtocolBufferException {
        if (C19523v1.m55028a(i14) == 0) {
            throw InvalidProtocolBufferException.m54135c();
        }
        int iM55029b = C19523v1.m55029b(i14);
        if (iM55029b == 0) {
            int iM54195M = m54195M(bArr, i15, bVar);
            c19508q1.m54744r(i14, Long.valueOf(bVar.f64382b));
            return iM54195M;
        }
        if (iM55029b == 1) {
            c19508q1.m54744r(i14, Long.valueOf(m54210k(bArr, i15)));
            return i15 + 8;
        }
        if (iM55029b == 2) {
            int iM54192J = m54192J(bArr, i15, bVar);
            int i17 = bVar.f64381a;
            if (i17 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            if (i17 > bArr.length - iM54192J) {
                throw InvalidProtocolBufferException.m54143n();
            }
            if (i17 == 0) {
                c19508q1.m54744r(i14, AbstractC19479h.f64410e);
            } else {
                c19508q1.m54744r(i14, AbstractC19479h.m54284u(bArr, iM54192J, i17));
            }
            return iM54192J + i17;
        }
        if (iM55029b != 3) {
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54135c();
            }
            c19508q1.m54744r(i14, Integer.valueOf(m54208i(bArr, i15)));
            return i15 + 4;
        }
        C19508q1 c19508q1M54729o = C19508q1.m54729o();
        int i18 = (i14 & (-8)) | 4;
        int i19 = bVar.f64385e + 1;
        bVar.f64385e = i19;
        m54200a(i19);
        int i24 = 0;
        while (true) {
            if (i15 >= i16) {
                break;
            }
            int iM54192J2 = m54192J(bArr, i15, bVar);
            i24 = bVar.f64381a;
            if (i24 == i18) {
                i15 = iM54192J2;
                break;
            }
            i15 = m54190H(i24, bArr, iM54192J2, i16, c19508q1M54729o, bVar);
        }
        bVar.f64385e--;
        if (i15 > i16 || i24 != i18) {
            throw InvalidProtocolBufferException.m54140h();
        }
        c19508q1.m54744r(i14, c19508q1M54729o);
        return i15;
    }

    /* renamed from: I */
    public static int m54191I(int i14, byte[] bArr, int i15, b bVar) {
        int i16 = i14 & 127;
        int i17 = i15 + 1;
        byte b14 = bArr[i15];
        if (b14 >= 0) {
            bVar.f64381a = i16 | (b14 << 7);
            return i17;
        }
        int i18 = i16 | ((b14 & Byte.MAX_VALUE) << 7);
        int i19 = i15 + 2;
        byte b15 = bArr[i17];
        if (b15 >= 0) {
            bVar.f64381a = i18 | (b15 << 14);
            return i19;
        }
        int i24 = i18 | ((b15 & Byte.MAX_VALUE) << 14);
        int i25 = i15 + 3;
        byte b16 = bArr[i19];
        if (b16 >= 0) {
            bVar.f64381a = i24 | (b16 << 21);
            return i25;
        }
        int i26 = i24 | ((b16 & Byte.MAX_VALUE) << 21);
        int i27 = i15 + 4;
        byte b17 = bArr[i25];
        if (b17 >= 0) {
            bVar.f64381a = i26 | (b17 << 28);
            return i27;
        }
        int i28 = i26 | ((b17 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i29 = i27 + 1;
            if (bArr[i27] >= 0) {
                bVar.f64381a = i28;
                return i29;
            }
            i27 = i29;
        }
    }

    /* renamed from: J */
    public static int m54192J(byte[] bArr, int i14, b bVar) {
        int i15 = i14 + 1;
        byte b14 = bArr[i14];
        if (b14 < 0) {
            return m54191I(b14, bArr, i15, bVar);
        }
        bVar.f64381a = b14;
        return i15;
    }

    /* renamed from: K */
    public static int m54193K(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19529y c19529y = (C19529y) iVar;
        int iM54192J = m54192J(bArr, i15, bVar);
        c19529y.mo55051C0(bVar.f64381a);
        while (iM54192J < i16) {
            int iM54192J2 = m54192J(bArr, iM54192J, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54192J = m54192J(bArr, iM54192J2, bVar);
            c19529y.mo55051C0(bVar.f64381a);
        }
        return iM54192J;
    }

    /* renamed from: L */
    public static int m54194L(long j14, byte[] bArr, int i14, b bVar) {
        int i15 = i14 + 1;
        byte b14 = bArr[i14];
        long j15 = (j14 & 127) | ((b14 & Byte.MAX_VALUE) << 7);
        int i16 = 7;
        while (b14 < 0) {
            int i17 = i15 + 1;
            byte b15 = bArr[i15];
            i16 += 7;
            j15 |= (b15 & Byte.MAX_VALUE) << i16;
            i15 = i17;
            b14 = b15;
        }
        bVar.f64382b = j15;
        return i15;
    }

    /* renamed from: M */
    public static int m54195M(byte[] bArr, int i14, b bVar) {
        int i15 = i14 + 1;
        long j14 = bArr[i14];
        if (j14 < 0) {
            return m54194L(j14, bArr, i15, bVar);
        }
        bVar.f64382b = j14;
        return i15;
    }

    /* renamed from: N */
    public static int m54196N(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19486j0 c19486j0 = (C19486j0) iVar;
        int iM54195M = m54195M(bArr, i15, bVar);
        c19486j0.m54486l(bVar.f64382b);
        while (iM54195M < i16) {
            int iM54192J = m54192J(bArr, iM54195M, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54195M = m54195M(bArr, iM54192J, bVar);
            c19486j0.m54486l(bVar.f64382b);
        }
        return iM54195M;
    }

    /* renamed from: O */
    public static int m54197O(Object obj, InterfaceC19487j1 interfaceC19487j1, byte[] bArr, int i14, int i15, int i16, b bVar) throws IOException {
        int i17 = bVar.f64385e + 1;
        bVar.f64385e = i17;
        m54200a(i17);
        int iM54998e0 = ((C19522v0) interfaceC19487j1).m54998e0(obj, bArr, i14, i15, i16, bVar);
        bVar.f64385e--;
        bVar.f64383c = obj;
        return iM54998e0;
    }

    /* renamed from: P */
    public static int m54198P(Object obj, InterfaceC19487j1 interfaceC19487j1, byte[] bArr, int i14, int i15, b bVar) throws IOException {
        int iM54191I = i14 + 1;
        int i16 = bArr[i14];
        if (i16 < 0) {
            iM54191I = m54191I(i16, bArr, iM54191I, bVar);
            i16 = bVar.f64381a;
        }
        int i17 = iM54191I;
        if (i16 < 0 || i16 > i15 - i17) {
            throw InvalidProtocolBufferException.m54143n();
        }
        int i18 = bVar.f64385e + 1;
        bVar.f64385e = i18;
        m54200a(i18);
        int i19 = i17 + i16;
        interfaceC19487j1.mo54500i(obj, bArr, i17, i19, bVar);
        bVar.f64385e--;
        bVar.f64383c = obj;
        return i19;
    }

    /* renamed from: Q */
    public static int m54199Q(int i14, byte[] bArr, int i15, int i16, b bVar) throws InvalidProtocolBufferException {
        if (C19523v1.m55028a(i14) == 0) {
            throw InvalidProtocolBufferException.m54135c();
        }
        int iM55029b = C19523v1.m55029b(i14);
        if (iM55029b == 0) {
            return m54195M(bArr, i15, bVar);
        }
        if (iM55029b == 1) {
            return i15 + 8;
        }
        if (iM55029b == 2) {
            return m54192J(bArr, i15, bVar) + bVar.f64381a;
        }
        if (iM55029b != 3) {
            if (iM55029b == 5) {
                return i15 + 4;
            }
            throw InvalidProtocolBufferException.m54135c();
        }
        int i17 = (i14 & (-8)) | 4;
        int i18 = 0;
        while (i15 < i16) {
            i15 = m54192J(bArr, i15, bVar);
            i18 = bVar.f64381a;
            if (i18 == i17) {
                break;
            }
            i15 = m54199Q(i18, bArr, i15, i16, bVar);
        }
        if (i15 > i16 || i18 != i17) {
            throw InvalidProtocolBufferException.m54140h();
        }
        return i15;
    }

    /* renamed from: a */
    public static void m54200a(int i14) throws InvalidProtocolBufferException {
        if (i14 >= f64379a) {
            throw InvalidProtocolBufferException.m54141i();
        }
    }

    /* renamed from: b */
    public static int m54201b(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19473f c19473f = (C19473f) iVar;
        int iM54195M = m54195M(bArr, i15, bVar);
        c19473f.m54238l(bVar.f64382b != 0);
        while (iM54195M < i16) {
            int iM54192J = m54192J(bArr, iM54195M, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54195M = m54195M(bArr, iM54192J, bVar);
            c19473f.m54238l(bVar.f64382b != 0);
        }
        return iM54195M;
    }

    /* renamed from: c */
    public static int m54202c(byte[] bArr, int i14, b bVar) throws InvalidProtocolBufferException {
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a;
        if (i15 < 0) {
            throw InvalidProtocolBufferException.m54139g();
        }
        if (i15 > bArr.length - iM54192J) {
            throw InvalidProtocolBufferException.m54143n();
        }
        if (i15 == 0) {
            bVar.f64383c = AbstractC19479h.f64410e;
            return iM54192J;
        }
        bVar.f64383c = AbstractC19479h.m54284u(bArr, iM54192J, i15);
        return iM54192J + i15;
    }

    /* renamed from: d */
    public static int m54203d(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM54192J = m54192J(bArr, i15, bVar);
        int i17 = bVar.f64381a;
        if (i17 < 0) {
            throw InvalidProtocolBufferException.m54139g();
        }
        if (i17 > bArr.length - iM54192J) {
            throw InvalidProtocolBufferException.m54143n();
        }
        if (i17 == 0) {
            iVar.add(AbstractC19479h.f64410e);
        } else {
            iVar.add(AbstractC19479h.m54284u(bArr, iM54192J, i17));
            iM54192J += i17;
        }
        while (iM54192J < i16) {
            int iM54192J2 = m54192J(bArr, iM54192J, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54192J = m54192J(bArr, iM54192J2, bVar);
            int i18 = bVar.f64381a;
            if (i18 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            if (i18 > bArr.length - iM54192J) {
                throw InvalidProtocolBufferException.m54143n();
            }
            if (i18 == 0) {
                iVar.add(AbstractC19479h.f64410e);
            } else {
                iVar.add(AbstractC19479h.m54284u(bArr, iM54192J, i18));
                iM54192J += i18;
            }
        }
        return iM54192J;
    }

    /* renamed from: e */
    public static double m54204e(byte[] bArr, int i14) {
        return Double.longBitsToDouble(m54210k(bArr, i14));
    }

    /* renamed from: f */
    public static int m54205f(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19491l c19491l = (C19491l) iVar;
        c19491l.m54562k(m54204e(bArr, i15));
        int i17 = i15 + 8;
        while (i17 < i16) {
            int iM54192J = m54192J(bArr, i17, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            c19491l.m54562k(m54204e(bArr, iM54192J));
            i17 = iM54192J + 8;
        }
        return i17;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: g */
    public static int m54206g(int i14, byte[] bArr, int i15, int i16, AbstractC19527x.c<?, ?> cVar, AbstractC19527x.e<?, ?> eVar, AbstractC19505p1<C19508q1, C19508q1> abstractC19505p1, b bVar) throws IOException {
        int i17;
        int i18;
        C19515t<AbstractC19527x.d> c19515t = cVar.extensions;
        int i19 = i14 >>> 3;
        if (eVar.f64741d.mo54804f() && eVar.f64741d.mo54805g()) {
            switch (a.f64380a[eVar.m55043b().ordinal()]) {
                case 1:
                    C19491l c19491l = new C19491l();
                    int iM54219t = m54219t(bArr, i15, c19491l, bVar);
                    c19515t.m54799y(eVar.f64741d, c19491l);
                    return iM54219t;
                case 2:
                    C19521v c19521v = new C19521v();
                    int iM54222w = m54222w(bArr, i15, c19521v, bVar);
                    c19515t.m54799y(eVar.f64741d, c19521v);
                    return iM54222w;
                case 3:
                case 4:
                    C19486j0 c19486j0 = new C19486j0();
                    int iM54183A = m54183A(bArr, i15, c19486j0, bVar);
                    c19515t.m54799y(eVar.f64741d, c19486j0);
                    return iM54183A;
                case 5:
                case 6:
                    C19529y c19529y = new C19529y();
                    int iM54225z = m54225z(bArr, i15, c19529y, bVar);
                    c19515t.m54799y(eVar.f64741d, c19529y);
                    return iM54225z;
                case 7:
                case 8:
                    C19486j0 c19486j02 = new C19486j0();
                    int iM54221v = m54221v(bArr, i15, c19486j02, bVar);
                    c19515t.m54799y(eVar.f64741d, c19486j02);
                    return iM54221v;
                case 9:
                case 10:
                    C19529y c19529y2 = new C19529y();
                    int iM54220u = m54220u(bArr, i15, c19529y2, bVar);
                    c19515t.m54799y(eVar.f64741d, c19529y2);
                    return iM54220u;
                case 11:
                    C19473f c19473f = new C19473f();
                    int iM54218s = m54218s(bArr, i15, c19473f, bVar);
                    c19515t.m54799y(eVar.f64741d, c19473f);
                    return iM54218s;
                case 12:
                    C19529y c19529y3 = new C19529y();
                    int iM54223x = m54223x(bArr, i15, c19529y3, bVar);
                    c19515t.m54799y(eVar.f64741d, c19529y3);
                    return iM54223x;
                case 13:
                    C19486j0 c19486j03 = new C19486j0();
                    int iM54224y = m54224y(bArr, i15, c19486j03, bVar);
                    c19515t.m54799y(eVar.f64741d, c19486j03);
                    return iM54224y;
                case 14:
                    C19529y c19529y4 = new C19529y();
                    int iM54225z2 = m54225z(bArr, i15, c19529y4, bVar);
                    C19493l1.m54629z(cVar, i19, c19529y4, eVar.f64741d.m55042b(), null, abstractC19505p1);
                    c19515t.m54799y(eVar.f64741d, c19529y4);
                    return iM54225z2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f64741d.mo54802d());
            }
        }
        Object objValueOf = null;
        if (eVar.m55043b() == C19523v1.b.f64705s) {
            i15 = m54192J(bArr, i15, bVar);
            if (eVar.f64741d.m55042b().findValueByNumber(bVar.f64381a) == null) {
                C19493l1.m54583J(cVar, i19, bVar.f64381a, null, abstractC19505p1);
                return i15;
            }
            objValueOf = Integer.valueOf(bVar.f64381a);
        } else {
            switch (a.f64380a[eVar.m55043b().ordinal()]) {
                case 1:
                    i17 = i15;
                    objValueOf = Double.valueOf(m54204e(bArr, i17));
                    i15 = i17 + 8;
                    break;
                case 2:
                    i18 = i15;
                    objValueOf = Float.valueOf(m54212m(bArr, i18));
                    i15 = i18 + 4;
                    break;
                case 3:
                case 4:
                    i15 = m54195M(bArr, i15, bVar);
                    objValueOf = Long.valueOf(bVar.f64382b);
                    break;
                case 5:
                case 6:
                    i15 = m54192J(bArr, i15, bVar);
                    objValueOf = Integer.valueOf(bVar.f64381a);
                    break;
                case 7:
                case 8:
                    i17 = i15;
                    objValueOf = Long.valueOf(m54210k(bArr, i17));
                    i15 = i17 + 8;
                    break;
                case 9:
                case 10:
                    i18 = i15;
                    objValueOf = Integer.valueOf(m54208i(bArr, i18));
                    i15 = i18 + 4;
                    break;
                case 11:
                    i15 = m54195M(bArr, i15, bVar);
                    objValueOf = Boolean.valueOf(bVar.f64382b != 0);
                    break;
                case 12:
                    i15 = m54192J(bArr, i15, bVar);
                    objValueOf = Integer.valueOf(AbstractC19482i.m54345c(bVar.f64381a));
                    break;
                case 13:
                    i15 = m54195M(bArr, i15, bVar);
                    objValueOf = Long.valueOf(AbstractC19482i.m54346d(bVar.f64382b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i15 = m54202c(bArr, i15, bVar);
                    objValueOf = bVar.f64383c;
                    break;
                case 16:
                    i15 = m54186D(bArr, i15, bVar);
                    objValueOf = bVar.f64383c;
                    break;
                case 17:
                    int i24 = (i19 << 3) | 4;
                    InterfaceC19487j1 interfaceC19487j1M54231c = C19472e1.m54229a().m54231c(eVar.m55044c().getClass());
                    if (eVar.m55046e()) {
                        int iM54214o = m54214o(interfaceC19487j1M54231c, bArr, i15, i16, i24, bVar);
                        c19515t.m54785a(eVar.f64741d, bVar.f64383c);
                        return iM54214o;
                    }
                    Object objM54788i = c19515t.m54788i(eVar.f64741d);
                    if (objM54788i == null) {
                        objM54788i = interfaceC19487j1M54231c.mo54497f();
                        c19515t.m54799y(eVar.f64741d, objM54788i);
                    }
                    return m54197O(objM54788i, interfaceC19487j1M54231c, bArr, i15, i16, i24, bVar);
                case 18:
                    InterfaceC19487j1 interfaceC19487j1M54231c2 = C19472e1.m54229a().m54231c(eVar.m55044c().getClass());
                    if (eVar.m55046e()) {
                        int iM54216q = m54216q(interfaceC19487j1M54231c2, bArr, i15, i16, bVar);
                        c19515t.m54785a(eVar.f64741d, bVar.f64383c);
                        return iM54216q;
                    }
                    Object objM54788i2 = c19515t.m54788i(eVar.f64741d);
                    if (objM54788i2 == null) {
                        objM54788i2 = interfaceC19487j1M54231c2.mo54497f();
                        c19515t.m54799y(eVar.f64741d, objM54788i2);
                    }
                    return m54198P(objM54788i2, interfaceC19487j1M54231c2, bArr, i15, i16, bVar);
            }
        }
        if (eVar.m55046e()) {
            c19515t.m54785a(eVar.f64741d, objValueOf);
            return i15;
        }
        c19515t.m54799y(eVar.f64741d, objValueOf);
        return i15;
    }

    /* renamed from: h */
    public static int m54207h(int i14, byte[] bArr, int i15, int i16, Object obj, InterfaceC19513s0 interfaceC19513s0, AbstractC19505p1<C19508q1, C19508q1> abstractC19505p1, b bVar) throws IOException {
        AbstractC19527x.e eVarM54685a = bVar.f64384d.m54685a(interfaceC19513s0, i14 >>> 3);
        if (eVarM54685a == null) {
            return m54190H(i14, bArr, i15, i16, C19522v0.m54980x(obj), bVar);
        }
        AbstractC19527x.c cVar = (AbstractC19527x.c) obj;
        cVar.m55040b();
        return m54206g(i14, bArr, i15, i16, cVar, eVarM54685a, abstractC19505p1, bVar);
    }

    /* renamed from: i */
    public static int m54208i(byte[] bArr, int i14) {
        return ((bArr[i14 + 3] & 255) << 24) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16);
    }

    /* renamed from: j */
    public static int m54209j(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19529y c19529y = (C19529y) iVar;
        c19529y.mo55051C0(m54208i(bArr, i15));
        int i17 = i15 + 4;
        while (i17 < i16) {
            int iM54192J = m54192J(bArr, i17, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            c19529y.mo55051C0(m54208i(bArr, iM54192J));
            i17 = iM54192J + 4;
        }
        return i17;
    }

    /* renamed from: k */
    public static long m54210k(byte[] bArr, int i14) {
        return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
    }

    /* renamed from: l */
    public static int m54211l(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19486j0 c19486j0 = (C19486j0) iVar;
        c19486j0.m54486l(m54210k(bArr, i15));
        int i17 = i15 + 8;
        while (i17 < i16) {
            int iM54192J = m54192J(bArr, i17, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            c19486j0.m54486l(m54210k(bArr, iM54192J));
            i17 = iM54192J + 8;
        }
        return i17;
    }

    /* renamed from: m */
    public static float m54212m(byte[] bArr, int i14) {
        return Float.intBitsToFloat(m54208i(bArr, i14));
    }

    /* renamed from: n */
    public static int m54213n(int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) {
        C19521v c19521v = (C19521v) iVar;
        c19521v.m54952k(m54212m(bArr, i15));
        int i17 = i15 + 4;
        while (i17 < i16) {
            int iM54192J = m54192J(bArr, i17, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            c19521v.m54952k(m54212m(bArr, iM54192J));
            i17 = iM54192J + 4;
        }
        return i17;
    }

    /* renamed from: o */
    public static int m54214o(InterfaceC19487j1 interfaceC19487j1, byte[] bArr, int i14, int i15, int i16, b bVar) throws IOException {
        Object objMo54497f = interfaceC19487j1.mo54497f();
        int iM54197O = m54197O(objMo54497f, interfaceC19487j1, bArr, i14, i15, i16, bVar);
        interfaceC19487j1.mo54495d(objMo54497f);
        bVar.f64383c = objMo54497f;
        return iM54197O;
    }

    /* renamed from: p */
    public static int m54215p(InterfaceC19487j1 interfaceC19487j1, int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) throws IOException {
        int i17 = (i14 & (-8)) | 4;
        int iM54214o = m54214o(interfaceC19487j1, bArr, i15, i16, i17, bVar);
        iVar.add(bVar.f64383c);
        while (iM54214o < i16) {
            int iM54192J = m54192J(bArr, iM54214o, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54214o = m54214o(interfaceC19487j1, bArr, iM54192J, i16, i17, bVar);
            iVar.add(bVar.f64383c);
        }
        return iM54214o;
    }

    /* renamed from: q */
    public static int m54216q(InterfaceC19487j1 interfaceC19487j1, byte[] bArr, int i14, int i15, b bVar) throws IOException {
        Object objMo54497f = interfaceC19487j1.mo54497f();
        int iM54198P = m54198P(objMo54497f, interfaceC19487j1, bArr, i14, i15, bVar);
        interfaceC19487j1.mo54495d(objMo54497f);
        bVar.f64383c = objMo54497f;
        return iM54198P;
    }

    /* renamed from: r */
    public static int m54217r(InterfaceC19487j1<?> interfaceC19487j1, int i14, byte[] bArr, int i15, int i16, C19531z.i<?> iVar, b bVar) throws IOException {
        int iM54216q = m54216q(interfaceC19487j1, bArr, i15, i16, bVar);
        iVar.add(bVar.f64383c);
        while (iM54216q < i16) {
            int iM54192J = m54192J(bArr, iM54216q, bVar);
            if (i14 != bVar.f64381a) {
                break;
            }
            iM54216q = m54216q(interfaceC19487j1, bArr, iM54192J, i16, bVar);
            iVar.add(bVar.f64383c);
        }
        return iM54216q;
    }

    /* renamed from: s */
    public static int m54218s(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19473f c19473f = (C19473f) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            iM54192J = m54195M(bArr, iM54192J, bVar);
            c19473f.m54238l(bVar.f64382b != 0);
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: t */
    public static int m54219t(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19491l c19491l = (C19491l) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            c19491l.m54562k(m54204e(bArr, iM54192J));
            iM54192J += 8;
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: u */
    public static int m54220u(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19529y c19529y = (C19529y) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            c19529y.mo55051C0(m54208i(bArr, iM54192J));
            iM54192J += 4;
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: v */
    public static int m54221v(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19486j0 c19486j0 = (C19486j0) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            c19486j0.m54486l(m54210k(bArr, iM54192J));
            iM54192J += 8;
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: w */
    public static int m54222w(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19521v c19521v = (C19521v) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            c19521v.m54952k(m54212m(bArr, iM54192J));
            iM54192J += 4;
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: x */
    public static int m54223x(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19529y c19529y = (C19529y) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            iM54192J = m54192J(bArr, iM54192J, bVar);
            c19529y.mo55051C0(AbstractC19482i.m54345c(bVar.f64381a));
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: y */
    public static int m54224y(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19486j0 c19486j0 = (C19486j0) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            iM54192J = m54195M(bArr, iM54192J, bVar);
            c19486j0.m54486l(AbstractC19482i.m54346d(bVar.f64382b));
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }

    /* renamed from: z */
    public static int m54225z(byte[] bArr, int i14, C19531z.i<?> iVar, b bVar) throws IOException {
        C19529y c19529y = (C19529y) iVar;
        int iM54192J = m54192J(bArr, i14, bVar);
        int i15 = bVar.f64381a + iM54192J;
        while (iM54192J < i15) {
            iM54192J = m54192J(bArr, iM54192J, bVar);
            c19529y.mo55051C0(bVar.f64381a);
        }
        if (iM54192J == i15) {
            return iM54192J;
        }
        throw InvalidProtocolBufferException.m54143n();
    }
}
