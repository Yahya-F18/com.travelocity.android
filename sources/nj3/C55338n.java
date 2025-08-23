package nj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import mj3.C52370v;
import mj3.C52373y;
import pj3.C60353k;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: FactoryBasedEnumDeserializer.java */
/* renamed from: nj3.n */
/* loaded from: classes10.dex */
public class C55338n extends AbstractC55315b0<Object> implements InterfaceC44136i {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final AbstractC34821j f219102h;

    /* renamed from: i */
    public final C60353k f219103i;

    /* renamed from: j */
    public final AbstractC34822k<?> f219104j;

    /* renamed from: k */
    public final AbstractC44150w f219105k;

    /* renamed from: l */
    public final AbstractC44148u[] f219106l;

    /* renamed from: m */
    public final boolean f219107m;

    /* renamed from: n */
    public transient C52370v f219108n;

    public C55338n(Class<?> cls, C60353k c60353k, AbstractC34821j abstractC34821j, AbstractC44150w abstractC44150w, AbstractC44148u[] abstractC44148uArr) {
        super(cls);
        this.f219103i = c60353k;
        this.f219107m = true;
        this.f219102h = (abstractC34821j.m104062z(String.class) || abstractC34821j.m104062z(CharSequence.class)) ? null : abstractC34821j;
        this.f219104j = null;
        this.f219105k = abstractC44150w;
        this.f219106l = abstractC44148uArr;
    }

    /* renamed from: v0 */
    private Throwable m172298v0(Throwable th4, AbstractC34818g abstractC34818g) throws IOException {
        Throwable thM3859F = C1263h.m3859F(th4);
        C1263h.m3895h0(thM3859F);
        boolean z14 = abstractC34818g == null || abstractC34818g.m104002t0(EnumC34819h.WRAP_EXCEPTIONS);
        if (thM3859F instanceof IOException) {
            if (!z14 || !(thM3859F instanceof JacksonException)) {
                throw ((IOException) thM3859F);
            }
        } else if (!z14) {
            C1263h.m3899j0(thM3859F);
        }
        return thM3859F;
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34821j abstractC34821j;
        return (this.f219104j == null && (abstractC34821j = this.f219102h) != null && this.f219106l == null) ? new C55338n(this, (AbstractC34822k<?>) abstractC34818g.m103950I(abstractC34821j, interfaceC34815d)) : this;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objMo28918N0;
        AbstractC34822k<?> abstractC34822k = this.f219104j;
        if (abstractC34822k != null) {
            objMo28918N0 = abstractC34822k.deserialize(abstractC6657h, abstractC34818g);
        } else {
            if (!this.f219107m) {
                abstractC6657h.mo28945u1();
                try {
                    return this.f219103i.mo188382r();
                } catch (Exception e14) {
                    return abstractC34818g.m103983b0(this.f219015d, null, C1263h.m3901k0(e14));
                }
            }
            if (this.f219106l != null) {
                if (!abstractC6657h.mo28930g1()) {
                    AbstractC34821j abstractC34821jM172168o0 = m172168o0(abstractC34818g);
                    abstractC34818g.m103945F0(abstractC34821jM172168o0, "Input mismatch reading Enum %s: properties-based `@JsonCreator` (%s) expects JSON Object (JsonToken.START_OBJECT), got JsonToken.%s", C1263h.m3860G(abstractC34821jM172168o0), this.f219103i, abstractC6657h.mo28929g());
                }
                if (this.f219108n == null) {
                    this.f219108n = C52370v.m164717c(abstractC34818g, this.f219105k, this.f219106l, abstractC34818g.m104004u0(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                }
                abstractC6657h.mo4128l1();
                return m172300u0(abstractC6657h, abstractC34818g, this.f219108n);
            }
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g == null || enumC6659jMo28929g.m28961m()) {
                objMo28918N0 = abstractC6657h.mo28918N0();
            } else {
                abstractC6657h.mo28945u1();
                objMo28918N0 = "";
            }
        }
        try {
            return this.f219103i.m188509A(this.f219015d, objMo28918N0);
        } catch (Exception e15) {
            Throwable thM3901k0 = C1263h.m3901k0(e15);
            if ((thM3901k0 instanceof IllegalArgumentException) && abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return abstractC34818g.m103983b0(this.f219015d, objMo28918N0, thM3901k0);
        }
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return this.f219104j == null ? deserialize(abstractC6657h, abstractC34818g) : abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Enum;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f219105k;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.FALSE;
    }

    /* renamed from: t0 */
    public final Object m172299t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws IOException {
        try {
            return abstractC44148u.m138940j(abstractC6657h, abstractC34818g);
        } catch (Exception e14) {
            return this.m172301w0(e14, this.handledType(), abstractC44148u.getName(), abstractC34818g);
        }
    }

    /* renamed from: u0 */
    public Object m172300u0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C52370v c52370v) throws IOException {
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, null);
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4122f);
            if (!c52373yM164720e.m164733i(strMo4122f) || abstractC44148uM164719d != null) {
                if (abstractC44148uM164719d != null) {
                    c52373yM164720e.m164726b(abstractC44148uM164719d, m172299t0(abstractC6657h, abstractC34818g, abstractC44148uM164719d));
                } else {
                    abstractC6657h.mo28945u1();
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        return c52370v.m164718a(abstractC34818g, c52373yM164720e);
    }

    /* renamed from: w0 */
    public Object m172301w0(Throwable th4, Object obj, String str, AbstractC34818g abstractC34818g) throws IOException {
        throw JsonMappingException.m49481t(m172298v0(th4, abstractC34818g), obj, str);
    }

    public C55338n(Class<?> cls, C60353k c60353k) {
        super(cls);
        this.f219103i = c60353k;
        this.f219107m = false;
        this.f219102h = null;
        this.f219104j = null;
        this.f219105k = null;
        this.f219106l = null;
    }

    public C55338n(C55338n c55338n, AbstractC34822k<?> abstractC34822k) {
        super(c55338n.f219015d);
        this.f219102h = c55338n.f219102h;
        this.f219103i = c55338n.f219103i;
        this.f219107m = c55338n.f219107m;
        this.f219105k = c55338n.f219105k;
        this.f219106l = c55338n.f219106l;
        this.f219104j = abstractC34822k;
    }
}
