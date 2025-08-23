package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: LazyField.java */
/* renamed from: androidx.datastore.preferences.protobuf.b0 */
/* loaded from: classes.dex */
public class C3869b0 extends C3872c0 {

    /* renamed from: f */
    public final InterfaceC3911p0 f21489f;

    /* compiled from: LazyField.java */
    /* renamed from: androidx.datastore.preferences.protobuf.b0$b */
    public static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: d */
        public Map.Entry<K, C3869b0> f21490d;

        /* renamed from: a */
        public C3869b0 m17092a() {
            return this.f21490d.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f21490d.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            C3869b0 value = this.f21490d.getValue();
            if (value == null) {
                return null;
            }
            return value.m17091f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof InterfaceC3911p0) {
                return this.f21490d.getValue().m17106d((InterfaceC3911p0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, C3869b0> entry) {
            this.f21490d = entry;
        }
    }

    /* compiled from: LazyField.java */
    /* renamed from: androidx.datastore.preferences.protobuf.b0$c */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: d */
        public Iterator<Map.Entry<K, Object>> f21491d;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f21491d = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f21491d.next();
            return next.getValue() instanceof C3869b0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21491d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f21491d.remove();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.C3872c0
    public boolean equals(Object obj) {
        return m17091f().equals(obj);
    }

    /* renamed from: f */
    public InterfaceC3911p0 m17091f() {
        return m17105c(this.f21489f);
    }

    @Override // androidx.datastore.preferences.protobuf.C3872c0
    public int hashCode() {
        return m17091f().hashCode();
    }

    public String toString() {
        return m17091f().toString();
    }
}
