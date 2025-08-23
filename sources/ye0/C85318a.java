package ye0;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p397l3.C42825h;
import p397l3.InterfaceC42823f;

/* compiled from: FactoryPools.java */
/* renamed from: ye0.a */
/* loaded from: classes17.dex */
public final class C85318a {

    /* renamed from: a */
    public static final g<Object> f352095a = new a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$b */
    public class b<T> implements d<List<T>> {
        @Override // ye0.C85318a.d
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$c */
    public class c<T> implements g<List<T>> {
        @Override // ye0.C85318a.g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void reset(@NonNull List<T> list) {
            list.clear();
        }
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$d */
    public interface d<T> {
        T create();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$e */
    public static final class e<T> implements InterfaceC42823f<T> {

        /* renamed from: a */
        public final d<T> f352096a;

        /* renamed from: b */
        public final g<T> f352097b;

        /* renamed from: c */
        public final InterfaceC42823f<T> f352098c;

        public e(@NonNull InterfaceC42823f<T> interfaceC42823f, @NonNull d<T> dVar, @NonNull g<T> gVar) {
            this.f352098c = interfaceC42823f;
            this.f352096a = dVar;
            this.f352097b = gVar;
        }

        @Override // p397l3.InterfaceC42823f
        /* renamed from: a */
        public T mo135051a() {
            T tMo135051a = this.f352098c.mo135051a();
            if (tMo135051a == null) {
                tMo135051a = this.f352096a.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tMo135051a.getClass());
                }
            }
            if (tMo135051a instanceof f) {
                tMo135051a.mo72756i().mo268119b(false);
            }
            return (T) tMo135051a;
        }

        @Override // p397l3.InterfaceC42823f
        /* renamed from: b */
        public boolean mo135052b(@NonNull T t14) {
            if (t14 instanceof f) {
                ((f) t14).mo72756i().mo268119b(true);
            }
            this.f352097b.reset(t14);
            return this.f352098c.mo135052b(t14);
        }
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$f */
    public interface f {
        @NonNull
        /* renamed from: i */
        AbstractC85320c mo72756i();
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$g */
    public interface g<T> {
        void reset(@NonNull T t14);
    }

    @NonNull
    /* renamed from: a */
    public static <T extends f> InterfaceC42823f<T> m268104a(@NonNull InterfaceC42823f<T> interfaceC42823f, @NonNull d<T> dVar) {
        return m268105b(interfaceC42823f, dVar, m268106c());
    }

    @NonNull
    /* renamed from: b */
    public static <T> InterfaceC42823f<T> m268105b(@NonNull InterfaceC42823f<T> interfaceC42823f, @NonNull d<T> dVar, @NonNull g<T> gVar) {
        return new e(interfaceC42823f, dVar, gVar);
    }

    @NonNull
    /* renamed from: c */
    public static <T> g<T> m268106c() {
        return (g<T>) f352095a;
    }

    @NonNull
    /* renamed from: d */
    public static <T extends f> InterfaceC42823f<T> m268107d(int i14, @NonNull d<T> dVar) {
        return m268104a(new C42825h(i14), dVar);
    }

    @NonNull
    /* renamed from: e */
    public static <T> InterfaceC42823f<List<T>> m268108e() {
        return m268109f(20);
    }

    @NonNull
    /* renamed from: f */
    public static <T> InterfaceC42823f<List<T>> m268109f(int i14) {
        return m268105b(new C42825h(i14), new b(), new c());
    }

    /* compiled from: FactoryPools.java */
    /* renamed from: ye0.a$a */
    public class a implements g<Object> {
        @Override // ye0.C85318a.g
        public void reset(@NonNull Object obj) {
        }
    }
}
