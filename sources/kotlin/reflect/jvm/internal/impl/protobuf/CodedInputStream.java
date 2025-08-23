package kotlin.reflect.jvm.internal.impl.protobuf;

import ev3.C25781a;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* loaded from: classes11.dex */
public final class CodedInputStream {

    /* renamed from: a */
    public final byte[] f162993a;

    /* renamed from: b */
    public final boolean f162994b;

    /* renamed from: c */
    public int f162995c;

    /* renamed from: d */
    public int f162996d;

    /* renamed from: e */
    public int f162997e;

    /* renamed from: f */
    public final InputStream f162998f;

    /* renamed from: g */
    public int f162999g;

    /* renamed from: h */
    public boolean f163000h;

    /* renamed from: i */
    public int f163001i;

    /* renamed from: j */
    public int f163002j;

    /* renamed from: k */
    public int f163003k;

    /* renamed from: l */
    public int f163004l;

    /* renamed from: m */
    public int f163005m;

    public CodedInputStream(InputStream inputStream) {
        this.f163000h = false;
        this.f163002j = Integer.MAX_VALUE;
        this.f163004l = 64;
        this.f163005m = 67108864;
        this.f162993a = new byte[4096];
        this.f162995c = 0;
        this.f162997e = 0;
        this.f163001i = 0;
        this.f162998f = inputStream;
        this.f162994b = false;
    }

    /* renamed from: B */
    public static int m127978B(int i14, InputStream inputStream) throws IOException {
        if ((i14 & 128) == 0) {
            return i14;
        }
        int i15 = i14 & 127;
        int i16 = 7;
        while (i16 < 32) {
            int i17 = inputStream.read();
            if (i17 == -1) {
                throw InvalidProtocolBufferException.m128179l();
            }
            i15 |= (i17 & 127) << i16;
            if ((i17 & 128) == 0) {
                return i15;
            }
            i16 += 7;
        }
        while (i16 < 64) {
            int i18 = inputStream.read();
            if (i18 == -1) {
                throw InvalidProtocolBufferException.m128179l();
            }
            if ((i18 & 128) == 0) {
                return i15;
            }
            i16 += 7;
        }
        throw InvalidProtocolBufferException.m128175f();
    }

    /* renamed from: b */
    public static int m127979b(int i14) {
        return (-(i14 & 1)) ^ (i14 >>> 1);
    }

    /* renamed from: c */
    public static long m127980c(long j14) {
        return (-(j14 & 1)) ^ (j14 >>> 1);
    }

    /* renamed from: g */
    public static CodedInputStream m127981g(InputStream inputStream) {
        return new CodedInputStream(inputStream);
    }

