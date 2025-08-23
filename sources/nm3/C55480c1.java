package nm3;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import mm3.C52609q;
import mm3.InterfaceC52616x;

/* compiled from: Multimaps.java */
/* renamed from: nm3.c1 */
/* loaded from: classes10.dex */
public final class C55480c1 {

    /* compiled from: Multimaps.java */
    /* renamed from: nm3.c1$a */
    public static class a<K, V> extends AbstractC55478c<K, V> {
        private static final long serialVersionUID = 0;

        /* renamed from: j */
        public transient InterfaceC52616x<? extends List<V>> f219665j;

        public a(Map<K, Collection<V>> map, InterfaceC52616x<? extends List<V>> interfaceC52616x) {
            super(map);
            this.f219665j = (InterfaceC52616x) C52609q.m165296q(interfaceC52616x);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f219665j = (InterfaceC52616x) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            m172778A((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f219665j);
            objectOutputStream.writeObject(m172784t());
        }

        @Override // nm3.AbstractC55482d
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public List<V> mo172768u() {
            return this.f219665j.get();
        }

        @Override // nm3.AbstractC55488f
        /* renamed from: e */
        public Map<K, Collection<V>> mo172766e() {
            return m172786w();
        }

        @Override // nm3.AbstractC55488f
        /* renamed from: g */
        public Set<K> mo172767g() {
            return m172787x();
        }
    }

    /* compiled from: Multimaps.java */
    /* renamed from: nm3.c1$b */
    public static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        /* renamed from: b */
        public abstract InterfaceC55472a1<K, V> mo172769b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo172769b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo172769b().mo172733c(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo172769b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo172769b().size();
        }
    }

    /* renamed from: a */
    public static boolean m172763a(InterfaceC55472a1<?, ?> interfaceC55472a1, Object obj) {
        if (obj == interfaceC55472a1) {
            return true;
        }
        if (obj instanceof InterfaceC55472a1) {
            return interfaceC55472a1.mo172732b().equals(((InterfaceC55472a1) obj).mo172732b());
        }
        return false;
    }

    /* renamed from: b */
    public static <K, V> InterfaceC55534u0<K, V> m172764b(Map<K, Collection<V>> map, InterfaceC52616x<? extends List<V>> interfaceC52616x) {
        return new a(map, interfaceC52616x);
    }
}
