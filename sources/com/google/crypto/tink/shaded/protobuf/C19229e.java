package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.C19270r1;
import java.io.IOException;

/* compiled from: ArrayDecoders.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.e */
/* loaded from: classes10.dex */
public final class C19229e {

    /* compiled from: ArrayDecoders.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63479a;

        static {
            int[] iArr = new int[C19270r1.b.values().length];
            f63479a = iArr;
            try {
                iArr[C19270r1.b.f63626f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63479a[C19270r1.b.f63627g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63479a[C19270r1.b.f63628h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63479a[C19270r1.b.f63629i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63479a[C19270r1.b.f63630j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63479a[C19270r1.b.f63638r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63479a[C19270r1.b.f63631k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f63479a[C19270r1.b.f63641u.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f63479a[C19270r1.b.f63632l.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f63479a[C19270r1.b.f63640t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f63479a[C19270r1.b.f63633m.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f63479a[C19270r1.b.f63642v.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f63479a[C19270r1.b.f63643w.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f63479a[C19270r1.b.f63639s.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f63479a[C19270r1.b.f63637q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f63479a[C19270r1.b.f63634n.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f63479a[C19270r1.b.f63635o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f63479a[C19270r1.b.f63636p.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* compiled from: ArrayDecoders.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.e$b */
    public static final class b {

        /* renamed from: a */
        public int f63480a;

        /* renamed from: b */
        public long f63481b;

        /* renamed from: c */
        public Object f63482c;

        /* renamed from: d */
        public final C19262p f63483d;

        public b(C19262p c19262p) {
            c19262p.getClass();
            this.f63483d = c19262p;
        }
    }

    /* renamed from: A */
    public static int m52458A(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19286z c19286z = (C19286z) iVar;
        int iM52466I = m52466I(bArr, i15, bVar);
        c19286z.m53231C0(AbstractC19244j.m52740b(bVar.f63480a));
        while (iM52466I < i16) {
            int iM52466I2 = m52466I(bArr, iM52466I, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52466I = m52466I(bArr, iM52466I2, bVar);
            c19286z.m53231C0(AbstractC19244j.m52740b(bVar.f63480a));
        }
        return iM52466I;
    }

    /* renamed from: B */
    public static int m52459B(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19239h0 c19239h0 = (C19239h0) iVar;
        int iM52469L = m52469L(bArr, i15, bVar);
        c19239h0.m52608l(AbstractC19244j.m52741c(bVar.f63481b));
        while (iM52469L < i16) {
            int iM52466I = m52466I(bArr, iM52469L, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52469L = m52469L(bArr, iM52466I, bVar);
            c19239h0.m52608l(AbstractC19244j.m52741c(bVar.f63481b));
        }
        return iM52469L;
    }

    /* renamed from: C */
    public static int m52460C(byte[] bArr, int i14, b bVar) throws InvalidProtocolBufferException {
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a;
        if (i15 < 0) {
            throw InvalidProtocolBufferException.m52397f();
        }
        if (i15 == 0) {
            bVar.f63482c = "";
            return iM52466I;
        }
        bVar.f63482c = new String(bArr, iM52466I, i15, C19218a0.f63435a);
        return iM52466I + i15;
    }

    /* renamed from: D */
    public static int m52461D(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM52466I = m52466I(bArr, i15, bVar);
        int i17 = bVar.f63480a;
        if (i17 < 0) {
            throw InvalidProtocolBufferException.m52397f();
        }
        if (i17 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, iM52466I, i17, C19218a0.f63435a));
            iM52466I += i17;
        }
        while (iM52466I < i16) {
            int iM52466I2 = m52466I(bArr, iM52466I, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52466I = m52466I(bArr, iM52466I2, bVar);
            int i18 = bVar.f63480a;
            if (i18 < 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            if (i18 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, iM52466I, i18, C19218a0.f63435a));
                iM52466I += i18;
            }
        }
        return iM52466I;
    }

