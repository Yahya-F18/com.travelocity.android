package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class LazyField extends LazyFieldLite {

    /* renamed from: e */
    public final MessageLite f163044e;

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.LazyField$b */
    public static class C41260b<K> implements Map.Entry<K, Object> {

        /* renamed from: d */
        public Map.Entry<K, LazyField> f163045d;

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f163045d.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            LazyField value = this.f163045d.getValue();
            if (value == null) {
                return null;
            }
            return value.m128182e();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return this.f163045d.getValue().m128187d((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public C41260b(Map.Entry<K, LazyField> entry) {
            this.f163045d = entry;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.LazyField$c */
    public static class C41261c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: d */
        public Iterator<Map.Entry<K, Object>> f163046d;

        public C41261c(Iterator<Map.Entry<K, Object>> it) {
            this.f163046d = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f163046d.next();
            return next.getValue() instanceof LazyField ? new C41260b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163046d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f163046d.remove();
        }
    }

    /* renamed from: e */
    public MessageLite m128182e() {
        return m128186c(this.f163044e);
    }

    public boolean equals(Object obj) {
        return m128182e().equals(obj);
    }

    public int hashCode() {
        return m128182e().hashCode();
    }

    public String toString() {
        return m128182e().toString();
    }
}
