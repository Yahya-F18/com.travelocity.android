package androidx.media3.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: CopyOnWriteMultiset.java */
/* renamed from: androidx.media3.common.util.i */
/* loaded from: classes.dex */
public final class C4192i<E> implements Iterable<E> {

    /* renamed from: d */
    public final Object f22996d = new Object();

    /* renamed from: e */
    public final Map<E, Integer> f22997e = new HashMap();

    /* renamed from: f */
    public Set<E> f22998f = Collections.EMPTY_SET;

    /* renamed from: g */
    public List<E> f22999g = Collections.EMPTY_LIST;

    /* renamed from: b */
    public void m19158b(E e14) {
        synchronized (this.f22996d) {
            try {
                ArrayList arrayList = new ArrayList(this.f22999g);
                arrayList.add(e14);
                this.f22999g = Collections.unmodifiableList(arrayList);
                Integer num = this.f22997e.get(e14);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f22998f);
                    hashSet.add(e14);
                    this.f22998f = Collections.unmodifiableSet(hashSet);
                }
                this.f22997e.put(e14, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: i */
    public int m19159i(E e14) {
        int iIntValue;
        synchronized (this.f22996d) {
            try {
                iIntValue = this.f22997e.containsKey(e14) ? this.f22997e.get(e14).intValue() : 0;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return iIntValue;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f22996d) {
            it = this.f22999g.iterator();
        }
        return it;
    }

    /* renamed from: j */
    public void m19160j(E e14) {
        synchronized (this.f22996d) {
            try {
                Integer num = this.f22997e.get(e14);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f22999g);
                arrayList.remove(e14);
                this.f22999g = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f22997e.remove(e14);
                    HashSet hashSet = new HashSet(this.f22998f);
                    hashSet.remove(e14);
                    this.f22998f = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f22997e.put(e14, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: z0 */
    public Set<E> m19161z0() {
        Set<E> set;
        synchronized (this.f22996d) {
            set = this.f22998f;
        }
        return set;
    }
}
