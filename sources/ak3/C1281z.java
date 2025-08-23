package ak3;

import bj3.AbstractC6658i;
import bj3.C6656g;
import com.fasterxml.jackson.core.JsonProcessingException;
import ej3.C24963d;
import fj3.C27361d;

/* compiled from: TokenBufferReadContext.java */
/* renamed from: ak3.z */
/* loaded from: classes10.dex */
public class C1281z extends AbstractC6658i {

    /* renamed from: c */
    public final AbstractC6658i f6515c;

    /* renamed from: d */
    public final C6656g f6516d;

    /* renamed from: e */
    public String f6517e;

    /* renamed from: f */
    public Object f6518f;

    public C1281z(AbstractC6658i abstractC6658i, C24963d c24963d) {
        super(abstractC6658i);
        this.f6515c = abstractC6658i.mo4162e();
        this.f6517e = abstractC6658i.mo4160b();
        this.f6518f = abstractC6658i.mo4161c();
        if (abstractC6658i instanceof C27361d) {
            this.f6516d = ((C27361d) abstractC6658i).m81342u(c24963d);
        } else {
            this.f6516d = C6656g.f34941j;
        }
    }

    /* renamed from: m */
    public static C1281z m4159m(AbstractC6658i abstractC6658i) {
        return abstractC6658i == null ? new C1281z() : new C1281z(abstractC6658i, C24963d.m74147r());
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: b */
    public String mo4160b() {
        return this.f6517e;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: c */
    public Object mo4161c() {
        return this.f6518f;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: e */
    public AbstractC6658i mo4162e() {
        return this.f6515c;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: i */
    public void mo4163i(Object obj) {
        this.f6518f = obj;
    }

    /* renamed from: k */
    public C1281z m4164k() {
        this.f34976b++;
        return new C1281z(this, 1, -1);
    }

    /* renamed from: l */
    public C1281z m4165l() {
        this.f34976b++;
        return new C1281z(this, 2, -1);
    }

    /* renamed from: n */
    public C1281z m4166n() {
        AbstractC6658i abstractC6658i = this.f6515c;
        return abstractC6658i instanceof C1281z ? (C1281z) abstractC6658i : abstractC6658i == null ? new C1281z() : new C1281z(abstractC6658i, this.f6516d);
    }

    /* renamed from: o */
    public void m4167o(String str) throws JsonProcessingException {
        this.f6517e = str;
    }

    /* renamed from: p */
    public void m4168p() {
        this.f34976b++;
    }

    public C1281z(AbstractC6658i abstractC6658i, C6656g c6656g) {
        super(abstractC6658i);
        this.f6515c = abstractC6658i.mo4162e();
        this.f6517e = abstractC6658i.mo4160b();
        this.f6518f = abstractC6658i.mo4161c();
        this.f6516d = c6656g;
    }

    public C1281z() {
        super(0, -1);
        this.f6515c = null;
        this.f6516d = C6656g.f34941j;
    }

    public C1281z(C1281z c1281z, int i14, int i15) {
        super(i14, i15);
        this.f6515c = c1281z;
        this.f6516d = c1281z.f6516d;
    }
}
