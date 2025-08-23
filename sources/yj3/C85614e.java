package yj3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;

/* compiled from: BooleanSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.e */
/* loaded from: classes10.dex */
public final class C85614e extends AbstractC85623i0<Object> implements InterfaceC79581i {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final boolean f353194f;

    /* compiled from: BooleanSerializer.java */
    /* renamed from: yj3.e$a */
    public static final class a extends AbstractC85623i0<Object> implements InterfaceC79581i {
        private static final long serialVersionUID = 1;

        /* renamed from: f */
        public final boolean f353195f;

        public a(boolean z14) {
            super(z14 ? Boolean.TYPE : Boolean.class, false);
            this.f353195f = z14;
        }

        @Override // wj3.InterfaceC79581i
        /* renamed from: a */
        public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
            InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, Boolean.class);
            return (dVarM268990q == null || dVarM268990q.m3661i().m3651a()) ? this : new C85614e(this.f353195f);
        }

        @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
        /* renamed from: f */
        public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
            abstractC6655f.mo4055K0(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
        /* renamed from: g */
        public final void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
            abstractC6655f.mo4085n0(Boolean.TRUE.equals(obj));
        }
    }

    public C85614e(boolean z14) {
        super(z14 ? Boolean.TYPE : Boolean.class, false);
        this.f353194f = z14;
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
        if (dVarM268990q != null) {
            InterfaceC1146k.c cVarM3661i = dVarM268990q.m3661i();
            if (cVarM3661i.m3651a()) {
                return new a(this.f353194f);
            }
            if (cVarM3661i == InterfaceC1146k.c.STRING) {
                return new C85633n0(this.f353206d);
            }
        }
        return this;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        abstractC6655f.mo4085n0(Boolean.TRUE.equals(obj));
    }

    @Override // yj3.AbstractC85623i0, ij3.AbstractC34825n
    /* renamed from: g */
    public final void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        abstractC6655f.mo4085n0(Boolean.TRUE.equals(obj));
    }
}
