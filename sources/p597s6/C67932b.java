package p597s6;

import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4211x;
import androidx.media3.common.util.C4212y;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.data.SuggestionResultType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mm3.InterfaceC52600h;
import nm3.AbstractC55507l0;
import p037b6.C6064c0;
import p037b6.C6065d;
import p037b6.C6066d0;
import p037b6.C6083m;
import p037b6.C6096t;
import p200e5.C24013j;
import p200e5.C24025v;
import p597s6.AbstractC67931a;
import qm3.C62655e;

/* compiled from: AtomParsers.java */
/* renamed from: s6.b */
/* loaded from: classes12.dex */
public final class C67932b {

    /* renamed from: a */
    public static final byte[] f271566a = C4197k0.m19303w0("OpusHead");

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$a */
    public static final class a {

        /* renamed from: a */
        public final int f271567a;

        /* renamed from: b */
        public int f271568b;

        /* renamed from: c */
        public int f271569c;

        /* renamed from: d */
        public long f271570d;

        /* renamed from: e */
        public final boolean f271571e;

        /* renamed from: f */
        public final C4212y f271572f;

        /* renamed from: g */
        public final C4212y f271573g;

        /* renamed from: h */
        public int f271574h;

        /* renamed from: i */
        public int f271575i;

        public a(C4212y c4212y, C4212y c4212y2, boolean z14) throws ParserException {
            this.f271573g = c4212y;
            this.f271572f = c4212y2;
            this.f271571e = z14;
            c4212y2.m19401U(12);
            this.f271567a = c4212y2.m19392L();
            c4212y.m19401U(12);
            this.f271575i = c4212y.m19392L();
            C6096t.m27053a(c4212y.m19420q() == 1, "first_chunk must be 1");
            this.f271568b = -1;
        }

