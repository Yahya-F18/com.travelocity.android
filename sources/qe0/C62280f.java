package qe0;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TranscoderRegistry.java */
/* renamed from: qe0.f */
/* loaded from: classes17.dex */
public class C62280f {

    /* renamed from: a */
    public final List<a<?, ?>> f247963a = new ArrayList();

    /* compiled from: TranscoderRegistry.java */
    /* renamed from: qe0.f$a */
    public static final class a<Z, R> {

        /* renamed from: a */
        public final Class<Z> f247964a;

        /* renamed from: b */
        public final Class<R> f247965b;

        /* renamed from: c */
        public final InterfaceC62279e<Z, R> f247966c;

        public a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull InterfaceC62279e<Z, R> interfaceC62279e) {
            this.f247964a = cls;
            this.f247965b = cls2;
            this.f247966c = interfaceC62279e;
        }

        /* renamed from: a */
        public boolean m194030a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f247964a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f247965b);
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Z, R> InterfaceC62279e<Z, R> m194027a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C62281g.m194031b();
        }
        for (a<?, ?> aVar : this.f247963a) {
            if (aVar.m194030a(cls, cls2)) {
                return (InterfaceC62279e<Z, R>) aVar.f247966c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m194028b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f247963a) {
            if (aVar.m194030a(cls, cls2) && !arrayList.contains(aVar.f247965b)) {
                arrayList.add(aVar.f247965b);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized <Z, R> void m194029c(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull InterfaceC62279e<Z, R> interfaceC62279e) {
        this.f247963a.add(new a<>(cls, cls2, interfaceC62279e));
    }
}
