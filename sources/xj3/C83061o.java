package xj3;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;

/* compiled from: TypeWrappedSerializer.java */
/* renamed from: xj3.o */
/* loaded from: classes10.dex */
public final class C83061o extends AbstractC34825n<Object> implements InterfaceC79581i {

    /* renamed from: d */
    public final AbstractC68912h f342774d;

    /* renamed from: e */
    public final AbstractC34825n<Object> f342775e;

    public C83061o(AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n) {
        this.f342774d = abstractC68912h;
        this.f342775e = abstractC34825n;
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<?> abstractC34825nM103760k0 = this.f342775e;
        if (abstractC34825nM103760k0 instanceof InterfaceC79581i) {
            abstractC34825nM103760k0 = abstractC34812a0.m103760k0(abstractC34825nM103760k0, interfaceC34815d);
        }
        return abstractC34825nM103760k0 == this.f342775e ? this : new C83061o(this.f342774d, abstractC34825nM103760k0);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: c */
    public Class<Object> mo104078c() {
        return Object.class;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        this.f342775e.mo74331g(obj, abstractC6655f, abstractC34812a0, this.f342774d);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        this.f342775e.mo74331g(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
    }
}
