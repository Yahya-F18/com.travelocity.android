package ie0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.Registry;
import ie0.InterfaceC34162n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p397l3.InterfaceC42823f;
import xe0.C82587k;

/* compiled from: MultiModelLoaderFactory.java */
/* renamed from: ie0.r */
/* loaded from: classes17.dex */
public class C34166r {

    /* renamed from: e */
    public static final c f129741e = new c();

    /* renamed from: f */
    public static final InterfaceC34162n<Object, Object> f129742f = new a();

    /* renamed from: a */
    public final List<b<?, ?>> f129743a;

    /* renamed from: b */
    public final c f129744b;

    /* renamed from: c */
    public final Set<b<?, ?>> f129745c;

    /* renamed from: d */
    public final InterfaceC42823f<List<Throwable>> f129746d;

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: ie0.r$a */
    public static class a implements InterfaceC34162n<Object, Object> {
        @Override // ie0.InterfaceC34162n
        /* renamed from: a */
        public boolean mo101735a(@NonNull Object obj) {
            return false;
        }

        @Override // ie0.InterfaceC34162n
        /* renamed from: b */
        public InterfaceC34162n.a<Object> mo101736b(@NonNull Object obj, int i14, int i15, @NonNull C8015g c8015g) {
            return null;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: ie0.r$b */
    public static class b<Model, Data> {

        /* renamed from: a */
        public final Class<Model> f129747a;

        /* renamed from: b */
        public final Class<Data> f129748b;

        /* renamed from: c */
        public final InterfaceC34163o<? extends Model, ? extends Data> f129749c;

        public b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC34163o<? extends Model, ? extends Data> interfaceC34163o) {
            this.f129747a = cls;
            this.f129748b = cls2;
            this.f129749c = interfaceC34163o;
        }

        /* renamed from: a */
        public boolean m101809a(@NonNull Class<?> cls) {
            return this.f129747a.isAssignableFrom(cls);
        }

        /* renamed from: b */
        public boolean m101810b(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return m101809a(cls) && this.f129748b.isAssignableFrom(cls2);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: ie0.r$c */
    public static class c {
        @NonNull
        /* renamed from: a */
        public <Model, Data> C34165q<Model, Data> m101811a(@NonNull List<InterfaceC34162n<Model, Data>> list, @NonNull InterfaceC42823f<List<Throwable>> interfaceC42823f) {
            return new C34165q<>(list, interfaceC42823f);
        }
    }

    public C34166r(@NonNull InterfaceC42823f<List<Throwable>> interfaceC42823f) {
        this(interfaceC42823f, f129741e);
    }

    @NonNull
    /* renamed from: f */
    public static <Model, Data> InterfaceC34162n<Model, Data> m101802f() {
        return (InterfaceC34162n<Model, Data>) f129742f;
    }

    /* renamed from: a */
    public final <Model, Data> void m101803a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC34163o<? extends Model, ? extends Data> interfaceC34163o, boolean z14) {
        b<?, ?> bVar = new b<>(cls, cls2, interfaceC34163o);
        List<b<?, ?>> list = this.f129743a;
        list.add(z14 ? list.size() : 0, bVar);
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m101804b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC34163o<? extends Model, ? extends Data> interfaceC34163o) {
        m101803a(cls, cls2, interfaceC34163o, true);
    }

    @NonNull
    /* renamed from: c */
    public final <Model, Data> InterfaceC34162n<Model, Data> m101805c(@NonNull b<?, ?> bVar) {
        return (InterfaceC34162n) C82587k.m260876d(bVar.f129749c.mo101740c(this));
    }

    @NonNull
    /* renamed from: d */
    public synchronized <Model, Data> InterfaceC34162n<Model, Data> m101806d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z14 = false;
            for (b<?, ?> bVar : this.f129743a) {
                if (this.f129745c.contains(bVar)) {
                    z14 = true;
                } else if (bVar.m101810b(cls, cls2)) {
                    this.f129745c.add(bVar);
                    arrayList.add(m101805c(bVar));
                    this.f129745c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f129744b.m101811a(arrayList, this.f129746d);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC34162n) arrayList.get(0);
            }
            if (!z14) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return m101802f();
        } catch (Throwable th4) {
            this.f129745c.clear();
            throw th4;
        }
    }

    @NonNull
    /* renamed from: e */
    public synchronized <Model> List<InterfaceC34162n<Model, ?>> m101807e(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f129743a) {
                if (!this.f129745c.contains(bVar) && bVar.m101809a(cls)) {
                    this.f129745c.add(bVar);
                    arrayList.add(m101805c(bVar));
                    this.f129745c.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: g */
    public synchronized List<Class<?>> m101808g(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f129743a) {
            if (!arrayList.contains(bVar.f129748b) && bVar.m101809a(cls)) {
                arrayList.add(bVar.f129748b);
            }
        }
        return arrayList;
    }

    public C34166r(@NonNull InterfaceC42823f<List<Throwable>> interfaceC42823f, @NonNull c cVar) {
        this.f129743a = new ArrayList();
        this.f129745c = new HashSet();
        this.f129746d = interfaceC42823f;
        this.f129744b = cVar;
    }
}
