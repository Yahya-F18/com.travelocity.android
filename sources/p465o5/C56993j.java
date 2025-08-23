package p465o5;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4189g0;
import androidx.media3.common.util.C4212y;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import mm3.C52594c;
import nm3.AbstractC55507l0;
import okhttp3.internal.http2.Http2;
import p037b6.C6075i;
import p037b6.InterfaceC6093r;
import p336j5.C36136e;
import p336j5.C36137f;
import p425m5.C46288v3;
import p441n6.C53725b;
import p465o5.C56989f;
import p663v5.AbstractC77266d;
import p765y5.C84845f;

/* compiled from: HlsMediaChunk.java */
/* renamed from: o5.j */
/* loaded from: classes.dex */
public final class C56993j extends AbstractC77266d {

    /* renamed from: N */
    public static final AtomicInteger f225812N = new AtomicInteger();

    /* renamed from: A */
    public final boolean f225813A;

    /* renamed from: B */
    public final boolean f225814B;

    /* renamed from: C */
    public final C46288v3 f225815C;

    /* renamed from: D */
    public final long f225816D;

    /* renamed from: E */
    public InterfaceC56994k f225817E;

    /* renamed from: F */
    public C57001r f225818F;

    /* renamed from: G */
    public int f225819G;

    /* renamed from: H */
    public boolean f225820H;

    /* renamed from: I */
    public volatile boolean f225821I;

    /* renamed from: J */
    public boolean f225822J;

    /* renamed from: K */
    public AbstractC55507l0<Integer> f225823K;

    /* renamed from: L */
    public boolean f225824L;

    /* renamed from: M */
    public boolean f225825M;

    /* renamed from: k */
    public final int f225826k;

    /* renamed from: l */
    public final int f225827l;

    /* renamed from: m */
    public final Uri f225828m;

    /* renamed from: n */
    public final boolean f225829n;

    /* renamed from: o */
    public final int f225830o;

    /* renamed from: p */
    public final InterfaceC4223a f225831p;

    /* renamed from: q */
    public final C36137f f225832q;

    /* renamed from: r */
    public final InterfaceC56994k f225833r;

    /* renamed from: s */
    public final boolean f225834s;

    /* renamed from: t */
    public final boolean f225835t;

    /* renamed from: u */
    public final C4185e0 f225836u;

    /* renamed from: v */
    public final InterfaceC56991h f225837v;

    /* renamed from: w */
    public final List<C4165a> f225838w;

    /* renamed from: x */
    public final DrmInitData f225839x;

    /* renamed from: y */
    public final C53725b f225840y;

    /* renamed from: z */
    public final C4212y f225841z;

    public C56993j(InterfaceC56991h interfaceC56991h, InterfaceC4223a interfaceC4223a, C36137f c36137f, C4165a c4165a, boolean z14, InterfaceC4223a interfaceC4223a2, C36137f c36137f2, boolean z15, Uri uri, List<C4165a> list, int i14, Object obj, long j14, long j15, long j16, int i15, boolean z16, int i16, boolean z17, boolean z18, C4185e0 c4185e0, long j17, DrmInitData drmInitData, InterfaceC56994k interfaceC56994k, C53725b c53725b, C4212y c4212y, boolean z19, C46288v3 c46288v3) {
        super(interfaceC4223a, c36137f, c4165a, i14, obj, j14, j15, j16);
        this.f225813A = z14;
        this.f225830o = i15;
        this.f225825M = z16;
        this.f225827l = i16;
        this.f225832q = c36137f2;
        this.f225831p = interfaceC4223a2;
        this.f225820H = c36137f2 != null;
        this.f225814B = z15;
        this.f225828m = uri;
        this.f225834s = z18;
        this.f225836u = c4185e0;
        this.f225816D = j17;
        this.f225835t = z17;
        this.f225837v = interfaceC56991h;
        this.f225838w = list;
        this.f225839x = drmInitData;
        this.f225833r = interfaceC56994k;
        this.f225840y = c53725b;
        this.f225841z = c4212y;
        this.f225829n = z19;
        this.f225815C = c46288v3;
        this.f225823K = AbstractC55507l0.m172888A();
        this.f225826k = f225812N.getAndIncrement();
    }

