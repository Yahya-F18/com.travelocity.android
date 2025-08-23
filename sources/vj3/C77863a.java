package vj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34823l;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sj3.AbstractC68912h;

/* compiled from: ArrayNode.java */
/* renamed from: vj3.a */
/* loaded from: classes10.dex */
public class C77863a extends AbstractC77868f<C77863a> implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: e */
    public final List<AbstractC34823l> f318979e;

    public C77863a(C77874l c77874l) {
        super(c77874l);
        this.f318979e = new ArrayList();
    }

    /* renamed from: F */
    public C77863a m244804F(AbstractC34823l abstractC34823l) {
        this.f318979e.add(abstractC34823l);
        return this;
    }

    /* renamed from: G */
    public C77863a m244805G(AbstractC34823l abstractC34823l) {
        if (abstractC34823l == null) {
            abstractC34823l = m244814E();
        }
        m244804F(abstractC34823l);
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C77863a)) {
            return this.f318979e.equals(((C77863a) obj).f318979e);
        }
        return false;
    }

    public int hashCode() {
        return this.f318979e.hashCode();
    }

    @Override // bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.START_ARRAY;
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: j */
    public void mo3994j(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(this, EnumC6659j.START_ARRAY));
        Iterator<AbstractC34823l> it = this.f318979e.iterator();
        while (it.hasNext()) {
            ((AbstractC77864b) it.next()).mo3995l(abstractC6655f, abstractC34812a0);
        }
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        List<AbstractC34823l> list = this.f318979e;
        int size = list.size();
        abstractC6655f.mo4086n1(this, size);
        for (int i14 = 0; i14 < size; i14++) {
            ((AbstractC77864b) list.get(i14)).mo3995l(abstractC6655f, abstractC34812a0);
        }
        abstractC6655f.mo4090q0();
    }

    @Override // ij3.InterfaceC34824m.a
    /* renamed from: m */
    public boolean mo104077m(AbstractC34812a0 abstractC34812a0) {
        return this.f318979e.isEmpty();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: t */
    public Iterator<AbstractC34823l> mo104072t() {
        return this.f318979e.iterator();
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: u */
    public AbstractC34823l mo104073u(String str) {
        return null;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.ARRAY;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: w */
    public boolean mo104075w() {
        return true;
    }
}
