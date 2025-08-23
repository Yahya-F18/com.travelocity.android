package wj3;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.util.Map;
import pj3.AbstractC60351j;
import yj3.C85643u;

/* compiled from: AnyGetterWriter.java */
/* renamed from: wj3.a */
/* loaded from: classes10.dex */
public class C79573a {

    /* renamed from: a */
    public final InterfaceC34815d f328385a;

    /* renamed from: b */
    public final AbstractC60351j f328386b;

    /* renamed from: c */
    public AbstractC34825n<Object> f328387c;

    /* renamed from: d */
    public C85643u f328388d;

    public C79573a(InterfaceC34815d interfaceC34815d, AbstractC60351j abstractC60351j, AbstractC34825n<?> abstractC34825n) {
        this.f328386b = abstractC60351j;
        this.f328385a = interfaceC34815d;
        this.f328387c = abstractC34825n;
        if (abstractC34825n instanceof C85643u) {
            this.f328388d = (C85643u) abstractC34825n;
        }
    }

    /* renamed from: a */
    public void m250755a(C34836y c34836y) {
        this.f328386b.m188478i(c34836y.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* renamed from: b */
    public void m250756b(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, InterfaceC79585m interfaceC79585m) throws Exception {
        Object objMo188379o = this.f328386b.mo188379o(obj);
        if (objMo188379o == null) {
            return;
        }
        if (!(objMo188379o instanceof Map)) {
            abstractC34812a0.mo103769q(this.f328385a.getType(), String.format("Value returned by 'any-getter' (%s()) not java.util.Map but %s", this.f328386b.mo188295d(), objMo188379o.getClass().getName()));
        }
        C85643u c85643u = this.f328388d;
        if (c85643u != null) {
            c85643u.m269049N(abstractC34812a0, abstractC6655f, obj, (Map) objMo188379o, interfaceC79585m, null);
        } else {
            this.f328387c.mo74322f(objMo188379o, abstractC6655f, abstractC34812a0);
        }
    }

    /* renamed from: c */
    public void m250757c(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        Object objMo188379o = this.f328386b.mo188379o(obj);
        if (objMo188379o == null) {
            return;
        }
        if (!(objMo188379o instanceof Map)) {
            abstractC34812a0.mo103769q(this.f328385a.getType(), String.format("Value returned by 'any-getter' %s() not java.util.Map but %s", this.f328386b.mo188295d(), objMo188379o.getClass().getName()));
        }
        C85643u c85643u = this.f328388d;
        if (c85643u != null) {
            c85643u.m269054S((Map) objMo188379o, abstractC6655f, abstractC34812a0);
        } else {
            this.f328387c.mo74322f(objMo188379o, abstractC6655f, abstractC34812a0);
        }
    }

    /* renamed from: d */
    public void m250758d(AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC34825n<?> abstractC34825n = this.f328387c;
        if (abstractC34825n instanceof InterfaceC79581i) {
            AbstractC34825n<?> abstractC34825nM103759j0 = abstractC34812a0.m103759j0(abstractC34825n, this.f328385a);
            this.f328387c = abstractC34825nM103759j0;
            if (abstractC34825nM103759j0 instanceof C85643u) {
                this.f328388d = (C85643u) abstractC34825nM103759j0;
            }
        }
    }
}
