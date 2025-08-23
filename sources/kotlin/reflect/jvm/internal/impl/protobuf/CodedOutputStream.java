package kotlin.reflect.jvm.internal.impl.protobuf;

import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public final class CodedOutputStream {

    /* renamed from: a */
    public final byte[] f163006a;

    /* renamed from: b */
    public final int f163007b;

    /* renamed from: e */
    public final OutputStream f163010e;

    /* renamed from: d */
    public int f163009d = 0;

    /* renamed from: c */
    public int f163008c = 0;

    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f163010e = outputStream;
        this.f163006a = bArr;
        this.f163007b = bArr.length;
    }

    /* renamed from: A */
    public static int m128024A(int i14, long j14) {
        return m128027D(i14) + m128025B(j14);
    }

    /* renamed from: B */
    public static int m128025B(long j14) {
        return m128055w(m128031H(j14));
    }

    /* renamed from: C */
    public static int m128026C(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m128054v(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e14) {
            throw new RuntimeException("UTF-8 not supported.", e14);
        }
    }

    /* renamed from: D */
    public static int m128027D(int i14) {
        return m128054v(WireFormat.m128208c(i14, 0));
    }

    /* renamed from: E */
    public static int m128028E(int i14) {
        return m128054v(i14);
    }

    /* renamed from: F */
    public static int m128029F(long j14) {
        return m128055w(j14);
    }

    /* renamed from: G */
    public static int m128030G(int i14) {
        return (i14 >> 31) ^ (i14 << 1);
    }

    /* renamed from: H */
    public static long m128031H(long j14) {
        return (j14 >> 63) ^ (j14 << 1);
    }

    /* renamed from: J */
    public static CodedOutputStream m128032J(OutputStream outputStream, int i14) {
        return new CodedOutputStream(outputStream, new byte[i14]);
    }

    /* renamed from: a */
    public static int m128033a(int i14, boolean z14) {
        return m128027D(i14) + m128034b(z14);
    }

    /* renamed from: b */
    public static int m128034b(boolean z14) {
        return 1;
    }

    /* renamed from: c */
    public static int m128035c(byte[] bArr) {
        return m128054v(bArr.length) + bArr.length;
    }

    /* renamed from: d */
    public static int m128036d(int i14, ByteString byteString) {
        return m128027D(i14) + m128037e(byteString);
    }

    /* renamed from: e */
    public static int m128037e(ByteString byteString) {
        return m128054v(byteString.size()) + byteString.size();
    }

    /* renamed from: f */
    public static int m128038f(int i14, double d14) {
        return m128027D(i14) + m128039g(d14);
    }

    /* renamed from: g */
    public static int m128039g(double d14) {
        return 8;
    }

    /* renamed from: h */
    public static int m128040h(int i14, int i15) {
        return m128027D(i14) + m128041i(i15);
    }

    /* renamed from: i */
    public static int m128041i(int i14) {
        return m128048p(i14);
    }

    /* renamed from: j */
    public static int m128042j(int i14) {
        return 4;
    }

    /* renamed from: k */
    public static int m128043k(long j14) {
        return 8;
    }

    /* renamed from: l */
    public static int m128044l(int i14, float f14) {
        return m128027D(i14) + m128045m(f14);
    }

    /* renamed from: m */
    public static int m128045m(float f14) {
        return 4;
    }

    /* renamed from: n */
    public static int m128046n(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    /* renamed from: o */
    public static int m128047o(int i14, int i15) {
        return m128027D(i14) + m128048p(i15);
    }

    /* renamed from: p */
    public static int m128048p(int i14) {
        if (i14 >= 0) {
            return m128054v(i14);
        }
        return 10;
    }

    /* renamed from: q */
    public static int m128049q(long j14) {
        return m128055w(j14);
    }

    /* renamed from: r */
    public static int m128050r(LazyFieldLite lazyFieldLite) {
        int iM128185b = lazyFieldLite.m128185b();
        return m128054v(iM128185b) + iM128185b;
    }

    /* renamed from: s */
    public static int m128051s(int i14, MessageLite messageLite) {
        return m128027D(i14) + m128052t(messageLite);
    }

    /* renamed from: t */
    public static int m128052t(MessageLite messageLite) {
        int serializedSize = messageLite.getSerializedSize();
        return m128054v(serializedSize) + serializedSize;
    }

    /* renamed from: u */
    public static int m128053u(int i14) {
        if (i14 > 4096) {
            return 4096;
        }
        return i14;
    }

    /* renamed from: v */
    public static int m128054v(int i14) {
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

    /* renamed from: w */
    public static int m128055w(long j14) {
        if (((-128) & j14) == 0) {
            return 1;
        }
        if (((-16384) & j14) == 0) {
            return 2;
        }
        if (((-2097152) & j14) == 0) {
            return 3;
        }
        if (((-268435456) & j14) == 0) {
            return 4;
        }
        if (((-34359738368L) & j14) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j14) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j14) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j14) == 0) {
            return 8;
        }
        return (j14 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* renamed from: x */
    public static int m128056x(int i14) {
        return 4;
    }

    /* renamed from: y */
    public static int m128057y(long j14) {
        return 8;
    }

    /* renamed from: z */
    public static int m128058z(int i14) {
        return m128054v(m128030G(i14));
    }

    /* renamed from: I */
    public void m128059I() throws IOException {
        if (this.f163010e != null) {
            m128060K();
        }
    }

    /* renamed from: K */
    public final void m128060K() throws IOException {
        OutputStream outputStream = this.f163010e;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.f163006a, 0, this.f163008c);
        this.f163008c = 0;
    }

    /* renamed from: L */
    public void m128061L(int i14, boolean z14) throws IOException {
        m128098w0(i14, 0);
        m128062M(z14);
    }

    /* renamed from: M */
    public void m128062M(boolean z14) throws IOException {
        m128083h0(z14 ? 1 : 0);
    }

    /* renamed from: N */
    public void m128063N(byte[] bArr) throws IOException {
        m128090o0(bArr.length);
        m128086k0(bArr);
    }

    /* renamed from: O */
    public void m128064O(int i14, ByteString byteString) throws IOException {
        m128098w0(i14, 2);
        m128065P(byteString);
    }

    /* renamed from: P */
    public void m128065P(ByteString byteString) throws IOException {
        m128090o0(byteString.size());
        m128084i0(byteString);
    }

    /* renamed from: Q */
    public void m128066Q(int i14, double d14) throws IOException {
        m128098w0(i14, 1);
        m128067R(d14);
    }

    /* renamed from: R */
    public void m128067R(double d14) throws IOException {
        m128089n0(Double.doubleToRawLongBits(d14));
    }

    /* renamed from: S */
    public void m128068S(int i14, int i15) throws IOException {
        m128098w0(i14, 0);
        m128069T(i15);
    }

    /* renamed from: T */
    public void m128069T(int i14) throws IOException {
        m128077b0(i14);
    }

    /* renamed from: U */
    public void m128070U(int i14) throws IOException {
        m128088m0(i14);
    }

    /* renamed from: V */
    public void m128071V(long j14) throws IOException {
        m128089n0(j14);
    }

    /* renamed from: W */
    public void m128072W(int i14, float f14) throws IOException {
        m128098w0(i14, 5);
        m128073X(f14);
    }

    /* renamed from: X */
    public void m128073X(float f14) throws IOException {
        m128088m0(Float.floatToRawIntBits(f14));
    }

    /* renamed from: Y */
    public void m128074Y(int i14, MessageLite messageLite) throws IOException {
        m128098w0(i14, 3);
        m128075Z(messageLite);
        m128098w0(i14, 4);
    }

    /* renamed from: Z */
    public void m128075Z(MessageLite messageLite) throws IOException {
        messageLite.mo126504a(this);
    }

    /* renamed from: a0 */
    public void m128076a0(int i14, int i15) throws IOException {
        m128098w0(i14, 0);
        m128077b0(i15);
    }

    /* renamed from: b0 */
    public void m128077b0(int i14) throws IOException {
        if (i14 >= 0) {
            m128090o0(i14);
        } else {
            m128091p0(i14);
        }
    }

    /* renamed from: c0 */
    public void m128078c0(long j14) throws IOException {
        m128091p0(j14);
    }

    /* renamed from: d0 */
    public void m128079d0(int i14, MessageLite messageLite) throws IOException {
        m128098w0(i14, 2);
        m128080e0(messageLite);
    }

    /* renamed from: e0 */
    public void m128080e0(MessageLite messageLite) throws IOException {
        m128090o0(messageLite.getSerializedSize());
        messageLite.mo126504a(this);
    }

    /* renamed from: f0 */
    public void m128081f0(int i14, MessageLite messageLite) throws IOException {
        m128098w0(1, 3);
        m128099x0(2, i14);
        m128079d0(3, messageLite);
        m128098w0(1, 4);
    }

    /* renamed from: g0 */
    public void m128082g0(byte b14) throws IOException {
        if (this.f163008c == this.f163007b) {
            m128060K();
        }
        byte[] bArr = this.f163006a;
        int i14 = this.f163008c;
        this.f163008c = i14 + 1;
        bArr[i14] = b14;
        this.f163009d++;
    }

    /* renamed from: h0 */
    public void m128083h0(int i14) throws IOException {
        m128082g0((byte) i14);
    }

    /* renamed from: i0 */
    public void m128084i0(ByteString byteString) throws IOException {
        m128085j0(byteString, 0, byteString.size());
    }

    /* renamed from: j0 */
    public void m128085j0(ByteString byteString, int i14, int i15) throws IOException {
        int i16 = this.f163007b;
        int i17 = this.f163008c;
        if (i16 - i17 >= i15) {
            byteString.m127963n(this.f163006a, i14, i17, i15);
            this.f163008c += i15;
            this.f163009d += i15;
            return;
        }
        int i18 = i16 - i17;
        byteString.m127963n(this.f163006a, i14, i17, i18);
        int i19 = i14 + i18;
        int i24 = i15 - i18;
        this.f163008c = this.f163007b;
        this.f163009d += i18;
        m128060K();
        if (i24 <= this.f163007b) {
            byteString.m127963n(this.f163006a, i19, 0, i24);
            this.f163008c = i24;
        } else {
            byteString.m127960E(this.f163010e, i19, i24);
        }
        this.f163009d += i24;
    }

    /* renamed from: k0 */
    public void m128086k0(byte[] bArr) throws IOException {
        m128087l0(bArr, 0, bArr.length);
    }

    /* renamed from: l0 */
    public void m128087l0(byte[] bArr, int i14, int i15) throws IOException {
        int i16 = this.f163007b;
        int i17 = this.f163008c;
        if (i16 - i17 >= i15) {
            System.arraycopy(bArr, i14, this.f163006a, i17, i15);
            this.f163008c += i15;
            this.f163009d += i15;
            return;
        }
        int i18 = i16 - i17;
        System.arraycopy(bArr, i14, this.f163006a, i17, i18);
        int i19 = i14 + i18;
        int i24 = i15 - i18;
        this.f163008c = this.f163007b;
        this.f163009d += i18;
        m128060K();
        if (i24 <= this.f163007b) {
            System.arraycopy(bArr, i19, this.f163006a, 0, i24);
            this.f163008c = i24;
        } else {
            this.f163010e.write(bArr, i19, i24);
        }
        this.f163009d += i24;
    }

    /* renamed from: m0 */
    public void m128088m0(int i14) throws IOException {
        m128083h0(i14 & SuggestionResultType.REGION);
        m128083h0((i14 >> 8) & SuggestionResultType.REGION);
        m128083h0((i14 >> 16) & SuggestionResultType.REGION);
        m128083h0((i14 >> 24) & SuggestionResultType.REGION);
    }

    /* renamed from: n0 */
    public void m128089n0(long j14) throws IOException {
        m128083h0(((int) j14) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 8)) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 16)) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 24)) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 32)) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 40)) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 48)) & SuggestionResultType.REGION);
        m128083h0(((int) (j14 >> 56)) & SuggestionResultType.REGION);
    }

    /* renamed from: o0 */
    public void m128090o0(int i14) throws IOException {
        while ((i14 & (-128)) != 0) {
            m128083h0((i14 & 127) | 128);
            i14 >>>= 7;
        }
        m128083h0(i14);
    }

    /* renamed from: p0 */
    public void m128091p0(long j14) throws IOException {
        while (((-128) & j14) != 0) {
            m128083h0((((int) j14) & 127) | 128);
            j14 >>>= 7;
        }
        m128083h0((int) j14);
    }

    /* renamed from: q0 */
    public void m128092q0(int i14) throws IOException {
        m128088m0(i14);
    }

    /* renamed from: r0 */
    public void m128093r0(long j14) throws IOException {
        m128089n0(j14);
    }

    /* renamed from: s0 */
    public void m128094s0(int i14) throws IOException {
        m128090o0(m128030G(i14));
    }

    /* renamed from: t0 */
    public void m128095t0(int i14, long j14) throws IOException {
        m128098w0(i14, 0);
        m128096u0(j14);
    }

    /* renamed from: u0 */
    public void m128096u0(long j14) throws IOException {
        m128091p0(m128031H(j14));
    }

    /* renamed from: v0 */
    public void m128097v0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m128090o0(bytes.length);
        m128086k0(bytes);
    }

    /* renamed from: w0 */
    public void m128098w0(int i14, int i15) throws IOException {
        m128090o0(WireFormat.m128208c(i14, i15));
    }

    /* renamed from: x0 */
    public void m128099x0(int i14, int i15) throws IOException {
        m128098w0(i14, 0);
        m128100y0(i15);
    }

    /* renamed from: y0 */
    public void m128100y0(int i14) throws IOException {
        m128090o0(i14);
    }

    /* renamed from: z0 */
    public void m128101z0(long j14) throws IOException {
        m128091p0(j14);
    }
}
