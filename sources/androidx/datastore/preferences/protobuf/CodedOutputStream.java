package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3912p1;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class CodedOutputStream extends AbstractC3883g {

    /* renamed from: c */
    public static final Logger f21456c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d */
    public static final boolean f21457d = C3909o1.m17592C();

    /* renamed from: a */
    public C3895k f21458a;

    /* renamed from: b */
    public boolean f21459b;

    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public OutOfSpaceException(Throwable th4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th4);
        }

        public OutOfSpaceException(String str, Throwable th4) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th4);
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.CodedOutputStream$b */
    public static abstract class AbstractC3862b extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f21460e;

        /* renamed from: f */
        public final int f21461f;

        /* renamed from: g */
        public int f21462g;

        /* renamed from: h */
        public int f21463h;

        public AbstractC3862b(int i14) {
            super();
            if (i14 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i14, 20)];
            this.f21460e = bArr;
            this.f21461f = bArr.length;
        }

        /* renamed from: b1 */
        public final void m17041b1(byte b14) {
            byte[] bArr = this.f21460e;
            int i14 = this.f21462g;
            this.f21462g = i14 + 1;
            bArr[i14] = b14;
            this.f21463h++;
        }

        /* renamed from: c1 */
        public final void m17042c1(int i14) {
            byte[] bArr = this.f21460e;
            int i15 = this.f21462g;
            int i16 = i15 + 1;
            this.f21462g = i16;
            bArr[i15] = (byte) (i14 & SuggestionResultType.REGION);
            int i17 = i15 + 2;
            this.f21462g = i17;
            bArr[i16] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
            int i18 = i15 + 3;
            this.f21462g = i18;
            bArr[i17] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
            this.f21462g = i15 + 4;
            bArr[i18] = (byte) ((i14 >> 24) & SuggestionResultType.REGION);
            this.f21463h += 4;
        }

        /* renamed from: d1 */
        public final void m17043d1(long j14) {
            byte[] bArr = this.f21460e;
            int i14 = this.f21462g;
            int i15 = i14 + 1;
            this.f21462g = i15;
            bArr[i14] = (byte) (j14 & 255);
            int i16 = i14 + 2;
            this.f21462g = i16;
            bArr[i15] = (byte) ((j14 >> 8) & 255);
            int i17 = i14 + 3;
            this.f21462g = i17;
            bArr[i16] = (byte) ((j14 >> 16) & 255);
            int i18 = i14 + 4;
            this.f21462g = i18;
            bArr[i17] = (byte) (255 & (j14 >> 24));
            int i19 = i14 + 5;
            this.f21462g = i19;
            bArr[i18] = (byte) (((int) (j14 >> 32)) & SuggestionResultType.REGION);
            int i24 = i14 + 6;
            this.f21462g = i24;
            bArr[i19] = (byte) (((int) (j14 >> 40)) & SuggestionResultType.REGION);
            int i25 = i14 + 7;
            this.f21462g = i25;
            bArr[i24] = (byte) (((int) (j14 >> 48)) & SuggestionResultType.REGION);
            this.f21462g = i14 + 8;
            bArr[i25] = (byte) (((int) (j14 >> 56)) & SuggestionResultType.REGION);
            this.f21463h += 8;
        }

        /* renamed from: e1 */
        public final void m17044e1(int i14) {
            if (i14 >= 0) {
                m17046g1(i14);
            } else {
                m17047h1(i14);
            }
        }

        /* renamed from: f1 */
        public final void m17045f1(int i14, int i15) {
            m17046g1(C3915q1.m17706c(i14, i15));
        }

        /* renamed from: g1 */
        public final void m17046g1(int i14) {
            if (!CodedOutputStream.f21457d) {
                while ((i14 & (-128)) != 0) {
                    byte[] bArr = this.f21460e;
                    int i15 = this.f21462g;
                    this.f21462g = i15 + 1;
                    bArr[i15] = (byte) ((i14 & 127) | 128);
                    this.f21463h++;
                    i14 >>>= 7;
                }
                byte[] bArr2 = this.f21460e;
                int i16 = this.f21462g;
                this.f21462g = i16 + 1;
                bArr2[i16] = (byte) i14;
                this.f21463h++;
                return;
            }
            long j14 = this.f21462g;
            while ((i14 & (-128)) != 0) {
                byte[] bArr3 = this.f21460e;
                int i17 = this.f21462g;
                this.f21462g = i17 + 1;
                C3909o1.m17597H(bArr3, i17, (byte) ((i14 & 127) | 128));
                i14 >>>= 7;
            }
            byte[] bArr4 = this.f21460e;
            int i18 = this.f21462g;
            this.f21462g = i18 + 1;
            C3909o1.m17597H(bArr4, i18, (byte) i14);
            this.f21463h += (int) (this.f21462g - j14);
        }

        /* renamed from: h1 */
        public final void m17047h1(long j14) {
            if (!CodedOutputStream.f21457d) {
                while ((j14 & (-128)) != 0) {
                    byte[] bArr = this.f21460e;
                    int i14 = this.f21462g;
                    this.f21462g = i14 + 1;
                    bArr[i14] = (byte) ((((int) j14) & 127) | 128);
                    this.f21463h++;
                    j14 >>>= 7;
                }
                byte[] bArr2 = this.f21460e;
                int i15 = this.f21462g;
                this.f21462g = i15 + 1;
                bArr2[i15] = (byte) j14;
                this.f21463h++;
                return;
            }
            long j15 = this.f21462g;
            while ((j14 & (-128)) != 0) {
                byte[] bArr3 = this.f21460e;
                int i16 = this.f21462g;
                this.f21462g = i16 + 1;
                C3909o1.m17597H(bArr3, i16, (byte) ((((int) j14) & 127) | 128));
                j14 >>>= 7;
            }
            byte[] bArr4 = this.f21460e;
            int i17 = this.f21462g;
            this.f21462g = i17 + 1;
            C3909o1.m17597H(bArr4, i17, (byte) j14);
            this.f21463h += (int) (this.f21462g - j15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public final int mo17023i0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* renamed from: androidx.datastore.preferences.protobuf.CodedOutputStream$d */
    public static final class C3864d extends AbstractC3862b {

        /* renamed from: i */
        public final OutputStream f21468i;

        public C3864d(OutputStream outputStream, int i14) {
            super(i14);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f21468i = outputStream;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public void mo16995E0(int i14, int i15) throws IOException {
            m17051j1(20);
            m17045f1(i14, 0);
            m17044e1(i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public void mo16996F0(int i14) throws IOException {
            if (i14 >= 0) {
                mo17015Y0(i14);
            } else {
                mo17018a1(i14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: I0 */
        public void mo16999I0(int i14, InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) throws IOException {
            mo17013W0(i14, 2);
            m17054m1(interfaceC3911p0, interfaceC3879e1);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: J0 */
        public void mo17000J0(InterfaceC3911p0 interfaceC3911p0) throws IOException {
            mo17015Y0(interfaceC3911p0.getSerializedSize());
            interfaceC3911p0.mo17661a(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: K0 */
        public void mo17001K0(int i14, InterfaceC3911p0 interfaceC3911p0) throws IOException {
            mo17013W0(1, 3);
            mo17014X0(2, i14);
            m17053l1(3, interfaceC3911p0);
            mo17013W0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: L0 */
        public void mo17002L0(int i14, AbstractC3886h abstractC3886h) throws IOException {
            mo17013W0(1, 3);
            mo17014X0(2, i14);
            mo17029o0(3, abstractC3886h);
            mo17013W0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: U0 */
        public void mo17011U0(int i14, String str) throws IOException {
            mo17013W0(i14, 2);
            mo17012V0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: V0 */
        public void mo17012V0(String str) throws IOException {
            int iM17668g;
            try {
                int length = str.length() * 3;
                int iM16959X = CodedOutputStream.m16959X(length);
                int i14 = iM16959X + length;
                int i15 = this.f21461f;
                if (i14 > i15) {
                    byte[] bArr = new byte[length];
                    int iM17667f = C3912p1.m17667f(str, bArr, 0, length);
                    mo17015Y0(iM17667f);
                    mo17017a(bArr, 0, iM17667f);
                    return;
                }
                if (i14 > i15 - this.f21462g) {
                    m17050i1();
                }
                int iM16959X2 = CodedOutputStream.m16959X(str.length());
                int i16 = this.f21462g;
                try {
                    if (iM16959X2 == iM16959X) {
                        int i17 = i16 + iM16959X2;
                        this.f21462g = i17;
                        int iM17667f2 = C3912p1.m17667f(str, this.f21460e, i17, this.f21461f - i17);
                        this.f21462g = i16;
                        iM17668g = (iM17667f2 - i16) - iM16959X2;
                        m17046g1(iM17668g);
                        this.f21462g = iM17667f2;
                    } else {
                        iM17668g = C3912p1.m17668g(str);
                        m17046g1(iM17668g);
                        this.f21462g = C3912p1.m17667f(str, this.f21460e, this.f21462g, iM17668g);
                    }
                    this.f21463h += iM17668g;
                } catch (C3912p1.d e14) {
                    this.f21463h -= this.f21462g - i16;
                    this.f21462g = i16;
                    throw e14;
                } catch (ArrayIndexOutOfBoundsException e15) {
                    throw new OutOfSpaceException(e15);
                }
            } catch (C3912p1.d e16) {
                m17021d0(str, e16);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: W0 */
        public void mo17013W0(int i14, int i15) throws IOException {
            mo17015Y0(C3915q1.m17706c(i14, i15));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: X0 */
        public void mo17014X0(int i14, int i15) throws IOException {
            m17051j1(20);
            m17045f1(i14, 0);
            m17046g1(i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: Y0 */
        public void mo17015Y0(int i14) throws IOException {
            m17051j1(5);
            m17046g1(i14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: Z0 */
        public void mo17016Z0(int i14, long j14) throws IOException {
            m17051j1(20);
            m17045f1(i14, 0);
            m17047h1(j14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC3883g
        /* renamed from: a */
        public void mo17017a(byte[] bArr, int i14, int i15) throws IOException {
            m17052k1(bArr, i14, i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: a1 */
        public void mo17018a1(long j14) throws IOException {
            m17051j1(10);
            m17047h1(j14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: c0 */
        public void mo17020c0() throws IOException {
            if (this.f21462g > 0) {
                m17050i1();
            }
        }

        /* renamed from: i1 */
        public final void m17050i1() throws IOException {
            this.f21468i.write(this.f21460e, 0, this.f21462g);
            this.f21462g = 0;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public void mo17024j0(byte b14) throws IOException {
            if (this.f21462g == this.f21461f) {
                m17050i1();
            }
            m17041b1(b14);
        }

        /* renamed from: j1 */
        public final void m17051j1(int i14) throws IOException {
            if (this.f21461f - this.f21462g < i14) {
                m17050i1();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: k0 */
        public void mo17025k0(int i14, boolean z14) throws IOException {
            m17051j1(11);
            m17045f1(i14, 0);
            m17041b1(z14 ? (byte) 1 : (byte) 0);
        }

        /* renamed from: k1 */
        public void m17052k1(byte[] bArr, int i14, int i15) throws IOException {
            int i16 = this.f21461f;
            int i17 = this.f21462g;
            if (i16 - i17 >= i15) {
                System.arraycopy(bArr, i14, this.f21460e, i17, i15);
                this.f21462g += i15;
                this.f21463h += i15;
                return;
            }
            int i18 = i16 - i17;
            System.arraycopy(bArr, i14, this.f21460e, i17, i18);
            int i19 = i14 + i18;
            int i24 = i15 - i18;
            this.f21462g = this.f21461f;
            this.f21463h += i18;
            m17050i1();
            if (i24 <= this.f21461f) {
                System.arraycopy(bArr, i19, this.f21460e, 0, i24);
                this.f21462g = i24;
            } else {
                this.f21468i.write(bArr, i19, i24);
            }
            this.f21463h += i24;
        }

        /* renamed from: l1 */
        public void m17053l1(int i14, InterfaceC3911p0 interfaceC3911p0) throws IOException {
            mo17013W0(i14, 2);
            mo17000J0(interfaceC3911p0);
        }

        /* renamed from: m1 */
        public void m17054m1(InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) throws IOException {
            mo17015Y0(((AbstractC3865a) interfaceC3911p0).m17069e(interfaceC3879e1));
            interfaceC3879e1.mo17198h(interfaceC3911p0, this.f21458a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: n0 */
        public void mo17028n0(byte[] bArr, int i14, int i15) throws IOException {
            mo17015Y0(i15);
            m17052k1(bArr, i14, i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public void mo17029o0(int i14, AbstractC3886h abstractC3886h) throws IOException {
            mo17013W0(i14, 2);
            mo17030p0(abstractC3886h);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public void mo17030p0(AbstractC3886h abstractC3886h) throws IOException {
            mo17015Y0(abstractC3886h.size());
            abstractC3886h.mo17305J(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: u0 */
        public void mo17035u0(int i14, int i15) throws IOException {
            m17051j1(14);
            m17045f1(i14, 5);
            m17042c1(i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: v0 */
        public void mo17036v0(int i14) throws IOException {
            m17051j1(4);
            m17042c1(i14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: w0 */
        public void mo17037w0(int i14, long j14) throws IOException {
            m17051j1(18);
            m17045f1(i14, 1);
            m17043d1(j14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: x0 */
        public void mo17038x0(long j14) throws IOException {
            m17051j1(8);
            m17043d1(j14);
        }
    }

    /* renamed from: A */
    public static int m16936A(int i14, C3872c0 c3872c0) {
        return m16957V(i14) + m16937B(c3872c0);
    }

    /* renamed from: B */
    public static int m16937B(C3872c0 c3872c0) {
        return m16938C(c3872c0.m17104b());
    }

    /* renamed from: C */
    public static int m16938C(int i14) {
        return m16959X(i14) + i14;
    }

    /* renamed from: D */
    public static int m16939D(int i14, InterfaceC3911p0 interfaceC3911p0) {
        return (m16957V(1) * 2) + m16958W(2, i14) + m16940E(3, interfaceC3911p0);
    }

    /* renamed from: E */
    public static int m16940E(int i14, InterfaceC3911p0 interfaceC3911p0) {
        return m16957V(i14) + m16942G(interfaceC3911p0);
    }

    /* renamed from: F */
    public static int m16941F(int i14, InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) {
        return m16957V(i14) + m16943H(interfaceC3911p0, interfaceC3879e1);
    }

    /* renamed from: G */
    public static int m16942G(InterfaceC3911p0 interfaceC3911p0) {
        return m16938C(interfaceC3911p0.getSerializedSize());
    }

    /* renamed from: H */
    public static int m16943H(InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) {
        return m16938C(((AbstractC3865a) interfaceC3911p0).m17069e(interfaceC3879e1));
    }

    /* renamed from: I */
    public static int m16944I(int i14) {
        if (i14 > 4096) {
            return 4096;
        }
        return i14;
    }

    /* renamed from: J */
    public static int m16945J(int i14, AbstractC3886h abstractC3886h) {
        return (m16957V(1) * 2) + m16958W(2, i14) + m16969g(3, abstractC3886h);
    }

    @Deprecated
    /* renamed from: K */
    public static int m16946K(int i14) {
        return m16959X(i14);
    }

    /* renamed from: L */
    public static int m16947L(int i14, int i15) {
        return m16957V(i14) + m16948M(i15);
    }

    /* renamed from: M */
    public static int m16948M(int i14) {
        return 4;
    }

    /* renamed from: N */
    public static int m16949N(int i14, long j14) {
        return m16957V(i14) + m16950O(j14);
    }

    /* renamed from: O */
    public static int m16950O(long j14) {
        return 8;
    }

    /* renamed from: P */
    public static int m16951P(int i14, int i15) {
        return m16957V(i14) + m16952Q(i15);
    }

    /* renamed from: Q */
    public static int m16952Q(int i14) {
        return m16959X(m16962a0(i14));
    }

    /* renamed from: R */
    public static int m16953R(int i14, long j14) {
        return m16957V(i14) + m16954S(j14);
    }

    /* renamed from: S */
    public static int m16954S(long j14) {
        return m16961Z(m16964b0(j14));
    }

    /* renamed from: T */
    public static int m16955T(int i14, String str) {
        return m16957V(i14) + m16956U(str);
    }

    /* renamed from: U */
    public static int m16956U(String str) {
        int length;
        try {
            length = C3912p1.m17668g(str);
        } catch (C3912p1.d unused) {
            length = str.getBytes(C3933z.f21827a).length;
        }
        return m16938C(length);
    }

    /* renamed from: V */
    public static int m16957V(int i14) {
        return m16959X(C3915q1.m17706c(i14, 0));
    }

    /* renamed from: W */
    public static int m16958W(int i14, int i15) {
        return m16957V(i14) + m16959X(i15);
    }

    /* renamed from: X */
    public static int m16959X(int i14) {
        if ((i14 & (-128)) == 0) {
            return 1;
        }
        if ((i14 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i14) == 0) {
            return 3;
        }
        return (i14 & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: Y */
    public static int m16960Y(int i14, long j14) {
        return m16957V(i14) + m16961Z(j14);
    }

    /* renamed from: Z */
    public static int m16961Z(long j14) {
        int i14;
        if (((-128) & j14) == 0) {
            return 1;
        }
        if (j14 < 0) {
            return 10;
        }
        if (((-34359738368L) & j14) != 0) {
            j14 >>>= 28;
            i14 = 6;
        } else {
            i14 = 2;
        }
        if (((-2097152) & j14) != 0) {
            i14 += 2;
            j14 >>>= 14;
        }
        return (j14 & (-16384)) != 0 ? i14 + 1 : i14;
    }

    /* renamed from: a0 */
    public static int m16962a0(int i14) {
        return (i14 >> 31) ^ (i14 << 1);
    }

    /* renamed from: b0 */
    public static long m16964b0(long j14) {
        return (j14 >> 63) ^ (j14 << 1);
    }

    /* renamed from: d */
    public static int m16965d(int i14, boolean z14) {
        return m16957V(i14) + m16966e(z14);
    }

    /* renamed from: e */
    public static int m16966e(boolean z14) {
        return 1;
    }

    /* renamed from: f */
    public static int m16967f(byte[] bArr) {
        return m16938C(bArr.length);
    }

    /* renamed from: f0 */
    public static CodedOutputStream m16968f0(OutputStream outputStream, int i14) {
        return new C3864d(outputStream, i14);
    }

    /* renamed from: g */
    public static int m16969g(int i14, AbstractC3886h abstractC3886h) {
        return m16957V(i14) + m16971h(abstractC3886h);
    }

    /* renamed from: g0 */
    public static CodedOutputStream m16970g0(byte[] bArr) {
        return m16972h0(bArr, 0, bArr.length);
    }

    /* renamed from: h */
    public static int m16971h(AbstractC3886h abstractC3886h) {
        return m16938C(abstractC3886h.size());
    }

    /* renamed from: h0 */
    public static CodedOutputStream m16972h0(byte[] bArr, int i14, int i15) {
        return new C3863c(bArr, i14, i15);
    }

    /* renamed from: i */
    public static int m16973i(int i14, double d14) {
        return m16957V(i14) + m16974j(d14);
    }

    /* renamed from: j */
    public static int m16974j(double d14) {
        return 8;
    }

    /* renamed from: k */
    public static int m16975k(int i14, int i15) {
        return m16957V(i14) + m16976l(i15);
    }

    /* renamed from: l */
    public static int m16976l(int i14) {
        return m16987w(i14);
    }

    /* renamed from: m */
    public static int m16977m(int i14, int i15) {
        return m16957V(i14) + m16978n(i15);
    }

    /* renamed from: n */
    public static int m16978n(int i14) {
        return 4;
    }

    /* renamed from: o */
    public static int m16979o(int i14, long j14) {
        return m16957V(i14) + m16980p(j14);
    }

    /* renamed from: p */
    public static int m16980p(long j14) {
        return 8;
    }

    /* renamed from: q */
    public static int m16981q(int i14, float f14) {
        return m16957V(i14) + m16982r(f14);
    }

    /* renamed from: r */
    public static int m16982r(float f14) {
        return 4;
    }

    @Deprecated
    /* renamed from: s */
    public static int m16983s(int i14, InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) {
        return (m16957V(i14) * 2) + m16985u(interfaceC3911p0, interfaceC3879e1);
    }

    @Deprecated
    /* renamed from: t */
    public static int m16984t(InterfaceC3911p0 interfaceC3911p0) {
        return interfaceC3911p0.getSerializedSize();
    }

    @Deprecated
    /* renamed from: u */
    public static int m16985u(InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) {
        return ((AbstractC3865a) interfaceC3911p0).m17069e(interfaceC3879e1);
    }

    /* renamed from: v */
    public static int m16986v(int i14, int i15) {
        return m16957V(i14) + m16987w(i15);
    }

    /* renamed from: w */
    public static int m16987w(int i14) {
        if (i14 >= 0) {
            return m16959X(i14);
        }
        return 10;
    }

    /* renamed from: x */
    public static int m16988x(int i14, long j14) {
        return m16957V(i14) + m16989y(j14);
    }

    /* renamed from: y */
    public static int m16989y(long j14) {
        return m16961Z(j14);
    }

    /* renamed from: z */
    public static int m16990z(int i14, C3872c0 c3872c0) {
        return (m16957V(1) * 2) + m16958W(2, i14) + m16936A(3, c3872c0);
    }

    @Deprecated
    /* renamed from: A0 */
    public final void m16991A0(int i14, InterfaceC3911p0 interfaceC3911p0) throws IOException {
        mo17013W0(i14, 3);
        m16993C0(interfaceC3911p0);
        mo17013W0(i14, 4);
    }

    @Deprecated
    /* renamed from: B0 */
    public final void m16992B0(int i14, InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        mo17013W0(i14, 3);
        m16994D0(interfaceC3911p0, interfaceC3879e1);
        mo17013W0(i14, 4);
    }

    @Deprecated
    /* renamed from: C0 */
    public final void m16993C0(InterfaceC3911p0 interfaceC3911p0) throws IOException {
        interfaceC3911p0.mo17661a(this);
    }

    @Deprecated
    /* renamed from: D0 */
    public final void m16994D0(InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        interfaceC3879e1.mo17198h(interfaceC3911p0, this.f21458a);
    }

    /* renamed from: E0 */
    public abstract void mo16995E0(int i14, int i15) throws IOException;

    /* renamed from: F0 */
    public abstract void mo16996F0(int i14) throws IOException;

    /* renamed from: G0 */
    public final void m16997G0(int i14, long j14) throws IOException {
        mo17016Z0(i14, j14);
    }

    /* renamed from: H0 */
    public final void m16998H0(long j14) throws IOException {
        mo17018a1(j14);
    }

    /* renamed from: I0 */
    public abstract void mo16999I0(int i14, InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) throws IOException;

    /* renamed from: J0 */
    public abstract void mo17000J0(InterfaceC3911p0 interfaceC3911p0) throws IOException;

    /* renamed from: K0 */
    public abstract void mo17001K0(int i14, InterfaceC3911p0 interfaceC3911p0) throws IOException;

    /* renamed from: L0 */
    public abstract void mo17002L0(int i14, AbstractC3886h abstractC3886h) throws IOException;

    /* renamed from: M0 */
    public final void m17003M0(int i14, int i15) throws IOException {
        mo17035u0(i14, i15);
    }

    /* renamed from: N0 */
    public final void m17004N0(int i14) throws IOException {
        mo17036v0(i14);
    }

    /* renamed from: O0 */
    public final void m17005O0(int i14, long j14) throws IOException {
        mo17037w0(i14, j14);
    }

    /* renamed from: P0 */
    public final void m17006P0(long j14) throws IOException {
        mo17038x0(j14);
    }

    /* renamed from: Q0 */
    public final void m17007Q0(int i14, int i15) throws IOException {
        mo17014X0(i14, m16962a0(i15));
    }

    /* renamed from: R0 */
    public final void m17008R0(int i14) throws IOException {
        mo17015Y0(m16962a0(i14));
    }

    /* renamed from: S0 */
    public final void m17009S0(int i14, long j14) throws IOException {
        mo17016Z0(i14, m16964b0(j14));
    }

    /* renamed from: T0 */
    public final void m17010T0(long j14) throws IOException {
        mo17018a1(m16964b0(j14));
    }

    /* renamed from: U0 */
    public abstract void mo17011U0(int i14, String str) throws IOException;

    /* renamed from: V0 */
    public abstract void mo17012V0(String str) throws IOException;

    /* renamed from: W0 */
    public abstract void mo17013W0(int i14, int i15) throws IOException;

    /* renamed from: X0 */
    public abstract void mo17014X0(int i14, int i15) throws IOException;

    /* renamed from: Y0 */
    public abstract void mo17015Y0(int i14) throws IOException;

    /* renamed from: Z0 */
    public abstract void mo17016Z0(int i14, long j14) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.AbstractC3883g
    /* renamed from: a */
    public abstract void mo17017a(byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: a1 */
    public abstract void mo17018a1(long j14) throws IOException;

    /* renamed from: c */
    public final void m17019c() {
        if (mo17023i0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: c0 */
    public abstract void mo17020c0() throws IOException;

    /* renamed from: d0 */
    public final void m17021d0(String str, C3912p1.d dVar) throws IOException {
        f21456c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C3933z.f21827a);
        try {
            mo17015Y0(bytes.length);
            mo17017a(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e14) {
            throw e14;
        } catch (IndexOutOfBoundsException e15) {
            throw new OutOfSpaceException(e15);
        }
    }

    /* renamed from: e0 */
    public boolean m17022e0() {
        return this.f21459b;
    }

    /* renamed from: i0 */
    public abstract int mo17023i0();

    /* renamed from: j0 */
    public abstract void mo17024j0(byte b14) throws IOException;

    /* renamed from: k0 */
    public abstract void mo17025k0(int i14, boolean z14) throws IOException;

    /* renamed from: l0 */
    public final void m17026l0(boolean z14) throws IOException {
        mo17024j0(z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: m0 */
    public final void m17027m0(byte[] bArr) throws IOException {
        mo17028n0(bArr, 0, bArr.length);
    }

    /* renamed from: n0 */
    public abstract void mo17028n0(byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: o0 */
    public abstract void mo17029o0(int i14, AbstractC3886h abstractC3886h) throws IOException;

    /* renamed from: p0 */
    public abstract void mo17030p0(AbstractC3886h abstractC3886h) throws IOException;

    /* renamed from: q0 */
    public final void m17031q0(int i14, double d14) throws IOException {
        mo17037w0(i14, Double.doubleToRawLongBits(d14));
    }

    /* renamed from: r0 */
    public final void m17032r0(double d14) throws IOException {
        mo17038x0(Double.doubleToRawLongBits(d14));
    }

    /* renamed from: s0 */
    public final void m17033s0(int i14, int i15) throws IOException {
        mo16995E0(i14, i15);
    }

    /* renamed from: t0 */
    public final void m17034t0(int i14) throws IOException {
        mo16996F0(i14);
    }

    /* renamed from: u0 */
    public abstract void mo17035u0(int i14, int i15) throws IOException;

    /* renamed from: v0 */
    public abstract void mo17036v0(int i14) throws IOException;

    /* renamed from: w0 */
    public abstract void mo17037w0(int i14, long j14) throws IOException;

    /* renamed from: x0 */
    public abstract void mo17038x0(long j14) throws IOException;

    /* renamed from: y0 */
    public final void m17039y0(int i14, float f14) throws IOException {
        mo17035u0(i14, Float.floatToRawIntBits(f14));
    }

    /* renamed from: z0 */
    public final void m17040z0(float f14) throws IOException {
        mo17036v0(Float.floatToRawIntBits(f14));
    }

    public CodedOutputStream() {
    }

    /* renamed from: androidx.datastore.preferences.protobuf.CodedOutputStream$c */
    public static class C3863c extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f21464e;

        /* renamed from: f */
        public final int f21465f;

        /* renamed from: g */
        public final int f21466g;

        /* renamed from: h */
        public int f21467h;

        public C3863c(byte[] bArr, int i14, int i15) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i16 = i14 + i15;
            if ((i14 | i15 | (bArr.length - i16)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            this.f21464e = bArr;
            this.f21465f = i14;
            this.f21467h = i14;
            this.f21466g = i16;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public final void mo16995E0(int i14, int i15) throws IOException {
            mo17013W0(i14, 0);
            mo16996F0(i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public final void mo16996F0(int i14) throws IOException {
            if (i14 >= 0) {
                mo17015Y0(i14);
            } else {
                mo17018a1(i14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: I0 */
        public final void mo16999I0(int i14, InterfaceC3911p0 interfaceC3911p0, InterfaceC3879e1 interfaceC3879e1) throws IOException {
            mo17013W0(i14, 2);
            mo17015Y0(((AbstractC3865a) interfaceC3911p0).m17069e(interfaceC3879e1));
            interfaceC3879e1.mo17198h(interfaceC3911p0, this.f21458a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: J0 */
        public final void mo17000J0(InterfaceC3911p0 interfaceC3911p0) throws IOException {
            mo17015Y0(interfaceC3911p0.getSerializedSize());
            interfaceC3911p0.mo17661a(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: K0 */
        public final void mo17001K0(int i14, InterfaceC3911p0 interfaceC3911p0) throws IOException {
            mo17013W0(1, 3);
            mo17014X0(2, i14);
            m17049c1(3, interfaceC3911p0);
            mo17013W0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: L0 */
        public final void mo17002L0(int i14, AbstractC3886h abstractC3886h) throws IOException {
            mo17013W0(1, 3);
            mo17014X0(2, i14);
            mo17029o0(3, abstractC3886h);
            mo17013W0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: U0 */
        public final void mo17011U0(int i14, String str) throws IOException {
            mo17013W0(i14, 2);
            mo17012V0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: V0 */
        public final void mo17012V0(String str) throws IOException {
            int i14 = this.f21467h;
            try {
                int iM16959X = CodedOutputStream.m16959X(str.length() * 3);
                int iM16959X2 = CodedOutputStream.m16959X(str.length());
                if (iM16959X2 != iM16959X) {
                    mo17015Y0(C3912p1.m17668g(str));
                    this.f21467h = C3912p1.m17667f(str, this.f21464e, this.f21467h, mo17023i0());
                    return;
                }
                int i15 = i14 + iM16959X2;
                this.f21467h = i15;
                int iM17667f = C3912p1.m17667f(str, this.f21464e, i15, mo17023i0());
                this.f21467h = i14;
                mo17015Y0((iM17667f - i14) - iM16959X2);
                this.f21467h = iM17667f;
            } catch (C3912p1.d e14) {
                this.f21467h = i14;
                m17021d0(str, e14);
            } catch (IndexOutOfBoundsException e15) {
                throw new OutOfSpaceException(e15);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: W0 */
        public final void mo17013W0(int i14, int i15) throws IOException {
            mo17015Y0(C3915q1.m17706c(i14, i15));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: X0 */
        public final void mo17014X0(int i14, int i15) throws IOException {
            mo17013W0(i14, 0);
            mo17015Y0(i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: Y0 */
        public final void mo17015Y0(int i14) throws IOException {
            if (!CodedOutputStream.f21457d || C3874d.m17115c() || mo17023i0() < 5) {
                while ((i14 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f21464e;
                        int i15 = this.f21467h;
                        this.f21467h = i15 + 1;
                        bArr[i15] = (byte) ((i14 & 127) | 128);
                        i14 >>>= 7;
                    } catch (IndexOutOfBoundsException e14) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21467h), Integer.valueOf(this.f21466g), 1), e14);
                    }
                }
                byte[] bArr2 = this.f21464e;
                int i16 = this.f21467h;
                this.f21467h = i16 + 1;
                bArr2[i16] = (byte) i14;
                return;
            }
            if ((i14 & (-128)) == 0) {
                byte[] bArr3 = this.f21464e;
                int i17 = this.f21467h;
                this.f21467h = i17 + 1;
                C3909o1.m17597H(bArr3, i17, (byte) i14);
                return;
            }
            byte[] bArr4 = this.f21464e;
            int i18 = this.f21467h;
            this.f21467h = i18 + 1;
            C3909o1.m17597H(bArr4, i18, (byte) (i14 | 128));
            int i19 = i14 >>> 7;
            if ((i19 & (-128)) == 0) {
                byte[] bArr5 = this.f21464e;
                int i24 = this.f21467h;
                this.f21467h = i24 + 1;
                C3909o1.m17597H(bArr5, i24, (byte) i19);
                return;
            }
            byte[] bArr6 = this.f21464e;
            int i25 = this.f21467h;
            this.f21467h = i25 + 1;
            C3909o1.m17597H(bArr6, i25, (byte) (i19 | 128));
            int i26 = i14 >>> 14;
            if ((i26 & (-128)) == 0) {
                byte[] bArr7 = this.f21464e;
                int i27 = this.f21467h;
                this.f21467h = i27 + 1;
                C3909o1.m17597H(bArr7, i27, (byte) i26);
                return;
            }
            byte[] bArr8 = this.f21464e;
            int i28 = this.f21467h;
            this.f21467h = i28 + 1;
            C3909o1.m17597H(bArr8, i28, (byte) (i26 | 128));
            int i29 = i14 >>> 21;
            if ((i29 & (-128)) == 0) {
                byte[] bArr9 = this.f21464e;
                int i34 = this.f21467h;
                this.f21467h = i34 + 1;
                C3909o1.m17597H(bArr9, i34, (byte) i29);
                return;
            }
            byte[] bArr10 = this.f21464e;
            int i35 = this.f21467h;
            this.f21467h = i35 + 1;
            C3909o1.m17597H(bArr10, i35, (byte) (i29 | 128));
            byte[] bArr11 = this.f21464e;
            int i36 = this.f21467h;
            this.f21467h = i36 + 1;
            C3909o1.m17597H(bArr11, i36, (byte) (i14 >>> 28));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: Z0 */
        public final void mo17016Z0(int i14, long j14) throws IOException {
            mo17013W0(i14, 0);
            mo17018a1(j14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.AbstractC3883g
        /* renamed from: a */
        public final void mo17017a(byte[] bArr, int i14, int i15) throws IOException {
            m17048b1(bArr, i14, i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: a1 */
        public final void mo17018a1(long j14) throws IOException {
            if (CodedOutputStream.f21457d && mo17023i0() >= 10) {
                while ((j14 & (-128)) != 0) {
                    byte[] bArr = this.f21464e;
                    int i14 = this.f21467h;
                    this.f21467h = i14 + 1;
                    C3909o1.m17597H(bArr, i14, (byte) ((((int) j14) & 127) | 128));
                    j14 >>>= 7;
                }
                byte[] bArr2 = this.f21464e;
                int i15 = this.f21467h;
                this.f21467h = i15 + 1;
                C3909o1.m17597H(bArr2, i15, (byte) j14);
                return;
            }
            while ((j14 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f21464e;
                    int i16 = this.f21467h;
                    this.f21467h = i16 + 1;
                    bArr3[i16] = (byte) ((((int) j14) & 127) | 128);
                    j14 >>>= 7;
                } catch (IndexOutOfBoundsException e14) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21467h), Integer.valueOf(this.f21466g), 1), e14);
                }
            }
            byte[] bArr4 = this.f21464e;
            int i17 = this.f21467h;
            this.f21467h = i17 + 1;
            bArr4[i17] = (byte) j14;
        }

        /* renamed from: b1 */
        public final void m17048b1(byte[] bArr, int i14, int i15) throws IOException {
            try {
                System.arraycopy(bArr, i14, this.f21464e, this.f21467h, i15);
                this.f21467h += i15;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21467h), Integer.valueOf(this.f21466g), Integer.valueOf(i15)), e14);
            }
        }

        /* renamed from: c1 */
        public final void m17049c1(int i14, InterfaceC3911p0 interfaceC3911p0) throws IOException {
            mo17013W0(i14, 2);
            mo17000J0(interfaceC3911p0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public final int mo17023i0() {
            return this.f21466g - this.f21467h;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public final void mo17024j0(byte b14) throws IOException {
            try {
                byte[] bArr = this.f21464e;
                int i14 = this.f21467h;
                this.f21467h = i14 + 1;
                bArr[i14] = b14;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21467h), Integer.valueOf(this.f21466g), 1), e14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: k0 */
        public final void mo17025k0(int i14, boolean z14) throws IOException {
            mo17013W0(i14, 0);
            mo17024j0(z14 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: n0 */
        public final void mo17028n0(byte[] bArr, int i14, int i15) throws IOException {
            mo17015Y0(i15);
            m17048b1(bArr, i14, i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public final void mo17029o0(int i14, AbstractC3886h abstractC3886h) throws IOException {
            mo17013W0(i14, 2);
            mo17030p0(abstractC3886h);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public final void mo17030p0(AbstractC3886h abstractC3886h) throws IOException {
            mo17015Y0(abstractC3886h.size());
            abstractC3886h.mo17305J(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: u0 */
        public final void mo17035u0(int i14, int i15) throws IOException {
            mo17013W0(i14, 5);
            mo17036v0(i15);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: v0 */
        public final void mo17036v0(int i14) throws IOException {
            try {
                byte[] bArr = this.f21464e;
                int i15 = this.f21467h;
                int i16 = i15 + 1;
                this.f21467h = i16;
                bArr[i15] = (byte) (i14 & SuggestionResultType.REGION);
                int i17 = i15 + 2;
                this.f21467h = i17;
                bArr[i16] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
                int i18 = i15 + 3;
                this.f21467h = i18;
                bArr[i17] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
                this.f21467h = i15 + 4;
                bArr[i18] = (byte) ((i14 >> 24) & SuggestionResultType.REGION);
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21467h), Integer.valueOf(this.f21466g), 1), e14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: w0 */
        public final void mo17037w0(int i14, long j14) throws IOException {
            mo17013W0(i14, 1);
            mo17038x0(j14);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: x0 */
        public final void mo17038x0(long j14) throws IOException {
            try {
                byte[] bArr = this.f21464e;
                int i14 = this.f21467h;
                int i15 = i14 + 1;
                this.f21467h = i15;
                bArr[i14] = (byte) (((int) j14) & SuggestionResultType.REGION);
                int i16 = i14 + 2;
                this.f21467h = i16;
                bArr[i15] = (byte) (((int) (j14 >> 8)) & SuggestionResultType.REGION);
                int i17 = i14 + 3;
                this.f21467h = i17;
                bArr[i16] = (byte) (((int) (j14 >> 16)) & SuggestionResultType.REGION);
                int i18 = i14 + 4;
                this.f21467h = i18;
                bArr[i17] = (byte) (((int) (j14 >> 24)) & SuggestionResultType.REGION);
                int i19 = i14 + 5;
                this.f21467h = i19;
                bArr[i18] = (byte) (((int) (j14 >> 32)) & SuggestionResultType.REGION);
                int i24 = i14 + 6;
                this.f21467h = i24;
                bArr[i19] = (byte) (((int) (j14 >> 40)) & SuggestionResultType.REGION);
                int i25 = i14 + 7;
                this.f21467h = i25;
                bArr[i24] = (byte) (((int) (j14 >> 48)) & SuggestionResultType.REGION);
                this.f21467h = i14 + 8;
                bArr[i25] = (byte) (((int) (j14 >> 56)) & SuggestionResultType.REGION);
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f21467h), Integer.valueOf(this.f21466g), 1), e14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        /* renamed from: c0 */
        public void mo17020c0() {
        }
    }
}
