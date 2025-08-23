package nm3;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import mm3.AbstractC52598f;
import mm3.C52609q;
import nm3.ConcurrentMapC55543x0.i;
import nm3.ConcurrentMapC55543x0.m;
import qm3.C62655e;

/* compiled from: MapMakerInternalMap.java */
/* renamed from: nm3.x0 */
/* loaded from: classes10.dex */
public class ConcurrentMapC55543x0<K, V, E extends i<K, V, E>, S extends m<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* renamed from: m */
    public static final a0<Object, Object, e> f219848m = new a();
    private static final long serialVersionUID = 5;

    /* renamed from: d */
    public final transient int f219849d;

    /* renamed from: e */
    public final transient int f219850e;

    /* renamed from: f */
    public final transient m<K, V, E, S>[] f219851f;

    /* renamed from: g */
    public final int f219852g;

    /* renamed from: h */
    public final AbstractC52598f<Object> f219853h;

    /* renamed from: i */
    public final transient j<K, V, E, S> f219854i;

    /* renamed from: j */
    public transient Set<K> f219855j;

    /* renamed from: k */
    public transient Collection<V> f219856k;

    /* renamed from: l */
    public transient Set<Map.Entry<K, V>> f219857l;

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$a0 */
    public interface a0<K, V, E extends i<K, V, E>> {
        /* renamed from: a */
        a0<K, V, E> mo173125a(ReferenceQueue<V> referenceQueue, E e14);

        /* renamed from: b */
        E mo173126b();

        void clear();

        V get();
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$b */
    public static abstract class b<K, V> extends AbstractConcurrentMapC55489f0<K, V> implements Serializable {
        private static final long serialVersionUID = 3;

        /* renamed from: d */
        public final o f219858d;

        /* renamed from: e */
        public final o f219859e;

        /* renamed from: f */
        public final AbstractC52598f<Object> f219860f;

        /* renamed from: g */
        public final AbstractC52598f<Object> f219861g;

        /* renamed from: h */
        public final int f219862h;

        /* renamed from: i */
        public transient ConcurrentMap<K, V> f219863i;

        public b(o oVar, o oVar2, AbstractC52598f<Object> abstractC52598f, AbstractC52598f<Object> abstractC52598f2, int i14, ConcurrentMap<K, V> concurrentMap) {
            this.f219858d = oVar;
            this.f219859e = oVar2;
            this.f219860f = abstractC52598f;
            this.f219861g = abstractC52598f2;
            this.f219862h = i14;
            this.f219863i = concurrentMap;
        }

        @Override // nm3.AbstractC55492g0
        /* renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ConcurrentMap<K, V> mo19478b() {
            return this.f219863i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: g */
        public void m173129g(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f219863i.put(object, objectInputStream.readObject());
            }
        }

        /* renamed from: h */
        public C55540w0 m173130h(ObjectInputStream objectInputStream) throws IOException {
            return new C55540w0().m173105g(objectInputStream.readInt()).m173108j(this.f219858d).m173109k(this.f219859e).m173106h(this.f219860f).m173099a(this.f219862h);
        }

        /* renamed from: j */
        public void m173131j(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.f219863i.size());
            for (Map.Entry<K, V> entry : this.f219863i.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$b0 */
    public static final class b0<K, V, E extends i<K, V, E>> extends WeakReference<V> implements a0<K, V, E> {

        /* renamed from: a */
        public final E f219864a;

        public b0(ReferenceQueue<V> referenceQueue, V v14, E e14) {
            super(v14, referenceQueue);
            this.f219864a = e14;
        }

        @Override // nm3.ConcurrentMapC55543x0.a0
        /* renamed from: a */
        public a0<K, V, E> mo173125a(ReferenceQueue<V> referenceQueue, E e14) {
            return new b0(referenceQueue, get(), e14);
        }

        @Override // nm3.ConcurrentMapC55543x0.a0
        /* renamed from: b */
        public E mo173126b() {
            return this.f219864a;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$c */
    public static abstract class c<K, V, E extends i<K, V, E>> implements i<K, V, E> {

        /* renamed from: a */
        public final K f219865a;

        /* renamed from: b */
        public final int f219866b;

        public c(K k14, int i14) {
            this.f219865a = k14;
            this.f219866b = i14;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        /* renamed from: a */
        public E mo173132a() {
            return null;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        /* renamed from: c */
        public final int mo173133c() {
            return this.f219866b;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public final K getKey() {
            return this.f219865a;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$c0 */
    public final class c0 extends AbstractC55485e<K, V> {

        /* renamed from: d */
        public final K f219867d;

        /* renamed from: e */
        public V f219868e;

        public c0(K k14, V v14) {
            this.f219867d = k14;
            this.f219868e = v14;
        }

        @Override // nm3.AbstractC55485e, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (this.f219867d.equals(entry.getKey()) && this.f219868e.equals(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // nm3.AbstractC55485e, java.util.Map.Entry
        public K getKey() {
            return this.f219867d;
        }

        @Override // nm3.AbstractC55485e, java.util.Map.Entry
        public V getValue() {
            return this.f219868e;
        }

        @Override // nm3.AbstractC55485e, java.util.Map.Entry
        public int hashCode() {
            return this.f219868e.hashCode() ^ this.f219867d.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            V v15 = (V) ConcurrentMapC55543x0.this.put(this.f219867d, v14);
            this.f219868e = v14;
            return v15;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$d */
    public static abstract class d<K, V, E extends i<K, V, E>> extends WeakReference<K> implements i<K, V, E> {

        /* renamed from: a */
        public final int f219870a;

        public d(ReferenceQueue<K> referenceQueue, K k14, int i14) {
            super(k14, referenceQueue);
            this.f219870a = i14;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        /* renamed from: a */
        public E mo173132a() {
            return null;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        /* renamed from: c */
        public final int mo173133c() {
            return this.f219870a;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public final K getKey() {
            return get();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$e */
    public static final class e implements i<Object, Object, e> {
        public e() {
            throw new AssertionError();
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        /* renamed from: c */
        public int mo173133c() {
            throw new AssertionError();
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public e mo173132a() {
            throw new AssertionError();
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public Object getValue() {
            throw new AssertionError();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$f */
    public final class f extends ConcurrentMapC55543x0<K, V, E, S>.h<Map.Entry<K, V>> {
        public f() {
            super();
        }

        @Override // java.util.Iterator
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return m173138d();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$g */
    public final class g extends AbstractSet<Map.Entry<K, V>> {
        public g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            ConcurrentMapC55543x0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = ConcurrentMapC55543x0.this.get(key)) != null && ConcurrentMapC55543x0.this.m173124o().m165236d(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return ConcurrentMapC55543x0.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && ConcurrentMapC55543x0.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ConcurrentMapC55543x0.this.size();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$h */
    public abstract class h<T> implements Iterator<T> {

        /* renamed from: d */
        public int f219873d;

        /* renamed from: e */
        public int f219874e = -1;

        /* renamed from: f */
        public m<K, V, E, S> f219875f;

        /* renamed from: g */
        public AtomicReferenceArray<E> f219876g;

        /* renamed from: h */
        public E f219877h;

        /* renamed from: i */
        public ConcurrentMapC55543x0<K, V, E, S>.c0 f219878i;

        /* renamed from: j */
        public ConcurrentMapC55543x0<K, V, E, S>.c0 f219879j;

        public h() {
            this.f219873d = ConcurrentMapC55543x0.this.f219851f.length - 1;
            m173136a();
        }

        /* renamed from: a */
        public final void m173136a() {
            this.f219878i = null;
            if (m173139e() || m173140f()) {
                return;
            }
            while (true) {
                int i14 = this.f219873d;
                if (i14 < 0) {
                    return;
                }
                m<K, V, E, S>[] mVarArr = ConcurrentMapC55543x0.this.f219851f;
                this.f219873d = i14 - 1;
                m<K, V, E, S> mVar = mVarArr[i14];
                this.f219875f = mVar;
                if (mVar.f219884e != 0) {
                    this.f219876g = this.f219875f.f219887h;
                    this.f219874e = r0.length() - 1;
                    if (m173140f()) {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public boolean m173137c(E e14) {
            try {
                Object key = e14.getKey();
                Object objM173118c = ConcurrentMapC55543x0.this.m173118c(e14);
                if (objM173118c == null) {
                    this.f219875f.m173171s();
                    return false;
                }
                this.f219878i = new c0(key, objM173118c);
                this.f219875f.m173171s();
                return true;
            } catch (Throwable th4) {
                this.f219875f.m173171s();
                throw th4;
            }
        }

        /* renamed from: d */
        public ConcurrentMapC55543x0<K, V, E, S>.c0 m173138d() {
            ConcurrentMapC55543x0<K, V, E, S>.c0 c0Var = this.f219878i;
            if (c0Var == null) {
                throw new NoSuchElementException();
            }
            this.f219879j = c0Var;
            m173136a();
            return this.f219879j;
        }

        /* renamed from: e */
        public boolean m173139e() {
            E e14 = this.f219877h;
            if (e14 == null) {
                return false;
            }
            while (true) {
                this.f219877h = (E) e14.mo173132a();
                E e15 = this.f219877h;
                if (e15 == null) {
                    return false;
                }
                if (m173137c(e15)) {
                    return true;
                }
                e14 = this.f219877h;
            }
        }

        /* renamed from: f */
        public boolean m173140f() {
            while (true) {
                int i14 = this.f219874e;
                if (i14 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f219876g;
                this.f219874e = i14 - 1;
                E e14 = atomicReferenceArray.get(i14);
                this.f219877h = e14;
                if (e14 != null && (m173137c(e14) || m173139e())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f219878i != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            C55539w.m173098c(this.f219879j != null);
            ConcurrentMapC55543x0.this.remove(this.f219879j.getKey());
            this.f219879j = null;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$i */
    public interface i<K, V, E extends i<K, V, E>> {
        /* renamed from: a */
        E mo173132a();

        /* renamed from: c */
        int mo173133c();

        K getKey();

        V getValue();
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$j */
    public interface j<K, V, E extends i<K, V, E>, S extends m<K, V, E, S>> {
        /* renamed from: a */
        o mo173141a();

        /* renamed from: b */
        E mo173142b(S s14, E e14, E e15);

        /* renamed from: c */
        o mo173143c();

        /* renamed from: d */
        E mo173144d(S s14, K k14, int i14, E e14);

        /* renamed from: e */
        void mo173145e(S s14, E e14, V v14);

        /* renamed from: f */
        S mo173146f(ConcurrentMapC55543x0<K, V, E, S> concurrentMapC55543x0, int i14);
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$k */
    public final class k extends ConcurrentMapC55543x0<K, V, E, S>.h<K> {
        public k() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            return m173138d().getKey();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$l */
    public final class l extends AbstractSet<K> {
        public l() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            ConcurrentMapC55543x0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return ConcurrentMapC55543x0.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return ConcurrentMapC55543x0.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return ConcurrentMapC55543x0.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ConcurrentMapC55543x0.this.size();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$n */
    public static final class n<K, V> extends b<K, V> {
        private static final long serialVersionUID = 3;

        public n(o oVar, o oVar2, AbstractC52598f<Object> abstractC52598f, AbstractC52598f<Object> abstractC52598f2, int i14, ConcurrentMap<K, V> concurrentMap) {
            super(oVar, oVar2, abstractC52598f, abstractC52598f2, i14, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f219863i = m173130h(objectInputStream).m173107i();
            m173129g(objectInputStream);
        }

        private Object readResolve() {
            return this.f219863i;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            m173131j(objectOutputStream);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$o */
    public static abstract class o {

        /* renamed from: d */
        public static final o f219889d = new a("STRONG", 0);

        /* renamed from: e */
        public static final o f219890e = new b("WEAK", 1);

        /* renamed from: f */
        public static final /* synthetic */ o[] f219891f = m173179a();

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$o$a */
        public enum a extends o {
            public a(String str, int i14) {
                super(str, i14, null);
            }

            @Override // nm3.ConcurrentMapC55543x0.o
            /* renamed from: b */
            public AbstractC52598f<Object> mo173180b() {
                return AbstractC52598f.m165232c();
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$o$b */
        public enum b extends o {
            public b(String str, int i14) {
                super(str, i14, null);
            }

            @Override // nm3.ConcurrentMapC55543x0.o
            /* renamed from: b */
            public AbstractC52598f<Object> mo173180b() {
                return AbstractC52598f.m165233f();
            }
        }

        public o(String str, int i14) {
        }

        /* renamed from: a */
        public static /* synthetic */ o[] m173179a() {
            return new o[]{f219889d, f219890e};
        }

        public static o valueOf(String str) {
            return (o) Enum.valueOf(o.class, str);
        }

        public static o[] values() {
            return (o[]) f219891f.clone();
        }

        /* renamed from: b */
        public abstract AbstractC52598f<Object> mo173180b();

        public /* synthetic */ o(String str, int i14, a aVar) {
            this(str, i14);
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$p */
    public static class p<K, V> extends c<K, V, p<K, V>> implements i {

        /* renamed from: c */
        public volatile V f219892c;

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$p$a */
        public static final class a<K, V> implements j<K, V, p<K, V>, q<K, V>> {

            /* renamed from: a */
            public static final a<?, ?> f219893a = new a<>();

            /* renamed from: h */
            public static <K, V> a<K, V> m173183h() {
                return (a<K, V>) f219893a;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: a */
            public o mo173141a() {
                return o.f219889d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: c */
            public o mo173143c() {
                return o.f219889d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public p<K, V> mo173142b(q<K, V> qVar, p<K, V> pVar, p<K, V> pVar2) {
                p<K, V> pVarMo173144d = mo173144d(qVar, pVar.f219865a, pVar.f219866b, pVar2);
                pVarMo173144d.f219892c = pVar.f219892c;
                return pVarMo173144d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public p<K, V> mo173144d(q<K, V> qVar, K k14, int i14, p<K, V> pVar) {
                return pVar == null ? new p<>(k14, i14, null) : new b(k14, i14, pVar);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public q<K, V> mo173146f(ConcurrentMapC55543x0<K, V, p<K, V>, q<K, V>> concurrentMapC55543x0, int i14) {
                return new q<>(concurrentMapC55543x0, i14);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo173145e(q<K, V> qVar, p<K, V> pVar, V v14) {
                pVar.f219892c = v14;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$p$b */
        public static final class b<K, V> extends p<K, V> {

            /* renamed from: d */
            public final p<K, V> f219894d;

            public b(K k14, int i14, p<K, V> pVar) {
                super(k14, i14, null);
                this.f219894d = pVar;
            }

            @Override // nm3.ConcurrentMapC55543x0.c, nm3.ConcurrentMapC55543x0.i
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public p<K, V> mo173132a() {
                return this.f219894d;
            }
        }

        public /* synthetic */ p(Object obj, int i14, a aVar) {
            this(obj, i14);
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public final V getValue() {
            return this.f219892c;
        }

        public p(K k14, int i14) {
            super(k14, i14);
            this.f219892c = null;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$r */
    public static class r<K, V> extends c<K, V, r<K, V>> implements z<K, V, r<K, V>> {

        /* renamed from: c */
        public volatile a0<K, V, r<K, V>> f219895c;

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$r$a */
        public static final class a<K, V> implements j<K, V, r<K, V>, s<K, V>> {

            /* renamed from: a */
            public static final a<?, ?> f219896a = new a<>();

            /* renamed from: h */
            public static <K, V> a<K, V> m173193h() {
                return (a<K, V>) f219896a;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: a */
            public o mo173141a() {
                return o.f219889d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: c */
            public o mo173143c() {
                return o.f219890e;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public r<K, V> mo173142b(s<K, V> sVar, r<K, V> rVar, r<K, V> rVar2) {
                if (m.m173147o(rVar)) {
                    return null;
                }
                r<K, V> rVarMo173144d = mo173144d(sVar, rVar.f219865a, rVar.f219866b, rVar2);
                rVarMo173144d.f219895c = rVar.f219895c.mo173125a(sVar.f219898j, rVarMo173144d);
                return rVarMo173144d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public r<K, V> mo173144d(s<K, V> sVar, K k14, int i14, r<K, V> rVar) {
                return rVar == null ? new r<>(k14, i14, null) : new b(k14, i14, rVar);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public s<K, V> mo173146f(ConcurrentMapC55543x0<K, V, r<K, V>, s<K, V>> concurrentMapC55543x0, int i14) {
                return new s<>(concurrentMapC55543x0, i14);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo173145e(s<K, V> sVar, r<K, V> rVar, V v14) {
                a0 a0Var = rVar.f219895c;
                rVar.f219895c = new b0(sVar.f219898j, v14, rVar);
                a0Var.clear();
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$r$b */
        public static final class b<K, V> extends r<K, V> {

            /* renamed from: d */
            public final r<K, V> f219897d;

            public b(K k14, int i14, r<K, V> rVar) {
                super(k14, i14, null);
                this.f219897d = rVar;
            }

            @Override // nm3.ConcurrentMapC55543x0.c, nm3.ConcurrentMapC55543x0.i
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public r<K, V> mo173132a() {
                return this.f219897d;
            }
        }

        public /* synthetic */ r(Object obj, int i14, a aVar) {
            this(obj, i14);
        }

        @Override // nm3.ConcurrentMapC55543x0.z
        /* renamed from: b */
        public final a0<K, V, r<K, V>> mo173192b() {
            return this.f219895c;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public final V getValue() {
            return this.f219895c.get();
        }

        public r(K k14, int i14) {
            super(k14, i14);
            this.f219895c = ConcurrentMapC55543x0.m173116n();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$t */
    public final class t extends ConcurrentMapC55543x0<K, V, E, S>.h<V> {
        public t() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            return m173138d().getValue();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$u */
    public final class u extends AbstractCollection<V> {
        public u() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            ConcurrentMapC55543x0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return ConcurrentMapC55543x0.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return ConcurrentMapC55543x0.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new t();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return ConcurrentMapC55543x0.this.size();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$v */
    public static class v<K, V> extends d<K, V, v<K, V>> implements i {

        /* renamed from: b */
        public volatile V f219901b;

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$v$a */
        public static final class a<K, V> implements j<K, V, v<K, V>, w<K, V>> {

            /* renamed from: a */
            public static final a<?, ?> f219902a = new a<>();

            /* renamed from: h */
            public static <K, V> a<K, V> m173203h() {
                return (a<K, V>) f219902a;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: a */
            public o mo173141a() {
                return o.f219890e;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: c */
            public o mo173143c() {
                return o.f219889d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public v<K, V> mo173142b(w<K, V> wVar, v<K, V> vVar, v<K, V> vVar2) {
                K key = vVar.getKey();
                if (key == null) {
                    return null;
                }
                v<K, V> vVarMo173144d = mo173144d(wVar, key, vVar.f219870a, vVar2);
                vVarMo173144d.f219901b = vVar.f219901b;
                return vVarMo173144d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public v<K, V> mo173144d(w<K, V> wVar, K k14, int i14, v<K, V> vVar) {
                return vVar == null ? new v<>(wVar.f219904j, k14, i14, null) : new b(wVar.f219904j, k14, i14, vVar, null);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public w<K, V> mo173146f(ConcurrentMapC55543x0<K, V, v<K, V>, w<K, V>> concurrentMapC55543x0, int i14) {
                return new w<>(concurrentMapC55543x0, i14);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo173145e(w<K, V> wVar, v<K, V> vVar, V v14) {
                vVar.f219901b = v14;
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$v$b */
        public static final class b<K, V> extends v<K, V> {

            /* renamed from: c */
            public final v<K, V> f219903c;

            public /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i14, v vVar, a aVar) {
                this(referenceQueue, obj, i14, vVar);
            }

            @Override // nm3.ConcurrentMapC55543x0.d, nm3.ConcurrentMapC55543x0.i
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public v<K, V> mo173132a() {
                return this.f219903c;
            }

            public b(ReferenceQueue<K> referenceQueue, K k14, int i14, v<K, V> vVar) {
                super(referenceQueue, k14, i14, null);
                this.f219903c = vVar;
            }
        }

        public /* synthetic */ v(ReferenceQueue referenceQueue, Object obj, int i14, a aVar) {
            this(referenceQueue, obj, i14);
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public final V getValue() {
            return this.f219901b;
        }

        public v(ReferenceQueue<K> referenceQueue, K k14, int i14) {
            super(referenceQueue, k14, i14);
            this.f219901b = null;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$x */
    public static class x<K, V> extends d<K, V, x<K, V>> implements z<K, V, x<K, V>> {

        /* renamed from: b */
        public volatile a0<K, V, x<K, V>> f219905b;

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$x$a */
        public static final class a<K, V> implements j<K, V, x<K, V>, y<K, V>> {

            /* renamed from: a */
            public static final a<?, ?> f219906a = new a<>();

            /* renamed from: h */
            public static <K, V> a<K, V> m173213h() {
                return (a<K, V>) f219906a;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: a */
            public o mo173141a() {
                return o.f219890e;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: c */
            public o mo173143c() {
                return o.f219890e;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public x<K, V> mo173142b(y<K, V> yVar, x<K, V> xVar, x<K, V> xVar2) {
                K key = xVar.getKey();
                if (key == null || m.m173147o(xVar)) {
                    return null;
                }
                x<K, V> xVarMo173144d = mo173144d(yVar, key, xVar.f219870a, xVar2);
                xVarMo173144d.f219905b = xVar.f219905b.mo173125a(yVar.f219909k, xVarMo173144d);
                return xVarMo173144d;
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public x<K, V> mo173144d(y<K, V> yVar, K k14, int i14, x<K, V> xVar) {
                return xVar == null ? new x<>(yVar.f219908j, k14, i14) : new b(yVar.f219908j, k14, i14, xVar);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: j, reason: merged with bridge method [inline-methods] */
            public y<K, V> mo173146f(ConcurrentMapC55543x0<K, V, x<K, V>, y<K, V>> concurrentMapC55543x0, int i14) {
                return new y<>(concurrentMapC55543x0, i14);
            }

            @Override // nm3.ConcurrentMapC55543x0.j
            /* renamed from: k, reason: merged with bridge method [inline-methods] */
            public void mo173145e(y<K, V> yVar, x<K, V> xVar, V v14) {
                a0 a0Var = xVar.f219905b;
                xVar.f219905b = new b0(yVar.f219909k, v14, xVar);
                a0Var.clear();
            }
        }

        /* compiled from: MapMakerInternalMap.java */
        /* renamed from: nm3.x0$x$b */
        public static final class b<K, V> extends x<K, V> {

            /* renamed from: c */
            public final x<K, V> f219907c;

            public b(ReferenceQueue<K> referenceQueue, K k14, int i14, x<K, V> xVar) {
                super(referenceQueue, k14, i14);
                this.f219907c = xVar;
            }

            @Override // nm3.ConcurrentMapC55543x0.d, nm3.ConcurrentMapC55543x0.i
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public x<K, V> mo173132a() {
                return this.f219907c;
            }
        }

        public x(ReferenceQueue<K> referenceQueue, K k14, int i14) {
            super(referenceQueue, k14, i14);
            this.f219905b = ConcurrentMapC55543x0.m173116n();
        }

        @Override // nm3.ConcurrentMapC55543x0.z
        /* renamed from: b */
        public final a0<K, V, x<K, V>> mo173192b() {
            return this.f219905b;
        }

        @Override // nm3.ConcurrentMapC55543x0.i
        public final V getValue() {
            return this.f219905b.get();
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$z */
    public interface z<K, V, E extends i<K, V, E>> extends i<K, V, E> {
        /* renamed from: b */
        a0<K, V, E> mo173192b();
    }

    public ConcurrentMapC55543x0(C55540w0 c55540w0, j<K, V, E, S> jVar) {
        this.f219852g = Math.min(c55540w0.m173100b(), 65536);
        this.f219853h = c55540w0.m173102d();
        this.f219854i = jVar;
        int iMin = Math.min(c55540w0.m173101c(), 1073741824);
        int i14 = 0;
        int i15 = 1;
        int i16 = 0;
        int i17 = 1;
        while (i17 < this.f219852g) {
            i16++;
            i17 <<= 1;
        }
        this.f219850e = 32 - i16;
        this.f219849d = i17 - 1;
        this.f219851f = m173120e(i17);
        int i18 = iMin / i17;
        while (i15 < (i17 * i18 < iMin ? i18 + 1 : i18)) {
            i15 <<= 1;
        }
        while (true) {
            m<K, V, E, S>[] mVarArr = this.f219851f;
            if (i14 >= mVarArr.length) {
                return;
            }
            mVarArr[i14] = m173117b(i15);
            i14++;
        }
    }

    /* renamed from: a */
    public static <K, V> ConcurrentMapC55543x0<K, V, ? extends i<K, V, ?>, ?> m173114a(C55540w0 c55540w0) {
        o oVarM173103e = c55540w0.m173103e();
        o oVar = o.f219889d;
        if (oVarM173103e == oVar && c55540w0.m173104f() == oVar) {
            return new ConcurrentMapC55543x0<>(c55540w0, p.a.m173183h());
        }
        if (c55540w0.m173103e() == oVar && c55540w0.m173104f() == o.f219890e) {
            return new ConcurrentMapC55543x0<>(c55540w0, r.a.m173193h());
        }
        o oVarM173103e2 = c55540w0.m173103e();
        o oVar2 = o.f219890e;
        if (oVarM173103e2 == oVar2 && c55540w0.m173104f() == oVar) {
            return new ConcurrentMapC55543x0<>(c55540w0, v.a.m173203h());
        }
        if (c55540w0.m173103e() == oVar2 && c55540w0.m173104f() == oVar2) {
            return new ConcurrentMapC55543x0<>(c55540w0, x.a.m173213h());
        }
        throw new AssertionError();
    }

    /* renamed from: h */
    public static int m173115h(int i14) {
        int i15 = i14 + ((i14 << 15) ^ (-12931));
        int i16 = i15 ^ (i15 >>> 10);
        int i17 = i16 + (i16 << 3);
        int i18 = i17 ^ (i17 >>> 6);
        int i19 = i18 + (i18 << 2) + (i18 << 14);
        return i19 ^ (i19 >>> 16);
    }

    /* renamed from: n */
    public static <K, V, E extends i<K, V, E>> a0<K, V, E> m173116n() {
        return (a0<K, V, E>) f219848m;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    /* renamed from: b */
    public m<K, V, E, S> m173117b(int i14) {
        return this.f219854i.mo173146f(this, i14);
    }

    /* renamed from: c */
    public V m173118c(E e14) {
        if (e14.getKey() == null) {
            return null;
        }
        return (V) e14.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (m<K, V, E, S> mVar : this.f219851f) {
            mVar.m173155a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM173119d = m173119d(obj);
        return m173123j(iM173119d).m173157c(obj, iM173119d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z14 = false;
        if (obj == null) {
            return false;
        }
        m<K, V, E, S>[] mVarArr = this.f219851f;
        long j14 = -1;
        int i14 = 0;
        while (i14 < 3) {
            int length = mVarArr.length;
            long j15 = 0;
            for (?? r102 = z14; r102 < length; r102++) {
                m<K, V, E, S> mVar = mVarArr[r102];
                int i15 = mVar.f219884e;
                AtomicReferenceArray<E> atomicReferenceArray = mVar.f219887h;
                for (?? r132 = z14; r132 < atomicReferenceArray.length(); r132++) {
                    E eMo173132a = atomicReferenceArray.get(r132);
                    while (eMo173132a != null) {
                        V vM173166m = mVar.m173166m(eMo173132a);
                        boolean z15 = z14;
                        if (vM173166m != null && m173124o().m165236d(obj, vM173166m)) {
                            return true;
                        }
                        eMo173132a = eMo173132a.mo173132a();
                        z14 = z15;
                    }
                }
                j15 += mVar.f219885f;
                z14 = z14;
            }
            boolean z16 = z14;
            if (j15 == j14) {
                return z16;
            }
            i14++;
            j14 = j15;
            z14 = z16;
        }
        return z14;
    }

    /* renamed from: d */
    public int m173119d(Object obj) {
        return m173115h(this.f219853h.m165237e(obj));
    }

    /* renamed from: e */
    public final m<K, V, E, S>[] m173120e(int i14) {
        return new m[i14];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f219857l;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.f219857l = gVar;
        return gVar;
    }

    /* renamed from: f */
    public void m173121f(E e14) {
        int iMo173133c = e14.mo173133c();
        m173123j(iMo173133c).m173174v(e14, iMo173133c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public void m173122g(a0<K, V, E> a0Var) {
        i iVarMo173126b = a0Var.mo173126b();
        int iMo173133c = iVarMo173126b.mo173133c();
        m173123j(iMo173133c).m173175w(iVarMo173126b.getKey(), iMo173133c, a0Var);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM173119d = m173119d(obj);
        return m173123j(iM173119d).m173162h(obj, iM173119d);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        m<K, V, E, S>[] mVarArr = this.f219851f;
        long j14 = 0;
        for (int i14 = 0; i14 < mVarArr.length; i14++) {
            if (mVarArr[i14].f219884e != 0) {
                return false;
            }
            j14 += mVarArr[i14].f219885f;
        }
        if (j14 == 0) {
            return true;
        }
        for (int i15 = 0; i15 < mVarArr.length; i15++) {
            if (mVarArr[i15].f219884e != 0) {
                return false;
            }
            j14 -= mVarArr[i15].f219885f;
        }
        return j14 == 0;
    }

    /* renamed from: j */
    public m<K, V, E, S> m173123j(int i14) {
        return this.f219851f[this.f219849d & (i14 >>> this.f219850e)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f219855j;
        if (set != null) {
            return set;
        }
        l lVar = new l();
        this.f219855j = lVar;
        return lVar;
    }

    /* renamed from: o */
    public AbstractC52598f<Object> m173124o() {
        return this.f219854i.mo173143c().mo173180b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k14, V v14) {
        C52609q.m165296q(k14);
        C52609q.m165296q(v14);
        int iM173119d = m173119d(k14);
        return m173123j(iM173119d).m173173u(k14, iM173119d, v14, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k14, V v14) {
        C52609q.m165296q(k14);
        C52609q.m165296q(v14);
        int iM173119d = m173119d(k14);
        return m173123j(iM173119d).m173173u(k14, iM173119d, v14, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iM173119d = m173119d(obj);
        return m173123j(iM173119d).m173176x(obj, iM173119d);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k14, V v14, V v15) {
        C52609q.m165296q(k14);
        C52609q.m165296q(v15);
        if (v14 == null) {
            return false;
        }
        int iM173119d = m173119d(k14);
        return m173123j(iM173119d).m173149B(k14, iM173119d, v14, v15);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j14 = 0;
        for (int i14 = 0; i14 < this.f219851f.length; i14++) {
            j14 += r5[i14].f219884e;
        }
        return C62655e.m194986j(j14);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f219856k;
        if (collection != null) {
            return collection;
        }
        u uVar = new u();
        this.f219856k = uVar;
        return uVar;
    }

    public Object writeReplace() {
        return new n(this.f219854i.mo173141a(), this.f219854i.mo173143c(), this.f219853h, this.f219854i.mo173143c().mo173180b(), this.f219852g, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iM173119d = m173119d(obj);
        return m173123j(iM173119d).m173177y(obj, iM173119d, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k14, V v14) {
        C52609q.m165296q(k14);
        C52609q.m165296q(v14);
        int iM173119d = m173119d(k14);
        return m173123j(iM173119d).m173148A(k14, iM173119d, v14);
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$a */
    public class a implements a0<Object, Object, e> {
        @Override // nm3.ConcurrentMapC55543x0.a0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public e mo173126b() {
            return null;
        }

        @Override // nm3.ConcurrentMapC55543x0.a0
        public Object get() {
            return null;
        }

        @Override // nm3.ConcurrentMapC55543x0.a0
        public void clear() {
        }

        @Override // nm3.ConcurrentMapC55543x0.a0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a0<Object, Object, e> mo173125a(ReferenceQueue<Object> referenceQueue, e eVar) {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$m */
    public static abstract class m<K, V, E extends i<K, V, E>, S extends m<K, V, E, S>> extends ReentrantLock {

        /* renamed from: d */
        public final ConcurrentMapC55543x0<K, V, E, S> f219883d;

        /* renamed from: e */
        public volatile int f219884e;

        /* renamed from: f */
        public int f219885f;

        /* renamed from: g */
        public int f219886g;

        /* renamed from: h */
        public volatile AtomicReferenceArray<E> f219887h;

        /* renamed from: i */
        public final AtomicInteger f219888i = new AtomicInteger();

        public m(ConcurrentMapC55543x0<K, V, E, S> concurrentMapC55543x0, int i14) {
            this.f219883d = concurrentMapC55543x0;
            m173167n(m173170r(i14));
        }

        /* renamed from: o */
        public static <K, V, E extends i<K, V, E>> boolean m173147o(E e14) {
            return e14.getValue() == null;
        }

        /* renamed from: A */
        public V m173148A(K k14, int i14, V v14) {
            lock();
            try {
                m173172t();
                AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                int length = (atomicReferenceArray.length() - 1) & i14;
                i iVar = (i) atomicReferenceArray.get(length);
                for (i iVarMo173132a = iVar; iVarMo173132a != null; iVarMo173132a = iVarMo173132a.mo173132a()) {
                    Object key = iVarMo173132a.getKey();
                    if (iVarMo173132a.mo173133c() == i14 && key != null && this.f219883d.f219853h.m165236d(k14, key)) {
                        V v15 = (V) iVarMo173132a.getValue();
                        if (v15 != null) {
                            this.f219885f++;
                            m173153F(iVarMo173132a, v14);
                            return v15;
                        }
                        if (m173147o(iVarMo173132a)) {
                            this.f219885f++;
                            i iVarM173178z = m173178z(iVar, iVarMo173132a);
                            int i15 = this.f219884e - 1;
                            atomicReferenceArray.set(length, iVarM173178z);
                            this.f219884e = i15;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* renamed from: B */
        public boolean m173149B(K k14, int i14, V v14, V v15) {
            lock();
            try {
                m173172t();
                AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                int length = (atomicReferenceArray.length() - 1) & i14;
                i iVar = (i) atomicReferenceArray.get(length);
                for (i iVarMo173132a = iVar; iVarMo173132a != null; iVarMo173132a = iVarMo173132a.mo173132a()) {
                    Object key = iVarMo173132a.getKey();
                    if (iVarMo173132a.mo173133c() == i14 && key != null && this.f219883d.f219853h.m165236d(k14, key)) {
                        Object value = iVarMo173132a.getValue();
                        if (value != null) {
                            if (!this.f219883d.m173124o().m165236d(v14, value)) {
                                return false;
                            }
                            this.f219885f++;
                            m173153F(iVarMo173132a, v15);
                            return true;
                        }
                        if (m173147o(iVarMo173132a)) {
                            this.f219885f++;
                            i iVarM173178z = m173178z(iVar, iVarMo173132a);
                            int i15 = this.f219884e - 1;
                            atomicReferenceArray.set(length, iVarM173178z);
                            this.f219884e = i15;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* renamed from: C */
        public void m173150C() {
            m173151D();
        }

        /* renamed from: D */
        public void m173151D() {
            if (tryLock()) {
                try {
                    mo173169q();
                    this.f219888i.set(0);
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: E */
        public abstract S mo173152E();

        /* renamed from: F */
        public void m173153F(E e14, V v14) {
            this.f219883d.f219854i.mo173145e(mo173152E(), e14, v14);
        }

        /* renamed from: G */
        public void m173154G() {
            if (tryLock()) {
                try {
                    mo173169q();
                } finally {
                    unlock();
                }
            }
        }

        /* renamed from: a */
        public void m173155a() {
            if (this.f219884e != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                    for (int i14 = 0; i14 < atomicReferenceArray.length(); i14++) {
                        atomicReferenceArray.set(i14, null);
                    }
                    mo173168p();
                    this.f219888i.set(0);
                    this.f219885f++;
                    this.f219884e = 0;
                    unlock();
                } catch (Throwable th4) {
                    unlock();
                    throw th4;
                }
            }
        }

        /* renamed from: b */
        public <T> void m173156b(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        /* renamed from: c */
        public boolean m173157c(Object obj, int i14) {
            try {
                boolean z14 = false;
                if (this.f219884e == 0) {
                    return false;
                }
                i iVarM173165l = m173165l(obj, i14);
                if (iVarM173165l != null) {
                    if (iVarM173165l.getValue() != null) {
                        z14 = true;
                    }
                }
                return z14;
            } finally {
                m173171s();
            }
        }

        /* renamed from: d */
        public E m173158d(E e14, E e15) {
            return (E) this.f219883d.f219854i.mo173142b(mo173152E(), e14, e15);
        }

        /* renamed from: e */
        public void m173159e(ReferenceQueue<K> referenceQueue) {
            int i14 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f219883d.m173121f((i) referencePoll);
                i14++;
            } while (i14 != 16);
        }

        /* renamed from: f */
        public void m173160f(ReferenceQueue<V> referenceQueue) {
            int i14 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f219883d.m173122g((a0) referencePoll);
                i14++;
            } while (i14 != 16);
        }

        /* renamed from: g */
        public void m173161g() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i14 = this.f219884e;
            AtomicReferenceArray<E> atomicReferenceArrayM173170r = m173170r(length << 1);
            this.f219886g = (atomicReferenceArrayM173170r.length() * 3) / 4;
            int length2 = atomicReferenceArrayM173170r.length() - 1;
            for (int i15 = 0; i15 < length; i15++) {
                E eMo173132a = atomicReferenceArray.get(i15);
                if (eMo173132a != null) {
                    i iVarMo173132a = eMo173132a.mo173132a();
                    int iMo173133c = eMo173132a.mo173133c() & length2;
                    if (iVarMo173132a == null) {
                        atomicReferenceArrayM173170r.set(iMo173133c, eMo173132a);
                    } else {
                        i iVar = eMo173132a;
                        while (iVarMo173132a != null) {
                            int iMo173133c2 = iVarMo173132a.mo173133c() & length2;
                            if (iMo173133c2 != iMo173133c) {
                                iVar = iVarMo173132a;
                                iMo173133c = iMo173133c2;
                            }
                            iVarMo173132a = iVarMo173132a.mo173132a();
                        }
                        atomicReferenceArrayM173170r.set(iMo173133c, iVar);
                        while (eMo173132a != iVar) {
                            int iMo173133c3 = eMo173132a.mo173133c() & length2;
                            i iVarM173158d = m173158d(eMo173132a, (i) atomicReferenceArrayM173170r.get(iMo173133c3));
                            if (iVarM173158d != null) {
                                atomicReferenceArrayM173170r.set(iMo173133c3, iVarM173158d);
                            } else {
                                i14--;
                            }
                            eMo173132a = eMo173132a.mo173132a();
                        }
                    }
                }
            }
            this.f219887h = atomicReferenceArrayM173170r;
            this.f219884e = i14;
        }

        /* renamed from: h */
        public V m173162h(Object obj, int i14) {
            try {
                i iVarM173165l = m173165l(obj, i14);
                if (iVarM173165l == null) {
                    m173171s();
                    return null;
                }
                V v14 = (V) iVarM173165l.getValue();
                if (v14 == null) {
                    m173154G();
                }
                return v14;
            } finally {
                m173171s();
            }
        }

        /* renamed from: i */
        public E m173163i(Object obj, int i14) {
            if (this.f219884e == 0) {
                return null;
            }
            for (E e14 = (E) m173164j(i14); e14 != null; e14 = (E) e14.mo173132a()) {
                if (e14.mo173133c() == i14) {
                    Object key = e14.getKey();
                    if (key == null) {
                        m173154G();
                    } else if (this.f219883d.f219853h.m165236d(obj, key)) {
                        return e14;
                    }
                }
            }
            return null;
        }

        /* renamed from: j */
        public E m173164j(int i14) {
            return this.f219887h.get(i14 & (r1.length() - 1));
        }

        /* renamed from: l */
        public E m173165l(Object obj, int i14) {
            return (E) m173163i(obj, i14);
        }

        /* renamed from: m */
        public V m173166m(E e14) {
            if (e14.getKey() == null) {
                m173154G();
                return null;
            }
            V v14 = (V) e14.getValue();
            if (v14 != null) {
                return v14;
            }
            m173154G();
            return null;
        }

        /* renamed from: n */
        public void m173167n(AtomicReferenceArray<E> atomicReferenceArray) {
            this.f219886g = (atomicReferenceArray.length() * 3) / 4;
            this.f219887h = atomicReferenceArray;
        }

        /* renamed from: r */
        public AtomicReferenceArray<E> m173170r(int i14) {
            return new AtomicReferenceArray<>(i14);
        }

        /* renamed from: s */
        public void m173171s() {
            if ((this.f219888i.incrementAndGet() & 63) == 0) {
                m173150C();
            }
        }

        /* renamed from: t */
        public void m173172t() {
            m173151D();
        }

        /* renamed from: u */
        public V m173173u(K k14, int i14, V v14, boolean z14) {
            lock();
            try {
                m173172t();
                int i15 = this.f219884e + 1;
                if (i15 > this.f219886g) {
                    m173161g();
                    i15 = this.f219884e + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                int length = (atomicReferenceArray.length() - 1) & i14;
                i iVar = (i) atomicReferenceArray.get(length);
                for (i iVarMo173132a = iVar; iVarMo173132a != null; iVarMo173132a = iVarMo173132a.mo173132a()) {
                    Object key = iVarMo173132a.getKey();
                    if (iVarMo173132a.mo173133c() == i14 && key != null && this.f219883d.f219853h.m165236d(k14, key)) {
                        V v15 = (V) iVarMo173132a.getValue();
                        if (v15 == null) {
                            this.f219885f++;
                            m173153F(iVarMo173132a, v14);
                            this.f219884e = this.f219884e;
                            unlock();
                            return null;
                        }
                        if (z14) {
                            unlock();
                            return v15;
                        }
                        this.f219885f++;
                        m173153F(iVarMo173132a, v14);
                        unlock();
                        return v15;
                    }
                }
                this.f219885f++;
                i iVarMo173144d = this.f219883d.f219854i.mo173144d(mo173152E(), k14, i14, iVar);
                m173153F(iVarMo173144d, v14);
                atomicReferenceArray.set(length, iVarMo173144d);
                this.f219884e = i15;
                unlock();
                return null;
            } catch (Throwable th4) {
                unlock();
                throw th4;
            }
        }

        /* renamed from: v */
        public boolean m173174v(E e14, int i14) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                int length = i14 & (atomicReferenceArray.length() - 1);
                i iVar = (i) atomicReferenceArray.get(length);
                for (i iVarMo173132a = iVar; iVarMo173132a != null; iVarMo173132a = iVarMo173132a.mo173132a()) {
                    if (iVarMo173132a == e14) {
                        this.f219885f++;
                        i iVarM173178z = m173178z(iVar, iVarMo173132a);
                        int i15 = this.f219884e - 1;
                        atomicReferenceArray.set(length, iVarM173178z);
                        this.f219884e = i15;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        /* renamed from: w */
        public boolean m173175w(K k14, int i14, a0<K, V, E> a0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                int length = (atomicReferenceArray.length() - 1) & i14;
                i iVar = (i) atomicReferenceArray.get(length);
                for (i iVarMo173132a = iVar; iVarMo173132a != null; iVarMo173132a = iVarMo173132a.mo173132a()) {
                    Object key = iVarMo173132a.getKey();
                    if (iVarMo173132a.mo173133c() == i14 && key != null && this.f219883d.f219853h.m165236d(k14, key)) {
                        if (((z) iVarMo173132a).mo173192b() != a0Var) {
                            return false;
                        }
                        this.f219885f++;
                        i iVarM173178z = m173178z(iVar, iVarMo173132a);
                        int i15 = this.f219884e - 1;
                        atomicReferenceArray.set(length, iVarM173178z);
                        this.f219884e = i15;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        /* renamed from: x */
        public V m173176x(Object obj, int i14) {
            lock();
            try {
                m173172t();
                AtomicReferenceArray<E> atomicReferenceArray = this.f219887h;
                int length = (atomicReferenceArray.length() - 1) & i14;
                i iVar = (i) atomicReferenceArray.get(length);
                for (i iVarMo173132a = iVar; iVarMo173132a != null; iVarMo173132a = iVarMo173132a.mo173132a()) {
                    Object key = iVarMo173132a.getKey();
                    if (iVarMo173132a.mo173133c() == i14 && key != null && this.f219883d.f219853h.m165236d(obj, key)) {
                        V v14 = (V) iVarMo173132a.getValue();
                        if (v14 == null && !m173147o(iVarMo173132a)) {
                            return null;
                        }
                        this.f219885f++;
                        i iVarM173178z = m173178z(iVar, iVarMo173132a);
                        int i15 = this.f219884e - 1;
                        atomicReferenceArray.set(length, iVarM173178z);
                        this.f219884e = i15;
                        return v14;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.f219883d.m173124o().m165236d(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (m173147o(r4) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.f219885f++;
            r9 = m173178z(r3, r4);
            r10 = r8.f219884e - 1;
            r0.set(r1, r9);
            r8.f219884e = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return false;
         */
        /* renamed from: y */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean m173177y(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.m173172t()     // Catch: java.lang.Throwable -> L5c
                java.util.concurrent.atomic.AtomicReferenceArray<E extends nm3.x0$i<K, V, E>> r0 = r8.f219887h     // Catch: java.lang.Throwable -> L5c
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L5c
                nm3.x0$i r3 = (nm3.ConcurrentMapC55543x0.i) r3     // Catch: java.lang.Throwable -> L5c
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L5c
                int r7 = r4.mo173133c()     // Catch: java.lang.Throwable -> L5c
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                nm3.x0<K, V, E extends nm3.x0$i<K, V, E>, S extends nm3.x0$m<K, V, E, S>> r7 = r8.f219883d     // Catch: java.lang.Throwable -> L5c
                mm3.f<java.lang.Object> r7 = r7.f219853h     // Catch: java.lang.Throwable -> L5c
                boolean r6 = r7.m165236d(r9, r6)     // Catch: java.lang.Throwable -> L5c
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L5c
                nm3.x0<K, V, E extends nm3.x0$i<K, V, E>, S extends nm3.x0$m<K, V, E, S>> r10 = r8.f219883d     // Catch: java.lang.Throwable -> L5c
                mm3.f r10 = r10.m173124o()     // Catch: java.lang.Throwable -> L5c
                boolean r9 = r10.m165236d(r11, r9)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L41
                r5 = r2
                goto L47
            L41:
                boolean r9 = m173147o(r4)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L5e
            L47:
                int r9 = r8.f219885f     // Catch: java.lang.Throwable -> L5c
                int r9 = r9 + r2
                r8.f219885f = r9     // Catch: java.lang.Throwable -> L5c
                nm3.x0$i r9 = r8.m173178z(r3, r4)     // Catch: java.lang.Throwable -> L5c
                int r10 = r8.f219884e     // Catch: java.lang.Throwable -> L5c
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L5c
                r8.f219884e = r10     // Catch: java.lang.Throwable -> L5c
                r8.unlock()
                return r5
            L5c:
                r9 = move-exception
                goto L6b
            L5e:
                r8.unlock()
                return r5
            L62:
                nm3.x0$i r4 = r4.mo173132a()     // Catch: java.lang.Throwable -> L5c
                goto L16
            L67:
                r8.unlock()
                return r5
            L6b:
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: nm3.ConcurrentMapC55543x0.m.m173177y(java.lang.Object, int, java.lang.Object):boolean");
        }

        /* renamed from: z */
        public E m173178z(E e14, E e15) {
            int i14 = this.f219884e;
            E e16 = (E) e15.mo173132a();
            while (e14 != e15) {
                i iVarM173158d = m173158d(e14, e16);
                if (iVarM173158d != null) {
                    e16 = (E) iVarM173158d;
                } else {
                    i14--;
                }
                e14 = (E) e14.mo173132a();
            }
            this.f219884e = i14;
            return e16;
        }

        /* renamed from: p */
        public void mo173168p() {
        }

        /* renamed from: q */
        public void mo173169q() {
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$q */
    public static final class q<K, V> extends m<K, V, p<K, V>, q<K, V>> {
        public q(ConcurrentMapC55543x0<K, V, p<K, V>, q<K, V>> concurrentMapC55543x0, int i14) {
            super(concurrentMapC55543x0, i14);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public q<K, V> mo173152E() {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$s */
    public static final class s<K, V> extends m<K, V, r<K, V>, s<K, V>> {

        /* renamed from: j */
        public final ReferenceQueue<V> f219898j;

        public s(ConcurrentMapC55543x0<K, V, r<K, V>, s<K, V>> concurrentMapC55543x0, int i14) {
            super(concurrentMapC55543x0, i14);
            this.f219898j = new ReferenceQueue<>();
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: p */
        public void mo173168p() {
            m173156b(this.f219898j);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: q */
        public void mo173169q() {
            m173160f(this.f219898j);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public s<K, V> mo173152E() {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$w */
    public static final class w<K, V> extends m<K, V, v<K, V>, w<K, V>> {

        /* renamed from: j */
        public final ReferenceQueue<K> f219904j;

        public w(ConcurrentMapC55543x0<K, V, v<K, V>, w<K, V>> concurrentMapC55543x0, int i14) {
            super(concurrentMapC55543x0, i14);
            this.f219904j = new ReferenceQueue<>();
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: p */
        public void mo173168p() {
            m173156b(this.f219904j);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: q */
        public void mo173169q() {
            m173159e(this.f219904j);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public w<K, V> mo173152E() {
            return this;
        }
    }

    /* compiled from: MapMakerInternalMap.java */
    /* renamed from: nm3.x0$y */
    public static final class y<K, V> extends m<K, V, x<K, V>, y<K, V>> {

        /* renamed from: j */
        public final ReferenceQueue<K> f219908j;

        /* renamed from: k */
        public final ReferenceQueue<V> f219909k;

        public y(ConcurrentMapC55543x0<K, V, x<K, V>, y<K, V>> concurrentMapC55543x0, int i14) {
            super(concurrentMapC55543x0, i14);
            this.f219908j = new ReferenceQueue<>();
            this.f219909k = new ReferenceQueue<>();
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: p */
        public void mo173168p() {
            m173156b(this.f219908j);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: q */
        public void mo173169q() {
            m173159e(this.f219908j);
            m173160f(this.f219909k);
        }

        @Override // nm3.ConcurrentMapC55543x0.m
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public y<K, V> mo173152E() {
            return this;
        }
    }
}
