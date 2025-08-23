package com.bumptech.glide;

import androidx.annotation.NonNull;
import ce0.InterfaceC8012d;
import ce0.InterfaceC8017i;
import ce0.InterfaceC8018j;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8799f;
import com.bumptech.glide.load.data.InterfaceC8798e;
import ee0.C24618i;
import ee0.C24628s;
import ee0.InterfaceC24630u;
import ie0.C34164p;
import ie0.InterfaceC34162n;
import ie0.InterfaceC34163o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p397l3.InterfaceC42823f;
import qe0.C62280f;
import qe0.InterfaceC62279e;
import se0.C68601a;
import se0.C68602b;
import se0.C68603c;
import se0.C68604d;
import se0.C68605e;
import se0.C68606f;
import ye0.C85318a;

/* loaded from: classes17.dex */
public class Registry {

    /* renamed from: a */
    public final C34164p f43958a;

    /* renamed from: b */
    public final C68601a f43959b;

    /* renamed from: c */
    public final C68605e f43960c;

    /* renamed from: d */
    public final C68606f f43961d;

    /* renamed from: e */
    public final C8799f f43962e;

    /* renamed from: f */
    public final C62280f f43963f;

    /* renamed from: g */
    public final C68602b f43964g;

    /* renamed from: h */
    public final C68604d f43965h = new C68604d();

    /* renamed from: i */
    public final C68603c f43966i = new C68603c();

