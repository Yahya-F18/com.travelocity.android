package nm3;

import java.util.Collection;
import java.util.Map;

/* compiled from: Multimap.java */
/* renamed from: nm3.a1 */
/* loaded from: classes10.dex */
public interface InterfaceC55472a1<K, V> {
    /* renamed from: a */
    Collection<Map.Entry<K, V>> mo172731a();

    /* renamed from: b */
    Map<K, Collection<V>> mo172732b();

    /* renamed from: c */
    boolean mo172733c(Object obj, Object obj2);

    void clear();

    Collection<V> get(K k14);

    boolean put(K k14, V v14);

    boolean remove(Object obj, Object obj2);

    int size();

    Collection<V> values();
}
