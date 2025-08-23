package se0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8017i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ResourceDecoderRegistry.java */
/* renamed from: se0.e */
/* loaded from: classes17.dex */
public class C68605e {

    /* renamed from: a */
    public final List<String> f274968a = new ArrayList();

    /* renamed from: b */
    public final Map<String, List<a<?, ?>>> f274969b = new HashMap();

    /* compiled from: ResourceDecoderRegistry.java */
    /* renamed from: se0.e$a */
    public static class a<T, R> {

        /* renamed from: a */
        public final Class<T> f274970a;

        /* renamed from: b */
        public final Class<R> f274971b;

        /* renamed from: c */
        public final InterfaceC8017i<T, R> f274972c;

        public a(@NonNull Class<T> cls, @NonNull Class<R> cls2, InterfaceC8017i<T, R> interfaceC8017i) {
            this.f274970a = cls;
            this.f274971b = cls2;
            this.f274972c = interfaceC8017i;
        }

        /* renamed from: a */
        public boolean m214525a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f274970a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f274971b);
        }
    }

    /* renamed from: a */
    public synchronized <T, R> void m214520a(@NonNull String str, @NonNull InterfaceC8017i<T, R> interfaceC8017i, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m214522c(str).add(new a<>(cls, cls2, interfaceC8017i));
    }

    @NonNull
    /* renamed from: b */
    public synchronized <T, R> List<InterfaceC8017i<T, R>> m214521b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f274968a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f274969b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m214525a(cls, cls2)) {
                        arrayList.add(aVar.f274972c);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: c */
    public final synchronized List<a<?, ?>> m214522c(@NonNull String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f274968a.contains(str)) {
                this.f274968a.add(str);
            }
            arrayList = this.f274969b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f274969b.put(str, arrayList);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: d */
    public synchronized <T, R> List<Class<R>> m214523d(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f274968a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f274969b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.m214525a(cls, cls2) && !arrayList.contains(aVar.f274971b)) {
                        arrayList.add(aVar.f274971b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized void m214524e(@NonNull List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f274968a);
            this.f274968a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f274968a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f274968a.add(str);
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
