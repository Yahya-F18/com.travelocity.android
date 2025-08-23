package com.google.crypto.tink.shaded.protobuf;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.crypto.tink.shaded.protobuf.C19267q1;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes10.dex */
public abstract class CodedOutputStream extends AbstractC19238h {

    /* renamed from: c */
    public static final Logger f63425c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d */
    public static final boolean f63426d = C19264p1.m52947C();

    /* renamed from: a */
    public C19250l f63427a;

    /* renamed from: b */
    public boolean f63428b;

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

    /* renamed from: com.google.crypto.tink.shaded.protobuf.CodedOutputStream$b */
    public static class C19216b extends CodedOutputStream {

        /* renamed from: e */
        public final byte[] f63429e;

        /* renamed from: f */
        public final int f63430f;

        /* renamed from: g */
        public final int f63431g;

        /* renamed from: h */
        public int f63432h;

        public C19216b(byte[] bArr, int i14, int i15) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i16 = i14 + i15;
            if ((i14 | i15 | (bArr.length - i16)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i14), Integer.valueOf(i15)));
            }
            this.f63429e = bArr;
            this.f63430f = i14;
            this.f63432h = i14;
            this.f63431g = i16;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: A0 */
        public final void mo52345A0(int i14, InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) throws IOException {
            mo52357M0(i14, 2);
            mo52359O0(((AbstractC19217a) interfaceC19266q0).m52404c(interfaceC19234f1));
            interfaceC19234f1.mo52581j(interfaceC19266q0, this.f63427a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: B0 */
        public final void mo52346B0(int i14, InterfaceC19266q0 interfaceC19266q0) throws IOException {
            mo52357M0(1, 3);
            mo52358N0(2, i14);
            m52389T0(3, interfaceC19266q0);
            mo52357M0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: C0 */
        public final void mo52347C0(int i14, AbstractC19241i abstractC19241i) throws IOException {
            mo52357M0(1, 3);
            mo52358N0(2, i14);
            mo52370j0(3, abstractC19241i);
            mo52357M0(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: L0 */
        public final void mo52356L0(int i14, String str) throws IOException {
            mo52357M0(i14, 2);
            m52391V0(str);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: M0 */
        public final void mo52357M0(int i14, int i15) throws IOException {
            mo52359O0(C19270r1.m53061c(i14, i15));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: N0 */
        public final void mo52358N0(int i14, int i15) throws IOException {
            mo52357M0(i14, 0);
            mo52359O0(i15);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: O0 */
        public final void mo52359O0(int i14) throws IOException {
            if (!CodedOutputStream.f63426d || C19226d.m52447c() || mo52366f0() < 5) {
                while ((i14 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f63429e;
                        int i15 = this.f63432h;
                        this.f63432h = i15 + 1;
                        bArr[i15] = (byte) ((i14 & 127) | 128);
                        i14 >>>= 7;
                    } catch (IndexOutOfBoundsException e14) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f63432h), Integer.valueOf(this.f63431g), 1), e14);
                    }
                }
                byte[] bArr2 = this.f63429e;
                int i16 = this.f63432h;
                this.f63432h = i16 + 1;
                bArr2[i16] = (byte) i14;
                return;
            }
            if ((i14 & (-128)) == 0) {
                byte[] bArr3 = this.f63429e;
                int i17 = this.f63432h;
                this.f63432h = i17 + 1;
                C19264p1.m52952H(bArr3, i17, (byte) i14);
                return;
            }
            byte[] bArr4 = this.f63429e;
            int i18 = this.f63432h;
            this.f63432h = i18 + 1;
            C19264p1.m52952H(bArr4, i18, (byte) (i14 | 128));
            int i19 = i14 >>> 7;
            if ((i19 & (-128)) == 0) {
                byte[] bArr5 = this.f63429e;
                int i24 = this.f63432h;
                this.f63432h = i24 + 1;
                C19264p1.m52952H(bArr5, i24, (byte) i19);
                return;
            }
            byte[] bArr6 = this.f63429e;
            int i25 = this.f63432h;
            this.f63432h = i25 + 1;
            C19264p1.m52952H(bArr6, i25, (byte) (i19 | 128));
            int i26 = i14 >>> 14;
            if ((i26 & (-128)) == 0) {
                byte[] bArr7 = this.f63429e;
                int i27 = this.f63432h;
                this.f63432h = i27 + 1;
                C19264p1.m52952H(bArr7, i27, (byte) i26);
                return;
            }
            byte[] bArr8 = this.f63429e;
            int i28 = this.f63432h;
            this.f63432h = i28 + 1;
            C19264p1.m52952H(bArr8, i28, (byte) (i26 | 128));
            int i29 = i14 >>> 21;
            if ((i29 & (-128)) == 0) {
                byte[] bArr9 = this.f63429e;
                int i34 = this.f63432h;
                this.f63432h = i34 + 1;
                C19264p1.m52952H(bArr9, i34, (byte) i29);
                return;
            }
            byte[] bArr10 = this.f63429e;
            int i35 = this.f63432h;
            this.f63432h = i35 + 1;
            C19264p1.m52952H(bArr10, i35, (byte) (i29 | 128));
            byte[] bArr11 = this.f63429e;
            int i36 = this.f63432h;
            this.f63432h = i36 + 1;
            C19264p1.m52952H(bArr11, i36, (byte) (i14 >>> 28));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: P0 */
        public final void mo52360P0(int i14, long j14) throws IOException {
            mo52357M0(i14, 0);
            mo52361Q0(j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: Q0 */
        public final void mo52361Q0(long j14) throws IOException {
            if (CodedOutputStream.f63426d && mo52366f0() >= 10) {
                while ((j14 & (-128)) != 0) {
                    byte[] bArr = this.f63429e;
                    int i14 = this.f63432h;
                    this.f63432h = i14 + 1;
                    C19264p1.m52952H(bArr, i14, (byte) ((((int) j14) & 127) | 128));
                    j14 >>>= 7;
                }
                byte[] bArr2 = this.f63429e;
                int i15 = this.f63432h;
                this.f63432h = i15 + 1;
                C19264p1.m52952H(bArr2, i15, (byte) j14);
                return;
            }
            while ((j14 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f63429e;
                    int i16 = this.f63432h;
                    this.f63432h = i16 + 1;
                    bArr3[i16] = (byte) ((((int) j14) & 127) | 128);
                    j14 >>>= 7;
                } catch (IndexOutOfBoundsException e14) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f63432h), Integer.valueOf(this.f63431g), 1), e14);
                }
            }
            byte[] bArr4 = this.f63429e;
            int i17 = this.f63432h;
            this.f63432h = i17 + 1;
            bArr4[i17] = (byte) j14;
        }

        /* renamed from: R0 */
        public final void m52387R0(byte[] bArr, int i14, int i15) throws IOException {
            try {
                System.arraycopy(bArr, i14, this.f63429e, this.f63432h, i15);
                this.f63432h += i15;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f63432h), Integer.valueOf(this.f63431g), Integer.valueOf(i15)), e14);
            }
        }

        /* renamed from: S0 */
        public final void m52388S0(AbstractC19241i abstractC19241i) throws IOException {
            mo52359O0(abstractC19241i.size());
            abstractC19241i.mo52688K(this);
        }

        /* renamed from: T0 */
        public final void m52389T0(int i14, InterfaceC19266q0 interfaceC19266q0) throws IOException {
            mo52357M0(i14, 2);
            m52390U0(interfaceC19266q0);
        }

        /* renamed from: U0 */
        public final void m52390U0(InterfaceC19266q0 interfaceC19266q0) throws IOException {
            mo52359O0(interfaceC19266q0.getSerializedSize());
            interfaceC19266q0.mo53016a(this);
        }

        /* renamed from: V0 */
        public final void m52391V0(String str) throws IOException {
            int i14 = this.f63432h;
            try {
                int iM52314W = CodedOutputStream.m52314W(str.length() * 3);
                int iM52314W2 = CodedOutputStream.m52314W(str.length());
                if (iM52314W2 != iM52314W) {
                    mo52359O0(C19267q1.m53023g(str));
                    this.f63432h = C19267q1.m53022f(str, this.f63429e, this.f63432h, mo52366f0());
                    return;
                }
                int i15 = i14 + iM52314W2;
                this.f63432h = i15;
                int iM53022f = C19267q1.m53022f(str, this.f63429e, i15, mo52366f0());
                this.f63432h = i14;
                mo52359O0((iM53022f - i14) - iM52314W2);
                this.f63432h = iM53022f;
            } catch (C19267q1.d e14) {
                this.f63432h = i14;
                m52363b0(str, e14);
            } catch (IndexOutOfBoundsException e15) {
                throw new OutOfSpaceException(e15);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.AbstractC19238h
        /* renamed from: a */
        public final void mo52362a(byte[] bArr, int i14, int i15) throws IOException {
            m52387R0(bArr, i14, i15);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: f0 */
        public final int mo52366f0() {
            return this.f63431g - this.f63432h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: g0 */
        public final void mo52367g0(byte b14) throws IOException {
            try {
                byte[] bArr = this.f63429e;
                int i14 = this.f63432h;
                this.f63432h = i14 + 1;
                bArr[i14] = b14;
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f63432h), Integer.valueOf(this.f63431g), 1), e14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: h0 */
        public final void mo52368h0(int i14, boolean z14) throws IOException {
            mo52357M0(i14, 0);
            mo52367g0(z14 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: j0 */
        public final void mo52370j0(int i14, AbstractC19241i abstractC19241i) throws IOException {
            mo52357M0(i14, 2);
            m52388S0(abstractC19241i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: o0 */
        public final void mo52375o0(int i14, int i15) throws IOException {
            mo52357M0(i14, 5);
            mo52376p0(i15);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: p0 */
        public final void mo52376p0(int i14) throws IOException {
            try {
                byte[] bArr = this.f63429e;
                int i15 = this.f63432h;
                int i16 = i15 + 1;
                this.f63432h = i16;
                bArr[i15] = (byte) (i14 & SuggestionResultType.REGION);
                int i17 = i15 + 2;
                this.f63432h = i17;
                bArr[i16] = (byte) ((i14 >> 8) & SuggestionResultType.REGION);
                int i18 = i15 + 3;
                this.f63432h = i18;
                bArr[i17] = (byte) ((i14 >> 16) & SuggestionResultType.REGION);
                this.f63432h = i15 + 4;
                bArr[i18] = (byte) ((i14 >> 24) & SuggestionResultType.REGION);
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f63432h), Integer.valueOf(this.f63431g), 1), e14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: q0 */
        public final void mo52377q0(int i14, long j14) throws IOException {
            mo52357M0(i14, 1);
            mo52378r0(j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: r0 */
        public final void mo52378r0(long j14) throws IOException {
            try {
                byte[] bArr = this.f63429e;
                int i14 = this.f63432h;
                int i15 = i14 + 1;
                this.f63432h = i15;
                bArr[i14] = (byte) (((int) j14) & SuggestionResultType.REGION);
                int i16 = i14 + 2;
                this.f63432h = i16;
                bArr[i15] = (byte) (((int) (j14 >> 8)) & SuggestionResultType.REGION);
                int i17 = i14 + 3;
                this.f63432h = i17;
                bArr[i16] = (byte) (((int) (j14 >> 16)) & SuggestionResultType.REGION);
                int i18 = i14 + 4;
                this.f63432h = i18;
                bArr[i17] = (byte) (((int) (j14 >> 24)) & SuggestionResultType.REGION);
                int i19 = i14 + 5;
                this.f63432h = i19;
                bArr[i18] = (byte) (((int) (j14 >> 32)) & SuggestionResultType.REGION);
                int i24 = i14 + 6;
                this.f63432h = i24;
                bArr[i19] = (byte) (((int) (j14 >> 40)) & SuggestionResultType.REGION);
                int i25 = i14 + 7;
                this.f63432h = i25;
                bArr[i24] = (byte) (((int) (j14 >> 48)) & SuggestionResultType.REGION);
                this.f63432h = i14 + 8;
                bArr[i25] = (byte) (((int) (j14 >> 56)) & SuggestionResultType.REGION);
            } catch (IndexOutOfBoundsException e14) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f63432h), Integer.valueOf(this.f63431g), 1), e14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: w0 */
        public final void mo52383w0(int i14, int i15) throws IOException {
            mo52357M0(i14, 0);
            mo52384x0(i15);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        /* renamed from: x0 */
        public final void mo52384x0(int i14) throws IOException {
            if (i14 >= 0) {
                mo52359O0(i14);
            } else {
                mo52361Q0(i14);
            }
        }
    }

    /* renamed from: A */
    public static int m52292A(int i14, C19227d0 c19227d0) {
        return m52312U(i14) + m52293B(c19227d0);
    }

    /* renamed from: B */
    public static int m52293B(C19227d0 c19227d0) {
        return m52294C(c19227d0.m52449b());
    }

    /* renamed from: C */
    public static int m52294C(int i14) {
        return m52314W(i14) + i14;
    }

    /* renamed from: D */
    public static int m52295D(int i14, InterfaceC19266q0 interfaceC19266q0) {
        return (m52312U(1) * 2) + m52313V(2, i14) + m52296E(3, interfaceC19266q0);
    }

    /* renamed from: E */
    public static int m52296E(int i14, InterfaceC19266q0 interfaceC19266q0) {
        return m52312U(i14) + m52298G(interfaceC19266q0);
    }

    /* renamed from: F */
    public static int m52297F(int i14, InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) {
        return m52312U(i14) + m52299H(interfaceC19266q0, interfaceC19234f1);
    }

    /* renamed from: G */
    public static int m52298G(InterfaceC19266q0 interfaceC19266q0) {
        return m52294C(interfaceC19266q0.getSerializedSize());
    }

    /* renamed from: H */
    public static int m52299H(InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) {
        return m52294C(((AbstractC19217a) interfaceC19266q0).m52404c(interfaceC19234f1));
    }

    /* renamed from: I */
    public static int m52300I(int i14, AbstractC19241i abstractC19241i) {
        return (m52312U(1) * 2) + m52313V(2, i14) + m52325g(3, abstractC19241i);
    }

    @Deprecated
    /* renamed from: J */
    public static int m52301J(int i14) {
        return m52314W(i14);
    }

    /* renamed from: K */
    public static int m52302K(int i14, int i15) {
        return m52312U(i14) + m52303L(i15);
    }

    /* renamed from: L */
    public static int m52303L(int i14) {
        return 4;
    }

    /* renamed from: M */
    public static int m52304M(int i14, long j14) {
        return m52312U(i14) + m52305N(j14);
    }

    /* renamed from: N */
    public static int m52305N(long j14) {
        return 8;
    }

    /* renamed from: O */
    public static int m52306O(int i14, int i15) {
        return m52312U(i14) + m52307P(i15);
    }

    /* renamed from: P */
    public static int m52307P(int i14) {
        return m52314W(m52317Z(i14));
    }

    /* renamed from: Q */
    public static int m52308Q(int i14, long j14) {
        return m52312U(i14) + m52309R(j14);
    }

    /* renamed from: R */
    public static int m52309R(long j14) {
        return m52316Y(m52318a0(j14));
    }

    /* renamed from: S */
    public static int m52310S(int i14, String str) {
        return m52312U(i14) + m52311T(str);
    }

    /* renamed from: T */
    public static int m52311T(String str) {
        int length;
        try {
            length = C19267q1.m53023g(str);
        } catch (C19267q1.d unused) {
            length = str.getBytes(C19218a0.f63435a).length;
        }
        return m52294C(length);
    }

    /* renamed from: U */
    public static int m52312U(int i14) {
        return m52314W(C19270r1.m53061c(i14, 0));
    }

    /* renamed from: V */
    public static int m52313V(int i14, int i15) {
        return m52312U(i14) + m52314W(i15);
    }

    /* renamed from: W */
    public static int m52314W(int i14) {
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

    /* renamed from: X */
    public static int m52315X(int i14, long j14) {
        return m52312U(i14) + m52316Y(j14);
    }

    /* renamed from: Y */
    public static int m52316Y(long j14) {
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

    /* renamed from: Z */
    public static int m52317Z(int i14) {
        return (i14 >> 31) ^ (i14 << 1);
    }

    /* renamed from: a0 */
    public static long m52318a0(long j14) {
        return (j14 >> 63) ^ (j14 << 1);
    }

    /* renamed from: d */
    public static int m52320d(int i14, boolean z14) {
        return m52312U(i14) + m52322e(z14);
    }

    /* renamed from: d0 */
    public static CodedOutputStream m52321d0(byte[] bArr) {
        return m52323e0(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m52322e(boolean z14) {
        return 1;
    }

    /* renamed from: e0 */
    public static CodedOutputStream m52323e0(byte[] bArr, int i14, int i15) {
        return new C19216b(bArr, i14, i15);
    }

    /* renamed from: f */
    public static int m52324f(byte[] bArr) {
        return m52294C(bArr.length);
    }

    /* renamed from: g */
    public static int m52325g(int i14, AbstractC19241i abstractC19241i) {
        return m52312U(i14) + m52326h(abstractC19241i);
    }

    /* renamed from: h */
    public static int m52326h(AbstractC19241i abstractC19241i) {
        return m52294C(abstractC19241i.size());
    }

    /* renamed from: i */
    public static int m52327i(int i14, double d14) {
        return m52312U(i14) + m52328j(d14);
    }

    /* renamed from: j */
    public static int m52328j(double d14) {
        return 8;
    }

    /* renamed from: k */
    public static int m52329k(int i14, int i15) {
        return m52312U(i14) + m52330l(i15);
    }

    /* renamed from: l */
    public static int m52330l(int i14) {
        return m52341w(i14);
    }

    /* renamed from: m */
    public static int m52331m(int i14, int i15) {
        return m52312U(i14) + m52332n(i15);
    }

    /* renamed from: n */
    public static int m52332n(int i14) {
        return 4;
    }

    /* renamed from: o */
    public static int m52333o(int i14, long j14) {
        return m52312U(i14) + m52334p(j14);
    }

    /* renamed from: p */
    public static int m52334p(long j14) {
        return 8;
    }

    /* renamed from: q */
    public static int m52335q(int i14, float f14) {
        return m52312U(i14) + m52336r(f14);
    }

    /* renamed from: r */
    public static int m52336r(float f14) {
        return 4;
    }

    @Deprecated
    /* renamed from: s */
    public static int m52337s(int i14, InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) {
        return (m52312U(i14) * 2) + m52339u(interfaceC19266q0, interfaceC19234f1);
    }

    @Deprecated
    /* renamed from: t */
    public static int m52338t(InterfaceC19266q0 interfaceC19266q0) {
        return interfaceC19266q0.getSerializedSize();
    }

    @Deprecated
    /* renamed from: u */
    public static int m52339u(InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) {
        return ((AbstractC19217a) interfaceC19266q0).m52404c(interfaceC19234f1);
    }

    /* renamed from: v */
    public static int m52340v(int i14, int i15) {
        return m52312U(i14) + m52341w(i15);
    }

    /* renamed from: w */
    public static int m52341w(int i14) {
        if (i14 >= 0) {
            return m52314W(i14);
        }
        return 10;
    }

    /* renamed from: x */
    public static int m52342x(int i14, long j14) {
        return m52312U(i14) + m52343y(j14);
    }

    /* renamed from: y */
    public static int m52343y(long j14) {
        return m52316Y(j14);
    }

    /* renamed from: z */
    public static int m52344z(int i14, C19227d0 c19227d0) {
        return (m52312U(1) * 2) + m52313V(2, i14) + m52292A(3, c19227d0);
    }

    /* renamed from: A0 */
    public abstract void mo52345A0(int i14, InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) throws IOException;

    /* renamed from: B0 */
    public abstract void mo52346B0(int i14, InterfaceC19266q0 interfaceC19266q0) throws IOException;

    /* renamed from: C0 */
    public abstract void mo52347C0(int i14, AbstractC19241i abstractC19241i) throws IOException;

    /* renamed from: D0 */
    public final void m52348D0(int i14, int i15) throws IOException {
        mo52375o0(i14, i15);
    }

    /* renamed from: E0 */
    public final void m52349E0(int i14) throws IOException {
        mo52376p0(i14);
    }

    /* renamed from: F0 */
    public final void m52350F0(int i14, long j14) throws IOException {
        mo52377q0(i14, j14);
    }

    /* renamed from: G0 */
    public final void m52351G0(long j14) throws IOException {
        mo52378r0(j14);
    }

    /* renamed from: H0 */
    public final void m52352H0(int i14, int i15) throws IOException {
        mo52358N0(i14, m52317Z(i15));
    }

    /* renamed from: I0 */
    public final void m52353I0(int i14) throws IOException {
        mo52359O0(m52317Z(i14));
    }

    /* renamed from: J0 */
    public final void m52354J0(int i14, long j14) throws IOException {
        mo52360P0(i14, m52318a0(j14));
    }

    /* renamed from: K0 */
    public final void m52355K0(long j14) throws IOException {
        mo52361Q0(m52318a0(j14));
    }

    /* renamed from: L0 */
    public abstract void mo52356L0(int i14, String str) throws IOException;

    /* renamed from: M0 */
    public abstract void mo52357M0(int i14, int i15) throws IOException;

    /* renamed from: N0 */
    public abstract void mo52358N0(int i14, int i15) throws IOException;

    /* renamed from: O0 */
    public abstract void mo52359O0(int i14) throws IOException;

    /* renamed from: P0 */
    public abstract void mo52360P0(int i14, long j14) throws IOException;

    /* renamed from: Q0 */
    public abstract void mo52361Q0(long j14) throws IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19238h
    /* renamed from: a */
    public abstract void mo52362a(byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: b0 */
    public final void m52363b0(String str, C19267q1.d dVar) throws IOException {
        f63425c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(C19218a0.f63435a);
        try {
            mo52359O0(bytes.length);
            mo52362a(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e14) {
            throw e14;
        } catch (IndexOutOfBoundsException e15) {
            throw new OutOfSpaceException(e15);
        }
    }

    /* renamed from: c */
    public final void m52364c() {
        if (mo52366f0() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: c0 */
    public boolean m52365c0() {
        return this.f63428b;
    }

    /* renamed from: f0 */
    public abstract int mo52366f0();

    /* renamed from: g0 */
    public abstract void mo52367g0(byte b14) throws IOException;

    /* renamed from: h0 */
    public abstract void mo52368h0(int i14, boolean z14) throws IOException;

    /* renamed from: i0 */
    public final void m52369i0(boolean z14) throws IOException {
        mo52367g0(z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: j0 */
    public abstract void mo52370j0(int i14, AbstractC19241i abstractC19241i) throws IOException;

    /* renamed from: k0 */
    public final void m52371k0(int i14, double d14) throws IOException {
        mo52377q0(i14, Double.doubleToRawLongBits(d14));
    }

    /* renamed from: l0 */
    public final void m52372l0(double d14) throws IOException {
        mo52378r0(Double.doubleToRawLongBits(d14));
    }

    /* renamed from: m0 */
    public final void m52373m0(int i14, int i15) throws IOException {
        mo52383w0(i14, i15);
    }

    /* renamed from: n0 */
    public final void m52374n0(int i14) throws IOException {
        mo52384x0(i14);
    }

    /* renamed from: o0 */
    public abstract void mo52375o0(int i14, int i15) throws IOException;

    /* renamed from: p0 */
    public abstract void mo52376p0(int i14) throws IOException;

    /* renamed from: q0 */
    public abstract void mo52377q0(int i14, long j14) throws IOException;

    /* renamed from: r0 */
    public abstract void mo52378r0(long j14) throws IOException;

    /* renamed from: s0 */
    public final void m52379s0(int i14, float f14) throws IOException {
        mo52375o0(i14, Float.floatToRawIntBits(f14));
    }

    /* renamed from: t0 */
    public final void m52380t0(float f14) throws IOException {
        mo52376p0(Float.floatToRawIntBits(f14));
    }

    @Deprecated
    /* renamed from: u0 */
    public final void m52381u0(int i14, InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        mo52357M0(i14, 3);
        m52382v0(interfaceC19266q0, interfaceC19234f1);
        mo52357M0(i14, 4);
    }

    @Deprecated
    /* renamed from: v0 */
    public final void m52382v0(InterfaceC19266q0 interfaceC19266q0, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        interfaceC19234f1.mo52581j(interfaceC19266q0, this.f63427a);
    }

    /* renamed from: w0 */
    public abstract void mo52383w0(int i14, int i15) throws IOException;

    /* renamed from: x0 */
    public abstract void mo52384x0(int i14) throws IOException;

    /* renamed from: y0 */
    public final void m52385y0(int i14, long j14) throws IOException {
        mo52360P0(i14, j14);
    }

    /* renamed from: z0 */
    public final void m52386z0(long j14) throws IOException {
        mo52361Q0(j14);
    }

    public CodedOutputStream() {
    }
}
