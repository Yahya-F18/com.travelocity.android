package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19245j0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* compiled from: BinaryReader.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.f */
/* loaded from: classes10.dex */
public abstract class AbstractC19232f implements InterfaceC19231e1 {

    /* compiled from: BinaryReader.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.f$b */
    public static final class b extends AbstractC19232f {

        /* renamed from: a */
        public final boolean f63487a;

        /* renamed from: b */
        public final byte[] f63488b;

        /* renamed from: c */
        public int f63489c;

        /* renamed from: d */
        public final int f63490d;

        /* renamed from: e */
        public int f63491e;

        /* renamed from: f */
        public int f63492f;

        /* renamed from: g */
        public int f63493g;

        public b(ByteBuffer byteBuffer, boolean z14) {
            super();
            this.f63487a = z14;
            this.f63488b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f63489c = iArrayOffset;
            this.f63490d = iArrayOffset;
            this.f63491e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: A */
        public int mo52508A() throws IOException {
            m52565f0(0);
            return m52560a0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: B */
        public void mo52509B(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19239h0)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 1) {
                    do {
                        list.add(Long.valueOf(mo52542t()));
                        if (m52550Q()) {
                            return;
                        } else {
                            i14 = this.f63489c;
                        }
                    } while (m52560a0() == this.f63492f);
                    this.f63489c = i14;
                    return;
                }
                if (iM53060b != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a0 = m52560a0();
                m52571l0(iM52560a0);
                int i16 = this.f63489c + iM52560a0;
                while (this.f63489c < i16) {
                    list.add(Long.valueOf(m52556W()));
                }
                return;
            }
            C19239h0 c19239h0 = (C19239h0) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 1) {
                do {
                    c19239h0.m52608l(mo52542t());
                    if (m52550Q()) {
                        return;
                    } else {
                        i15 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i15;
                return;
            }
            if (iM53060b2 != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iM52560a02 = m52560a0();
            m52571l0(iM52560a02);
            int i17 = this.f63489c + iM52560a02;
            while (this.f63489c < i17) {
                c19239h0.m52608l(m52556W());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: C */
        public void mo52510C(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19286z)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b != 0) {
                    if (iM53060b != 2) {
                        throw InvalidProtocolBufferException.m52395d();
                    }
                    int iM52560a0 = this.f63489c + m52560a0();
                    while (this.f63489c < iM52560a0) {
                        list.add(Integer.valueOf(m52560a0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(mo52525c()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19286z c19286z = (C19286z) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 != 0) {
                if (iM53060b2 != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a02 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a02) {
                    c19286z.m53231C0(m52560a0());
                }
                return;
            }
            do {
                c19286z.m53231C0(mo52525c());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: D */
        public int mo52511D() throws IOException {
            m52565f0(5);
            return m52553T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: E */
        public long mo52512E() throws IOException {
            m52565f0(0);
            return AbstractC19244j.m52741c(m52561b0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: F */
        public String mo52513F() throws IOException {
            return m52558Y(false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: G */
        public int mo52514G() throws IOException {
            m52565f0(5);
            return m52553T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: H */
        public String mo52515H() throws IOException {
            return m52558Y(true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: I */
        public <T> T mo52516I(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
            m52565f0(3);
            return (T) m52552S(interfaceC19234f1, c19262p);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: J */
        public <T> T mo52517J(Class<T> cls, C19262p c19262p) throws IOException {
            m52565f0(3);
            return (T) m52552S(C19222b1.m52431a().m52434d(cls), c19262p);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: K */
        public <K, V> void mo52518K(Map<K, V> map, C19245j0.a<K, V> aVar, C19262p c19262p) throws IOException {
            m52565f0(2);
            int iM52560a0 = m52560a0();
            m52563d0(iM52560a0);
            int i14 = this.f63491e;
            this.f63491e = this.f63489c + iM52560a0;
            try {
                throw null;
            } catch (Throwable th4) {
                this.f63491e = i14;
                throw th4;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: L */
        public <T> void mo52519L(List<T> list, InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
            int i14;
            if (C19270r1.m53060b(this.f63492f) != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int i15 = this.f63492f;
            do {
                list.add(m52557X(interfaceC19234f1, c19262p));
                if (m52550Q()) {
                    return;
                } else {
                    i14 = this.f63489c;
                }
            } while (m52560a0() == i15);
            this.f63489c = i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: M */
        public <T> T mo52520M(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
            m52565f0(2);
            return (T) m52557X(interfaceC19234f1, c19262p);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: N */
        public <T> T mo52521N(Class<T> cls, C19262p c19262p) throws IOException {
            m52565f0(2);
            return (T) m52557X(C19222b1.m52431a().m52434d(cls), c19262p);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: O */
        public <T> void mo52522O(List<T> list, InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
            int i14;
            if (C19270r1.m53060b(this.f63492f) != 3) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int i15 = this.f63492f;
            do {
                list.add(m52552S(interfaceC19234f1, c19262p));
                if (m52550Q()) {
                    return;
                } else {
                    i14 = this.f63489c;
                }
            } while (m52560a0() == i15);
            this.f63489c = i14;
        }

        /* renamed from: Q */
        public final boolean m52550Q() {
            return this.f63489c == this.f63491e;
        }

        /* renamed from: R */
        public final byte m52551R() throws IOException {
            int i14 = this.f63489c;
            if (i14 == this.f63491e) {
                throw InvalidProtocolBufferException.m52400j();
            }
            byte[] bArr = this.f63488b;
            this.f63489c = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: S */
        public final <T> T m52552S(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
            int i14 = this.f63493g;
            this.f63493g = C19270r1.m53061c(C19270r1.m53059a(this.f63492f), 4);
            try {
                T tMo52577f = interfaceC19234f1.mo52577f();
                interfaceC19234f1.mo52580i(tMo52577f, this, c19262p);
                interfaceC19234f1.mo52575d(tMo52577f);
                if (this.f63492f == this.f63493g) {
                    return tMo52577f;
                }
                throw InvalidProtocolBufferException.m52398g();
            } finally {
                this.f63493g = i14;
            }
        }

        /* renamed from: T */
        public final int m52553T() throws IOException {
            m52563d0(4);
            return m52554U();
        }

        /* renamed from: U */
        public final int m52554U() {
            int i14 = this.f63489c;
            byte[] bArr = this.f63488b;
            this.f63489c = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: V */
        public final long m52555V() throws IOException {
            m52563d0(8);
            return m52556W();
        }

        /* renamed from: W */
        public final long m52556W() {
            int i14 = this.f63489c;
            byte[] bArr = this.f63488b;
            this.f63489c = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: X */
        public final <T> T m52557X(InterfaceC19234f1<T> interfaceC19234f1, C19262p c19262p) throws IOException {
            int iM52560a0 = m52560a0();
            m52563d0(iM52560a0);
            int i14 = this.f63491e;
            int i15 = this.f63489c + iM52560a0;
            this.f63491e = i15;
            try {
                T tMo52577f = interfaceC19234f1.mo52577f();
                interfaceC19234f1.mo52580i(tMo52577f, this, c19262p);
                interfaceC19234f1.mo52575d(tMo52577f);
                if (this.f63489c == i15) {
                    return tMo52577f;
                }
                throw InvalidProtocolBufferException.m52398g();
            } finally {
                this.f63491e = i14;
            }
        }

        /* renamed from: Y */
        public String m52558Y(boolean z14) throws IOException {
            m52565f0(2);
            int iM52560a0 = m52560a0();
            if (iM52560a0 == 0) {
                return "";
            }
            m52563d0(iM52560a0);
            if (z14) {
                byte[] bArr = this.f63488b;
                int i14 = this.f63489c;
                if (!C19267q1.m53030n(bArr, i14, i14 + iM52560a0)) {
                    throw InvalidProtocolBufferException.m52394c();
                }
            }
            String str = new String(this.f63488b, this.f63489c, iM52560a0, C19218a0.f63435a);
            this.f63489c += iM52560a0;
            return str;
        }

        /* renamed from: Z */
        public void m52559Z(List<String> list, boolean z14) throws IOException {
            int i14;
            int i15;
            if (C19270r1.m53060b(this.f63492f) != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            if (!(list instanceof InterfaceC19233f0) || z14) {
                do {
                    list.add(m52558Y(z14));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            InterfaceC19233f0 interfaceC19233f0 = (InterfaceC19233f0) list;
            do {
                interfaceC19233f0.mo52499I(mo52529g());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: a */
        public void mo52523a(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19239h0)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b != 0) {
                    if (iM53060b != 2) {
                        throw InvalidProtocolBufferException.m52395d();
                    }
                    int iM52560a0 = this.f63489c + m52560a0();
                    while (this.f63489c < iM52560a0) {
                        list.add(Long.valueOf(AbstractC19244j.m52741c(m52561b0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(mo52512E()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19239h0 c19239h0 = (C19239h0) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 != 0) {
                if (iM53060b2 != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a02 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a02) {
                    c19239h0.m52608l(AbstractC19244j.m52741c(m52561b0()));
                }
                return;
            }
            do {
                c19239h0.m52608l(mo52512E());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        /* renamed from: a0 */
        public final int m52560a0() throws IOException {
            int i14;
            int i15 = this.f63489c;
            int i16 = this.f63491e;
            if (i16 == i15) {
                throw InvalidProtocolBufferException.m52400j();
            }
            byte[] bArr = this.f63488b;
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 >= 0) {
                this.f63489c = i17;
                return b14;
            }
            if (i16 - i17 < 9) {
                return (int) m52562c0();
            }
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
                                            if (bArr[i24] < 0) {
                                                throw InvalidProtocolBufferException.m52396e();
                                            }
                                            i18 = i29;
                                            i14 = i28;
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
            this.f63489c = i18;
            return i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: b */
        public long mo52524b() throws IOException {
            m52565f0(1);
            return m52555V();
        }

        /* renamed from: b0 */
        public long m52561b0() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f63489c;
            int i15 = this.f63491e;
            if (i15 == i14) {
                throw InvalidProtocolBufferException.m52400j();
            }
            byte[] bArr = this.f63488b;
            int i16 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 >= 0) {
                this.f63489c = i16;
                return b14;
            }
            if (i15 - i16 < 9) {
                return m52562c0();
            }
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
                                            if (bArr[i17] < 0) {
                                                throw InvalidProtocolBufferException.m52396e();
                                            }
                                            i17 = i28;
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
            this.f63489c = i17;
            return j14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: c */
        public int mo52525c() throws IOException {
            m52565f0(0);
            return m52560a0();
        }

        /* renamed from: c0 */
        public final long m52562c0() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m52551R() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m52396e();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: d */
        public int mo52526d() throws IOException {
            m52565f0(0);
            return m52560a0();
        }

        /* renamed from: d0 */
        public final void m52563d0(int i14) throws IOException {
            if (i14 < 0 || i14 > this.f63491e - this.f63489c) {
                throw InvalidProtocolBufferException.m52400j();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: e */
        public int mo52527e() throws IOException {
            m52565f0(0);
            return AbstractC19244j.m52740b(m52560a0());
        }

        /* renamed from: e0 */
        public final void m52564e0(int i14) throws IOException {
            if (this.f63489c != i14) {
                throw InvalidProtocolBufferException.m52400j();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: f */
        public void mo52528f(List<Boolean> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19235g)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b != 0) {
                    if (iM53060b != 2) {
                        throw InvalidProtocolBufferException.m52395d();
                    }
                    int iM52560a0 = this.f63489c + m52560a0();
                    while (this.f63489c < iM52560a0) {
                        list.add(Boolean.valueOf(m52560a0() != 0));
                    }
                    m52564e0(iM52560a0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(mo52544v()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19235g c19235g = (C19235g) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 != 0) {
                if (iM53060b2 != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a02 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a02) {
                    c19235g.m52585l(m52560a0() != 0);
                }
                m52564e0(iM52560a02);
                return;
            }
            do {
                c19235g.m52585l(mo52544v());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        /* renamed from: f0 */
        public final void m52565f0(int i14) throws IOException {
            if (C19270r1.m53060b(this.f63492f) != i14) {
                throw InvalidProtocolBufferException.m52395d();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: g */
        public AbstractC19241i mo52529g() throws IOException {
            m52565f0(2);
            int iM52560a0 = m52560a0();
            if (iM52560a0 == 0) {
                return AbstractC19241i.f63507e;
            }
            m52563d0(iM52560a0);
            AbstractC19241i abstractC19241iM52674J = this.f63487a ? AbstractC19241i.m52674J(this.f63488b, this.f63489c, iM52560a0) : AbstractC19241i.m52679n(this.f63488b, this.f63489c, iM52560a0);
            this.f63489c += iM52560a0;
            return abstractC19241iM52674J;
        }

        /* renamed from: g0 */
        public final void m52566g0(int i14) throws IOException {
            m52563d0(i14);
            this.f63489c += i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        public int getTag() {
            return this.f63492f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: h */
        public void mo52530h(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19286z)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b != 0) {
                    if (iM53060b != 2) {
                        throw InvalidProtocolBufferException.m52395d();
                    }
                    int iM52560a0 = this.f63489c + m52560a0();
                    while (this.f63489c < iM52560a0) {
                        list.add(Integer.valueOf(AbstractC19244j.m52740b(m52560a0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(mo52527e()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19286z c19286z = (C19286z) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 != 0) {
                if (iM53060b2 != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a02 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a02) {
                    c19286z.m53231C0(AbstractC19244j.m52740b(m52560a0()));
                }
                return;
            }
            do {
                c19286z.m53231C0(mo52527e());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        /* renamed from: h0 */
        public final void m52567h0() throws IOException {
            int i14 = this.f63493g;
            this.f63493g = C19270r1.m53061c(C19270r1.m53059a(this.f63492f), 4);
            while (mo52535m() != Integer.MAX_VALUE && mo52538p()) {
            }
            if (this.f63492f != this.f63493g) {
                throw InvalidProtocolBufferException.m52398g();
            }
            this.f63493g = i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: i */
        public long mo52531i() throws IOException {
            m52565f0(0);
            return m52561b0();
        }

        /* renamed from: i0 */
        public final void m52568i0() throws IOException {
            int i14 = this.f63491e;
            int i15 = this.f63489c;
            if (i14 - i15 >= 10) {
                byte[] bArr = this.f63488b;
                int i16 = 0;
                while (i16 < 10) {
                    int i17 = i15 + 1;
                    if (bArr[i15] >= 0) {
                        this.f63489c = i17;
                        return;
                    } else {
                        i16++;
                        i15 = i17;
                    }
                }
            }
            m52569j0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: j */
        public void mo52532j(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19239h0)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 1) {
                    do {
                        list.add(Long.valueOf(mo52524b()));
                        if (m52550Q()) {
                            return;
                        } else {
                            i14 = this.f63489c;
                        }
                    } while (m52560a0() == this.f63492f);
                    this.f63489c = i14;
                    return;
                }
                if (iM53060b != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a0 = m52560a0();
                m52571l0(iM52560a0);
                int i16 = this.f63489c + iM52560a0;
                while (this.f63489c < i16) {
                    list.add(Long.valueOf(m52556W()));
                }
                return;
            }
            C19239h0 c19239h0 = (C19239h0) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 1) {
                do {
                    c19239h0.m52608l(mo52524b());
                    if (m52550Q()) {
                        return;
                    } else {
                        i15 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i15;
                return;
            }
            if (iM53060b2 != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iM52560a02 = m52560a0();
            m52571l0(iM52560a02);
            int i17 = this.f63489c + iM52560a02;
            while (this.f63489c < i17) {
                c19239h0.m52608l(m52556W());
            }
        }

        /* renamed from: j0 */
        public final void m52569j0() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m52551R() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m52396e();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: k */
        public void mo52533k(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19286z)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 0) {
                    do {
                        list.add(Integer.valueOf(mo52508A()));
                        if (m52550Q()) {
                            return;
                        } else {
                            i14 = this.f63489c;
                        }
                    } while (m52560a0() == this.f63492f);
                    this.f63489c = i14;
                    return;
                }
                if (iM53060b != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a0 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a0) {
                    list.add(Integer.valueOf(m52560a0()));
                }
                m52564e0(iM52560a0);
                return;
            }
            C19286z c19286z = (C19286z) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 0) {
                do {
                    c19286z.m53231C0(mo52508A());
                    if (m52550Q()) {
                        return;
                    } else {
                        i15 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i15;
                return;
            }
            if (iM53060b2 != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iM52560a02 = this.f63489c + m52560a0();
            while (this.f63489c < iM52560a02) {
                c19286z.m53231C0(m52560a0());
            }
            m52564e0(iM52560a02);
        }

        /* renamed from: k0 */
        public final void m52570k0(int i14) throws IOException {
            m52563d0(i14);
            if ((i14 & 3) != 0) {
                throw InvalidProtocolBufferException.m52398g();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: l */
        public void mo52534l(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19286z)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 2) {
                    int iM52560a0 = m52560a0();
                    m52570k0(iM52560a0);
                    int i16 = this.f63489c + iM52560a0;
                    while (this.f63489c < i16) {
                        list.add(Integer.valueOf(m52554U()));
                    }
                    return;
                }
                if (iM53060b != 5) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                do {
                    list.add(Integer.valueOf(mo52511D()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19286z c19286z = (C19286z) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 2) {
                int iM52560a02 = m52560a0();
                m52570k0(iM52560a02);
                int i17 = this.f63489c + iM52560a02;
                while (this.f63489c < i17) {
                    c19286z.m53231C0(m52554U());
                }
                return;
            }
            if (iM53060b2 != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                c19286z.m53231C0(mo52511D());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        /* renamed from: l0 */
        public final void m52571l0(int i14) throws IOException {
            m52563d0(i14);
            if ((i14 & 7) != 0) {
                throw InvalidProtocolBufferException.m52398g();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: m */
        public int mo52535m() throws IOException {
            if (m52550Q()) {
                return Integer.MAX_VALUE;
            }
            int iM52560a0 = m52560a0();
            this.f63492f = iM52560a0;
            if (iM52560a0 == this.f63493g) {
                return Integer.MAX_VALUE;
            }
            return C19270r1.m53059a(iM52560a0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: n */
        public void mo52536n(List<String> list) throws IOException {
            m52559Z(list, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: o */
        public void mo52537o(List<Float> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19280w)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 2) {
                    int iM52560a0 = m52560a0();
                    m52570k0(iM52560a0);
                    int i16 = this.f63489c + iM52560a0;
                    while (this.f63489c < i16) {
                        list.add(Float.valueOf(Float.intBitsToFloat(m52554U())));
                    }
                    return;
                }
                if (iM53060b != 5) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19280w c19280w = (C19280w) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 2) {
                int iM52560a02 = m52560a0();
                m52570k0(iM52560a02);
                int i17 = this.f63489c + iM52560a02;
                while (this.f63489c < i17) {
                    c19280w.m53177k(Float.intBitsToFloat(m52554U()));
                }
                return;
            }
            if (iM53060b2 != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                c19280w.m53177k(readFloat());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: p */
        public boolean mo52538p() throws IOException {
            int i14;
            if (m52550Q() || (i14 = this.f63492f) == this.f63493g) {
                return false;
            }
            int iM53060b = C19270r1.m53060b(i14);
            if (iM53060b == 0) {
                m52568i0();
                return true;
            }
            if (iM53060b == 1) {
                m52566g0(8);
                return true;
            }
            if (iM53060b == 2) {
                m52566g0(m52560a0());
                return true;
            }
            if (iM53060b == 3) {
                m52567h0();
                return true;
            }
            if (iM53060b != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            m52566g0(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: q */
        public void mo52539q(List<AbstractC19241i> list) throws IOException {
            int i14;
            if (C19270r1.m53060b(this.f63492f) != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                list.add(mo52529g());
                if (m52550Q()) {
                    return;
                } else {
                    i14 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: r */
        public void mo52540r(List<Double> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19253m)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (m52550Q()) {
                            return;
                        } else {
                            i14 = this.f63489c;
                        }
                    } while (m52560a0() == this.f63492f);
                    this.f63489c = i14;
                    return;
                }
                if (iM53060b != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a0 = m52560a0();
                m52571l0(iM52560a0);
                int i16 = this.f63489c + iM52560a0;
                while (this.f63489c < i16) {
                    list.add(Double.valueOf(Double.longBitsToDouble(m52556W())));
                }
                return;
            }
            C19253m c19253m = (C19253m) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 1) {
                do {
                    c19253m.m52887k(readDouble());
                    if (m52550Q()) {
                        return;
                    } else {
                        i15 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i15;
                return;
            }
            if (iM53060b2 != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iM52560a02 = m52560a0();
            m52571l0(iM52560a02);
            int i17 = this.f63489c + iM52560a02;
            while (this.f63489c < i17) {
                c19253m.m52887k(Double.longBitsToDouble(m52556W()));
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        public double readDouble() throws IOException {
            m52565f0(1);
            return Double.longBitsToDouble(m52555V());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        public float readFloat() throws IOException {
            m52565f0(5);
            return Float.intBitsToFloat(m52553T());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: s */
        public long mo52541s() throws IOException {
            m52565f0(0);
            return m52561b0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: t */
        public long mo52542t() throws IOException {
            m52565f0(1);
            return m52555V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: u */
        public void mo52543u(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19286z)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 2) {
                    int iM52560a0 = m52560a0();
                    m52570k0(iM52560a0);
                    int i16 = this.f63489c + iM52560a0;
                    while (this.f63489c < i16) {
                        list.add(Integer.valueOf(m52554U()));
                    }
                    return;
                }
                if (iM53060b != 5) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                do {
                    list.add(Integer.valueOf(mo52514G()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19286z c19286z = (C19286z) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 2) {
                int iM52560a02 = m52560a0();
                m52570k0(iM52560a02);
                int i17 = this.f63489c + iM52560a02;
                while (this.f63489c < i17) {
                    c19286z.m53231C0(m52554U());
                }
                return;
            }
            if (iM53060b2 != 5) {
                throw InvalidProtocolBufferException.m52395d();
            }
            do {
                c19286z.m53231C0(mo52514G());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: v */
        public boolean mo52544v() throws IOException {
            m52565f0(0);
            return m52560a0() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: w */
        public void mo52545w(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19239h0)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 0) {
                    do {
                        list.add(Long.valueOf(mo52531i()));
                        if (m52550Q()) {
                            return;
                        } else {
                            i14 = this.f63489c;
                        }
                    } while (m52560a0() == this.f63492f);
                    this.f63489c = i14;
                    return;
                }
                if (iM53060b != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a0 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a0) {
                    list.add(Long.valueOf(m52561b0()));
                }
                m52564e0(iM52560a0);
                return;
            }
            C19239h0 c19239h0 = (C19239h0) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 0) {
                do {
                    c19239h0.m52608l(mo52531i());
                    if (m52550Q()) {
                        return;
                    } else {
                        i15 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i15;
                return;
            }
            if (iM53060b2 != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iM52560a02 = this.f63489c + m52560a0();
            while (this.f63489c < iM52560a02) {
                c19239h0.m52608l(m52561b0());
            }
            m52564e0(iM52560a02);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: x */
        public void mo52546x(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19239h0)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b == 0) {
                    do {
                        list.add(Long.valueOf(mo52541s()));
                        if (m52550Q()) {
                            return;
                        } else {
                            i14 = this.f63489c;
                        }
                    } while (m52560a0() == this.f63492f);
                    this.f63489c = i14;
                    return;
                }
                if (iM53060b != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a0 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a0) {
                    list.add(Long.valueOf(m52561b0()));
                }
                m52564e0(iM52560a0);
                return;
            }
            C19239h0 c19239h0 = (C19239h0) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 == 0) {
                do {
                    c19239h0.m52608l(mo52541s());
                    if (m52550Q()) {
                        return;
                    } else {
                        i15 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i15;
                return;
            }
            if (iM53060b2 != 2) {
                throw InvalidProtocolBufferException.m52395d();
            }
            int iM52560a02 = this.f63489c + m52560a0();
            while (this.f63489c < iM52560a02) {
                c19239h0.m52608l(m52561b0());
            }
            m52564e0(iM52560a02);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: y */
        public void mo52547y(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C19286z)) {
                int iM53060b = C19270r1.m53060b(this.f63492f);
                if (iM53060b != 0) {
                    if (iM53060b != 2) {
                        throw InvalidProtocolBufferException.m52395d();
                    }
                    int iM52560a0 = this.f63489c + m52560a0();
                    while (this.f63489c < iM52560a0) {
                        list.add(Integer.valueOf(m52560a0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(mo52526d()));
                    if (m52550Q()) {
                        return;
                    } else {
                        i14 = this.f63489c;
                    }
                } while (m52560a0() == this.f63492f);
                this.f63489c = i14;
                return;
            }
            C19286z c19286z = (C19286z) list;
            int iM53060b2 = C19270r1.m53060b(this.f63492f);
            if (iM53060b2 != 0) {
                if (iM53060b2 != 2) {
                    throw InvalidProtocolBufferException.m52395d();
                }
                int iM52560a02 = this.f63489c + m52560a0();
                while (this.f63489c < iM52560a02) {
                    c19286z.m53231C0(m52560a0());
                }
                return;
            }
            do {
                c19286z.m53231C0(mo52526d());
                if (m52550Q()) {
                    return;
                } else {
                    i15 = this.f63489c;
                }
            } while (m52560a0() == this.f63492f);
            this.f63489c = i15;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1
        /* renamed from: z */
        public void mo52548z(List<String> list) throws IOException {
            m52559Z(list, true);
        }
    }

    /* renamed from: P */
    public static AbstractC19232f m52549P(ByteBuffer byteBuffer, boolean z14) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z14);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    public AbstractC19232f() {
    }
}
