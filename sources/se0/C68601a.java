package se0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8012d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EncoderRegistry.java */
/* renamed from: se0.a */
/* loaded from: classes17.dex */
public class C68601a {

    /* renamed from: a */
    public final List<a<?>> f274959a = new ArrayList();

    /* compiled from: EncoderRegistry.java */
    /* renamed from: se0.a$a */
    public static final class a<T> {

        /* renamed from: a */
        public final Class<T> f274960a;

        /* renamed from: b */
        public final InterfaceC8012d<T> f274961b;

        public a(@NonNull Class<T> cls, @NonNull InterfaceC8012d<T> interfaceC8012d) {
            this.f274960a = cls;
            this.f274961b = interfaceC8012d;
        }

        /* renamed from: a */
        public boolean m214511a(@NonNull Class<?> cls) {
            return this.f274960a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <T> void m214509a(@NonNull Class<T> cls, @NonNull InterfaceC8012d<T> interfaceC8012d) {
        this.f274959a.add(new a<>(cls, interfaceC8012d));
    }

    /* renamed from: b */
    public synchronized <T> InterfaceC8012d<T> m214510b(@NonNull Class<T> cls) {
        for (a<?> aVar : this.f274959a) {
            if (aVar.m214511a(cls)) {
                return (InterfaceC8012d<T>) aVar.f274961b;
            }
        }
        return null;
    }
}
