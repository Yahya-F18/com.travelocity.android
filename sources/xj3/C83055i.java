package xj3;

import aj3.AbstractC1147k0;
import bj3.InterfaceC6662m;
import ej3.C24970k;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34834w;

/* compiled from: ObjectIdWriter.java */
/* renamed from: xj3.i */
/* loaded from: classes10.dex */
public final class C83055i {

    /* renamed from: a */
    public final AbstractC34821j f342742a;

    /* renamed from: b */
    public final InterfaceC6662m f342743b;

    /* renamed from: c */
    public final AbstractC1147k0<?> f342744c;

    /* renamed from: d */
    public final AbstractC34825n<Object> f342745d;

    /* renamed from: e */
    public final boolean f342746e;

    public C83055i(AbstractC34821j abstractC34821j, InterfaceC6662m interfaceC6662m, AbstractC1147k0<?> abstractC1147k0, AbstractC34825n<?> abstractC34825n, boolean z14) {
        this.f342742a = abstractC34821j;
        this.f342743b = interfaceC6662m;
        this.f342744c = abstractC1147k0;
        this.f342745d = abstractC34825n;
        this.f342746e = z14;
    }

    /* renamed from: a */
    public static C83055i m262238a(AbstractC34821j abstractC34821j, C34834w c34834w, AbstractC1147k0<?> abstractC1147k0, boolean z14) {
        String strM104188c = c34834w == null ? null : c34834w.m104188c();
        return new C83055i(abstractC34821j, strM104188c != null ? new C24970k(strM104188c) : null, abstractC1147k0, null, z14);
    }

    /* renamed from: b */
    public C83055i m262239b(boolean z14) {
        return z14 == this.f342746e ? this : new C83055i(this.f342742a, this.f342743b, this.f342744c, this.f342745d, z14);
    }

    /* renamed from: c */
    public C83055i m262240c(AbstractC34825n<?> abstractC34825n) {
        return new C83055i(this.f342742a, this.f342743b, this.f342744c, abstractC34825n, this.f342746e);
    }
}
