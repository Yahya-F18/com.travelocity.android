package ie0;

import androidx.annotation.NonNull;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p397l3.InterfaceC42823f;

/* compiled from: ModelLoaderRegistry.java */
/* renamed from: ie0.p */
/* loaded from: classes17.dex */
public class C34164p {

    /* renamed from: a */
    public final C34166r f129728a;

    /* renamed from: b */
    public final a f129729b;

    /* compiled from: ModelLoaderRegistry.java */
    /* renamed from: ie0.p$a */
    public static class a {

        /* renamed from: a */
        public final Map<Class<?>, C89797a<?>> f129730a = new HashMap();

        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: ie0.p$a$a, reason: collision with other inner class name */
        public static class C89797a<Model> {

            /* renamed from: a */
            public final List<InterfaceC34162n<Model, ?>> f129731a;

            public C89797a(List<InterfaceC34162n<Model, ?>> list) {
                this.f129731a = list;
            }
        }

        /* renamed from: a */
        public void m101798a() {
            this.f129730a.clear();
        }

        /* renamed from: b */
        public <Model> List<InterfaceC34162n<Model, ?>> m101799b(Class<Model> cls) {
            C89797a<?> c89797a = this.f129730a.get(cls);
            if (c89797a == null) {
                return null;
            }
            return (List<InterfaceC34162n<Model, ?>>) c89797a.f129731a;
        }

        /* renamed from: c */
        public <Model> void m101800c(Class<Model> cls, List<InterfaceC34162n<Model, ?>> list) {
            if (this.f129730a.put(cls, new C89797a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C34164p(@NonNull InterfaceC42823f<List<Throwable>> interfaceC42823f) {
        this(new C34166r(interfaceC42823f));
    }

    @NonNull
    /* renamed from: b */
    public static <A> Class<A> m101793b(@NonNull A a14) {
        return (Class<A>) a14.getClass();
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m101794a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC34163o<? extends Model, ? extends Data> interfaceC34163o) {
        this.f129728a.m101804b(cls, cls2, interfaceC34163o);
        this.f129729b.m101798a();
    }

    @NonNull
    /* renamed from: c */
    public synchronized List<Class<?>> m101795c(@NonNull Class<?> cls) {
        return this.f129728a.m101808g(cls);
    }

    @NonNull
    /* renamed from: d */
    public <A> List<InterfaceC34162n<A, ?>> m101796d(@NonNull A a14) {
        List<InterfaceC34162n<A, ?>> listM101797e = m101797e(m101793b(a14));
        if (listM101797e.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a14);
        }
        int size = listM101797e.size();
        List<InterfaceC34162n<A, ?>> arrayList = Collections.EMPTY_LIST;
        boolean z14 = true;
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC34162n<A, ?> interfaceC34162n = listM101797e.get(i14);
            if (interfaceC34162n.mo101735a(a14)) {
                if (z14) {
                    arrayList = new ArrayList<>(size - i14);
                    z14 = false;
                }
                arrayList.add(interfaceC34162n);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry.NoModelLoaderAvailableException(a14, listM101797e);
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: e */
    public final synchronized <A> List<InterfaceC34162n<A, ?>> m101797e(@NonNull Class<A> cls) {
        List<InterfaceC34162n<A, ?>> listM101799b;
        listM101799b = this.f129729b.m101799b(cls);
        if (listM101799b == null) {
            listM101799b = Collections.unmodifiableList(this.f129728a.m101807e(cls));
            this.f129729b.m101800c(cls, listM101799b);
        }
        return listM101799b;
    }

    public C34164p(@NonNull C34166r c34166r) {
        this.f129729b = new a();
        this.f129728a = c34166r;
    }
}
