package ak3;

import bj3.AbstractC6655f;
import bj3.InterfaceC6662m;
import ij3.AbstractC34812a0;
import ij3.InterfaceC34824m;
import java.io.IOException;
import sj3.AbstractC68912h;

/* compiled from: RawValue.java */
/* renamed from: ak3.u */
/* loaded from: classes10.dex */
public class C1276u implements InterfaceC34824m {

    /* renamed from: d */
    public Object f6461d;

    public C1276u(String str) {
        this.f6461d = str;
    }

    /* renamed from: a */
    public void m3992a(AbstractC6655f abstractC6655f) throws IOException {
        Object obj = this.f6461d;
        if (obj instanceof InterfaceC6662m) {
            abstractC6655f.mo28896i1((InterfaceC6662m) obj);
        } else {
            abstractC6655f.mo4079j1(String.valueOf(obj));
        }
    }

    /* renamed from: b */
    public void m3993b(AbstractC6655f abstractC6655f) throws IOException {
        Object obj = this.f6461d;
        if (obj instanceof InterfaceC34824m) {
            abstractC6655f.writeObject(obj);
        } else {
            m3992a(abstractC6655f);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1276u)) {
            return false;
        }
        Object obj2 = this.f6461d;
        Object obj3 = ((C1276u) obj).f6461d;
        if (obj2 == obj3) {
            return true;
        }
        return obj2 != null && obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f6461d;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: j */
    public void mo3994j(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        Object obj = this.f6461d;
        if (obj instanceof InterfaceC34824m) {
            ((InterfaceC34824m) obj).mo3994j(abstractC6655f, abstractC34812a0, abstractC68912h);
        } else if (obj instanceof InterfaceC6662m) {
            mo3995l(abstractC6655f, abstractC34812a0);
        }
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: l */
    public void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        Object obj = this.f6461d;
        if (obj instanceof InterfaceC34824m) {
            ((InterfaceC34824m) obj).mo3995l(abstractC6655f, abstractC34812a0);
        } else {
            m3992a(abstractC6655f);
        }
    }

    public String toString() {
        return String.format("[RawValue of type %s]", C1263h.m3894h(this.f6461d));
    }
}
