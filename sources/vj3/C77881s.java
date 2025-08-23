package vj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34823l;
import ij3.EnumC34837z;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import sj3.AbstractC68912h;

/* compiled from: ObjectNode.java */
/* renamed from: vj3.s */
/* loaded from: classes10.dex */
public class C77881s extends AbstractC77868f<C77881s> implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: e */
    public final Map<String, AbstractC34823l> f319032e;

    public C77881s(C77874l c77874l) {
        super(c77874l);
        this.f319032e = new LinkedHashMap();
    }

    /* renamed from: F */
    public boolean m244846F(C77881s c77881s) {
        return this.f319032e.equals(c77881s.f319032e);
    }

    /* renamed from: G */
    public Iterator<Map.Entry<String, AbstractC34823l>> m244847G() {
        return this.f319032e.entrySet().iterator();
    }

    /* renamed from: H */
    public AbstractC34823l m244848H(String str, AbstractC34823l abstractC34823l) {
        if (abstractC34823l == null) {
            abstractC34823l = m244814E();
        }
        return this.f319032e.put(str, abstractC34823l);
    }

    /* renamed from: J */
    public <T extends AbstractC34823l> T m244849J(String str, AbstractC34823l abstractC34823l) {
        if (abstractC34823l == null) {
            abstractC34823l = m244814E();
        }
        this.f319032e.put(str, abstractC34823l);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77881s)) {
            return m244846F((C77881s) obj);
        }
        return false;
    }

    public int hashCode() {
        return this.f319032e.hashCode();
    }

    @Override // bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.START_OBJECT;
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: j */
    public void mo3994j(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        boolean z14 = (abstractC34812a0 == null || abstractC34812a0.m103767o0(EnumC34837z.WRITE_EMPTY_JSON_ARRAYS)) ? false : true;
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(this, EnumC6659j.START_OBJECT));
        for (Map.Entry<String, AbstractC34823l> entry : this.f319032e.entrySet()) {
            AbstractC77864b abstractC77864b = (AbstractC77864b) entry.getValue();
            if (!z14 || !abstractC77864b.mo104075w() || !abstractC77864b.mo104077m(abstractC34812a0)) {
                abstractC6655f.mo4102z0(entry.getKey());
                abstractC77864b.mo3995l(abstractC6655f, abstractC34812a0);
            }
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        boolean z14 = (abstractC34812a0 == null || abstractC34812a0.m103767o0(EnumC34837z.WRITE_EMPTY_JSON_ARRAYS)) ? false : true;
        abstractC6655f.mo4089p1(this);
        for (Map.Entry<String, AbstractC34823l> entry : this.f319032e.entrySet()) {
            AbstractC77864b abstractC77864b = (AbstractC77864b) entry.getValue();
            if (!z14 || !abstractC77864b.mo104075w() || !abstractC77864b.mo104077m(abstractC34812a0)) {
                abstractC6655f.mo4102z0(entry.getKey());
                abstractC77864b.mo3995l(abstractC6655f, abstractC34812a0);
            }
        }
        abstractC6655f.mo4095t0();
    }

    @Override // ij3.InterfaceC34824m.a
    /* renamed from: m */
    public boolean mo104077m(AbstractC34812a0 abstractC34812a0) {
        return this.f319032e.isEmpty();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: t */
    public Iterator<AbstractC34823l> mo104072t() {
        return this.f319032e.values().iterator();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: u */
    public AbstractC34823l mo104073u(String str) {
        return this.f319032e.get(str);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.OBJECT;
    }
}
