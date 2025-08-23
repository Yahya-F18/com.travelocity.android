package kj3;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ContextAttributes.java */
/* renamed from: kj3.j */
/* loaded from: classes10.dex */
public abstract class AbstractC40604j {
    /* renamed from: b */
    public static AbstractC40604j m121963b() {
        return a.m121967b();
    }

    /* renamed from: a */
    public abstract Object mo121964a(Object obj);

    /* renamed from: c */
    public abstract AbstractC40604j mo121965c(Object obj, Object obj2);

    /* renamed from: d */
    public abstract AbstractC40604j mo121966d(Object obj, Object obj2);

    /* compiled from: ContextAttributes.java */
    /* renamed from: kj3.j$a */
    public static class a extends AbstractC40604j implements Serializable {

        /* renamed from: f */
        public static final a f158071f = new a(Collections.EMPTY_MAP);

        /* renamed from: g */
        public static final Object f158072g = new Object();
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Map<?, ?> f158073d;

        /* renamed from: e */
        public transient Map<Object, Object> f158074e;

        public a(Map<?, ?> map) {
            this.f158073d = map;
            this.f158074e = null;
        }

        /* renamed from: b */
        public static AbstractC40604j m121967b() {
            return f158071f;
        }

        @Override // kj3.AbstractC40604j
        /* renamed from: a */
        public Object mo121964a(Object obj) {
            Object obj2;
            Map<Object, Object> map = this.f158074e;
            if (map == null || (obj2 = map.get(obj)) == null) {
                return this.f158073d.get(obj);
            }
            if (obj2 == f158072g) {
                return null;
            }
            return obj2;
        }

        @Override // kj3.AbstractC40604j
        /* renamed from: c */
        public AbstractC40604j mo121965c(Object obj, Object obj2) {
            if (obj2 == null) {
                if (!this.f158073d.containsKey(obj)) {
                    Map<Object, Object> map = this.f158074e;
                    if (map != null && map.containsKey(obj)) {
                        this.f158074e.remove(obj);
                    }
                    return this;
                }
                obj2 = f158072g;
            }
            Map<Object, Object> map2 = this.f158074e;
            if (map2 == null) {
                return m121969f(obj, obj2);
            }
            map2.put(obj, obj2);
            return this;
        }

        @Override // kj3.AbstractC40604j
        /* renamed from: d */
        public AbstractC40604j mo121966d(Object obj, Object obj2) {
            Map<Object, Object> map = this == f158071f ? new HashMap<>(8) : m121968e(this.f158073d);
            map.put(obj, obj2);
            return new a(map);
        }

        /* renamed from: e */
        public final Map<Object, Object> m121968e(Map<?, ?> map) {
            return new HashMap(map);
        }

        /* renamed from: f */
        public AbstractC40604j m121969f(Object obj, Object obj2) {
            HashMap map = new HashMap();
            if (obj2 == null) {
                obj2 = f158072g;
            }
            map.put(obj, obj2);
            return new a(this.f158073d, map);
        }

        public a(Map<?, ?> map, Map<Object, Object> map2) {
            this.f158073d = map;
            this.f158074e = map2;
        }
    }
}
