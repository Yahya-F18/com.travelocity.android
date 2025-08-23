package p465o5;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.hls.playlist.C4362c;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.InterfaceC4433k;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.source.InterfaceC4443u;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import p200e5.C24000c0;
import p200e5.C24025v;
import p336j5.InterfaceC36146o;
import p425m5.C46288v3;
import p465o5.C57001r;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p632u5.InterfaceC74777d;
import p765y5.C84844e;
import p765y5.InterfaceC84841b;
import qm3.C62655e;

/* compiled from: HlsMediaPeriod.java */
/* renamed from: o5.m */
/* loaded from: classes.dex */
public final class C56996m implements InterfaceC4433k, HlsPlaylistTracker.InterfaceC4358b {

    /* renamed from: B */
    public int f225843B;

    /* renamed from: C */
    public InterfaceC4443u f225844C;

    /* renamed from: d */
    public final InterfaceC56991h f225845d;

    /* renamed from: e */
    public final HlsPlaylistTracker f225846e;

    /* renamed from: f */
    public final InterfaceC56990g f225847f;

    /* renamed from: g */
    public final InterfaceC36146o f225848g;

    /* renamed from: h */
    public final InterfaceC4328c f225849h;

    /* renamed from: i */
    public final InterfaceC4327b.a f225850i;

    /* renamed from: j */
    public final InterfaceC4462b f225851j;

    /* renamed from: k */
    public final InterfaceC4435m.a f225852k;

    /* renamed from: l */
    public final InterfaceC84841b f225853l;

    /* renamed from: o */
    public final InterfaceC74777d f225856o;

    /* renamed from: p */
    public final boolean f225857p;

    /* renamed from: q */
    public final int f225858q;

    /* renamed from: r */
    public final boolean f225859r;

    /* renamed from: s */
    public final C46288v3 f225860s;

    /* renamed from: u */
    public final long f225862u;

    /* renamed from: v */
    public InterfaceC4433k.a f225863v;

    /* renamed from: w */
    public int f225864w;

    /* renamed from: x */
    public C74788i0 f225865x;

    /* renamed from: t */
    public final C57001r.b f225861t = new b();

    /* renamed from: m */
    public final IdentityHashMap<InterfaceC74776c0, Integer> f225854m = new IdentityHashMap<>();

    /* renamed from: n */
    public final C57002s f225855n = new C57002s();

    /* renamed from: y */
    public C57001r[] f225866y = new C57001r[0];

    /* renamed from: z */
    public C57001r[] f225867z = new C57001r[0];

    /* renamed from: A */
    public int[][] f225842A = new int[0][];

    /* compiled from: HlsMediaPeriod.java */
    /* renamed from: o5.m$b */
    public class b implements C57001r.b {
        public b() {
        }

        @Override // p465o5.C57001r.b
        /* renamed from: a */
        public void mo177736a() {
            if (C56996m.m177724k(C56996m.this) > 0) {
                return;
            }
            int i14 = 0;
            for (C57001r c57001r : C56996m.this.f225866y) {
                i14 += c57001r.m177782l().f302374a;
            }
            C24000c0[] c24000c0Arr = new C24000c0[i14];
            int i15 = 0;
            for (C57001r c57001r2 : C56996m.this.f225866y) {
                int i16 = c57001r2.m177782l().f302374a;
                int i17 = 0;
                while (i17 < i16) {
                    c24000c0Arr[i15] = c57001r2.m177782l().m235076b(i17);
                    i17++;
                    i15++;
                }
            }
            C56996m.this.f225865x = new C74788i0(c24000c0Arr);
            C56996m.this.f225863v.mo20289f(C56996m.this);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4443u.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo20298j(C57001r c57001r) {
            C56996m.this.f225863v.mo20298j(C56996m.this);
        }

        @Override // p465o5.C57001r.b
        /* renamed from: k */
        public void mo177738k(Uri uri) {
            C56996m.this.f225846e.mo20464h(uri);
        }
    }

