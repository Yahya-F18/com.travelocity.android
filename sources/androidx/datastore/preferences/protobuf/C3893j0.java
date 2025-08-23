package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3933z;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: MapFieldLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.j0 */
/* loaded from: classes.dex */
public final class C3893j0<K, V> extends LinkedHashMap<K, V> {

    /* renamed from: e */
    public static final C3893j0 f21606e;

    /* renamed from: d */
    public boolean f21607d;

    static {
        C3893j0 c3893j0 = new C3893j0();
        f21606e = c3893j0;
        c3893j0.m17444n();
    }

    public C3893j0() {
        this.f21607d = true;
    }

    /* renamed from: a */
    public static <K, V> int m17436a(Map<K, V> map) {
        int iM17437c = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM17437c += m17437c(entry.getValue()) ^ m17437c(entry.getKey());
        }
        return iM17437c;
    }

    /* renamed from: c */
    public static int m17437c(Object obj) {
        if (obj instanceof byte[]) {
            return C3933z.m17880d((byte[]) obj);
        }
        if (obj instanceof C3933z.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* renamed from: d */
    public static void m17438d(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            C3933z.m17877a(obj);
            C3933z.m17877a(map.get(obj));
        }
    }

    /* renamed from: e */
    public static <K, V> C3893j0<K, V> m17439e() {
        return f21606e;
    }

    /* renamed from: g */
    public static boolean m17440g(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* renamed from: h */
    public static <K, V> boolean m17441h(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m17440g(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m17442f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m17441h(this, (Map) obj);
    }

    /* renamed from: f */
    public final void m17442f() {
        if (!m17443j()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m17436a(this);
    }

    /* renamed from: j */
    public boolean m17443j() {
        return this.f21607d;
    }

    /* renamed from: n */
    public void m17444n() {
        this.f21607d = false;
    }

    /* renamed from: o */
    public void m17445o(C3893j0<K, V> c3893j0) {
        m17442f();
        if (c3893j0.isEmpty()) {
            return;
        }
        putAll(c3893j0);
    }

    /* renamed from: p */
    public C3893j0<K, V> m17446p() {
        return isEmpty() ? new C3893j0<>() : new C3893j0<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k14, V v14) {
        m17442f();
        C3933z.m17877a(k14);
        C3933z.m17877a(v14);
        return (V) super.put(k14, v14);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m17442f();
        m17438d(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m17442f();
        return (V) super.remove(obj);
    }

    public C3893j0(Map<K, V> map) {
        super(map);
        this.f21607d = true;
    }
}
