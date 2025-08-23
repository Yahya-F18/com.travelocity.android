package ek3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import java.io.IOException;
import java.time.ZoneId;
import sj3.AbstractC68912h;
import yj3.AbstractC85635o0;

/* compiled from: ZoneIdSerializer.java */
/* renamed from: ek3.t */
/* loaded from: classes10.dex */
public class C25017t extends AbstractC85635o0 {
    private static final long serialVersionUID = 1;

    public C25017t() {
        super(ZoneId.class);
    }

    @Override // yj3.AbstractC85635o0, ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215324f(obj, ZoneId.class, EnumC6659j.VALUE_STRING));
        mo74322f(obj, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // yj3.AbstractC85635o0
    /* renamed from: w */
    public String mo74359w(Object obj) {
        return obj.toString();
    }
}
