package p038b7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.util.C4176a;
import com.p063eg.clickstream.serde.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p261g5.C28880a;

/* compiled from: TtmlNode.java */
/* renamed from: b7.c */
/* loaded from: classes12.dex */
public final class C6114c {

    /* renamed from: a */
    public final String f31981a;

    /* renamed from: b */
    public final String f31982b;

    /* renamed from: c */
    public final boolean f31983c;

    /* renamed from: d */
    public final long f31984d;

    /* renamed from: e */
    public final long f31985e;

    /* renamed from: f */
    public final C6118g f31986f;

    /* renamed from: g */
    public final String[] f31987g;

    /* renamed from: h */
    public final String f31988h;

    /* renamed from: i */
    public final String f31989i;

    /* renamed from: j */
    public final C6114c f31990j;

    /* renamed from: k */
    public final HashMap<String, Integer> f31991k;

    /* renamed from: l */
    public final HashMap<String, Integer> f31992l;

    /* renamed from: m */
    public List<C6114c> f31993m;

    public C6114c(String str, String str2, long j14, long j15, C6118g c6118g, String[] strArr, String str3, String str4, C6114c c6114c) {
        this.f31981a = str;
        this.f31982b = str2;
        this.f31989i = str4;
        this.f31986f = c6118g;
        this.f31987g = strArr;
        this.f31983c = str2 != null;
        this.f31984d = j14;
        this.f31985e = j15;
        this.f31988h = (String) C4176a.m19074e(str3);
        this.f31990j = c6114c;
        this.f31991k = new HashMap<>();
        this.f31992l = new HashMap<>();
    }

    /* renamed from: c */
    public static C6114c m27113c(String str, long j14, long j15, C6118g c6118g, String[] strArr, String str2, String str3, C6114c c6114c) {
        return new C6114c(str, null, j14, j15, c6118g, strArr, str2, str3, c6114c);
    }

