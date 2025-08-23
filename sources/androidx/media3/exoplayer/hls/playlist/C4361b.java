package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;
import nm3.C55528s0;
import p505p5.AbstractC59482e;

/* compiled from: HlsMediaPlaylist.java */
/* renamed from: androidx.media3.exoplayer.hls.playlist.b */
/* loaded from: classes.dex */
public final class C4361b extends AbstractC59482e {

    /* renamed from: d */
    public final int f24062d;

    /* renamed from: e */
    public final long f24063e;

    /* renamed from: f */
    public final boolean f24064f;

    /* renamed from: g */
    public final boolean f24065g;

    /* renamed from: h */
    public final long f24066h;

    /* renamed from: i */
    public final boolean f24067i;

    /* renamed from: j */
    public final int f24068j;

    /* renamed from: k */
    public final long f24069k;

    /* renamed from: l */
    public final int f24070l;

    /* renamed from: m */
    public final long f24071m;

    /* renamed from: n */
    public final long f24072n;

    /* renamed from: o */
    public final boolean f24073o;

    /* renamed from: p */
    public final boolean f24074p;

    /* renamed from: q */
    public final DrmInitData f24075q;

    /* renamed from: r */
    public final List<d> f24076r;

    /* renamed from: s */
    public final List<b> f24077s;

    /* renamed from: t */
    public final Map<Uri, c> f24078t;

    /* renamed from: u */
    public final long f24079u;

    /* renamed from: v */
    public final f f24080v;

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.b$b */
    public static final class b extends e {

        /* renamed from: o */
        public final boolean f24081o;

        /* renamed from: p */
        public final boolean f24082p;

        public b(String str, d dVar, long j14, int i14, long j15, DrmInitData drmInitData, String str2, String str3, long j16, long j17, boolean z14, boolean z15, boolean z16) {
            super(str, dVar, j14, i14, j15, drmInitData, str2, str3, j16, j17, z14);
            this.f24081o = z15;
            this.f24082p = z16;
        }

