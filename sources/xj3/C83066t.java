package xj3;

import aj3.AbstractC1147k0;
import bj3.AbstractC6655f;
import bj3.InterfaceC6662m;
import ij3.AbstractC34812a0;
import java.io.IOException;

/* compiled from: WritableObjectId.java */
/* renamed from: xj3.t */
/* loaded from: classes10.dex */
public final class C83066t {

    /* renamed from: a */
    public final AbstractC1147k0<?> f342780a;

    /* renamed from: b */
    public Object f342781b;

    /* renamed from: c */
    public boolean f342782c = false;

    public C83066t(AbstractC1147k0<?> abstractC1147k0) {
        this.f342780a = abstractC1147k0;
    }

    /* renamed from: a */
    public Object m262273a(Object obj) {
        if (this.f342781b == null) {
            this.f342781b = this.f342780a.mo3672c(obj);
        }
        return this.f342781b;
    }

    /* renamed from: b */
    public void m262274b(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, C83055i c83055i) throws IOException {
        this.f342782c = true;
        if (abstractC6655f.mo4075g()) {
            Object obj = this.f342781b;
            abstractC6655f.mo4070b1(obj == null ? null : String.valueOf(obj));
            return;
        }
        InterfaceC6662m interfaceC6662m = c83055i.f342743b;
        if (interfaceC6662m != null) {
            abstractC6655f.mo4100y0(interfaceC6662m);
            c83055i.f342745d.mo74322f(this.f342781b, abstractC6655f, abstractC34812a0);
        }
    }

    /* renamed from: c */
    public boolean m262275c(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, C83055i c83055i) throws IOException {
        if (this.f342781b == null) {
            return false;
        }
        if (!this.f342782c && !c83055i.f342746e) {
            return false;
        }
        if (abstractC6655f.mo4075g()) {
            abstractC6655f.m28891c1(String.valueOf(this.f342781b));
            return true;
        }
        c83055i.f342745d.mo74322f(this.f342781b, abstractC6655f, abstractC34812a0);
        return true;
    }
}
