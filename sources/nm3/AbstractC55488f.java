package nm3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import nm3.C55480c1;

/* compiled from: AbstractMultimap.java */
/* renamed from: nm3.f */
/* loaded from: classes10.dex */
public abstract class AbstractC55488f<K, V> implements InterfaceC55472a1<K, V> {

    /* renamed from: d */
    public transient Collection<Map.Entry<K, V>> f219706d;

    /* renamed from: e */
    public transient Set<K> f219707e;

    /* renamed from: f */
    public transient Collection<V> f219708f;

    /* renamed from: g */
    public transient Map<K, Collection<V>> f219709g;

    /* compiled from: AbstractMultimap.java */
    /* renamed from: nm3.f$a */
    public class a extends C55480c1.b<K, V> {
        public a() {
        }

        @Override // nm3.C55480c1.b
        /* renamed from: b */
        public InterfaceC55472a1<K, V> mo172769b() {
            return AbstractC55488f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC55488f.this.mo172782i();
        }
    }

    /* compiled from: AbstractMultimap.java */
    /* renamed from: nm3.f$b */
    public class b extends AbstractC55488f<K, V>.a implements Set<Map.Entry<K, V>> {
        public b() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return C55538v1.m173084a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return C55538v1.m173087d(this);
        }
    }

    /* compiled from: AbstractMultimap.java */
    /* renamed from: nm3.f$c */
    public class c extends AbstractCollection<V> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC55488f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC55488f.this.mo172835d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractC55488f.this.mo172783l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC55488f.this.size();
        }
    }

    @Override // nm3.InterfaceC55472a1
    /* renamed from: a */
    public Collection<Map.Entry<K, V>> mo172731a() {
        Collection<Map.Entry<K, V>> collection = this.f219706d;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionMo172780f = mo172780f();
        this.f219706d = collectionMo172780f;
        return collectionMo172780f;
    }

    @Override // nm3.InterfaceC55472a1
    /* renamed from: b */
    public Map<K, Collection<V>> mo172732b() {
        Map<K, Collection<V>> map = this.f219709g;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapMo172766e = mo172766e();
        this.f219709g = mapMo172766e;
        return mapMo172766e;
    }

    @Override // nm3.InterfaceC55472a1
    /* renamed from: c */
    public boolean mo172733c(Object obj, Object obj2) {
        Collection<V> collection = mo172732b().get(obj);
        return collection != null && collection.contains(obj2);
    }

    /* renamed from: d */
    public boolean mo172835d(Object obj) {
        Iterator<Collection<V>> it = mo172732b().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public abstract Map<K, Collection<V>> mo172766e();

    public boolean equals(Object obj) {
        return C55480c1.m172763a(this, obj);
    }

    /* renamed from: f */
    public abstract Collection<Map.Entry<K, V>> mo172780f();

    /* renamed from: g */
    public abstract Set<K> mo172767g();

    /* renamed from: h */
    public abstract Collection<V> mo172781h();

    public int hashCode() {
        return mo172732b().hashCode();
    }

    /* renamed from: i */
    public abstract Iterator<Map.Entry<K, V>> mo172782i();

    /* renamed from: j */
    public Set<K> m172836j() {
        Set<K> set = this.f219707e;
        if (set != null) {
            return set;
        }
        Set<K> setMo172767g = mo172767g();
        this.f219707e = setMo172767g;
        return setMo172767g;
    }

    /* renamed from: l */
    public abstract Iterator<V> mo172783l();

    @Override // nm3.InterfaceC55472a1
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = mo172732b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo172732b().toString();
    }

    @Override // nm3.InterfaceC55472a1
    public Collection<V> values() {
        Collection<V> collection = this.f219708f;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionMo172781h = mo172781h();
        this.f219708f = collectionMo172781h;
        return collectionMo172781h;
    }
}
