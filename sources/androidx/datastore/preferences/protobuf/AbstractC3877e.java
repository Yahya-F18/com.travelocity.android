package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3890i0;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* compiled from: BinaryReader.java */
/* renamed from: androidx.datastore.preferences.protobuf.e */
/* loaded from: classes.dex */
public abstract class AbstractC3877e implements InterfaceC3876d1 {

    /* compiled from: BinaryReader.java */
    /* renamed from: androidx.datastore.preferences.protobuf.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21510a;

        static {
            int[] iArr = new int[C3915q1.b.values().length];
            f21510a = iArr;
            try {
                iArr[C3915q1.b.f21674m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21510a[C3915q1.b.f21678q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21510a[C3915q1.b.f21667f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21510a[C3915q1.b.f21680s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21510a[C3915q1.b.f21673l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21510a[C3915q1.b.f21672k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21510a[C3915q1.b.f21668g.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21510a[C3915q1.b.f21671j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21510a[C3915q1.b.f21669h.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21510a[C3915q1.b.f21677p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21510a[C3915q1.b.f21681t.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21510a[C3915q1.b.f21682u.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21510a[C3915q1.b.f21683v.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21510a[C3915q1.b.f21684w.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21510a[C3915q1.b.f21675n.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21510a[C3915q1.b.f21679r.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21510a[C3915q1.b.f21670i.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: BinaryReader.java */
    /* renamed from: androidx.datastore.preferences.protobuf.e$b */
    public static final class b extends AbstractC3877e {

        /* renamed from: a */
        public final boolean f21511a;

        /* renamed from: b */
        public final byte[] f21512b;

        /* renamed from: c */
        public int f21513c;

        /* renamed from: d */
        public final int f21514d;

        /* renamed from: e */
        public int f21515e;

        /* renamed from: f */
        public int f21516f;

        /* renamed from: g */
        public int f21517g;

