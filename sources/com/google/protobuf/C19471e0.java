package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* compiled from: LazyField.java */
/* renamed from: com.google.protobuf.e0 */
/* loaded from: classes11.dex */
public class C19471e0 extends C19474f0 {

    /* renamed from: f */
    public final InterfaceC19513s0 f64386f;

    /* compiled from: LazyField.java */
    /* renamed from: com.google.protobuf.e0$b */
    public static class b<K> implements Map.Entry<K, Object> {

        /* renamed from: d */
        public Map.Entry<K, C19471e0> f64387d;

        /* renamed from: a */
        public C19471e0 m54227a() {
            return this.f64387d.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f64387d.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            C19471e0 value = this.f64387d.getValue();
            if (value == null) {
                return null;
            }
            return value.m54226f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof InterfaceC19513s0) {
                return this.f64387d.getValue().m54249d((InterfaceC19513s0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        public b(Map.Entry<K, C19471e0> entry) {
            this.f64387d = entry;
        }
    }

    /* compiled from: LazyField.java */
    /* renamed from: com.google.protobuf.e0$c */
    public static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* renamed from: d */
        public Iterator<Map.Entry<K, Object>> f64388d;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f64388d = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f64388d.next();
            return next.getValue() instanceof C19471e0 ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64388d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f64388d.remove();
        }
    }

    @Override // com.google.protobuf.C19474f0
    public boolean equals(Object obj) {
        return m54226f().equals(obj);
    }

    /* renamed from: f */
    public InterfaceC19513s0 m54226f() {
        return m54248c(this.f64386f);
    }

    @Override // com.google.protobuf.C19474f0
    public int hashCode() {
        return m54226f().hashCode();
    }

    public String toString() {
        return m54226f().toString();
    }
}