    /* renamed from: E */
    public static int m52462E(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM52466I = m52466I(bArr, i15, bVar);
        int i17 = bVar.f63480a;
        if (i17 < 0) {
            throw InvalidProtocolBufferException.m52397f();
        }
        if (i17 == 0) {
            iVar.add("");
        } else {
            int i18 = iM52466I + i17;
            if (!C19267q1.m53030n(bArr, iM52466I, i18)) {
                throw InvalidProtocolBufferException.m52394c();
            }
            iVar.add(new String(bArr, iM52466I, i17, C19218a0.f63435a));
            iM52466I = i18;
        }
        while (iM52466I < i16) {
            int iM52466I2 = m52466I(bArr, iM52466I, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52466I = m52466I(bArr, iM52466I2, bVar);
            int i19 = bVar.f63480a;
            if (i19 < 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            if (i19 == 0) {
                iVar.add("");
            } else {
                int i24 = iM52466I + i19;
                if (!C19267q1.m53030n(bArr, iM52466I, i24)) {
                    throw InvalidProtocolBufferException.m52394c();
                }
                iVar.add(new String(bArr, iM52466I, i19, C19218a0.f63435a));
                iM52466I = i24;
            }
        }
        return iM52466I;
    }

    /* renamed from: F */
    public static int m52463F(byte[] bArr, int i14, b bVar) throws InvalidProtocolBufferException {
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a;
        if (i15 < 0) {
            throw InvalidProtocolBufferException.m52397f();
        }
        if (i15 == 0) {
            bVar.f63482c = "";
            return iM52466I;
        }
        bVar.f63482c = C19267q1.m53021e(bArr, iM52466I, i15);
        return iM52466I + i15;
    }

    /* renamed from: G */
    public static int m52464G(int i14, byte[] bArr, int i15, int i16, C19255m1 c19255m1, b bVar) throws InvalidProtocolBufferException {
        if (C19270r1.m53059a(i14) == 0) {
            throw InvalidProtocolBufferException.m52393b();
        }
        int iM53060b = C19270r1.m53060b(i14);
        if (iM53060b == 0) {
            int iM52469L = m52469L(bArr, i15, bVar);
            c19255m1.m52911n(i14, Long.valueOf(bVar.f63481b));
            return iM52469L;
        }
        if (iM53060b == 1) {
            c19255m1.m52911n(i14, Long.valueOf(m52481j(bArr, i15)));
            return i15 + 8;
        }
        if (iM53060b == 2) {
            int iM52466I = m52466I(bArr, i15, bVar);
            int i17 = bVar.f63480a;
            if (i17 < 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            if (i17 > bArr.length - iM52466I) {
                throw InvalidProtocolBufferException.m52400j();
            }
            if (i17 == 0) {
                c19255m1.m52911n(i14, AbstractC19241i.f63507e);
            } else {
                c19255m1.m52911n(i14, AbstractC19241i.m52679n(bArr, iM52466I, i17));
            }
            return iM52466I + i17;
        }
        if (iM53060b != 3) {
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52393b();
            }
            c19255m1.m52911n(i14, Integer.valueOf(m52479h(bArr, i15)));
            return i15 + 4;
        }
        C19255m1 c19255m1M52903l = C19255m1.m52903l();
        int i18 = (i14 & (-8)) | 4;
        int i19 = 0;
        while (true) {
            if (i15 >= i16) {
                break;
            }
            int iM52466I2 = m52466I(bArr, i15, bVar);
            i19 = bVar.f63480a;
            if (i19 == i18) {
                i15 = iM52466I2;
                break;
            }
            i15 = m52464G(i19, bArr, iM52466I2, i16, c19255m1M52903l, bVar);
        }
        if (i15 > i16 || i19 != i18) {
            throw InvalidProtocolBufferException.m52398g();
        }
        c19255m1.m52911n(i14, c19255m1M52903l);
        return i15;
    }

    /* renamed from: H */
    public static int m52465H(int i14, byte[] bArr, int i15, b bVar) {
        int i16 = i14 & 127;
        int i17 = i15 + 1;
        byte b14 = bArr[i15];
        if (b14 >= 0) {
            bVar.f63480a = i16 | (b14 << 7);
            return i17;
        }
        int i18 = i16 | ((b14 & Byte.MAX_VALUE) << 7);
        int i19 = i15 + 2;
        byte b15 = bArr[i17];
        if (b15 >= 0) {
            bVar.f63480a = i18 | (b15 << 14);
            return i19;
        }
        int i24 = i18 | ((b15 & Byte.MAX_VALUE) << 14);
        int i25 = i15 + 3;
        byte b16 = bArr[i19];
        if (b16 >= 0) {
            bVar.f63480a = i24 | (b16 << 21);
            return i25;
        }
        int i26 = i24 | ((b16 & Byte.MAX_VALUE) << 21);
        int i27 = i15 + 4;
        byte b17 = bArr[i25];
        if (b17 >= 0) {
            bVar.f63480a = i26 | (b17 << 28);
            return i27;
        }
        int i28 = i26 | ((b17 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i29 = i27 + 1;
            if (bArr[i27] >= 0) {
                bVar.f63480a = i28;
                return i29;
            }
            i27 = i29;
        }
    }

    /* renamed from: I */
    public static int m52466I(byte[] bArr, int i14, b bVar) {
        int i15 = i14 + 1;
        byte b14 = bArr[i14];
        if (b14 < 0) {
            return m52465H(b14, bArr, i15, bVar);
        }
        bVar.f63480a = b14;
        return i15;
    }

    /* renamed from: J */
    public static int m52467J(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19286z c19286z = (C19286z) iVar;
        int iM52466I = m52466I(bArr, i15, bVar);
        c19286z.m53231C0(bVar.f63480a);
        while (iM52466I < i16) {
            int iM52466I2 = m52466I(bArr, iM52466I, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52466I = m52466I(bArr, iM52466I2, bVar);
            c19286z.m53231C0(bVar.f63480a);
        }
        return iM52466I;
    }

    /* renamed from: K */
    public static int m52468K(long j14, byte[] bArr, int i14, b bVar) {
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
        bVar.f63481b = j15;
        return i15;
    }

    /* renamed from: L */
    public static int m52469L(byte[] bArr, int i14, b bVar) {
        int i15 = i14 + 1;
        long j14 = bArr[i14];
        if (j14 < 0) {
            return m52468K(j14, bArr, i15, bVar);
        }
        bVar.f63481b = j14;
        return i15;
    }

    /* renamed from: M */
    public static int m52470M(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19239h0 c19239h0 = (C19239h0) iVar;
        int iM52469L = m52469L(bArr, i15, bVar);
        c19239h0.m52608l(bVar.f63481b);
        while (iM52469L < i16) {
            int iM52466I = m52466I(bArr, iM52469L, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52469L = m52469L(bArr, iM52466I, bVar);
            c19239h0.m52608l(bVar.f63481b);
        }
        return iM52469L;
    }

    /* renamed from: N */
    public static int m52471N(int i14, byte[] bArr, int i15, int i16, b bVar) throws InvalidProtocolBufferException {
        if (C19270r1.m53059a(i14) == 0) {
            throw InvalidProtocolBufferException.m52393b();
        }
        int iM53060b = C19270r1.m53060b(i14);
        if (iM53060b == 0) {
            return m52469L(bArr, i15, bVar);
        }
        if (iM53060b == 1) {
            return i15 + 8;
        }
        if (iM53060b == 2) {
            return m52466I(bArr, i15, bVar) + bVar.f63480a;
        }
        if (iM53060b != 3) {
            if (iM53060b == 5) {
                return i15 + 4;
            }
            throw InvalidProtocolBufferException.m52393b();
        }
        int i17 = (i14 & (-8)) | 4;
        int i18 = 0;
        while (i15 < i16) {
            i15 = m52466I(bArr, i15, bVar);
            i18 = bVar.f63480a;
            if (i18 == i17) {
                break;
            }
            i15 = m52471N(i18, bArr, i15, i16, bVar);
        }
        if (i15 > i16 || i18 != i17) {
            throw InvalidProtocolBufferException.m52398g();
        }
        return i15;
    }

    /* renamed from: a */
    public static int m52472a(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19235g c19235g = (C19235g) iVar;
        int iM52469L = m52469L(bArr, i15, bVar);
        c19235g.m52585l(bVar.f63481b != 0);
        while (iM52469L < i16) {
            int iM52466I = m52466I(bArr, iM52469L, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52469L = m52469L(bArr, iM52466I, bVar);
            c19235g.m52585l(bVar.f63481b != 0);
        }
        return iM52469L;
    }

    /* renamed from: b */
    public static int m52473b(byte[] bArr, int i14, b bVar) throws InvalidProtocolBufferException {
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a;
        if (i15 < 0) {
            throw InvalidProtocolBufferException.m52397f();
        }
        if (i15 > bArr.length - iM52466I) {
            throw InvalidProtocolBufferException.m52400j();
        }
        if (i15 == 0) {
            bVar.f63482c = AbstractC19241i.f63507e;
            return iM52466I;
        }
        bVar.f63482c = AbstractC19241i.m52679n(bArr, iM52466I, i15);
        return iM52466I + i15;
    }

    /* renamed from: c */
    public static int m52474c(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) throws InvalidProtocolBufferException {
        int iM52466I = m52466I(bArr, i15, bVar);
        int i17 = bVar.f63480a;
        if (i17 < 0) {
            throw InvalidProtocolBufferException.m52397f();
        }
        if (i17 > bArr.length - iM52466I) {
            throw InvalidProtocolBufferException.m52400j();
        }
        if (i17 == 0) {
            iVar.add(AbstractC19241i.f63507e);
        } else {
            iVar.add(AbstractC19241i.m52679n(bArr, iM52466I, i17));
            iM52466I += i17;
        }
        while (iM52466I < i16) {
            int iM52466I2 = m52466I(bArr, iM52466I, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52466I = m52466I(bArr, iM52466I2, bVar);
            int i18 = bVar.f63480a;
            if (i18 < 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            if (i18 > bArr.length - iM52466I) {
                throw InvalidProtocolBufferException.m52400j();
            }
            if (i18 == 0) {
                iVar.add(AbstractC19241i.f63507e);
            } else {
                iVar.add(AbstractC19241i.m52679n(bArr, iM52466I, i18));
                iM52466I += i18;
            }
        }
        return iM52466I;
    }

    /* renamed from: d */
    public static double m52475d(byte[] bArr, int i14) {
        return Double.longBitsToDouble(m52481j(bArr, i14));
    }

    /* renamed from: e */
    public static int m52476e(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19253m c19253m = (C19253m) iVar;
        c19253m.m52887k(m52475d(bArr, i15));
        int i17 = i15 + 8;
        while (i17 < i16) {
            int iM52466I = m52466I(bArr, i17, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            c19253m.m52887k(m52475d(bArr, iM52466I));
            i17 = iM52466I + 8;
        }
        return i17;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: f */
    public static int m52477f(int i14, byte[] bArr, int i15, int i16, AbstractC19284y.c<?, ?> cVar, AbstractC19284y.e<?, ?> eVar, AbstractC19252l1<C19255m1, C19255m1> abstractC19252l1, b bVar) throws IOException {
        int i17;
        int i18;
        Object objM53148i;
        C19276u<AbstractC19284y.d> c19276u = cVar.extensions;
        int i19 = i14 >>> 3;
        if (eVar.f63775b.mo53163f() && eVar.f63775b.mo53164g()) {
            switch (a.f63479a[eVar.m53225a().ordinal()]) {
                case 1:
                    C19253m c19253m = new C19253m();
                    int iM52490s = m52490s(bArr, i15, c19253m, bVar);
                    c19276u.m53159w(eVar.f63775b, c19253m);
                    return iM52490s;
                case 2:
                    C19280w c19280w = new C19280w();
                    int iM52493v = m52493v(bArr, i15, c19280w, bVar);
                    c19276u.m53159w(eVar.f63775b, c19280w);
                    return iM52493v;
                case 3:
                case 4:
                    C19239h0 c19239h0 = new C19239h0();
                    int iM52497z = m52497z(bArr, i15, c19239h0, bVar);
                    c19276u.m53159w(eVar.f63775b, c19239h0);
                    return iM52497z;
                case 5:
                case 6:
                    C19286z c19286z = new C19286z();
                    int iM52496y = m52496y(bArr, i15, c19286z, bVar);
                    c19276u.m53159w(eVar.f63775b, c19286z);
                    return iM52496y;
                case 7:
                case 8:
                    C19239h0 c19239h02 = new C19239h0();
                    int iM52492u = m52492u(bArr, i15, c19239h02, bVar);
                    c19276u.m53159w(eVar.f63775b, c19239h02);
                    return iM52492u;
                case 9:
                case 10:
                    C19286z c19286z2 = new C19286z();
                    int iM52491t = m52491t(bArr, i15, c19286z2, bVar);
                    c19276u.m53159w(eVar.f63775b, c19286z2);
                    return iM52491t;
                case 11:
                    C19235g c19235g = new C19235g();
                    int iM52489r = m52489r(bArr, i15, c19235g, bVar);
                    c19276u.m53159w(eVar.f63775b, c19235g);
                    return iM52489r;
                case 12:
                    C19286z c19286z3 = new C19286z();
                    int iM52494w = m52494w(bArr, i15, c19286z3, bVar);
                    c19276u.m53159w(eVar.f63775b, c19286z3);
                    return iM52494w;
                case 13:
                    C19239h0 c19239h03 = new C19239h0();
                    int iM52495x = m52495x(bArr, i15, c19239h03, bVar);
                    c19276u.m53159w(eVar.f63775b, c19239h03);
                    return iM52495x;
                case 14:
                    C19286z c19286z4 = new C19286z();
                    int iM52496y2 = m52496y(bArr, i15, c19286z4, bVar);
                    C19255m1 c19255m1 = cVar.unknownFields;
                    C19255m1 c19255m12 = (C19255m1) C19240h1.m52671z(i19, c19286z4, eVar.f63775b.m53224b(), c19255m1 != C19255m1.m52899e() ? c19255m1 : null, abstractC19252l1);
                    if (c19255m12 != null) {
                        cVar.unknownFields = c19255m12;
                    }
                    c19276u.m53159w(eVar.f63775b, c19286z4);
                    return iM52496y2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f63775b.mo53161d());
            }
        }
        if (eVar.m53225a() != C19270r1.b.f63639s) {
            switch (a.f63479a[eVar.m53225a().ordinal()]) {
                case 1:
                    i17 = i15;
                    objValueOf = Double.valueOf(m52475d(bArr, i17));
                    i15 = i17 + 8;
                    break;
                case 2:
                    i18 = i15;
                    objValueOf = Float.valueOf(m52483l(bArr, i18));
                    i15 = i18 + 4;
                    break;
                case 3:
                case 4:
                    i15 = m52469L(bArr, i15, bVar);
                    objValueOf = Long.valueOf(bVar.f63481b);
                    break;
                case 5:
                case 6:
                    i15 = m52466I(bArr, i15, bVar);
                    objValueOf = Integer.valueOf(bVar.f63480a);
                    break;
                case 7:
                case 8:
                    i17 = i15;
                    objValueOf = Long.valueOf(m52481j(bArr, i17));
                    i15 = i17 + 8;
                    break;
                case 9:
                case 10:
                    i18 = i15;
                    objValueOf = Integer.valueOf(m52479h(bArr, i18));
                    i15 = i18 + 4;
                    break;
                case 11:
                    i15 = m52469L(bArr, i15, bVar);
                    objValueOf = Boolean.valueOf(bVar.f63481b != 0);
                    break;
                case 12:
                    i15 = m52466I(bArr, i15, bVar);
                    objValueOf = Integer.valueOf(AbstractC19244j.m52740b(bVar.f63480a));
                    break;
                case 13:
                    i15 = m52469L(bArr, i15, bVar);
                    objValueOf = Long.valueOf(AbstractC19244j.m52741c(bVar.f63481b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i15 = m52473b(bArr, i15, bVar);
                    objValueOf = bVar.f63482c;
                    break;
                case 16:
                    i15 = m52460C(bArr, i15, bVar);
                    objValueOf = bVar.f63482c;
                    break;
                case 17:
                    i15 = m52485n(C19222b1.m52431a().m52434d(eVar.m53226b().getClass()), bArr, i15, i16, (i19 << 3) | 4, bVar);
                    objValueOf = bVar.f63482c;
                    break;
                case 18:
                    i15 = m52487p(C19222b1.m52431a().m52434d(eVar.m53226b().getClass()), bArr, i15, i16, bVar);
                    objValueOf = bVar.f63482c;
                    break;
            }
        } else {
            i15 = m52466I(bArr, i15, bVar);
            if (eVar.f63775b.m53224b().findValueByNumber(bVar.f63480a) == null) {
                C19255m1 c19255m1M52903l = cVar.unknownFields;
                if (c19255m1M52903l == C19255m1.m52899e()) {
                    c19255m1M52903l = C19255m1.m52903l();
                    cVar.unknownFields = c19255m1M52903l;
                }
                C19240h1.m52626L(i19, bVar.f63480a, c19255m1M52903l, abstractC19252l1);
                return i15;
            }
            objValueOf = Integer.valueOf(bVar.f63480a);
        }
        if (eVar.m53228d()) {
            c19276u.m53145a(eVar.f63775b, objValueOf);
            return i15;
        }
        int i24 = a.f63479a[eVar.m53225a().ordinal()];
        if ((i24 == 17 || i24 == 18) && (objM53148i = c19276u.m53148i(eVar.f63775b)) != null) {
            objValueOf = C19218a0.m52419h(objM53148i, objValueOf);
        }
        c19276u.m53159w(eVar.f63775b, objValueOf);
        return i15;
    }

    /* renamed from: g */
    public static int m52478g(int i14, byte[] bArr, int i15, int i16, Object obj, InterfaceC19266q0 interfaceC19266q0, AbstractC19252l1<C19255m1, C19255m1> abstractC19252l1, b bVar) throws IOException {
        AbstractC19284y.e eVarM52944a = bVar.f63483d.m52944a(interfaceC19266q0, i14 >>> 3);
        if (eVarM52944a == null) {
            return m52464G(i14, bArr, i15, i16, C19275t0.m53090v(obj), bVar);
        }
        AbstractC19284y.c cVar = (AbstractC19284y.c) obj;
        cVar.m53222C();
        return m52477f(i14, bArr, i15, i16, cVar, eVarM52944a, abstractC19252l1, bVar);
    }

    /* renamed from: h */
    public static int m52479h(byte[] bArr, int i14) {
        return ((bArr[i14 + 3] & 255) << 24) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16);
    }

    /* renamed from: i */
    public static int m52480i(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19286z c19286z = (C19286z) iVar;
        c19286z.m53231C0(m52479h(bArr, i15));
        int i17 = i15 + 4;
        while (i17 < i16) {
            int iM52466I = m52466I(bArr, i17, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            c19286z.m53231C0(m52479h(bArr, iM52466I));
            i17 = iM52466I + 4;
        }
        return i17;
    }

    /* renamed from: j */
    public static long m52481j(byte[] bArr, int i14) {
        return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
    }

    /* renamed from: k */
    public static int m52482k(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19239h0 c19239h0 = (C19239h0) iVar;
        c19239h0.m52608l(m52481j(bArr, i15));
        int i17 = i15 + 8;
        while (i17 < i16) {
            int iM52466I = m52466I(bArr, i17, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            c19239h0.m52608l(m52481j(bArr, iM52466I));
            i17 = iM52466I + 8;
        }
        return i17;
    }

    /* renamed from: l */
    public static float m52483l(byte[] bArr, int i14) {
        return Float.intBitsToFloat(m52479h(bArr, i14));
    }

    /* renamed from: m */
    public static int m52484m(int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) {
        C19280w c19280w = (C19280w) iVar;
        c19280w.m53177k(m52483l(bArr, i15));
        int i17 = i15 + 4;
        while (i17 < i16) {
            int iM52466I = m52466I(bArr, i17, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            c19280w.m53177k(m52483l(bArr, iM52466I));
            i17 = iM52466I + 4;
        }
        return i17;
    }

    /* renamed from: n */
    public static int m52485n(InterfaceC19234f1 interfaceC19234f1, byte[] bArr, int i14, int i15, int i16, b bVar) throws IOException {
        C19275t0 c19275t0 = (C19275t0) interfaceC19234f1;
        Object objMo52577f = c19275t0.mo52577f();
        int iM53106c0 = c19275t0.m53106c0(objMo52577f, bArr, i14, i15, i16, bVar);
        c19275t0.mo52575d(objMo52577f);
        bVar.f63482c = objMo52577f;
        return iM53106c0;
    }

    /* renamed from: o */
    public static int m52486o(InterfaceC19234f1 interfaceC19234f1, int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) throws IOException {
        int i17 = (i14 & (-8)) | 4;
        int iM52485n = m52485n(interfaceC19234f1, bArr, i15, i16, i17, bVar);
        iVar.add(bVar.f63482c);
        while (iM52485n < i16) {
            int iM52466I = m52466I(bArr, iM52485n, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52485n = m52485n(interfaceC19234f1, bArr, iM52466I, i16, i17, bVar);
            iVar.add(bVar.f63482c);
        }
        return iM52485n;
    }

    /* renamed from: p */
    public static int m52487p(InterfaceC19234f1 interfaceC19234f1, byte[] bArr, int i14, int i15, b bVar) throws IOException {
        int iM52465H = i14 + 1;
        int i16 = bArr[i14];
        if (i16 < 0) {
            iM52465H = m52465H(i16, bArr, iM52465H, bVar);
            i16 = bVar.f63480a;
        }
        int i17 = iM52465H;
        if (i16 < 0 || i16 > i15 - i17) {
            throw InvalidProtocolBufferException.m52400j();
        }
        Object objMo52577f = interfaceC19234f1.mo52577f();
        int i18 = i17 + i16;
        interfaceC19234f1.mo52579h(objMo52577f, bArr, i17, i18, bVar);
        interfaceC19234f1.mo52575d(objMo52577f);
        bVar.f63482c = objMo52577f;
        return i18;
    }

    /* renamed from: q */
    public static int m52488q(InterfaceC19234f1<?> interfaceC19234f1, int i14, byte[] bArr, int i15, int i16, C19218a0.i<?> iVar, b bVar) throws IOException {
        int iM52487p = m52487p(interfaceC19234f1, bArr, i15, i16, bVar);
        iVar.add(bVar.f63482c);
        while (iM52487p < i16) {
            int iM52466I = m52466I(bArr, iM52487p, bVar);
            if (i14 != bVar.f63480a) {
                break;
            }
            iM52487p = m52487p(interfaceC19234f1, bArr, iM52466I, i16, bVar);
            iVar.add(bVar.f63482c);
        }
        return iM52487p;
    }

    /* renamed from: r */
    public static int m52489r(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19235g c19235g = (C19235g) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            iM52466I = m52469L(bArr, iM52466I, bVar);
            c19235g.m52585l(bVar.f63481b != 0);
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: s */
    public static int m52490s(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19253m c19253m = (C19253m) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            c19253m.m52887k(m52475d(bArr, iM52466I));
            iM52466I += 8;
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: t */
    public static int m52491t(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19286z c19286z = (C19286z) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            c19286z.m53231C0(m52479h(bArr, iM52466I));
            iM52466I += 4;
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: u */
    public static int m52492u(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19239h0 c19239h0 = (C19239h0) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            c19239h0.m52608l(m52481j(bArr, iM52466I));
            iM52466I += 8;
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: v */
    public static int m52493v(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19280w c19280w = (C19280w) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            c19280w.m53177k(m52483l(bArr, iM52466I));
            iM52466I += 4;
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: w */
    public static int m52494w(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19286z c19286z = (C19286z) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            iM52466I = m52466I(bArr, iM52466I, bVar);
            c19286z.m53231C0(AbstractC19244j.m52740b(bVar.f63480a));
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: x */
    public static int m52495x(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19239h0 c19239h0 = (C19239h0) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            iM52466I = m52469L(bArr, iM52466I, bVar);
            c19239h0.m52608l(AbstractC19244j.m52741c(bVar.f63481b));
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: y */
    public static int m52496y(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19286z c19286z = (C19286z) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            iM52466I = m52466I(bArr, iM52466I, bVar);
            c19286z.m53231C0(bVar.f63480a);
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }

    /* renamed from: z */
    public static int m52497z(byte[] bArr, int i14, C19218a0.i<?> iVar, b bVar) throws IOException {
        C19239h0 c19239h0 = (C19239h0) iVar;
        int iM52466I = m52466I(bArr, i14, bVar);
        int i15 = bVar.f63480a + iM52466I;
        while (iM52466I < i15) {
            iM52466I = m52469L(bArr, iM52466I, bVar);
            c19239h0.m52608l(bVar.f63481b);
        }
        if (iM52466I == i15) {
            return iM52466I;
        }
        throw InvalidProtocolBufferException.m52400j();
    }
}
