package p419m;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: SafeIterableMap.java */
/* renamed from: m.b */
/* loaded from: classes.dex */
public class C45720b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* renamed from: d */
    public c<K, V> f183577d;

    /* renamed from: e */
    public c<K, V> f183578e;

    /* renamed from: f */
    public final WeakHashMap<f<K, V>, Boolean> f183579f = new WeakHashMap<>();

    /* renamed from: g */
    public int f183580g = 0;

    /* compiled from: SafeIterableMap.java */
    /* renamed from: m.b$a */
    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p419m.C45720b.e
        /* renamed from: c */
        public c<K, V> mo144023c(c<K, V> cVar) {
            return cVar.f183584g;
        }

        @Override // p419m.C45720b.e
        /* renamed from: d */
        public c<K, V> mo144024d(c<K, V> cVar) {
            return cVar.f183583f;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: m.b$b */
    public static class b<K, V> extends e<K, V> {
        public b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // p419m.C45720b.e
        /* renamed from: c */
        public c<K, V> mo144023c(c<K, V> cVar) {
            return cVar.f183583f;
        }

        @Override // p419m.C45720b.e
        /* renamed from: d */
        public c<K, V> mo144024d(c<K, V> cVar) {
            return cVar.f183584g;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: m.b$c */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* renamed from: d */
        @NonNull
        public final K f183581d;

        /* renamed from: e */
        @NonNull
        public final V f183582e;

        /* renamed from: f */
        public c<K, V> f183583f;

        /* renamed from: g */
        public c<K, V> f183584g;

        public c(@NonNull K k14, @NonNull V v14) {
            this.f183581d = k14;
            this.f183582e = v14;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f183581d.equals(cVar.f183581d) && this.f183582e.equals(cVar.f183582e);
        }

        @Override // java.util.Map.Entry
        @NonNull
        public K getKey() {
            return this.f183581d;
        }

        @Override // java.util.Map.Entry
        @NonNull
        public V getValue() {
            return this.f183582e;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f183582e.hashCode() ^ this.f183581d.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v14) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f183581d + "=" + this.f183582e;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: m.b$d */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public c<K, V> f183585d;

        /* renamed from: e */
        public boolean f183586e = true;

        public d() {
        }

        @Override // p419m.C45720b.f
        /* renamed from: a */
        public void mo144025a(@NonNull c<K, V> cVar) {
            c<K, V> cVar2 = this.f183585d;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f183584g;
                this.f183585d = cVar3;
                this.f183586e = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f183586e) {
                this.f183586e = false;
                this.f183585d = C45720b.this.f183577d;
            } else {
                c<K, V> cVar = this.f183585d;
                this.f183585d = cVar != null ? cVar.f183583f : null;
            }
            return this.f183585d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f183586e) {
                return C45720b.this.f183577d != null;
            }
            c<K, V> cVar = this.f183585d;
            return (cVar == null || cVar.f183583f == null) ? false : true;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: m.b$e */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* renamed from: d */
        public c<K, V> f183588d;

        /* renamed from: e */
        public c<K, V> f183589e;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f183588d = cVar2;
            this.f183589e = cVar;
        }

        @Override // p419m.C45720b.f
        /* renamed from: a */
        public void mo144025a(@NonNull c<K, V> cVar) {
            if (this.f183588d == cVar && cVar == this.f183589e) {
                this.f183589e = null;
                this.f183588d = null;
            }
            c<K, V> cVar2 = this.f183588d;
            if (cVar2 == cVar) {
                this.f183588d = mo144023c(cVar2);
            }
            if (this.f183589e == cVar) {
                this.f183589e = m144028f();
            }
        }

        /* renamed from: c */
        public abstract c<K, V> mo144023c(c<K, V> cVar);

        /* renamed from: d */
        public abstract c<K, V> mo144024d(c<K, V> cVar);

        @Override // java.util.Iterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f183589e;
            this.f183589e = m144028f();
            return cVar;
        }

        /* renamed from: f */
        public final c<K, V> m144028f() {
            c<K, V> cVar = this.f183589e;
            c<K, V> cVar2 = this.f183588d;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo144024d(cVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f183589e != null;
        }
    }

    /* compiled from: SafeIterableMap.java */
    /* renamed from: m.b$f */
    public static abstract class f<K, V> {
        /* renamed from: a */
        public abstract void mo144025a(@NonNull c<K, V> cVar);
    }

    /* renamed from: b */
    public Map.Entry<K, V> m144019b() {
        return this.f183577d;
    }

    @NonNull
    public Iterator<Map.Entry<K, V>> descendingIterator() {
        b bVar = new b(this.f183578e, this.f183577d);
        this.f183579f.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C45720b)) {
            return false;
        }
        C45720b c45720b = (C45720b) obj;
        if (size() != c45720b.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it4 = c45720b.iterator();
        while (it.hasNext() && it4.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it4.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it4.hasNext()) ? false : true;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    /* renamed from: i */
    public c<K, V> mo144015i(K k14) {
        c<K, V> cVar = this.f183577d;
        while (cVar != null && !cVar.f183581d.equals(k14)) {
            cVar = cVar.f183583f;
        }
        return cVar;
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f183577d, this.f183578e);
        this.f183579f.put(aVar, Boolean.FALSE);
        return aVar;
    }

    @NonNull
    /* renamed from: j */
    public C45720b<K, V>.d m144020j() {
        C45720b<K, V>.d dVar = new d();
        this.f183579f.put(dVar, Boolean.FALSE);
        return dVar;
    }

    /* renamed from: k */
    public Map.Entry<K, V> m144021k() {
        return this.f183578e;
    }

    /* renamed from: l */
    public c<K, V> m144022l(@NonNull K k14, @NonNull V v14) {
        c<K, V> cVar = new c<>(k14, v14);
        this.f183580g++;
        c<K, V> cVar2 = this.f183578e;
        if (cVar2 == null) {
            this.f183577d = cVar;
            this.f183578e = cVar;
            return cVar;
        }
        cVar2.f183583f = cVar;
        cVar.f183584g = cVar2;
        this.f183578e = cVar;
        return cVar;
    }

    /* renamed from: m */
    public V mo144016m(@NonNull K k14, @NonNull V v14) {
        c<K, V> cVarMo144015i = mo144015i(k14);
        if (cVarMo144015i != null) {
            return cVarMo144015i.f183582e;
        }
        m144022l(k14, v14);
        return null;
    }

    /* renamed from: n */
    public V mo144017n(@NonNull K k14) {
        c<K, V> cVarMo144015i = mo144015i(k14);
        if (cVarMo144015i == null) {
            return null;
        }
        this.f183580g--;
        if (!this.f183579f.isEmpty()) {
            Iterator<f<K, V>> it = this.f183579f.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo144025a(cVarMo144015i);
            }
        }
        c<K, V> cVar = cVarMo144015i.f183584g;
        if (cVar != null) {
            cVar.f183583f = cVarMo144015i.f183583f;
        } else {
            this.f183577d = cVarMo144015i.f183583f;
        }
        c<K, V> cVar2 = cVarMo144015i.f183583f;
        if (cVar2 != null) {
            cVar2.f183584g = cVar;
        } else {
            this.f183578e = cVar;
        }
        cVarMo144015i.f183583f = null;
        cVarMo144015i.f183584g = null;
        return cVarMo144015i.f183582e;
    }

    public int size() {
        return this.f183580g;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb4.append(it.next().toString());
            if (it.hasNext()) {
                sb4.append(", ");
            }
        }
        sb4.append("]");
        return sb4.toString();
    }
}