    /* renamed from: h */
    public static CodedInputStream m127982h(C41270b c41270b) {
        CodedInputStream codedInputStream = new CodedInputStream(c41270b);
        try {
            codedInputStream.m128007j(c41270b.size());
            return codedInputStream;
        } catch (InvalidProtocolBufferException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: A */
    public int m127983A() throws IOException {
        int i14;
        int i15 = this.f162997e;
        int i16 = this.f162995c;
        if (i16 != i15) {
            byte[] bArr = this.f162993a;
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 >= 0) {
                this.f162997e = i17;
                return b14;
            }
            if (i16 - i17 >= 9) {
                int i18 = i15 + 2;
                int i19 = (bArr[i17] << 7) ^ b14;
                long j14 = i19;
                if (j14 < 0) {
                    i14 = (int) ((-128) ^ j14);
                } else {
                    int i24 = i15 + 3;
                    int i25 = (bArr[i18] << 14) ^ i19;
                    long j15 = i25;
                    if (j15 >= 0) {
                        i14 = (int) (16256 ^ j15);
                    } else {
                        int i26 = i15 + 4;
                        long j16 = i25 ^ (bArr[i24] << 21);
                        if (j16 < 0) {
                            i14 = (int) ((-2080896) ^ j16);
                        } else {
                            i24 = i15 + 5;
                            int i27 = (int) ((r1 ^ (r3 << 28)) ^ 266354560);
                            if (bArr[i26] < 0) {
                                i26 = i15 + 6;
                                if (bArr[i24] < 0) {
                                    i24 = i15 + 7;
                                    if (bArr[i26] < 0) {
                                        i26 = i15 + 8;
                                        if (bArr[i24] < 0) {
                                            i24 = i15 + 9;
                                            if (bArr[i26] < 0) {
                                                int i28 = i15 + 10;
                                                if (bArr[i24] >= 0) {
                                                    i18 = i28;
                                                    i14 = i27;
                                                }
                                            }
                                        }
                                    }
                                }
                                i14 = i27;
                            }
                            i14 = i27;
                        }
                        i18 = i26;
                    }
                    i18 = i24;
                }
                this.f162997e = i18;
                return i14;
            }
        }
        return (int) m127985D();
    }

    /* renamed from: C */
    public long m127984C() throws IOException {
        long j14;
        long j15;
        long j16;
        int i14 = this.f162997e;
        int i15 = this.f162995c;
        if (i15 != i14) {
            byte[] bArr = this.f162993a;
            int i16 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 >= 0) {
                this.f162997e = i16;
                return b14;
            }
            if (i15 - i16 >= 9) {
                int i17 = i14 + 2;
                long j17 = (bArr[i16] << 7) ^ b14;
                if (j17 >= 0) {
                    int i18 = i14 + 3;
                    long j18 = j17 ^ (bArr[i17] << 14);
                    if (j18 >= 0) {
                        j16 = 16256;
                    } else {
                        i17 = i14 + 4;
                        j17 = j18 ^ (bArr[i18] << 21);
                        if (j17 < 0) {
                            j15 = -2080896;
                        } else {
                            i18 = i14 + 5;
                            j18 = j17 ^ (bArr[i17] << 28);
                            if (j18 >= 0) {
                                j16 = 266354560;
                            } else {
                                i17 = i14 + 6;
                                j17 = j18 ^ (bArr[i18] << 35);
                                if (j17 < 0) {
                                    j15 = -34093383808L;
                                } else {
                                    i18 = i14 + 7;
                                    j18 = j17 ^ (bArr[i17] << 42);
                                    if (j18 >= 0) {
                                        j16 = 4363953127296L;
                                    } else {
                                        i17 = i14 + 8;
                                        j17 = j18 ^ (bArr[i18] << 49);
                                        if (j17 < 0) {
                                            j15 = -558586000294016L;
                                        } else {
                                            i18 = i14 + 9;
                                            long j19 = (j17 ^ (bArr[i17] << 56)) ^ 71499008037633920L;
                                            if (j19 >= 0) {
                                                j14 = j19;
                                                i17 = i18;
                                                this.f162997e = i17;
                                                return j14;
                                            }
                                            i17 = i14 + 10;
                                            if (bArr[i18] >= 0) {
                                                j14 = j19;
                                                this.f162997e = i17;
                                                return j14;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    j14 = j18 ^ j16;
                    i17 = i18;
                    this.f162997e = i17;
                    return j14;
                }
                j15 = -128;
                j14 = j17 ^ j15;
                this.f162997e = i17;
                return j14;
            }
        }
        return m127985D();
    }

    /* renamed from: D */
    public long m127985D() throws IOException {
        long j14 = 0;
        for (int i14 = 0; i14 < 64; i14 += 7) {
            j14 |= (r3 & Byte.MAX_VALUE) << i14;
            if ((m128020w() & 128) == 0) {
                return j14;
            }
        }
        throw InvalidProtocolBufferException.m128175f();
    }

    /* renamed from: E */
    public int m127986E() throws IOException {
        return m128022y();
    }

    /* renamed from: F */
    public long m127987F() throws IOException {
        return m128023z();
    }

    /* renamed from: G */
    public int m127988G() throws IOException {
        return m127979b(m127983A());
    }

    /* renamed from: H */
    public long m127989H() throws IOException {
        return m127980c(m127984C());
    }

    /* renamed from: I */
    public String m127990I() throws IOException {
        int iM127983A = m127983A();
        int i14 = this.f162995c;
        int i15 = this.f162997e;
        if (iM127983A > i14 - i15 || iM127983A <= 0) {
            return iM127983A == 0 ? "" : new String(m128021x(iM127983A), "UTF-8");
        }
        String str = new String(this.f162993a, i15, iM127983A, "UTF-8");
        this.f162997e += iM127983A;
        return str;
    }

    /* renamed from: J */
    public String m127991J() throws IOException {
        byte[] bArrM128021x;
        int iM127983A = m127983A();
        int i14 = this.f162997e;
        if (iM127983A <= this.f162995c - i14 && iM127983A > 0) {
            bArrM128021x = this.f162993a;
            this.f162997e = i14 + iM127983A;
        } else {
            if (iM127983A == 0) {
                return "";
            }
            bArrM128021x = m128021x(iM127983A);
            i14 = 0;
        }
        if (C25781a.m76550f(bArrM128021x, i14, i14 + iM127983A)) {
            return new String(bArrM128021x, i14, iM127983A, "UTF-8");
        }
        throw InvalidProtocolBufferException.m128173d();
    }

    /* renamed from: K */
    public int m127992K() throws IOException {
        if (m128005f()) {
            this.f162999g = 0;
            return 0;
        }
        int iM127983A = m127983A();
        this.f162999g = iM127983A;
        if (WireFormat.m128206a(iM127983A) != 0) {
            return this.f162999g;
        }
        throw InvalidProtocolBufferException.m128172c();
    }

    /* renamed from: L */
    public int m127993L() throws IOException {
        return m127983A();
    }

    /* renamed from: M */
    public long m127994M() throws IOException {
        return m127984C();
    }

    /* renamed from: N */
    public final void m127995N() {
        int i14 = this.f162995c + this.f162996d;
        this.f162995c = i14;
        int i15 = this.f163001i + i14;
        int i16 = this.f163002j;
        if (i15 <= i16) {
            this.f162996d = 0;
            return;
        }
        int i17 = i15 - i16;
        this.f162996d = i17;
        this.f162995c = i14 - i17;
    }

    /* renamed from: O */
    public final void m127996O(int i14) throws IOException {
        if (!m128001T(i14)) {
            throw InvalidProtocolBufferException.m128179l();
        }
    }

    /* renamed from: P */
    public boolean m127997P(int i14, CodedOutputStream codedOutputStream) throws IOException {
        int iM128207b = WireFormat.m128207b(i14);
        if (iM128207b == 0) {
            long jM128017t = m128017t();
            codedOutputStream.m128090o0(i14);
            codedOutputStream.m128101z0(jM128017t);
            return true;
        }
        if (iM128207b == 1) {
            long jM128023z = m128023z();
            codedOutputStream.m128090o0(i14);
            codedOutputStream.m128071V(jM128023z);
            return true;
        }
        if (iM128207b == 2) {
            ByteString byteStringM128009l = m128009l();
            codedOutputStream.m128090o0(i14);
            codedOutputStream.m128065P(byteStringM128009l);
            return true;
        }
        if (iM128207b == 3) {
            codedOutputStream.m128090o0(i14);
            m127998Q(codedOutputStream);
            int iM128208c = WireFormat.m128208c(WireFormat.m128206a(i14), 4);
            m128002a(iM128208c);
            codedOutputStream.m128090o0(iM128208c);
            return true;
        }
        if (iM128207b == 4) {
            return false;
        }
        if (iM128207b != 5) {
            throw InvalidProtocolBufferException.m128174e();
        }
        int iM128022y = m128022y();
        codedOutputStream.m128090o0(i14);
        codedOutputStream.m128070U(iM128022y);
        return true;
    }

    /* renamed from: Q */
    public void m127998Q(CodedOutputStream codedOutputStream) throws IOException {
        int iM127992K;
        do {
            iM127992K = m127992K();
            if (iM127992K == 0) {
                return;
            }
        } while (m127997P(iM127992K, codedOutputStream));
    }

    /* renamed from: R */
    public void m127999R(int i14) throws IOException {
        int i15 = this.f162995c;
        int i16 = this.f162997e;
        if (i14 > i15 - i16 || i14 < 0) {
            m128000S(i14);
        } else {
            this.f162997e = i16 + i14;
        }
    }

    /* renamed from: S */
    public final void m128000S(int i14) throws IOException {
        if (i14 < 0) {
            throw InvalidProtocolBufferException.m128176g();
        }
        int i15 = this.f163001i;
        int i16 = this.f162997e;
        int i17 = i15 + i16 + i14;
        int i18 = this.f163002j;
        if (i17 > i18) {
            m127999R((i18 - i15) - i16);
            throw InvalidProtocolBufferException.m128179l();
        }
        int i19 = this.f162995c;
        int i24 = i19 - i16;
        this.f162997e = i19;
        m127996O(1);
        while (true) {
            int i25 = i14 - i24;
            int i26 = this.f162995c;
            if (i25 <= i26) {
                this.f162997e = i25;
                return;
            } else {
                i24 += i26;
                this.f162997e = i26;
                m127996O(1);
            }
        }
    }

    /* renamed from: T */
    public final boolean m128001T(int i14) throws IOException {
        int i15 = this.f162997e;
        int i16 = i15 + i14;
        int i17 = this.f162995c;
        if (i16 <= i17) {
            StringBuilder sb4 = new StringBuilder(77);
            sb4.append("refillBuffer() called when ");
            sb4.append(i14);
            sb4.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb4.toString());
        }
        if (this.f163001i + i15 + i14 <= this.f163002j && this.f162998f != null) {
            if (i15 > 0) {
                if (i17 > i15) {
                    byte[] bArr = this.f162993a;
                    System.arraycopy(bArr, i15, bArr, 0, i17 - i15);
                }
                this.f163001i += i15;
                this.f162995c -= i15;
                this.f162997e = 0;
            }
            InputStream inputStream = this.f162998f;
            byte[] bArr2 = this.f162993a;
            int i18 = this.f162995c;
            int i19 = inputStream.read(bArr2, i18, bArr2.length - i18);
            if (i19 == 0 || i19 < -1 || i19 > this.f162993a.length) {
                StringBuilder sb5 = new StringBuilder(102);
                sb5.append("InputStream#read(byte[]) returned invalid result: ");
                sb5.append(i19);
                sb5.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb5.toString());
            }
            if (i19 > 0) {
                this.f162995c += i19;
                if ((this.f163001i + i14) - this.f163005m > 0) {
                    throw InvalidProtocolBufferException.m128178j();
                }
                m127995N();
                if (this.f162995c >= i14) {
                    return true;
                }
                return m128001T(i14);
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m128002a(int i14) throws InvalidProtocolBufferException {
        if (this.f162999g != i14) {
            throw InvalidProtocolBufferException.m128171b();
        }
    }

    /* renamed from: d */
    public final void m128003d(int i14) throws IOException {
        if (this.f162995c - this.f162997e < i14) {
            m127996O(i14);
        }
    }

    /* renamed from: e */
    public int m128004e() {
        int i14 = this.f163002j;
        if (i14 == Integer.MAX_VALUE) {
            return -1;
        }
        return i14 - (this.f163001i + this.f162997e);
    }

    /* renamed from: f */
    public boolean m128005f() throws IOException {
        return this.f162997e == this.f162995c && !m128001T(1);
    }

    /* renamed from: i */
    public void m128006i(int i14) {
        this.f163002j = i14;
        m127995N();
    }

    /* renamed from: j */
    public int m128007j(int i14) throws InvalidProtocolBufferException {
        if (i14 < 0) {
            throw InvalidProtocolBufferException.m128176g();
        }
        int i15 = i14 + this.f163001i + this.f162997e;
        int i16 = this.f163002j;
        if (i15 > i16) {
            throw InvalidProtocolBufferException.m128179l();
        }
        this.f163002j = i15;
        m127995N();
        return i16;
    }

    /* renamed from: k */
    public boolean m128008k() throws IOException {
        return m127984C() != 0;
    }

    /* renamed from: l */
    public ByteString m128009l() throws IOException {
        int iM127983A = m127983A();
        int i14 = this.f162995c;
        int i15 = this.f162997e;
        if (iM127983A > i14 - i15 || iM127983A <= 0) {
            return iM127983A == 0 ? ByteString.f162986d : new C41270b(m128021x(iM127983A));
        }
        ByteString c41269a = (this.f162994b && this.f163000h) ? new C41269a(this.f162993a, this.f162997e, iM127983A) : ByteString.m127953l(this.f162993a, i15, iM127983A);
        this.f162997e += iM127983A;
        return c41269a;
    }

    /* renamed from: m */
    public double m128010m() throws IOException {
        return Double.longBitsToDouble(m128023z());
    }

    /* renamed from: n */
    public int m128011n() throws IOException {
        return m127983A();
    }

    /* renamed from: o */
    public int m128012o() throws IOException {
        return m128022y();
    }

    /* renamed from: p */
    public long m128013p() throws IOException {
        return m128023z();
    }

    /* renamed from: q */
    public float m128014q() throws IOException {
        return Float.intBitsToFloat(m128022y());
    }

    /* renamed from: r */
    public void m128015r(int i14, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int i15 = this.f163003k;
        if (i15 >= this.f163004l) {
            throw InvalidProtocolBufferException.m128177h();
        }
        this.f163003k = i15 + 1;
        builder.mo126537s(this, extensionRegistryLite);
        m128002a(WireFormat.m128208c(i14, 4));
        this.f163003k--;
    }

    /* renamed from: s */
    public int m128016s() throws IOException {
        return m127983A();
    }

    /* renamed from: t */
    public long m128017t() throws IOException {
        return m127984C();
    }

    /* renamed from: u */
    public <T extends MessageLite> T m128018u(Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int iM127983A = m127983A();
        if (this.f163003k >= this.f163004l) {
            throw InvalidProtocolBufferException.m128177h();
        }
        int iM128007j = m128007j(iM127983A);
        this.f163003k++;
        T tMo126603d = parser.mo126603d(this, extensionRegistryLite);
        m128002a(0);
        this.f163003k--;
        m128006i(iM128007j);
        return tMo126603d;
    }

    /* renamed from: v */
    public void m128019v(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int iM127983A = m127983A();
        if (this.f163003k >= this.f163004l) {
            throw InvalidProtocolBufferException.m128177h();
        }
        int iM128007j = m128007j(iM127983A);
        this.f163003k++;
        builder.mo126537s(this, extensionRegistryLite);
        m128002a(0);
        this.f163003k--;
        m128006i(iM128007j);
    }

    /* renamed from: w */
    public byte m128020w() throws IOException {
        if (this.f162997e == this.f162995c) {
            m127996O(1);
        }
        byte[] bArr = this.f162993a;
        int i14 = this.f162997e;
        this.f162997e = i14 + 1;
        return bArr[i14];
    }

    /* renamed from: x */
    public final byte[] m128021x(int i14) throws IOException {
        if (i14 <= 0) {
            if (i14 == 0) {
                return Internal.f163041a;
            }
            throw InvalidProtocolBufferException.m128176g();
        }
        int i15 = this.f163001i;
        int i16 = this.f162997e;
        int i17 = i15 + i16 + i14;
        int i18 = this.f163002j;
        if (i17 > i18) {
            m127999R((i18 - i15) - i16);
            throw InvalidProtocolBufferException.m128179l();
        }
        if (i14 < 4096) {
            byte[] bArr = new byte[i14];
            int i19 = this.f162995c - i16;
            System.arraycopy(this.f162993a, i16, bArr, 0, i19);
            this.f162997e = this.f162995c;
            int i24 = i14 - i19;
            m128003d(i24);
            System.arraycopy(this.f162993a, 0, bArr, i19, i24);
            this.f162997e = i24;
            return bArr;
        }
        int i25 = this.f162995c;
        this.f163001i = i15 + i25;
        this.f162997e = 0;
        this.f162995c = 0;
        int length = i25 - i16;
        int i26 = i14 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i26 > 0) {
            int iMin = Math.min(i26, 4096);
            byte[] bArr2 = new byte[iMin];
            int i27 = 0;
            while (i27 < iMin) {
                InputStream inputStream = this.f162998f;
                int i28 = inputStream == null ? -1 : inputStream.read(bArr2, i27, iMin - i27);
                if (i28 == -1) {
                    throw InvalidProtocolBufferException.m128179l();
                }
                this.f163001i += i28;
                i27 += i28;
            }
            i26 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i14];
        System.arraycopy(this.f162993a, i16, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* renamed from: y */
    public int m128022y() throws IOException {
        int i14 = this.f162997e;
        if (this.f162995c - i14 < 4) {
            m127996O(4);
            i14 = this.f162997e;
        }
        byte[] bArr = this.f162993a;
        this.f162997e = i14 + 4;
        return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
    }

    /* renamed from: z */
    public long m128023z() throws IOException {
        int i14 = this.f162997e;
        if (this.f162995c - i14 < 8) {
            m127996O(8);
            i14 = this.f162997e;
        }
        byte[] bArr = this.f162993a;
        this.f162997e = i14 + 8;
        return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
    }

    public CodedInputStream(C41270b c41270b) {
        this.f163000h = false;
        this.f163002j = Integer.MAX_VALUE;
        this.f163004l = 64;
        this.f163005m = 67108864;
        this.f162993a = c41270b.f163101e;
        int iMo128213J = c41270b.mo128213J();
        this.f162997e = iMo128213J;
        this.f162995c = iMo128213J + c41270b.size();
        this.f163001i = -this.f162997e;
        this.f162998f = null;
        this.f162994b = true;
    }
}