    /* renamed from: g */
    public static InterfaceC4223a m177706g(InterfaceC4223a interfaceC4223a, byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return interfaceC4223a;
        }
        C4176a.m19074e(bArr2);
        return new C56984a(interfaceC4223a, bArr, bArr2);
    }

    /* renamed from: h */
    public static C56993j m177707h(InterfaceC56991h interfaceC56991h, InterfaceC4223a interfaceC4223a, C4165a c4165a, long j14, C4361b c4361b, C56989f.e eVar, Uri uri, List<C4165a> list, int i14, Object obj, boolean z14, C57002s c57002s, long j15, C56993j c56993j, byte[] bArr, byte[] bArr2, boolean z15, C46288v3 c46288v3, C84845f.a aVar) {
        boolean z16;
        InterfaceC4223a interfaceC4223aM177706g;
        C36137f c36137fM108191a;
        boolean z17;
        Uri uri2;
        C53725b c53725b;
        C4212y c4212y;
        InterfaceC56994k interfaceC56994k;
        C4361b.e eVar2 = eVar.f225805a;
        C36137f c36137fM108191a2 = new C36137f.b().m108199i(C4189g0.m19156d(c4361b.f236310a, eVar2.f24088d)).m108198h(eVar2.f24096l).m108197g(eVar2.f24097m).m108192b(eVar.f225808d ? 8 : 0).m108191a();
        boolean z18 = bArr != null;
        InterfaceC4223a interfaceC4223aM177706g2 = m177706g(interfaceC4223a, bArr, z18 ? m177708j((String) C4176a.m19074e(eVar2.f24095k)) : null);
        C4361b.d dVar = eVar2.f24089e;
        if (dVar != null) {
            boolean z19 = bArr2 != null;
            byte[] bArrM177708j = z19 ? m177708j((String) C4176a.m19074e(dVar.f24095k)) : null;
            z16 = true;
            c36137fM108191a = new C36137f.b().m108199i(C4189g0.m19156d(c4361b.f236310a, dVar.f24088d)).m108198h(dVar.f24096l).m108197g(dVar.f24097m).m108191a();
            interfaceC4223aM177706g = m177706g(interfaceC4223a, bArr2, bArrM177708j);
            z17 = z19;
        } else {
            z16 = true;
            interfaceC4223aM177706g = null;
            c36137fM108191a = null;
            z17 = false;
        }
        long j16 = j14 + eVar2.f24092h;
        long j17 = j16 + eVar2.f24090f;
        int i15 = c4361b.f24068j + eVar2.f24091g;
        if (c56993j != null) {
            C36137f c36137f = c56993j.f225832q;
            boolean z24 = (c36137fM108191a == c36137f || (c36137fM108191a != null && c36137f != null && c36137fM108191a.f138663a.equals(c36137f.f138663a) && c36137fM108191a.f138669g == c56993j.f225832q.f138669g)) ? z16 : false;
            uri2 = uri;
            boolean z25 = (uri2.equals(c56993j.f225828m) && c56993j.f225822J) ? z16 : false;
            c53725b = c56993j.f225840y;
            c4212y = c56993j.f225841z;
            interfaceC56994k = (z24 && z25 && !c56993j.f225824L && c56993j.f225827l == i15) ? c56993j.f225817E : null;
        } else {
            uri2 = uri;
            c53725b = new C53725b();
            c4212y = new C4212y(10);
            interfaceC56994k = null;
        }
        return new C56993j(interfaceC56991h, interfaceC4223aM177706g2, c36137fM108191a2, c4165a, z18, interfaceC4223aM177706g, c36137fM108191a, z17, uri2, list, i14, obj, j16, j17, eVar.f225806b, eVar.f225807c, !eVar.f225808d, i15, eVar2.f24098n, z14, c57002s.m177800a(i15), j15, eVar2.f24093i, interfaceC56994k, c53725b, c4212y, z15, c46288v3);
    }

    /* renamed from: j */
    public static byte[] m177708j(String str) {
        if (C52594c.m165221e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* renamed from: n */
    public static boolean m177709n(C56989f.e eVar, C4361b c4361b) {
        C4361b.e eVar2 = eVar.f225805a;
        if (!(eVar2 instanceof C4361b.b)) {
            return c4361b.f236312c;
        }
        if (((C4361b.b) eVar2).f24081o) {
            return true;
        }
        return eVar.f225807c == 0 && c4361b.f236312c;
    }

    /* renamed from: v */
    public static boolean m177710v(C56993j c56993j, Uri uri, C4361b c4361b, C56989f.e eVar, long j14) {
        if (c56993j == null) {
            return false;
        }
        if (uri.equals(c56993j.f225828m) && c56993j.f225822J) {
            return false;
        }
        return !m177709n(eVar, c4361b) || j14 + eVar.f225805a.f24092h < c56993j.f313982h;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
    /* renamed from: b */
    public void mo21263b() {
        this.f225821I = true;
    }

    /* renamed from: i */
    public final void m177711i(InterfaceC4223a interfaceC4223a, C36137f c36137f, boolean z14, boolean z15) throws IOException {
        C36137f c36137fM108189e;
        long position;
        long j14;
        if (z14) {
            z = this.f225819G != 0;
            c36137fM108189e = c36137f;
        } else {
            c36137fM108189e = c36137f.m108189e(this.f225819G);
        }
        try {
            C6075i c6075iM177720t = m177720t(interfaceC4223a, c36137fM108189e, z15);
            if (z) {
                c6075iM177720t.mo26888m(this.f225819G);
            }
            while (!this.f225821I && this.f225817E.mo177654a(c6075iM177720t)) {
                try {
                    try {
                    } catch (EOFException e14) {
                        if ((this.f313978d.f22769e & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            throw e14;
                        }
                        this.f225817E.mo177656c();
                        position = c6075iM177720t.getPosition();
                        j14 = c36137f.f138669g;
                    }
                } catch (Throwable th4) {
                    this.f225819G = (int) (c6075iM177720t.getPosition() - c36137f.f138669g);
                    throw th4;
                }
            }
            position = c6075iM177720t.getPosition();
            j14 = c36137f.f138669g;
            this.f225819G = (int) (position - j14);
        } finally {
            C36136e.m108184a(interfaceC4223a);
        }
    }

    /* renamed from: k */
    public int m177712k(int i14) {
        C4176a.m19076g(!this.f225829n);
        if (i14 >= this.f225823K.size()) {
            return 0;
        }
        return this.f225823K.get(i14).intValue();
    }

    /* renamed from: l */
    public void m177713l(C57001r c57001r, AbstractC55507l0<Integer> abstractC55507l0) {
        this.f225818F = c57001r;
        this.f225823K = abstractC55507l0;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
    public void load() throws IOException {
        InterfaceC56994k interfaceC56994k;
        C4176a.m19074e(this.f225818F);
        if (this.f225817E == null && (interfaceC56994k = this.f225833r) != null && interfaceC56994k.mo177657d()) {
            this.f225817E = this.f225833r;
            this.f225820H = false;
        }
        m177718r();
        if (this.f225821I) {
            return;
        }
        if (!this.f225835t) {
            m177717q();
        }
        this.f225822J = !this.f225821I;
    }

    /* renamed from: m */
    public void m177714m() {
        this.f225824L = true;
    }

    /* renamed from: o */
    public boolean m177715o() {
        return this.f225822J;
    }

    /* renamed from: p */
    public boolean m177716p() {
        return this.f225825M;
    }

    /* renamed from: q */
    public final void m177717q() throws IOException {
        m177711i(this.f313983i, this.f313976b, this.f225813A, true);
    }

    /* renamed from: r */
    public final void m177718r() throws IOException {
        if (this.f225820H) {
            C4176a.m19074e(this.f225831p);
            C4176a.m19074e(this.f225832q);
            m177711i(this.f225831p, this.f225832q, this.f225814B, false);
            this.f225819G = 0;
            this.f225820H = false;
        }
    }

    /* renamed from: s */
    public final long m177719s(InterfaceC6093r interfaceC6093r) throws Throwable {
        interfaceC6093r.mo26885j();
        try {
            this.f225841z.m19397Q(10);
            interfaceC6093r.mo26883h(this.f225841z.m19408e(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f225841z.m19391K() != 4801587) {
            return -9223372036854775807L;
        }
        this.f225841z.m19402V(3);
        int iM19387G = this.f225841z.m19387G();
        int i14 = iM19387G + 10;
        if (i14 > this.f225841z.m19405b()) {
            byte[] bArrM19408e = this.f225841z.m19408e();
            this.f225841z.m19397Q(i14);
            System.arraycopy(bArrM19408e, 0, this.f225841z.m19408e(), 0, 10);
        }
        interfaceC6093r.mo26883h(this.f225841z.m19408e(), 10, iM19387G);
        Metadata metadataM168408e = this.f225840y.m168408e(this.f225841z.m19408e(), iM19387G);
        if (metadataM168408e == null) {
            return -9223372036854775807L;
        }
        int iM18845e = metadataM168408e.m18845e();
        for (int i15 = 0; i15 < iM18845e; i15++) {
            Metadata.Entry entryM18844d = metadataM168408e.m18844d(i15);
            if (entryM18844d instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entryM18844d;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f25108e)) {
                    System.arraycopy(privFrame.f25109f, 0, this.f225841z.m19408e(), 0, 8);
                    this.f225841z.m19401U(0);
                    this.f225841z.m19400T(8);
                    return this.f225841z.m19381A() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: t */
    public final C6075i m177720t(InterfaceC4223a interfaceC4223a, C36137f c36137f, boolean z14) throws Throwable {
        InterfaceC56994k interfaceC56994kMo177669d;
        long jMo19440a = interfaceC4223a.mo19440a(c36137f);
        if (z14) {
            try {
                this.f225836u.m19140j(this.f225834s, this.f313981g, this.f225816D);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e14) {
                throw new IOException(e14);
            }
        }
        C6075i c6075i = new C6075i(interfaceC4223a, c36137f.f138669g, jMo19440a);
        if (this.f225817E == null) {
            long jM177719s = m177719s(c6075i);
            c6075i.mo26885j();
            InterfaceC56994k interfaceC56994k = this.f225833r;
            if (interfaceC56994k != null) {
                interfaceC56994kMo177669d = interfaceC56994k.mo177659f();
            } else {
                interfaceC56994kMo177669d = this.f225837v.mo177669d(c36137f.f138663a, this.f313978d, this.f225838w, this.f225836u, interfaceC4223a.mo19451c(), c6075i, this.f225815C);
                c6075i = c6075i;
            }
            this.f225817E = interfaceC56994kMo177669d;
            if (interfaceC56994kMo177669d.mo177658e()) {
                this.f225818F.m177784m0(jM177719s != -9223372036854775807L ? this.f225836u.m19133b(jM177719s) : this.f313981g);
            } else {
                this.f225818F.m177784m0(0L);
            }
            this.f225818F.m177768Y();
            this.f225817E.mo177655b(this.f225818F);
        }
        this.f225818F.m177780j0(this.f225839x);
        return c6075i;
    }

    /* renamed from: u */
    public void m177721u() {
        this.f225825M = true;
    }
}