    /* renamed from: d */
    public static C6114c m27114d(String str) {
        return new C6114c(null, C6117f.m27146b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: e */
    public static void m27115e(SpannableStringBuilder spannableStringBuilder) {
        for (C6112a c6112a : (C6112a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C6112a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c6112a), spannableStringBuilder.getSpanEnd(c6112a), "");
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length(); i14++) {
            if (spannableStringBuilder.charAt(i14) == ' ') {
                int i15 = i14 + 1;
                int i16 = i15;
                while (i16 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i16) == ' ') {
                    i16++;
                }
                int i17 = i16 - i15;
                if (i17 > 0) {
                    spannableStringBuilder.delete(i14, i17 + i14);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i18 = 0; i18 < spannableStringBuilder.length() - 1; i18++) {
            if (spannableStringBuilder.charAt(i18) == '\n') {
                int i19 = i18 + 1;
                if (spannableStringBuilder.charAt(i19) == ' ') {
                    spannableStringBuilder.delete(i19, i18 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i24 = 0; i24 < spannableStringBuilder.length() - 1; i24++) {
            if (spannableStringBuilder.charAt(i24) == ' ') {
                int i25 = i24 + 1;
                if (spannableStringBuilder.charAt(i25) == '\n') {
                    spannableStringBuilder.delete(i24, i25);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* renamed from: k */
    public static SpannableStringBuilder m27116k(String str, Map<String, C28880a.b> map) {
        if (!map.containsKey(str)) {
            C28880a.b bVar = new C28880a.b();
            bVar.m86031o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) C4176a.m19074e(map.get(str).m86021e());
    }

    /* renamed from: a */
    public void m27117a(C6114c c6114c) {
        if (this.f31993m == null) {
            this.f31993m = new ArrayList();
        }
        this.f31993m.add(c6114c);
    }

    /* renamed from: b */
    public final void m27118b(Map<String, C6118g> map, C28880a.b bVar, int i14, int i15, int i16) {
        C6118g c6118gM27150f = C6117f.m27150f(this.f31986f, this.f31987g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.m86021e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.m86031o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (c6118gM27150f != null) {
            C6117f.m27145a(spannableStringBuilder2, i14, i15, c6118gM27150f, this.f31990j, map, i16);
            if ("p".equals(this.f31981a)) {
                if (c6118gM27150f.m27172k() != Float.MAX_VALUE) {
                    bVar.m86029m((c6118gM27150f.m27172k() * (-90.0f)) / 100.0f);
                }
                if (c6118gM27150f.m27174m() != null) {
                    bVar.m86032p(c6118gM27150f.m27174m());
                }
                if (c6118gM27150f.m27169h() != null) {
                    bVar.m86026j(c6118gM27150f.m27169h());
                }
            }
        }
    }

    /* renamed from: f */
    public C6114c m27119f(int i14) {
        List<C6114c> list = this.f31993m;
        if (list != null) {
            return list.get(i14);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: g */
    public int m27120g() {
        List<C6114c> list = this.f31993m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public List<C28880a> m27121h(long j14, Map<String, C6118g> map, Map<String, C6116e> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m27126n(j14, this.f31988h, arrayList);
        TreeMap treeMap = new TreeMap();
        m27128p(j14, false, this.f31988h, treeMap);
        m27127o(j14, map, map2, this.f31988h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C6116e c6116e = (C6116e) C4176a.m19074e(map2.get(pair.first));
                arrayList2.add(new C28880a.b().m86022f(bitmapDecodeByteArray).m86027k(c6116e.f32009b).m86028l(0).m86024h(c6116e.f32010c, 0).m86025i(c6116e.f32012e).m86030n(c6116e.f32013f).m86023g(c6116e.f32014g).m86034r(c6116e.f32017j).m86017a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C6116e c6116e2 = (C6116e) C4176a.m19074e(map2.get(entry.getKey()));
            C28880a.b bVar = (C28880a.b) entry.getValue();
            m27115e((SpannableStringBuilder) C4176a.m19074e(bVar.m86021e()));
            bVar.m86024h(c6116e2.f32010c, c6116e2.f32011d);
            bVar.m86025i(c6116e2.f32012e);
            bVar.m86027k(c6116e2.f32009b);
            bVar.m86030n(c6116e2.f32013f);
            bVar.m86033q(c6116e2.f32016i, c6116e2.f32015h);
            bVar.m86034r(c6116e2.f32017j);
            arrayList2.add(bVar.m86017a());
        }
        return arrayList2;
    }

    /* renamed from: i */
    public final void m27122i(TreeSet<Long> treeSet, boolean z14) {
        boolean zEquals = "p".equals(this.f31981a);
        boolean zEquals2 = "div".equals(this.f31981a);
        if (z14 || zEquals || (zEquals2 && this.f31989i != null)) {
            long j14 = this.f31984d;
            if (j14 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j14));
            }
            long j15 = this.f31985e;
            if (j15 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j15));
            }
        }
        if (this.f31993m == null) {
            return;
        }
        for (int i14 = 0; i14 < this.f31993m.size(); i14++) {
            this.f31993m.get(i14).m27122i(treeSet, z14 || zEquals);
        }
    }

    /* renamed from: j */
    public long[] m27123j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i14 = 0;
        m27122i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i14] = it.next().longValue();
            i14++;
        }
        return jArr;
    }

    /* renamed from: l */
    public String[] m27124l() {
        return this.f31987g;
    }

    /* renamed from: m */
    public boolean m27125m(long j14) {
        long j15 = this.f31984d;
        if (j15 == -9223372036854775807L && this.f31985e == -9223372036854775807L) {
            return true;
        }
        if (j15 <= j14 && this.f31985e == -9223372036854775807L) {
            return true;
        }
        if (j15 != -9223372036854775807L || j14 >= this.f31985e) {
            return j15 <= j14 && j14 < this.f31985e;
        }
        return true;
    }

    /* renamed from: n */
    public final void m27126n(long j14, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f31988h)) {
            str = this.f31988h;
        }
        if (m27125m(j14) && "div".equals(this.f31981a) && this.f31989i != null) {
            list.add(new Pair<>(str, this.f31989i));
            return;
        }
        for (int i14 = 0; i14 < m27120g(); i14++) {
            m27119f(i14).m27126n(j14, str, list);
        }
    }

    /* renamed from: o */
    public final void m27127o(long j14, Map<String, C6118g> map, Map<String, C6116e> map2, String str, Map<String, C28880a.b> map3) {
        if (m27125m(j14)) {
            String str2 = "".equals(this.f31988h) ? str : this.f31988h;
            Iterator<Map.Entry<String, Integer>> it = this.f31992l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.f31991k.containsKey(key) ? this.f31991k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    m27118b(map, (C28880a.b) C4176a.m19074e(map3.get(key)), iIntValue, iIntValue2, ((C6116e) C4176a.m19074e(map2.get(str2))).f32017j);
                }
            }
            for (int i14 = 0; i14 < m27120g(); i14++) {
                m27119f(i14).m27127o(j14, map, map2, str2, map3);
            }
        }
    }

    /* renamed from: p */
    public final void m27128p(long j14, boolean z14, String str, Map<String, C28880a.b> map) {
        boolean z15;
        Map<String, C28880a.b> map2;
        long j15;
        this.f31991k.clear();
        this.f31992l.clear();
        if (Key.METADATA.equals(this.f31981a)) {
            return;
        }
        if (!"".equals(this.f31988h)) {
            str = this.f31988h;
        }
        String str2 = str;
        if (this.f31983c && z14) {
            m27116k(str2, map).append((CharSequence) C4176a.m19074e(this.f31982b));
            return;
        }
        if ("br".equals(this.f31981a) && z14) {
            m27116k(str2, map).append('\n');
            return;
        }
        if (m27125m(j14)) {
            for (Map.Entry<String, C28880a.b> entry : map.entrySet()) {
                this.f31991k.put(entry.getKey(), Integer.valueOf(((CharSequence) C4176a.m19074e(entry.getValue().m86021e())).length()));
            }
            boolean zEquals = "p".equals(this.f31981a);
            int i14 = 0;
            while (i14 < m27120g()) {
                C6114c c6114cM27119f = m27119f(i14);
                if (z14 || zEquals) {
                    z15 = true;
                    map2 = map;
                    j15 = j14;
                } else {
                    z15 = false;
                    j15 = j14;
                    map2 = map;
                }
                c6114cM27119f.m27128p(j15, z15, str2, map2);
                i14++;
                j14 = j15;
                map = map2;
            }
            Map<String, C28880a.b> map3 = map;
            if (zEquals) {
                C6117f.m27147c(m27116k(str2, map3));
            }
            for (Map.Entry<String, C28880a.b> entry2 : map3.entrySet()) {
                this.f31992l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C4176a.m19074e(entry2.getValue().m86021e())).length()));
            }
        }
    }
}
