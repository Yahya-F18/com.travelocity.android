package p376ka;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: NetworkResponse.java */
/* renamed from: ka.h */
/* loaded from: classes12.dex */
public class C38987h {

    /* renamed from: a */
    public final int f151083a;

    /* renamed from: b */
    public final byte[] f151084b;

    /* renamed from: c */
    public final Map<String, String> f151085c;

    /* renamed from: d */
    public final List<C38984e> f151086d;

    /* renamed from: e */
    public final boolean f151087e;

    /* renamed from: f */
    public final long f151088f;

    @Deprecated
    public C38987h(int i14, byte[] bArr, Map<String, String> map, boolean z14, long j14) {
        this(i14, bArr, map, m116473a(map), z14, j14);
    }

    /* renamed from: a */
    public static List<C38984e> m116473a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new C38984e(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static Map<String, String> m116474b(List<C38984e> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (C38984e c38984e : list) {
            treeMap.put(c38984e.m116466a(), c38984e.m116467b());
        }
        return treeMap;
    }

    public C38987h(int i14, byte[] bArr, boolean z14, long j14, List<C38984e> list) {
        this(i14, bArr, m116474b(list), list, z14, j14);
    }

    @Deprecated
    public C38987h(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    public C38987h(int i14, byte[] bArr, Map<String, String> map, List<C38984e> list, boolean z14, long j14) {
        this.f151083a = i14;
        this.f151084b = bArr;
        this.f151085c = map;
        if (list == null) {
            this.f151086d = null;
        } else {
            this.f151086d = Collections.unmodifiableList(list);
        }
        this.f151087e = z14;
        this.f151088f = j14;
    }
}
