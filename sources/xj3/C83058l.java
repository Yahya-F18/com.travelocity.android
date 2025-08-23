package xj3;

import ak3.C1255a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ReadOnlyClassToSerializerMap.java */
/* renamed from: xj3.l */
/* loaded from: classes10.dex */
public final class C83058l {

    /* renamed from: a */
    public final a[] f342762a;

    /* renamed from: b */
    public final int f342763b;

    /* renamed from: c */
    public final int f342764c;

    /* compiled from: ReadOnlyClassToSerializerMap.java */
    /* renamed from: xj3.l$a */
    public static final class a {

        /* renamed from: a */
        public final AbstractC34825n<Object> f342765a;

        /* renamed from: b */
        public final a f342766b;

        /* renamed from: c */
        public final Class<?> f342767c;

        /* renamed from: d */
        public final AbstractC34821j f342768d;

        /* renamed from: e */
        public final boolean f342769e;

        public a(a aVar, C1255a0 c1255a0, AbstractC34825n<Object> abstractC34825n) {
            this.f342766b = aVar;
            this.f342765a = abstractC34825n;
            this.f342769e = c1255a0.m3827c();
            this.f342767c = c1255a0.m3825a();
            this.f342768d = c1255a0.m3826b();
        }

        /* renamed from: a */
        public boolean m262257a(AbstractC34821j abstractC34821j) {
            return this.f342769e && abstractC34821j.equals(this.f342768d);
        }

        /* renamed from: b */
        public boolean m262258b(Class<?> cls) {
            return this.f342767c == cls && this.f342769e;
        }

        /* renamed from: c */
        public boolean m262259c(AbstractC34821j abstractC34821j) {
            return !this.f342769e && abstractC34821j.equals(this.f342768d);
        }

        /* renamed from: d */
        public boolean m262260d(Class<?> cls) {
            return this.f342767c == cls && !this.f342769e;
        }
    }

    public C83058l(Map<C1255a0, AbstractC34825n<Object>> map) {
        int iM262251a = m262251a(map.size());
        this.f342763b = iM262251a;
        this.f342764c = iM262251a - 1;
        a[] aVarArr = new a[iM262251a];
        for (Map.Entry<C1255a0, AbstractC34825n<Object>> entry : map.entrySet()) {
            C1255a0 key = entry.getKey();
            int iHashCode = key.hashCode() & this.f342764c;
            aVarArr[iHashCode] = new a(aVarArr[iHashCode], key, entry.getValue());
        }
        this.f342762a = aVarArr;
    }

    /* renamed from: a */
    public static final int m262251a(int i14) {
        int i15 = 8;
        while (i15 < (i14 <= 64 ? i14 + i14 : i14 + (i14 >> 2))) {
            i15 += i15;
        }
        return i15;
    }

    /* renamed from: b */
    public static C83058l m262252b(HashMap<C1255a0, AbstractC34825n<Object>> map) {
        return new C83058l(map);
    }

    /* renamed from: c */
    public AbstractC34825n<Object> m262253c(AbstractC34821j abstractC34821j) {
        a aVar = this.f342762a[this.f342764c & C1255a0.m3821d(abstractC34821j)];
        if (aVar == null) {
            return null;
        }
        if (aVar.m262257a(abstractC34821j)) {
            return aVar.f342765a;
        }
        do {
            aVar = aVar.f342766b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m262257a(abstractC34821j));
        return aVar.f342765a;
    }

    /* renamed from: d */
    public AbstractC34825n<Object> m262254d(Class<?> cls) {
        a aVar = this.f342762a[this.f342764c & C1255a0.m3822e(cls)];
        if (aVar == null) {
            return null;
        }
        if (aVar.m262258b(cls)) {
            return aVar.f342765a;
        }
        do {
            aVar = aVar.f342766b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m262258b(cls));
        return aVar.f342765a;
    }

    /* renamed from: e */
    public AbstractC34825n<Object> m262255e(AbstractC34821j abstractC34821j) {
        a aVar = this.f342762a[this.f342764c & C1255a0.m3823f(abstractC34821j)];
        if (aVar == null) {
            return null;
        }
        if (aVar.m262259c(abstractC34821j)) {
            return aVar.f342765a;
        }
        do {
            aVar = aVar.f342766b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m262259c(abstractC34821j));
        return aVar.f342765a;
    }

    /* renamed from: f */
    public AbstractC34825n<Object> m262256f(Class<?> cls) {
        a aVar = this.f342762a[this.f342764c & C1255a0.m3824g(cls)];
        if (aVar == null) {
            return null;
        }
        if (aVar.m262260d(cls)) {
            return aVar.f342765a;
        }
        do {
            aVar = aVar.f342766b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m262260d(cls));
        return aVar.f342765a;
    }
}
