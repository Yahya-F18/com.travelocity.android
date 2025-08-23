package vj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import ij3.AbstractC34812a0;
import java.io.IOException;

/* compiled from: NullNode.java */
/* renamed from: vj3.q */
/* loaded from: classes10.dex */
public class C77879q extends AbstractC77885w {

    /* renamed from: d */
    public static final C77879q f319031d = new C77879q();
    private static final long serialVersionUID = 1;

    /* renamed from: E */
    public static C77879q m244845E() {
        return f319031d;
    }

    public boolean equals(Object obj) {
        return obj == this || (obj instanceof C77879q);
    }

    public int hashCode() {
        return EnumC77875m.NULL.ordinal();
    }

    @Override // vj3.AbstractC77885w, bj3.InterfaceC6667r
    /* renamed from: i */
    public EnumC6659j mo28983i() {
        return EnumC6659j.VALUE_NULL;
    }

    @Override // vj3.AbstractC77864b, ij3.InterfaceC34824m
    /* renamed from: l */
    public final void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC34812a0.m103730G(abstractC6655f);
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: n */
    public String mo104067n() {
        return "null";
    }

    public Object readResolve() {
        return f319031d;
    }

    @Override // ij3.AbstractC34823l
    /* renamed from: v */
    public EnumC77875m mo104074v() {
        return EnumC77875m.NULL;
    }
}
