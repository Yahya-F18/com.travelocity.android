package nm3;

import java.util.concurrent.ConcurrentMap;

/* compiled from: ForwardingConcurrentMap.java */
/* renamed from: nm3.f0 */
/* loaded from: classes10.dex */
public abstract class AbstractConcurrentMapC55489f0<K, V> extends AbstractC55492g0<K, V> implements ConcurrentMap<K, V> {
    /* renamed from: f */
    public abstract ConcurrentMap<K, V> mo172837f();

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k14, V v14) {
        return mo172837f().putIfAbsent(k14, v14);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        return mo172837f().remove(obj, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k14, V v14) {
        return mo172837f().replace(k14, v14);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k14, V v14, V v15) {
        return mo172837f().replace(k14, v14, v15);
    }
}
