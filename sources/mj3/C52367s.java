package mj3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1155o0;
import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34834w;
import java.io.IOException;
import java.io.Serializable;
import lj3.AbstractC44148u;

/* compiled from: ObjectIdReader.java */
/* renamed from: mj3.s */
/* loaded from: classes10.dex */
public class C52367s implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final AbstractC34821j f209714d;

    /* renamed from: e */
    public final C34834w f209715e;

    /* renamed from: f */
    public final AbstractC1147k0<?> f209716f;

    /* renamed from: g */
    public final InterfaceC1155o0 f209717g;

    /* renamed from: h */
    public final AbstractC34822k<Object> f209718h;

    /* renamed from: i */
    public final AbstractC44148u f209719i;

    public C52367s(AbstractC34821j abstractC34821j, C34834w c34834w, AbstractC1147k0<?> abstractC1147k0, AbstractC34822k<?> abstractC34822k, AbstractC44148u abstractC44148u, InterfaceC1155o0 interfaceC1155o0) {
        this.f209714d = abstractC34821j;
        this.f209715e = c34834w;
        this.f209716f = abstractC1147k0;
        this.f209717g = interfaceC1155o0;
        this.f209718h = abstractC34822k;
        this.f209719i = abstractC44148u;
    }

    /* renamed from: a */
    public static C52367s m164710a(AbstractC34821j abstractC34821j, C34834w c34834w, AbstractC1147k0<?> abstractC1147k0, AbstractC34822k<?> abstractC34822k, AbstractC44148u abstractC44148u, InterfaceC1155o0 interfaceC1155o0) {
        return new C52367s(abstractC34821j, c34834w, abstractC1147k0, abstractC34822k, abstractC44148u, interfaceC1155o0);
    }

    /* renamed from: b */
    public AbstractC34822k<Object> m164711b() {
        return this.f209718h;
    }

    /* renamed from: c */
    public AbstractC34821j m164712c() {
        return this.f209714d;
    }

    /* renamed from: d */
    public boolean m164713d(String str, AbstractC6657h abstractC6657h) {
        return this.f209716f.m3674e(str, abstractC6657h);
    }

    /* renamed from: e */
    public boolean m164714e() {
        return this.f209716f.m3676g();
    }

    /* renamed from: f */
    public Object m164715f(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return this.f209718h.deserialize(abstractC6657h, abstractC34818g);
    }
}
