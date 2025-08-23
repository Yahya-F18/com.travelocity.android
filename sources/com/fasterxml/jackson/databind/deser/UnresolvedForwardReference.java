package com.fasterxml.jackson.databind.deser;

import bj3.AbstractC6657h;
import bj3.C6656g;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lj3.C44149v;
import mj3.C52374z;

/* loaded from: classes10.dex */
public class UnresolvedForwardReference extends JsonMappingException {
    private static final long serialVersionUID = 1;

    /* renamed from: g */
    public C52374z f61062g;

    /* renamed from: h */
    public List<C44149v> f61063h;

    public UnresolvedForwardReference(AbstractC6657h abstractC6657h, String str, C6656g c6656g, C52374z c52374z) {
        super(abstractC6657h, str, c6656g);
        this.f61062g = c52374z;
    }

    @Override // com.fasterxml.jackson.databind.JsonMappingException, com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.f61063h == null) {
            return message;
        }
        StringBuilder sb4 = new StringBuilder(message);
        Iterator<C44149v> it = this.f61063h.iterator();
        while (it.hasNext()) {
            sb4.append(it.next().toString());
            if (it.hasNext()) {
                sb4.append(", ");
            }
        }
        sb4.append('.');
        return sb4.toString();
    }

    /* renamed from: u */
    public void m49488u(Object obj, Class<?> cls, C6656g c6656g) {
        this.f61063h.add(new C44149v(obj, cls, c6656g));
    }

    /* renamed from: v */
    public C52374z m49489v() {
        return this.f61062g;
    }

    /* renamed from: w */
    public Object m49490w() {
        return this.f61062g.m164736c().f5924f;
    }

    public UnresolvedForwardReference(AbstractC6657h abstractC6657h, String str) {
        super(abstractC6657h, str);
        this.f61063h = new ArrayList();
    }
}
