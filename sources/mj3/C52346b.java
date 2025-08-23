package mj3;

import ak3.AbstractC1272q;
import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.Set;
import lj3.AbstractC44131d;
import lj3.AbstractC44148u;

/* compiled from: BeanAsArrayDeserializer.java */
/* renamed from: mj3.b */
/* loaded from: classes10.dex */
public class C52346b extends AbstractC44131d {
    private static final long serialVersionUID = 1;

    /* renamed from: C */
    public final AbstractC44131d f209641C;

    /* renamed from: D */
    public final AbstractC44148u[] f209642D;

    public C52346b(AbstractC44131d abstractC44131d, AbstractC44148u[] abstractC44148uArr) {
        super(abstractC44131d);
        this.f209641C = abstractC44131d;
        this.f209642D = abstractC44148uArr;
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: L0 */
    public Object mo138739L0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return m164614f1(abstractC6657h, abstractC34818g);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: Z0 */
    public AbstractC44131d mo138740Z0(C52348c c52348c) {
        return new C52346b(this.f209641C.mo138740Z0(c52348c), this.f209642D);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: a1 */
    public AbstractC44131d mo138741a1(Set<String> set, Set<String> set2) {
        return new C52346b(this.f209641C.mo138741a1(set, set2), this.f209642D);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: b1 */
    public AbstractC44131d mo138742b1(boolean z14) {
        return new C52346b(this.f209641C.mo138742b1(z14), this.f209642D);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: c1 */
    public AbstractC44131d mo138743c1(C52367s c52367s) {
        return new C52346b(this.f209641C.mo138743c1(c52367s), this.f209642D);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (!abstractC6657h.mo28928f1()) {
            return m164614f1(abstractC6657h, abstractC34818g);
        }
        if (!this.f176967o) {
            return m164615g1(abstractC6657h, abstractC34818g);
        }
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        abstractC6657h.mo28941r1(objMo138982y);
        AbstractC44148u[] abstractC44148uArr = this.f209642D;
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
                    abstractC34818g.m103961N0(this, enumC6659j, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    abstractC6657h.mo28945u1();
                } while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY);
            } else {
                AbstractC44148u abstractC44148u = abstractC44148uArr[i14];
                if (abstractC44148u != null) {
                    try {
                        abstractC44148u.mo138870m(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, abstractC44148u.getName(), abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
                i14++;
            }
        }
        return objMo138982y;
    }

    /* renamed from: f1 */
    public Object m164614f1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC34818g.m103989h0(m172168o0(abstractC34818g), abstractC6657h.mo28929g(), abstractC6657h, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", C1263h.m3860G(this.f176960h), abstractC6657h.mo28929g());
    }

    /* renamed from: g1 */
    public Object m164615g1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        if (this.f176966n) {
            return m138775N0(abstractC6657h, abstractC34818g);
        }
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        abstractC6657h.mo28941r1(objMo138982y);
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138982y);
        }
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        AbstractC44148u[] abstractC44148uArr = this.f209642D;
        int length = abstractC44148uArr.length;
        int i14 = 0;
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j) {
                break;
            }
            if (i14 == length) {
                if (!this.f176973u) {
                    abstractC34818g.m103961N0(this, enumC6659j, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    abstractC6657h.mo28945u1();
                } while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY);
            } else {
                AbstractC44148u abstractC44148u = abstractC44148uArr[i14];
                i14++;
                if (abstractC44148u == null || !(clsM103962O == null || abstractC44148u.mo138934J(clsM103962O))) {
                    abstractC6657h.mo28945u1();
                } else {
                    try {
                        abstractC44148u.mo138870m(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, abstractC44148u.getName(), abstractC34818g);
                    }
                }
            }
        }
        return objMo138982y;
    }

    @Override // lj3.AbstractC44131d, ij3.AbstractC34822k
    public AbstractC34822k<Object> unwrappingDeserializer(AbstractC1272q abstractC1272q) {
        return this.f209641C.unwrappingDeserializer(abstractC1272q);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: v0 */
    public final Object mo138761v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        C52370v c52370v = this.f176965m;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, this.f176959A);
        AbstractC44148u[] abstractC44148uArr = this.f209642D;
        int length = abstractC44148uArr.length;
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        int i14 = 0;
        Object objM164718a = null;
        while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
            AbstractC44148u abstractC44148u = i14 < length ? abstractC44148uArr[i14] : null;
            if (abstractC44148u == null) {
                abstractC6657h.mo28945u1();
            } else if (clsM103962O != null && !abstractC44148u.mo138934J(clsM103962O)) {
                abstractC6657h.mo28945u1();
            } else if (objM164718a != null) {
                try {
                    abstractC44148u.mo138870m(abstractC6657h, abstractC34818g, objM164718a);
                } catch (Exception e14) {
                    m138788d1(e14, objM164718a, abstractC44148u.getName(), abstractC34818g);
                }
            } else {
                String name = abstractC44148u.getName();
                AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(name);
                if (!c52373yM164720e.m164733i(name) || abstractC44148uM164719d != null) {
                    if (abstractC44148uM164719d == null) {
                        c52373yM164720e.m164729e(abstractC44148u, abstractC44148u.m138940j(abstractC6657h, abstractC34818g));
                    } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, abstractC44148uM164719d.m138940j(abstractC6657h, abstractC34818g))) {
                        try {
                            objM164718a = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                            abstractC6657h.mo28941r1(objM164718a);
                            if (objM164718a.getClass() != this.f176960h.m104054r()) {
                                AbstractC34821j abstractC34821j = this.f176960h;
                                abstractC34818g.mo103769q(abstractC34821j, String.format("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", C1263h.m3860G(abstractC34821j), C1263h.m3919y(objM164718a)));
                            }
                        } catch (Exception e15) {
                            m138788d1(e15, this.f176960h.m104054r(), name, abstractC34818g);
                        }
                    }
                }
            }
            i14++;
        }
        if (objM164718a != null) {
            return objM164718a;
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
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        abstractC6657h.mo28941r1(obj);
        if (!abstractC6657h.mo28928f1()) {
            return m164614f1(abstractC6657h, abstractC34818g);
        }
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, obj);
        }
        AbstractC44148u[] abstractC44148uArr = this.f209642D;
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
                    abstractC34818g.m103961N0(this, enumC6659j, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    abstractC6657h.mo28945u1();
                } while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY);
            } else {
                AbstractC44148u abstractC44148u = abstractC44148uArr[i14];
                if (abstractC44148u != null) {
                    try {
                        abstractC44148u.mo138870m(abstractC6657h, abstractC34818g, obj);
                    } catch (Exception e14) {
                        m138788d1(e14, obj, abstractC44148u.getName(), abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
                i14++;
            }
        }
        return obj;
    }
}
