package vj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import ij3.InterfaceC34824m;
import java.io.IOException;

/* compiled from: POJONode.java */
/* renamed from: vj3.t */
/* loaded from: classes10.dex */
public class C77882t extends AbstractC77885w {
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final Object f319033d;

    public C77882t(Object obj) {
        this.f319033d = obj;
    }

    /* renamed from: E */
    public boolean m244850E(C77882t c77882t) {
        Object obj = this.f319033d;
        return obj == null ? c77882t.f319033d == null : obj.equals(c77882t.f319033d);
    }

    /* renamed from: F */
    public Object m244851F() {
        return this.f319033d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77882t)) {
            return m244850E((C77882t) obj);
        }
        return false;
    }

    public int hashCode() {
        return this.f319033d.hashCode();
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_EMBEDDED_OBJECT;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        Object obj = this.f319033d;
        if (obj == null) {
            abstractC34812a0.m103730G(abstractC6655f);
        } else if (obj instanceof InterfaceC34824m) {
            ((InterfaceC34824m) obj).mo3995l(abstractC6655f, abstractC34812a0);
        } else {
            abstractC34812a0.m103731H(obj, abstractC6655f);
        }
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        Object obj = this.f319033d;
        return obj == null ? "null" : obj.toString();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: p */
    public byte[] mo104069p() throws IOException {
        Object obj = this.f319033d;
        return obj instanceof byte[] ? (byte[]) obj : super.mo104069p();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.POJO;
    }
}