    public C56996m(InterfaceC56991h interfaceC56991h, HlsPlaylistTracker hlsPlaylistTracker, InterfaceC56990g interfaceC56990g, InterfaceC36146o interfaceC36146o, C84844e c84844e, InterfaceC4328c interfaceC4328c, InterfaceC4327b.a aVar, InterfaceC4462b interfaceC4462b, InterfaceC4435m.a aVar2, InterfaceC84841b interfaceC84841b, InterfaceC74777d interfaceC74777d, boolean z14, int i14, boolean z15, C46288v3 c46288v3, long j14) {
        this.f225845d = interfaceC56991h;
        this.f225846e = hlsPlaylistTracker;
        this.f225847f = interfaceC56990g;
        this.f225848g = interfaceC36146o;
        this.f225849h = interfaceC4328c;
        this.f225850i = aVar;
        this.f225851j = interfaceC4462b;
        this.f225852k = aVar2;
        this.f225853l = interfaceC84841b;
        this.f225856o = interfaceC74777d;
        this.f225857p = z14;
        this.f225858q = i14;
        this.f225859r = z15;
        this.f225860s = c46288v3;
        this.f225862u = j14;
        this.f225844C = interfaceC74777d.empty();
    }

    /* renamed from: A */
    public static C4165a m177722A(C4165a c4165a) {
        String strM19216Q = C4197k0.m19216Q(c4165a.f22773i, 2);
        return new C4165a.b().m18919W(c4165a.f22765a).m18921Y(c4165a.f22766b).m18910N(c4165a.f22775k).m18931i0(C24025v.m70755g(strM19216Q)).m18908L(strM19216Q).m18924b0(c4165a.f22774j).m18906J(c4165a.f22770f).m18926d0(c4165a.f22771g).m18938p0(c4165a.f22781q).m18917U(c4165a.f22782r).m18916T(c4165a.f22783s).m18933k0(c4165a.f22768d).m18929g0(c4165a.f22769e).m18904H();
    }

    /* renamed from: k */
    public static /* synthetic */ int m177724k(C56996m c56996m) {
        int i14 = c56996m.f225864w - 1;
        c56996m.f225864w = i14;
        return i14;
    }

    /* renamed from: y */
    public static C4165a m177729y(C4165a c4165a, C4165a c4165a2, boolean z14) {
        String strM19216Q;
        Metadata metadata;
        int i14;
        String str;
        int i15;
        int i16;
        String str2;
        if (c4165a2 != null) {
            strM19216Q = c4165a2.f22773i;
            metadata = c4165a2.f22774j;
            i15 = c4165a2.f22789y;
            i14 = c4165a2.f22768d;
            i16 = c4165a2.f22769e;
            str = c4165a2.f22767c;
            str2 = c4165a2.f22766b;
        } else {
            strM19216Q = C4197k0.m19216Q(c4165a.f22773i, 1);
            metadata = c4165a.f22774j;
            if (z14) {
                i15 = c4165a.f22789y;
                i14 = c4165a.f22768d;
                i16 = c4165a.f22769e;
                str = c4165a.f22767c;
                str2 = c4165a.f22766b;
            } else {
                i14 = 0;
                str = null;
                i15 = -1;
                i16 = 0;
                str2 = null;
            }
        }
        return new C4165a.b().m18919W(c4165a.f22765a).m18921Y(str2).m18910N(c4165a.f22775k).m18931i0(C24025v.m70755g(strM19216Q)).m18908L(strM19216Q).m18924b0(metadata).m18906J(z14 ? c4165a.f22770f : -1).m18926d0(z14 ? c4165a.f22771g : -1).m18907K(i15).m18933k0(i14).m18929g0(i16).m18922Z(str).m18904H();
    }

