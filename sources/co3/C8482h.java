package co3;

import androidx.annotation.NonNull;
import ao3.InterfaceC5019a;
import ao3.InterfaceC5020b;
import co3.C8482h;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;
import zn3.InterfaceC88080f;

/* compiled from: ProtobufEncoder.java */
/* renamed from: co3.h */
/* loaded from: classes10.dex */
public class C8482h {

    /* renamed from: a */
    public final Map<Class<?>, InterfaceC88078d<?>> f43196a;

    /* renamed from: b */
    public final Map<Class<?>, InterfaceC88080f<?>> f43197b;

    /* renamed from: c */
    public final InterfaceC88078d<Object> f43198c;

    /* compiled from: ProtobufEncoder.java */
    /* renamed from: co3.h$a */
    public static final class a implements InterfaceC5020b<a> {

        /* renamed from: d */
        public static final InterfaceC88078d<Object> f43199d = new InterfaceC88078d() { // from class: co3.g
            @Override // zn3.InterfaceC88076b
            /* renamed from: a */
            public final void mo29328a(Object obj, InterfaceC88079e interfaceC88079e) {
                C8482h.a.m34493b(obj, interfaceC88079e);
            }
        };

        /* renamed from: a */
        public final Map<Class<?>, InterfaceC88078d<?>> f43200a = new HashMap();

        /* renamed from: b */
        public final Map<Class<?>, InterfaceC88080f<?>> f43201b = new HashMap();

        /* renamed from: c */
        public InterfaceC88078d<Object> f43202c = f43199d;

        /* renamed from: b */
        public static /* synthetic */ void m34493b(Object obj, InterfaceC88079e interfaceC88079e) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        /* renamed from: c */
        public C8482h m34494c() {
            return new C8482h(new HashMap(this.f43200a), new HashMap(this.f43201b), this.f43202c);
        }

        @NonNull
        /* renamed from: d */
        public a m34495d(@NonNull InterfaceC5019a interfaceC5019a) {
            interfaceC5019a.mo23759a(this);
            return this;
        }

        @Override // ao3.InterfaceC5020b
        @NonNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public <U> a mo23760a(@NonNull Class<U> cls, @NonNull InterfaceC88078d<? super U> interfaceC88078d) {
            this.f43200a.put(cls, interfaceC88078d);
            this.f43201b.remove(cls);
            return this;
        }
    }

    public C8482h(Map<Class<?>, InterfaceC88078d<?>> map, Map<Class<?>, InterfaceC88080f<?>> map2, InterfaceC88078d<Object> interfaceC88078d) {
        this.f43196a = map;
        this.f43197b = map2;
        this.f43198c = interfaceC88078d;
    }

    /* renamed from: a */
    public static a m34490a() {
        return new a();
    }

    /* renamed from: b */
    public void m34491b(@NonNull Object obj, @NonNull OutputStream outputStream) throws IOException {
        new C8480f(outputStream, this.f43196a, this.f43197b, this.f43198c).m34487t(obj);
    }

    @NonNull
    /* renamed from: c */
    public byte[] m34492c(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m34491b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
