package lj3;

import ak3.AbstractC1272q;
import ak3.C1268m;
import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import kj3.EnumC40596b;
import mj3.C52344a;
import mj3.C52348c;
import mj3.C52355g;
import mj3.C52367s;
import mj3.C52370v;
import mj3.C52373y;
import pj3.C60353k;

/* compiled from: BuilderBasedDeserializer.java */
/* renamed from: lj3.h */
/* loaded from: classes10.dex */
public class C44135h extends AbstractC44131d {
    private static final long serialVersionUID = 1;

    /* renamed from: C */
    public final C60353k f176995C;

    /* renamed from: D */
    public final AbstractC34821j f176996D;

    /* compiled from: BuilderBasedDeserializer.java */
    /* renamed from: lj3.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f176997a;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f176997a = iArr;
            try {
                iArr[EnumC40596b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f176997a[EnumC40596b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f176997a[EnumC40596b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C44135h(C44132e c44132e, AbstractC34814c abstractC34814c, AbstractC34821j abstractC34821j, C52348c c52348c, Map<String, AbstractC44148u> map, Set<String> set, boolean z14, Set<String> set2, boolean z15) {
        super(c44132e, abstractC34814c, c52348c, map, set, z14, set2, z15);
        this.f176996D = abstractC34821j;
        this.f176995C = c44132e.m138817r();
        if (this.f176959A == null) {
            return;
        }
        throw new IllegalArgumentException("Cannot use Object Id with Builder-based deserialization (type " + abstractC34814c.m103892z() + ")");
    }

    /* renamed from: o1 */
    private final Object m138847o1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumC6659j enumC6659j) throws IOException {
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        while (abstractC6657h.mo28929g() == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                try {
                    objMo138982y = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, objMo138982y);
                } catch (Exception e14) {
                    m138788d1(e14, objMo138982y, strMo4122f, abstractC34818g);
                }
            } else {
                m138784W0(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
            }
            abstractC6657h.mo4128l1();
        }
        return objMo138982y;
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: G0 */
    public AbstractC44131d mo138738G0() {
        return new C52344a(this, this.f176996D, this.f176968p.m164635v(), this.f176995C);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: L0 */
    public Object mo138739L0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        Class<?> clsM103962O;
        if (this.f176966n) {
            return this.f176977y != null ? m138853k1(abstractC6657h, abstractC34818g) : this.f176978z != null ? m138851i1(abstractC6657h, abstractC34818g) : m138775N0(abstractC6657h, abstractC34818g);
        }
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138982y);
        }
        if (this.f176974v && (clsM103962O = abstractC34818g.m103962O()) != null) {
            return m138855m1(abstractC6657h, abstractC34818g, objMo138982y, clsM103962O);
        }
        while (abstractC6657h.mo28929g() == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                try {
                    objMo138982y = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, objMo138982y);
                } catch (Exception e14) {
                    m138788d1(e14, objMo138982y, strMo4122f, abstractC34818g);
                }
            } else {
                m138784W0(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
            }
            abstractC6657h.mo4128l1();
        }
        return objMo138982y;
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: Z0 */
    public AbstractC44131d mo138740Z0(C52348c c52348c) {
        return new C44135h(this, c52348c);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: a1 */
    public AbstractC44131d mo138741a1(Set<String> set, Set<String> set2) {
        return new C44135h(this, set, set2);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: b1 */
    public AbstractC44131d mo138742b1(boolean z14) {
        return new C44135h(this, z14);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: c1 */
    public AbstractC44131d mo138743c1(C52367s c52367s) {
        return new C44135h(this, c52367s);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28930g1()) {
            return this.f176967o ? m138856n1(abstractC34818g, m138847o1(abstractC6657h, abstractC34818g, abstractC6657h.mo4128l1())) : m138856n1(abstractC34818g, mo138739L0(abstractC6657h, abstractC34818g));
        }
        switch (abstractC6657h.mo28931h()) {
            case 2:
            case 5:
                return m138856n1(abstractC34818g, mo138739L0(abstractC6657h, abstractC34818g));
            case 3:
                return mo138753o(abstractC6657h, abstractC34818g);
            case 4:
            case 11:
            default:
                return abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
            case 6:
                return m138856n1(abstractC34818g, m138776O0(abstractC6657h, abstractC34818g));
            case 7:
                return m138856n1(abstractC34818g, m138773K0(abstractC6657h, abstractC34818g));
            case 8:
                return m138856n1(abstractC34818g, m138771I0(abstractC6657h, abstractC34818g));
            case 9:
            case 10:
                return m138856n1(abstractC34818g, m138770H0(abstractC6657h, abstractC34818g));
            case 12:
                return abstractC6657h.mo4107O();
        }
    }

    /* renamed from: f1 */
    public final Object m138848f1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        Class<?> clsM103962O;
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, obj);
        }
        if (this.f176977y != null) {
            if (abstractC6657h.mo28923b1(EnumC6659j.START_OBJECT)) {
                abstractC6657h.mo4128l1();
            }
            C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
            c1280yM104011y.mo4088o1();
            return m138854l1(abstractC6657h, abstractC34818g, obj, c1280yM104011y);
        }
        if (this.f176978z != null) {
            return m138852j1(abstractC6657h, abstractC34818g, obj);
        }
        if (this.f176974v && (clsM103962O = abstractC34818g.m103962O()) != null) {
            return m138855m1(abstractC6657h, abstractC34818g, obj, clsM103962O);
        }
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                try {
                    obj = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, obj);
                } catch (Exception e14) {
                    m138788d1(e14, obj, strMo4122f, abstractC34818g);
                }
            } else {
                m138784W0(abstractC6657h, abstractC34818g, obj, strMo4122f);
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        return obj;
    }

    /* renamed from: g1 */
    public Object m138849g1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        AbstractC34821j abstractC34821j = this.f176996D;
        return abstractC34818g.mo103769q(abstractC34821j, String.format("Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", abstractC34821j));
    }

    /* renamed from: h1 */
    public Object m138850h1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        C52370v c52370v = this.f176965m;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, this.f176959A);
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4088o1();
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4122f);
            if (!c52373yM164720e.m164733i(strMo4122f) || abstractC44148uM164719d != null) {
                if (abstractC44148uM164719d == null) {
                    AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                    if (abstractC44148uM164634t != null) {
                        c52373yM164720e.m164729e(abstractC44148uM164634t, abstractC44148uM164634t.m138940j(abstractC6657h, abstractC34818g));
                    } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                        m138781T0(abstractC6657h, abstractC34818g, handledType(), strMo4122f);
                    } else {
                        c1280yM104011y.mo4102z0(strMo4122f);
                        c1280yM104011y.m4061N1(abstractC6657h);
                        C44147t c44147t = this.f176970r;
                        if (c44147t != null) {
                            c52373yM164720e.m164727c(c44147t, strMo4122f, c44147t.m138921b(abstractC6657h, abstractC34818g));
                        }
                    }
                } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, abstractC44148uM164719d.m138940j(abstractC6657h, abstractC34818g))) {
                    abstractC6657h.mo4128l1();
                    try {
                        Object objM164718a = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                        return objM164718a.getClass() != this.f176960h.m104054r() ? m138782U0(abstractC6657h, abstractC34818g, objM164718a, c1280yM104011y) : m138854l1(abstractC6657h, abstractC34818g, objM164718a, c1280yM104011y);
                    } catch (Exception e14) {
                        m138788d1(e14, this.f176960h.m104054r(), strMo4122f, abstractC34818g);
                    }
                } else {
                    continue;
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        c1280yM104011y.mo4095t0();
        try {
            return this.f176977y.m164649b(abstractC6657h, abstractC34818g, c52370v.m164718a(abstractC34818g, c52373yM164720e), c1280yM104011y);
        } catch (Exception e15) {
            return m138789e1(e15, abstractC34818g);
        }
    }

    /* renamed from: i1 */
    public Object m138851i1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return this.f176965m != null ? m138849g1(abstractC6657h, abstractC34818g) : m138852j1(abstractC6657h, abstractC34818g, this.f176962j.mo138982y(abstractC34818g));
    }

    /* renamed from: j1 */
    public Object m138852j1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        C52355g c52355gM164680i = this.f176978z.m164680i();
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                if (enumC6659jMo4128l1.m28961m()) {
                    c52355gM164680i.m164679h(abstractC6657h, abstractC34818g, strMo4122f, obj);
                }
                if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                    try {
                        obj = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, obj);
                    } catch (Exception e14) {
                        m138788d1(e14, obj, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
            } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                m138781T0(abstractC6657h, abstractC34818g, obj, strMo4122f);
            } else if (!c52355gM164680i.m164678g(abstractC6657h, abstractC34818g, strMo4122f, obj)) {
                C44147t c44147t = this.f176970r;
                if (c44147t != null) {
                    try {
                        c44147t.m138922c(abstractC6657h, abstractC34818g, obj, strMo4122f);
                    } catch (Exception e15) {
                        m138788d1(e15, obj, strMo4122f, abstractC34818g);
                    }
                } else {
                    mo138792q0(abstractC6657h, abstractC34818g, obj, strMo4122f);
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        return c52355gM164680i.m164676e(abstractC6657h, abstractC34818g, obj);
    }

    /* renamed from: k1 */
    public Object m138853k1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        AbstractC34822k<Object> abstractC34822k = this.f176963k;
        if (abstractC34822k != null) {
            return this.f176962j.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g));
        }
        if (this.f176965m != null) {
            return m138850h1(abstractC6657h, abstractC34818g);
        }
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4088o1();
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138982y);
        }
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        while (abstractC6657h.mo28929g() == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                    try {
                        objMo138982y = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
            } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                m138781T0(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
            } else {
                c1280yM104011y.mo4102z0(strMo4122f);
                c1280yM104011y.m4061N1(abstractC6657h);
                C44147t c44147t = this.f176970r;
                if (c44147t != null) {
                    try {
                        c44147t.m138922c(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
                    } catch (Exception e15) {
                        m138788d1(e15, objMo138982y, strMo4122f, abstractC34818g);
                    }
                }
            }
            abstractC6657h.mo4128l1();
        }
        c1280yM104011y.mo4095t0();
        return this.f176977y.m164649b(abstractC6657h, abstractC34818g, objMo138982y, c1280yM104011y);
    }

    /* renamed from: l1 */
    public Object m138854l1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, C1280y c1280y) throws IOException {
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            abstractC6657h.mo4128l1();
            if (abstractC44148uM164634t != null) {
                if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                    try {
                        obj = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, obj);
                    } catch (Exception e14) {
                        m138788d1(e14, obj, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
            } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                m138781T0(abstractC6657h, abstractC34818g, obj, strMo4122f);
            } else {
                c1280y.mo4102z0(strMo4122f);
                c1280y.m4061N1(abstractC6657h);
                C44147t c44147t = this.f176970r;
                if (c44147t != null) {
                    c44147t.m138922c(abstractC6657h, abstractC34818g, obj, strMo4122f);
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        c1280y.mo4095t0();
        return this.f176977y.m164649b(abstractC6657h, abstractC34818g, obj, c1280y);
    }

    /* renamed from: m1 */
    public final Object m138855m1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, Class<?> cls) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t == null) {
                m138784W0(abstractC6657h, abstractC34818g, obj, strMo4122f);
            } else if (abstractC44148uM164634t.mo138934J(cls)) {
                try {
                    obj = abstractC44148uM164634t.mo138871n(abstractC6657h, abstractC34818g, obj);
                } catch (Exception e14) {
                    m138788d1(e14, obj, strMo4122f, abstractC34818g);
                }
            } else {
                abstractC6657h.mo28945u1();
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        return obj;
    }

    /* renamed from: n1 */
    public Object m138856n1(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        C60353k c60353k = this.f176995C;
        if (c60353k == null) {
            return obj;
        }
        try {
            return c60353k.mo188378n().invoke(obj, null);
        } catch (Exception e14) {
            return this.m138789e1(e14, abstractC34818g);
        }
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: o */
    public Object mo138753o(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        AbstractC6657h abstractC6657h2;
        AbstractC34818g abstractC34818g2;
        AbstractC34822k<Object> abstractC34822k = this.f176964l;
        if (abstractC34822k != null || (abstractC34822k = this.f176963k) != null) {
            Object objMo138981x = this.f176962j.mo138981x(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g));
            if (this.f176969q != null) {
                m138785X0(abstractC34818g, objMo138981x);
            }
            return m138856n1(abstractC34818g, objMo138981x);
        }
        EnumC40596b enumC40596bM172176t = m172176t(abstractC34818g);
        boolean zM104002t0 = abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM104002t0 || enumC40596bM172176t != EnumC40596b.Fail) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j) {
                int i14 = a.f176997a[enumC40596bM172176t.ordinal()];
                return i14 != 1 ? (i14 == 2 || i14 == 3) ? getNullValue(abstractC34818g) : abstractC34818g.m103989h0(m172168o0(abstractC34818g), EnumC6659j.START_ARRAY, abstractC6657h, null, new Object[0]) : getEmptyValue(abstractC34818g);
            }
            abstractC6657h2 = abstractC6657h;
            abstractC34818g2 = abstractC34818g;
            if (zM104002t0) {
                Object objDeserialize = deserialize(abstractC6657h2, abstractC34818g2);
                if (abstractC6657h2.mo4128l1() != enumC6659j) {
                    m172170p0(abstractC6657h2, abstractC34818g2);
                }
                return objDeserialize;
            }
        } else {
            abstractC6657h2 = abstractC6657h;
            abstractC34818g2 = abstractC34818g;
        }
        return abstractC34818g2.m103988g0(m172168o0(abstractC34818g2), abstractC6657h2);
    }

    @Override // lj3.AbstractC44131d, ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.FALSE;
    }

    @Override // lj3.AbstractC44131d, ij3.AbstractC34822k
    public AbstractC34822k<Object> unwrappingDeserializer(AbstractC1272q abstractC1272q) {
        return new C44135h(this, abstractC1272q);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: v0 */
    public Object mo138761v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objM138789e1;
        C52370v c52370v = this.f176965m;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, this.f176959A);
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        C1280y c1280yM104011y = null;
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4122f);
            if (!c52373yM164720e.m164733i(strMo4122f) || abstractC44148uM164719d != null) {
                if (abstractC44148uM164719d == null) {
                    AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                    if (abstractC44148uM164634t != null) {
                        c52373yM164720e.m164729e(abstractC44148uM164634t, abstractC44148uM164634t.m138940j(abstractC6657h, abstractC34818g));
                    } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                        m138781T0(abstractC6657h, abstractC34818g, handledType(), strMo4122f);
                    } else {
                        C44147t c44147t = this.f176970r;
                        if (c44147t != null) {
                            c52373yM164720e.m164727c(c44147t, strMo4122f, c44147t.m138921b(abstractC6657h, abstractC34818g));
                        } else {
                            if (c1280yM104011y == null) {
                                c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
                            }
                            c1280yM104011y.mo4102z0(strMo4122f);
                            c1280yM104011y.m4061N1(abstractC6657h);
                        }
                    }
                } else if (clsM103962O != null && !abstractC44148uM164719d.mo138934J(clsM103962O)) {
                    abstractC6657h.mo28945u1();
                } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, abstractC44148uM164719d.m138940j(abstractC6657h, abstractC34818g))) {
                    abstractC6657h.mo4128l1();
                    try {
                        Object objM164718a = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                        if (objM164718a.getClass() != this.f176960h.m104054r()) {
                            return m138782U0(abstractC6657h, abstractC34818g, objM164718a, c1280yM104011y);
                        }
                        if (c1280yM104011y != null) {
                            objM164718a = m138783V0(abstractC34818g, objM164718a, c1280yM104011y);
                        }
                        return m138848f1(abstractC6657h, abstractC34818g, objM164718a);
                    } catch (Exception e14) {
                        m138788d1(e14, this.f176960h.m104054r(), strMo4122f, abstractC34818g);
                    }
                } else {
                    continue;
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        try {
            objM138789e1 = c52370v.m164718a(abstractC34818g, c52373yM164720e);
        } catch (Exception e15) {
            objM138789e1 = m138789e1(e15, abstractC34818g);
        }
        return c1280yM104011y != null ? objM138789e1.getClass() != this.f176960h.m104054r() ? m138782U0(null, abstractC34818g, objM138789e1, c1280yM104011y) : m138783V0(abstractC34818g, objM138789e1, c1280yM104011y) : objM138789e1;
    }

    public C44135h(C44135h c44135h, boolean z14) {
        super(c44135h, z14);
        this.f176995C = c44135h.f176995C;
        this.f176996D = c44135h.f176996D;
    }

    public C44135h(C44135h c44135h, AbstractC1272q abstractC1272q) {
        super(c44135h, abstractC1272q);
        this.f176995C = c44135h.f176995C;
        this.f176996D = c44135h.f176996D;
    }

    public C44135h(C44135h c44135h, C52367s c52367s) {
        super(c44135h, c52367s);
        this.f176995C = c44135h.f176995C;
        this.f176996D = c44135h.f176996D;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        AbstractC34821j abstractC34821j = this.f176996D;
        Class<?> clsHandledType = handledType();
        Class<?> cls = obj.getClass();
        if (clsHandledType.isAssignableFrom(cls)) {
            return abstractC34818g.mo103769q(abstractC34821j, String.format("Deserialization of %s by passing existing Builder (%s) instance not supported", abstractC34821j, clsHandledType.getName()));
        }
        return abstractC34818g.mo103769q(abstractC34821j, String.format("Deserialization of %s by passing existing instance (of %s) not supported", abstractC34821j, cls.getName()));
    }

    public C44135h(C44135h c44135h, Set<String> set, Set<String> set2) {
        super(c44135h, set, set2);
        this.f176995C = c44135h.f176995C;
        this.f176996D = c44135h.f176996D;
    }

    public C44135h(C44135h c44135h, C52348c c52348c) {
        super(c44135h, c52348c);
        this.f176995C = c44135h.f176995C;
        this.f176996D = c44135h.f176996D;
    }
}
