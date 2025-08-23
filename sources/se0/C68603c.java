package se0;

import androidx.collection.C1737a;
import ee0.C24618i;
import ee0.C24628s;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import qe0.C62281g;
import xe0.C82586j;

/* compiled from: LoadPathCache.java */
/* renamed from: se0.c */
/* loaded from: classes17.dex */
public class C68603c {

    /* renamed from: c */
    public static final C24628s<?, ?, ?> f274963c = new C24628s<>(Object.class, Object.class, Object.class, Collections.singletonList(new C24618i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new C62281g(), null)), null);

    /* renamed from: a */
    public final C1737a<C82586j, C24628s<?, ?, ?>> f274964a = new C1737a<>();

    /* renamed from: b */
    public final AtomicReference<C82586j> f274965b = new AtomicReference<>();

    /* renamed from: a */
    public <Data, TResource, Transcode> C24628s<Data, TResource, Transcode> m214514a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C24628s<Data, TResource, Transcode> c24628s;
        C82586j c82586jM214515b = m214515b(cls, cls2, cls3);
        synchronized (this.f274964a) {
            c24628s = (C24628s) this.f274964a.get(c82586jM214515b);
        }
        this.f274965b.set(c82586jM214515b);
        return c24628s;
    }

    /* renamed from: b */
    public final C82586j m214515b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C82586j andSet = this.f274965b.getAndSet(null);
        if (andSet == null) {
            andSet = new C82586j();
        }
        andSet.m260872a(cls, cls2, cls3);
        return andSet;
    }

    /* renamed from: c */
    public boolean m214516c(C24628s<?, ?, ?> c24628s) {
        return f274963c.equals(c24628s);
    }

    /* renamed from: d */
    public void m214517d(Class<?> cls, Class<?> cls2, Class<?> cls3, C24628s<?, ?, ?> c24628s) {
        synchronized (this.f274964a) {
            C1737a<C82586j, C24628s<?, ?, ?>> c1737a = this.f274964a;
            C82586j c82586j = new C82586j(cls, cls2, cls3);
            if (c24628s == null) {
                c24628s = f274963c;
            }
            c1737a.put(c82586j, c24628s);
        }
    }
}
