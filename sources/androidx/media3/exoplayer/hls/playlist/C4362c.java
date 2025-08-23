package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p505p5.AbstractC59482e;

/* compiled from: HlsMultivariantPlaylist.java */
/* renamed from: androidx.media3.exoplayer.hls.playlist.c */
/* loaded from: classes.dex */
public final class C4362c extends AbstractC59482e {

    /* renamed from: n */
    public static final C4362c f24104n;

    /* renamed from: d */
    public final List<Uri> f24105d;

    /* renamed from: e */
    public final List<b> f24106e;

    /* renamed from: f */
    public final List<a> f24107f;

    /* renamed from: g */
    public final List<a> f24108g;

    /* renamed from: h */
    public final List<a> f24109h;

    /* renamed from: i */
    public final List<a> f24110i;

    /* renamed from: j */
    public final C4165a f24111j;

    /* renamed from: k */
    public final List<C4165a> f24112k;

    /* renamed from: l */
    public final Map<String, String> f24113l;

    /* renamed from: m */
    public final List<DrmInitData> f24114m;

    /* compiled from: HlsMultivariantPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.c$a */
    public static final class a {

        /* renamed from: a */
        public final Uri f24115a;

        /* renamed from: b */
        public final C4165a f24116b;

        /* renamed from: c */
        public final String f24117c;

        /* renamed from: d */
        public final String f24118d;

        public a(Uri uri, C4165a c4165a, String str, String str2) {
            this.f24115a = uri;
            this.f24116b = c4165a;
            this.f24117c = str;
            this.f24118d = str2;
        }
    }

    /* compiled from: HlsMultivariantPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.c$b */
    public static final class b {

        /* renamed from: a */
        public final Uri f24119a;

        /* renamed from: b */
        public final C4165a f24120b;

        /* renamed from: c */
        public final String f24121c;

        /* renamed from: d */
        public final String f24122d;

        /* renamed from: e */
        public final String f24123e;

        /* renamed from: f */
        public final String f24124f;

        public b(Uri uri, C4165a c4165a, String str, String str2, String str3, String str4) {
            this.f24119a = uri;
            this.f24120b = c4165a;
            this.f24121c = str;
            this.f24122d = str2;
            this.f24123e = str3;
            this.f24124f = str4;
        }

        /* renamed from: b */
        public static b m20539b(Uri uri) {
            return new b(uri, new C4165a.b().m18919W("0").m18910N("application/x-mpegURL").m18904H(), null, null, null, null);
        }

        /* renamed from: a */
        public b m20540a(C4165a c4165a) {
            return new b(this.f24119a, c4165a, this.f24121c, this.f24122d, this.f24123e, this.f24124f);
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f24104n = new C4362c("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public C4362c(String str, List<String> list, List<b> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, C4165a c4165a, List<C4165a> list7, boolean z14, Map<String, String> map, List<DrmInitData> list8) {
        super(str, list, z14);
        this.f24105d = Collections.unmodifiableList(m20537f(list2, list3, list4, list5, list6));
        this.f24106e = Collections.unmodifiableList(list2);
        this.f24107f = Collections.unmodifiableList(list3);
        this.f24108g = Collections.unmodifiableList(list4);
        this.f24109h = Collections.unmodifiableList(list5);
        this.f24110i = Collections.unmodifiableList(list6);
        this.f24111j = c4165a;
        this.f24112k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f24113l = Collections.unmodifiableMap(map);
        this.f24114m = Collections.unmodifiableList(list8);
    }

    /* renamed from: b */
    public static void m20534b(List<a> list, List<Uri> list2) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            Uri uri = list.get(i14).f24115a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* renamed from: d */
    public static <T> List<T> m20535d(List<T> list, int i14, List<StreamKey> list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i15 = 0; i15 < list.size(); i15++) {
            T t14 = list.get(i15);
            int i16 = 0;
            while (true) {
                if (i16 < list2.size()) {
                    StreamKey streamKey = list2.get(i16);
                    if (streamKey.f22719e == i14 && streamKey.f22720f == i15) {
                        arrayList.add(t14);
                        break;
                    }
                    i16++;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static C4362c m20536e(String str) {
        List listSingletonList = Collections.singletonList(b.m20539b(Uri.parse(str)));
        List list = Collections.EMPTY_LIST;
        return new C4362c("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
    }

    /* renamed from: f */
    public static List<Uri> m20537f(List<b> list, List<a> list2, List<a> list3, List<a> list4, List<a> list5) {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < list.size(); i14++) {
            Uri uri = list.get(i14).f24119a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m20534b(list2, arrayList);
        m20534b(list3, arrayList);
        m20534b(list4, arrayList);
        m20534b(list5, arrayList);
        return arrayList;
    }

    @Override // p611t5.InterfaceC71649a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C4362c mo20525a(List<StreamKey> list) {
        String str = this.f236310a;
        List<String> list2 = this.f236311b;
        List listM20535d = m20535d(this.f24106e, 0, list);
        List list3 = Collections.EMPTY_LIST;
        return new C4362c(str, list2, listM20535d, list3, m20535d(this.f24108g, 1, list), m20535d(this.f24109h, 2, list), list3, this.f24111j, this.f24112k, this.f236312c, this.f24113l, this.f24114m);
    }
}