    /* renamed from: z */
    public static Map<String, DrmInitData> m177730z(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i14 = 0;
        while (i14 < arrayList.size()) {
            DrmInitData drmInitDataM18833f = list.get(i14);
            String str = drmInitDataM18833f.f22690f;
            i14++;
            int i15 = i14;
            while (i15 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i15);
                if (TextUtils.equals(drmInitData.f22690f, str)) {
                    drmInitDataM18833f = drmInitDataM18833f.m18833f(drmInitData);
                    arrayList.remove(i15);
                } else {
                    i15++;
                }
            }
            map.put(str, drmInitDataM18833f);
        }
        return map;
    }

    /* renamed from: B */
    public void m177731B() {
        this.f225846e.mo20459b(this);
        for (C57001r c57001r : this.f225866y) {
            c57001r.m177774e0();
        }
        this.f225863v = null;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.InterfaceC4358b
    /* renamed from: a */
    public void mo20471a() {
        for (C57001r c57001r : this.f225866y) {
            c57001r.m177770a0();
        }
        this.f225863v.mo20298j(this);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        return this.f225844C.mo21065b();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        this.f225844C.mo21066c(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        if (this.f225865x != null) {
            return this.f225844C.mo21067d(c4373k1);
        }
        for (C57001r c57001r : this.f225866y) {
            c57001r.m177749A();
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        return this.f225844C.mo21068e();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.InterfaceC4358b
    /* renamed from: f */
    public boolean mo20472f(Uri uri, InterfaceC4462b.c cVar, boolean z14) {
        boolean zM177769Z = true;
        for (C57001r c57001r : this.f225866y) {
            zM177769Z &= c57001r.m177769Z(uri, cVar, z14);
        }
        this.f225863v.mo20298j(this);
        return zM177769Z;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: g */
    public long mo21069g(long j14, C4382m2 c4382m2) {
        for (C57001r c57001r : this.f225867z) {
            if (c57001r.m177760Q()) {
                return c57001r.m177776g(j14, c4382m2);
            }
        }
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: h */
    public long mo21070h(long j14) {
        C57001r[] c57001rArr = this.f225867z;
        if (c57001rArr.length > 0) {
            boolean zM177778h0 = c57001rArr[0].m177778h0(j14, false);
            int i14 = 1;
            while (true) {
                C57001r[] c57001rArr2 = this.f225867z;
                if (i14 >= c57001rArr2.length) {
                    break;
                }
                c57001rArr2[i14].m177778h0(j14, zM177778h0);
                i14++;
            }
            if (zM177778h0) {
                this.f225855n.m177801b();
            }
        }
        return j14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: i */
    public long mo21071i() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k, androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f225844C.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: l */
    public C74788i0 mo21072l() {
        return (C74788i0) C4176a.m19074e(this.f225865x);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo21076p(p728x5.InterfaceC81602y[] r21, boolean[] r22, p632u5.InterfaceC74776c0[] r23, boolean[] r24, long r25) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p465o5.C56996m.mo21076p(x5.y[], boolean[], u5.c0[], boolean[], long):long");
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: q */
    public void mo21077q() throws IOException {
        for (C57001r c57001r : this.f225866y) {
            c57001r.m177788q();
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: r */
    public void mo21078r(InterfaceC4433k.a aVar, long j14) {
        this.f225863v = aVar;
        this.f225846e.mo20460c(this);
        m177734w(j14);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4433k
    /* renamed from: t */
    public void mo21080t(long j14, boolean z14) {
        for (C57001r c57001r : this.f225867z) {
            c57001r.m177789t(j14, z14);
        }
    }

    /* renamed from: u */
    public final void m177732u(long j14, List<C4362c.a> list, List<C57001r> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i14 = 0; i14 < list.size(); i14++) {
            String str = list.get(i14).f24118d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z14 = true;
                for (int i15 = 0; i15 < list.size(); i15++) {
                    if (C4197k0.m19242c(str, list.get(i15).f24118d)) {
                        C4362c.a aVar = list.get(i15);
                        arrayList3.add(Integer.valueOf(i15));
                        arrayList.add(aVar.f24115a);
                        arrayList2.add(aVar.f24116b);
                        z14 &= C4197k0.m19214P(aVar.f24116b.f22773i, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                C57001r c57001rM177735x = m177735x(str2, 1, (Uri[]) arrayList.toArray((Uri[]) C4197k0.m19263j(new Uri[0])), (C4165a[]) arrayList2.toArray(new C4165a[0]), null, Collections.EMPTY_LIST, map, j14);
                list3.add(C62655e.m194987k(arrayList3));
                list2.add(c57001rM177735x);
                if (this.f225857p && z14) {
                    c57001rM177735x.m177772c0(new C24000c0[]{new C24000c0(str2, (C4165a[]) arrayList2.toArray(new C4165a[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* renamed from: v */
    public final void m177733v(C4362c c4362c, long j14, List<C57001r> list, List<int[]> list2, Map<String, DrmInitData> map) {
        int i14;
        boolean z14;
        boolean z15;
        int size = c4362c.f24106e.size();
        int[] iArr = new int[size];
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < c4362c.f24106e.size(); i17++) {
            C4165a c4165a = c4362c.f24106e.get(i17).f24120b;
            if (c4165a.f22782r > 0 || C4197k0.m19216Q(c4165a.f22773i, 2) != null) {
                iArr[i17] = 2;
                i15++;
            } else if (C4197k0.m19216Q(c4165a.f22773i, 1) != null) {
                iArr[i17] = 1;
                i16++;
            } else {
                iArr[i17] = -1;
            }
        }
        if (i15 > 0) {
            i14 = i15;
            z15 = false;
            z14 = true;
        } else if (i16 < size) {
            i14 = size - i16;
            z14 = false;
            z15 = true;
        } else {
            i14 = size;
            z14 = false;
            z15 = false;
        }
        Uri[] uriArr = new Uri[i14];
        C4165a[] c4165aArr = new C4165a[i14];
        int[] iArr2 = new int[i14];
        int i18 = 0;
        for (int i19 = 0; i19 < c4362c.f24106e.size(); i19++) {
            if ((!z14 || iArr[i19] == 2) && (!z15 || iArr[i19] != 1)) {
                C4362c.b bVar = c4362c.f24106e.get(i19);
                uriArr[i18] = bVar.f24119a;
                c4165aArr[i18] = bVar.f24120b;
                iArr2[i18] = i19;
                i18++;
            }
        }
        String str = c4165aArr[0].f22773i;
        int iM19214P = C4197k0.m19214P(str, 2);
        int iM19214P2 = C4197k0.m19214P(str, 1);
        boolean z16 = (iM19214P2 == 1 || (iM19214P2 == 0 && c4362c.f24108g.isEmpty())) && iM19214P <= 1 && iM19214P2 + iM19214P > 0;
        C57001r c57001rM177735x = m177735x(CommunicationCenterScreenKt.MAIN_DESTINATION, (z14 || iM19214P2 <= 0) ? 0 : 1, uriArr, c4165aArr, c4362c.f24111j, c4362c.f24112k, map, j14);
        list.add(c57001rM177735x);
        list2.add(iArr2);
        if (this.f225857p && z16) {
            ArrayList arrayList = new ArrayList();
            if (iM19214P > 0) {
                C4165a[] c4165aArr2 = new C4165a[i14];
                for (int i24 = 0; i24 < i14; i24++) {
                    c4165aArr2[i24] = m177722A(c4165aArr[i24]);
                }
                arrayList.add(new C24000c0(CommunicationCenterScreenKt.MAIN_DESTINATION, c4165aArr2));
                if (iM19214P2 > 0 && (c4362c.f24111j != null || c4362c.f24108g.isEmpty())) {
                    arrayList.add(new C24000c0(CommunicationCenterScreenKt.MAIN_DESTINATION + ":audio", m177729y(c4165aArr[0], c4362c.f24111j, false)));
                }
                List<C4165a> list3 = c4362c.f24112k;
                if (list3 != null) {
                    for (int i25 = 0; i25 < list3.size(); i25++) {
                        arrayList.add(new C24000c0(CommunicationCenterScreenKt.MAIN_DESTINATION + ":cc:" + i25, this.f225845d.mo177668c(list3.get(i25))));
                    }
                }
            } else {
                C4165a[] c4165aArr3 = new C4165a[i14];
                for (int i26 = 0; i26 < i14; i26++) {
                    c4165aArr3[i26] = m177729y(c4165aArr[i26], c4362c.f24111j, true);
                }
                arrayList.add(new C24000c0(CommunicationCenterScreenKt.MAIN_DESTINATION, c4165aArr3));
            }
            C24000c0 c24000c0 = new C24000c0(CommunicationCenterScreenKt.MAIN_DESTINATION + ":id3", new C4165a.b().m18919W("ID3").m18931i0("application/id3").m18904H());
            arrayList.add(c24000c0);
            c57001rM177735x.m177772c0((C24000c0[]) arrayList.toArray(new C24000c0[0]), 0, arrayList.indexOf(c24000c0));
        }
    }

    /* renamed from: w */
    public final void m177734w(long j14) {
        C4362c c4362c = (C4362c) C4176a.m19074e(this.f225846e.mo20463g());
        Map<String, DrmInitData> mapM177730z = this.f225859r ? m177730z(c4362c.f24114m) : Collections.EMPTY_MAP;
        boolean zIsEmpty = c4362c.f24106e.isEmpty();
        List<C4362c.a> list = c4362c.f24108g;
        List<C4362c.a> list2 = c4362c.f24109h;
        this.f225864w = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            m177733v(c4362c, j14, arrayList, arrayList2, mapM177730z);
        }
        m177732u(j14, list, arrayList, arrayList2, mapM177730z);
        this.f225843B = arrayList.size();
        for (int i14 = 0; i14 < list2.size(); i14++) {
            C4362c.a aVar = list2.get(i14);
            String str = "subtitle:" + i14 + ":" + aVar.f24118d;
            C4165a c4165a = aVar.f24116b;
            Map<String, DrmInitData> map = mapM177730z;
            C57001r c57001rM177735x = m177735x(str, 3, new Uri[]{aVar.f24115a}, new C4165a[]{c4165a}, null, Collections.EMPTY_LIST, map, j14);
            mapM177730z = map;
            arrayList2.add(new int[]{i14});
            arrayList.add(c57001rM177735x);
            c57001rM177735x.m177772c0(new C24000c0[]{new C24000c0(str, this.f225845d.mo177668c(c4165a))}, 0, new int[0]);
        }
        this.f225866y = (C57001r[]) arrayList.toArray(new C57001r[0]);
        this.f225842A = (int[][]) arrayList2.toArray(new int[0][]);
        this.f225864w = this.f225866y.length;
        for (int i15 = 0; i15 < this.f225843B; i15++) {
            this.f225866y[i15].m177783l0(true);
        }
        for (C57001r c57001r : this.f225866y) {
            c57001r.m177749A();
        }
        this.f225867z = this.f225866y;
    }

    /* renamed from: x */
    public final C57001r m177735x(String str, int i14, Uri[] uriArr, C4165a[] c4165aArr, C4165a c4165a, List<C4165a> list, Map<String, DrmInitData> map, long j14) {
        return new C57001r(str, i14, this.f225861t, new C56989f(this.f225845d, this.f225846e, uriArr, c4165aArr, this.f225847f, this.f225848g, this.f225855n, this.f225862u, list, this.f225860s, null), map, this.f225853l, j14, c4165a, this.f225849h, this.f225850i, this.f225851j, this.f225852k, this.f225858q);
    }
}
