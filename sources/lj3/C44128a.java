package lj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;
import aj3.InterfaceC1155o0;
import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34834w;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import lj3.AbstractC44150w;
import mj3.C52367s;
import mj3.C52371w;
import mj3.C52374z;
import pj3.AbstractC60351j;
import pj3.C60338c0;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: AbstractDeserializer.java */
/* renamed from: lj3.a */
/* loaded from: classes10.dex */
public class C44128a extends AbstractC34822k<Object> implements InterfaceC44136i, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final AbstractC34821j f176922d;

    /* renamed from: e */
    public final C52367s f176923e;

    /* renamed from: f */
    public final Map<String, AbstractC44148u> f176924f;

    /* renamed from: g */
    public transient Map<String, AbstractC44148u> f176925g;

    /* renamed from: h */
    public final boolean f176926h;

    /* renamed from: i */
    public final boolean f176927i;

    /* renamed from: j */
    public final boolean f176928j;

    /* renamed from: k */
    public final boolean f176929k;

    public C44128a(C44132e c44132e, AbstractC34814c abstractC34814c, Map<String, AbstractC44148u> map, Map<String, AbstractC44148u> map2) {
        AbstractC34821j abstractC34821jM103892z = abstractC34814c.m103892z();
        this.f176922d = abstractC34821jM103892z;
        this.f176923e = c44132e.m138819t();
        this.f176924f = map;
        this.f176925g = map2;
        Class<?> clsM104054r = abstractC34821jM103892z.m104054r();
        this.f176926h = clsM104054r.isAssignableFrom(String.class);
        boolean z14 = true;
        this.f176927i = clsM104054r == Boolean.TYPE || clsM104054r.isAssignableFrom(Boolean.class);
        this.f176928j = clsM104054r == Integer.TYPE || clsM104054r.isAssignableFrom(Integer.class);
        if (clsM104054r != Double.TYPE && !clsM104054r.isAssignableFrom(Double.class)) {
            z14 = false;
        }
        this.f176929k = z14;
    }

    /* renamed from: e */
    public static C44128a m138662e(AbstractC34814c abstractC34814c) {
        return new C44128a(abstractC34814c);
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC60351j abstractC60351jMo103893a;
        C60338c0 c60338c0Mo103787C;
        AbstractC1147k0<?> abstractC1147k0M103908o;
        AbstractC44148u abstractC44148u;
        AbstractC34821j abstractC34821j;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (interfaceC34815d == null || abstractC34813bM103964P == null || (abstractC60351jMo103893a = interfaceC34815d.mo103893a()) == null || (c60338c0Mo103787C = abstractC34813bM103964P.mo103787C(abstractC60351jMo103893a)) == null) {
            return this.f176925g == null ? this : new C44128a(this, this.f176923e, null);
        }
        InterfaceC1155o0 interfaceC1155o0M103909p = abstractC34818g.m103909p(abstractC60351jMo103893a, c60338c0Mo103787C);
        C60338c0 c60338c0Mo103788D = abstractC34813bM103964P.mo103788D(abstractC60351jMo103893a, c60338c0Mo103787C);
        Class<? extends AbstractC1147k0<?>> clsM188303c = c60338c0Mo103788D.m188303c();
        if (clsM188303c == AbstractC1153n0.class) {
            C34834w c34834wM188304d = c60338c0Mo103788D.m188304d();
            Map<String, AbstractC44148u> map = this.f176925g;
            AbstractC44148u abstractC44148u2 = map == null ? null : map.get(c34834wM188304d.m104188c());
            if (abstractC44148u2 == null) {
                abstractC34818g.mo103769q(this.f176922d, String.format("Invalid Object Id definition for %s: cannot find property with name %s", C1263h.m3877X(handledType()), C1263h.m3874U(c34834wM188304d)));
            }
            AbstractC34821j type = abstractC44148u2.getType();
            abstractC1147k0M103908o = new C52371w(c60338c0Mo103788D.m188306f());
            abstractC34821j = type;
            abstractC44148u = abstractC44148u2;
        } else {
            interfaceC1155o0M103909p = abstractC34818g.m103909p(abstractC60351jMo103893a, c60338c0Mo103788D);
            AbstractC34821j abstractC34821j2 = abstractC34818g.mo103763m().m276595M(abstractC34818g.m103938C(clsM188303c), AbstractC1147k0.class)[0];
            abstractC1147k0M103908o = abstractC34818g.m103908o(abstractC60351jMo103893a, c60338c0Mo103788D);
            abstractC44148u = null;
            abstractC34821j = abstractC34821j2;
        }
        return new C44128a(this, C52367s.m164710a(abstractC34821j, c60338c0Mo103788D.m188304d(), abstractC1147k0M103908o, abstractC34818g.m103960N(abstractC34821j), abstractC44148u, interfaceC1155o0M103909p), null);
    }

    /* renamed from: c */
    public Object m138663c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objM164715f = this.f176923e.m164715f(abstractC6657h, abstractC34818g);
        C52367s c52367s = this.f176923e;
        C52374z c52374zMo103958M = abstractC34818g.mo103958M(objM164715f, c52367s.f209716f, c52367s.f209717g);
        Object objM164739f = c52374zMo103958M.m164739f();
        if (objM164739f != null) {
            return objM164739f;
        }
        throw new UnresolvedForwardReference(abstractC6657h, "Could not resolve Object Id [" + objM164715f + "] -- unresolved forward-reference?", abstractC6657h.mo4137x(), c52374zMo103958M);
    }

    /* renamed from: d */
    public Object m138664d(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        switch (abstractC6657h.mo28931h()) {
            case 6:
                if (this.f176926h) {
                    return abstractC6657h.mo4132q0();
                }
                return null;
            case 7:
                if (this.f176928j) {
                    return Integer.valueOf(abstractC6657h.mo4111Y());
                }
                return null;
            case 8:
                if (this.f176929k) {
                    return Double.valueOf(abstractC6657h.mo4106J());
                }
                return null;
            case 9:
                if (this.f176927i) {
                    return Boolean.TRUE;
                }
                return null;
            case 10:
                if (this.f176927i) {
                    return Boolean.FALSE;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC34818g.m103984c0(this.f176922d.m104054r(), new AbstractC44150w.a(this.f176922d), abstractC6657h, "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information", new Object[0]);
    }

    @Override // ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        EnumC6659j enumC6659jMo28929g;
        if (this.f176923e != null && (enumC6659jMo28929g = abstractC6657h.mo28929g()) != null) {
            if (enumC6659jMo28929g.m28961m()) {
                return m138663c(abstractC6657h, abstractC34818g);
            }
            if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
                enumC6659jMo28929g = abstractC6657h.mo4128l1();
            }
            if (enumC6659jMo28929g == EnumC6659j.FIELD_NAME && this.f176923e.m164714e() && this.f176923e.m164713d(abstractC6657h.mo4122f(), abstractC6657h)) {
                return m138663c(abstractC6657h, abstractC34818g);
            }
        }
        Object objM138664d = m138664d(abstractC6657h, abstractC34818g);
        return objM138664d != null ? objM138664d : abstractC68909e.mo215296e(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public AbstractC44148u findBackReference(String str) {
        Map<String, AbstractC44148u> map = this.f176924f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // ij3.AbstractC34822k
    public C52367s getObjectIdReader() {
        return this.f176923e;
    }

    @Override // ij3.AbstractC34822k
    public Class<?> handledType() {
        return this.f176922d.m104054r();
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.POJO;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return null;
    }

    public C44128a(AbstractC34814c abstractC34814c) {
        AbstractC34821j abstractC34821jM103892z = abstractC34814c.m103892z();
        this.f176922d = abstractC34821jM103892z;
        this.f176923e = null;
        this.f176924f = null;
        Class<?> clsM104054r = abstractC34821jM103892z.m104054r();
        this.f176926h = clsM104054r.isAssignableFrom(String.class);
        boolean z14 = true;
        this.f176927i = clsM104054r == Boolean.TYPE || clsM104054r.isAssignableFrom(Boolean.class);
        this.f176928j = clsM104054r == Integer.TYPE || clsM104054r.isAssignableFrom(Integer.class);
        if (clsM104054r != Double.TYPE && !clsM104054r.isAssignableFrom(Double.class)) {
            z14 = false;
        }
        this.f176929k = z14;
    }

    public C44128a(C44128a c44128a, C52367s c52367s, Map<String, AbstractC44148u> map) {
        this.f176922d = c44128a.f176922d;
        this.f176924f = c44128a.f176924f;
        this.f176926h = c44128a.f176926h;
        this.f176927i = c44128a.f176927i;
        this.f176928j = c44128a.f176928j;
        this.f176929k = c44128a.f176929k;
        this.f176923e = c52367s;
        this.f176925g = map;
    }
}
