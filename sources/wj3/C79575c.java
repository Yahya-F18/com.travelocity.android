package wj3;

import aj3.InterfaceC1160r;
import ak3.AbstractC1272q;
import ak3.C1263h;
import ak3.InterfaceC1256b;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.C24970k;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34833v;
import ij3.C34834w;
import ij3.C34836y;
import ij3.EnumC34827p;
import ij3.EnumC34837z;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import jj3.InterfaceC37005a;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.C60347h;
import pj3.C60353k;
import sj3.AbstractC68912h;
import xj3.AbstractC83057k;
import xj3.C83064r;
import yj3.AbstractC85612d;

/* compiled from: BeanPropertyWriter.java */
@InterfaceC37005a
/* renamed from: wj3.c */
/* loaded from: classes10.dex */
public class C79575c extends AbstractC79586n implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: w */
    public static final Object f328394w = InterfaceC1160r.a.NON_EMPTY;

    /* renamed from: f */
    public final C24970k f328395f;

    /* renamed from: g */
    public final C34834w f328396g;

    /* renamed from: h */
    public final AbstractC34821j f328397h;

    /* renamed from: i */
    public final AbstractC34821j f328398i;

    /* renamed from: j */
    public AbstractC34821j f328399j;

    /* renamed from: k */
    public final transient InterfaceC1256b f328400k;

    /* renamed from: l */
    public final AbstractC60351j f328401l;

    /* renamed from: m */
    public transient Method f328402m;

    /* renamed from: n */
    public transient Field f328403n;

    /* renamed from: o */
    public AbstractC34825n<Object> f328404o;

    /* renamed from: p */
    public AbstractC34825n<Object> f328405p;

    /* renamed from: q */
    public AbstractC68912h f328406q;

    /* renamed from: r */
    public transient AbstractC83057k f328407r;

    /* renamed from: s */
    public final boolean f328408s;

    /* renamed from: t */
    public final Object f328409t;

    /* renamed from: u */
    public final Class<?>[] f328410u;

    /* renamed from: v */
    public transient HashMap<Object, Object> f328411v;

    public C79575c(AbstractC60362t abstractC60362t, AbstractC60351j abstractC60351j, InterfaceC1256b interfaceC1256b, AbstractC34821j abstractC34821j, AbstractC34825n<?> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC34821j abstractC34821j2, boolean z14, Object obj, Class<?>[] clsArr) {
        super(abstractC60362t);
        this.f328401l = abstractC60351j;
        this.f328400k = interfaceC1256b;
        this.f328395f = new C24970k(abstractC60362t.getName());
        this.f328396g = abstractC60362t.mo4005F();
        this.f328397h = abstractC34821j;
        this.f328404o = abstractC34825n;
        this.f328407r = abstractC34825n == null ? AbstractC83057k.m262241c() : null;
        this.f328406q = abstractC68912h;
        this.f328398i = abstractC34821j2;
        if (abstractC60351j instanceof C60347h) {
            this.f328402m = null;
            this.f328403n = (Field) abstractC60351j.mo188378n();
        } else if (abstractC60351j instanceof C60353k) {
            this.f328402m = (Method) abstractC60351j.mo188378n();
            this.f328403n = null;
        } else {
            this.f328402m = null;
            this.f328403n = null;
        }
        this.f328408s = z14;
        this.f328409t = obj;
        this.f328405p = null;
        this.f328410u = clsArr;
    }

    /* renamed from: A */
    public C79575c m250794A(AbstractC1272q abstractC1272q) {
        return new C83064r(this, abstractC1272q);
    }

    /* renamed from: B */
    public boolean m250795B() {
        return this.f328408s;
    }

    /* renamed from: C */
    public boolean m250796C(C34834w c34834w) {
        C34834w c34834w2 = this.f328396g;
        return c34834w2 != null ? c34834w2.equals(c34834w) : c34834w.m104191f(this.f328395f.getValue()) && !c34834w.m104189d();
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f328401l;
    }

    /* renamed from: e */
    public AbstractC34825n<Object> mo250797e(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC34821j abstractC34821j = this.f328399j;
        AbstractC83057k.d dVarM262245e = abstractC34821j != null ? abstractC83057k.m262245e(abstractC34812a0.m103726C(abstractC34821j, cls), abstractC34812a0, this) : abstractC83057k.m262246f(cls, abstractC34812a0, this);
        AbstractC83057k abstractC83057k2 = dVarM262245e.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f328407r = abstractC83057k2;
        }
        return dVarM262245e.f342756a;
    }

    /* renamed from: f */
    public boolean m250798f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC34825n<?> abstractC34825n) throws IOException {
        if (abstractC34825n.mo104082i()) {
            return false;
        }
        if (abstractC34812a0.m103767o0(EnumC34837z.FAIL_ON_SELF_REFERENCES)) {
            if (!(abstractC34825n instanceof AbstractC85612d)) {
                return false;
            }
            abstractC34812a0.mo103769q(getType(), "Direct self-reference leading to cycle");
            return false;
        }
        if (!abstractC34812a0.m103767o0(EnumC34837z.WRITE_SELF_REFERENCES_AS_NULL)) {
            return false;
        }
        if (this.f328405p == null) {
            return true;
        }
        if (!abstractC6655f.mo4092r().m28953f()) {
            abstractC6655f.mo4100y0(this.f328395f);
        }
        this.f328405p.mo74322f(null, abstractC6655f, abstractC34812a0);
        return true;
    }

    /* renamed from: g */
    public C79575c m250799g(C34834w c34834w) {
        return new C79575c(this, c34834w);
    }

    @Override // ij3.InterfaceC34815d, ak3.InterfaceC1273r
    public String getName() {
        return this.f328395f.getValue();
    }

    @Override // ij3.InterfaceC34815d
    public AbstractC34821j getType() {
        return this.f328397h;
    }

    /* renamed from: h */
    public void mo250800h(AbstractC34825n<Object> abstractC34825n) {
        AbstractC34825n<Object> abstractC34825n2 = this.f328405p;
        if (abstractC34825n2 != null && abstractC34825n2 != abstractC34825n) {
            throw new IllegalStateException(String.format("Cannot override _nullSerializer: had a %s, trying to set to %s", C1263h.m3894h(this.f328405p), C1263h.m3894h(abstractC34825n)));
        }
        this.f328405p = abstractC34825n;
    }

    /* renamed from: j */
    public void mo250801j(AbstractC34825n<Object> abstractC34825n) {
        AbstractC34825n<Object> abstractC34825n2 = this.f328404o;
        if (abstractC34825n2 != null && abstractC34825n2 != abstractC34825n) {
            throw new IllegalStateException(String.format("Cannot override _serializer: had a %s, trying to set to %s", C1263h.m3894h(this.f328404o), C1263h.m3894h(abstractC34825n)));
        }
        this.f328404o = abstractC34825n;
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: l */
    public C34834w mo103896l() {
        return new C34834w(this.f328395f.getValue());
    }

    /* renamed from: m */
    public void m250802m(AbstractC68912h abstractC68912h) {
        this.f328406q = abstractC68912h;
    }

    /* renamed from: n */
    public void m250803n(C34836y c34836y) throws SecurityException {
        this.f328401l.m188478i(c34836y.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* renamed from: o */
    public final Object m250804o(Object obj) throws Exception {
        Method method = this.f328402m;
        return method == null ? this.f328403n.get(obj) : method.invoke(obj, null);
    }

    /* renamed from: p */
    public AbstractC34821j m250805p() {
        return this.f328398i;
    }

    /* renamed from: q */
    public AbstractC68912h m250806q() {
        return this.f328406q;
    }

    /* renamed from: r */
    public Class<?>[] m250807r() {
        return this.f328410u;
    }

    public Object readResolve() {
        AbstractC60351j abstractC60351j = this.f328401l;
        if (abstractC60351j instanceof C60347h) {
            this.f328402m = null;
            this.f328403n = (Field) abstractC60351j.mo188378n();
        } else if (abstractC60351j instanceof C60353k) {
            this.f328402m = (Method) abstractC60351j.mo188378n();
            this.f328403n = null;
        }
        if (this.f328404o == null) {
            this.f328407r = AbstractC83057k.m262241c();
        }
        return this;
    }

    /* renamed from: s */
    public boolean m250808s() {
        return this.f328405p != null;
    }

    /* renamed from: t */
    public boolean m250809t() {
        return this.f328404o != null;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder(40);
        sb4.append("property '");
        sb4.append(getName());
        sb4.append("' (");
        if (this.f328402m != null) {
            sb4.append("via method ");
            sb4.append(this.f328402m.getDeclaringClass().getName());
            sb4.append("#");
            sb4.append(this.f328402m.getName());
        } else if (this.f328403n != null) {
            sb4.append("field \"");
            sb4.append(this.f328403n.getDeclaringClass().getName());
            sb4.append("#");
            sb4.append(this.f328403n.getName());
        } else {
            sb4.append("virtual");
        }
        if (this.f328404o == null) {
            sb4.append(", no static serializer");
        } else {
            sb4.append(", static serializer of type " + this.f328404o.getClass().getName());
        }
        sb4.append(')');
        return sb4.toString();
    }

    /* renamed from: u */
    public C79575c mo250810u(AbstractC1272q abstractC1272q) {
        String strMo3972c = abstractC1272q.mo3972c(this.f328395f.getValue());
        return strMo3972c.equals(this.f328395f.toString()) ? this : m250799g(C34834w.m104186a(strMo3972c));
    }

    /* renamed from: v */
    public void mo250811v(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        Method method = this.f328402m;
        Object objInvoke = method == null ? this.f328403n.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            AbstractC34825n<Object> abstractC34825n = this.f328405p;
            if (abstractC34825n != null) {
                abstractC34825n.mo74322f(null, abstractC6655f, abstractC34812a0);
                return;
            } else {
                abstractC6655f.mo4044C0();
                return;
            }
        }
        AbstractC34825n<?> abstractC34825nMo250797e = this.f328404o;
        if (abstractC34825nMo250797e == null) {
            Class<?> cls = objInvoke.getClass();
            AbstractC83057k abstractC83057k = this.f328407r;
            AbstractC34825n<?> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
            abstractC34825nMo250797e = abstractC34825nMo262250j == null ? mo250797e(abstractC83057k, cls, abstractC34812a0) : abstractC34825nMo262250j;
        }
        Object obj2 = this.f328409t;
        if (obj2 != null) {
            if (f328394w == obj2) {
                if (abstractC34825nMo250797e.mo104079d(abstractC34812a0, objInvoke)) {
                    m250814y(obj, abstractC6655f, abstractC34812a0);
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                m250814y(obj, abstractC6655f, abstractC34812a0);
                return;
            }
        }
        if (objInvoke == obj && m250798f(obj, abstractC6655f, abstractC34812a0, abstractC34825nMo250797e)) {
            return;
        }
        AbstractC68912h abstractC68912h = this.f328406q;
        if (abstractC68912h == null) {
            abstractC34825nMo250797e.mo74322f(objInvoke, abstractC6655f, abstractC34812a0);
        } else {
            abstractC34825nMo250797e.mo74331g(objInvoke, abstractC6655f, abstractC34812a0, abstractC68912h);
        }
    }

    /* renamed from: w */
    public void mo250812w(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        Method method = this.f328402m;
        Object objInvoke = method == null ? this.f328403n.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            if (this.f328405p != null) {
                abstractC6655f.mo4100y0(this.f328395f);
                this.f328405p.mo74322f(null, abstractC6655f, abstractC34812a0);
                return;
            }
            return;
        }
        AbstractC34825n<?> abstractC34825nMo250797e = this.f328404o;
        if (abstractC34825nMo250797e == null) {
            Class<?> cls = objInvoke.getClass();
            AbstractC83057k abstractC83057k = this.f328407r;
            AbstractC34825n<?> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
            abstractC34825nMo250797e = abstractC34825nMo262250j == null ? mo250797e(abstractC83057k, cls, abstractC34812a0) : abstractC34825nMo262250j;
        }
        Object obj2 = this.f328409t;
        if (obj2 != null) {
            if (f328394w == obj2) {
                if (abstractC34825nMo250797e.mo104079d(abstractC34812a0, objInvoke)) {
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj && m250798f(obj, abstractC6655f, abstractC34812a0, abstractC34825nMo250797e)) {
            return;
        }
        abstractC6655f.mo4100y0(this.f328395f);
        AbstractC68912h abstractC68912h = this.f328406q;
        if (abstractC68912h == null) {
            abstractC34825nMo250797e.mo74322f(objInvoke, abstractC6655f, abstractC34812a0);
        } else {
            abstractC34825nMo250797e.mo74331g(objInvoke, abstractC6655f, abstractC34812a0, abstractC68912h);
        }
    }

    /* renamed from: x */
    public void m250813x(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        if (abstractC6655f.m28894e()) {
            return;
        }
        abstractC6655f.m28893d1(this.f328395f.getValue());
    }

    /* renamed from: y */
    public void m250814y(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        AbstractC34825n<Object> abstractC34825n = this.f328405p;
        if (abstractC34825n != null) {
            abstractC34825n.mo74322f(null, abstractC6655f, abstractC34812a0);
        } else {
            abstractC6655f.mo4044C0();
        }
    }

    /* renamed from: z */
    public void m250815z(AbstractC34821j abstractC34821j) {
        this.f328399j = abstractC34821j;
    }

    public C79575c() {
        super(C34833v.f132496m);
        this.f328401l = null;
        this.f328400k = null;
        this.f328395f = null;
        this.f328396g = null;
        this.f328410u = null;
        this.f328397h = null;
        this.f328404o = null;
        this.f328407r = null;
        this.f328406q = null;
        this.f328398i = null;
        this.f328402m = null;
        this.f328403n = null;
        this.f328408s = false;
        this.f328409t = null;
        this.f328405p = null;
    }

    public C79575c(C79575c c79575c) {
        this(c79575c, c79575c.f328395f);
    }

    public C79575c(C79575c c79575c, C34834w c34834w) {
        super(c79575c);
        this.f328395f = new C24970k(c34834w.m104188c());
        this.f328396g = c79575c.f328396g;
        this.f328400k = c79575c.f328400k;
        this.f328397h = c79575c.f328397h;
        this.f328401l = c79575c.f328401l;
        this.f328402m = c79575c.f328402m;
        this.f328403n = c79575c.f328403n;
        this.f328404o = c79575c.f328404o;
        this.f328405p = c79575c.f328405p;
        if (c79575c.f328411v != null) {
            this.f328411v = new HashMap<>(c79575c.f328411v);
        }
        this.f328398i = c79575c.f328398i;
        this.f328407r = c79575c.f328407r;
        this.f328408s = c79575c.f328408s;
        this.f328409t = c79575c.f328409t;
        this.f328410u = c79575c.f328410u;
        this.f328406q = c79575c.f328406q;
        this.f328399j = c79575c.f328399j;
    }

    public C79575c(C79575c c79575c, C24970k c24970k) {
        super(c79575c);
        this.f328395f = c24970k;
        this.f328396g = c79575c.f328396g;
        this.f328401l = c79575c.f328401l;
        this.f328400k = c79575c.f328400k;
        this.f328397h = c79575c.f328397h;
        this.f328402m = c79575c.f328402m;
        this.f328403n = c79575c.f328403n;
        this.f328404o = c79575c.f328404o;
        this.f328405p = c79575c.f328405p;
        if (c79575c.f328411v != null) {
            this.f328411v = new HashMap<>(c79575c.f328411v);
        }
        this.f328398i = c79575c.f328398i;
        this.f328407r = c79575c.f328407r;
        this.f328408s = c79575c.f328408s;
        this.f328409t = c79575c.f328409t;
        this.f328410u = c79575c.f328410u;
        this.f328406q = c79575c.f328406q;
        this.f328399j = c79575c.f328399j;
    }
}
