package vj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import ij3.AbstractC34812a0;
import ij3.AbstractC34823l;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: BaseJsonNode.java */
/* renamed from: vj3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC77864b extends AbstractC34823l implements Serializable {
    private static final long serialVersionUID = 1;

    @Override // bj3.InterfaceC6667r
    /* renamed from: b */
    public AbstractC6657h.b mo28982b() {
        return null;
    }

    @Override // ij3.InterfaceC34824m
    /* renamed from: l */
    public abstract void mo3995l(AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException;

    public String toString() {
        return C77873k.m244821b(this);
    }

    public Object writeReplace() {
        return C77878p.m244843b(this);
    }
}
