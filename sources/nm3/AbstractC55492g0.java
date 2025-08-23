package nm3;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: ForwardingMap.java */
/* renamed from: nm3.g0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55492g0<K, V> extends AbstractC55495h0 implements Map<K, V> {
    /* renamed from: b */
    public abstract Map<K, V> mo19478b();

    /* renamed from: c */
    public boolean m172840c(Object obj) {
        return C55549z0.m173290b(this, obj);
    }

    @Override // java.util.Map
    public void clear() {
        mo19478b().clear();
    }

    public boolean containsKey(Object obj) {
        return mo19478b().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return mo19478b().containsValue(obj);
    }

    /* renamed from: d */
    public boolean m172841d(Object obj) {
        return C55549z0.m173291c(this, obj);
    }

    /* renamed from: e */
    public int m172842e() {
        return C55538v1.m173087d(entrySet());
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return mo19478b().entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || mo19478b().equals(obj);
    }

    public V get(Object obj) {
        return mo19478b().get(obj);
    }

    public int hashCode() {
        return mo19478b().hashCode();
    }

    public boolean isEmpty() {
        return mo19478b().isEmpty();
    }

    public Set<K> keySet() {
        return mo19478b().keySet();
    }

    @Override // java.util.Map
    public V put(K k14, V v14) {
        return mo19478b().put(k14, v14);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        mo19478b().putAll(map);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        return mo19478b().remove(obj);
    }

    public int size() {
        return mo19478b().size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return mo19478b().values();
    }
}
