package vj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import ij3.AbstractC34812a0;
import ij3.AbstractC34823l;
import java.io.IOException;
import sj3.AbstractC68912h;

/* compiled from: ValueNode.java */
/* renamed from: vj3.w */
/* loaded from: classes10.dex */
public abstract class AbstractC77885w extends AbstractC77864b {
    private static final long serialVersionUID = 1;

    /* renamed from: i */
    public abstract EnumC6659j mo28983i();

    @Override // ij3.InterfaceC34824m
    /* renamed from: j */
    public void mo3994j(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(this, mo28983i()));
        mo3995l(abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: u */
    public final AbstractC34823l mo104073u(String str) {
        return null;
    }
}
