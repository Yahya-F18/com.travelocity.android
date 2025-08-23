package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC8798e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xe0.C82587k;

/* compiled from: DataRewinderRegistry.java */
/* renamed from: com.bumptech.glide.load.data.f */
/* loaded from: classes17.dex */
public class C8799f {

    /* renamed from: b */
    public static final InterfaceC8798e.a<?> f44082b = new a();

    /* renamed from: a */
    public final Map<Class<?>, InterfaceC8798e.a<?>> f44083a = new HashMap();

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: com.bumptech.glide.load.data.f$a */
    public class a implements InterfaceC8798e.a<Object> {
        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: a */
        public Class<Object> mo35256a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: b */
        public InterfaceC8798e<Object> mo35257b(@NonNull Object obj) {
            return new b(obj);
        }
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T> InterfaceC8798e<T> m35272a(@NonNull T t14) {
        InterfaceC8798e.a<?> aVar;
        try {
            C82587k.m260876d(t14);
            aVar = this.f44083a.get(t14.getClass());
            if (aVar == null) {
                Iterator<InterfaceC8798e.a<?>> it = this.f44083a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC8798e.a<?> next = it.next();
                    if (next.mo35256a().isAssignableFrom(t14.getClass())) {
                        aVar = next;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f44082b;
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return (InterfaceC8798e<T>) aVar.mo35257b(t14);
    }

    /* renamed from: b */
    public synchronized void m35273b(@NonNull InterfaceC8798e.a<?> aVar) {
        this.f44083a.put(aVar.mo35256a(), aVar);
    }

    /* compiled from: DataRewinderRegistry.java */
    /* renamed from: com.bumptech.glide.load.data.f$b */
    public static final class b implements InterfaceC8798e<Object> {

        /* renamed from: a */
        public final Object f44084a;

        public b(@NonNull Object obj) {
            this.f44084a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e
        @NonNull
        /* renamed from: a */
        public Object mo35254a() {
            return this.f44084a;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e
        public void cleanup() {
        }
    }
}
