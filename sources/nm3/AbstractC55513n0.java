package nm3;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nm3.AbstractC55501j0;
import nm3.C55532t1;

/* compiled from: ImmutableMultimap.java */
/* renamed from: nm3.n0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55513n0<K, V> extends AbstractC55494h<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: h */
    public final transient AbstractC55510m0<K, ? extends AbstractC55501j0<V>> f219746h;

    /* renamed from: i */
    public final transient int f219747i;

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: nm3.n0$a */
    public class a extends AbstractC55477b2<Map.Entry<K, V>> {

        /* renamed from: d */
        public final Iterator<? extends Map.Entry<K, ? extends AbstractC55501j0<V>>> f219748d;

        /* renamed from: e */
        public K f219749e = null;

        /* renamed from: f */
        public Iterator<V> f219750f = C55531t0.m173049h();

        public a() {
            this.f219748d = AbstractC55513n0.this.f219746h.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.f219750f.hasNext()) {
                Map.Entry<K, ? extends AbstractC55501j0<V>> next = this.f219748d.next();
                this.f219749e = next.getKey();
                this.f219750f = next.getValue().iterator();
            }
            K k14 = this.f219749e;
            Objects.requireNonNull(k14);
            return C55549z0.m173292d(k14, this.f219750f.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f219750f.hasNext() || this.f219748d.hasNext();
        }
    }

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: nm3.n0$b */
    public class b extends AbstractC55477b2<V> {

        /* renamed from: d */
        public Iterator<? extends AbstractC55501j0<V>> f219752d;

        /* renamed from: e */
        public Iterator<V> f219753e = C55531t0.m173049h();

        public b() {
            this.f219752d = AbstractC55513n0.this.f219746h.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f219753e.hasNext() || this.f219752d.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f219753e.hasNext()) {
                this.f219753e = this.f219752d.next().iterator();
            }
            return this.f219753e.next();
        }
    }

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: nm3.n0$c */
    public static class c<K, V> {

        /* renamed from: a */
        public Map<K, AbstractC55501j0.b<V>> f219755a;

        /* renamed from: b */
        public Comparator<? super K> f219756b;

        /* renamed from: c */
        public Comparator<? super V> f219757c;

        /* renamed from: d */
        public int f219758d = 4;
    }

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: nm3.n0$d */
    public static class d<K, V> extends AbstractC55501j0<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;

        /* renamed from: e */
        public final AbstractC55513n0<K, V> f219759e;

        public d(AbstractC55513n0<K, V> abstractC55513n0) {
            this.f219759e = abstractC55513n0;
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f219759e.mo172733c(entry.getKey(), entry.getValue());
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: o */
        public AbstractC55477b2<Map.Entry<K, V>> iterator() {
            return this.f219759e.mo172782i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f219759e.size();
        }

        @Override // nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: nm3.n0$e */
    public static class e {

        /* renamed from: a */
        public static final C55532t1.b<? super AbstractC55513n0<?, ?>> f219760a = C55532t1.m173066a(AbstractC55513n0.class, "map");

        /* renamed from: b */
        public static final C55532t1.b<? super AbstractC55513n0<?, ?>> f219761b = C55532t1.m173066a(AbstractC55513n0.class, "size");
    }

    /* compiled from: ImmutableMultimap.java */
    /* renamed from: nm3.n0$f */
    public static final class f<K, V> extends AbstractC55501j0<V> {
        private static final long serialVersionUID = 0;

        /* renamed from: e */
        public final transient AbstractC55513n0<K, V> f219762e;

        public f(AbstractC55513n0<K, V> abstractC55513n0) {
            this.f219762e = abstractC55513n0;
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f219762e.mo172835d(obj);
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: i */
        public int mo172857i(Object[] objArr, int i14) {
            AbstractC55477b2<? extends AbstractC55501j0<V>> it = this.f219762e.f219746h.values().iterator();
            while (it.hasNext()) {
                i14 = it.next().mo172857i(objArr, i14);
            }
            return i14;
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: o */
        public AbstractC55477b2<V> iterator() {
            return this.f219762e.mo172783l();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f219762e.size();
        }

        @Override // nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public AbstractC55513n0(AbstractC55510m0<K, ? extends AbstractC55501j0<V>> abstractC55510m0, int i14) {
        this.f219746h = abstractC55510m0;
        this.f219747i = i14;
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    /* renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo172733c(Object obj, Object obj2) {
        return super.mo172733c(obj, obj2);
    }

    @Override // nm3.InterfaceC55472a1
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: d */
    public boolean mo172835d(Object obj) {
        return obj != null && super.mo172835d(obj);
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: e */
    public Map<K, Collection<V>> mo172766e() {
        throw new AssertionError("should never be called");
    }

    @Override // nm3.AbstractC55488f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: g */
    public Set<K> mo172767g() {
        throw new AssertionError("unreachable");
    }

    @Override // nm3.AbstractC55488f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    /* renamed from: m */
    public AbstractC55510m0<K, Collection<V>> mo172732b() {
        return this.f219746h;
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC55501j0<Map.Entry<K, V>> mo172780f() {
        return new d(this);
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC55501j0<V> mo172781h() {
        return new f(this);
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC55501j0<Map.Entry<K, V>> mo172731a() {
        return (AbstractC55501j0) super.mo172731a();
    }

    @Override // nm3.InterfaceC55472a1
    @Deprecated
    public final boolean put(K k14, V v14) {
        throw new UnsupportedOperationException();
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC55477b2<Map.Entry<K, V>> mo172782i() {
        return new a();
    }

    @Override // nm3.InterfaceC55472a1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC55501j0<V> get(K k14);

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // nm3.AbstractC55488f
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC55477b2<V> mo172783l() {
        return new b();
    }

    @Override // nm3.InterfaceC55472a1
    public int size() {
        return this.f219747i;
    }

    @Override // nm3.AbstractC55488f, nm3.InterfaceC55472a1
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public AbstractC55501j0<V> values() {
        return (AbstractC55501j0) super.values();
    }

    @Override // nm3.AbstractC55488f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
