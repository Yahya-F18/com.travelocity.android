package yj3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Objects;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import wj3.InterfaceC79581i;

/* compiled from: ArraySerializerBase.java */
/* renamed from: yj3.a */
/* loaded from: classes10.dex */
public abstract class AbstractC85606a<T> extends AbstractC79580h<T> implements InterfaceC79581i {

    /* renamed from: f */
    public final InterfaceC34815d f353155f;

    /* renamed from: g */
    public final Boolean f353156g;

    public AbstractC85606a(Class<T> cls) {
        super(cls);
        this.f353155f = null;
        this.f353156g = null;
    }

    /* renamed from: A */
    public abstract void mo262261A(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException;

    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM268990q;
        if (interfaceC34815d == null || (dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c())) == null) {
            return this;
        }
        Boolean boolM3657e = dVarM268990q.m3657e(InterfaceC1146k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
        return !Objects.equals(boolM3657e, this.f353156g) ? mo262266z(interfaceC34815d, boolM3657e) : this;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public final void mo74331g(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(t14, EnumC6659j.START_ARRAY));
        abstractC6655f.mo28906z(t14);
        mo262261A(t14, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    /* renamed from: y */
    public final boolean m268910y(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f353156g;
        return bool == null ? abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : bool.booleanValue();
    }

    /* renamed from: z */
    public abstract AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool);

    public AbstractC85606a(AbstractC85606a<?> abstractC85606a, InterfaceC34815d interfaceC34815d, Boolean bool) {
        super(abstractC85606a.f353206d, false);
        this.f353155f = interfaceC34815d;
        this.f353156g = bool;
    }
}