        /* renamed from: a */
        public boolean m213247a() {
            int i14 = this.f271568b + 1;
            this.f271568b = i14;
            if (i14 == this.f271567a) {
                return false;
            }
            this.f271570d = this.f271571e ? this.f271572f.m19393M() : this.f271572f.m19390J();
            if (this.f271568b == this.f271574h) {
                this.f271569c = this.f271573g.m19392L();
                this.f271573g.m19402V(4);
                int i15 = this.f271575i - 1;
                this.f271575i = i15;
                this.f271574h = i15 > 0 ? this.f271573g.m19392L() - 1 : -1;
            }
            return true;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f271576a;

        /* renamed from: b */
        public final byte[] f271577b;

        /* renamed from: c */
        public final long f271578c;

        /* renamed from: d */
        public final long f271579d;

        public b(String str, byte[] bArr, long j14, long j15) {
            this.f271576a = str;
            this.f271577b = bArr;
            this.f271578c = j14;
            this.f271579d = j15;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$c */
    public interface c {
        /* renamed from: a */
        int mo213252a();

        /* renamed from: b */
        int mo213253b();

        /* renamed from: c */
        int mo213254c();
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$d */
    public static final class d {

        /* renamed from: a */
        public final C67947q[] f271580a;

        /* renamed from: b */
        public C4165a f271581b;

        /* renamed from: c */
        public int f271582c;

        /* renamed from: d */
        public int f271583d = 0;

        public d(int i14) {
            this.f271580a = new C67947q[i14];
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$e */
    public static final class e implements c {

        /* renamed from: a */
        public final int f271584a;

        /* renamed from: b */
        public final int f271585b;

        /* renamed from: c */
        public final C4212y f271586c;

        public e(AbstractC67931a.b bVar, C4165a c4165a) {
            C4212y c4212y = bVar.f271565b;
            this.f271586c = c4212y;
            c4212y.m19401U(12);
            int iM19392L = c4212y.m19392L();
            if ("audio/raw".equals(c4165a.f22776l)) {
                int iM19270l0 = C4197k0.m19270l0(c4165a.f22756A, c4165a.f22789y);
                if (iM19392L == 0 || iM19392L % iM19270l0 != 0) {
                    C4203p.m19342h("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM19270l0 + ", stsz sample size: " + iM19392L);
                    iM19392L = iM19270l0;
                }
            }
            this.f271584a = iM19392L == 0 ? -1 : iM19392L;
            this.f271585b = c4212y.m19392L();
        }

        @Override // p597s6.C67932b.c
        /* renamed from: a */
        public int mo213252a() {
            int i14 = this.f271584a;
            return i14 == -1 ? this.f271586c.m19392L() : i14;
        }

        @Override // p597s6.C67932b.c
        /* renamed from: b */
        public int mo213253b() {
            return this.f271585b;
        }

        @Override // p597s6.C67932b.c
        /* renamed from: c */
        public int mo213254c() {
            return this.f271584a;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$f */
    public static final class f implements c {

        /* renamed from: a */
        public final C4212y f271587a;

        /* renamed from: b */
        public final int f271588b;

        /* renamed from: c */
        public final int f271589c;

        /* renamed from: d */
        public int f271590d;

        /* renamed from: e */
        public int f271591e;

        public f(AbstractC67931a.b bVar) {
            C4212y c4212y = bVar.f271565b;
            this.f271587a = c4212y;
            c4212y.m19401U(12);
            this.f271589c = c4212y.m19392L() & SuggestionResultType.REGION;
            this.f271588b = c4212y.m19392L();
        }

        @Override // p597s6.C67932b.c
        /* renamed from: a */
        public int mo213252a() {
            int i14 = this.f271589c;
            if (i14 == 8) {
                return this.f271587a.m19388H();
            }
            if (i14 == 16) {
                return this.f271587a.m19394N();
            }
            int i15 = this.f271590d;
            this.f271590d = i15 + 1;
            if (i15 % 2 != 0) {
                return this.f271591e & 15;
            }
            int iM19388H = this.f271587a.m19388H();
            this.f271591e = iM19388H;
            return (iM19388H & 240) >> 4;
        }

        @Override // p597s6.C67932b.c
        /* renamed from: b */
        public int mo213253b() {
            return this.f271588b;
        }

        @Override // p597s6.C67932b.c
        /* renamed from: c */
        public int mo213254c() {
            return -1;
        }
    }

    /* compiled from: AtomParsers.java */
    /* renamed from: s6.b$g */
    public static final class g {

        /* renamed from: a */
        public final int f271592a;

        /* renamed from: b */
        public final long f271593b;

        /* renamed from: c */
        public final int f271594c;

        public g(int i14, long j14, int i15) {
            this.f271592a = i14;
            this.f271593b = j14;
            this.f271594c = i15;
        }
    }

    /* renamed from: A */
    public static C67946p m213215A(AbstractC67931a.a aVar, AbstractC67931a.b bVar, long j14, DrmInitData drmInitData, boolean z14, boolean z15) throws ParserException {
        long[] jArr;
        long[] jArr2;
        AbstractC67931a.a aVarM213213f;
        Pair<long[], long[]> pairM213230j;
        AbstractC67931a.a aVar2 = (AbstractC67931a.a) C4176a.m19074e(aVar.m213213f(1835297121));
        int iM213225e = m213225e(m213233m(((AbstractC67931a.b) C4176a.m19074e(aVar2.m213214g(1751411826))).f271565b));
        if (iM213225e == -1) {
            return null;
        }
        g gVarM213246z = m213246z(((AbstractC67931a.b) C4176a.m19074e(aVar.m213214g(1953196132))).f271565b);
        long j15 = j14 == -9223372036854775807L ? gVarM213246z.f271593b : j14;
        long j16 = m213238r(bVar.f271565b).f23086f;
        long jM19247d1 = j15 != -9223372036854775807L ? C4197k0.m19247d1(j15, 1000000L, j16) : -9223372036854775807L;
        AbstractC67931a.a aVar3 = (AbstractC67931a.a) C4176a.m19074e(((AbstractC67931a.a) C4176a.m19074e(aVar2.m213213f(1835626086))).m213213f(1937007212));
        Pair<Long, String> pairM213235o = m213235o(((AbstractC67931a.b) C4176a.m19074e(aVar2.m213214g(1835296868))).f271565b);
        AbstractC67931a.b bVarM213214g = aVar3.m213214g(1937011556);
        if (bVarM213214g == null) {
            throw ParserException.m18851a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        d dVarM213244x = m213244x(bVarM213214g.f271565b, gVarM213246z.f271592a, gVarM213246z.f271594c, (String) pairM213235o.second, drmInitData, z15);
        if (z14 || (aVarM213213f = aVar.m213213f(1701082227)) == null || (pairM213230j = m213230j(aVarM213213f)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM213230j.first;
            jArr2 = (long[]) pairM213230j.second;
            jArr = jArr3;
        }
        if (dVarM213244x.f271581b == null) {
            return null;
        }
        return new C67946p(gVarM213246z.f271592a, iM213225e, ((Long) pairM213235o.first).longValue(), j16, jM19247d1, dVarM213244x.f271581b, dVarM213244x.f271583d, dVarM213244x.f271580a, dVarM213244x.f271582c, jArr, jArr2);
    }

    /* renamed from: B */
    public static List<C67949s> m213216B(AbstractC67931a.a aVar, C6064c0 c6064c0, long j14, DrmInitData drmInitData, boolean z14, boolean z15, InterfaceC52600h<C67946p, C67946p> interfaceC52600h) throws ParserException {
        C67946p c67946pApply;
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < aVar.f271564d.size(); i14++) {
            AbstractC67931a.a aVar2 = aVar.f271564d.get(i14);
            if (aVar2.f271561a == 1953653099 && (c67946pApply = interfaceC52600h.apply(m213215A(aVar2, (AbstractC67931a.b) C4176a.m19074e(aVar.m213214g(1836476516)), j14, drmInitData, z14, z15))) != null) {
                arrayList.add(m213243w(c67946pApply, (AbstractC67931a.a) C4176a.m19074e(((AbstractC67931a.a) C4176a.m19074e(((AbstractC67931a.a) C4176a.m19074e(aVar2.m213213f(1835297121))).m213213f(1835626086))).m213213f(1937007212)), c6064c0));
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public static Metadata m213217C(AbstractC67931a.b bVar) {
        C4212y c4212y = bVar.f271565b;
        c4212y.m19401U(8);
        Metadata metadata = new Metadata(new Metadata.Entry[0]);
        while (c4212y.m19404a() >= 8) {
            int iM19409f = c4212y.m19409f();
            int iM19420q = c4212y.m19420q();
            int iM19420q2 = c4212y.m19420q();
            if (iM19420q2 == 1835365473) {
                c4212y.m19401U(iM19409f);
                metadata = metadata.m18842b(m213218D(c4212y, iM19409f + iM19420q));
            } else if (iM19420q2 == 1936553057) {
                c4212y.m19401U(iM19409f);
                metadata = metadata.m18842b(C67944n.m213359b(c4212y, iM19409f + iM19420q));
            } else if (iM19420q2 == -1451722374) {
                metadata = metadata.m18842b(m213220F(c4212y));
            }
            c4212y.m19401U(iM19409f + iM19420q);
        }
        return metadata;
    }

    /* renamed from: D */
    public static Metadata m213218D(C4212y c4212y, int i14) {
        c4212y.m19402V(8);
        m213226f(c4212y);
        while (c4212y.m19409f() < i14) {
            int iM19409f = c4212y.m19409f();
            int iM19420q = c4212y.m19420q();
            if (c4212y.m19420q() == 1768715124) {
                c4212y.m19401U(iM19409f);
                return m213234n(c4212y, iM19409f + iM19420q);
            }
            c4212y.m19401U(iM19409f + iM19420q);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public static void m213219E(C4212y c4212y, int i14, int i15, int i16, int i17, int i18, DrmInitData drmInitData, d dVar, int i19) throws ParserException {
        DrmInitData drmInitData2;
        int i24;
        int i25;
        String str;
        int i26;
        int i27;
        int i28;
        int i29;
        String str2;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        String str3;
        int i39 = i15;
        int i44 = i16;
        DrmInitData drmInitDataM18831c = drmInitData;
        d dVar2 = dVar;
        c4212y.m19401U(i39 + 16);
        c4212y.m19402V(16);
        int iM19394N = c4212y.m19394N();
        int iM19394N2 = c4212y.m19394N();
        c4212y.m19402V(50);
        int iM19409f = c4212y.m19409f();
        int iIntValue = i14;
        if (iIntValue == 1701733238) {
            Pair<Integer, C67947q> pairM213241u = m213241u(c4212y, i39, i44);
            if (pairM213241u != null) {
                iIntValue = ((Integer) pairM213241u.first).intValue();
                drmInitDataM18831c = drmInitDataM18831c == null ? null : drmInitDataM18831c.m18831c(((C67947q) pairM213241u.second).f271717b);
                dVar2.f271580a[i19] = (C67947q) pairM213241u.second;
            }
            c4212y.m19401U(iM19409f);
        }
        String str4 = "video/3gpp";
        String str5 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fM213239s = 1.0f;
        int i45 = 8;
        int i46 = 8;
        List listM172889B = null;
        String str6 = null;
        byte[] bArrM213240t = null;
        int i47 = -1;
        int iM70651j = -1;
        int i48 = -1;
        int iM70652k = -1;
        ByteBuffer byteBufferM213221a = null;
        b bVarM213231k = null;
        boolean z14 = false;
        while (iM19409f - i39 < i44) {
            c4212y.m19401U(iM19409f);
            int iM19409f2 = c4212y.m19409f();
            int iM19420q = c4212y.m19420q();
            if (iM19420q == 0 && c4212y.m19409f() - i15 == i44) {
                break;
            }
            C6096t.m27053a(iM19420q > 0, "childAtomSize must be positive");
            int iM19420q2 = c4212y.m19420q();
            if (iM19420q2 == 1635148611) {
                C6096t.m27053a(str5 == null, null);
                c4212y.m19401U(iM19409f2 + 8);
                C6065d c6065dM26912b = C6065d.m26912b(c4212y);
                List list = c6065dM26912b.f31737a;
                dVar2.f271582c = c6065dM26912b.f31738b;
                if (!z14) {
                    fM213239s = c6065dM26912b.f31746j;
                }
                str2 = c6065dM26912b.f31747k;
                i34 = c6065dM26912b.f31743g;
                i35 = c6065dM26912b.f31744h;
                i36 = c6065dM26912b.f31745i;
                listM172889B = list;
                i37 = c6065dM26912b.f31741e;
                i38 = c6065dM26912b.f31742f;
                str3 = "video/avc";
            } else if (iM19420q2 == 1752589123) {
                C6096t.m27053a(str5 == null, null);
                c4212y.m19401U(iM19409f2 + 8);
                C6066d0 c6066d0M26913a = C6066d0.m26913a(c4212y);
                List list2 = c6066d0M26913a.f31748a;
                dVar2.f271582c = c6066d0M26913a.f31749b;
                if (!z14) {
                    fM213239s = c6066d0M26913a.f31757j;
                }
                str2 = c6066d0M26913a.f31758k;
                i34 = c6066d0M26913a.f31754g;
                i35 = c6066d0M26913a.f31755h;
                i36 = c6066d0M26913a.f31756i;
                listM172889B = list2;
                i37 = c6066d0M26913a.f31752e;
                i38 = c6066d0M26913a.f31753f;
                str3 = "video/hevc";
            } else {
                if (iM19420q2 == 1685480259 || iM19420q2 == 1685485123) {
                    drmInitData2 = drmInitDataM18831c;
                    i24 = iM19409f;
                    i25 = iIntValue;
                    str = str4;
                    i26 = i46;
                    i27 = i45;
                    i28 = iM70651j;
                    i29 = iM70652k;
                    C6083m c6083mM27011a = C6083m.m27011a(c4212y);
                    if (c6083mM27011a != null) {
                        str5 = "video/dolby-vision";
                        str6 = c6083mM27011a.f31860c;
                    }
                } else {
                    i24 = iM19409f;
                    if (iM19420q2 == 1987076931) {
                        C6096t.m27053a(str5 == null, null);
                        String str7 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                        c4212y.m19401U(iM19409f2 + 12);
                        c4212y.m19402V(2);
                        int iM19388H = c4212y.m19388H();
                        int i49 = iM19388H >> 4;
                        boolean z15 = (iM19388H & 1) != 0;
                        int iM19388H2 = c4212y.m19388H();
                        int iM19388H3 = c4212y.m19388H();
                        iM70651j = C24013j.m70651j(iM19388H2);
                        i48 = z15 ? 1 : 2;
                        iM70652k = C24013j.m70652k(iM19388H3);
                        drmInitData2 = drmInitDataM18831c;
                        i46 = i49;
                        i45 = i46;
                        i25 = iIntValue;
                        str = str4;
                        str5 = str7;
                    } else {
                        if (iM19420q2 == 1635135811) {
                            c4212y.m19401U(iM19409f2 + 8);
                            C24013j c24013jM213228h = m213228h(c4212y);
                            int i54 = c24013jM213228h.f84519e;
                            int i55 = c24013jM213228h.f84520f;
                            int i56 = c24013jM213228h.f84515a;
                            int i57 = c24013jM213228h.f84516b;
                            iM70652k = c24013jM213228h.f84517c;
                            i45 = i54;
                            drmInitData2 = drmInitDataM18831c;
                            iM70651j = i56;
                            i25 = iIntValue;
                            str = str4;
                            i48 = i57;
                            str5 = "video/av01";
                            i46 = i55;
                        } else if (iM19420q2 == 1668050025) {
                            if (byteBufferM213221a == null) {
                                byteBufferM213221a = m213221a();
                            }
                            ByteBuffer byteBuffer = byteBufferM213221a;
                            byteBuffer.position(21);
                            byteBuffer.putShort(c4212y.m19384D());
                            byteBuffer.putShort(c4212y.m19384D());
                            byteBufferM213221a = byteBuffer;
                            drmInitData2 = drmInitDataM18831c;
                            i25 = iIntValue;
                            str = str4;
                        } else if (iM19420q2 == 1835295606) {
                            if (byteBufferM213221a == null) {
                                byteBufferM213221a = m213221a();
                            }
                            ByteBuffer byteBuffer2 = byteBufferM213221a;
                            short sM19384D = c4212y.m19384D();
                            short sM19384D2 = c4212y.m19384D();
                            short sM19384D3 = c4212y.m19384D();
                            i25 = iIntValue;
                            short sM19384D4 = c4212y.m19384D();
                            str = str4;
                            short sM19384D5 = c4212y.m19384D();
                            short sM19384D6 = c4212y.m19384D();
                            int i58 = i46;
                            short sM19384D7 = c4212y.m19384D();
                            int i59 = i45;
                            short sM19384D8 = c4212y.m19384D();
                            long jM19390J = c4212y.m19390J();
                            long jM19390J2 = c4212y.m19390J();
                            drmInitData2 = drmInitDataM18831c;
                            byteBuffer2.position(1);
                            byteBuffer2.putShort(sM19384D5);
                            byteBuffer2.putShort(sM19384D6);
                            byteBuffer2.putShort(sM19384D);
                            byteBuffer2.putShort(sM19384D2);
                            byteBuffer2.putShort(sM19384D3);
                            byteBuffer2.putShort(sM19384D4);
                            byteBuffer2.putShort(sM19384D7);
                            byteBuffer2.putShort(sM19384D8);
                            byteBuffer2.putShort((short) (jM19390J / ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY));
                            byteBuffer2.putShort((short) (jM19390J2 / ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY));
                            byteBufferM213221a = byteBuffer2;
                            i46 = i58;
                            i45 = i59;
                        } else {
                            drmInitData2 = drmInitDataM18831c;
                            i25 = iIntValue;
                            str = str4;
                            i26 = i46;
                            i27 = i45;
                            if (iM19420q2 == 1681012275) {
                                C6096t.m27053a(str5 == null, null);
                                str5 = str;
                            } else if (iM19420q2 == 1702061171) {
                                C6096t.m27053a(str5 == null, null);
                                bVarM213231k = m213231k(c4212y, iM19409f2);
                                String str8 = bVarM213231k.f271576a;
                                byte[] bArr = bVarM213231k.f271577b;
                                if (bArr != null) {
                                    listM172889B = AbstractC55507l0.m172889B(bArr);
                                }
                                str5 = str8;
                            } else if (iM19420q2 == 1885434736) {
                                fM213239s = m213239s(c4212y, iM19409f2);
                                i46 = i26;
                                i45 = i27;
                                z14 = true;
                            } else if (iM19420q2 == 1937126244) {
                                bArrM213240t = m213240t(c4212y, iM19409f2, iM19420q);
                            } else if (iM19420q2 == 1936995172) {
                                int iM19388H4 = c4212y.m19388H();
                                c4212y.m19402V(3);
                                if (iM19388H4 == 0) {
                                    int iM19388H5 = c4212y.m19388H();
                                    if (iM19388H5 == 0) {
                                        i47 = 0;
                                    } else if (iM19388H5 == 1) {
                                        i47 = 1;
                                    } else if (iM19388H5 == 2) {
                                        i47 = 2;
                                    } else if (iM19388H5 == 3) {
                                        i47 = 3;
                                    }
                                }
                            } else {
                                i28 = iM70651j;
                                if (iM19420q2 == 1668246642) {
                                    i29 = iM70652k;
                                    if (i28 == -1 && i29 == -1) {
                                        int iM19420q3 = c4212y.m19420q();
                                        if (iM19420q3 == 1852009592 || iM19420q3 == 1852009571) {
                                            int iM19394N3 = c4212y.m19394N();
                                            int iM19394N4 = c4212y.m19394N();
                                            c4212y.m19402V(2);
                                            boolean z16 = iM19420q == 19 && (c4212y.m19388H() & 128) != 0;
                                            iM70651j = C24013j.m70651j(iM19394N3);
                                            i48 = z16 ? 1 : 2;
                                            iM70652k = C24013j.m70652k(iM19394N4);
                                            i46 = i26;
                                            i45 = i27;
                                        } else {
                                            C4203p.m19342h("AtomParsers", "Unsupported color type: " + AbstractC67931a.m213208a(iM19420q3));
                                        }
                                    }
                                } else {
                                    i29 = iM70652k;
                                }
                            }
                            i46 = i26;
                            i45 = i27;
                        }
                        iM19409f = i24 + iM19420q;
                        i39 = i15;
                        i44 = i16;
                        dVar2 = dVar;
                        iIntValue = i25;
                        str4 = str;
                        drmInitDataM18831c = drmInitData2;
                    }
                    iM19409f = i24 + iM19420q;
                    i39 = i15;
                    i44 = i16;
                    dVar2 = dVar;
                    iIntValue = i25;
                    str4 = str;
                    drmInitDataM18831c = drmInitData2;
                }
                iM70652k = i29;
                iM70651j = i28;
                i46 = i26;
                i45 = i27;
                iM19409f = i24 + iM19420q;
                i39 = i15;
                i44 = i16;
                dVar2 = dVar;
                iIntValue = i25;
                str4 = str;
                drmInitDataM18831c = drmInitData2;
            }
            String str9 = str3;
            str6 = str2;
            str5 = str9;
            drmInitData2 = drmInitDataM18831c;
            i24 = iM19409f;
            i25 = iIntValue;
            str = str4;
            iM70651j = i34;
            i48 = i35;
            iM70652k = i36;
            i46 = i38;
            i45 = i37;
            iM19409f = i24 + iM19420q;
            i39 = i15;
            i44 = i16;
            dVar2 = dVar;
            iIntValue = i25;
            str4 = str;
            drmInitDataM18831c = drmInitData2;
        }
        DrmInitData drmInitData3 = drmInitDataM18831c;
        int i64 = i46;
        int i65 = i45;
        int i66 = iM70651j;
        int i67 = iM70652k;
        if (str5 == null) {
            return;
        }
        C4165a.b bVarM18909M = new C4165a.b().m18918V(i17).m18931i0(str5).m18908L(str6).m18938p0(iM19394N).m18917U(iM19394N2).m18927e0(fM213239s).m18930h0(i18).m18928f0(bArrM213240t).m18934l0(i47).m18920X(listM172889B).m18913Q(drmInitData3).m18909M(new C24013j.b().m70662d(i66).m70661c(i48).m70663e(i67).m70664f(byteBufferM213221a != null ? byteBufferM213221a.array() : null).m70665g(i65).m70660b(i64).m70659a());
        if (bVarM213231k != null) {
            bVarM18909M.m18906J(C62655e.m194986j(bVarM213231k.f271578c)).m18926d0(C62655e.m194986j(bVarM213231k.f271579d));
        }
        dVar.f271581b = bVarM18909M.m18904H();
    }

    /* renamed from: F */
    public static Metadata m213220F(C4212y c4212y) {
        short sM19384D = c4212y.m19384D();
        c4212y.m19402V(2);
        String strM19385E = c4212y.m19385E(sM19384D);
        int iMax = Math.max(strM19385E.lastIndexOf(43), strM19385E.lastIndexOf(45));
        try {
            return new Metadata(new Mp4LocationData(Float.parseFloat(strM19385E.substring(0, iMax)), Float.parseFloat(strM19385E.substring(iMax, strM19385E.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static ByteBuffer m213221a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: b */
    public static boolean m213222b(long[] jArr, long j14, long j15, long j16) {
        int length = jArr.length - 1;
        return jArr[0] <= j15 && j15 < jArr[C4197k0.m19281p(4, 0, length)] && jArr[C4197k0.m19281p(jArr.length - 4, 0, length)] < j16 && j16 <= j14;
    }

    /* renamed from: c */
    public static boolean m213223c(int i14) {
        return i14 != 1;
    }

    /* renamed from: d */
    public static int m213224d(C4212y c4212y, int i14, int i15, int i16) throws ParserException {
        int iM19409f = c4212y.m19409f();
        C6096t.m27053a(iM19409f >= i15, null);
        while (iM19409f - i15 < i16) {
            c4212y.m19401U(iM19409f);
            int iM19420q = c4212y.m19420q();
            C6096t.m27053a(iM19420q > 0, "childAtomSize must be positive");
            if (c4212y.m19420q() == i14) {
                return iM19409f;
            }
            iM19409f += iM19420q;
        }
        return -1;
    }

    /* renamed from: e */
    public static int m213225e(int i14) {
        if (i14 == 1936684398) {
            return 1;
        }
        if (i14 == 1986618469) {
            return 2;
        }
        if (i14 == 1952807028 || i14 == 1935832172 || i14 == 1937072756 || i14 == 1668047728) {
            return 3;
        }
        return i14 == 1835365473 ? 5 : -1;
    }

    /* renamed from: f */
    public static void m213226f(C4212y c4212y) {
        int iM19409f = c4212y.m19409f();
        c4212y.m19402V(4);
        if (c4212y.m19420q() != 1751411826) {
            iM19409f += 4;
        }
        c4212y.m19401U(iM19409f);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0141  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m213227g(androidx.media3.common.util.C4212y r23, int r24, int r25, int r26, int r27, java.lang.String r28, boolean r29, androidx.media3.common.DrmInitData r30, p597s6.C67932b.d r31, int r32) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p597s6.C67932b.m213227g(androidx.media3.common.util.y, int, int, int, int, java.lang.String, boolean, androidx.media3.common.DrmInitData, s6.b$d, int):void");
    }

    /* renamed from: h */
    public static C24013j m213228h(C4212y c4212y) {
        C24013j.b bVar = new C24013j.b();
        C4211x c4211x = new C4211x(c4212y.m19408e());
        c4211x.m19377p(c4212y.m19409f() * 8);
        c4211x.m19380s(1);
        int iM19369h = c4211x.m19369h(3);
        c4211x.m19379r(6);
        boolean zM19368g = c4211x.m19368g();
        boolean zM19368g2 = c4211x.m19368g();
        if (iM19369h == 2 && zM19368g) {
            bVar.m70665g(zM19368g2 ? 12 : 10);
            bVar.m70660b(zM19368g2 ? 12 : 10);
        } else if (iM19369h <= 2) {
            bVar.m70665g(zM19368g ? 10 : 8);
            bVar.m70660b(zM19368g ? 10 : 8);
        }
        c4211x.m19379r(13);
        c4211x.m19378q();
        int iM19369h2 = c4211x.m19369h(4);
        if (iM19369h2 != 1) {
            C4203p.m19340f("AtomParsers", "Unsupported obu_type: " + iM19369h2);
            return bVar.m70659a();
        }
        if (c4211x.m19368g()) {
            C4203p.m19340f("AtomParsers", "Unsupported obu_extension_flag");
            return bVar.m70659a();
        }
        boolean zM19368g3 = c4211x.m19368g();
        c4211x.m19378q();
        if (zM19368g3 && c4211x.m19369h(8) > 127) {
            C4203p.m19340f("AtomParsers", "Excessive obu_size");
            return bVar.m70659a();
        }
        int iM19369h3 = c4211x.m19369h(3);
        c4211x.m19378q();
        if (c4211x.m19368g()) {
            C4203p.m19340f("AtomParsers", "Unsupported reduced_still_picture_header");
            return bVar.m70659a();
        }
        if (c4211x.m19368g()) {
            C4203p.m19340f("AtomParsers", "Unsupported timing_info_present_flag");
            return bVar.m70659a();
        }
        if (c4211x.m19368g()) {
            C4203p.m19340f("AtomParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.m70659a();
        }
        int iM19369h4 = c4211x.m19369h(5);
        boolean z14 = false;
        for (int i14 = 0; i14 <= iM19369h4; i14++) {
            c4211x.m19379r(12);
            if (c4211x.m19369h(5) > 7) {
                c4211x.m19378q();
            }
        }
        int iM19369h5 = c4211x.m19369h(4);
        int iM19369h6 = c4211x.m19369h(4);
        c4211x.m19379r(iM19369h5 + 1);
        c4211x.m19379r(iM19369h6 + 1);
        if (c4211x.m19368g()) {
            c4211x.m19379r(7);
        }
        c4211x.m19379r(7);
        boolean zM19368g4 = c4211x.m19368g();
        if (zM19368g4) {
            c4211x.m19379r(2);
        }
        if ((c4211x.m19368g() ? 2 : c4211x.m19369h(1)) > 0 && !c4211x.m19368g()) {
            c4211x.m19379r(1);
        }
        if (zM19368g4) {
            c4211x.m19379r(3);
        }
        c4211x.m19379r(3);
        boolean zM19368g5 = c4211x.m19368g();
        if (iM19369h3 == 2 && zM19368g5) {
            c4211x.m19378q();
        }
        if (iM19369h3 != 1 && c4211x.m19368g()) {
            z14 = true;
        }
        if (c4211x.m19368g()) {
            int iM19369h7 = c4211x.m19369h(8);
            int iM19369h8 = c4211x.m19369h(8);
            bVar.m70662d(C24013j.m70651j(iM19369h7)).m70661c(((z14 || iM19369h7 != 1 || iM19369h8 != 13 || c4211x.m19369h(8) != 0) ? c4211x.m19369h(1) : 1) != 1 ? 2 : 1).m70663e(C24013j.m70652k(iM19369h8));
        }
        return bVar.m70659a();
    }

    /* renamed from: i */
    public static Pair<Integer, C67947q> m213229i(C4212y c4212y, int i14, int i15) throws ParserException {
        int i16 = i14 + 8;
        int i17 = -1;
        int i18 = 0;
        String strM19385E = null;
        Integer numValueOf = null;
        while (i16 - i14 < i15) {
            c4212y.m19401U(i16);
            int iM19420q = c4212y.m19420q();
            int iM19420q2 = c4212y.m19420q();
            if (iM19420q2 == 1718775137) {
                numValueOf = Integer.valueOf(c4212y.m19420q());
            } else if (iM19420q2 == 1935894637) {
                c4212y.m19402V(4);
                strM19385E = c4212y.m19385E(4);
            } else if (iM19420q2 == 1935894633) {
                i17 = i16;
                i18 = iM19420q;
            }
            i16 += iM19420q;
        }
        if (!"cenc".equals(strM19385E) && !"cbc1".equals(strM19385E) && !"cens".equals(strM19385E) && !"cbcs".equals(strM19385E)) {
            return null;
        }
        C6096t.m27053a(numValueOf != null, "frma atom is mandatory");
        C6096t.m27053a(i17 != -1, "schi atom is mandatory");
        C67947q c67947qM213242v = m213242v(c4212y, i17, i18, strM19385E);
        C6096t.m27053a(c67947qM213242v != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (C67947q) C4197k0.m19260i(c67947qM213242v));
    }

    /* renamed from: j */
    public static Pair<long[], long[]> m213230j(AbstractC67931a.a aVar) {
        AbstractC67931a.b bVarM213214g = aVar.m213214g(1701606260);
        if (bVarM213214g == null) {
            return null;
        }
        C4212y c4212y = bVarM213214g.f271565b;
        c4212y.m19401U(8);
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        int iM19392L = c4212y.m19392L();
        long[] jArr = new long[iM19392L];
        long[] jArr2 = new long[iM19392L];
        for (int i14 = 0; i14 < iM19392L; i14++) {
            jArr[i14] = iM213210c == 1 ? c4212y.m19393M() : c4212y.m19390J();
            jArr2[i14] = iM213210c == 1 ? c4212y.m19381A() : c4212y.m19420q();
            if (c4212y.m19384D() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c4212y.m19402V(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: k */
    public static b m213231k(C4212y c4212y, int i14) {
        c4212y.m19401U(i14 + 12);
        c4212y.m19402V(1);
        m213232l(c4212y);
        c4212y.m19402V(2);
        int iM19388H = c4212y.m19388H();
        if ((iM19388H & 128) != 0) {
            c4212y.m19402V(2);
        }
        if ((iM19388H & 64) != 0) {
            c4212y.m19402V(c4212y.m19388H());
        }
        if ((iM19388H & 32) != 0) {
            c4212y.m19402V(2);
        }
        c4212y.m19402V(1);
        m213232l(c4212y);
        String strM70756h = C24025v.m70756h(c4212y.m19388H());
        if ("audio/mpeg".equals(strM70756h) || "audio/vnd.dts".equals(strM70756h) || "audio/vnd.dts.hd".equals(strM70756h)) {
            return new b(strM70756h, null, -1L, -1L);
        }
        c4212y.m19402V(4);
        long jM19390J = c4212y.m19390J();
        long jM19390J2 = c4212y.m19390J();
        c4212y.m19402V(1);
        int iM213232l = m213232l(c4212y);
        long j14 = jM19390J2;
        byte[] bArr = new byte[iM213232l];
        c4212y.m19415l(bArr, 0, iM213232l);
        if (j14 <= 0) {
            j14 = -1;
        }
        return new b(strM70756h, bArr, j14, jM19390J > 0 ? jM19390J : -1L);
    }

    /* renamed from: l */
    public static int m213232l(C4212y c4212y) {
        int iM19388H = c4212y.m19388H();
        int i14 = iM19388H & 127;
        while ((iM19388H & 128) == 128) {
            iM19388H = c4212y.m19388H();
            i14 = (i14 << 7) | (iM19388H & 127);
        }
        return i14;
    }

    /* renamed from: m */
    public static int m213233m(C4212y c4212y) {
        c4212y.m19401U(16);
        return c4212y.m19420q();
    }

    /* renamed from: n */
    public static Metadata m213234n(C4212y c4212y, int i14) {
        c4212y.m19402V(8);
        ArrayList arrayList = new ArrayList();
        while (c4212y.m19409f() < i14) {
            Metadata.Entry entryM213312c = C67938h.m213312c(c4212y);
            if (entryM213312c != null) {
                arrayList.add(entryM213312c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: o */
    public static Pair<Long, String> m213235o(C4212y c4212y) {
        c4212y.m19401U(8);
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        c4212y.m19402V(iM213210c == 0 ? 8 : 16);
        long jM19390J = c4212y.m19390J();
        c4212y.m19402V(iM213210c == 0 ? 4 : 8);
        int iM19394N = c4212y.m19394N();
        return Pair.create(Long.valueOf(jM19390J), "" + ((char) (((iM19394N >> 10) & 31) + 96)) + ((char) (((iM19394N >> 5) & 31) + 96)) + ((char) ((iM19394N & 31) + 96)));
    }

    /* renamed from: p */
    public static Metadata m213236p(AbstractC67931a.a aVar) {
        AbstractC67931a.b bVarM213214g = aVar.m213214g(1751411826);
        AbstractC67931a.b bVarM213214g2 = aVar.m213214g(1801812339);
        AbstractC67931a.b bVarM213214g3 = aVar.m213214g(1768715124);
        if (bVarM213214g == null || bVarM213214g2 == null || bVarM213214g3 == null || m213233m(bVarM213214g.f271565b) != 1835299937) {
            return null;
        }
        C4212y c4212y = bVarM213214g2.f271565b;
        c4212y.m19401U(12);
        int iM19420q = c4212y.m19420q();
        String[] strArr = new String[iM19420q];
        for (int i14 = 0; i14 < iM19420q; i14++) {
            int iM19420q2 = c4212y.m19420q();
            c4212y.m19402V(4);
            strArr[i14] = c4212y.m19385E(iM19420q2 - 8);
        }
        C4212y c4212y2 = bVarM213214g3.f271565b;
        c4212y2.m19401U(8);
        ArrayList arrayList = new ArrayList();
        while (c4212y2.m19404a() > 8) {
            int iM19409f = c4212y2.m19409f();
            int iM19420q3 = c4212y2.m19420q();
            int iM19420q4 = c4212y2.m19420q() - 1;
            if (iM19420q4 < 0 || iM19420q4 >= iM19420q) {
                C4203p.m19342h("AtomParsers", "Skipped metadata with unknown key index: " + iM19420q4);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryM213315f = C67938h.m213315f(c4212y2, iM19409f + iM19420q3, strArr[iM19420q4]);
                if (mdtaMetadataEntryM213315f != null) {
                    arrayList.add(mdtaMetadataEntryM213315f);
                }
            }
            c4212y2.m19401U(iM19409f + iM19420q3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: q */
    public static void m213237q(C4212y c4212y, int i14, int i15, int i16, d dVar) {
        c4212y.m19401U(i15 + 16);
        if (i14 == 1835365492) {
            c4212y.m19382B();
            String strM19382B = c4212y.m19382B();
            if (strM19382B != null) {
                dVar.f271581b = new C4165a.b().m18918V(i16).m18931i0(strM19382B).m18904H();
            }
        }
    }

    /* renamed from: r */
    public static Mp4TimestampData m213238r(C4212y c4212y) {
        long jM19381A;
        long jM19381A2;
        c4212y.m19401U(8);
        if (AbstractC67931a.m213210c(c4212y.m19420q()) == 0) {
            jM19381A = c4212y.m19390J();
            jM19381A2 = c4212y.m19390J();
        } else {
            jM19381A = c4212y.m19381A();
            jM19381A2 = c4212y.m19381A();
        }
        return new Mp4TimestampData(jM19381A, jM19381A2, c4212y.m19390J());
    }

    /* renamed from: s */
    public static float m213239s(C4212y c4212y, int i14) {
        c4212y.m19401U(i14 + 8);
        return c4212y.m19392L() / c4212y.m19392L();
    }

    /* renamed from: t */
    public static byte[] m213240t(C4212y c4212y, int i14, int i15) {
        int i16 = i14 + 8;
        while (i16 - i14 < i15) {
            c4212y.m19401U(i16);
            int iM19420q = c4212y.m19420q();
            if (c4212y.m19420q() == 1886547818) {
                return Arrays.copyOfRange(c4212y.m19408e(), i16, iM19420q + i16);
            }
            i16 += iM19420q;
        }
        return null;
    }

    /* renamed from: u */
    public static Pair<Integer, C67947q> m213241u(C4212y c4212y, int i14, int i15) throws ParserException {
        Pair<Integer, C67947q> pairM213229i;
        int iM19409f = c4212y.m19409f();
        while (iM19409f - i14 < i15) {
            c4212y.m19401U(iM19409f);
            int iM19420q = c4212y.m19420q();
            C6096t.m27053a(iM19420q > 0, "childAtomSize must be positive");
            if (c4212y.m19420q() == 1936289382 && (pairM213229i = m213229i(c4212y, iM19409f, iM19420q)) != null) {
                return pairM213229i;
            }
            iM19409f += iM19420q;
        }
        return null;
    }

    /* renamed from: v */
    public static C67947q m213242v(C4212y c4212y, int i14, int i15, String str) {
        int i16;
        int i17;
        int i18 = i14 + 8;
        while (true) {
            byte[] bArr = null;
            if (i18 - i14 >= i15) {
                return null;
            }
            c4212y.m19401U(i18);
            int iM19420q = c4212y.m19420q();
            if (c4212y.m19420q() == 1952804451) {
                int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
                c4212y.m19402V(1);
                if (iM213210c == 0) {
                    c4212y.m19402V(1);
                    i17 = 0;
                    i16 = 0;
                } else {
                    int iM19388H = c4212y.m19388H();
                    i16 = iM19388H & 15;
                    i17 = (iM19388H & 240) >> 4;
                }
                boolean z14 = c4212y.m19388H() == 1;
                int iM19388H2 = c4212y.m19388H();
                byte[] bArr2 = new byte[16];
                c4212y.m19415l(bArr2, 0, 16);
                if (z14 && iM19388H2 == 0) {
                    int iM19388H3 = c4212y.m19388H();
                    bArr = new byte[iM19388H3];
                    c4212y.m19415l(bArr, 0, iM19388H3);
                }
                return new C67947q(z14, str, iM19388H2, bArr2, i17, i16, bArr);
            }
            i18 += iM19420q;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027d  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v23, types: [boolean] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p597s6.C67949s m213243w(p597s6.C67946p r36, p597s6.AbstractC67931a.a r37, p037b6.C6064c0 r38) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 1261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p597s6.C67932b.m213243w(s6.p, s6.a$a, b6.c0):s6.s");
    }

    /* renamed from: x */
    public static d m213244x(C4212y c4212y, int i14, int i15, String str, DrmInitData drmInitData, boolean z14) throws ParserException {
        c4212y.m19401U(12);
        int iM19420q = c4212y.m19420q();
        d dVar = new d(iM19420q);
        int i16 = 0;
        while (i16 < iM19420q) {
            int iM19409f = c4212y.m19409f();
            int iM19420q2 = c4212y.m19420q();
            C6096t.m27053a(iM19420q2 > 0, "childAtomSize must be positive");
            int iM19420q3 = c4212y.m19420q();
            if (iM19420q3 == 1635148593 || iM19420q3 == 1635148595 || iM19420q3 == 1701733238 || iM19420q3 == 1831958048 || iM19420q3 == 1836070006 || iM19420q3 == 1752589105 || iM19420q3 == 1751479857 || iM19420q3 == 1932670515 || iM19420q3 == 1211250227 || iM19420q3 == 1987063864 || iM19420q3 == 1987063865 || iM19420q3 == 1635135537 || iM19420q3 == 1685479798 || iM19420q3 == 1685479729 || iM19420q3 == 1685481573 || iM19420q3 == 1685481521) {
                d dVar2 = dVar;
                int i17 = i16;
                m213219E(c4212y, iM19420q3, iM19409f, iM19420q2, i14, i15, drmInitData, dVar2, i17);
                dVar = dVar2;
                i16 = i17;
            } else if (iM19420q3 == 1836069985 || iM19420q3 == 1701733217 || iM19420q3 == 1633889587 || iM19420q3 == 1700998451 || iM19420q3 == 1633889588 || iM19420q3 == 1835823201 || iM19420q3 == 1685353315 || iM19420q3 == 1685353317 || iM19420q3 == 1685353320 || iM19420q3 == 1685353324 || iM19420q3 == 1685353336 || iM19420q3 == 1935764850 || iM19420q3 == 1935767394 || iM19420q3 == 1819304813 || iM19420q3 == 1936684916 || iM19420q3 == 1953984371 || iM19420q3 == 778924082 || iM19420q3 == 778924083 || iM19420q3 == 1835557169 || iM19420q3 == 1835560241 || iM19420q3 == 1634492771 || iM19420q3 == 1634492791 || iM19420q3 == 1970037111 || iM19420q3 == 1332770163 || iM19420q3 == 1716281667) {
                d dVar3 = dVar;
                m213227g(c4212y, iM19420q3, iM19409f, iM19420q2, i14, str, z14, drmInitData, dVar3, i16);
                dVar = dVar3;
            } else if (iM19420q3 == 1414810956 || iM19420q3 == 1954034535 || iM19420q3 == 2004251764 || iM19420q3 == 1937010800 || iM19420q3 == 1664495672) {
                m213245y(c4212y, iM19420q3, iM19409f, iM19420q2, i14, str, dVar);
            } else if (iM19420q3 == 1835365492) {
                m213237q(c4212y, iM19420q3, iM19409f, i14, dVar);
            } else if (iM19420q3 == 1667329389) {
                dVar.f271581b = new C4165a.b().m18918V(i14).m18931i0("application/x-camera-motion").m18904H();
            }
            c4212y.m19401U(iM19409f + iM19420q2);
            i16++;
        }
        return dVar;
    }

    /* renamed from: y */
    public static void m213245y(C4212y c4212y, int i14, int i15, int i16, int i17, String str, d dVar) {
        c4212y.m19401U(i15 + 16);
        String str2 = "application/ttml+xml";
        AbstractC55507l0 abstractC55507l0M172889B = null;
        long j14 = Long.MAX_VALUE;
        if (i14 != 1414810956) {
            if (i14 == 1954034535) {
                int i18 = i16 - 16;
                byte[] bArr = new byte[i18];
                c4212y.m19415l(bArr, 0, i18);
                abstractC55507l0M172889B = AbstractC55507l0.m172889B(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i14 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i14 == 1937010800) {
                j14 = 0;
            } else {
                if (i14 != 1664495672) {
                    throw new IllegalStateException();
                }
                dVar.f271583d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        dVar.f271581b = new C4165a.b().m18918V(i17).m18931i0(str2).m18922Z(str).m18935m0(j14).m18920X(abstractC55507l0M172889B).m18904H();
    }

    /* renamed from: z */
    public static g m213246z(C4212y c4212y) {
        long j14;
        c4212y.m19401U(8);
        int iM213210c = AbstractC67931a.m213210c(c4212y.m19420q());
        c4212y.m19402V(iM213210c == 0 ? 8 : 16);
        int iM19420q = c4212y.m19420q();
        c4212y.m19402V(4);
        int iM19409f = c4212y.m19409f();
        int i14 = iM213210c == 0 ? 4 : 8;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            j14 = -9223372036854775807L;
            if (i16 >= i14) {
                c4212y.m19402V(i14);
                break;
            }
            if (c4212y.m19408e()[iM19409f + i16] != -1) {
                long jM19390J = iM213210c == 0 ? c4212y.m19390J() : c4212y.m19393M();
                if (jM19390J != 0) {
                    j14 = jM19390J;
                }
            } else {
                i16++;
            }
        }
        c4212y.m19402V(16);
        int iM19420q2 = c4212y.m19420q();
        int iM19420q3 = c4212y.m19420q();
        c4212y.m19402V(4);
        int iM19420q4 = c4212y.m19420q();
        int iM19420q5 = c4212y.m19420q();
        if (iM19420q2 == 0 && iM19420q3 == 65536 && iM19420q4 == -65536 && iM19420q5 == 0) {
            i15 = 90;
        } else if (iM19420q2 == 0 && iM19420q3 == -65536 && iM19420q4 == 65536 && iM19420q5 == 0) {
            i15 = 270;
        } else if (iM19420q2 == -65536 && iM19420q3 == 0 && iM19420q4 == 0 && iM19420q5 == -65536) {
            i15 = 180;
        }
        return new g(iM19420q, j14, i15);
    }
}
