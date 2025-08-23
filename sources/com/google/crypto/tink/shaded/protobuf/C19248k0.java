package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: MapFieldLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.k0 */
/* loaded from: classes10.dex */
public final class C19248k0<K, V> extends LinkedHashMap<K, V> {

    /* renamed from: e */
    public static final C19248k0 f63566e;

    /* renamed from: d */
    public boolean f63567d;

    static {
        C19248k0 c19248k0 = new C19248k0();
        f63566e = c19248k0;
        c19248k0.m52804n();
    }

    public C19248k0() {
        this.f63567d = true;
    }

    /* renamed from: a */
    public static <K, V> int m52796a(Map<K, V> map) {
        int iM52797c = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM52797c += m52797c(entry.getValue()) ^ m52797c(entry.getKey());
        }
        return iM52797c;
    }

    /* renamed from: c */
    public static int m52797c(Object obj) {
        if (obj instanceof byte[]) {
            return C19218a0.m52415d((byte[]) obj);
        }
        if (obj instanceof C19218a0.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    /* renamed from: d */
    public static void m52798d(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            C19218a0.m52412a(obj);
            C19218a0.m52412a(map.get(obj));
        }
    }

    /* renamed from: e */
    public static <K, V> C19248k0<K, V> m52799e() {
        return f63566e;
    }

    /* renamed from: g */
    public static boolean m52800g(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* renamed from: h */
    public static <K, V> boolean m52801h(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m52800g(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m52802f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m52801h(this, (Map) obj);
    }

    /* renamed from: f */
    public final void m52802f() {
        if (!m52803j()) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m52796a(this);
    }

    /* renamed from: j */
    public boolean m52803j() {
        return this.f63567d;
    }

    /* renamed from: n */
    public void m52804n() {
        this.f63567d = false;
    }

    /* renamed from: o */
    public void m52805o(C19248k0<K, V> c19248k0) {
        m52802f();
        if (c19248k0.isEmpty()) {
            return;
        }
        putAll(c19248k0);
    }

    /* renamed from: p */
    public C19248k0<K, V> m52806p() {
        return isEmpty() ? new C19248k0<>() : new C19248k0<>(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k14, V v14) {
        m52802f();
        C19218a0.m52412a(k14);
        C19218a0.m52412a(v14);
        return (V) super.put(k14, v14);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        m52802f();
        m52798d(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        m52802f();
        return (V) super.remove(obj);
    }

    public C19248k0(Map<K, V> map) {
        super(map);
        this.f63567d = true;
    }
}
