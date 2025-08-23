package ij3;

import aj3.InterfaceC1128b;
import aj3.InterfaceC1129b0;
import aj3.InterfaceC1140h;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1156p;
import aj3.InterfaceC1160r;
import aj3.InterfaceC1162s;
import aj3.InterfaceC1166w;
import ak3.AbstractC1272q;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import jj3.InterfaceC37009e;
import jj3.InterfaceC37010f;
import kj3.AbstractC40607m;
import pj3.AbstractC60335b;
import pj3.AbstractC60336b0;
import pj3.AbstractC60351j;
import pj3.C60338c0;
import pj3.C60339d;
import pj3.C60347h;
import pj3.C60353k;
import pj3.InterfaceC60352j0;
import sj3.C68906b;
import sj3.InterfaceC68911g;
import wj3.C79575c;

/* compiled from: AnnotationIntrospector.java */
/* renamed from: ij3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC34813b implements Serializable {

    /* compiled from: AnnotationIntrospector.java */
    /* renamed from: ij3.b$a */
    public static class a {

        /* renamed from: a */
        public final EnumC89805a f132348a;

        /* renamed from: b */
        public final String f132349b;

        /* compiled from: AnnotationIntrospector.java */
        /* renamed from: ij3.b$a$a, reason: collision with other inner class name */
        public enum EnumC89805a {
            MANAGED_REFERENCE,
            BACK_REFERENCE
        }

        public a(EnumC89805a enumC89805a, String str) {
            this.f132348a = enumC89805a;
            this.f132349b = str;
        }

        /* renamed from: a */
        public static a m103859a(String str) {
            return new a(EnumC89805a.BACK_REFERENCE, str);
        }

        /* renamed from: e */
        public static a m103860e(String str) {
            return new a(EnumC89805a.MANAGED_REFERENCE, str);
        }

        /* renamed from: b */
        public String m103861b() {
            return this.f132349b;
        }

        /* renamed from: c */
        public boolean m103862c() {
            return this.f132348a == EnumC89805a.BACK_REFERENCE;
        }

        /* renamed from: d */
        public boolean m103863d() {
            return this.f132348a == EnumC89805a.MANAGED_REFERENCE;
        }
    }

    /* renamed from: u0 */
    public static AbstractC34813b m103784u0() {
        return AbstractC60336b0.f239902d;
    }

    /* renamed from: A */
    public Object mo103785A(C60339d c60339d) {
        return null;
    }

    /* renamed from: B */
    public Object mo103786B(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: C */
    public C60338c0 mo103787C(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: E */
    public Class<?> mo103789E(C60339d c60339d) {
        return null;
    }

    /* renamed from: F */
    public InterfaceC37009e.a mo103790F(C60339d c60339d) {
        return null;
    }

    /* renamed from: G */
    public InterfaceC1166w.a mo103791G(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: H */
    public List<C34834w> mo103792H(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: I */
    public InterfaceC68911g<?> mo103793I(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) {
        return null;
    }

    /* renamed from: J */
    public String mo103794J(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: K */
    public String mo103795K(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: L */
    public InterfaceC1156p.a mo103796L(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        return mo103797M(abstractC60335b);
    }

    @Deprecated
    /* renamed from: M */
    public InterfaceC1156p.a mo103797M(AbstractC60335b abstractC60335b) {
        return InterfaceC1156p.a.m3687f();
    }

    /* renamed from: N */
    public InterfaceC1160r.b mo103798N(AbstractC60335b abstractC60335b) {
        return InterfaceC1160r.b.m3698c();
    }

    /* renamed from: O */
    public InterfaceC1162s.a mo103799O(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        return InterfaceC1162s.a.m3712c();
    }

    /* renamed from: P */
    public Integer mo103800P(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: Q */
    public InterfaceC68911g<?> mo103801Q(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j) {
        return null;
    }

    /* renamed from: R */
    public a mo103802R(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: S */
    public C34834w mo103803S(AbstractC40607m<?> abstractC40607m, C60347h c60347h, C34834w c34834w) {
        return null;
    }

    /* renamed from: T */
    public C34834w mo103804T(C60339d c60339d) {
        return null;
    }

    /* renamed from: U */
    public Object mo103805U(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: V */
    public Object mo103806V(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: W */
    public String[] mo103807W(C60339d c60339d) {
        return null;
    }

    /* renamed from: X */
    public Boolean mo103808X(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: Y */
    public InterfaceC37010f.b mo103809Y(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: Z */
    public Object mo103810Z(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: a */
    public <A extends Annotation> A m103811a(AbstractC60335b abstractC60335b, Class<A> cls) {
        return (A) abstractC60335b.mo188294c(cls);
    }

    /* renamed from: a0 */
    public InterfaceC1129b0.a mo103812a0(AbstractC60335b abstractC60335b) {
        return InterfaceC1129b0.a.m3632c();
    }

    /* renamed from: b */
    public boolean m103813b(AbstractC60335b abstractC60335b, Class<? extends Annotation> cls) {
        return abstractC60335b.mo188298g(cls);
    }

    /* renamed from: b0 */
    public List<C68906b> mo103814b0(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: c */
    public boolean m103815c(AbstractC60335b abstractC60335b, Class<? extends Annotation>[] clsArr) {
        return abstractC60335b.mo188299h(clsArr);
    }

    /* renamed from: c0 */
    public String mo103816c0(C60339d c60339d) {
        return null;
    }

    /* renamed from: d0 */
    public InterfaceC68911g<?> mo103818d0(AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC34821j abstractC34821j) {
        return null;
    }

    /* renamed from: e0 */
    public AbstractC1272q mo103820e0(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: f */
    public Object mo103821f(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: f0 */
    public Object mo103822f0(C60339d c60339d) {
        return null;
    }

    /* renamed from: g */
    public Object mo103823g(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: g0 */
    public Class<?>[] mo103824g0(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: h */
    public InterfaceC1140h.a mo103825h(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        if (!mo103839o0(abstractC60335b)) {
            return null;
        }
        InterfaceC1140h.a aVarMo103827i = mo103827i(abstractC60335b);
        return aVarMo103827i == null ? InterfaceC1140h.a.DEFAULT : aVarMo103827i;
    }

    /* renamed from: h0 */
    public C34834w m103826h0(AbstractC60335b abstractC60335b) {
        return null;
    }

    @Deprecated
    /* renamed from: i */
    public InterfaceC1140h.a mo103827i(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: i0 */
    public Boolean mo103828i0(AbstractC60335b abstractC60335b) {
        if ((abstractC60335b instanceof C60353k) && mo103830j0((C60353k) abstractC60335b)) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* renamed from: j */
    public Enum<?> mo103829j(Class<Enum<?>> cls) {
        return null;
    }

    @Deprecated
    /* renamed from: j0 */
    public boolean mo103830j0(C60353k c60353k) {
        return false;
    }

    /* renamed from: k0 */
    public Boolean mo103831k0(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: l */
    public Object mo103832l(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: l0 */
    public Boolean mo103833l0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: m */
    public Object mo103834m(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: m0 */
    public Boolean mo103835m0(AbstractC60335b abstractC60335b) {
        if ((abstractC60335b instanceof C60353k) && mo103837n0((C60353k) abstractC60335b)) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* renamed from: n */
    public Object mo103836n(AbstractC60335b abstractC60335b) {
        return null;
    }

    @Deprecated
    /* renamed from: n0 */
    public boolean mo103837n0(C60353k c60353k) {
        return false;
    }

    @Deprecated
    /* renamed from: o0 */
    public boolean mo103839o0(AbstractC60335b abstractC60335b) {
        return false;
    }

    /* renamed from: p0 */
    public boolean mo103841p0(AbstractC60351j abstractC60351j) {
        return false;
    }

    /* renamed from: q */
    public Object mo103842q(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: q0 */
    public Boolean mo103843q0(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: r */
    public InterfaceC1146k.d mo103844r(AbstractC60335b abstractC60335b) {
        return InterfaceC1146k.d.m3653b();
    }

    /* renamed from: r0 */
    public boolean mo103845r0(Annotation annotation) {
        return false;
    }

    /* renamed from: s */
    public String mo103846s(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: s0 */
    public Boolean mo103847s0(C60339d c60339d) {
        return null;
    }

    /* renamed from: t */
    public InterfaceC1128b.a mo103848t(AbstractC60351j abstractC60351j) {
        Object objMo103850u = mo103850u(abstractC60351j);
        if (objMo103850u != null) {
            return InterfaceC1128b.a.m3624c(objMo103850u);
        }
        return null;
    }

    /* renamed from: t0 */
    public Boolean mo103849t0(AbstractC60351j abstractC60351j) {
        return null;
    }

    @Deprecated
    /* renamed from: u */
    public Object mo103850u(AbstractC60351j abstractC60351j) {
        return null;
    }

    /* renamed from: v */
    public Object mo103851v(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: w */
    public Object mo103853w(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: x */
    public Boolean mo103855x(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: x0 */
    public C60353k mo103856x0(AbstractC40607m<?> abstractC40607m, C60353k c60353k, C60353k c60353k2) {
        return null;
    }

    /* renamed from: y */
    public C34834w mo103857y(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: z */
    public C34834w mo103858z(AbstractC60335b abstractC60335b) {
        return null;
    }

    /* renamed from: D */
    public C60338c0 mo103788D(AbstractC60335b abstractC60335b, C60338c0 c60338c0) {
        return c60338c0;
    }

    /* renamed from: e */
    public InterfaceC60352j0<?> mo103819e(C60339d c60339d, InterfaceC60352j0<?> interfaceC60352j0) {
        return interfaceC60352j0;
    }

    /* renamed from: d */
    public void mo103817d(AbstractC40607m<?> abstractC40607m, C60339d c60339d, List<C79575c> list) {
    }

    /* renamed from: o */
    public void mo103838o(Class<?> cls, Enum<?>[] enumArr, String[][] strArr) {
    }

    /* renamed from: p */
    public String[] mo103840p(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        return strArr;
    }

    /* renamed from: v0 */
    public AbstractC34821j mo103852v0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b, AbstractC34821j abstractC34821j) throws JsonMappingException {
        return abstractC34821j;
    }

    /* renamed from: w0 */
    public AbstractC34821j mo103854w0(AbstractC40607m<?> abstractC40607m, AbstractC60335b abstractC60335b, AbstractC34821j abstractC34821j) throws JsonMappingException {
        return abstractC34821j;
    }
}