        /* renamed from: b */
        public b m20531b(long j14, int i14) {
            return new b(this.f24088d, this.f24089e, this.f24090f, i14, j14, this.f24093i, this.f24094j, this.f24095k, this.f24096l, this.f24097m, this.f24098n, this.f24081o, this.f24082p);
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.b$c */
    public static final class c {

        /* renamed from: a */
        public final Uri f24083a;

        /* renamed from: b */
        public final long f24084b;

        /* renamed from: c */
        public final int f24085c;

        public c(Uri uri, long j14, int i14) {
            this.f24083a = uri;
            this.f24084b = j14;
            this.f24085c = i14;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.b$e */
    public static class e implements Comparable<Long> {

        /* renamed from: d */
        public final String f24088d;

        /* renamed from: e */
        public final d f24089e;

        /* renamed from: f */
        public final long f24090f;

        /* renamed from: g */
        public final int f24091g;

        /* renamed from: h */
        public final long f24092h;

        /* renamed from: i */
        public final DrmInitData f24093i;

        /* renamed from: j */
        public final String f24094j;

        /* renamed from: k */
        public final String f24095k;

        /* renamed from: l */
        public final long f24096l;

        /* renamed from: m */
        public final long f24097m;

        /* renamed from: n */
        public final boolean f24098n;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l14) {
            if (this.f24092h > l14.longValue()) {
                return 1;
            }
            return this.f24092h < l14.longValue() ? -1 : 0;
        }

        public e(String str, d dVar, long j14, int i14, long j15, DrmInitData drmInitData, String str2, String str3, long j16, long j17, boolean z14) {
            this.f24088d = str;
            this.f24089e = dVar;
            this.f24090f = j14;
            this.f24091g = i14;
            this.f24092h = j15;
            this.f24093i = drmInitData;
            this.f24094j = str2;
            this.f24095k = str3;
            this.f24096l = j16;
            this.f24097m = j17;
            this.f24098n = z14;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.b$f */
    public static final class f {

        /* renamed from: a */
        public final long f24099a;

        /* renamed from: b */
        public final boolean f24100b;

        /* renamed from: c */
        public final long f24101c;

        /* renamed from: d */
        public final long f24102d;

        /* renamed from: e */
        public final boolean f24103e;

        public f(long j14, boolean z14, long j15, long j16, boolean z15) {
            this.f24099a = j14;
            this.f24100b = z14;
            this.f24101c = j15;
            this.f24102d = j16;
            this.f24103e = z15;
        }
    }

    public C4361b(int i14, String str, List<String> list, long j14, boolean z14, long j15, boolean z15, int i15, long j16, int i16, long j17, long j18, boolean z16, boolean z17, boolean z18, DrmInitData drmInitData, List<d> list2, List<b> list3, f fVar, Map<Uri, c> map) {
        super(str, list, z16);
        this.f24062d = i14;
        this.f24066h = j15;
        this.f24065g = z14;
        this.f24067i = z15;
        this.f24068j = i15;
        this.f24069k = j16;
        this.f24070l = i16;
        this.f24071m = j17;
        this.f24072n = j18;
        this.f24073o = z17;
        this.f24074p = z18;
        this.f24075q = drmInitData;
        this.f24076r = AbstractC55507l0.m172900u(list2);
        this.f24077s = AbstractC55507l0.m172900u(list3);
        this.f24078t = AbstractC55510m0.m172917d(map);
        if (!list3.isEmpty()) {
            b bVar = (b) C55528s0.m173034e(list3);
            this.f24079u = bVar.f24092h + bVar.f24090f;
        } else if (list2.isEmpty()) {
            this.f24079u = 0L;
        } else {
            d dVar = (d) C55528s0.m173034e(list2);
            this.f24079u = dVar.f24092h + dVar.f24090f;
        }
        this.f24063e = j14 != -9223372036854775807L ? j14 >= 0 ? Math.min(this.f24079u, j14) : Math.max(0L, this.f24079u + j14) : -9223372036854775807L;
        this.f24064f = j14 >= 0;
        this.f24080v = fVar;
    }

    /* renamed from: c */
    public C4361b m20527c(long j14, int i14) {
        return new C4361b(this.f24062d, this.f236310a, this.f236311b, this.f24063e, this.f24065g, j14, true, i14, this.f24069k, this.f24070l, this.f24071m, this.f24072n, this.f236312c, this.f24073o, this.f24074p, this.f24075q, this.f24076r, this.f24077s, this.f24080v, this.f24078t);
    }

    /* renamed from: d */
    public C4361b m20528d() {
        return this.f24073o ? this : new C4361b(this.f24062d, this.f236310a, this.f236311b, this.f24063e, this.f24065g, this.f24066h, this.f24067i, this.f24068j, this.f24069k, this.f24070l, this.f24071m, this.f24072n, this.f236312c, true, this.f24074p, this.f24075q, this.f24076r, this.f24077s, this.f24080v, this.f24078t);
    }

    /* renamed from: e */
    public long m20529e() {
        return this.f24066h + this.f24079u;
    }

    /* renamed from: f */
    public boolean m20530f(C4361b c4361b) {
        if (c4361b != null) {
            long j14 = this.f24069k;
            long j15 = c4361b.f24069k;
            if (j14 <= j15) {
                if (j14 < j15) {
                    return false;
                }
                int size = this.f24076r.size() - c4361b.f24076r.size();
                if (size != 0) {
                    return size > 0;
                }
                int size2 = this.f24077s.size();
                int size3 = c4361b.f24077s.size();
                if (size2 <= size3 && (size2 != size3 || !this.f24073o || c4361b.f24073o)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.b$d */
    public static final class d extends e {

        /* renamed from: o */
        public final String f24086o;

        /* renamed from: p */
        public final List<b> f24087p;

        public d(String str, long j14, long j15, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j14, j15, false, AbstractC55507l0.m172888A());
        }

        /* renamed from: b */
        public d m20532b(long j14, int i14) {
            ArrayList arrayList = new ArrayList();
            long j15 = j14;
            for (int i15 = 0; i15 < this.f24087p.size(); i15++) {
                b bVar = this.f24087p.get(i15);
                arrayList.add(bVar.m20531b(j15, i14));
                j15 += bVar.f24090f;
            }
            return new d(this.f24088d, this.f24089e, this.f24086o, this.f24090f, i14, j14, this.f24093i, this.f24094j, this.f24095k, this.f24096l, this.f24097m, this.f24098n, arrayList);
        }

        public d(String str, d dVar, String str2, long j14, int i14, long j15, DrmInitData drmInitData, String str3, String str4, long j16, long j17, boolean z14, List<b> list) {
            super(str, dVar, j14, i14, j15, drmInitData, str3, str4, j16, j17, z14);
            this.f24086o = str2;
            this.f24087p = AbstractC55507l0.m172900u(list);
        }
    }

    @Override // p611t5.InterfaceC71649a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4361b mo20525a(List<StreamKey> list) {
        return this;
    }
}
