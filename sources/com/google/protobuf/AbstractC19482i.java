package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: CodedInputStream.java */
/* renamed from: com.google.protobuf.i */
/* loaded from: classes11.dex */
public abstract class AbstractC19482i {

    /* renamed from: f */
    public static volatile int f64422f = 100;

    /* renamed from: a */
    public int f64423a;

    /* renamed from: b */
    public int f64424b;

    /* renamed from: c */
    public int f64425c;

    /* renamed from: d */
    public C19485j f64426d;

    /* renamed from: e */
    public boolean f64427e;

    /* compiled from: CodedInputStream.java */
    /* renamed from: com.google.protobuf.i$b */
    public static final class b extends AbstractC19482i {

        /* renamed from: g */
        public final byte[] f64428g;

        /* renamed from: h */
        public final boolean f64429h;

        /* renamed from: i */
        public int f64430i;

        /* renamed from: j */
        public int f64431j;

        /* renamed from: k */
        public int f64432k;

        /* renamed from: l */
        public int f64433l;

        /* renamed from: m */
        public int f64434m;

        /* renamed from: n */
        public boolean f64435n;

        /* renamed from: o */
        public int f64436o;

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: A */
        public int mo54356A() throws IOException {
            return m54384N();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: B */
        public long mo54357B() throws IOException {
            return m54385O();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: C */
        public int mo54358C() throws IOException {
            return AbstractC19482i.m54345c(m54386P());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: D */
        public long mo54359D() throws IOException {
            return AbstractC19482i.m54346d(m54387Q());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: E */
        public String mo54360E() throws IOException {
            int iM54386P = m54386P();
            if (iM54386P > 0) {
                int i14 = this.f64430i;
                int i15 = this.f64432k;
                if (iM54386P <= i14 - i15) {
                    String str = new String(this.f64428g, i15, iM54386P, C19531z.f64754b);
                    this.f64432k += iM54386P;
                    return str;
                }
            }
            if (iM54386P == 0) {
                return "";
            }
            if (iM54386P < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            throw InvalidProtocolBufferException.m54143n();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: F */
        public String mo54361F() throws IOException {
            int iM54386P = m54386P();
            if (iM54386P > 0) {
                int i14 = this.f64430i;
                int i15 = this.f64432k;
                if (iM54386P <= i14 - i15) {
                    String strM54893h = C19520u1.m54893h(this.f64428g, i15, iM54386P);
                    this.f64432k += iM54386P;
                    return strM54893h;
                }
            }
            if (iM54386P == 0) {
                return "";
            }
            if (iM54386P <= 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            throw InvalidProtocolBufferException.m54143n();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: G */
        public int mo54362G() throws IOException {
            if (mo54370f()) {
                this.f64434m = 0;
                return 0;
            }
            int iM54386P = m54386P();
            this.f64434m = iM54386P;
            if (C19523v1.m55028a(iM54386P) != 0) {
                return this.f64434m;
            }
            throw InvalidProtocolBufferException.m54135c();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: H */
        public int mo54363H() throws IOException {
            return m54386P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: I */
        public long mo54364I() throws IOException {
            return m54387Q();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: J */
        public boolean mo54365J(int i14) throws IOException {
            int iM55029b = C19523v1.m55029b(i14);
            if (iM55029b == 0) {
                m54391U();
                return true;
            }
            if (iM55029b == 1) {
                m54390T(8);
                return true;
            }
            if (iM55029b == 2) {
                m54390T(m54386P());
                return true;
            }
            if (iM55029b == 3) {
                m54366K();
                mo54367a(C19523v1.m55030c(C19523v1.m55028a(i14), 4));
                return true;
            }
            if (iM55029b == 4) {
                return false;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            m54390T(4);
            return true;
        }

        /* renamed from: L */
        public byte m54382L() throws IOException {
            int i14 = this.f64432k;
            if (i14 == this.f64430i) {
                throw InvalidProtocolBufferException.m54143n();
            }
            byte[] bArr = this.f64428g;
            this.f64432k = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: M */
        public byte[] m54383M(int i14) throws IOException {
            if (i14 > 0) {
                int i15 = this.f64430i;
                int i16 = this.f64432k;
                if (i14 <= i15 - i16) {
                    int i17 = i14 + i16;
                    this.f64432k = i17;
                    return Arrays.copyOfRange(this.f64428g, i16, i17);
                }
            }
            if (i14 > 0) {
                throw InvalidProtocolBufferException.m54143n();
            }
            if (i14 == 0) {
                return C19531z.f64756d;
            }
            throw InvalidProtocolBufferException.m54139g();
        }

        /* renamed from: N */
        public int m54384N() throws IOException {
            int i14 = this.f64432k;
            if (this.f64430i - i14 < 4) {
                throw InvalidProtocolBufferException.m54143n();
            }
            byte[] bArr = this.f64428g;
            this.f64432k = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: O */
        public long m54385O() throws IOException {
            int i14 = this.f64432k;
            if (this.f64430i - i14 < 8) {
                throw InvalidProtocolBufferException.m54143n();
            }
            byte[] bArr = this.f64428g;
            this.f64432k = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: P */
        public int m54386P() throws IOException {
            int i14;
            int i15 = this.f64432k;
            int i16 = this.f64430i;
            if (i16 != i15) {
                byte[] bArr = this.f64428g;
                int i17 = i15 + 1;
                byte b14 = bArr[i15];
                if (b14 >= 0) {
                    this.f64432k = i17;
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
                    this.f64432k = i18;
                    return i14;
                }
            }
            return (int) m54388R();
        }

        /* renamed from: Q */
        public long m54387Q() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f64432k;
            int i15 = this.f64430i;
            if (i15 != i14) {
                byte[] bArr = this.f64428g;
                int i16 = i14 + 1;
                byte b14 = bArr[i14];
                if (b14 >= 0) {
                    this.f64432k = i16;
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
                    this.f64432k = i17;
                    return j14;
                }
            }
            return m54388R();
        }

        /* renamed from: R */
        public long m54388R() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m54382L() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: S */
        public final void m54389S() {
            int i14 = this.f64430i + this.f64431j;
            this.f64430i = i14;
            int i15 = i14 - this.f64433l;
            int i16 = this.f64436o;
            if (i15 <= i16) {
                this.f64431j = 0;
                return;
            }
            int i17 = i15 - i16;
            this.f64431j = i17;
            this.f64430i = i14 - i17;
        }

        /* renamed from: T */
        public void m54390T(int i14) throws IOException {
            if (i14 >= 0) {
                int i15 = this.f64430i;
                int i16 = this.f64432k;
                if (i14 <= i15 - i16) {
                    this.f64432k = i16 + i14;
                    return;
                }
            }
            if (i14 >= 0) {
                throw InvalidProtocolBufferException.m54143n();
            }
            throw InvalidProtocolBufferException.m54139g();
        }

        /* renamed from: U */
        public final void m54391U() throws IOException {
            if (this.f64430i - this.f64432k >= 10) {
                m54392V();
            } else {
                m54393W();
            }
        }

        /* renamed from: V */
        public final void m54392V() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                byte[] bArr = this.f64428g;
                int i15 = this.f64432k;
                this.f64432k = i15 + 1;
                if (bArr[i15] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: W */
        public final void m54393W() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m54382L() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: a */
        public void mo54367a(int i14) throws InvalidProtocolBufferException {
            if (this.f64434m != i14) {
                throw InvalidProtocolBufferException.m54134b();
            }
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: e */
        public int mo54369e() {
            return this.f64432k - this.f64433l;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: f */
        public boolean mo54370f() throws IOException {
            return this.f64432k == this.f64430i;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: o */
        public void mo54371o(int i14) {
            this.f64436o = i14;
            m54389S();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: p */
        public int mo54372p(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            int iMo54369e = i14 + mo54369e();
            if (iMo54369e < 0) {
                throw InvalidProtocolBufferException.m54140h();
            }
            int i15 = this.f64436o;
            if (iMo54369e > i15) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64436o = iMo54369e;
            m54389S();
            return i15;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: q */
        public boolean mo54373q() throws IOException {
            return m54387Q() != 0;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: r */
        public AbstractC19479h mo54374r() throws IOException {
            int iM54386P = m54386P();
            if (iM54386P > 0) {
                int i14 = this.f64430i;
                int i15 = this.f64432k;
                if (iM54386P <= i14 - i15) {
                    AbstractC19479h abstractC19479hM54275W = (this.f64429h && this.f64435n) ? AbstractC19479h.m54275W(this.f64428g, i15, iM54386P) : AbstractC19479h.m54284u(this.f64428g, i15, iM54386P);
                    this.f64432k += iM54386P;
                    return abstractC19479hM54275W;
                }
            }
            return iM54386P == 0 ? AbstractC19479h.f64410e : AbstractC19479h.m54274V(m54383M(iM54386P));
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: s */
        public double mo54375s() throws IOException {
            return Double.longBitsToDouble(m54385O());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: t */
        public int mo54376t() throws IOException {
            return m54386P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: u */
        public int mo54377u() throws IOException {
            return m54384N();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: v */
        public long mo54378v() throws IOException {
            return m54385O();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: w */
        public float mo54379w() throws IOException {
            return Float.intBitsToFloat(m54384N());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: x */
        public int mo54380x() throws IOException {
            return m54386P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: y */
        public long mo54381y() throws IOException {
            return m54387Q();
        }

        public b(byte[] bArr, int i14, int i15, boolean z14) {
            super();
            this.f64436o = Integer.MAX_VALUE;
            this.f64428g = bArr;
            this.f64430i = i15 + i14;
            this.f64432k = i14;
            this.f64433l = i14;
            this.f64429h = z14;
        }
    }

    /* compiled from: CodedInputStream.java */
    /* renamed from: com.google.protobuf.i$c */
    public static final class c extends AbstractC19482i {

        /* renamed from: g */
        public final Iterable<ByteBuffer> f64437g;

        /* renamed from: h */
        public final Iterator<ByteBuffer> f64438h;

        /* renamed from: i */
        public ByteBuffer f64439i;

        /* renamed from: j */
        public final boolean f64440j;

        /* renamed from: k */
        public boolean f64441k;

        /* renamed from: l */
        public int f64442l;

        /* renamed from: m */
        public int f64443m;

        /* renamed from: n */
        public int f64444n;

        /* renamed from: o */
        public int f64445o;

        /* renamed from: p */
        public int f64446p;

        /* renamed from: q */
        public int f64447q;

        /* renamed from: r */
        public long f64448r;

        /* renamed from: s */
        public long f64449s;

        /* renamed from: t */
        public long f64450t;

        /* renamed from: u */
        public long f64451u;

        /* renamed from: U */
        private void m54394U() {
            int i14 = this.f64442l + this.f64443m;
            this.f64442l = i14;
            int i15 = i14 - this.f64447q;
            int i16 = this.f64444n;
            if (i15 <= i16) {
                this.f64443m = 0;
                return;
            }
            int i17 = i15 - i16;
            this.f64443m = i17;
            this.f64442l = i14 - i17;
        }

        /* renamed from: X */
        private void m54395X() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m54398N() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: A */
        public int mo54356A() throws IOException {
            return m54400P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: B */
        public long mo54357B() throws IOException {
            return m54401Q();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: C */
        public int mo54358C() throws IOException {
            return AbstractC19482i.m54345c(m54402R());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: D */
        public long mo54359D() throws IOException {
            return AbstractC19482i.m54346d(m54403S());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: E */
        public String mo54360E() throws IOException {
            int iM54402R = m54402R();
            if (iM54402R > 0) {
                long j14 = iM54402R;
                long j15 = this.f64451u;
                long j16 = this.f64448r;
                if (j14 <= j15 - j16) {
                    byte[] bArr = new byte[iM54402R];
                    C19517t1.m54845p(j16, bArr, 0L, j14);
                    String str = new String(bArr, C19531z.f64754b);
                    this.f64448r += j14;
                    return str;
                }
            }
            if (iM54402R > 0 && iM54402R <= m54405V()) {
                byte[] bArr2 = new byte[iM54402R];
                m54399O(bArr2, 0, iM54402R);
                return new String(bArr2, C19531z.f64754b);
            }
            if (iM54402R == 0) {
                return "";
            }
            if (iM54402R < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            throw InvalidProtocolBufferException.m54143n();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: F */
        public String mo54361F() throws IOException {
            int iM54402R = m54402R();
            if (iM54402R > 0) {
                long j14 = iM54402R;
                long j15 = this.f64451u;
                long j16 = this.f64448r;
                if (j14 <= j15 - j16) {
                    String strM54892g = C19520u1.m54892g(this.f64439i, (int) (j16 - this.f64449s), iM54402R);
                    this.f64448r += j14;
                    return strM54892g;
                }
            }
            if (iM54402R >= 0 && iM54402R <= m54405V()) {
                byte[] bArr = new byte[iM54402R];
                m54399O(bArr, 0, iM54402R);
                return C19520u1.m54893h(bArr, 0, iM54402R);
            }
            if (iM54402R == 0) {
                return "";
            }
            if (iM54402R <= 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            throw InvalidProtocolBufferException.m54143n();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: G */
        public int mo54362G() throws IOException {
            if (mo54370f()) {
                this.f64445o = 0;
                return 0;
            }
            int iM54402R = m54402R();
            this.f64445o = iM54402R;
            if (C19523v1.m55028a(iM54402R) != 0) {
                return this.f64445o;
            }
            throw InvalidProtocolBufferException.m54135c();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: H */
        public int mo54363H() throws IOException {
            return m54402R();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: I */
        public long mo54364I() throws IOException {
            return m54403S();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: J */
        public boolean mo54365J(int i14) throws IOException {
            int iM55029b = C19523v1.m55029b(i14);
            if (iM55029b == 0) {
                m54395X();
                return true;
            }
            if (iM55029b == 1) {
                m54406W(8);
                return true;
            }
            if (iM55029b == 2) {
                m54406W(m54402R());
                return true;
            }
            if (iM55029b == 3) {
                m54366K();
                mo54367a(C19523v1.m55030c(C19523v1.m55028a(i14), 4));
                return true;
            }
            if (iM55029b == 4) {
                return false;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            m54406W(4);
            return true;
        }

        /* renamed from: L */
        public final long m54396L() {
            return this.f64451u - this.f64448r;
        }

        /* renamed from: M */
        public final void m54397M() throws InvalidProtocolBufferException {
            if (!this.f64438h.hasNext()) {
                throw InvalidProtocolBufferException.m54143n();
            }
            m54408Z();
        }

        /* renamed from: N */
        public byte m54398N() throws IOException {
            if (m54396L() == 0) {
                m54397M();
            }
            long j14 = this.f64448r;
            this.f64448r = 1 + j14;
            return C19517t1.m54852w(j14);
        }

        /* renamed from: O */
        public final void m54399O(byte[] bArr, int i14, int i15) throws IOException {
            if (i15 < 0 || i15 > m54405V()) {
                if (i15 > 0) {
                    throw InvalidProtocolBufferException.m54143n();
                }
                if (i15 != 0) {
                    throw InvalidProtocolBufferException.m54139g();
                }
                return;
            }
            int i16 = i15;
            while (i16 > 0) {
                if (m54396L() == 0) {
                    m54397M();
                }
                int iMin = Math.min(i16, (int) m54396L());
                long j14 = iMin;
                C19517t1.m54845p(this.f64448r, bArr, (i15 - i16) + i14, j14);
                i16 -= iMin;
                this.f64448r += j14;
            }
        }

        /* renamed from: P */
        public int m54400P() throws IOException {
            if (m54396L() < 4) {
                return ((m54398N() & 255) << 24) | (m54398N() & 255) | ((m54398N() & 255) << 8) | ((m54398N() & 255) << 16);
            }
            long j14 = this.f64448r;
            this.f64448r = 4 + j14;
            return (C19517t1.m54852w(j14) & 255) | ((C19517t1.m54852w(1 + j14) & 255) << 8) | ((C19517t1.m54852w(2 + j14) & 255) << 16) | ((C19517t1.m54852w(j14 + 3) & 255) << 24);
        }

        /* renamed from: Q */
        public long m54401Q() throws IOException {
            if (m54396L() < 8) {
                return ((m54398N() & 255) << 56) | (m54398N() & 255) | ((m54398N() & 255) << 8) | ((m54398N() & 255) << 16) | ((m54398N() & 255) << 24) | ((m54398N() & 255) << 32) | ((m54398N() & 255) << 40) | ((m54398N() & 255) << 48);
            }
            this.f64448r = 8 + this.f64448r;
            return (C19517t1.m54852w(r13) & 255) | ((C19517t1.m54852w(1 + r13) & 255) << 8) | ((C19517t1.m54852w(2 + r13) & 255) << 16) | ((C19517t1.m54852w(3 + r13) & 255) << 24) | ((C19517t1.m54852w(4 + r13) & 255) << 32) | ((C19517t1.m54852w(5 + r13) & 255) << 40) | ((C19517t1.m54852w(6 + r13) & 255) << 48) | ((C19517t1.m54852w(r13 + 7) & 255) << 56);
        }

        /* renamed from: R */
        public int m54402R() throws IOException {
            int i14;
            long j14 = this.f64448r;
            if (this.f64451u != j14) {
                long j15 = j14 + 1;
                byte bM54852w = C19517t1.m54852w(j14);
                if (bM54852w >= 0) {
                    this.f64448r++;
                    return bM54852w;
                }
                if (this.f64451u - this.f64448r >= 10) {
                    long j16 = 2 + j14;
                    int iM54852w = (C19517t1.m54852w(j15) << 7) ^ bM54852w;
                    if (iM54852w < 0) {
                        i14 = iM54852w ^ (-128);
                    } else {
                        long j17 = 3 + j14;
                        int iM54852w2 = (C19517t1.m54852w(j16) << 14) ^ iM54852w;
                        if (iM54852w2 >= 0) {
                            i14 = iM54852w2 ^ 16256;
                        } else {
                            long j18 = 4 + j14;
                            int iM54852w3 = iM54852w2 ^ (C19517t1.m54852w(j17) << 21);
                            if (iM54852w3 < 0) {
                                i14 = (-2080896) ^ iM54852w3;
                            } else {
                                j17 = 5 + j14;
                                byte bM54852w2 = C19517t1.m54852w(j18);
                                int i15 = (iM54852w3 ^ (bM54852w2 << 28)) ^ 266354560;
                                if (bM54852w2 < 0) {
                                    j18 = 6 + j14;
                                    if (C19517t1.m54852w(j17) < 0) {
                                        j17 = 7 + j14;
                                        if (C19517t1.m54852w(j18) < 0) {
                                            j18 = 8 + j14;
                                            if (C19517t1.m54852w(j17) < 0) {
                                                j17 = 9 + j14;
                                                if (C19517t1.m54852w(j18) < 0) {
                                                    long j19 = j14 + 10;
                                                    if (C19517t1.m54852w(j17) >= 0) {
                                                        i14 = i15;
                                                        j16 = j19;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i14 = i15;
                                }
                                i14 = i15;
                            }
                            j16 = j18;
                        }
                        j16 = j17;
                    }
                    this.f64448r = j16;
                    return i14;
                }
            }
            return (int) m54404T();
        }

        /* renamed from: S */
        public long m54403S() throws IOException {
            long j14;
            long j15;
            long j16;
            long j17 = this.f64448r;
            if (this.f64451u != j17) {
                long j18 = j17 + 1;
                byte bM54852w = C19517t1.m54852w(j17);
                if (bM54852w >= 0) {
                    this.f64448r++;
                    return bM54852w;
                }
                if (this.f64451u - this.f64448r >= 10) {
                    long j19 = 2 + j17;
                    int iM54852w = (C19517t1.m54852w(j18) << 7) ^ bM54852w;
                    if (iM54852w < 0) {
                        j14 = iM54852w ^ (-128);
                    } else {
                        long j24 = 3 + j17;
                        int iM54852w2 = (C19517t1.m54852w(j19) << 14) ^ iM54852w;
                        if (iM54852w2 >= 0) {
                            j14 = iM54852w2 ^ 16256;
                            j19 = j24;
                        } else {
                            long j25 = 4 + j17;
                            int iM54852w3 = iM54852w2 ^ (C19517t1.m54852w(j24) << 21);
                            if (iM54852w3 < 0) {
                                j14 = (-2080896) ^ iM54852w3;
                                j19 = j25;
                            } else {
                                long j26 = 5 + j17;
                                long jM54852w = (C19517t1.m54852w(j25) << 28) ^ iM54852w3;
                                if (jM54852w >= 0) {
                                    j16 = 266354560;
                                } else {
                                    long j27 = 6 + j17;
                                    long jM54852w2 = jM54852w ^ (C19517t1.m54852w(j26) << 35);
                                    if (jM54852w2 < 0) {
                                        j15 = -34093383808L;
                                    } else {
                                        j26 = 7 + j17;
                                        jM54852w = jM54852w2 ^ (C19517t1.m54852w(j27) << 42);
                                        if (jM54852w >= 0) {
                                            j16 = 4363953127296L;
                                        } else {
                                            j27 = 8 + j17;
                                            jM54852w2 = jM54852w ^ (C19517t1.m54852w(j26) << 49);
                                            if (jM54852w2 < 0) {
                                                j15 = -558586000294016L;
                                            } else {
                                                j26 = 9 + j17;
                                                long jM54852w3 = (jM54852w2 ^ (C19517t1.m54852w(j27) << 56)) ^ 71499008037633920L;
                                                if (jM54852w3 < 0) {
                                                    long j28 = j17 + 10;
                                                    if (C19517t1.m54852w(j26) >= 0) {
                                                        j19 = j28;
                                                        j14 = jM54852w3;
                                                    }
                                                } else {
                                                    j14 = jM54852w3;
                                                    j19 = j26;
                                                }
                                            }
                                        }
                                    }
                                    j14 = j15 ^ jM54852w2;
                                    j19 = j27;
                                }
                                j14 = j16 ^ jM54852w;
                                j19 = j26;
                            }
                        }
                    }
                    this.f64448r = j19;
                    return j14;
                }
            }
            return m54404T();
        }

        /* renamed from: T */
        public long m54404T() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m54398N() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: V */
        public final int m54405V() {
            return (int) (((this.f64442l - this.f64446p) - this.f64448r) + this.f64449s);
        }

        /* renamed from: W */
        public void m54406W(int i14) throws IOException {
            if (i14 < 0 || i14 > ((this.f64442l - this.f64446p) - this.f64448r) + this.f64449s) {
                if (i14 >= 0) {
                    throw InvalidProtocolBufferException.m54143n();
                }
                throw InvalidProtocolBufferException.m54139g();
            }
            while (i14 > 0) {
                if (m54396L() == 0) {
                    m54397M();
                }
                int iMin = Math.min(i14, (int) m54396L());
                i14 -= iMin;
                this.f64448r += iMin;
            }
        }

        /* renamed from: Y */
        public final ByteBuffer m54407Y(int i14, int i15) throws IOException {
            int iPosition = this.f64439i.position();
            int iLimit = this.f64439i.limit();
            ByteBuffer byteBuffer = this.f64439i;
            try {
                try {
                    byteBuffer.position(i14);
                    byteBuffer.limit(i15);
                    return this.f64439i.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.m54143n();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        /* renamed from: Z */
        public final void m54408Z() {
            ByteBuffer next = this.f64438h.next();
            this.f64439i = next;
            this.f64446p += (int) (this.f64448r - this.f64449s);
            long jPosition = next.position();
            this.f64448r = jPosition;
            this.f64449s = jPosition;
            this.f64451u = this.f64439i.limit();
            long jM54840k = C19517t1.m54840k(this.f64439i);
            this.f64450t = jM54840k;
            this.f64448r += jM54840k;
            this.f64449s += jM54840k;
            this.f64451u += jM54840k;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: a */
        public void mo54367a(int i14) throws InvalidProtocolBufferException {
            if (this.f64445o != i14) {
                throw InvalidProtocolBufferException.m54134b();
            }
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: e */
        public int mo54369e() {
            return (int) (((this.f64446p - this.f64447q) + this.f64448r) - this.f64449s);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: f */
        public boolean mo54370f() throws IOException {
            return (((long) this.f64446p) + this.f64448r) - this.f64449s == ((long) this.f64442l);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: o */
        public void mo54371o(int i14) {
            this.f64444n = i14;
            m54394U();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: p */
        public int mo54372p(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            int iMo54369e = i14 + mo54369e();
            int i15 = this.f64444n;
            if (iMo54369e > i15) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64444n = iMo54369e;
            m54394U();
            return i15;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: q */
        public boolean mo54373q() throws IOException {
            return m54403S() != 0;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: r */
        public AbstractC19479h mo54374r() throws IOException {
            int iM54402R = m54402R();
            if (iM54402R > 0) {
                long j14 = iM54402R;
                long j15 = this.f64451u;
                long j16 = this.f64448r;
                if (j14 <= j15 - j16) {
                    if (this.f64440j && this.f64441k) {
                        int i14 = (int) (j16 - this.f64450t);
                        AbstractC19479h abstractC19479hM54273U = AbstractC19479h.m54273U(m54407Y(i14, iM54402R + i14));
                        this.f64448r += j14;
                        return abstractC19479hM54273U;
                    }
                    byte[] bArr = new byte[iM54402R];
                    C19517t1.m54845p(j16, bArr, 0L, j14);
                    this.f64448r += j14;
                    return AbstractC19479h.m54274V(bArr);
                }
            }
            if (iM54402R <= 0 || iM54402R > m54405V()) {
                if (iM54402R == 0) {
                    return AbstractC19479h.f64410e;
                }
                if (iM54402R < 0) {
                    throw InvalidProtocolBufferException.m54139g();
                }
                throw InvalidProtocolBufferException.m54143n();
            }
            if (!this.f64440j || !this.f64441k) {
                byte[] bArr2 = new byte[iM54402R];
                m54399O(bArr2, 0, iM54402R);
                return AbstractC19479h.m54274V(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iM54402R > 0) {
                if (m54396L() == 0) {
                    m54397M();
                }
                int iMin = Math.min(iM54402R, (int) m54396L());
                int i15 = (int) (this.f64448r - this.f64450t);
                arrayList.add(AbstractC19479h.m54273U(m54407Y(i15, i15 + iMin)));
                iM54402R -= iMin;
                this.f64448r += iMin;
            }
            return AbstractC19479h.m54280p(arrayList);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: s */
        public double mo54375s() throws IOException {
            return Double.longBitsToDouble(m54401Q());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: t */
        public int mo54376t() throws IOException {
            return m54402R();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: u */
        public int mo54377u() throws IOException {
            return m54400P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: v */
        public long mo54378v() throws IOException {
            return m54401Q();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: w */
        public float mo54379w() throws IOException {
            return Float.intBitsToFloat(m54400P());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: x */
        public int mo54380x() throws IOException {
            return m54402R();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: y */
        public long mo54381y() throws IOException {
            return m54403S();
        }

        public c(Iterable<ByteBuffer> iterable, int i14, boolean z14) {
            super();
            this.f64444n = Integer.MAX_VALUE;
            this.f64442l = i14;
            this.f64437g = iterable;
            this.f64438h = iterable.iterator();
            this.f64440j = z14;
            this.f64446p = 0;
            this.f64447q = 0;
            if (i14 != 0) {
                m54408Z();
                return;
            }
            this.f64439i = C19531z.f64757e;
            this.f64448r = 0L;
            this.f64449s = 0L;
            this.f64451u = 0L;
            this.f64450t = 0L;
        }
    }

    /* compiled from: CodedInputStream.java */
    /* renamed from: com.google.protobuf.i$d */
    public static final class d extends AbstractC19482i {

        /* renamed from: g */
        public final InputStream f64452g;

        /* renamed from: h */
        public final byte[] f64453h;

        /* renamed from: i */
        public int f64454i;

        /* renamed from: j */
        public int f64455j;

        /* renamed from: k */
        public int f64456k;

        /* renamed from: l */
        public int f64457l;

        /* renamed from: m */
        public int f64458m;

        /* renamed from: n */
        public int f64459n;

        /* renamed from: L */
        public static int m54409L(InputStream inputStream) throws IOException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e14) {
                e14.m54145j();
                throw e14;
            }
        }

        /* renamed from: M */
        public static int m54410M(InputStream inputStream, byte[] bArr, int i14, int i15) throws IOException {
            try {
                return inputStream.read(bArr, i14, i15);
            } catch (InvalidProtocolBufferException e14) {
                e14.m54145j();
                throw e14;
            }
        }

        /* renamed from: X */
        private void m54411X() {
            int i14 = this.f64454i + this.f64455j;
            this.f64454i = i14;
            int i15 = this.f64458m + i14;
            int i16 = this.f64459n;
            if (i15 <= i16) {
                this.f64455j = 0;
                return;
            }
            int i17 = i15 - i16;
            this.f64455j = i17;
            this.f64454i = i14 - i17;
        }

        /* renamed from: Z */
        public static long m54412Z(InputStream inputStream, long j14) throws IOException {
            try {
                return inputStream.skip(j14);
            } catch (InvalidProtocolBufferException e14) {
                e14.m54145j();
                throw e14;
            }
        }

        /* renamed from: c0 */
        private void m54413c0() throws IOException {
            if (this.f64454i - this.f64456k >= 10) {
                m54414d0();
            } else {
                m54415e0();
            }
        }

        /* renamed from: d0 */
        private void m54414d0() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                byte[] bArr = this.f64453h;
                int i15 = this.f64456k;
                this.f64456k = i15 + 1;
                if (bArr[i15] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: e0 */
        private void m54415e0() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m54417O() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: A */
        public int mo54356A() throws IOException {
            return m54421S();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: B */
        public long mo54357B() throws IOException {
            return m54422T();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: C */
        public int mo54358C() throws IOException {
            return AbstractC19482i.m54345c(m54423U());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: D */
        public long mo54359D() throws IOException {
            return AbstractC19482i.m54346d(m54424V());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: E */
        public String mo54360E() throws IOException {
            int iM54423U = m54423U();
            if (iM54423U > 0) {
                int i14 = this.f64454i;
                int i15 = this.f64456k;
                if (iM54423U <= i14 - i15) {
                    String str = new String(this.f64453h, i15, iM54423U, C19531z.f64754b);
                    this.f64456k += iM54423U;
                    return str;
                }
            }
            if (iM54423U == 0) {
                return "";
            }
            if (iM54423U < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            if (iM54423U > this.f64454i) {
                return new String(m54418P(iM54423U, false), C19531z.f64754b);
            }
            m54426Y(iM54423U);
            String str2 = new String(this.f64453h, this.f64456k, iM54423U, C19531z.f64754b);
            this.f64456k += iM54423U;
            return str2;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: F */
        public String mo54361F() throws IOException {
            byte[] bArrM54418P;
            int iM54423U = m54423U();
            int i14 = this.f64456k;
            int i15 = this.f64454i;
            if (iM54423U <= i15 - i14 && iM54423U > 0) {
                bArrM54418P = this.f64453h;
                this.f64456k = i14 + iM54423U;
            } else {
                if (iM54423U == 0) {
                    return "";
                }
                if (iM54423U < 0) {
                    throw InvalidProtocolBufferException.m54139g();
                }
                i14 = 0;
                if (iM54423U <= i15) {
                    m54426Y(iM54423U);
                    bArrM54418P = this.f64453h;
                    this.f64456k = iM54423U;
                } else {
                    bArrM54418P = m54418P(iM54423U, false);
                }
            }
            return C19520u1.m54893h(bArrM54418P, i14, iM54423U);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: G */
        public int mo54362G() throws IOException {
            if (mo54370f()) {
                this.f64457l = 0;
                return 0;
            }
            int iM54423U = m54423U();
            this.f64457l = iM54423U;
            if (C19523v1.m55028a(iM54423U) != 0) {
                return this.f64457l;
            }
            throw InvalidProtocolBufferException.m54135c();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: H */
        public int mo54363H() throws IOException {
            return m54423U();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: I */
        public long mo54364I() throws IOException {
            return m54424V();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: J */
        public boolean mo54365J(int i14) throws IOException {
            int iM55029b = C19523v1.m55029b(i14);
            if (iM55029b == 0) {
                m54413c0();
                return true;
            }
            if (iM55029b == 1) {
                m54427a0(8);
                return true;
            }
            if (iM55029b == 2) {
                m54427a0(m54423U());
                return true;
            }
            if (iM55029b == 3) {
                m54366K();
                mo54367a(C19523v1.m55030c(C19523v1.m55028a(i14), 4));
                return true;
            }
            if (iM55029b == 4) {
                return false;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            m54427a0(4);
            return true;
        }

        /* renamed from: N */
        public final AbstractC19479h m54416N(int i14) throws IOException {
            byte[] bArrM54419Q = m54419Q(i14);
            if (bArrM54419Q != null) {
                return AbstractC19479h.m54283t(bArrM54419Q);
            }
            int i15 = this.f64456k;
            int i16 = this.f64454i;
            int length = i16 - i15;
            this.f64458m += i16;
            this.f64456k = 0;
            this.f64454i = 0;
            List<byte[]> listM54420R = m54420R(i14 - length);
            byte[] bArr = new byte[i14];
            System.arraycopy(this.f64453h, i15, bArr, 0, length);
            for (byte[] bArr2 : listM54420R) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC19479h.m54274V(bArr);
        }

        /* renamed from: O */
        public byte m54417O() throws IOException {
            if (this.f64456k == this.f64454i) {
                m54426Y(1);
            }
            byte[] bArr = this.f64453h;
            int i14 = this.f64456k;
            this.f64456k = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: P */
        public final byte[] m54418P(int i14, boolean z14) throws IOException {
            byte[] bArrM54419Q = m54419Q(i14);
            if (bArrM54419Q != null) {
                return z14 ? (byte[]) bArrM54419Q.clone() : bArrM54419Q;
            }
            int i15 = this.f64456k;
            int i16 = this.f64454i;
            int length = i16 - i15;
            this.f64458m += i16;
            this.f64456k = 0;
            this.f64454i = 0;
            List<byte[]> listM54420R = m54420R(i14 - length);
            byte[] bArr = new byte[i14];
            System.arraycopy(this.f64453h, i15, bArr, 0, length);
            for (byte[] bArr2 : listM54420R) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* renamed from: Q */
        public final byte[] m54419Q(int i14) throws IOException {
            if (i14 == 0) {
                return C19531z.f64756d;
            }
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            int i15 = this.f64458m;
            int i16 = this.f64456k;
            int i17 = i15 + i16 + i14;
            if (i17 - this.f64425c > 0) {
                throw InvalidProtocolBufferException.m54142m();
            }
            int i18 = this.f64459n;
            if (i17 > i18) {
                m54427a0((i18 - i15) - i16);
                throw InvalidProtocolBufferException.m54143n();
            }
            int i19 = this.f64454i - i16;
            int i24 = i14 - i19;
            if (i24 >= 4096 && i24 > m54409L(this.f64452g)) {
                return null;
            }
            byte[] bArr = new byte[i14];
            System.arraycopy(this.f64453h, this.f64456k, bArr, 0, i19);
            this.f64458m += this.f64454i;
            this.f64456k = 0;
            this.f64454i = 0;
            while (i19 < i14) {
                int iM54410M = m54410M(this.f64452g, bArr, i19, i14 - i19);
                if (iM54410M == -1) {
                    throw InvalidProtocolBufferException.m54143n();
                }
                this.f64458m += iM54410M;
                i19 += iM54410M;
            }
            return bArr;
        }

        /* renamed from: R */
        public final List<byte[]> m54420R(int i14) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i14 > 0) {
                int iMin = Math.min(i14, 4096);
                byte[] bArr = new byte[iMin];
                int i15 = 0;
                while (i15 < iMin) {
                    int i16 = this.f64452g.read(bArr, i15, iMin - i15);
                    if (i16 == -1) {
                        throw InvalidProtocolBufferException.m54143n();
                    }
                    this.f64458m += i16;
                    i15 += i16;
                }
                i14 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* renamed from: S */
        public int m54421S() throws IOException {
            int i14 = this.f64456k;
            if (this.f64454i - i14 < 4) {
                m54426Y(4);
                i14 = this.f64456k;
            }
            byte[] bArr = this.f64453h;
            this.f64456k = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: T */
        public long m54422T() throws IOException {
            int i14 = this.f64456k;
            if (this.f64454i - i14 < 8) {
                m54426Y(8);
                i14 = this.f64456k;
            }
            byte[] bArr = this.f64453h;
            this.f64456k = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: U */
        public int m54423U() throws IOException {
            int i14;
            int i15 = this.f64456k;
            int i16 = this.f64454i;
            if (i16 != i15) {
                byte[] bArr = this.f64453h;
                int i17 = i15 + 1;
                byte b14 = bArr[i15];
                if (b14 >= 0) {
                    this.f64456k = i17;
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
                    this.f64456k = i18;
                    return i14;
                }
            }
            return (int) m54425W();
        }

        /* renamed from: V */
        public long m54424V() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f64456k;
            int i15 = this.f64454i;
            if (i15 != i14) {
                byte[] bArr = this.f64453h;
                int i16 = i14 + 1;
                byte b14 = bArr[i14];
                if (b14 >= 0) {
                    this.f64456k = i16;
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
                    this.f64456k = i17;
                    return j14;
                }
            }
            return m54425W();
        }

        /* renamed from: W */
        public long m54425W() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m54417O() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: Y */
        public final void m54426Y(int i14) throws IOException {
            if (m54429f0(i14)) {
                return;
            }
            if (i14 <= (this.f64425c - this.f64458m) - this.f64456k) {
                throw InvalidProtocolBufferException.m54143n();
            }
            throw InvalidProtocolBufferException.m54142m();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: a */
        public void mo54367a(int i14) throws InvalidProtocolBufferException {
            if (this.f64457l != i14) {
                throw InvalidProtocolBufferException.m54134b();
            }
        }

        /* renamed from: a0 */
        public void m54427a0(int i14) throws IOException {
            int i15 = this.f64454i;
            int i16 = this.f64456k;
            if (i14 > i15 - i16 || i14 < 0) {
                m54428b0(i14);
            } else {
                this.f64456k = i16 + i14;
            }
        }

        /* renamed from: b0 */
        public final void m54428b0(int i14) throws IOException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            int i15 = this.f64458m;
            int i16 = this.f64456k;
            int i17 = i15 + i16 + i14;
            int i18 = this.f64459n;
            if (i17 > i18) {
                m54427a0((i18 - i15) - i16);
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64458m = i15 + i16;
            int i19 = this.f64454i - i16;
            this.f64454i = 0;
            this.f64456k = 0;
            while (i19 < i14) {
                try {
                    long j14 = i14 - i19;
                    long jM54412Z = m54412Z(this.f64452g, j14);
                    if (jM54412Z < 0 || jM54412Z > j14) {
                        throw new IllegalStateException(this.f64452g.getClass() + "#skip returned invalid result: " + jM54412Z + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM54412Z == 0) {
                        break;
                    } else {
                        i19 += (int) jM54412Z;
                    }
                } finally {
                    this.f64458m += i19;
                    m54411X();
                }
            }
            if (i19 >= i14) {
                return;
            }
            int i24 = this.f64454i;
            int i25 = i24 - this.f64456k;
            this.f64456k = i24;
            m54426Y(1);
            while (true) {
                int i26 = i14 - i25;
                int i27 = this.f64454i;
                if (i26 <= i27) {
                    this.f64456k = i26;
                    return;
                } else {
                    i25 += i27;
                    this.f64456k = i27;
                    m54426Y(1);
                }
            }
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: e */
        public int mo54369e() {
            return this.f64458m + this.f64456k;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: f */
        public boolean mo54370f() throws IOException {
            return this.f64456k == this.f64454i && !m54429f0(1);
        }

        /* renamed from: f0 */
        public final boolean m54429f0(int i14) throws IOException {
            int i15 = this.f64456k;
            int i16 = i15 + i14;
            int i17 = this.f64454i;
            if (i16 <= i17) {
                throw new IllegalStateException("refillBuffer() called when " + i14 + " bytes were already available in buffer");
            }
            int i18 = this.f64425c;
            int i19 = this.f64458m;
            if (i14 > (i18 - i19) - i15 || i19 + i15 + i14 > this.f64459n) {
                return false;
            }
            if (i15 > 0) {
                if (i17 > i15) {
                    byte[] bArr = this.f64453h;
                    System.arraycopy(bArr, i15, bArr, 0, i17 - i15);
                }
                this.f64458m += i15;
                this.f64454i -= i15;
                this.f64456k = 0;
            }
            InputStream inputStream = this.f64452g;
            byte[] bArr2 = this.f64453h;
            int i24 = this.f64454i;
            int iM54410M = m54410M(inputStream, bArr2, i24, Math.min(bArr2.length - i24, (this.f64425c - this.f64458m) - i24));
            if (iM54410M == 0 || iM54410M < -1 || iM54410M > this.f64453h.length) {
                throw new IllegalStateException(this.f64452g.getClass() + "#read(byte[]) returned invalid result: " + iM54410M + "\nThe InputStream implementation is buggy.");
            }
            if (iM54410M <= 0) {
                return false;
            }
            this.f64454i += iM54410M;
            m54411X();
            if (this.f64454i >= i14) {
                return true;
            }
            return m54429f0(i14);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: o */
        public void mo54371o(int i14) {
            this.f64459n = i14;
            m54411X();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: p */
        public int mo54372p(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            int i15 = i14 + this.f64458m + this.f64456k;
            int i16 = this.f64459n;
            if (i15 > i16) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64459n = i15;
            m54411X();
            return i16;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: q */
        public boolean mo54373q() throws IOException {
            return m54424V() != 0;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: r */
        public AbstractC19479h mo54374r() throws IOException {
            int iM54423U = m54423U();
            int i14 = this.f64454i;
            int i15 = this.f64456k;
            if (iM54423U <= i14 - i15 && iM54423U > 0) {
                AbstractC19479h abstractC19479hM54284u = AbstractC19479h.m54284u(this.f64453h, i15, iM54423U);
                this.f64456k += iM54423U;
                return abstractC19479hM54284u;
            }
            if (iM54423U == 0) {
                return AbstractC19479h.f64410e;
            }
            if (iM54423U >= 0) {
                return m54416N(iM54423U);
            }
            throw InvalidProtocolBufferException.m54139g();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: s */
        public double mo54375s() throws IOException {
            return Double.longBitsToDouble(m54422T());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: t */
        public int mo54376t() throws IOException {
            return m54423U();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: u */
        public int mo54377u() throws IOException {
            return m54421S();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: v */
        public long mo54378v() throws IOException {
            return m54422T();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: w */
        public float mo54379w() throws IOException {
            return Float.intBitsToFloat(m54421S());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: x */
        public int mo54380x() throws IOException {
            return m54423U();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: y */
        public long mo54381y() throws IOException {
            return m54424V();
        }

        public d(InputStream inputStream, int i14) {
            super();
            this.f64459n = Integer.MAX_VALUE;
            C19531z.m55060b(inputStream, "input");
            this.f64452g = inputStream;
            this.f64453h = new byte[i14];
            this.f64454i = 0;
            this.f64456k = 0;
            this.f64458m = 0;
        }
    }

    /* compiled from: CodedInputStream.java */
    /* renamed from: com.google.protobuf.i$e */
    public static final class e extends AbstractC19482i {

        /* renamed from: g */
        public final ByteBuffer f64460g;

        /* renamed from: h */
        public final boolean f64461h;

        /* renamed from: i */
        public final long f64462i;

        /* renamed from: j */
        public long f64463j;

        /* renamed from: k */
        public long f64464k;

        /* renamed from: l */
        public long f64465l;

        /* renamed from: m */
        public int f64466m;

        /* renamed from: n */
        public int f64467n;

        /* renamed from: o */
        public boolean f64468o;

        /* renamed from: p */
        public int f64469p;

        /* renamed from: M */
        public static boolean m54430M() {
            return C19517t1.m54815J();
        }

        /* renamed from: T */
        private void m54431T() {
            long j14 = this.f64463j + this.f64466m;
            this.f64463j = j14;
            int i14 = (int) (j14 - this.f64465l);
            int i15 = this.f64469p;
            if (i14 <= i15) {
                this.f64466m = 0;
                return;
            }
            int i16 = i14 - i15;
            this.f64466m = i16;
            this.f64463j = j14 - i16;
        }

        /* renamed from: U */
        private int m54432U() {
            return (int) (this.f64463j - this.f64464k);
        }

        /* renamed from: W */
        private void m54433W() throws IOException {
            if (m54432U() >= 10) {
                m54434X();
            } else {
                m54435Y();
            }
        }

        /* renamed from: X */
        private void m54434X() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                long j14 = this.f64464k;
                this.f64464k = 1 + j14;
                if (C19517t1.m54852w(j14) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: Y */
        private void m54435Y() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m54437N() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: A */
        public int mo54356A() throws IOException {
            return m54438O();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: B */
        public long mo54357B() throws IOException {
            return m54439P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: C */
        public int mo54358C() throws IOException {
            return AbstractC19482i.m54345c(m54440Q());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: D */
        public long mo54359D() throws IOException {
            return AbstractC19482i.m54346d(m54441R());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: E */
        public String mo54360E() throws IOException {
            int iM54440Q = m54440Q();
            if (iM54440Q <= 0 || iM54440Q > m54432U()) {
                if (iM54440Q == 0) {
                    return "";
                }
                if (iM54440Q < 0) {
                    throw InvalidProtocolBufferException.m54139g();
                }
                throw InvalidProtocolBufferException.m54143n();
            }
            byte[] bArr = new byte[iM54440Q];
            long j14 = iM54440Q;
            C19517t1.m54845p(this.f64464k, bArr, 0L, j14);
            String str = new String(bArr, C19531z.f64754b);
            this.f64464k += j14;
            return str;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: F */
        public String mo54361F() throws IOException {
            int iM54440Q = m54440Q();
            if (iM54440Q > 0 && iM54440Q <= m54432U()) {
                String strM54892g = C19520u1.m54892g(this.f64460g, m54436L(this.f64464k), iM54440Q);
                this.f64464k += iM54440Q;
                return strM54892g;
            }
            if (iM54440Q == 0) {
                return "";
            }
            if (iM54440Q <= 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            throw InvalidProtocolBufferException.m54143n();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: G */
        public int mo54362G() throws IOException {
            if (mo54370f()) {
                this.f64467n = 0;
                return 0;
            }
            int iM54440Q = m54440Q();
            this.f64467n = iM54440Q;
            if (C19523v1.m55028a(iM54440Q) != 0) {
                return this.f64467n;
            }
            throw InvalidProtocolBufferException.m54135c();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: H */
        public int mo54363H() throws IOException {
            return m54440Q();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: I */
        public long mo54364I() throws IOException {
            return m54441R();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: J */
        public boolean mo54365J(int i14) throws IOException {
            int iM55029b = C19523v1.m55029b(i14);
            if (iM55029b == 0) {
                m54433W();
                return true;
            }
            if (iM55029b == 1) {
                m54443V(8);
                return true;
            }
            if (iM55029b == 2) {
                m54443V(m54440Q());
                return true;
            }
            if (iM55029b == 3) {
                m54366K();
                mo54367a(C19523v1.m55030c(C19523v1.m55028a(i14), 4));
                return true;
            }
            if (iM55029b == 4) {
                return false;
            }
            if (iM55029b != 5) {
                throw InvalidProtocolBufferException.m54137e();
            }
            m54443V(4);
            return true;
        }

        /* renamed from: L */
        public final int m54436L(long j14) {
            return (int) (j14 - this.f64462i);
        }

        /* renamed from: N */
        public byte m54437N() throws IOException {
            long j14 = this.f64464k;
            if (j14 == this.f64463j) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64464k = 1 + j14;
            return C19517t1.m54852w(j14);
        }

        /* renamed from: O */
        public int m54438O() throws IOException {
            long j14 = this.f64464k;
            if (this.f64463j - j14 < 4) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64464k = 4 + j14;
            return (C19517t1.m54852w(j14) & 255) | ((C19517t1.m54852w(1 + j14) & 255) << 8) | ((C19517t1.m54852w(2 + j14) & 255) << 16) | ((C19517t1.m54852w(j14 + 3) & 255) << 24);
        }

        /* renamed from: P */
        public long m54439P() throws IOException {
            long j14 = this.f64464k;
            if (this.f64463j - j14 < 8) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64464k = 8 + j14;
            return ((C19517t1.m54852w(j14 + 7) & 255) << 56) | (C19517t1.m54852w(j14) & 255) | ((C19517t1.m54852w(1 + j14) & 255) << 8) | ((C19517t1.m54852w(2 + j14) & 255) << 16) | ((C19517t1.m54852w(3 + j14) & 255) << 24) | ((C19517t1.m54852w(4 + j14) & 255) << 32) | ((C19517t1.m54852w(5 + j14) & 255) << 40) | ((C19517t1.m54852w(6 + j14) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.C19517t1.m54852w(r3) < 0) goto L34;
         */
        /* renamed from: Q */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int m54440Q() throws java.io.IOException {
            /*
                r9 = this;
                long r0 = r9.f64464k
                long r2 = r9.f64463j
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.protobuf.C19517t1.m54852w(r0)
                if (r4 < 0) goto L16
                r9.f64464k = r2
                return r4
            L16:
                long r5 = r9.f64463j
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.protobuf.C19517t1.m54852w(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.C19517t1.m54852w(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.C19517t1.m54852w(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.C19517t1.m54852w(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.C19517t1.m54852w(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.C19517t1.m54852w(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.C19517t1.m54852w(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.protobuf.C19517t1.m54852w(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.protobuf.C19517t1.m54852w(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.m54442S()
                int r9 = (int) r0
                return r9
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.f64464k = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.AbstractC19482i.e.m54440Q():int");
        }

        /* renamed from: R */
        public long m54441R() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14;
            long j17 = this.f64464k;
            if (this.f64463j != j17) {
                long j18 = 1 + j17;
                byte bM54852w = C19517t1.m54852w(j17);
                if (bM54852w >= 0) {
                    this.f64464k = j18;
                    return bM54852w;
                }
                if (this.f64463j - j18 >= 9) {
                    long j19 = 2 + j17;
                    int iM54852w = (C19517t1.m54852w(j18) << 7) ^ bM54852w;
                    if (iM54852w >= 0) {
                        long j24 = 3 + j17;
                        int iM54852w2 = iM54852w ^ (C19517t1.m54852w(j19) << 14);
                        if (iM54852w2 >= 0) {
                            j14 = iM54852w2 ^ 16256;
                            j19 = j24;
                        } else {
                            j19 = 4 + j17;
                            int iM54852w3 = iM54852w2 ^ (C19517t1.m54852w(j24) << 21);
                            if (iM54852w3 < 0) {
                                i14 = (-2080896) ^ iM54852w3;
                            } else {
                                long j25 = 5 + j17;
                                long jM54852w = iM54852w3 ^ (C19517t1.m54852w(j19) << 28);
                                if (jM54852w >= 0) {
                                    j16 = 266354560;
                                } else {
                                    long j26 = 6 + j17;
                                    long jM54852w2 = jM54852w ^ (C19517t1.m54852w(j25) << 35);
                                    if (jM54852w2 < 0) {
                                        j15 = -34093383808L;
                                    } else {
                                        j25 = 7 + j17;
                                        jM54852w = jM54852w2 ^ (C19517t1.m54852w(j26) << 42);
                                        if (jM54852w >= 0) {
                                            j16 = 4363953127296L;
                                        } else {
                                            j26 = 8 + j17;
                                            jM54852w2 = jM54852w ^ (C19517t1.m54852w(j25) << 49);
                                            if (jM54852w2 < 0) {
                                                j15 = -558586000294016L;
                                            } else {
                                                long j27 = j17 + 9;
                                                long jM54852w3 = (jM54852w2 ^ (C19517t1.m54852w(j26) << 56)) ^ 71499008037633920L;
                                                if (jM54852w3 < 0) {
                                                    long j28 = j17 + 10;
                                                    if (C19517t1.m54852w(j27) >= 0) {
                                                        j19 = j28;
                                                        j14 = jM54852w3;
                                                    }
                                                } else {
                                                    j14 = jM54852w3;
                                                    j19 = j27;
                                                }
                                            }
                                        }
                                    }
                                    j14 = j15 ^ jM54852w2;
                                    j19 = j26;
                                }
                                j14 = j16 ^ jM54852w;
                                j19 = j25;
                            }
                        }
                        this.f64464k = j19;
                        return j14;
                    }
                    i14 = iM54852w ^ (-128);
                    j14 = i14;
                    this.f64464k = j19;
                    return j14;
                }
            }
            return m54442S();
        }

        /* renamed from: S */
        public long m54442S() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m54437N() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m54138f();
        }

        /* renamed from: V */
        public void m54443V(int i14) throws IOException {
            if (i14 >= 0 && i14 <= m54432U()) {
                this.f64464k += i14;
            } else {
                if (i14 >= 0) {
                    throw InvalidProtocolBufferException.m54143n();
                }
                throw InvalidProtocolBufferException.m54139g();
            }
        }

        /* renamed from: Z */
        public final ByteBuffer m54444Z(long j14, long j15) throws IOException {
            int iPosition = this.f64460g.position();
            int iLimit = this.f64460g.limit();
            ByteBuffer byteBuffer = this.f64460g;
            try {
                try {
                    byteBuffer.position(m54436L(j14));
                    byteBuffer.limit(m54436L(j15));
                    return this.f64460g.slice();
                } catch (IllegalArgumentException e14) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionM54143n = InvalidProtocolBufferException.m54143n();
                    invalidProtocolBufferExceptionM54143n.initCause(e14);
                    throw invalidProtocolBufferExceptionM54143n;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: a */
        public void mo54367a(int i14) throws InvalidProtocolBufferException {
            if (this.f64467n != i14) {
                throw InvalidProtocolBufferException.m54134b();
            }
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: e */
        public int mo54369e() {
            return (int) (this.f64464k - this.f64465l);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: f */
        public boolean mo54370f() throws IOException {
            return this.f64464k == this.f64463j;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: o */
        public void mo54371o(int i14) {
            this.f64469p = i14;
            m54431T();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: p */
        public int mo54372p(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m54139g();
            }
            int iMo54369e = i14 + mo54369e();
            int i15 = this.f64469p;
            if (iMo54369e > i15) {
                throw InvalidProtocolBufferException.m54143n();
            }
            this.f64469p = iMo54369e;
            m54431T();
            return i15;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: q */
        public boolean mo54373q() throws IOException {
            return m54441R() != 0;
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: r */
        public AbstractC19479h mo54374r() throws IOException {
            int iM54440Q = m54440Q();
            if (iM54440Q <= 0 || iM54440Q > m54432U()) {
                if (iM54440Q == 0) {
                    return AbstractC19479h.f64410e;
                }
                if (iM54440Q < 0) {
                    throw InvalidProtocolBufferException.m54139g();
                }
                throw InvalidProtocolBufferException.m54143n();
            }
            if (this.f64461h && this.f64468o) {
                long j14 = this.f64464k;
                long j15 = iM54440Q;
                ByteBuffer byteBufferM54444Z = m54444Z(j14, j14 + j15);
                this.f64464k += j15;
                return AbstractC19479h.m54273U(byteBufferM54444Z);
            }
            byte[] bArr = new byte[iM54440Q];
            long j16 = iM54440Q;
            C19517t1.m54845p(this.f64464k, bArr, 0L, j16);
            this.f64464k += j16;
            return AbstractC19479h.m54274V(bArr);
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: s */
        public double mo54375s() throws IOException {
            return Double.longBitsToDouble(m54439P());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: t */
        public int mo54376t() throws IOException {
            return m54440Q();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: u */
        public int mo54377u() throws IOException {
            return m54438O();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: v */
        public long mo54378v() throws IOException {
            return m54439P();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: w */
        public float mo54379w() throws IOException {
            return Float.intBitsToFloat(m54438O());
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: x */
        public int mo54380x() throws IOException {
            return m54440Q();
        }

        @Override // com.google.protobuf.AbstractC19482i
        /* renamed from: y */
        public long mo54381y() throws IOException {
            return m54441R();
        }

        public e(ByteBuffer byteBuffer, boolean z14) {
            super();
            this.f64469p = Integer.MAX_VALUE;
            this.f64460g = byteBuffer;
            long jM54840k = C19517t1.m54840k(byteBuffer);
            this.f64462i = jM54840k;
            this.f64463j = byteBuffer.limit() + jM54840k;
            long jPosition = jM54840k + byteBuffer.position();
            this.f64464k = jPosition;
            this.f64465l = jPosition;
            this.f64461h = z14;
        }
    }

    /* renamed from: c */
    public static int m54345c(int i14) {
        return (-(i14 & 1)) ^ (i14 >>> 1);
    }

    /* renamed from: d */
    public static long m54346d(long j14) {
        return (-(j14 & 1)) ^ (j14 >>> 1);
    }

    /* renamed from: g */
    public static AbstractC19482i m54347g(InputStream inputStream) {
        return m54348h(inputStream, 4096);
    }

    /* renamed from: h */
    public static AbstractC19482i m54348h(InputStream inputStream, int i14) {
        if (i14 > 0) {
            return inputStream == null ? m54352l(C19531z.f64756d) : new d(inputStream, i14);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* renamed from: i */
    public static AbstractC19482i m54349i(Iterable<ByteBuffer> iterable, boolean z14) {
        int i14 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : iterable) {
            iRemaining += byteBuffer.remaining();
            i14 = byteBuffer.hasArray() ? i14 | 1 : byteBuffer.isDirect() ? i14 | 2 : i14 | 4;
        }
        return i14 == 2 ? new c(iterable, iRemaining, z14) : m54347g(new C19462b0(iterable));
    }

    /* renamed from: j */
    public static AbstractC19482i m54350j(ByteBuffer byteBuffer) {
        return m54351k(byteBuffer, false);
    }

    /* renamed from: k */
    public static AbstractC19482i m54351k(ByteBuffer byteBuffer, boolean z14) {
        if (byteBuffer.hasArray()) {
            return m54354n(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z14);
        }
        if (byteBuffer.isDirect() && e.m54430M()) {
            return new e(byteBuffer, z14);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m54354n(bArr, 0, iRemaining, true);
    }

    /* renamed from: l */
    public static AbstractC19482i m54352l(byte[] bArr) {
        return m54353m(bArr, 0, bArr.length);
    }

    /* renamed from: m */
    public static AbstractC19482i m54353m(byte[] bArr, int i14, int i15) {
        return m54354n(bArr, i14, i15, false);
    }

    /* renamed from: n */
    public static AbstractC19482i m54354n(byte[] bArr, int i14, int i15, boolean z14) {
        b bVar = new b(bArr, i14, i15, z14);
        try {
            bVar.mo54372p(i15);
            return bVar;
        } catch (InvalidProtocolBufferException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: z */
    public static int m54355z(int i14, InputStream inputStream) throws IOException {
        if ((i14 & 128) == 0) {
            return i14;
        }
        int i15 = i14 & 127;
        int i16 = 7;
        while (i16 < 32) {
            int i17 = inputStream.read();
            if (i17 == -1) {
                throw InvalidProtocolBufferException.m54143n();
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
                throw InvalidProtocolBufferException.m54143n();
            }
            if ((i18 & 128) == 0) {
                return i15;
            }
            i16 += 7;
        }
        throw InvalidProtocolBufferException.m54138f();
    }

    /* renamed from: A */
    public abstract int mo54356A() throws IOException;

    /* renamed from: B */
    public abstract long mo54357B() throws IOException;

    /* renamed from: C */
    public abstract int mo54358C() throws IOException;

    /* renamed from: D */
    public abstract long mo54359D() throws IOException;

    /* renamed from: E */
    public abstract String mo54360E() throws IOException;

    /* renamed from: F */
    public abstract String mo54361F() throws IOException;

    /* renamed from: G */
    public abstract int mo54362G() throws IOException;

    /* renamed from: H */
    public abstract int mo54363H() throws IOException;

    /* renamed from: I */
    public abstract long mo54364I() throws IOException;

    /* renamed from: J */
    public abstract boolean mo54365J(int i14) throws IOException;

    /* renamed from: K */
    public void m54366K() throws IOException {
        int iMo54362G;
        do {
            iMo54362G = mo54362G();
            if (iMo54362G == 0) {
                return;
            }
            m54368b();
            this.f64423a++;
            this.f64423a--;
        } while (mo54365J(iMo54362G));
    }

    /* renamed from: a */
    public abstract void mo54367a(int i14) throws InvalidProtocolBufferException;

    /* renamed from: b */
    public void m54368b() throws InvalidProtocolBufferException {
        if (this.f64423a >= this.f64424b) {
            throw InvalidProtocolBufferException.m54141i();
        }
    }

    /* renamed from: e */
    public abstract int mo54369e();

    /* renamed from: f */
    public abstract boolean mo54370f() throws IOException;

    /* renamed from: o */
    public abstract void mo54371o(int i14);

    /* renamed from: p */
    public abstract int mo54372p(int i14) throws InvalidProtocolBufferException;

    /* renamed from: q */
    public abstract boolean mo54373q() throws IOException;

    /* renamed from: r */
    public abstract AbstractC19479h mo54374r() throws IOException;

    /* renamed from: s */
    public abstract double mo54375s() throws IOException;

    /* renamed from: t */
    public abstract int mo54376t() throws IOException;

    /* renamed from: u */
    public abstract int mo54377u() throws IOException;

    /* renamed from: v */
    public abstract long mo54378v() throws IOException;

    /* renamed from: w */
    public abstract float mo54379w() throws IOException;

    /* renamed from: x */
    public abstract int mo54380x() throws IOException;

    /* renamed from: y */
    public abstract long mo54381y() throws IOException;

    public AbstractC19482i() {
        this.f64424b = f64422f;
        this.f64425c = Integer.MAX_VALUE;
        this.f64427e = false;
    }
}
