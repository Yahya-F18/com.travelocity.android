package mj3;

import ak3.AbstractC1272q;
import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.Set;
import lj3.AbstractC44131d;
import lj3.AbstractC44148u;
import pj3.C60353k;

/* compiled from: BeanAsArrayBuilderDeserializer.java */
/* renamed from: mj3.a */
/* loaded from: classes10.dex */
public class C52344a extends AbstractC44131d {
    private static final long serialVersionUID = 1;

    /* renamed from: C */
    public final AbstractC44131d f209635C;

    /* renamed from: D */
    public final AbstractC44148u[] f209636D;

    /* renamed from: E */
    public final C60353k f209637E;

    /* renamed from: F */
    public final AbstractC34821j f209638F;

    public C52344a(AbstractC44131d abstractC44131d, AbstractC34821j abstractC34821j, AbstractC44148u[] abstractC44148uArr, C60353k c60353k) {
        super(abstractC44131d);
        this.f209635C = abstractC44131d;
        this.f209638F = abstractC34821j;
        this.f209636D = abstractC44148uArr;
        this.f209637E = c60353k;
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: L0 */
    public Object mo138739L0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m164611f1(abstractC6657h, abstractC34818g);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: Z0 */
    public AbstractC44131d mo138740Z0(C52348c c52348c) {
        return new C52344a(this.f209635C.mo138740Z0(c52348c), this.f209638F, this.f209636D, this.f209637E);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: a1 */
    public AbstractC44131d mo138741a1(Set<String> set, Set<String> set2) {
        return new C52344a(this.f209635C.mo138741a1(set, set2), this.f209638F, this.f209636D, this.f209637E);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: b1 */
    public AbstractC44131d mo138742b1(boolean z14) {
        return new C52344a(this.f209635C.mo138742b1(z14), this.f209638F, this.f209636D, this.f209637E);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: c1 */
    public AbstractC44131d mo138743c1(C52367s c52367s) {
        return new C52344a(this.f209635C.mo138743c1(c52367s), this.f209638F, this.f209636D, this.f209637E);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (!abstractC6657h.mo28928f1()) {
            return m164613h1(abstractC34818g, m164611f1(abstractC6657h, abstractC34818g));
        }
        if (!this.f176967o) {
            return m164613h1(abstractC34818g, m164612g1(abstractC6657h, abstractC34818g));
        }
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        AbstractC44148u[] abstractC44148uArr = this.f209636D;
        int length = abstractC44148uArr.length;
        int i14 = 0;
        while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
            if (i14 == length) {
                if (!this.f176973u && abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    abstractC34818g.m103949H0(handledType(), "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
                    abstractC6657h.mo28945u1();
                }
                return m164613h1(abstractC34818g, objMo138982y);
            }
            AbstractC44148u abstractC44148u = abstractC44148uArr[i14];
            if (abstractC44148u != null) {
                try {
                    objMo138982y = abstractC44148u.mo138871n(abstractC6657h, abstractC34818g, objMo138982y);
                } catch (Exception e14) {
                    m138788d1(e14, objMo138982y, abstractC44148u.getName(), abstractC34818g);
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            i14++;
        }
        return m164613h1(abstractC34818g, objMo138982y);
    }

    /* renamed from: f1 */
    public Object m164611f1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC34818g.m103989h0(m172168o0(abstractC34818g), abstractC6657h.mo28929g(), abstractC6657h, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", this.f176960h.m104054r().getName(), abstractC6657h.mo28929g());
    }

    /* renamed from: g1 */
    public Object m164612g1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f176966n) {
            return m138775N0(abstractC6657h, abstractC34818g);
        }
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138982y);
        }
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        AbstractC44148u[] abstractC44148uArr = this.f209636D;
        int length = abstractC44148uArr.length;
        int i14 = 0;
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j) {
                break;
            }
            if (i14 == length) {
                if (!this.f176973u && abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    abstractC34818g.m103961N0(this, enumC6659j, "Unexpected JSON value(s); expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
                    abstractC6657h.mo28945u1();
                }
            } else {
                AbstractC44148u abstractC44148u = abstractC44148uArr[i14];
                i14++;
                if (abstractC44148u == null || !(clsM103962O == null || abstractC44148u.mo138934J(clsM103962O))) {
                    abstractC6657h.mo28945u1();
                } else {
                    try {
                        abstractC44148u.mo138871n(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, abstractC44148u.getName(), abstractC34818g);
                    }
                }
            }
        }
        return objMo138982y;
    }

    /* renamed from: h1 */
    public final Object m164613h1(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        try {
            return this.f209637E.mo188378n().invoke(obj, null);
        } catch (Exception e14) {
            return this.m138789e1(e14, abstractC34818g);
        }
    }

    @Override // lj3.AbstractC44131d, ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.FALSE;
    }

    @Override // lj3.AbstractC44131d, ij3.AbstractC34822k
    public AbstractC34822k<Object> unwrappingDeserializer(AbstractC1272q abstractC1272q) {
        return this.f209635C.unwrappingDeserializer(abstractC1272q);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: v0 */
    public final Object mo138761v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        C52370v c52370v = this.f176965m;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, this.f176959A);
        AbstractC44148u[] abstractC44148uArr = this.f209636D;
        int length = abstractC44148uArr.length;
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        int i14 = 0;
        Object objMo138871n = null;
        while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
            AbstractC44148u abstractC44148u = i14 < length ? abstractC44148uArr[i14] : null;
            if (abstractC44148u == null) {
                abstractC6657h.mo28945u1();
            } else if (clsM103962O != null && !abstractC44148u.mo138934J(clsM103962O)) {
                abstractC6657h.mo28945u1();
            } else if (objMo138871n != null) {
                try {
                    objMo138871n = abstractC44148u.mo138871n(abstractC6657h, abstractC34818g, objMo138871n);
                } catch (Exception e14) {
                    m138788d1(e14, objMo138871n, abstractC44148u.getName(), abstractC34818g);
                }
            } else {
                String name = abstractC44148u.getName();
                AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(name);
                if (!c52373yM164720e.m164733i(name) || abstractC44148uM164719d != null) {
                    if (abstractC44148uM164719d == null) {
                        c52373yM164720e.m164729e(abstractC44148u, abstractC44148u.m138940j(abstractC6657h, abstractC34818g));
                    } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, abstractC44148uM164719d.m138940j(abstractC6657h, abstractC34818g))) {
                        try {
                            objMo138871n = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                            if (objMo138871n.getClass() != this.f176960h.m104054r()) {
                                AbstractC34821j abstractC34821j = this.f176960h;
                                return abstractC34818g.mo103769q(abstractC34821j, String.format("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", C1263h.m3860G(abstractC34821j), objMo138871n.getClass().getName()));
                            }
                        } catch (Exception e15) {
                            m138788d1(e15, this.f176960h.m104054r(), name, abstractC34818g);
                        }
                    } else {
                        continue;
                    }
                }
            }
            i14++;
        }
        if (objMo138871n != null) {
            return objMo138871n;
        }
        try {
            return c52370v.m164718a(abstractC34818g, c52373yM164720e);
        } catch (Exception e16) {
            return m138789e1(e16, abstractC34818g);
        }
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: G0 */
    public AbstractC44131d mo138738G0() {
        return this;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return this.f209635C.deserialize(abstractC6657h, abstractC34818g, obj);
    }
}
