package p371k5;

import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.InterfaceC4229b;
import java.util.Comparator;
import java.util.TreeSet;

/* compiled from: LeastRecentlyUsedCacheEvictor.java */
/* renamed from: k5.l */
/* loaded from: classes.dex */
public final class C38703l implements InterfaceC4229b {

    /* renamed from: a */
    public final long f149667a;

    /* renamed from: b */
    public final TreeSet<C38696e> f149668b = new TreeSet<>(new Comparator() { // from class: k5.k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C38703l.m115757h((C38696e) obj, (C38696e) obj2);
        }
    });

    /* renamed from: c */
    public long f149669c;

    public C38703l(long j14) {
        this.f149667a = j14;
    }

    /* renamed from: h */
    public static int m115757h(C38696e c38696e, C38696e c38696e2) {
        long j14 = c38696e.f149636i;
        long j15 = c38696e2.f149636i;
        return j14 - j15 == 0 ? c38696e.compareTo(c38696e2) : j14 < j15 ? -1 : 1;
    }

    @Override // androidx.media3.datasource.cache.InterfaceC4229b
    /* renamed from: a */
    public boolean mo19513a() {
        return true;
    }

    @Override // androidx.media3.datasource.cache.InterfaceC4229b
    /* renamed from: b */
    public void mo19514b(Cache cache, String str, long j14, long j15) {
        if (j15 != -1) {
            m115758i(cache, j15);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.InterfaceC4226a
    /* renamed from: c */
    public void mo19488c(Cache cache, C38696e c38696e, C38696e c38696e2) {
        mo19490f(cache, c38696e);
        mo19489e(cache, c38696e2);
    }

    @Override // androidx.media3.datasource.cache.Cache.InterfaceC4226a
    /* renamed from: e */
    public void mo19489e(Cache cache, C38696e c38696e) {
        this.f149668b.add(c38696e);
        this.f149669c += c38696e.f149633f;
        m115758i(cache, 0L);
    }

    @Override // androidx.media3.datasource.cache.Cache.InterfaceC4226a
    /* renamed from: f */
    public void mo19490f(Cache cache, C38696e c38696e) {
        this.f149668b.remove(c38696e);
        this.f149669c -= c38696e.f149633f;
    }

    /* renamed from: i */
    public final void m115758i(Cache cache, long j14) {
        while (this.f149669c + j14 > this.f149667a && !this.f149668b.isEmpty()) {
            cache.mo19482c(this.f149668b.first());
        }
    }

    @Override // androidx.media3.datasource.cache.InterfaceC4229b
    /* renamed from: d */
    public void mo19515d() {
    }
}