    /* renamed from: j */
    public final InterfaceC42823f<List<Throwable>> f43967j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m14, @NonNull List<InterfaceC34162n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m14);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        InterfaceC42823f<List<Throwable>> interfaceC42823fM268108e = C85318a.m268108e();
        this.f43967j = interfaceC42823fM268108e;
        this.f43958a = new C34164p(interfaceC42823fM268108e);
        this.f43959b = new C68601a();
        this.f43960c = new C68605e();
        this.f43961d = new C68606f();
        this.f43962e = new C8799f();
        this.f43963f = new C62280f();
        this.f43964g = new C68602b();
        m35154r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    @NonNull
    /* renamed from: a */
    public <Data> Registry m35137a(@NonNull Class<Data> cls, @NonNull InterfaceC8012d<Data> interfaceC8012d) {
        this.f43959b.m214509a(cls, interfaceC8012d);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public <TResource> Registry m35138b(@NonNull Class<TResource> cls, @NonNull InterfaceC8018j<TResource> interfaceC8018j) {
        this.f43961d.m214526a(cls, interfaceC8018j);
        return this;
    }

    @NonNull
    /* renamed from: c */
    public <Data, TResource> Registry m35139c(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull InterfaceC8017i<Data, TResource> interfaceC8017i) {
        m35141e("legacy_append", cls, cls2, interfaceC8017i);
        return this;
    }

    @NonNull
    /* renamed from: d */
    public <Model, Data> Registry m35140d(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull InterfaceC34163o<Model, Data> interfaceC34163o) {
        this.f43958a.m101794a(cls, cls2, interfaceC34163o);
        return this;
    }

    @NonNull
    /* renamed from: e */
    public <Data, TResource> Registry m35141e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull InterfaceC8017i<Data, TResource> interfaceC8017i) {
        this.f43960c.m214520a(str, interfaceC8017i, cls, cls2);
        return this;
    }

    @NonNull
    /* renamed from: f */
    public final <Data, TResource, Transcode> List<C24618i<Data, TResource, Transcode>> m35142f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f43960c.m214523d(cls, cls2)) {
            for (Class cls5 : this.f43963f.m194028b(cls4, cls3)) {
                arrayList.add(new C24618i(cls, cls4, cls5, this.f43960c.m214521b(cls, cls4), this.f43963f.m194027a(cls4, cls5), this.f43967j));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: g */
    public List<ImageHeaderParser> m35143g() {
        List<ImageHeaderParser> listM214513b = this.f43964g.m214513b();
        if (listM214513b.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listM214513b;
    }

    /* renamed from: h */
    public <Data, TResource, Transcode> C24628s<Data, TResource, Transcode> m35144h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        C24628s<Data, TResource, Transcode> c24628sM214514a = this.f43966i.m214514a(cls, cls2, cls3);
        C24628s<Data, TResource, Transcode> c24628s = null;
        if (this.f43966i.m214516c(c24628sM214514a)) {
            return null;
        }
        if (c24628sM214514a != null) {
            return c24628sM214514a;
        }
        List<C24618i<Data, TResource, Transcode>> listM35142f = m35142f(cls, cls2, cls3);
        if (listM35142f.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            c24628s = new C24628s<>(cls4, cls5, cls6, listM35142f, this.f43967j);
        }
        this.f43966i.m214517d(cls4, cls5, cls6, c24628s);
        return c24628s;
    }

    @NonNull
    /* renamed from: i */
    public <Model> List<InterfaceC34162n<Model, ?>> m35145i(@NonNull Model model) {
        return this.f43958a.m101796d(model);
    }

    @NonNull
    /* renamed from: j */
    public <Model, TResource, Transcode> List<Class<?>> m35146j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> listM214518a = this.f43965h.m214518a(cls, cls2, cls3);
        if (listM214518a == null) {
            listM214518a = new ArrayList<>();
            Iterator<Class<?>> it = this.f43958a.m101795c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f43960c.m214523d(it.next(), cls2)) {
                    if (!this.f43963f.m194028b(cls4, cls3).isEmpty() && !listM214518a.contains(cls4)) {
                        listM214518a.add(cls4);
                    }
                }
            }
            this.f43965h.m214519b(cls, cls2, cls3, Collections.unmodifiableList(listM214518a));
        }
        return listM214518a;
    }

    @NonNull
    /* renamed from: k */
    public <X> InterfaceC8018j<X> m35147k(@NonNull InterfaceC24630u<X> interfaceC24630u) throws NoResultEncoderAvailableException {
        InterfaceC8018j<X> interfaceC8018jM214527b = this.f43961d.m214527b(interfaceC24630u.mo72831b());
        if (interfaceC8018jM214527b != null) {
            return interfaceC8018jM214527b;
        }
        throw new NoResultEncoderAvailableException(interfaceC24630u.mo72831b());
    }

    @NonNull
    /* renamed from: l */
    public <X> InterfaceC8798e<X> m35148l(@NonNull X x14) {
        return this.f43962e.m35272a(x14);
    }

    @NonNull
    /* renamed from: m */
    public <X> InterfaceC8012d<X> m35149m(@NonNull X x14) throws NoSourceEncoderAvailableException {
        InterfaceC8012d<X> interfaceC8012dM214510b = this.f43959b.m214510b(x14.getClass());
        if (interfaceC8012dM214510b != null) {
            return interfaceC8012dM214510b;
        }
        throw new NoSourceEncoderAvailableException(x14.getClass());
    }

    /* renamed from: n */
    public boolean m35150n(@NonNull InterfaceC24630u<?> interfaceC24630u) {
        return this.f43961d.m214527b(interfaceC24630u.mo72831b()) != null;
    }

    @NonNull
    /* renamed from: o */
    public Registry m35151o(@NonNull ImageHeaderParser imageHeaderParser) {
        this.f43964g.m214512a(imageHeaderParser);
        return this;
    }

    @NonNull
    /* renamed from: p */
    public Registry m35152p(@NonNull InterfaceC8798e.a<?> aVar) {
        this.f43962e.m35273b(aVar);
        return this;
    }

    @NonNull
    /* renamed from: q */
    public <TResource, Transcode> Registry m35153q(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull InterfaceC62279e<TResource, Transcode> interfaceC62279e) {
        this.f43963f.m194029c(cls, cls2, interfaceC62279e);
        return this;
    }

    @NonNull
    /* renamed from: r */
    public final Registry m35154r(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f43960c.m214524e(arrayList);
        return this;
    }
}
