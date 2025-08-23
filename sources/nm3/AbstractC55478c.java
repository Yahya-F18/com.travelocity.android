package nm3;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: AbstractListMultimap.java */
/* renamed from: nm3.c */
/* loaded from: classes10.dex */
public abstract class AbstractC55478c<K, V> extends AbstractC55482d<K, V> implements InterfaceC55534u0<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    public AbstractC55478c(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // nm3.AbstractC55482d
    /* renamed from: B */
    public <E> Collection<E> mo172760B(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // nm3.AbstractC55482d
    /* renamed from: C */
    public Collection<V> mo172761C(K k14, Collection<V> collection) {
        return m172779D(k14, (List) collection, null);
    }

    @Override // nm3.AbstractC55482d, nm3.InterfaceC55472a1
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public List<V> get(K k14) {
        return (List) super.get(k14);
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    /* renamed from: b */
    public Map<K, Collection<V>> mo172732b() {
        return super.mo172732b();
    }

    @Override // nm3.AbstractC55488f
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // nm3.AbstractC55482d, nm3.InterfaceC55472a1
    public boolean put(K k14, V v14) {
        return super.put(k14, v14);
    }
}