        public b(ByteBuffer byteBuffer, boolean z14) {
            super(null);
            this.f21511a = z14;
            this.f21512b = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
            this.f21513c = iArrayOffset;
            this.f21514d = iArrayOffset;
            this.f21515e = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: A */
        public int mo17126A() throws IOException {
            m17184g0(0);
            return m17179b0();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: B */
        public void mo17127B(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3884g0)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 1) {
                    do {
                        list.add(Long.valueOf(mo17160t()));
                        if (m17168Q()) {
                            return;
                        } else {
                            i14 = this.f21513c;
                        }
                    } while (m17179b0() == this.f21516f);
                    this.f21513c = i14;
                    return;
                }
                if (iM17705b != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b0 = m17179b0();
                m17190m0(iM17179b0);
                int i16 = this.f21513c + iM17179b0;
                while (this.f21513c < i16) {
                    list.add(Long.valueOf(m17175X()));
                }
                return;
            }
            C3884g0 c3884g0 = (C3884g0) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 1) {
                do {
                    c3884g0.m17226l(mo17160t());
                    if (m17168Q()) {
                        return;
                    } else {
                        i15 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i15;
                return;
            }
            if (iM17705b2 != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iM17179b02 = m17179b0();
            m17190m0(iM17179b02);
            int i17 = this.f21513c + iM17179b02;
            while (this.f21513c < i17) {
                c3884g0.m17226l(m17175X());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: C */
        public void mo17128C(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3931y)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b != 0) {
                    if (iM17705b != 2) {
                        throw InvalidProtocolBufferException.m17058d();
                    }
                    int iM17179b0 = this.f21513c + m17179b0();
                    while (this.f21513c < iM17179b0) {
                        list.add(Integer.valueOf(m17179b0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(mo17143c()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3931y c3931y = (C3931y) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 != 0) {
                if (iM17705b2 != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b02 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b02) {
                    c3931y.m17868C0(m17179b0());
                }
                return;
            }
            do {
                c3931y.m17868C0(mo17143c());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: D */
        public int mo17129D() throws IOException {
            m17184g0(5);
            return m17172U();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: E */
        public long mo17130E() throws IOException {
            m17184g0(0);
            return AbstractC3889i.m17358c(m17180c0());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: F */
        public String mo17131F() throws IOException {
            return m17177Z(false);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: G */
        public int mo17132G() throws IOException {
            m17184g0(5);
            return m17172U();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: H */
        public String mo17133H() throws IOException {
            return m17177Z(true);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: I */
        public <T> T mo17134I(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
            m17184g0(3);
            return (T) m17171T(interfaceC3879e1, c3907o);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: J */
        public <T> T mo17135J(Class<T> cls, C3907o c3907o) throws IOException {
            m17184g0(2);
            return (T) m17176Y(C3867a1.m17081a().m17084d(cls), c3907o);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: K */
        public <T> T mo17136K(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
            m17184g0(2);
            return (T) m17176Y(interfaceC3879e1, c3907o);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: L */
        public <T> void mo17137L(List<T> list, InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
            int i14;
            if (C3915q1.m17705b(this.f21516f) != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int i15 = this.f21516f;
            do {
                list.add(m17176Y(interfaceC3879e1, c3907o));
                if (m17168Q()) {
                    return;
                } else {
                    i14 = this.f21513c;
                }
            } while (m17179b0() == i15);
            this.f21513c = i14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: M */
        public <T> T mo17138M(Class<T> cls, C3907o c3907o) throws IOException {
            m17184g0(3);
            return (T) m17171T(C3867a1.m17081a().m17084d(cls), c3907o);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: N */
        public <K, V> void mo17139N(Map<K, V> map, C3890i0.a<K, V> aVar, C3907o c3907o) throws IOException {
            m17184g0(2);
            int iM17179b0 = m17179b0();
            m17182e0(iM17179b0);
            int i14 = this.f21515e;
            this.f21515e = this.f21513c + iM17179b0;
            try {
                Object objM17170S = aVar.f21593b;
                Object objM17170S2 = aVar.f21595d;
                while (true) {
                    int iMo17153m = mo17153m();
                    if (iMo17153m == Integer.MAX_VALUE) {
                        map.put(objM17170S, objM17170S2);
                        return;
                    }
                    if (iMo17153m == 1) {
                        objM17170S = m17170S(aVar.f21592a, null, null);
                    } else if (iMo17153m != 2) {
                        try {
                            if (!mo17156p()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!mo17156p()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objM17170S2 = m17170S(aVar.f21594c, aVar.f21595d.getClass(), c3907o);
                    }
                }
            } finally {
                this.f21515e = i14;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: O */
        public <T> void mo17140O(List<T> list, InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
            int i14;
            if (C3915q1.m17705b(this.f21516f) != 3) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int i15 = this.f21516f;
            do {
                list.add(m17171T(interfaceC3879e1, c3907o));
                if (m17168Q()) {
                    return;
                } else {
                    i14 = this.f21513c;
                }
            } while (m17179b0() == i15);
            this.f21513c = i14;
        }

        /* renamed from: Q */
        public final boolean m17168Q() {
            return this.f21513c == this.f21515e;
        }

        /* renamed from: R */
        public final byte m17169R() throws IOException {
            int i14 = this.f21513c;
            if (i14 == this.f21515e) {
                throw InvalidProtocolBufferException.m17064l();
            }
            byte[] bArr = this.f21512b;
            this.f21513c = i14 + 1;
            return bArr[i14];
        }

        /* renamed from: S */
        public final Object m17170S(C3915q1.b bVar, Class<?> cls, C3907o c3907o) throws IOException {
            switch (a.f21510a[bVar.ordinal()]) {
                case 1:
                    return Boolean.valueOf(mo17162v());
                case 2:
                    return mo17147g();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(mo17144d());
                case 5:
                    return Integer.valueOf(mo17129D());
                case 6:
                    return Long.valueOf(mo17160t());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(mo17126A());
                case 9:
                    return Long.valueOf(mo17159s());
                case 10:
                    return mo17135J(cls, c3907o);
                case 11:
                    return Integer.valueOf(mo17132G());
                case 12:
                    return Long.valueOf(mo17142b());
                case 13:
                    return Integer.valueOf(mo17145e());
                case 14:
                    return Long.valueOf(mo17130E());
                case 15:
                    return mo17133H();
                case 16:
                    return Integer.valueOf(mo17143c());
                case 17:
                    return Long.valueOf(mo17149i());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        /* renamed from: T */
        public final <T> T m17171T(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
            int i14 = this.f21517g;
            this.f21517g = C3915q1.m17706c(C3915q1.m17704a(this.f21516f), 4);
            try {
                T tMo17196f = interfaceC3879e1.mo17196f();
                interfaceC3879e1.mo17199i(tMo17196f, this, c3907o);
                interfaceC3879e1.mo17194d(tMo17196f);
                if (this.f21516f == this.f21517g) {
                    return tMo17196f;
                }
                throw InvalidProtocolBufferException.m17061g();
            } finally {
                this.f21517g = i14;
            }
        }

        /* renamed from: U */
        public final int m17172U() throws IOException {
            m17182e0(4);
            return m17173V();
        }

        /* renamed from: V */
        public final int m17173V() {
            int i14 = this.f21513c;
            byte[] bArr = this.f21512b;
            this.f21513c = i14 + 4;
            return (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24);
        }

        /* renamed from: W */
        public final long m17174W() throws IOException {
            m17182e0(8);
            return m17175X();
        }

        /* renamed from: X */
        public final long m17175X() {
            int i14 = this.f21513c;
            byte[] bArr = this.f21512b;
            this.f21513c = i14 + 8;
            return ((bArr[i14 + 7] & 255) << 56) | (bArr[i14] & 255) | ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14 + 2] & 255) << 16) | ((bArr[i14 + 3] & 255) << 24) | ((bArr[i14 + 4] & 255) << 32) | ((bArr[i14 + 5] & 255) << 40) | ((bArr[i14 + 6] & 255) << 48);
        }

        /* renamed from: Y */
        public final <T> T m17176Y(InterfaceC3879e1<T> interfaceC3879e1, C3907o c3907o) throws IOException {
            int iM17179b0 = m17179b0();
            m17182e0(iM17179b0);
            int i14 = this.f21515e;
            int i15 = this.f21513c + iM17179b0;
            this.f21515e = i15;
            try {
                T tMo17196f = interfaceC3879e1.mo17196f();
                interfaceC3879e1.mo17199i(tMo17196f, this, c3907o);
                interfaceC3879e1.mo17194d(tMo17196f);
                if (this.f21513c == i15) {
                    return tMo17196f;
                }
                throw InvalidProtocolBufferException.m17061g();
            } finally {
                this.f21515e = i14;
            }
        }

        /* renamed from: Z */
        public String m17177Z(boolean z14) throws IOException {
            m17184g0(2);
            int iM17179b0 = m17179b0();
            if (iM17179b0 == 0) {
                return "";
            }
            m17182e0(iM17179b0);
            if (z14) {
                byte[] bArr = this.f21512b;
                int i14 = this.f21513c;
                if (!C3912p1.m17675n(bArr, i14, i14 + iM17179b0)) {
                    throw InvalidProtocolBufferException.m17057c();
                }
            }
            String str = new String(this.f21512b, this.f21513c, iM17179b0, C3933z.f21827a);
            this.f21513c += iM17179b0;
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: a */
        public void mo17141a(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3884g0)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b != 0) {
                    if (iM17705b != 2) {
                        throw InvalidProtocolBufferException.m17058d();
                    }
                    int iM17179b0 = this.f21513c + m17179b0();
                    while (this.f21513c < iM17179b0) {
                        list.add(Long.valueOf(AbstractC3889i.m17358c(m17180c0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(mo17130E()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3884g0 c3884g0 = (C3884g0) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 != 0) {
                if (iM17705b2 != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b02 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b02) {
                    c3884g0.m17226l(AbstractC3889i.m17358c(m17180c0()));
                }
                return;
            }
            do {
                c3884g0.m17226l(mo17130E());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        /* renamed from: a0 */
        public void m17178a0(List<String> list, boolean z14) throws IOException {
            int i14;
            int i15;
            if (C3915q1.m17705b(this.f21516f) != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            if (!(list instanceof InterfaceC3878e0) || z14) {
                do {
                    list.add(m17177Z(z14));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            InterfaceC3878e0 interfaceC3878e0 = (InterfaceC3878e0) list;
            do {
                interfaceC3878e0.mo17125x(mo17147g());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: b */
        public long mo17142b() throws IOException {
            m17184g0(1);
            return m17174W();
        }

        /* renamed from: b0 */
        public final int m17179b0() throws IOException {
            int i14;
            int i15 = this.f21513c;
            int i16 = this.f21515e;
            if (i16 == i15) {
                throw InvalidProtocolBufferException.m17064l();
            }
            byte[] bArr = this.f21512b;
            int i17 = i15 + 1;
            byte b14 = bArr[i15];
            if (b14 >= 0) {
                this.f21513c = i17;
                return b14;
            }
            if (i16 - i17 < 9) {
                return (int) m17181d0();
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
                                                throw InvalidProtocolBufferException.m17059e();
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
            this.f21513c = i18;
            return i14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: c */
        public int mo17143c() throws IOException {
            m17184g0(0);
            return m17179b0();
        }

        /* renamed from: c0 */
        public long m17180c0() throws IOException {
            long j14;
            long j15;
            long j16;
            int i14 = this.f21513c;
            int i15 = this.f21515e;
            if (i15 == i14) {
                throw InvalidProtocolBufferException.m17064l();
            }
            byte[] bArr = this.f21512b;
            int i16 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 >= 0) {
                this.f21513c = i16;
                return b14;
            }
            if (i15 - i16 < 9) {
                return m17181d0();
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
                                                throw InvalidProtocolBufferException.m17059e();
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
            this.f21513c = i17;
            return j14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: d */
        public int mo17144d() throws IOException {
            m17184g0(0);
            return m17179b0();
        }

        /* renamed from: d0 */
        public final long m17181d0() throws IOException {
            long j14 = 0;
            for (int i14 = 0; i14 < 64; i14 += 7) {
                j14 |= (r3 & Byte.MAX_VALUE) << i14;
                if ((m17169R() & 128) == 0) {
                    return j14;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: e */
        public int mo17145e() throws IOException {
            m17184g0(0);
            return AbstractC3889i.m17357b(m17179b0());
        }

        /* renamed from: e0 */
        public final void m17182e0(int i14) throws IOException {
            if (i14 < 0 || i14 > this.f21515e - this.f21513c) {
                throw InvalidProtocolBufferException.m17064l();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: f */
        public void mo17146f(List<Boolean> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3880f)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b != 0) {
                    if (iM17705b != 2) {
                        throw InvalidProtocolBufferException.m17058d();
                    }
                    int iM17179b0 = this.f21513c + m17179b0();
                    while (this.f21513c < iM17179b0) {
                        list.add(Boolean.valueOf(m17179b0() != 0));
                    }
                    m17183f0(iM17179b0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(mo17162v()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3880f c3880f = (C3880f) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 != 0) {
                if (iM17705b2 != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b02 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b02) {
                    c3880f.m17203l(m17179b0() != 0);
                }
                m17183f0(iM17179b02);
                return;
            }
            do {
                c3880f.m17203l(mo17162v());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        /* renamed from: f0 */
        public final void m17183f0(int i14) throws IOException {
            if (this.f21513c != i14) {
                throw InvalidProtocolBufferException.m17064l();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: g */
        public AbstractC3886h mo17147g() throws IOException {
            m17184g0(2);
            int iM17179b0 = m17179b0();
            if (iM17179b0 == 0) {
                return AbstractC3886h.f21531e;
            }
            m17182e0(iM17179b0);
            AbstractC3886h abstractC3886hM17292H = this.f21511a ? AbstractC3886h.m17292H(this.f21512b, this.f21513c, iM17179b0) : AbstractC3886h.m17297n(this.f21512b, this.f21513c, iM17179b0);
            this.f21513c += iM17179b0;
            return abstractC3886hM17292H;
        }

        /* renamed from: g0 */
        public final void m17184g0(int i14) throws IOException {
            if (C3915q1.m17705b(this.f21516f) != i14) {
                throw InvalidProtocolBufferException.m17058d();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        public int getTag() {
            return this.f21516f;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: h */
        public void mo17148h(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3931y)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b != 0) {
                    if (iM17705b != 2) {
                        throw InvalidProtocolBufferException.m17058d();
                    }
                    int iM17179b0 = this.f21513c + m17179b0();
                    while (this.f21513c < iM17179b0) {
                        list.add(Integer.valueOf(AbstractC3889i.m17357b(m17179b0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(mo17145e()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3931y c3931y = (C3931y) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 != 0) {
                if (iM17705b2 != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b02 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b02) {
                    c3931y.m17868C0(AbstractC3889i.m17357b(m17179b0()));
                }
                return;
            }
            do {
                c3931y.m17868C0(mo17145e());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        /* renamed from: h0 */
        public final void m17185h0(int i14) throws IOException {
            m17182e0(i14);
            this.f21513c += i14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: i */
        public long mo17149i() throws IOException {
            m17184g0(0);
            return m17180c0();
        }

        /* renamed from: i0 */
        public final void m17186i0() throws IOException {
            int i14 = this.f21517g;
            this.f21517g = C3915q1.m17706c(C3915q1.m17704a(this.f21516f), 4);
            while (mo17153m() != Integer.MAX_VALUE && mo17156p()) {
            }
            if (this.f21516f != this.f21517g) {
                throw InvalidProtocolBufferException.m17061g();
            }
            this.f21517g = i14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: j */
        public void mo17150j(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3884g0)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 1) {
                    do {
                        list.add(Long.valueOf(mo17142b()));
                        if (m17168Q()) {
                            return;
                        } else {
                            i14 = this.f21513c;
                        }
                    } while (m17179b0() == this.f21516f);
                    this.f21513c = i14;
                    return;
                }
                if (iM17705b != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b0 = m17179b0();
                m17190m0(iM17179b0);
                int i16 = this.f21513c + iM17179b0;
                while (this.f21513c < i16) {
                    list.add(Long.valueOf(m17175X()));
                }
                return;
            }
            C3884g0 c3884g0 = (C3884g0) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 1) {
                do {
                    c3884g0.m17226l(mo17142b());
                    if (m17168Q()) {
                        return;
                    } else {
                        i15 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i15;
                return;
            }
            if (iM17705b2 != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iM17179b02 = m17179b0();
            m17190m0(iM17179b02);
            int i17 = this.f21513c + iM17179b02;
            while (this.f21513c < i17) {
                c3884g0.m17226l(m17175X());
            }
        }

        /* renamed from: j0 */
        public final void m17187j0() throws IOException {
            int i14 = this.f21515e;
            int i15 = this.f21513c;
            if (i14 - i15 >= 10) {
                byte[] bArr = this.f21512b;
                int i16 = 0;
                while (i16 < 10) {
                    int i17 = i15 + 1;
                    if (bArr[i15] >= 0) {
                        this.f21513c = i17;
                        return;
                    } else {
                        i16++;
                        i15 = i17;
                    }
                }
            }
            m17188k0();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: k */
        public void mo17151k(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3931y)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 0) {
                    do {
                        list.add(Integer.valueOf(mo17126A()));
                        if (m17168Q()) {
                            return;
                        } else {
                            i14 = this.f21513c;
                        }
                    } while (m17179b0() == this.f21516f);
                    this.f21513c = i14;
                    return;
                }
                if (iM17705b != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b0 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b0) {
                    list.add(Integer.valueOf(m17179b0()));
                }
                m17183f0(iM17179b0);
                return;
            }
            C3931y c3931y = (C3931y) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 0) {
                do {
                    c3931y.m17868C0(mo17126A());
                    if (m17168Q()) {
                        return;
                    } else {
                        i15 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i15;
                return;
            }
            if (iM17705b2 != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iM17179b02 = this.f21513c + m17179b0();
            while (this.f21513c < iM17179b02) {
                c3931y.m17868C0(m17179b0());
            }
            m17183f0(iM17179b02);
        }

        /* renamed from: k0 */
        public final void m17188k0() throws IOException {
            for (int i14 = 0; i14 < 10; i14++) {
                if (m17169R() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m17059e();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: l */
        public void mo17152l(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3931y)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 2) {
                    int iM17179b0 = m17179b0();
                    m17189l0(iM17179b0);
                    int i16 = this.f21513c + iM17179b0;
                    while (this.f21513c < i16) {
                        list.add(Integer.valueOf(m17173V()));
                    }
                    return;
                }
                if (iM17705b != 5) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                do {
                    list.add(Integer.valueOf(mo17129D()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3931y c3931y = (C3931y) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 2) {
                int iM17179b02 = m17179b0();
                m17189l0(iM17179b02);
                int i17 = this.f21513c + iM17179b02;
                while (this.f21513c < i17) {
                    c3931y.m17868C0(m17173V());
                }
                return;
            }
            if (iM17705b2 != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                c3931y.m17868C0(mo17129D());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        /* renamed from: l0 */
        public final void m17189l0(int i14) throws IOException {
            m17182e0(i14);
            if ((i14 & 3) != 0) {
                throw InvalidProtocolBufferException.m17061g();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: m */
        public int mo17153m() throws IOException {
            if (m17168Q()) {
                return Integer.MAX_VALUE;
            }
            int iM17179b0 = m17179b0();
            this.f21516f = iM17179b0;
            if (iM17179b0 == this.f21517g) {
                return Integer.MAX_VALUE;
            }
            return C3915q1.m17704a(iM17179b0);
        }

        /* renamed from: m0 */
        public final void m17190m0(int i14) throws IOException {
            m17182e0(i14);
            if ((i14 & 7) != 0) {
                throw InvalidProtocolBufferException.m17061g();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: n */
        public void mo17154n(List<String> list) throws IOException {
            m17178a0(list, false);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: o */
        public void mo17155o(List<Float> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3925v)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 2) {
                    int iM17179b0 = m17179b0();
                    m17189l0(iM17179b0);
                    int i16 = this.f21513c + iM17179b0;
                    while (this.f21513c < i16) {
                        list.add(Float.valueOf(Float.intBitsToFloat(m17173V())));
                    }
                    return;
                }
                if (iM17705b != 5) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3925v c3925v = (C3925v) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 2) {
                int iM17179b02 = m17179b0();
                m17189l0(iM17179b02);
                int i17 = this.f21513c + iM17179b02;
                while (this.f21513c < i17) {
                    c3925v.m17818k(Float.intBitsToFloat(m17173V()));
                }
                return;
            }
            if (iM17705b2 != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                c3925v.m17818k(readFloat());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: p */
        public boolean mo17156p() throws IOException {
            int i14;
            if (m17168Q() || (i14 = this.f21516f) == this.f21517g) {
                return false;
            }
            int iM17705b = C3915q1.m17705b(i14);
            if (iM17705b == 0) {
                m17187j0();
                return true;
            }
            if (iM17705b == 1) {
                m17185h0(8);
                return true;
            }
            if (iM17705b == 2) {
                m17185h0(m17179b0());
                return true;
            }
            if (iM17705b == 3) {
                m17186i0();
                return true;
            }
            if (iM17705b != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            m17185h0(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: q */
        public void mo17157q(List<AbstractC3886h> list) throws IOException {
            int i14;
            if (C3915q1.m17705b(this.f21516f) != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                list.add(mo17147g());
                if (m17168Q()) {
                    return;
                } else {
                    i14 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i14;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: r */
        public void mo17158r(List<Double> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3898l)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (m17168Q()) {
                            return;
                        } else {
                            i14 = this.f21513c;
                        }
                    } while (m17179b0() == this.f21516f);
                    this.f21513c = i14;
                    return;
                }
                if (iM17705b != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b0 = m17179b0();
                m17190m0(iM17179b0);
                int i16 = this.f21513c + iM17179b0;
                while (this.f21513c < i16) {
                    list.add(Double.valueOf(Double.longBitsToDouble(m17175X())));
                }
                return;
            }
            C3898l c3898l = (C3898l) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 1) {
                do {
                    c3898l.m17531k(readDouble());
                    if (m17168Q()) {
                        return;
                    } else {
                        i15 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i15;
                return;
            }
            if (iM17705b2 != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iM17179b02 = m17179b0();
            m17190m0(iM17179b02);
            int i17 = this.f21513c + iM17179b02;
            while (this.f21513c < i17) {
                c3898l.m17531k(Double.longBitsToDouble(m17175X()));
            }
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        public double readDouble() throws IOException {
            m17184g0(1);
            return Double.longBitsToDouble(m17174W());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        public float readFloat() throws IOException {
            m17184g0(5);
            return Float.intBitsToFloat(m17172U());
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: s */
        public long mo17159s() throws IOException {
            m17184g0(0);
            return m17180c0();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: t */
        public long mo17160t() throws IOException {
            m17184g0(1);
            return m17174W();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: u */
        public void mo17161u(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3931y)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 2) {
                    int iM17179b0 = m17179b0();
                    m17189l0(iM17179b0);
                    int i16 = this.f21513c + iM17179b0;
                    while (this.f21513c < i16) {
                        list.add(Integer.valueOf(m17173V()));
                    }
                    return;
                }
                if (iM17705b != 5) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                do {
                    list.add(Integer.valueOf(mo17132G()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3931y c3931y = (C3931y) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 2) {
                int iM17179b02 = m17179b0();
                m17189l0(iM17179b02);
                int i17 = this.f21513c + iM17179b02;
                while (this.f21513c < i17) {
                    c3931y.m17868C0(m17173V());
                }
                return;
            }
            if (iM17705b2 != 5) {
                throw InvalidProtocolBufferException.m17058d();
            }
            do {
                c3931y.m17868C0(mo17132G());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: v */
        public boolean mo17162v() throws IOException {
            m17184g0(0);
            return m17179b0() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: w */
        public void mo17163w(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3884g0)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 0) {
                    do {
                        list.add(Long.valueOf(mo17149i()));
                        if (m17168Q()) {
                            return;
                        } else {
                            i14 = this.f21513c;
                        }
                    } while (m17179b0() == this.f21516f);
                    this.f21513c = i14;
                    return;
                }
                if (iM17705b != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b0 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b0) {
                    list.add(Long.valueOf(m17180c0()));
                }
                m17183f0(iM17179b0);
                return;
            }
            C3884g0 c3884g0 = (C3884g0) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 0) {
                do {
                    c3884g0.m17226l(mo17149i());
                    if (m17168Q()) {
                        return;
                    } else {
                        i15 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i15;
                return;
            }
            if (iM17705b2 != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iM17179b02 = this.f21513c + m17179b0();
            while (this.f21513c < iM17179b02) {
                c3884g0.m17226l(m17180c0());
            }
            m17183f0(iM17179b02);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: x */
        public void mo17164x(List<Long> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3884g0)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b == 0) {
                    do {
                        list.add(Long.valueOf(mo17159s()));
                        if (m17168Q()) {
                            return;
                        } else {
                            i14 = this.f21513c;
                        }
                    } while (m17179b0() == this.f21516f);
                    this.f21513c = i14;
                    return;
                }
                if (iM17705b != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b0 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b0) {
                    list.add(Long.valueOf(m17180c0()));
                }
                m17183f0(iM17179b0);
                return;
            }
            C3884g0 c3884g0 = (C3884g0) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 == 0) {
                do {
                    c3884g0.m17226l(mo17159s());
                    if (m17168Q()) {
                        return;
                    } else {
                        i15 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i15;
                return;
            }
            if (iM17705b2 != 2) {
                throw InvalidProtocolBufferException.m17058d();
            }
            int iM17179b02 = this.f21513c + m17179b0();
            while (this.f21513c < iM17179b02) {
                c3884g0.m17226l(m17180c0());
            }
            m17183f0(iM17179b02);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: y */
        public void mo17165y(List<Integer> list) throws IOException {
            int i14;
            int i15;
            if (!(list instanceof C3931y)) {
                int iM17705b = C3915q1.m17705b(this.f21516f);
                if (iM17705b != 0) {
                    if (iM17705b != 2) {
                        throw InvalidProtocolBufferException.m17058d();
                    }
                    int iM17179b0 = this.f21513c + m17179b0();
                    while (this.f21513c < iM17179b0) {
                        list.add(Integer.valueOf(m17179b0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(mo17144d()));
                    if (m17168Q()) {
                        return;
                    } else {
                        i14 = this.f21513c;
                    }
                } while (m17179b0() == this.f21516f);
                this.f21513c = i14;
                return;
            }
            C3931y c3931y = (C3931y) list;
            int iM17705b2 = C3915q1.m17705b(this.f21516f);
            if (iM17705b2 != 0) {
                if (iM17705b2 != 2) {
                    throw InvalidProtocolBufferException.m17058d();
                }
                int iM17179b02 = this.f21513c + m17179b0();
                while (this.f21513c < iM17179b02) {
                    c3931y.m17868C0(m17179b0());
                }
                return;
            }
            do {
                c3931y.m17868C0(mo17144d());
                if (m17168Q()) {
                    return;
                } else {
                    i15 = this.f21513c;
                }
            } while (m17179b0() == this.f21516f);
            this.f21513c = i15;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3876d1
        /* renamed from: z */
        public void mo17166z(List<String> list) throws IOException {
            m17178a0(list, true);
        }
    }

    public /* synthetic */ AbstractC3877e(a aVar) {
        this();
    }

    /* renamed from: P */
    public static AbstractC3877e m17167P(ByteBuffer byteBuffer, boolean z14) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z14);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    public AbstractC3877e() {
    }
}
