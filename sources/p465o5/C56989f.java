package p465o5;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4189g0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import nm3.AbstractC55507l0;
import nm3.C55528s0;
import okhttp3.internal.http2.Http2;
import p200e5.C24000c0;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;
import p425m5.C46288v3;
import p663v5.AbstractC77263a;
import p663v5.AbstractC77264b;
import p663v5.AbstractC77265c;
import p663v5.AbstractC77266d;
import p663v5.InterfaceC77267e;
import p728x5.AbstractC81577c;
import p728x5.InterfaceC81602y;
import p765y5.C84844e;
import p765y5.C84845f;
import qm3.C62655e;

/* compiled from: HlsChunkSource.java */
/* renamed from: o5.f */
/* loaded from: classes.dex */
public class C56989f {

    /* renamed from: a */
    public final InterfaceC56991h f225776a;

    /* renamed from: b */
    public final InterfaceC4223a f225777b;

    /* renamed from: c */
    public final InterfaceC4223a f225778c;

    /* renamed from: d */
    public final C57002s f225779d;

    /* renamed from: e */
    public final Uri[] f225780e;

    /* renamed from: f */
    public final C4165a[] f225781f;

    /* renamed from: g */
    public final HlsPlaylistTracker f225782g;

    /* renamed from: h */
    public final C24000c0 f225783h;

    /* renamed from: i */
    public final List<C4165a> f225784i;

    /* renamed from: k */
    public final C46288v3 f225786k;

    /* renamed from: l */
    public final long f225787l;

    /* renamed from: m */
    public boolean f225788m;

    /* renamed from: o */
    public IOException f225790o;

    /* renamed from: p */
    public Uri f225791p;

    /* renamed from: q */
    public boolean f225792q;

    /* renamed from: r */
    public InterfaceC81602y f225793r;

    /* renamed from: t */
    public boolean f225795t;

    /* renamed from: u */
    public long f225796u = -9223372036854775807L;

    /* renamed from: j */
    public final C56988e f225785j = new C56988e(4);

    /* renamed from: n */
    public byte[] f225789n = C4197k0.f23025f;

    /* renamed from: s */
    public long f225794s = -9223372036854775807L;

    /* compiled from: HlsChunkSource.java */
    /* renamed from: o5.f$a */
    public static final class a extends AbstractC77265c {

        /* renamed from: l */
        public byte[] f225797l;

        public a(InterfaceC4223a interfaceC4223a, C36137f c36137f, C4165a c4165a, int i14, Object obj, byte[] bArr) {
            super(interfaceC4223a, c36137f, 3, c4165a, i14, obj, bArr);
        }

        @Override // p663v5.AbstractC77265c
        /* renamed from: f */
        public void mo177701f(byte[] bArr, int i14) {
            this.f225797l = Arrays.copyOf(bArr, i14);
        }

