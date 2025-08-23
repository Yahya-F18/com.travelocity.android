package yj3;

import aj3.InterfaceC1146k;
import ak3.C1267l;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34814c;
import ij3.AbstractC34825n;
import ij3.C34836y;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Objects;
import jj3.InterfaceC37005a;
import wj3.InterfaceC79581i;

/* compiled from: EnumSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.m */
/* loaded from: classes10.dex */
public class C85630m extends AbstractC85623i0<Enum<?>> implements InterfaceC79581i {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final C1267l f353211f;

    /* renamed from: g */
    public final Boolean f353212g;

    public C85630m(C1267l c1267l, Boolean bool) {
        super(c1267l.m3958c(), false);
        this.f353211f = c1267l;
        this.f353212g = bool;
    }

    /* renamed from: w */
    public static Boolean m269003w(Class<?> cls, InterfaceC1146k.d dVar, boolean z14, Boolean bool) {
        InterfaceC1146k.c cVarM3661i = dVar == null ? null : dVar.m3661i();
        if (cVarM3661i == null || cVarM3661i == InterfaceC1146k.c.ANY || cVarM3661i == InterfaceC1146k.c.SCALAR) {
            return bool;
        }
        if (cVarM3661i == InterfaceC1146k.c.STRING || cVarM3661i == InterfaceC1146k.c.NATURAL) {
            return Boolean.FALSE;
        }
        if (cVarM3661i.m3651a() || cVarM3661i == InterfaceC1146k.c.ARRAY) {
            return Boolean.TRUE;
        }
        throw new IllegalArgumentException(String.format("Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation", cVarM3661i, cls.getName(), z14 ? "class" : "property"));
    }

    /* renamed from: y */
    public static C85630m m269004y(Class<?> cls, C34836y c34836y, AbstractC34814c abstractC34814c, InterfaceC1146k.d dVar) {
        return new C85630m(C1267l.m3957b(c34836y, cls), m269003w(cls, dVar, true, null));
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        InterfaceC1146k.d dVarM268990q = m268990q(abstractC34812a0, interfaceC34815d, mo104078c());
        if (dVarM268990q != null) {
            Boolean boolM269003w = m269003w(mo104078c(), dVarM268990q, false, this.f353212g);
            if (!Objects.equals(boolM269003w, this.f353212g)) {
                return new C85630m(this.f353211f, boolM269003w);
            }
        }
        return this;
    }

    /* renamed from: x */
    public final boolean m269005x(AbstractC34812a0 abstractC34812a0) {
        Boolean bool = this.f353212g;
        return bool != null ? bool.booleanValue() : abstractC34812a0.m103767o0(EnumC34837z.WRITE_ENUMS_USING_INDEX);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(Enum<?> r24, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (m269005x(abstractC34812a0)) {
            abstractC6655f.mo4055K0(r24.ordinal());
        } else if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_ENUMS_USING_TO_STRING)) {
            abstractC6655f.mo4094s1(r24.toString());
        } else {
            abstractC6655f.mo4093r1(this.f353211f.m3959d(r24));
        }
    }
}
