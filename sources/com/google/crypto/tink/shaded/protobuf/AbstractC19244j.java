package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: CodedInputStream.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.j */
/* loaded from: classes10.dex */
public abstract class AbstractC19244j {

    /* renamed from: a */
    public int f63543a;

    /* renamed from: b */
    public int f63544b;

    /* renamed from: c */
    public int f63545c;

    /* renamed from: d */
    public C19247k f63546d;

    /* renamed from: e */
    public boolean f63547e;

    /* compiled from: CodedInputStream.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.j$b */
    public static final class b extends AbstractC19244j {

        /* renamed from: f */
        public final byte[] f63548f;

        /* renamed from: g */
        public final boolean f63549g;

        /* renamed from: h */
        public int f63550h;

        /* renamed from: i */
        public int f63551i;

        /* renamed from: j */
        public int f63552j;

        /* renamed from: k */
        public int f63553k;

        /* renamed from: l */
        public int f63554l;

        /* renamed from: m */
        public boolean f63555m;

        /* renamed from: n */
        public int f63556n;

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: A */
        public int mo52745A() throws IOException {
            return m52773H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: B */
        public long mo52746B() throws IOException {
            return m52774I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: C */
        public boolean mo52747C(int i14) throws IOException {
            int iM53060b = C19270r1.m53060b(i14);
            if (iM53060b == 0) {
                m52779N();
                return true;
            }
            if (iM53060b == 1) {
                m52778M(8);
                return true;
            }
            if (iM53060b == 2) {
                m52778M(m52773H());
                return true;
            }
            if (iM53060b == 3) {
                m52777L();
                mo52748a(C19270r1.m53061c(C19270r1.m53059a(i14), 4));
                return true;
            }
            if (iM53060b == 4) {
                return false;
            }
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            m52778M(4);
            return true;
        }

        /* renamed from: D */
        public byte m52769D() throws IOException {
            int i14 = this.f63552j;
            if (i14 == this.f63550h) {
                throw InvalidProtocolBufferException.m52400j();
            }
            byte[] bArr = this.f63548f;
            this.f63552j = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: E */
        public byte[] m52770E(int i14) throws IOException {
            if (i14 > 0) {
                int i15 = this.f63550h;
                int i16 = this.f63552j;
                if (i14 <= i15 - i16) {
                    int i17 = i14 + i16;
                    this.f63552j = i17;
                    return Arrays.copyOfRange(this.f63548f, i16, i17);
                }
            }
            if (i14 > 0) {
                throw InvalidProtocolBufferException.m52400j();
            }
            if (i14 == 0) {
                return C19218a0.f63437c;
            }
            throw InvalidProtocolBufferException.m52397f();
        }

        /* renamed from: F */
        public int m52771F() throws IOException {
            int i14 = this.f63552j;
            if (this.f63550h - i14 < 4) {
                throw InvalidProtocolBufferException.m52400j();
            }
            byte[] bArr = this.f63548f;
            this.f63552j = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: G */
        public long m52772G() throws IOException {
            int i14 = this.f63552j;
            if (this.f63550h - i14 < 8) {
                throw InvalidProtocolBufferException.m52400j();
            }
            byte[] bArr = this.f63548f;
            this.f63552j = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: H */
        public int m52773H() throws IOException {
            int i14;
            int i15 = this.f63552j;
            int i16 = this.f63550h;
            if (i16 != i15) {
                byte[] bArr = this.f63548f;
                int i17 = i15 + 1;
                byte b14 = bArr[i15];
                if (b14 >= 0) {
                    this.f63552j = i17;
                    return b14;
                }
                if (i16 - i17 >= 9) {
                    int i18 = i15 + 2;
                    int i19 = (bArr[i17] << 7) ^ b14;
                    if (i19 < 0) {
                        i14 = i19 ^ (-128);
                    } else {
                        int i24 = i15 + 3;
                        int i25 = (bArr[i18] << 14) ^ i19;
                        if (i25 >= 0) {
                            i14 = i25 ^ 16256;
                        } else {
                            int i26 = i15 + 4;
                            int i27 = i25 ^ (bArr[i24] << 21);
                            if (i27 < 0) {
                                i14 = (-2080896) ^ i27;
                            } else {
                                i24 = i15 + 5;
                                byte b15 = bArr[i26];
                                int i28 = (i27 ^ (b15 << 28)) ^ 266354560;
                                if (b15 < 0) {
                                    i26 = i15 + 6;
                                    if (bArr[i24] < 0) {
                                        i24 = i15 + 7;
                                        if (bArr[i26] < 0) {
                                            i26 = i15 + 8;
                                            if (bArr[i24] < 0) {
                                                i24 = i15 + 9;
                                                if (bArr[i26] < 0) {
                                                    int i29 = i15 + 10;
                                                    if (bArr[i24] >= 0) {
                                                        i18 = i29;
                                                        i14 = i28;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i14 = i28;
                                }
                                i14 = i28;
                            }
                            i18 = i26;
                        }
                        i18 = i24;
                    }
                    this.f63552j = i18;
                    return i14;
                }
            }
            return (int) m52775J();
        }

        /* renamed from: I */
        public long m52774I() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f63552j;
            int i15 = this.f63550h;
            if (i15 != i14) {
                byte[] bArr = this.f63548f;
                int i16 = i14 + 1;
                byte b14 = bArr[i14];
                if (b14 >= 0) {
                    this.f63552j = i16;
                    return b14;
                }
                if (i15 - i16 >= 9) {
                    int i17 = i14 + 2;
                    int i18 = (bArr[i16] << 7) ^ b14;
                    if (i18 < 0) {
                        j14 = i18 ^ (-128);
                    } else {
                        int i19 = i14 + 3;
                        int i24 = (bArr[i17] << 14) ^ i18;
                        if (i24 >= 0) {
                            j14 = i24 ^ 16256;
                            i17 = i19;
                        } else {
                            int i25 = i14 + 4;
                            int i26 = i24 ^ (bArr[i19] << 21);
                            if (i26 < 0) {
                                long j17 = (-2080896) ^ i26;
                                i17 = i25;
                                j14 = j17;
                            } else {
                                long j18 = i26;
                                i17 = i14 + 5;
                                long j19 = j18 ^ (bArr[i25] << 28);
                                if (j19 >= 0) {
                                    j16 = 266354560;
                                } else {
                                    int i27 = i14 + 6;
                                    long j24 = j19 ^ (bArr[i17] << 35);
                                    if (j24 < 0) {
                                        j15 = -34093383808L;
                                    } else {
                                        i17 = i14 + 7;
                                        j19 = j24 ^ (bArr[i27] << 42);
                                        if (j19 >= 0) {
                                            j16 = 4363953127296L;
                                        } else {
                                            i27 = i14 + 8;
                                            j24 = j19 ^ (bArr[i17] << 49);
                                            if (j24 < 0) {
                                                j15 = -558586000294016L;
                                            } else {
                                                i17 = i14 + 9;
                                                long j25 = (j24 ^ (bArr[i27] << 56)) ^ 71499008037633920L;
                                                if (j25 < 0) {
                                                    int i28 = i14 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i17 = i28;
                                                    }
                                                }
                                                j14 = j25;
                                            }
                                        }
                                    }
                                    j14 = j24 ^ j15;
                                    i17 = i27;
                                }
                                j14 = j19 ^ j16;
                            }
                        }
                    }
                    this.f63552j = i17;
                    return j14;
                }
            }
            return m52775J();
        }

        /* renamed from: J */
        public long m52775J() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m52769D() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m52396e();
        }

        /* renamed from: K */
        public final void m52776K() {
            int i14 = this.f63550h + this.f63551i;
            this.f63550h = i14;
            int i15 = i14 - this.f63553k;
            int i16 = this.f63556n;
            if (i15 <= i16) {
                this.f63551i = 0;
                return;
            }
            int i17 = i15 - i16;
            this.f63551i = i17;
            this.f63550h = i14 - i17;
        }

        /* renamed from: L */
        public void m52777L() throws IOException {
            int iMo52768z;
            do {
                iMo52768z = mo52768z();
                if (iMo52768z == 0) {
                    return;
                }
            } while (mo52747C(iMo52768z));
        }

        /* renamed from: M */
        public void m52778M(int i14) throws IOException {
            if (i14 >= 0) {
                int i15 = this.f63550h;
                int i16 = this.f63552j;
                if (i14 <= i15 - i16) {
                    this.f63552j = i16 + i14;
                    return;
                }
            }
            if (i14 >= 0) {
                throw InvalidProtocolBufferException.m52400j();
            }
            throw InvalidProtocolBufferException.m52397f();
        }

        /* renamed from: N */
        public final void m52779N() throws IOException {
            if (this.f63550h - this.f63552j >= 10) {
                m52780O();
            } else {
                m52781P();
            }
        }

        /* renamed from: O */
        public final void m52780O() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                byte[] bArr = this.f63548f;
                int i15 = this.f63552j;
                this.f63552j = i15 + 1;
                if (bArr[i15] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m52396e();
        }

        /* renamed from: P */
        public final void m52781P() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m52769D() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m52396e();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: a */
        public void mo52748a(int i14) throws InvalidProtocolBufferException {
            if (this.f63554l != i14) {
                throw InvalidProtocolBufferException.m52392a();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: d */
        public int mo52749d() {
            return this.f63552j - this.f63553k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: e */
        public boolean mo52750e() throws IOException {
            return this.f63552j == this.f63550h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: i */
        public void mo52751i(int i14) {
            this.f63556n = i14;
            m52776K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: j */
        public int mo52752j(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            int iMo52749d = i14 + mo52749d();
            int i15 = this.f63556n;
            if (iMo52749d > i15) {
                throw InvalidProtocolBufferException.m52400j();
            }
            this.f63556n = iMo52749d;
            m52776K();
            return i15;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: k */
        public boolean mo52753k() throws IOException {
            return m52774I() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: l */
        public AbstractC19241i mo52754l() throws IOException {
            int iM52773H = m52773H();
            if (iM52773H > 0) {
                int i14 = this.f63550h;
                int i15 = this.f63552j;
                if (iM52773H <= i14 - i15) {
                    AbstractC19241i abstractC19241iM52674J = (this.f63549g && this.f63555m) ? AbstractC19241i.m52674J(this.f63548f, i15, iM52773H) : AbstractC19241i.m52679n(this.f63548f, i15, iM52773H);
                    this.f63552j += iM52773H;
                    return abstractC19241iM52674J;
                }
            }
            return iM52773H == 0 ? AbstractC19241i.f63507e : AbstractC19241i.m52673H(m52770E(iM52773H));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: m */
        public double mo52755m() throws IOException {
            return Double.longBitsToDouble(m52772G());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: n */
        public int mo52756n() throws IOException {
            return m52773H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: o */
        public int mo52757o() throws IOException {
            return m52771F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: p */
        public long mo52758p() throws IOException {
            return m52772G();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: q */
        public float mo52759q() throws IOException {
            return Float.intBitsToFloat(m52771F());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: r */
        public int mo52760r() throws IOException {
            return m52773H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: s */
        public long mo52761s() throws IOException {
            return m52774I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: t */
        public int mo52762t() throws IOException {
            return m52771F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: u */
        public long mo52763u() throws IOException {
            return m52772G();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: v */
        public int mo52764v() throws IOException {
            return AbstractC19244j.m52740b(m52773H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: w */
        public long mo52765w() throws IOException {
            return AbstractC19244j.m52741c(m52774I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: x */
        public String mo52766x() throws IOException {
            int iM52773H = m52773H();
            if (iM52773H > 0) {
                int i14 = this.f63550h;
                int i15 = this.f63552j;
                if (iM52773H <= i14 - i15) {
                    String str = new String(this.f63548f, i15, iM52773H, C19218a0.f63435a);
                    this.f63552j += iM52773H;
                    return str;
                }
            }
            if (iM52773H == 0) {
                return "";
            }
            if (iM52773H < 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            throw InvalidProtocolBufferException.m52400j();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: y */
        public String mo52767y() throws IOException {
            int iM52773H = m52773H();
            if (iM52773H > 0) {
                int i14 = this.f63550h;
                int i15 = this.f63552j;
                if (iM52773H <= i14 - i15) {
                    String strM53021e = C19267q1.m53021e(this.f63548f, i15, iM52773H);
                    this.f63552j += iM52773H;
                    return strM53021e;
                }
            }
            if (iM52773H == 0) {
                return "";
            }
            if (iM52773H <= 0) {
                throw InvalidProtocolBufferException.m52397f();
            }
            throw InvalidProtocolBufferException.m52400j();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19244j
        /* renamed from: z */
        public int mo52768z() throws IOException {
            if (mo52750e()) {
                this.f63554l = 0;
                return 0;
            }
            int iM52773H = m52773H();
            this.f63554l = iM52773H;
            if (C19270r1.m53059a(iM52773H) != 0) {
                return this.f63554l;
            }
            throw InvalidProtocolBufferException.m52393b();
        }

        public b(byte[] bArr, int i14, int i15, boolean z14) {
            super();
            this.f63556n = Integer.MAX_VALUE;
            this.f63548f = bArr;
            this.f63550h = i15 + i14;
            this.f63552j = i14;
            this.f63553k = i14;
            this.f63549g = z14;
        }
    }

    /* renamed from: b */
    public static int m52740b(int i14) {
        return (-(i14 & 1)) ^ (i14 >>> 1);
    }

    /* renamed from: c */
    public static long m52741c(long j14) {
        return (-(j14 & 1)) ^ (j14 >>> 1);
    }

    /* renamed from: f */
    public static AbstractC19244j m52742f(byte[] bArr) {
        return m52743g(bArr, 0, bArr.length);
    }

    /* renamed from: g */
    public static AbstractC19244j m52743g(byte[] bArr, int i14, int i15) {
        return m52744h(bArr, i14, i15, false);
    }

    /* renamed from: h */
    public static AbstractC19244j m52744h(byte[] bArr, int i14, int i15, boolean z14) {
        b bVar = new b(bArr, i14, i15, z14);
        try {
            bVar.mo52752j(i15);
            return bVar;
        } catch (InvalidProtocolBufferException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: A */
    public abstract int mo52745A() throws IOException;

    /* renamed from: B */
    public abstract long mo52746B() throws IOException;

    /* renamed from: C */
    public abstract boolean mo52747C(int i14) throws IOException;

    /* renamed from: a */
    public abstract void mo52748a(int i14) throws InvalidProtocolBufferException;

    /* renamed from: d */
    public abstract int mo52749d();

    /* renamed from: e */
    public abstract boolean mo52750e() throws IOException;

    /* renamed from: i */
    public abstract void mo52751i(int i14);

    /* renamed from: j */
    public abstract int mo52752j(int i14) throws InvalidProtocolBufferException;

    /* renamed from: k */
    public abstract boolean mo52753k() throws IOException;

    /* renamed from: l */
    public abstract AbstractC19241i mo52754l() throws IOException;

    /* renamed from: m */
    public abstract double mo52755m() throws IOException;

    /* renamed from: n */
    public abstract int mo52756n() throws IOException;

    /* renamed from: o */
    public abstract int mo52757o() throws IOException;

    /* renamed from: p */
    public abstract long mo52758p() throws IOException;

    /* renamed from: q */
    public abstract float mo52759q() throws IOException;

    /* renamed from: r */
    public abstract int mo52760r() throws IOException;

    /* renamed from: s */
    public abstract long mo52761s() throws IOException;

    /* renamed from: t */
    public abstract int mo52762t() throws IOException;

    /* renamed from: u */
    public abstract long mo52763u() throws IOException;

    /* renamed from: v */
    public abstract int mo52764v() throws IOException;

    /* renamed from: w */
    public abstract long mo52765w() throws IOException;

    /* renamed from: x */
    public abstract String mo52766x() throws IOException;

    /* renamed from: y */
    public abstract String mo52767y() throws IOException;

    /* renamed from: z */
    public abstract int mo52768z() throws IOException;

    public AbstractC19244j() {
        this.f63544b = 100;
        this.f63545c = Integer.MAX_VALUE;
        this.f63547e = false;
    }
}
