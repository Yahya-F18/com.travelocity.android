package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: CodedInputStream.java */
/* renamed from: androidx.datastore.preferences.protobuf.i */
/* loaded from: classes.dex */
public abstract class AbstractC3889i {

    /* renamed from: a */
    public int f21567a;

    /* renamed from: b */
    public int f21568b;

    /* renamed from: c */
    public int f21569c;

    /* renamed from: d */
    public C3892j f21570d;

    /* renamed from: e */
    public boolean f21571e;

    /* compiled from: CodedInputStream.java */
    /* renamed from: androidx.datastore.preferences.protobuf.i$b */
    public static final class b extends AbstractC3889i {

        /* renamed from: f */
        public final byte[] f21572f;

        /* renamed from: g */
        public final boolean f21573g;

        /* renamed from: h */
        public int f21574h;

        /* renamed from: i */
        public int f21575i;

        /* renamed from: j */
        public int f21576j;

        /* renamed from: k */
        public int f21577k;

        /* renamed from: l */
        public int f21578l;

        /* renamed from: m */
        public boolean f21579m;

        /* renamed from: n */
        public int f21580n;

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: A */
        public String mo17364A() throws IOException {
            int iM17392J = m17392J();
            if (iM17392J > 0) {
                int i14 = this.f21574h;
                int i15 = this.f21576j;
                if (iM17392J <= i14 - i15) {
                    String strM17666e = C3912p1.m17666e(this.f21572f, i15, iM17392J);
                    this.f21576j += iM17392J;
                    return strM17666e;
                }
            }
            if (iM17392J == 0) {
                return "";
            }
            if (iM17392J <= 0) {
                throw InvalidProtocolBufferException.m17060f();
            }
            throw InvalidProtocolBufferException.m17064l();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: B */
        public int mo17365B() throws IOException {
            if (mo17371e()) {
                this.f21578l = 0;
                return 0;
            }
            int iM17392J = m17392J();
            this.f21578l = iM17392J;
            if (C3915q1.m17704a(iM17392J) != 0) {
                return this.f21578l;
            }
            throw InvalidProtocolBufferException.m17056b();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: C */
        public int mo17366C() throws IOException {
            return m17392J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: D */
        public long mo17367D() throws IOException {
            return m17393K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: E */
        public boolean mo17368E(int i14) throws IOException {
            int iM17705b = C3915q1.m17705b(i14);
            if (iM17705b == 0) {
                m17398P();
                return true;
            }
            if (iM17705b == 1) {
                m17397O(8);
                return true;
            }
            if (iM17705b == 2) {
                m17397O(m17392J());
                return true;
            }
            if (iM17705b == 3) {
                m17396N();
                mo17369a(C3915q1.m17706c(C3915q1.m17704a(i14), 4));
                return true;
            }
            if (iM17705b == 4) {
                return false;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            m17397O(4);
            return true;
        }

        /* renamed from: F */
        public byte m17388F() throws IOException {
            int i14 = this.f21576j;
            if (i14 == this.f21574h) {
                throw InvalidProtocolBufferException.m17064l();
            }
            byte[] bArr = this.f21572f;
            this.f21576j = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: G */
        public byte[] m17389G(int i14) throws IOException {
            if (i14 > 0) {
                int i15 = this.f21574h;
                int i16 = this.f21576j;
                if (i14 <= i15 - i16) {
                    int i17 = i14 + i16;
                    this.f21576j = i17;
                    return Arrays.copyOfRange(this.f21572f, i16, i17);
                }
            }
            if (i14 > 0) {
                throw InvalidProtocolBufferException.m17064l();
            }
            if (i14 == 0) {
                return C3933z.f21829c;
            }
            throw InvalidProtocolBufferException.m17060f();
        }

        /* renamed from: H */
        public int m17390H() throws IOException {
            int i14 = this.f21576j;
            if (this.f21574h - i14 < 4) {
                throw InvalidProtocolBufferException.m17064l();
            }
            byte[] bArr = this.f21572f;
            this.f21576j = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: I */
        public long m17391I() throws IOException {
            int i14 = this.f21576j;
            if (this.f21574h - i14 < 8) {
                throw InvalidProtocolBufferException.m17064l();
            }
            byte[] bArr = this.f21572f;
            this.f21576j = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: J */
        public int m17392J() throws IOException {
            int i14;
            int i15 = this.f21576j;
            int i16 = this.f21574h;
            if (i16 != i15) {
                byte[] bArr = this.f21572f;
                int i17 = i15 + 1;
                byte b14 = bArr[i15];
                if (b14 >= 0) {
                    this.f21576j = i17;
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
                    this.f21576j = i18;
                    return i14;
                }
            }
            return (int) m17394L();
        }

        /* renamed from: K */
        public long m17393K() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f21576j;
            int i15 = this.f21574h;
            if (i15 != i14) {
                byte[] bArr = this.f21572f;
                int i16 = i14 + 1;
                byte b14 = bArr[i14];
                if (b14 >= 0) {
                    this.f21576j = i16;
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
                    this.f21576j = i17;
                    return j14;
                }
            }
            return m17394L();
        }

        /* renamed from: L */
        public long m17394L() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m17388F() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        /* renamed from: M */
        public final void m17395M() {
            int i14 = this.f21574h + this.f21575i;
            this.f21574h = i14;
            int i15 = i14 - this.f21577k;
            int i16 = this.f21580n;
            if (i15 <= i16) {
                this.f21575i = 0;
                return;
            }
            int i17 = i15 - i16;
            this.f21575i = i17;
            this.f21574h = i14 - i17;
        }

        /* renamed from: N */
        public void m17396N() throws IOException {
            int iMo17365B;
            do {
                iMo17365B = mo17365B();
                if (iMo17365B == 0) {
                    return;
                }
            } while (mo17368E(iMo17365B));
        }

        /* renamed from: O */
        public void m17397O(int i14) throws IOException {
            if (i14 >= 0) {
                int i15 = this.f21574h;
                int i16 = this.f21576j;
                if (i14 <= i15 - i16) {
                    this.f21576j = i16 + i14;
                    return;
                }
            }
            if (i14 >= 0) {
                throw InvalidProtocolBufferException.m17064l();
            }
            throw InvalidProtocolBufferException.m17060f();
        }

        /* renamed from: P */
        public final void m17398P() throws IOException {
            if (this.f21574h - this.f21576j >= 10) {
                m17399Q();
            } else {
                m17400R();
            }
        }

        /* renamed from: Q */
        public final void m17399Q() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                byte[] bArr = this.f21572f;
                int i15 = this.f21576j;
                this.f21576j = i15 + 1;
                if (bArr[i15] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        /* renamed from: R */
        public final void m17400R() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m17388F() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: a */
        public void mo17369a(int i14) throws InvalidProtocolBufferException {
            if (this.f21578l != i14) {
                throw InvalidProtocolBufferException.m17055a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: d */
        public int mo17370d() {
            return this.f21576j - this.f21577k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: e */
        public boolean mo17371e() throws IOException {
            return this.f21576j == this.f21574h;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: k */
        public void mo17372k(int i14) {
            this.f21580n = i14;
            m17395M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: l */
        public int mo17373l(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m17060f();
            }
            int iMo17370d = i14 + mo17370d();
            int i15 = this.f21580n;
            if (iMo17370d > i15) {
                throw InvalidProtocolBufferException.m17064l();
            }
            this.f21580n = iMo17370d;
            m17395M();
            return i15;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: m */
        public boolean mo17374m() throws IOException {
            return m17393K() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: n */
        public AbstractC3886h mo17375n() throws IOException {
            int iM17392J = m17392J();
            if (iM17392J > 0) {
                int i14 = this.f21574h;
                int i15 = this.f21576j;
                if (iM17392J <= i14 - i15) {
                    AbstractC3886h abstractC3886hM17292H = (this.f21573g && this.f21579m) ? AbstractC3886h.m17292H(this.f21572f, i15, iM17392J) : AbstractC3886h.m17297n(this.f21572f, i15, iM17392J);
                    this.f21576j += iM17392J;
                    return abstractC3886hM17292H;
                }
            }
            return iM17392J == 0 ? AbstractC3886h.f21531e : AbstractC3886h.m17291G(m17389G(iM17392J));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: o */
        public double mo17376o() throws IOException {
            return Double.longBitsToDouble(m17391I());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: p */
        public int mo17377p() throws IOException {
            return m17392J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: q */
        public int mo17378q() throws IOException {
            return m17390H();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: r */
        public long mo17379r() throws IOException {
            return m17391I();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: s */
        public float mo17380s() throws IOException {
            return Float.intBitsToFloat(m17390H());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: t */
        public int mo17381t() throws IOException {
            return m17392J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: u */
        public long mo17382u() throws IOException {
            return m17393K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: v */
        public int mo17383v() throws IOException {
            return m17390H();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: w */
        public long mo17384w() throws IOException {
            return m17391I();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: x */
        public int mo17385x() throws IOException {
            return AbstractC3889i.m17357b(m17392J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: y */
        public long mo17386y() throws IOException {
            return AbstractC3889i.m17358c(m17393K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: z */
        public String mo17387z() throws IOException {
            int iM17392J = m17392J();
            if (iM17392J > 0) {
                int i14 = this.f21574h;
                int i15 = this.f21576j;
                if (iM17392J <= i14 - i15) {
                    String str = new String(this.f21572f, i15, iM17392J, C3933z.f21827a);
                    this.f21576j += iM17392J;
                    return str;
                }
            }
            if (iM17392J == 0) {
                return "";
            }
            if (iM17392J < 0) {
                throw InvalidProtocolBufferException.m17060f();
            }
            throw InvalidProtocolBufferException.m17064l();
        }

        public b(byte[] bArr, int i14, int i15, boolean z14) {
            super();
            this.f21580n = Integer.MAX_VALUE;
            this.f21572f = bArr;
            this.f21574h = i15 + i14;
            this.f21576j = i14;
            this.f21577k = i14;
            this.f21573g = z14;
        }
    }

    /* compiled from: CodedInputStream.java */
    /* renamed from: androidx.datastore.preferences.protobuf.i$c */
    public static final class c extends AbstractC3889i {

        /* renamed from: f */
        public final InputStream f21581f;

        /* renamed from: g */
        public final byte[] f21582g;

        /* renamed from: h */
        public int f21583h;

        /* renamed from: i */
        public int f21584i;

        /* renamed from: j */
        public int f21585j;

        /* renamed from: k */
        public int f21586k;

        /* renamed from: l */
        public int f21587l;

        /* renamed from: m */
        public int f21588m;

        /* renamed from: P */
        private void m17401P() {
            int i14 = this.f21583h + this.f21584i;
            this.f21583h = i14;
            int i15 = this.f21587l + i14;
            int i16 = this.f21588m;
            if (i15 <= i16) {
                this.f21584i = 0;
                return;
            }
            int i17 = i15 - i16;
            this.f21584i = i17;
            this.f21583h = i14 - i17;
        }

        /* renamed from: U */
        private void m17402U() throws IOException {
            if (this.f21583h - this.f21585j >= 10) {
                m17403V();
            } else {
                m17404W();
            }
        }

        /* renamed from: V */
        private void m17403V() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                byte[] bArr = this.f21582g;
                int i15 = this.f21585j;
                this.f21585j = i15 + 1;
                if (bArr[i15] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        /* renamed from: W */
        private void m17404W() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m17406G() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: A */
        public String mo17364A() throws IOException {
            byte[] bArrM17407H;
            int iM17412M = m17412M();
            int i14 = this.f21585j;
            int i15 = this.f21583h;
            if (iM17412M <= i15 - i14 && iM17412M > 0) {
                bArrM17407H = this.f21582g;
                this.f21585j = i14 + iM17412M;
            } else {
                if (iM17412M == 0) {
                    return "";
                }
                i14 = 0;
                if (iM17412M <= i15) {
                    m17415Q(iM17412M);
                    bArrM17407H = this.f21582g;
                    this.f21585j = iM17412M;
                } else {
                    bArrM17407H = m17407H(iM17412M, false);
                }
            }
            return C3912p1.m17666e(bArrM17407H, i14, iM17412M);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: B */
        public int mo17365B() throws IOException {
            if (mo17371e()) {
                this.f21586k = 0;
                return 0;
            }
            int iM17412M = m17412M();
            this.f21586k = iM17412M;
            if (C3915q1.m17704a(iM17412M) != 0) {
                return this.f21586k;
            }
            throw InvalidProtocolBufferException.m17056b();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: C */
        public int mo17366C() throws IOException {
            return m17412M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: D */
        public long mo17367D() throws IOException {
            return m17413N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: E */
        public boolean mo17368E(int i14) throws IOException {
            int iM17705b = C3915q1.m17705b(i14);
            if (iM17705b == 0) {
                m17402U();
                return true;
            }
            if (iM17705b == 1) {
                m17417S(8);
                return true;
            }
            if (iM17705b == 2) {
                m17417S(m17412M());
                return true;
            }
            if (iM17705b == 3) {
                m17416R();
                mo17369a(C3915q1.m17706c(C3915q1.m17704a(i14), 4));
                return true;
            }
            if (iM17705b == 4) {
                return false;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            m17417S(4);
            return true;
        }

        /* renamed from: F */
        public final AbstractC3886h m17405F(int i14) throws IOException {
            byte[] bArrM17408I = m17408I(i14);
            if (bArrM17408I != null) {
                return AbstractC3886h.m17296m(bArrM17408I);
            }
            int i15 = this.f21585j;
            int i16 = this.f21583h;
            int length = i16 - i15;
            this.f21587l += i16;
            this.f21585j = 0;
            this.f21583h = 0;
            List<byte[]> listM17409J = m17409J(i14 - length);
            byte[] bArr = new byte[i14];
            System.arraycopy(this.f21582g, i15, bArr, 0, length);
            for (byte[] bArr2 : listM17409J) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC3886h.m17291G(bArr);
        }

        /* renamed from: G */
        public byte m17406G() throws IOException {
            if (this.f21585j == this.f21583h) {
                m17415Q(1);
            }
            byte[] bArr = this.f21582g;
            int i14 = this.f21585j;
            this.f21585j = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: H */
        public final byte[] m17407H(int i14, boolean z14) throws IOException {
            byte[] bArrM17408I = m17408I(i14);
            if (bArrM17408I != null) {
                return z14 ? (byte[]) bArrM17408I.clone() : bArrM17408I;
            }
            int i15 = this.f21585j;
            int i16 = this.f21583h;
            int length = i16 - i15;
            this.f21587l += i16;
            this.f21585j = 0;
            this.f21583h = 0;
            List<byte[]> listM17409J = m17409J(i14 - length);
            byte[] bArr = new byte[i14];
            System.arraycopy(this.f21582g, i15, bArr, 0, length);
            for (byte[] bArr2 : listM17409J) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* renamed from: I */
        public final byte[] m17408I(int i14) throws IOException {
            if (i14 == 0) {
                return C3933z.f21829c;
            }
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m17060f();
            }
            int i15 = this.f21587l;
            int i16 = this.f21585j;
            int i17 = i15 + i16 + i14;
            if (i17 - this.f21569c > 0) {
                throw InvalidProtocolBufferException.m17063j();
            }
            int i18 = this.f21588m;
            if (i17 > i18) {
                m17417S((i18 - i15) - i16);
                throw InvalidProtocolBufferException.m17064l();
            }
            int i19 = this.f21583h - i16;
            int i24 = i14 - i19;
            if (i24 >= 4096 && i24 > this.f21581f.available()) {
                return null;
            }
            byte[] bArr = new byte[i14];
            System.arraycopy(this.f21582g, this.f21585j, bArr, 0, i19);
            this.f21587l += this.f21583h;
            this.f21585j = 0;
            this.f21583h = 0;
            while (i19 < i14) {
                int i25 = this.f21581f.read(bArr, i19, i14 - i19);
                if (i25 == -1) {
                    throw InvalidProtocolBufferException.m17064l();
                }
                this.f21587l += i25;
                i19 += i25;
            }
            return bArr;
        }

        /* renamed from: J */
        public final List<byte[]> m17409J(int i14) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i14 > 0) {
                int iMin = Math.min(i14, 4096);
                byte[] bArr = new byte[iMin];
                int i15 = 0;
                while (i15 < iMin) {
                    int i16 = this.f21581f.read(bArr, i15, iMin - i15);
                    if (i16 == -1) {
                        throw InvalidProtocolBufferException.m17064l();
                    }
                    this.f21587l += i16;
                    i15 += i16;
                }
                i14 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* renamed from: K */
        public int m17410K() throws IOException {
            int i14 = this.f21585j;
            if (this.f21583h - i14 < 4) {
                m17415Q(4);
                i14 = this.f21585j;
            }
            byte[] bArr = this.f21582g;
            this.f21585j = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: L */
        public long m17411L() throws IOException {
            int i14 = this.f21585j;
            if (this.f21583h - i14 < 8) {
                m17415Q(8);
                i14 = this.f21585j;
            }
            byte[] bArr = this.f21582g;
            this.f21585j = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: M */
        public int m17412M() throws IOException {
            int i14;
            int i15 = this.f21585j;
            int i16 = this.f21583h;
            if (i16 != i15) {
                byte[] bArr = this.f21582g;
                int i17 = i15 + 1;
                byte b14 = bArr[i15];
                if (b14 >= 0) {
                    this.f21585j = i17;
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
                    this.f21585j = i18;
                    return i14;
                }
            }
            return (int) m17414O();
        }

        /* renamed from: N */
        public long m17413N() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f21585j;
            int i15 = this.f21583h;
            if (i15 != i14) {
                byte[] bArr = this.f21582g;
                int i16 = i14 + 1;
                byte b14 = bArr[i14];
                if (b14 >= 0) {
                    this.f21585j = i16;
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
                    this.f21585j = i17;
                    return j14;
                }
            }
            return m17414O();
        }

        /* renamed from: O */
        public long m17414O() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m17406G() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        /* renamed from: Q */
        public final void m17415Q(int i14) throws IOException {
            if (m17419X(i14)) {
                return;
            }
            if (i14 <= (this.f21569c - this.f21587l) - this.f21585j) {
                throw InvalidProtocolBufferException.m17064l();
            }
            throw InvalidProtocolBufferException.m17063j();
        }

        /* renamed from: R */
        public void m17416R() throws IOException {
            int iMo17365B;
            do {
                iMo17365B = mo17365B();
                if (iMo17365B == 0) {
                    return;
                }
            } while (mo17368E(iMo17365B));
        }

        /* renamed from: S */
        public void m17417S(int i14) throws IOException {
            int i15 = this.f21583h;
            int i16 = this.f21585j;
            if (i14 > i15 - i16 || i14 < 0) {
                m17418T(i14);
            } else {
                this.f21585j = i16 + i14;
            }
        }

        /* renamed from: T */
        public final void m17418T(int i14) throws IOException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m17060f();
            }
            int i15 = this.f21587l;
            int i16 = this.f21585j;
            int i17 = i15 + i16 + i14;
            int i18 = this.f21588m;
            if (i17 > i18) {
                m17417S((i18 - i15) - i16);
                throw InvalidProtocolBufferException.m17064l();
            }
            this.f21587l = i15 + i16;
            int i19 = this.f21583h - i16;
            this.f21583h = 0;
            this.f21585j = 0;
            while (i19 < i14) {
                try {
                    long j14 = i14 - i19;
                    long jSkip = this.f21581f.skip(j14);
                    if (jSkip < 0 || jSkip > j14) {
                        throw new IllegalStateException(this.f21581f.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i19 += (int) jSkip;
                    }
                } finally {
                    this.f21587l += i19;
                    m17401P();
                }
            }
            if (i19 >= i14) {
                return;
            }
            int i24 = this.f21583h;
            int i25 = i24 - this.f21585j;
            this.f21585j = i24;
            m17415Q(1);
            while (true) {
                int i26 = i14 - i25;
                int i27 = this.f21583h;
                if (i26 <= i27) {
                    this.f21585j = i26;
                    return;
                } else {
                    i25 += i27;
                    this.f21585j = i27;
                    m17415Q(1);
                }
            }
        }

        /* renamed from: X */
        public final boolean m17419X(int i14) throws IOException {
            int i15 = this.f21585j;
            int i16 = i15 + i14;
            int i17 = this.f21583h;
            if (i16 <= i17) {
                throw new IllegalStateException("refillBuffer() called when " + i14 + " bytes were already available in buffer");
            }
            int i18 = this.f21569c;
            int i19 = this.f21587l;
            if (i14 > (i18 - i19) - i15 || i19 + i15 + i14 > this.f21588m) {
                return false;
            }
            if (i15 > 0) {
                if (i17 > i15) {
                    byte[] bArr = this.f21582g;
                    System.arraycopy(bArr, i15, bArr, 0, i17 - i15);
                }
                this.f21587l += i15;
                this.f21583h -= i15;
                this.f21585j = 0;
            }
            InputStream inputStream = this.f21581f;
            byte[] bArr2 = this.f21582g;
            int i24 = this.f21583h;
            int i25 = inputStream.read(bArr2, i24, Math.min(bArr2.length - i24, (this.f21569c - this.f21587l) - i24));
            if (i25 == 0 || i25 < -1 || i25 > this.f21582g.length) {
                throw new IllegalStateException(this.f21581f.getClass() + "#read(byte[]) returned invalid result: " + i25 + "\nThe InputStream implementation is buggy.");
            }
            if (i25 <= 0) {
                return false;
            }
            this.f21583h += i25;
            m17401P();
            if (this.f21583h >= i14) {
                return true;
            }
            return m17419X(i14);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: a */
        public void mo17369a(int i14) throws InvalidProtocolBufferException {
            if (this.f21586k != i14) {
                throw InvalidProtocolBufferException.m17055a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: d */
        public int mo17370d() {
            return this.f21587l + this.f21585j;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: e */
        public boolean mo17371e() throws IOException {
            return this.f21585j == this.f21583h && !m17419X(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: k */
        public void mo17372k(int i14) {
            this.f21588m = i14;
            m17401P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: l */
        public int mo17373l(int i14) throws InvalidProtocolBufferException {
            if (i14 < 0) {
                throw InvalidProtocolBufferException.m17060f();
            }
            int i15 = i14 + this.f21587l + this.f21585j;
            int i16 = this.f21588m;
            if (i15 > i16) {
                throw InvalidProtocolBufferException.m17064l();
            }
            this.f21588m = i15;
            m17401P();
            return i16;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: m */
        public boolean mo17374m() throws IOException {
            return m17413N() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: n */
        public AbstractC3886h mo17375n() throws IOException {
            int iM17412M = m17412M();
            int i14 = this.f21583h;
            int i15 = this.f21585j;
            if (iM17412M > i14 - i15 || iM17412M <= 0) {
                return iM17412M == 0 ? AbstractC3886h.f21531e : m17405F(iM17412M);
            }
            AbstractC3886h abstractC3886hM17297n = AbstractC3886h.m17297n(this.f21582g, i15, iM17412M);
            this.f21585j += iM17412M;
            return abstractC3886hM17297n;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: o */
        public double mo17376o() throws IOException {
            return Double.longBitsToDouble(m17411L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: p */
        public int mo17377p() throws IOException {
            return m17412M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: q */
        public int mo17378q() throws IOException {
            return m17410K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: r */
        public long mo17379r() throws IOException {
            return m17411L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: s */
        public float mo17380s() throws IOException {
            return Float.intBitsToFloat(m17410K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: t */
        public int mo17381t() throws IOException {
            return m17412M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: u */
        public long mo17382u() throws IOException {
            return m17413N();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: v */
        public int mo17383v() throws IOException {
            return m17410K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: w */
        public long mo17384w() throws IOException {
            return m17411L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: x */
        public int mo17385x() throws IOException {
            return AbstractC3889i.m17357b(m17412M());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: y */
        public long mo17386y() throws IOException {
            return AbstractC3889i.m17358c(m17413N());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3889i
        /* renamed from: z */
        public String mo17387z() throws IOException {
            int iM17412M = m17412M();
            if (iM17412M > 0) {
                int i14 = this.f21583h;
                int i15 = this.f21585j;
                if (iM17412M <= i14 - i15) {
                    String str = new String(this.f21582g, i15, iM17412M, C3933z.f21827a);
                    this.f21585j += iM17412M;
                    return str;
                }
            }
            if (iM17412M == 0) {
                return "";
            }
            if (iM17412M > this.f21583h) {
                return new String(m17407H(iM17412M, false), C3933z.f21827a);
            }
            m17415Q(iM17412M);
            String str2 = new String(this.f21582g, this.f21585j, iM17412M, C3933z.f21827a);
            this.f21585j += iM17412M;
            return str2;
        }

        public c(InputStream inputStream, int i14) {
            super();
            this.f21588m = Integer.MAX_VALUE;
            C3933z.m17878b(inputStream, "input");
            this.f21581f = inputStream;
            this.f21582g = new byte[i14];
            this.f21583h = 0;
            this.f21585j = 0;
            this.f21587l = 0;
        }
    }

    /* renamed from: b */
    public static int m17357b(int i14) {
        return (-(i14 & 1)) ^ (i14 >>> 1);
    }

    /* renamed from: c */
    public static long m17358c(long j14) {
        return (-(j14 & 1)) ^ (j14 >>> 1);
    }

    /* renamed from: f */
    public static AbstractC3889i m17359f(InputStream inputStream) {
        return m17360g(inputStream, 4096);
    }

    /* renamed from: g */
    public static AbstractC3889i m17360g(InputStream inputStream, int i14) {
        if (i14 > 0) {
            return inputStream == null ? m17361h(C3933z.f21829c) : new c(inputStream, i14);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* renamed from: h */
    public static AbstractC3889i m17361h(byte[] bArr) {
        return m17362i(bArr, 0, bArr.length);
    }

    /* renamed from: i */
    public static AbstractC3889i m17362i(byte[] bArr, int i14, int i15) {
        return m17363j(bArr, i14, i15, false);
    }

    /* renamed from: j */
    public static AbstractC3889i m17363j(byte[] bArr, int i14, int i15, boolean z14) {
        b bVar = new b(bArr, i14, i15, z14);
        try {
            bVar.mo17373l(i15);
            return bVar;
        } catch (InvalidProtocolBufferException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: A */
    public abstract String mo17364A() throws IOException;

    /* renamed from: B */
    public abstract int mo17365B() throws IOException;

    /* renamed from: C */
    public abstract int mo17366C() throws IOException;

    /* renamed from: D */
    public abstract long mo17367D() throws IOException;

    /* renamed from: E */
    public abstract boolean mo17368E(int i14) throws IOException;

    /* renamed from: a */
    public abstract void mo17369a(int i14) throws InvalidProtocolBufferException;

    /* renamed from: d */
    public abstract int mo17370d();

    /* renamed from: e */
    public abstract boolean mo17371e() throws IOException;

    /* renamed from: k */
    public abstract void mo17372k(int i14);

    /* renamed from: l */
    public abstract int mo17373l(int i14) throws InvalidProtocolBufferException;

    /* renamed from: m */
    public abstract boolean mo17374m() throws IOException;

    /* renamed from: n */
    public abstract AbstractC3886h mo17375n() throws IOException;

    /* renamed from: o */
    public abstract double mo17376o() throws IOException;

    /* renamed from: p */
    public abstract int mo17377p() throws IOException;

    /* renamed from: q */
    public abstract int mo17378q() throws IOException;

    /* renamed from: r */
    public abstract long mo17379r() throws IOException;

    /* renamed from: s */
    public abstract float mo17380s() throws IOException;

    /* renamed from: t */
    public abstract int mo17381t() throws IOException;

    /* renamed from: u */
    public abstract long mo17382u() throws IOException;

    /* renamed from: v */
    public abstract int mo17383v() throws IOException;

    /* renamed from: w */
    public abstract long mo17384w() throws IOException;

    /* renamed from: x */
    public abstract int mo17385x() throws IOException;

    /* renamed from: y */
    public abstract long mo17386y() throws IOException;

    /* renamed from: z */
    public abstract String mo17387z() throws IOException;

    public AbstractC3889i() {
        this.f21568b = 100;
        this.f21569c = Integer.MAX_VALUE;
        this.f21571e = false;
    }
}
