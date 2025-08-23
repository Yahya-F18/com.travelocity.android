package p419m;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import p419m.C45720b;

/* compiled from: FastSafeIterableMap.java */
/* renamed from: m.a */
/* loaded from: classes.dex */
public class C45719a<K, V> extends C45720b<K, V> {

    /* renamed from: h */
    public final HashMap<K, C45720b.c<K, V>> f183576h = new HashMap<>();

    public boolean contains(K k14) {
        return this.f183576h.containsKey(k14);
    }

    @Override // p419m.C45720b
    /* renamed from: i */
    public C45720b.c<K, V> mo144015i(K k14) {
        return this.f183576h.get(k14);
    }

    @Override // p419m.C45720b
    /* renamed from: m */
    public V mo144016m(@NonNull K k14, @NonNull V v14) {
        C45720b.c<K, V> cVarMo144015i = mo144015i(k14);
        if (cVarMo144015i != null) {
            return cVarMo144015i.f183582e;
        }
        this.f183576h.put(k14, m144022l(k14, v14));
        return null;
    }

    @Override // p419m.C45720b
    /* renamed from: n */
    public V mo144017n(@NonNull K k14) {
        V v14 = (V) super.mo144017n(k14);
        this.f183576h.remove(k14);
        return v14;
    }

    /* renamed from: o */
    public Map.Entry<K, V> m144018o(K k14) {
        if (contains(k14)) {
            return this.f183576h.get(k14).f183584g;
        }
        return null;
    }
}
