package nm3;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import mm3.C52603k;
import nm3.AbstractC55501j0;
import nm3.AbstractC55510m0;
import nm3.AbstractC55513n0;
import nm3.AbstractC55519p0;
import nm3.AbstractC55525r0;
import nm3.C55532t1;

/* compiled from: ImmutableSetMultimap.java */
/* renamed from: nm3.q0 */
/* loaded from: classes10.dex */
public class C55522q0<K, V> extends AbstractC55513n0<K, V> implements InterfaceC55535u1<K, V> {
    private static final long serialVersionUID = 0;

    /* renamed from: j */
    public final transient AbstractC55519p0<V> f219796j;

    /* renamed from: k */
    public transient AbstractC55519p0<Map.Entry<K, V>> f219797k;

    /* compiled from: ImmutableSetMultimap.java */
    /* renamed from: nm3.q0$a */
    public static final class a<K, V> extends AbstractC55513n0.c<K, V> {
        /* renamed from: a */
        public C55522q0<K, V> m173000a() {
            Map<K, AbstractC55501j0.b<V>> map = this.f219755a;
            if (map == null) {
                return C55522q0.m172996y();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.f219756b;
            if (comparator != null) {
                collectionEntrySet = AbstractC55496h1.m172847b(comparator).m172851e().m172850c(collectionEntrySet);
            }
            return C55522q0.m172995w(collectionEntrySet, this.f219757c);
        }
    }

    /* compiled from: ImmutableSetMultimap.java */
    /* renamed from: nm3.q0$b */
    public static final class b<K, V> extends AbstractC55519p0<Map.Entry<K, V>> {

        /* renamed from: f */
        public final transient C55522q0<K, V> f219798f;

        public b(C55522q0<K, V> c55522q0) {
            this.f219798f = c55522q0;
        }

        @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f219798f.mo172733c(entry.getKey(), entry.getValue());
        }

        @Override // nm3.AbstractC55501j0
        /* renamed from: n */
        public boolean mo172861n() {
            return false;
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* renamed from: o */
        public AbstractC55477b2<Map.Entry<K, V>> iterator() {
            return this.f219798f.mo172782i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f219798f.size();
        }

        @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* compiled from: ImmutableSetMultimap.java */
    /* renamed from: nm3.q0$c */
    public static final class c {

        /* renamed from: a */
        public static final C55532t1.b<? super C55522q0<?, ?>> f219799a = C55532t1.m173066a(C55522q0.class, "emptySet");
    }

    public C55522q0(AbstractC55510m0<K, AbstractC55519p0<V>> abstractC55510m0, int i14, Comparator<? super V> comparator) {
        super(abstractC55510m0, i14);
        this.f219796j = m172994u(comparator);
    }

    /* renamed from: A */
    public static <V> AbstractC55519p0<V> m172992A(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? AbstractC55519p0.m172983w(collection) : AbstractC55525r0.m173013N(comparator, collection);
    }

    /* renamed from: B */
    public static <V> AbstractC55519p0.a<V> m172993B(Comparator<? super V> comparator) {
        return comparator == null ? new AbstractC55519p0.a<>() : new AbstractC55525r0.a(comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i14 = objectInputStream.readInt();
        if (i14 < 0) {
            throw new InvalidObjectException("Invalid key count " + i14);
        }
        AbstractC55510m0.a aVarM172914a = AbstractC55510m0.m172914a();
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i17 = objectInputStream.readInt();
            if (i17 <= 0) {
                throw new InvalidObjectException("Invalid value count " + i17);
            }
            AbstractC55519p0.a aVarM172993B = m172993B(comparator);
            for (int i18 = 0; i18 < i17; i18++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                aVarM172993B.mo172869a(object2);
            }
            AbstractC55519p0 abstractC55519p0Mo172990l = aVarM172993B.mo172990l();
            if (abstractC55519p0Mo172990l.size() != i17) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            aVarM172914a.m172937f(object, abstractC55519p0Mo172990l);
            i15 += i17;
        }
        try {
            AbstractC55513n0.e.f219760a.m173069b(this, aVarM172914a.m172934c());
            AbstractC55513n0.e.f219761b.m173068a(this, i15);
            c.f219799a.m173069b(this, m172994u(comparator));
        } catch (IllegalArgumentException e14) {
            throw ((InvalidObjectException) new InvalidObjectException(e14.getMessage()).initCause(e14));
        }
    }

    /* renamed from: u */
    public static <V> AbstractC55519p0<V> m172994u(Comparator<? super V> comparator) {
        return comparator == null ? AbstractC55519p0.m172969C() : AbstractC55525r0.m173014S(comparator);
    }

    /* renamed from: w */
    public static <K, V> C55522q0<K, V> m172995w(Collection<? extends Map.Entry<K, AbstractC55501j0.b<V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m172996y();
        }
        AbstractC55510m0.a aVar = new AbstractC55510m0.a(collection.size());
        int size = 0;
        for (Map.Entry<K, AbstractC55501j0.b<V>> entry : collection) {
            K key = entry.getKey();
            AbstractC55519p0 abstractC55519p0M172992A = m172992A(comparator, ((AbstractC55519p0.a) entry.getValue()).mo172990l());
            if (!abstractC55519p0M172992A.isEmpty()) {
                aVar.m172937f(key, abstractC55519p0M172992A);
                size += abstractC55519p0M172992A.size();
            }
        }
        return new C55522q0<>(aVar.m172934c(), size, comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(m172999z());
        C55532t1.m173067b(this, objectOutputStream);
    }

    /* renamed from: y */
    public static <K, V> C55522q0<K, V> m172996y() {
        return C55486e0.f219704l;
    }

    @Override // nm3.AbstractC55513n0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public AbstractC55519p0<Map.Entry<K, V>> mo172731a() {
        AbstractC55519p0<Map.Entry<K, V>> abstractC55519p0 = this.f219797k;
        if (abstractC55519p0 != null) {
            return abstractC55519p0;
        }
        b bVar = new b(this);
        this.f219797k = bVar;
        return bVar;
    }

    @Override // nm3.AbstractC55513n0
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC55519p0<V> get(K k14) {
        return (AbstractC55519p0) C52603k.m165254a((AbstractC55519p0) this.f219746h.get(k14), this.f219796j);
    }

    /* renamed from: z */
    public Comparator<? super V> m172999z() {
        AbstractC55519p0<V> abstractC55519p0 = this.f219796j;
        if (abstractC55519p0 instanceof AbstractC55525r0) {
            return ((AbstractC55525r0) abstractC55519p0).comparator();
        }
        return null;
    }
}
