package com.google.protobuf;

import com.google.protobuf.C19531z;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: MapFieldLite.java */
/* renamed from: com.google.protobuf.m0 */
/* loaded from: classes11.dex */
public final class C19495m0<K, V> extends LinkedHashMap<K, V> {

    /* renamed from: e */
    public static final C19495m0<?, ?> f64512e;

    /* renamed from: d */
    public boolean f64513d;

    static {
        C19495m0<?, ?> c19495m0 = new C19495m0<>();
        f64512e = c19495m0;
        c19495m0.m54639n();
    }

    public C19495m0() {
        this.f64513d = true;
    }

    /* renamed from: a */
    public static <K, V> int m54631a(Map<K, V> map) {
        int iM54632c = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM54632c += m54632c(entry.getValue()) ^ m54632c(entry.getKey());
        }
        return iM54632c;
    }

    /* renamed from: c */
    public static int m54632c(Object obj) {
        if (obj instanceof byte[]) {
            return C19531z.m55062d((byte[]) obj);
        }
        if (obj instanceof C19531z.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* renamed from: d */
    public static void m54633d(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            C19531z.m55059a(obj);
            C19531z.m55059a(map.get(obj));
        }
    }

    /* renamed from: e */
    public static <K, V> C19495m0<K, V> m54634e() {
        return (C19495m0<K, V>) f64512e;
    }

    /* renamed from: g */
    public static boolean m54635g(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* renamed from: h */
    public static <K, V> boolean m54636h(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m54635g(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m54637f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m54636h(this, (Map) obj);
    }

    /* renamed from: f */
    public final void m54637f() {
        if (!m54638j()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m54631a(this);
    }

    /* renamed from: j */
    public boolean m54638j() {
        return this.f64513d;
    }

    /* renamed from: n */
    public void m54639n() {
        this.f64513d = false;
    }

    /* renamed from: o */
    public void m54640o(C19495m0<K, V> c19495m0) {
        m54637f();
        if (c19495m0.isEmpty()) {
            return;
        }
        putAll(c19495m0);
    }

    /* renamed from: p */
    public C19495m0<K, V> m54641p() {
        return isEmpty() ? new C19495m0<>() : new C19495m0<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k14, V v14) {
        m54637f();
        C19531z.m55059a(k14);
        C19531z.m55059a(v14);
        return (V) super.put(k14, v14);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m54637f();
        m54633d(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m54637f();
        return (V) super.remove(obj);
    }

    public C19495m0(Map<K, V> map) {
        super(map);
        this.f64513d = true;
    }
}
