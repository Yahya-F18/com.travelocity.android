package p371k5;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mm3.C52597e;

/* compiled from: DefaultContentMetadata.java */
/* renamed from: k5.j */
/* loaded from: classes.dex */
public final class C38701j implements InterfaceC38699h {

    /* renamed from: c */
    public static final C38701j f149664c = new C38701j(Collections.EMPTY_MAP);

    /* renamed from: a */
    public int f149665a;

    /* renamed from: b */
    public final Map<String, byte[]> f149666b;

    public C38701j() {
        this(Collections.EMPTY_MAP);
    }

    /* renamed from: d */
    public static void m115749d(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            map.put(entry.getKey(), m115751h(entry.getValue()));
        }
    }

    /* renamed from: e */
    public static Map<String, byte[]> m115750e(Map<String, byte[]> map, C38700i c38700i) {
        HashMap map2 = new HashMap(map);
        m115753j(map2, c38700i.m115745c());
        m115749d(map2, c38700i.m115744b());
        return map2;
    }

    /* renamed from: h */
    public static byte[] m115751h(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(C52597e.f210590c);
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: i */
    public static boolean m115752i(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public static void m115753j(HashMap<String, byte[]> map, List<String> list) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            map.remove(list.get(i14));
        }
    }

    @Override // p371k5.InterfaceC38699h
    /* renamed from: a */
    public final long mo115740a(String str, long j14) {
        byte[] bArr = this.f149666b.get(str);
        return bArr != null ? ByteBuffer.wrap(bArr).getLong() : j14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C38701j.class != obj.getClass()) {
            return false;
        }
        return m115752i(this.f149666b, ((C38701j) obj).f149666b);
    }

    /* renamed from: f */
    public C38701j m115754f(C38700i c38700i) {
        Map<String, byte[]> mapM115750e = m115750e(this.f149666b, c38700i);
        return m115752i(this.f149666b, mapM115750e) ? this : new C38701j(mapM115750e);
    }

    /* renamed from: g */
    public Set<Map.Entry<String, byte[]>> m115755g() {
        return this.f149666b.entrySet();
    }

    @Override // p371k5.InterfaceC38699h
    public final String get(String str, String str2) {
        byte[] bArr = this.f149666b.get(str);
        return bArr != null ? new String(bArr, C52597e.f210590c) : str2;
    }

    public int hashCode() {
        if (this.f149665a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f149666b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f149665a = iHashCode;
        }
        return this.f149665a;
    }

    public C38701j(Map<String, byte[]> map) {
        this.f149666b = Collections.unmodifiableMap(map);
    }
}
