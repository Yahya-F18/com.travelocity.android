package com.google.protobuf;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.protobuf.C19520u1;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes11.dex */
public abstract class CodedOutputStream extends AbstractC19476g {

    /* renamed from: c */
    public static final Logger f64329c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d */
    public static final boolean f64330d = C19517t1.m54814I();

    /* renamed from: a */
    public C19488k f64331a;

    /* renamed from: b */
    public boolean f64332b;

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

    /* renamed from: com.google.protobuf.CodedOutputStream$b */
    public static abstract class AbstractC19455b extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f64333e;

        /* renamed from: f */
        public final int f64334f;

        /* renamed from: g */
        public int f64335g;

        /* renamed from: h */
        public int f64336h;

        public AbstractC19455b(int i14) {
            super();
            if (i14 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i14, 20)];
            this.f64333e = bArr;
            this.f64334f = bArr.length;
        }

        /* renamed from: b1 */
        public final void m54117b1(byte b14) {
            byte[] bArr = this.f64333e;
            int i14 = this.f64335g;
            this.f64335g = i14 + 1;
            bArr[i14] = b14;
            this.f64336h++;
        }

        /* renamed from: c1 */
        public final void m54118c1(int i14) {
            byte[] bArr = this.f64333e;
            int i15 = this.f64335g;
            int i16 = i15 + 1;
            this.f64335g = i16;
            bArr[i15] = (byte) (i14 & SuggestionResultType.REGION);
            int i17 = i15 + 2;
            this.f64335g = i17;
            bArr[i16] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
            int i18 = i15 + 3;
            this.f64335g = i18;
            bArr[i17] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
            this.f64335g = i15 + 4;
            bArr[i18] = (byte) ((i14 >> 24) & SuggestionResultType.REGION);
            this.f64336h += 4;
        }

        /* renamed from: d1 */
        public final void m54119d1(long j14) {
            byte[] bArr = this.f64333e;
            int i14 = this.f64335g;
            int i15 = i14 + 1;
            this.f64335g = i15;
            bArr[i14] = (byte) (j14 & 255);
            int i16 = i14 + 2;
            this.f64335g = i16;
            bArr[i15] = (byte) ((j14 >> 8) & 255);
            int i17 = i14 + 3;
            this.f64335g = i17;
            bArr[i16] = (byte) ((j14 >> 16) & 255);
            int i18 = i14 + 4;
            this.f64335g = i18;
            bArr[i17] = (byte) (255 & (j14 >> 24));
            int i19 = i14 + 5;
            this.f64335g = i19;
            bArr[i18] = (byte) (((int) (j14 >> 32)) & SuggestionResultType.REGION);
            int i24 = i14 + 6;
            this.f64335g = i24;
            bArr[i19] = (byte) (((int) (j14 >> 40)) & SuggestionResultType.REGION);
            int i25 = i14 + 7;
            this.f64335g = i25;
            bArr[i24] = (byte) (((int) (j14 >> 48)) & SuggestionResultType.REGION);
            this.f64335g = i14 + 8;
            bArr[i25] = (byte) (((int) (j14 >> 56)) & SuggestionResultType.REGION);
            this.f64336h += 8;
        }

        /* renamed from: e1 */
        public final void m54120e1(int i14) {
            if (i14 >= 0) {
                m54122g1(i14);
            } else {
                m54123h1(i14);
            }
        }

        /* renamed from: f1 */
        public final void m54121f1(int i14, int i15) {
            m54122g1(C19523v1.m55030c(i14, i15));
        }

        /* renamed from: g1 */
        public final void m54122g1(int i14) {
            if (!CodedOutputStream.f64330d) {
                while ((i14 & (-128)) != 0) {
                    byte[] bArr = this.f64333e;
                    int i15 = this.f64335g;
                    this.f64335g = i15 + 1;
                    bArr[i15] = (byte) ((i14 & 127) | 128);
                    this.f64336h++;
                    i14 >>>= 7;
                }
                byte[] bArr2 = this.f64333e;
                int i16 = this.f64335g;
                this.f64335g = i16 + 1;
                bArr2[i16] = (byte) i14;
                this.f64336h++;
                return;
            }
            long j14 = this.f64335g;
            while ((i14 & (-128)) != 0) {
                byte[] bArr3 = this.f64333e;
                int i17 = this.f64335g;
                this.f64335g = i17 + 1;
                C19517t1.m54820O(bArr3, i17, (byte) ((i14 & 127) | 128));
                i14 >>>= 7;
            }
            byte[] bArr4 = this.f64333e;
            int i18 = this.f64335g;
            this.f64335g = i18 + 1;
            C19517t1.m54820O(bArr4, i18, (byte) i14);
            this.f64336h += (int) (this.f64335g - j14);
        }

        /* renamed from: h1 */
        public final void m54123h1(long j14) {
            if (!CodedOutputStream.f64330d) {
                while ((j14 & (-128)) != 0) {
                    byte[] bArr = this.f64333e;
                    int i14 = this.f64335g;
                    this.f64335g = i14 + 1;
                    bArr[i14] = (byte) ((((int) j14) & 127) | 128);
                    this.f64336h++;
                    j14 >>>= 7;
                }
                byte[] bArr2 = this.f64333e;
                int i15 = this.f64335g;
                this.f64335g = i15 + 1;
                bArr2[i15] = (byte) j14;
                this.f64336h++;
                return;
            }
            long j15 = this.f64335g;
            while ((j14 & (-128)) != 0) {
                byte[] bArr3 = this.f64333e;
                int i16 = this.f64335g;
                this.f64335g = i16 + 1;
                C19517t1.m54820O(bArr3, i16, (byte) ((((int) j14) & 127) | 128));
                j14 >>>= 7;
            }
            byte[] bArr4 = this.f64333e;
            int i17 = this.f64335g;
            this.f64335g = i17 + 1;
            C19517t1.m54820O(bArr4, i17, (byte) j14);
            this.f64336h += (int) (this.f64335g - j15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public final int mo54099i0() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* renamed from: com.google.protobuf.CodedOutputStream$d */
    public static final class C19457d extends AbstractC19455b {

        /* renamed from: i */
        public final OutputStream f64341i;

        public C19457d(OutputStream outputStream, int i14) {
            super(i14);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f64341i = outputStream;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public void mo54071E0(int i14, int i15) throws IOException {
            m54129j1(20);
            m54121f1(i14, 0);
            m54120e1(i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public void mo54072F0(int i14) throws IOException {
            if (i14 >= 0) {
                mo54091Y0(i14);
            } else {
                mo54093a1(i14);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: I0 */
        public void mo54075I0(int i14, InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) throws IOException {
            mo54089W0(i14, 2);
            m54133n1(interfaceC19513s0, interfaceC19487j1);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: J0 */
        public void mo54076J0(InterfaceC19513s0 interfaceC19513s0) throws IOException {
            mo54091Y0(interfaceC19513s0.getSerializedSize());
            interfaceC19513s0.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: K0 */
        public void mo54077K0(int i14, InterfaceC19513s0 interfaceC19513s0) throws IOException {
            mo54089W0(1, 3);
            mo54090X0(2, i14);
            m54132m1(3, interfaceC19513s0);
            mo54089W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: L0 */
        public void mo54078L0(int i14, AbstractC19479h abstractC19479h) throws IOException {
            mo54089W0(1, 3);
            mo54090X0(2, i14);
            mo54105o0(3, abstractC19479h);
            mo54089W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: U0 */
        public void mo54087U0(int i14, String str) throws IOException {
            mo54089W0(i14, 2);
            mo54088V0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: V0 */
        public void mo54088V0(String str) throws IOException {
            int iM54895j;
            try {
                int length = str.length() * 3;
                int iM54036X = CodedOutputStream.m54036X(length);
                int i14 = iM54036X + length;
                int i15 = this.f64334f;
                if (i14 > i15) {
                    byte[] bArr = new byte[length];
                    int iM54894i = C19520u1.m54894i(str, bArr, 0, length);
                    mo54091Y0(iM54894i);
                    mo54094b(bArr, 0, iM54894i);
                    return;
                }
                if (i14 > i15 - this.f64335g) {
                    m54128i1();
                }
                int iM54036X2 = CodedOutputStream.m54036X(str.length());
                int i16 = this.f64335g;
                try {
                    if (iM54036X2 == iM54036X) {
                        int i17 = i16 + iM54036X2;
                        this.f64335g = i17;
                        int iM54894i2 = C19520u1.m54894i(str, this.f64333e, i17, this.f64334f - i17);
                        this.f64335g = i16;
                        iM54895j = (iM54894i2 - i16) - iM54036X2;
                        m54122g1(iM54895j);
                        this.f64335g = iM54894i2;
                    } else {
                        iM54895j = C19520u1.m54895j(str);
                        m54122g1(iM54895j);
                        this.f64335g = C19520u1.m54894i(str, this.f64333e, this.f64335g, iM54895j);
                    }
                    this.f64336h += iM54895j;
                } catch (C19520u1.d e14) {
                    this.f64336h -= this.f64335g - i16;
                    this.f64335g = i16;
                    throw e14;
                } catch (ArrayIndexOutOfBoundsException e15) {
                    throw new OutOfSpaceException(e15);
                }
            } catch (C19520u1.d e16) {
                m54097d0(str, e16);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: W0 */
        public void mo54089W0(int i14, int i15) throws IOException {
            mo54091Y0(C19523v1.m55030c(i14, i15));
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: X0 */
        public void mo54090X0(int i14, int i15) throws IOException {
            m54129j1(20);
            m54121f1(i14, 0);
            m54122g1(i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: Y0 */
        public void mo54091Y0(int i14) throws IOException {
            m54129j1(5);
            m54122g1(i14);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: Z0 */
        public void mo54092Z0(int i14, long j14) throws IOException {
            m54129j1(20);
            m54121f1(i14, 0);
            m54123h1(j14);
        }

        @Override // com.google.protobuf.AbstractC19476g
        /* renamed from: a */
        public void mo54124a(ByteBuffer byteBuffer) throws IOException {
            m54130k1(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: a1 */
        public void mo54093a1(long j14) throws IOException {
            m54129j1(10);
            m54123h1(j14);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.AbstractC19476g
        /* renamed from: b */
        public void mo54094b(byte[] bArr, int i14, int i15) throws IOException {
            m54131l1(bArr, i14, i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: c0 */
        public void mo54095c0() throws IOException {
            if (this.f64335g > 0) {
                m54128i1();
            }
        }

        /* renamed from: i1 */
        public final void m54128i1() throws IOException {
            this.f64341i.write(this.f64333e, 0, this.f64335g);
            this.f64335g = 0;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public void mo54100j0(byte b14) throws IOException {
            if (this.f64335g == this.f64334f) {
                m54128i1();
            }
            m54117b1(b14);
        }

        /* renamed from: j1 */
        public final void m54129j1(int i14) throws IOException {
            if (this.f64334f - this.f64335g < i14) {
                m54128i1();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: k0 */
        public void mo54101k0(int i14, boolean z14) throws IOException {
            m54129j1(11);
            m54121f1(i14, 0);
            m54117b1(z14 ? (byte) 1 : (byte) 0);
        }

        /* renamed from: k1 */
        public void m54130k1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i14 = this.f64334f;
            int i15 = this.f64335g;
            if (i14 - i15 >= iRemaining) {
                byteBuffer.get(this.f64333e, i15, iRemaining);
                this.f64335g += iRemaining;
                this.f64336h += iRemaining;
                return;
            }
            int i16 = i14 - i15;
            byteBuffer.get(this.f64333e, i15, i16);
            int i17 = iRemaining - i16;
            this.f64335g = this.f64334f;
            this.f64336h += i16;
            m54128i1();
            while (true) {
                int i18 = this.f64334f;
                if (i17 <= i18) {
                    byteBuffer.get(this.f64333e, 0, i17);
                    this.f64335g = i17;
                    this.f64336h += i17;
                    return;
                } else {
                    byteBuffer.get(this.f64333e, 0, i18);
                    this.f64341i.write(this.f64333e, 0, this.f64334f);
                    int i19 = this.f64334f;
                    i17 -= i19;
                    this.f64336h += i19;
                }
            }
        }

        /* renamed from: l1 */
        public void m54131l1(byte[] bArr, int i14, int i15) throws IOException {
            int i16 = this.f64334f;
            int i17 = this.f64335g;
            if (i16 - i17 >= i15) {
                System.arraycopy(bArr, i14, this.f64333e, i17, i15);
                this.f64335g += i15;
                this.f64336h += i15;
                return;
            }
            int i18 = i16 - i17;
            System.arraycopy(bArr, i14, this.f64333e, i17, i18);
            int i19 = i14 + i18;
            int i24 = i15 - i18;
            this.f64335g = this.f64334f;
            this.f64336h += i18;
            m54128i1();
            if (i24 <= this.f64334f) {
                System.arraycopy(bArr, i19, this.f64333e, 0, i24);
                this.f64335g = i24;
            } else {
                this.f64341i.write(bArr, i19, i24);
            }
            this.f64336h += i24;
        }

        /* renamed from: m1 */
        public void m54132m1(int i14, InterfaceC19513s0 interfaceC19513s0) throws IOException {
            mo54089W0(i14, 2);
            mo54076J0(interfaceC19513s0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: n0 */
        public void mo54104n0(byte[] bArr, int i14, int i15) throws IOException {
            mo54091Y0(i15);
            m54131l1(bArr, i14, i15);
        }

        /* renamed from: n1 */
        public void m54133n1(InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) throws IOException {
            mo54091Y0(((AbstractC19458a) interfaceC19513s0).getSerializedSize(interfaceC19487j1));
            interfaceC19487j1.mo54499h(interfaceC19513s0, this.f64331a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public void mo54105o0(int i14, AbstractC19479h abstractC19479h) throws IOException {
            mo54089W0(i14, 2);
            mo54106p0(abstractC19479h);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public void mo54106p0(AbstractC19479h abstractC19479h) throws IOException {
            mo54091Y0(abstractC19479h.size());
            abstractC19479h.mo54155X(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: u0 */
        public void mo54111u0(int i14, int i15) throws IOException {
            m54129j1(14);
            m54121f1(i14, 5);
            m54118c1(i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: v0 */
        public void mo54112v0(int i14) throws IOException {
            m54129j1(4);
            m54118c1(i14);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: w0 */
        public void mo54113w0(int i14, long j14) throws IOException {
            m54129j1(18);
            m54121f1(i14, 1);
            m54119d1(j14);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: x0 */
        public void mo54114x0(long j14) throws IOException {
            m54129j1(8);
            m54119d1(j14);
        }
    }

    /* renamed from: A */
    public static int m54013A(int i14, C19474f0 c19474f0) {
        return (m54034V(1) * 2) + m54035W(2, i14) + m54014B(3, c19474f0);
    }

    /* renamed from: B */
    public static int m54014B(int i14, C19474f0 c19474f0) {
        return m54034V(i14) + m54015C(c19474f0);
    }

    /* renamed from: C */
    public static int m54015C(C19474f0 c19474f0) {
        return m54016D(c19474f0.m54247b());
    }

    /* renamed from: D */
    public static int m54016D(int i14) {
        return m54036X(i14) + i14;
    }

    /* renamed from: E */
    public static int m54017E(int i14, InterfaceC19513s0 interfaceC19513s0) {
        return (m54034V(1) * 2) + m54035W(2, i14) + m54018F(3, interfaceC19513s0);
    }

    /* renamed from: F */
    public static int m54018F(int i14, InterfaceC19513s0 interfaceC19513s0) {
        return m54034V(i14) + m54020H(interfaceC19513s0);
    }

    /* renamed from: G */
    public static int m54019G(int i14, InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) {
        return m54034V(i14) + m54021I(interfaceC19513s0, interfaceC19487j1);
    }

    /* renamed from: H */
    public static int m54020H(InterfaceC19513s0 interfaceC19513s0) {
        return m54016D(interfaceC19513s0.getSerializedSize());
    }

    /* renamed from: I */
    public static int m54021I(InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) {
        return m54016D(((AbstractC19458a) interfaceC19513s0).getSerializedSize(interfaceC19487j1));
    }

    /* renamed from: J */
    public static int m54022J(int i14) {
        if (i14 > 4096) {
            return 4096;
        }
        return i14;
    }

    /* renamed from: K */
    public static int m54023K(int i14, AbstractC19479h abstractC19479h) {
        return (m54034V(1) * 2) + m54035W(2, i14) + m54047h(3, abstractC19479h);
    }

    /* renamed from: L */
    public static int m54024L(int i14, int i15) {
        return m54034V(i14) + m54025M(i15);
    }

    /* renamed from: M */
    public static int m54025M(int i14) {
        return 4;
    }

    /* renamed from: N */
    public static int m54026N(int i14, long j14) {
        return m54034V(i14) + m54027O(j14);
    }

    /* renamed from: O */
    public static int m54027O(long j14) {
        return 8;
    }

    /* renamed from: P */
    public static int m54028P(int i14, int i15) {
        return m54034V(i14) + m54029Q(i15);
    }

    /* renamed from: Q */
    public static int m54029Q(int i14) {
        return m54036X(m54039a0(i14));
    }

    /* renamed from: R */
    public static int m54030R(int i14, long j14) {
        return m54034V(i14) + m54031S(j14);
    }

    /* renamed from: S */
    public static int m54031S(long j14) {
        return m54038Z(m54040b0(j14));
    }

    /* renamed from: T */
    public static int m54032T(int i14, String str) {
        return m54034V(i14) + m54033U(str);
    }

    /* renamed from: U */
    public static int m54033U(String str) {
        int length;
        try {
            length = C19520u1.m54895j(str);
        } catch (C19520u1.d unused) {
            length = str.getBytes(C19531z.f64754b).length;
        }
        return m54016D(length);
    }

    /* renamed from: V */
    public static int m54034V(int i14) {
        return m54036X(C19523v1.m55030c(i14, 0));
    }

    /* renamed from: W */
    public static int m54035W(int i14, int i15) {
        return m54034V(i14) + m54036X(i15);
    }

    /* renamed from: X */
    public static int m54036X(int i14) {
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
    public static int m54037Y(int i14, long j14) {
        return m54034V(i14) + m54038Z(j14);
    }

    /* renamed from: Z */
    public static int m54038Z(long j14) {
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
    public static int m54039a0(int i14) {
        return (i14 >> 31) ^ (i14 << 1);
    }

    /* renamed from: b0 */
    public static long m54040b0(long j14) {
        return (j14 >> 63) ^ (j14 << 1);
    }

    /* renamed from: e */
    public static int m54042e(int i14, boolean z14) {
        return m54034V(i14) + m54043f(z14);
    }

    /* renamed from: f */
    public static int m54043f(boolean z14) {
        return 1;
    }

    /* renamed from: f0 */
    public static CodedOutputStream m54044f0(OutputStream outputStream, int i14) {
        return new C19457d(outputStream, i14);
    }

    /* renamed from: g */
    public static int m54045g(byte[] bArr) {
        return m54016D(bArr.length);
    }

    /* renamed from: g0 */
    public static CodedOutputStream m54046g0(byte[] bArr) {
        return m54048h0(bArr, 0, bArr.length);
    }

    /* renamed from: h */
    public static int m54047h(int i14, AbstractC19479h abstractC19479h) {
        return m54034V(i14) + m54049i(abstractC19479h);
    }

    /* renamed from: h0 */
    public static CodedOutputStream m54048h0(byte[] bArr, int i14, int i15) {
        return new C19456c(bArr, i14, i15);
    }

    /* renamed from: i */
    public static int m54049i(AbstractC19479h abstractC19479h) {
        return m54016D(abstractC19479h.size());
    }

    /* renamed from: j */
    public static int m54050j(int i14, double d14) {
        return m54034V(i14) + m54051k(d14);
    }

    /* renamed from: k */
    public static int m54051k(double d14) {
        return 8;
    }

    /* renamed from: l */
    public static int m54052l(int i14, int i15) {
        return m54034V(i14) + m54053m(i15);
    }

    /* renamed from: m */
    public static int m54053m(int i14) {
        return m54064x(i14);
    }

    /* renamed from: n */
    public static int m54054n(int i14, int i15) {
        return m54034V(i14) + m54055o(i15);
    }

    /* renamed from: o */
    public static int m54055o(int i14) {
        return 4;
    }

    /* renamed from: p */
    public static int m54056p(int i14, long j14) {
        return m54034V(i14) + m54057q(j14);
    }

    /* renamed from: q */
    public static int m54057q(long j14) {
        return 8;
    }

    /* renamed from: r */
    public static int m54058r(int i14, float f14) {
        return m54034V(i14) + m54059s(f14);
    }

    /* renamed from: s */
    public static int m54059s(float f14) {
        return 4;
    }

    @Deprecated
    /* renamed from: t */
    public static int m54060t(int i14, InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) {
        return (m54034V(i14) * 2) + m54062v(interfaceC19513s0, interfaceC19487j1);
    }

    @Deprecated
    /* renamed from: u */
    public static int m54061u(InterfaceC19513s0 interfaceC19513s0) {
        return interfaceC19513s0.getSerializedSize();
    }

    @Deprecated
    /* renamed from: v */
    public static int m54062v(InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) {
        return ((AbstractC19458a) interfaceC19513s0).getSerializedSize(interfaceC19487j1);
    }

    /* renamed from: w */
    public static int m54063w(int i14, int i15) {
        return m54034V(i14) + m54064x(i15);
    }

    /* renamed from: x */
    public static int m54064x(int i14) {
        if (i14 >= 0) {
            return m54036X(i14);
        }
        return 10;
    }

    /* renamed from: y */
    public static int m54065y(int i14, long j14) {
        return m54034V(i14) + m54066z(j14);
    }

    /* renamed from: z */
    public static int m54066z(long j14) {
        return m54038Z(j14);
    }

    @Deprecated
    /* renamed from: A0 */
    public final void m54067A0(int i14, InterfaceC19513s0 interfaceC19513s0) throws IOException {
        mo54089W0(i14, 3);
        m54069C0(interfaceC19513s0);
        mo54089W0(i14, 4);
    }

    @Deprecated
    /* renamed from: B0 */
    public final void m54068B0(int i14, InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        mo54089W0(i14, 3);
        m54070D0(interfaceC19513s0, interfaceC19487j1);
        mo54089W0(i14, 4);
    }

    @Deprecated
    /* renamed from: C0 */
    public final void m54069C0(InterfaceC19513s0 interfaceC19513s0) throws IOException {
        interfaceC19513s0.writeTo(this);
    }

    @Deprecated
    /* renamed from: D0 */
    public final void m54070D0(InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        interfaceC19487j1.mo54499h(interfaceC19513s0, this.f64331a);
    }

    /* renamed from: E0 */
    public abstract void mo54071E0(int i14, int i15) throws IOException;

    /* renamed from: F0 */
    public abstract void mo54072F0(int i14) throws IOException;

    /* renamed from: G0 */
    public final void m54073G0(int i14, long j14) throws IOException {
        mo54092Z0(i14, j14);
    }

    /* renamed from: H0 */
    public final void m54074H0(long j14) throws IOException {
        mo54093a1(j14);
    }

    /* renamed from: I0 */
    public abstract void mo54075I0(int i14, InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) throws IOException;

    /* renamed from: J0 */
    public abstract void mo54076J0(InterfaceC19513s0 interfaceC19513s0) throws IOException;

    /* renamed from: K0 */
    public abstract void mo54077K0(int i14, InterfaceC19513s0 interfaceC19513s0) throws IOException;

    /* renamed from: L0 */
    public abstract void mo54078L0(int i14, AbstractC19479h abstractC19479h) throws IOException;

    /* renamed from: M0 */
    public final void m54079M0(int i14, int i15) throws IOException {
        mo54111u0(i14, i15);
    }

    /* renamed from: N0 */
    public final void m54080N0(int i14) throws IOException {
        mo54112v0(i14);
    }

    /* renamed from: O0 */
    public final void m54081O0(int i14, long j14) throws IOException {
        mo54113w0(i14, j14);
    }

    /* renamed from: P0 */
    public final void m54082P0(long j14) throws IOException {
        mo54114x0(j14);
    }

    /* renamed from: Q0 */
    public final void m54083Q0(int i14, int i15) throws IOException {
        mo54090X0(i14, m54039a0(i15));
    }

    /* renamed from: R0 */
    public final void m54084R0(int i14) throws IOException {
        mo54091Y0(m54039a0(i14));
    }

    /* renamed from: S0 */
    public final void m54085S0(int i14, long j14) throws IOException {
        mo54092Z0(i14, m54040b0(j14));
    }

    /* renamed from: T0 */
    public final void m54086T0(long j14) throws IOException {
        mo54093a1(m54040b0(j14));
    }

    /* renamed from: U0 */
    public abstract void mo54087U0(int i14, String str) throws IOException;

    /* renamed from: V0 */
    public abstract void mo54088V0(String str) throws IOException;

    /* renamed from: W0 */
    public abstract void mo54089W0(int i14, int i15) throws IOException;

    /* renamed from: X0 */
    public abstract void mo54090X0(int i14, int i15) throws IOException;

    /* renamed from: Y0 */
    public abstract void mo54091Y0(int i14) throws IOException;

    /* renamed from: Z0 */
    public abstract void mo54092Z0(int i14, long j14) throws IOException;

    /* renamed from: a1 */
    public abstract void mo54093a1(long j14) throws IOException;

    @Override // com.google.protobuf.AbstractC19476g
    /* renamed from: b */
    public abstract void mo54094b(byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: c0 */
    public abstract void mo54095c0() throws IOException;

    /* renamed from: d */
    public final void m54096d() {
        if (mo54099i0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: d0 */
    public final void m54097d0(String str, C19520u1.d dVar) throws IOException {
        f64329c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C19531z.f64754b);
        try {
            mo54091Y0(bytes.length);
            mo54094b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e14) {
            throw new OutOfSpaceException(e14);
        }
    }

    /* renamed from: e0 */
    public boolean m54098e0() {
        return this.f64332b;
    }

    /* renamed from: i0 */
    public abstract int mo54099i0();

    /* renamed from: j0 */
    public abstract void mo54100j0(byte b14) throws IOException;

    /* renamed from: k0 */
    public abstract void mo54101k0(int i14, boolean z14) throws IOException;

    /* renamed from: l0 */
    public final void m54102l0(boolean z14) throws IOException {
        mo54100j0(z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: m0 */
    public final void m54103m0(byte[] bArr) throws IOException {
        mo54104n0(bArr, 0, bArr.length);
    }

    /* renamed from: n0 */
    public abstract void mo54104n0(byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: o0 */
    public abstract void mo54105o0(int i14, AbstractC19479h abstractC19479h) throws IOException;

    /* renamed from: p0 */
    public abstract void mo54106p0(AbstractC19479h abstractC19479h) throws IOException;

    /* renamed from: q0 */
    public final void m54107q0(int i14, double d14) throws IOException {
        mo54113w0(i14, Double.doubleToRawLongBits(d14));
    }

    /* renamed from: r0 */
    public final void m54108r0(double d14) throws IOException {
        mo54114x0(Double.doubleToRawLongBits(d14));
    }

    /* renamed from: s0 */
    public final void m54109s0(int i14, int i15) throws IOException {
        mo54071E0(i14, i15);
    }

    /* renamed from: t0 */
    public final void m54110t0(int i14) throws IOException {
        mo54072F0(i14);
    }

    /* renamed from: u0 */
    public abstract void mo54111u0(int i14, int i15) throws IOException;

    /* renamed from: v0 */
    public abstract void mo54112v0(int i14) throws IOException;

    /* renamed from: w0 */
    public abstract void mo54113w0(int i14, long j14) throws IOException;

    /* renamed from: x0 */
    public abstract void mo54114x0(long j14) throws IOException;

    /* renamed from: y0 */
    public final void m54115y0(int i14, float f14) throws IOException {
        mo54111u0(i14, Float.floatToRawIntBits(f14));
    }

    /* renamed from: z0 */
    public final void m54116z0(float f14) throws IOException {
        mo54112v0(Float.floatToRawIntBits(f14));
    }

    public CodedOutputStream() {
    }

    /* renamed from: com.google.protobuf.CodedOutputStream$c */
    public static class C19456c extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f64337e;

        /* renamed from: f */
        public final int f64338f;

        /* renamed from: g */
        public final int f64339g;

        /* renamed from: h */
        public int f64340h;

        public C19456c(byte[] bArr, int i14, int i15) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i16 = i14 + i15;
            if ((i14 | i15 | (bArr.length - i16)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            this.f64337e = bArr;
            this.f64338f = i14;
            this.f64340h = i14;
            this.f64339g = i16;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: E0 */
        public final void mo54071E0(int i14, int i15) throws IOException {
            mo54089W0(i14, 0);
            mo54072F0(i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: F0 */
        public final void mo54072F0(int i14) throws IOException {
            if (i14 >= 0) {
                mo54091Y0(i14);
            } else {
                mo54093a1(i14);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: I0 */
        public final void mo54075I0(int i14, InterfaceC19513s0 interfaceC19513s0, InterfaceC19487j1 interfaceC19487j1) throws IOException {
            mo54089W0(i14, 2);
            mo54091Y0(((AbstractC19458a) interfaceC19513s0).getSerializedSize(interfaceC19487j1));
            interfaceC19487j1.mo54499h(interfaceC19513s0, this.f64331a);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: J0 */
        public final void mo54076J0(InterfaceC19513s0 interfaceC19513s0) throws IOException {
            mo54091Y0(interfaceC19513s0.getSerializedSize());
            interfaceC19513s0.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: K0 */
        public final void mo54077K0(int i14, InterfaceC19513s0 interfaceC19513s0) throws IOException {
            mo54089W0(1, 3);
            mo54090X0(2, i14);
            m54127d1(3, interfaceC19513s0);
            mo54089W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: L0 */
        public final void mo54078L0(int i14, AbstractC19479h abstractC19479h) throws IOException {
            mo54089W0(1, 3);
            mo54090X0(2, i14);
            mo54105o0(3, abstractC19479h);
            mo54089W0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: U0 */
        public final void mo54087U0(int i14, String str) throws IOException {
            mo54089W0(i14, 2);
            mo54088V0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: V0 */
        public final void mo54088V0(String str) throws IOException {
            int i14 = this.f64340h;
            try {
                int iM54036X = CodedOutputStream.m54036X(str.length() * 3);
                int iM54036X2 = CodedOutputStream.m54036X(str.length());
                if (iM54036X2 != iM54036X) {
                    mo54091Y0(C19520u1.m54895j(str));
                    this.f64340h = C19520u1.m54894i(str, this.f64337e, this.f64340h, mo54099i0());
                    return;
                }
                int i15 = i14 + iM54036X2;
                this.f64340h = i15;
                int iM54894i = C19520u1.m54894i(str, this.f64337e, i15, mo54099i0());
                this.f64340h = i14;
                mo54091Y0((iM54894i - i14) - iM54036X2);
                this.f64340h = iM54894i;
            } catch (C19520u1.d e14) {
                this.f64340h = i14;
                m54097d0(str, e14);
            } catch (IndexOutOfBoundsException e15) {
                throw new OutOfSpaceException(e15);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: W0 */
        public final void mo54089W0(int i14, int i15) throws IOException {
            mo54091Y0(C19523v1.m55030c(i14, i15));
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: X0 */
        public final void mo54090X0(int i14, int i15) throws IOException {
            mo54089W0(i14, 0);
            mo54091Y0(i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: Y0 */
        public final void mo54091Y0(int i14) throws IOException {
            while ((i14 & (-128)) != 0) {
                try {
                    byte[] bArr = this.f64337e;
                    int i15 = this.f64340h;
                    this.f64340h = i15 + 1;
                    bArr[i15] = (byte) ((i14 & 127) | 128);
                    i14 >>>= 7;
                } catch (IndexOutOfBoundsException e14) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), 1), e14);
                }
            }
            byte[] bArr2 = this.f64337e;
            int i16 = this.f64340h;
            this.f64340h = i16 + 1;
            bArr2[i16] = (byte) i14;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: Z0 */
        public final void mo54092Z0(int i14, long j14) throws IOException {
            mo54089W0(i14, 0);
            mo54093a1(j14);
        }

        @Override // com.google.protobuf.AbstractC19476g
        /* renamed from: a */
        public final void mo54124a(ByteBuffer byteBuffer) throws IOException {
            m54125b1(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: a1 */
        public final void mo54093a1(long j14) throws IOException {
            if (CodedOutputStream.f64330d && mo54099i0() >= 10) {
                while ((j14 & (-128)) != 0) {
                    byte[] bArr = this.f64337e;
                    int i14 = this.f64340h;
                    this.f64340h = i14 + 1;
                    C19517t1.m54820O(bArr, i14, (byte) ((((int) j14) & 127) | 128));
                    j14 >>>= 7;
                }
                byte[] bArr2 = this.f64337e;
                int i15 = this.f64340h;
                this.f64340h = i15 + 1;
                C19517t1.m54820O(bArr2, i15, (byte) j14);
                return;
            }
            while ((j14 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f64337e;
                    int i16 = this.f64340h;
                    this.f64340h = i16 + 1;
                    bArr3[i16] = (byte) ((((int) j14) & 127) | 128);
                    j14 >>>= 7;
                } catch (IndexOutOfBoundsException e14) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), 1), e14);
                }
            }
            byte[] bArr4 = this.f64337e;
            int i17 = this.f64340h;
            this.f64340h = i17 + 1;
            bArr4[i17] = (byte) j14;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.AbstractC19476g
        /* renamed from: b */
        public final void mo54094b(byte[] bArr, int i14, int i15) throws IOException {
            m54126c1(bArr, i14, i15);
        }

        /* renamed from: b1 */
        public final void m54125b1(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f64337e, this.f64340h, iRemaining);
                this.f64340h += iRemaining;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), Integer.valueOf(iRemaining)), e14);
            }
        }

        /* renamed from: c1 */
        public final void m54126c1(byte[] bArr, int i14, int i15) throws IOException {
            try {
                System.arraycopy(bArr, i14, this.f64337e, this.f64340h, i15);
                this.f64340h += i15;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), Integer.valueOf(i15)), e14);
            }
        }

        /* renamed from: d1 */
        public final void m54127d1(int i14, InterfaceC19513s0 interfaceC19513s0) throws IOException {
            mo54089W0(i14, 2);
            mo54076J0(interfaceC19513s0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: i0 */
        public final int mo54099i0() {
            return this.f64339g - this.f64340h;
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public final void mo54100j0(byte b14) throws IOException {
            try {
                byte[] bArr = this.f64337e;
                int i14 = this.f64340h;
                this.f64340h = i14 + 1;
                bArr[i14] = b14;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), 1), e14);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: k0 */
        public final void mo54101k0(int i14, boolean z14) throws IOException {
            mo54089W0(i14, 0);
            mo54100j0(z14 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: n0 */
        public final void mo54104n0(byte[] bArr, int i14, int i15) throws IOException {
            mo54091Y0(i15);
            m54126c1(bArr, i14, i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public final void mo54105o0(int i14, AbstractC19479h abstractC19479h) throws IOException {
            mo54089W0(i14, 2);
            mo54106p0(abstractC19479h);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public final void mo54106p0(AbstractC19479h abstractC19479h) throws IOException {
            mo54091Y0(abstractC19479h.size());
            abstractC19479h.mo54155X(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: u0 */
        public final void mo54111u0(int i14, int i15) throws IOException {
            mo54089W0(i14, 5);
            mo54112v0(i15);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: v0 */
        public final void mo54112v0(int i14) throws IOException {
            try {
                byte[] bArr = this.f64337e;
                int i15 = this.f64340h;
                int i16 = i15 + 1;
                this.f64340h = i16;
                bArr[i15] = (byte) (i14 & SuggestionResultType.REGION);
                int i17 = i15 + 2;
                this.f64340h = i17;
                bArr[i16] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
                int i18 = i15 + 3;
                this.f64340h = i18;
                bArr[i17] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
                this.f64340h = i15 + 4;
                bArr[i18] = (byte) ((i14 >> 24) & SuggestionResultType.REGION);
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), 1), e14);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: w0 */
        public final void mo54113w0(int i14, long j14) throws IOException {
            mo54089W0(i14, 1);
            mo54114x0(j14);
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: x0 */
        public final void mo54114x0(long j14) throws IOException {
            try {
                byte[] bArr = this.f64337e;
                int i14 = this.f64340h;
                int i15 = i14 + 1;
                this.f64340h = i15;
                bArr[i14] = (byte) (((int) j14) & SuggestionResultType.REGION);
                int i16 = i14 + 2;
                this.f64340h = i16;
                bArr[i15] = (byte) (((int) (j14 >> 8)) & SuggestionResultType.REGION);
                int i17 = i14 + 3;
                this.f64340h = i17;
                bArr[i16] = (byte) (((int) (j14 >> 16)) & SuggestionResultType.REGION);
                int i18 = i14 + 4;
                this.f64340h = i18;
                bArr[i17] = (byte) (((int) (j14 >> 24)) & SuggestionResultType.REGION);
                int i19 = i14 + 5;
                this.f64340h = i19;
                bArr[i18] = (byte) (((int) (j14 >> 32)) & SuggestionResultType.REGION);
                int i24 = i14 + 6;
                this.f64340h = i24;
                bArr[i19] = (byte) (((int) (j14 >> 40)) & SuggestionResultType.REGION);
                int i25 = i14 + 7;
                this.f64340h = i25;
                bArr[i24] = (byte) (((int) (j14 >> 48)) & SuggestionResultType.REGION);
                this.f64340h = i14 + 8;
                bArr[i25] = (byte) (((int) (j14 >> 56)) & SuggestionResultType.REGION);
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f64340h), Integer.valueOf(this.f64339g), 1), e14);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        /* renamed from: c0 */
        public void mo54095c0() {
        }
    }
}