        /* renamed from: i */
        public byte[] m177702i() {
            return this.f225797l;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: o5.f$b */
    public static final class b {

        /* renamed from: a */
        public AbstractC77264b f225798a;

        /* renamed from: b */
        public boolean f225799b;

        /* renamed from: c */
        public Uri f225800c;

        public b() {
            m177703a();
        }

        /* renamed from: a */
        public void m177703a() {
            this.f225798a = null;
            this.f225799b = false;
            this.f225800c = null;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: o5.f$c */
    public static final class c extends AbstractC77263a {

        /* renamed from: e */
        public final List<C4361b.e> f225801e;

        /* renamed from: f */
        public final long f225802f;

        /* renamed from: g */
        public final String f225803g;

        public c(String str, long j14, List<C4361b.e> list) {
            super(0L, list.size() - 1);
            this.f225803g = str;
            this.f225802f = j14;
            this.f225801e = list;
        }

        @Override // p663v5.InterfaceC77267e
        /* renamed from: a */
        public long mo177704a() {
            m242522c();
            C4361b.e eVar = this.f225801e.get((int) m242523d());
            return this.f225802f + eVar.f24092h + eVar.f24090f;
        }

        @Override // p663v5.InterfaceC77267e
        /* renamed from: b */
        public long mo177705b() {
            m242522c();
            return this.f225802f + this.f225801e.get((int) m242523d()).f24092h;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: o5.f$d */
    public static final class d extends AbstractC81577c {

        /* renamed from: h */
        public int f225804h;

        public d(C24000c0 c24000c0, int[] iArr) {
            super(c24000c0, iArr);
            this.f225804h = m258307v(c24000c0.m70547a(iArr[0]));
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: b */
        public int mo21187b() {
            return this.f225804h;
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: p */
        public void mo21201p(long j14, long j15, long j16, List<? extends AbstractC77266d> list, InterfaceC77267e[] interfaceC77267eArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (mo21186a(this.f225804h, jElapsedRealtime)) {
                for (int i14 = this.f337207b - 1; i14 >= 0; i14--) {
                    if (!mo21186a(i14, jElapsedRealtime)) {
                        this.f225804h = i14;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: r */
        public Object mo21203r() {
            return null;
        }

        @Override // p728x5.InterfaceC81602y
        /* renamed from: t */
        public int mo21205t() {
            return 0;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* renamed from: o5.f$e */
    public static final class e {

        /* renamed from: a */
        public final C4361b.e f225805a;

        /* renamed from: b */
        public final long f225806b;

        /* renamed from: c */
        public final int f225807c;

        /* renamed from: d */
        public final boolean f225808d;

        public e(C4361b.e eVar, long j14, int i14) {
            this.f225805a = eVar;
            this.f225806b = j14;
            this.f225807c = i14;
            this.f225808d = (eVar instanceof C4361b.b) && ((C4361b.b) eVar).f24082p;
        }
    }

    public C56989f(InterfaceC56991h interfaceC56991h, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, C4165a[] c4165aArr, InterfaceC56990g interfaceC56990g, InterfaceC36146o interfaceC36146o, C57002s c57002s, long j14, List<C4165a> list, C46288v3 c46288v3, C84844e c84844e) {
        this.f225776a = interfaceC56991h;
        this.f225782g = hlsPlaylistTracker;
        this.f225780e = uriArr;
        this.f225781f = c4165aArr;
        this.f225779d = c57002s;
        this.f225787l = j14;
        this.f225784i = list;
        this.f225786k = c46288v3;
        InterfaceC4223a interfaceC4223aMo177660a = interfaceC56990g.mo177660a(1);
        this.f225777b = interfaceC4223aMo177660a;
        if (interfaceC36146o != null) {
            interfaceC4223aMo177660a.mo19452d(interfaceC36146o);
        }
        this.f225778c = interfaceC56990g.mo177660a(3);
        this.f225783h = new C24000c0(c4165aArr);
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < uriArr.length; i14++) {
            if ((c4165aArr[i14].f22769e & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                arrayList.add(Integer.valueOf(i14));
            }
        }
        this.f225793r = new d(this.f225783h, C62655e.m194987k(arrayList));
    }

    /* renamed from: d */
    public static Uri m177677d(C4361b c4361b, C4361b.e eVar) {
        String str;
        if (eVar == null || (str = eVar.f24094j) == null) {
            return null;
        }
        return C4189g0.m19156d(c4361b.f236310a, str);
    }

    /* renamed from: g */
    public static e m177678g(C4361b c4361b, long j14, int i14) {
        int i15 = (int) (j14 - c4361b.f24069k);
        if (i15 == c4361b.f24076r.size()) {
            if (i14 == -1) {
                i14 = 0;
            }
            if (i14 < c4361b.f24077s.size()) {
                return new e(c4361b.f24077s.get(i14), j14, i14);
            }
            return null;
        }
        C4361b.d dVar = c4361b.f24076r.get(i15);
        if (i14 == -1) {
            return new e(dVar, j14, -1);
        }
        if (i14 < dVar.f24087p.size()) {
            return new e(dVar.f24087p.get(i14), j14, i14);
        }
        int i16 = i15 + 1;
        if (i16 < c4361b.f24076r.size()) {
            return new e(c4361b.f24076r.get(i16), j14 + 1, -1);
        }
        if (c4361b.f24077s.isEmpty()) {
            return null;
        }
        return new e(c4361b.f24077s.get(0), j14 + 1, 0);
    }

    /* renamed from: i */
    public static List<C4361b.e> m177679i(C4361b c4361b, long j14, int i14) {
        int i15 = (int) (j14 - c4361b.f24069k);
        if (i15 < 0 || c4361b.f24076r.size() < i15) {
            return AbstractC55507l0.m172888A();
        }
        ArrayList arrayList = new ArrayList();
        if (i15 < c4361b.f24076r.size()) {
            if (i14 != -1) {
                C4361b.d dVar = c4361b.f24076r.get(i15);
                if (i14 == 0) {
                    arrayList.add(dVar);
                } else if (i14 < dVar.f24087p.size()) {
                    List<C4361b.b> list = dVar.f24087p;
                    arrayList.addAll(list.subList(i14, list.size()));
                }
                i15++;
            }
            List<C4361b.d> list2 = c4361b.f24076r;
            arrayList.addAll(list2.subList(i15, list2.size()));
            i14 = 0;
        }
        if (c4361b.f24072n != -9223372036854775807L) {
            int i16 = i14 != -1 ? i14 : 0;
            if (i16 < c4361b.f24077s.size()) {
                List<C4361b.b> list3 = c4361b.f24077s;
                arrayList.addAll(list3.subList(i16, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public InterfaceC77267e[] m177680a(C56993j c56993j, long j14) {
        int iM70548b = c56993j == null ? -1 : this.f225783h.m70548b(c56993j.f313978d);
        int length = this.f225793r.length();
        InterfaceC77267e[] interfaceC77267eArr = new InterfaceC77267e[length];
        for (int i14 = 0; i14 < length; i14++) {
            int iMo21189d = this.f225793r.mo21189d(i14);
            Uri uri = this.f225780e[iMo21189d];
            if (this.f225782g.mo20465i(uri)) {
                C4361b c4361bMo20469m = this.f225782g.mo20469m(uri, false);
                C4176a.m19074e(c4361bMo20469m);
                long jMo20458a = c4361bMo20469m.f24066h - this.f225782g.mo20458a();
                Pair<Long, Integer> pairM177684f = m177684f(c56993j, iMo21189d != iM70548b, c4361bMo20469m, jMo20458a, j14);
                interfaceC77267eArr[i14] = new c(c4361bMo20469m.f236310a, jMo20458a, m177679i(c4361bMo20469m, ((Long) pairM177684f.first).longValue(), ((Integer) pairM177684f.second).intValue()));
            } else {
                interfaceC77267eArr[i14] = InterfaceC77267e.f313987a;
            }
        }
        return interfaceC77267eArr;
    }

    /* renamed from: b */
    public long m177681b(long j14, C4382m2 c4382m2) {
        int iMo21187b = this.f225793r.mo21187b();
        Uri[] uriArr = this.f225780e;
        C4361b c4361bMo20469m = (iMo21187b >= uriArr.length || iMo21187b == -1) ? null : this.f225782g.mo20469m(uriArr[this.f225793r.mo21196k()], true);
        if (c4361bMo20469m == null || c4361bMo20469m.f24076r.isEmpty() || !c4361bMo20469m.f236312c) {
            return j14;
        }
        long jMo20458a = c4361bMo20469m.f24066h - this.f225782g.mo20458a();
        long j15 = j14 - jMo20458a;
        int iM19251f = C4197k0.m19251f(c4361bMo20469m.f24076r, Long.valueOf(j15), true, true);
        long j16 = c4361bMo20469m.f24076r.get(iM19251f).f24092h;
        return c4382m2.m20627a(j15, j16, iM19251f != c4361bMo20469m.f24076r.size() - 1 ? c4361bMo20469m.f24076r.get(iM19251f + 1).f24092h : j16) + jMo20458a;
    }

    /* renamed from: c */
    public int m177682c(C56993j c56993j) {
        if (c56993j.f225830o == -1) {
            return 1;
        }
        C4361b c4361b = (C4361b) C4176a.m19074e(this.f225782g.mo20469m(this.f225780e[this.f225783h.m70548b(c56993j.f313978d)], false));
        int i14 = (int) (c56993j.f313986j - c4361b.f24069k);
        if (i14 < 0) {
            return 1;
        }
        List<C4361b.b> list = i14 < c4361b.f24076r.size() ? c4361b.f24076r.get(i14).f24087p : c4361b.f24077s;
        if (c56993j.f225830o >= list.size()) {
            return 2;
        }
        C4361b.b bVar = list.get(c56993j.f225830o);
        if (bVar.f24082p) {
            return 0;
        }
        return C4197k0.m19242c(Uri.parse(C4189g0.m19155c(c4361b.f236310a, bVar.f24088d)), c56993j.f313976b.f138663a) ? 1 : 2;
    }

    /* renamed from: e */
    public void m177683e(C4373k1 c4373k1, long j14, List<C56993j> list, boolean z14, b bVar) {
        int i14;
        C4361b c4361b;
        Uri uri;
        int iIntValue;
        C56993j c56993j = list.isEmpty() ? null : (C56993j) C55528s0.m173034e(list);
        int iM70548b = c56993j == null ? -1 : this.f225783h.m70548b(c56993j.f313978d);
        long j15 = c4373k1.f24173a;
        long jMax = j14 - j15;
        long jM177696t = m177696t(j15);
        if (c56993j != null && !this.f225792q) {
            long jM242527c = c56993j.m242527c();
            jMax = Math.max(0L, jMax - jM242527c);
            if (jM177696t != -9223372036854775807L) {
                jM177696t = Math.max(0L, jM177696t - jM242527c);
            }
        }
        this.f225793r.mo21201p(j15, jMax, jM177696t, list, m177680a(c56993j, j14));
        int iMo21196k = this.f225793r.mo21196k();
        boolean z15 = iM70548b != iMo21196k;
        Uri uri2 = this.f225780e[iMo21196k];
        if (!this.f225782g.mo20465i(uri2)) {
            bVar.f225800c = uri2;
            this.f225795t &= uri2.equals(this.f225791p);
            this.f225791p = uri2;
            return;
        }
        C4361b c4361bMo20469m = this.f225782g.mo20469m(uri2, true);
        C4176a.m19074e(c4361bMo20469m);
        this.f225792q = c4361bMo20469m.f236312c;
        m177700x(c4361bMo20469m);
        long jMo20458a = c4361bMo20469m.f24066h - this.f225782g.mo20458a();
        Pair<Long, Integer> pairM177684f = m177684f(c56993j, z15, c4361bMo20469m, jMo20458a, j14);
        long jLongValue = ((Long) pairM177684f.first).longValue();
        int iIntValue2 = ((Integer) pairM177684f.second).intValue();
        int i15 = iM70548b;
        if (jLongValue >= c4361bMo20469m.f24069k || c56993j == null || !z15) {
            i14 = iMo21196k;
            c4361b = c4361bMo20469m;
            uri = uri2;
            iIntValue = iIntValue2;
        } else {
            Uri uri3 = this.f225780e[i15];
            C4361b c4361bMo20469m2 = this.f225782g.mo20469m(uri3, true);
            C4176a.m19074e(c4361bMo20469m2);
            jMo20458a = c4361bMo20469m2.f24066h - this.f225782g.mo20458a();
            Pair<Long, Integer> pairM177684f2 = m177684f(c56993j, false, c4361bMo20469m2, jMo20458a, j14);
            jLongValue = ((Long) pairM177684f2.first).longValue();
            i14 = i15;
            iIntValue = ((Integer) pairM177684f2.second).intValue();
            c4361b = c4361bMo20469m2;
            uri = uri3;
        }
        long j16 = jMo20458a;
        if (jLongValue < c4361b.f24069k) {
            this.f225790o = new BehindLiveWindowException();
            return;
        }
        e eVarM177678g = m177678g(c4361b, jLongValue, iIntValue);
        if (eVarM177678g == null) {
            if (!c4361b.f24073o) {
                bVar.f225800c = uri;
                this.f225795t &= uri.equals(this.f225791p);
                this.f225791p = uri;
                return;
            } else {
                if (z14 || c4361b.f24076r.isEmpty()) {
                    bVar.f225799b = true;
                    return;
                }
                eVarM177678g = new e((C4361b.e) C55528s0.m173034e(c4361b.f24076r), (c4361b.f24069k + c4361b.f24076r.size()) - 1, -1);
            }
        }
        e eVar = eVarM177678g;
        this.f225795t = false;
        this.f225791p = null;
        this.f225796u = SystemClock.elapsedRealtime();
        Uri uriM177677d = m177677d(c4361b, eVar.f225805a.f24089e);
        AbstractC77264b abstractC77264bM177689m = m177689m(uriM177677d, i14, true, null);
        bVar.f225798a = abstractC77264bM177689m;
        if (abstractC77264bM177689m != null) {
            return;
        }
        Uri uriM177677d2 = m177677d(c4361b, eVar.f225805a);
        AbstractC77264b abstractC77264bM177689m2 = m177689m(uriM177677d2, i14, false, null);
        bVar.f225798a = abstractC77264bM177689m2;
        if (abstractC77264bM177689m2 != null) {
            return;
        }
        boolean zM177710v = C56993j.m177710v(c56993j, uri, c4361b, eVar, j16);
        Uri uri4 = uri;
        if (zM177710v && eVar.f225808d) {
            return;
        }
        bVar.f225798a = C56993j.m177707h(this.f225776a, this.f225777b, this.f225781f[i14], j16, c4361b, eVar, uri4, this.f225784i, this.f225793r.mo21205t(), this.f225793r.mo21203r(), this.f225788m, this.f225779d, this.f225787l, c56993j, this.f225785j.m177674a(uriM177677d2), this.f225785j.m177674a(uriM177677d), zM177710v, this.f225786k, null);
    }

    /* renamed from: f */
    public final Pair<Long, Integer> m177684f(C56993j c56993j, boolean z14, C4361b c4361b, long j14, long j15) {
        if (c56993j != null && !z14) {
            if (!c56993j.m177715o()) {
                return new Pair<>(Long.valueOf(c56993j.f313986j), Integer.valueOf(c56993j.f225830o));
            }
            Long lValueOf = Long.valueOf(c56993j.f225830o == -1 ? c56993j.m242532f() : c56993j.f313986j);
            int i14 = c56993j.f225830o;
            return new Pair<>(lValueOf, Integer.valueOf(i14 != -1 ? i14 + 1 : -1));
        }
        long j16 = c4361b.f24079u + j14;
        if (c56993j != null && !this.f225792q) {
            j15 = c56993j.f313981g;
        }
        if (!c4361b.f24073o && j15 >= j16) {
            return new Pair<>(Long.valueOf(c4361b.f24069k + c4361b.f24076r.size()), -1);
        }
        long j17 = j15 - j14;
        int i15 = 0;
        int iM19251f = C4197k0.m19251f(c4361b.f24076r, Long.valueOf(j17), true, !this.f225782g.mo20466j() || c56993j == null);
        long j18 = iM19251f + c4361b.f24069k;
        if (iM19251f >= 0) {
            C4361b.d dVar = c4361b.f24076r.get(iM19251f);
            List<C4361b.b> list = j17 < dVar.f24092h + dVar.f24090f ? dVar.f24087p : c4361b.f24077s;
            while (true) {
                if (i15 >= list.size()) {
                    break;
                }
                C4361b.b bVar = list.get(i15);
                if (j17 >= bVar.f24092h + bVar.f24090f) {
                    i15++;
                } else if (bVar.f24081o) {
                    j18 += list == c4361b.f24077s ? 1L : 0L;
                    i = i15;
                }
            }
        }
        return new Pair<>(Long.valueOf(j18), Integer.valueOf(i));
    }

    /* renamed from: h */
    public int m177685h(long j14, List<? extends AbstractC77266d> list) {
        return (this.f225790o != null || this.f225793r.length() < 2) ? list.size() : this.f225793r.mo21195j(j14, list);
    }

    /* renamed from: j */
    public C24000c0 m177686j() {
        return this.f225783h;
    }

    /* renamed from: k */
    public InterfaceC81602y m177687k() {
        return this.f225793r;
    }

    /* renamed from: l */
    public boolean m177688l() {
        return this.f225792q;
    }

    /* renamed from: m */
    public final AbstractC77264b m177689m(Uri uri, int i14, boolean z14, C84845f.a aVar) {
        if (uri == null) {
            return null;
        }
        byte[] bArrM177676c = this.f225785j.m177676c(uri);
        if (bArrM177676c != null) {
            this.f225785j.m177675b(uri, bArrM177676c);
            return null;
        }
        return new a(this.f225778c, new C36137f.b().m108199i(uri).m108192b(1).m108191a(), this.f225781f[i14], this.f225793r.mo21205t(), this.f225793r.mo21203r(), this.f225789n);
    }

    /* renamed from: n */
    public boolean m177690n(AbstractC77264b abstractC77264b, long j14) {
        InterfaceC81602y interfaceC81602y = this.f225793r;
        return interfaceC81602y.mo21190e(interfaceC81602y.mo21192g(this.f225783h.m70548b(abstractC77264b.f313978d)), j14);
    }

    /* renamed from: o */
    public void m177691o() throws IOException {
        IOException iOException = this.f225790o;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f225791p;
        if (uri == null || !this.f225795t) {
            return;
        }
        this.f225782g.mo20462e(uri);
    }

    /* renamed from: p */
    public boolean m177692p(Uri uri) {
        return C4197k0.m19290s(this.f225780e, uri);
    }

    /* renamed from: q */
    public void m177693q(AbstractC77264b abstractC77264b) {
        if (abstractC77264b instanceof a) {
            a aVar = (a) abstractC77264b;
            this.f225789n = aVar.m242530g();
            this.f225785j.m177675b(aVar.f313976b.f138663a, (byte[]) C4176a.m19074e(aVar.m177702i()));
        }
    }

    /* renamed from: r */
    public boolean m177694r(Uri uri, long j14) {
        int iMo21192g;
        int i14 = 0;
        while (true) {
            Uri[] uriArr = this.f225780e;
            if (i14 >= uriArr.length) {
                i14 = -1;
                break;
            }
            if (uriArr[i14].equals(uri)) {
                break;
            }
            i14++;
        }
        if (i14 == -1 || (iMo21192g = this.f225793r.mo21192g(i14)) == -1) {
            return true;
        }
        this.f225795t |= uri.equals(this.f225791p);
        return j14 == -9223372036854775807L || (this.f225793r.mo21190e(iMo21192g, j14) && this.f225782g.mo20467k(uri, j14));
    }

    /* renamed from: s */
    public void m177695s() {
        this.f225790o = null;
    }

    /* renamed from: t */
    public final long m177696t(long j14) {
        long j15 = this.f225794s;
        if (j15 != -9223372036854775807L) {
            return j15 - j14;
        }
        return -9223372036854775807L;
    }

    /* renamed from: u */
    public void m177697u(boolean z14) {
        this.f225788m = z14;
    }

    /* renamed from: v */
    public void m177698v(InterfaceC81602y interfaceC81602y) {
        this.f225793r = interfaceC81602y;
    }

    /* renamed from: w */
    public boolean m177699w(long j14, AbstractC77264b abstractC77264b, List<? extends AbstractC77266d> list) {
        if (this.f225790o != null) {
            return false;
        }
        return this.f225793r.mo21198m(j14, abstractC77264b, list);
    }

    /* renamed from: x */
    public final void m177700x(C4361b c4361b) {
        this.f225794s = c4361b.f24073o ? -9223372036854775807L : c4361b.m20529e() - this.f225782g.mo20458a();
    }
}
