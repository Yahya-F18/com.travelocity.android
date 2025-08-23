package se0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8018j;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ResourceEncoderRegistry.java */
/* renamed from: se0.f */
/* loaded from: classes17.dex */
public class C68606f {

    /* renamed from: a */
    public final List<a<?>> f274973a = new ArrayList();

    /* compiled from: ResourceEncoderRegistry.java */
    /* renamed from: se0.f$a */
    public static final class a<T> {

        /* renamed from: a */
        public final Class<T> f274974a;

        /* renamed from: b */
        public final InterfaceC8018j<T> f274975b;

        public a(@NonNull Class<T> cls, @NonNull InterfaceC8018j<T> interfaceC8018j) {
            this.f274974a = cls;
            this.f274975b = interfaceC8018j;
        }

        /* renamed from: a */
        public boolean m214528a(@NonNull Class<?> cls) {
            return this.f274974a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized <Z> void m214526a(@NonNull Class<Z> cls, @NonNull InterfaceC8018j<Z> interfaceC8018j) {
        this.f274973a.add(new a<>(cls, interfaceC8018j));
    }

    /* renamed from: b */
    public synchronized <Z> InterfaceC8018j<Z> m214527b(@NonNull Class<Z> cls) {
        int size = this.f274973a.size();
        for (int i14 = 0; i14 < size; i14++) {
            a<?> aVar = this.f274973a.get(i14);
            if (aVar.m214528a(cls)) {
                return (InterfaceC8018j<Z>) aVar.f274975b;
            }
        }
        return null;
    }
}
