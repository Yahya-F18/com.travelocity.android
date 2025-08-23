package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: LazyField.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.c0 */
/* loaded from: classes10.dex */
public class C19224c0 extends C19227d0 {

    /* renamed from: f */
    public final InterfaceC19266q0 f63462f;

    /* compiled from: LazyField.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.c0$b */
    public static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: d */
        public Map.Entry<K, C19224c0> f63463d;

        /* renamed from: a */
        public C19224c0 m52438a() {
            return this.f63463d.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f63463d.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            C19224c0 value = this.f63463d.getValue();
            if (value == null) {
                return null;
            }
            return value.m52437f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof InterfaceC19266q0) {
                return this.f63463d.getValue().m52451d((InterfaceC19266q0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, C19224c0> entry) {
            this.f63463d = entry;
        }
    }

    /* compiled from: LazyField.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.c0$c */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: d */
        public Iterator<Map.Entry<K, Object>> f63464d;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f63464d = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f63464d.next();
            return next.getValue() instanceof C19224c0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f63464d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f63464d.remove();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19227d0
    public boolean equals(Object obj) {
        return m52437f().equals(obj);
    }

    /* renamed from: f */
    public InterfaceC19266q0 m52437f() {
        return m52450c(this.f63462f);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19227d0
    public int hashCode() {
        return m52437f().hashCode();
    }

    public String toString() {
        return m52437f().toString();
    }
}
