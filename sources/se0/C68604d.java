package se0;

import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import xe0.C82586j;

/* compiled from: ModelToResourceClassCache.java */
/* renamed from: se0.d */
/* loaded from: classes17.dex */
public class C68604d {

    /* renamed from: a */
    public final AtomicReference<C82586j> f274966a = new AtomicReference<>();

    /* renamed from: b */
    public final C1737a<C82586j, List<Class<?>>> f274967b = new C1737a<>();

    /* renamed from: a */
    public List<Class<?>> m214518a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        C82586j andSet = this.f274966a.getAndSet(null);
        if (andSet == null) {
            andSet = new C82586j(cls, cls2, cls3);
        } else {
            andSet.m260872a(cls, cls2, cls3);
        }
        synchronized (this.f274967b) {
            list = this.f274967b.get(andSet);
        }
        this.f274966a.set(andSet);
        return list;
    }

    /* renamed from: b */
    public void m214519b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f274967b) {
            this.f274967b.put(new C82586j(cls, cls2, cls3), list);
        }
    }
}
