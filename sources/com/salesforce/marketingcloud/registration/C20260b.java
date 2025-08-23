package com.salesforce.marketingcloud.registration;

import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: com.salesforce.marketingcloud.registration.b */
/* loaded from: classes11.dex */
class C20260b implements Map<String, String> {

    /* renamed from: a */
    private final HashMap<String, String> f69340a;

    /* renamed from: b */
    private final TreeMap<String, String> f69341b;

    public C20260b() {
        this.f69340a = new HashMap<>();
        this.f69341b = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    }

    @Override // java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String get(Object obj) {
        String str = this.f69341b.get(obj);
        if (str != null) {
            return this.f69340a.get(str);
        }
        return null;
    }

    @Override // java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String remove(Object obj) {
        return this.f69340a.remove(this.f69341b.remove(obj));
    }

    @Override // java.util.Map
    public void clear() {
        this.f69340a.clear();
        this.f69341b.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f69341b.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f69340a.containsValue(obj);
    }

    @Override // java.util.Map
    @NonNull
    public Set<Map.Entry<String, String>> entrySet() {
        return this.f69340a.entrySet();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f69340a.isEmpty();
    }

    @Override // java.util.Map
    @NonNull
    public Set<String> keySet() {
        return this.f69340a.keySet();
    }

    @Override // java.util.Map
    public void putAll(@NonNull Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.f69340a.size();
    }

    @Override // java.util.Map
    @NonNull
    public Collection<String> values() {
        return this.f69340a.values();
    }

    public C20260b(Map<String, String> map) {
        this();
        if (map != null) {
            this.f69340a.putAll(map);
            for (String str : this.f69340a.keySet()) {
                this.f69341b.put(str, str);
            }
        }
    }

    @Override // java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String put(String str, String str2) {
        if (str == null) {
            return null;
        }
        String str3 = this.f69341b.get(str);
        String strRemove = str3 != null ? this.f69340a.remove(str3) : null;
        this.f69341b.put(str, str);
        this.f69340a.put(str, str2);
        return strRemove;
    }
}
