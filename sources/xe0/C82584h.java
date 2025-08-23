package xe0;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* renamed from: xe0.h */
/* loaded from: classes17.dex */
public class C82584h<T, Y> {

    /* renamed from: a */
    public final Map<T, a<Y>> f340879a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    public final long f340880b;

    /* renamed from: c */
    public long f340881c;

    /* renamed from: d */
    public long f340882d;

    /* compiled from: LruCache.java */
    /* renamed from: xe0.h$a */
    public static final class a<Y> {

        /* renamed from: a */
        public final Y f340883a;

        /* renamed from: b */
        public final int f340884b;

        public a(Y y14, int i14) {
            this.f340883a = y14;
            this.f340884b = i14;
        }
    }

    public C82584h(long j14) {
        this.f340880b = j14;
        this.f340881c = j14;
    }

    /* renamed from: b */
    public void m260863b() {
        m260869m(0L);
    }

    /* renamed from: f */
    public final void m260864f() {
        m260869m(this.f340881c);
    }

    /* renamed from: g */
    public synchronized Y m260865g(@NonNull T t14) {
        a<Y> aVar;
        aVar = this.f340879a.get(t14);
        return aVar != null ? aVar.f340883a : null;
    }

    /* renamed from: h */
    public synchronized long m260866h() {
        return this.f340881c;
    }

    /* renamed from: i */
    public int mo88604i(Y y14) {
        return 1;
    }

    /* renamed from: k */
    public synchronized Y m260867k(@NonNull T t14, Y y14) {
        int iMo88604i = mo88604i(y14);
        long j14 = iMo88604i;
        if (j14 >= this.f340881c) {
            mo88605j(t14, y14);
            return null;
        }
        if (y14 != null) {
            this.f340882d += j14;
        }
        a<Y> aVarPut = this.f340879a.put(t14, y14 == null ? null : new a<>(y14, iMo88604i));
        if (aVarPut != null) {
            this.f340882d -= aVarPut.f340884b;
            if (!aVarPut.f340883a.equals(y14)) {
                mo88605j(t14, aVarPut.f340883a);
            }
        }
        m260864f();
        return aVarPut != null ? aVarPut.f340883a : null;
    }

    /* renamed from: l */
    public synchronized Y m260868l(@NonNull T t14) {
        a<Y> aVarRemove = this.f340879a.remove(t14);
        if (aVarRemove == null) {
            return null;
        }
        this.f340882d -= aVarRemove.f340884b;
        return aVarRemove.f340883a;
    }

    /* renamed from: m */
    public synchronized void m260869m(long j14) {
        while (this.f340882d > j14) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f340879a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f340882d -= value.f340884b;
            T key = next.getKey();
            it.remove();
            mo88605j(key, value.f340883a);
        }
    }

    /* renamed from: j */
    public void mo88605j(@NonNull T t14, Y y14) {
    }
}
