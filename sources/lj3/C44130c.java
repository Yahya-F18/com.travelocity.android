package lj3;

import ak3.AbstractC1272q;
import ak3.C1268m;
import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kj3.EnumC40596b;
import mj3.C52346b;
import mj3.C52348c;
import mj3.C52355g;
import mj3.C52367s;
import mj3.C52370v;
import mj3.C52373y;
import mj3.C52374z;

/* compiled from: BeanDeserializer.java */
/* renamed from: lj3.c */
/* loaded from: classes10.dex */
public class C44130c extends AbstractC44131d implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: C */
    public transient Exception f176951C;

    /* renamed from: D */
    public volatile transient AbstractC1272q f176952D;

    /* compiled from: BeanDeserializer.java */
    /* renamed from: lj3.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f176953a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f176954b;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f176954b = iArr;
            try {
                iArr[EnumC40596b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f176954b[EnumC40596b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f176954b[EnumC40596b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[EnumC6659j.values().length];
            f176953a = iArr2;
            try {
                iArr2[EnumC6659j.VALUE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f176953a[EnumC6659j.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f176953a[EnumC6659j.VALUE_NUMBER_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f176953a[EnumC6659j.VALUE_EMBEDDED_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f176953a[EnumC6659j.VALUE_TRUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f176953a[EnumC6659j.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f176953a[EnumC6659j.VALUE_NULL.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f176953a[EnumC6659j.START_ARRAY.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f176953a[EnumC6659j.FIELD_NAME.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f176953a[EnumC6659j.END_OBJECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* compiled from: BeanDeserializer.java */
    /* renamed from: lj3.c$b */
    public static class b extends C52374z.a {

        /* renamed from: c */
        public final AbstractC34818g f176955c;

        /* renamed from: d */
        public final AbstractC44148u f176956d;

        /* renamed from: e */
        public Object f176957e;

        public b(AbstractC34818g abstractC34818g, UnresolvedForwardReference unresolvedForwardReference, AbstractC34821j abstractC34821j, C52373y c52373y, AbstractC44148u abstractC44148u) {
            super(unresolvedForwardReference, abstractC34821j);
            this.f176955c = abstractC34818g;
            this.f176956d = abstractC44148u;
        }

        @Override // mj3.C52374z.a
        /* renamed from: c */
        public void mo138762c(Object obj, Object obj2) throws IOException {
            if (this.f176957e == null) {
                AbstractC34818g abstractC34818g = this.f176955c;
                AbstractC44148u abstractC44148u = this.f176956d;
                abstractC34818g.m103943E0(abstractC44148u, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", abstractC44148u.getName(), this.f176956d.mo138942r().getName());
            }
            this.f176956d.mo138862E(this.f176957e, obj2);
        }

        /* renamed from: e */
        public void m138763e(Object obj) {
            this.f176957e = obj;
        }
    }

    public C44130c(C44132e c44132e, AbstractC34814c abstractC34814c, C52348c c52348c, Map<String, AbstractC44148u> map, HashSet<String> hashSet, boolean z14, Set<String> set, boolean z15) {
        super(c44132e, abstractC34814c, c52348c, map, hashSet, z14, set, z15);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: G0 */
    public AbstractC44131d mo138738G0() {
        return new C52346b(this, this.f176968p.m164635v());
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: L0 */
    public Object mo138739L0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        Class<?> clsM103962O;
        Object objMo4127l0;
        C52367s c52367s = this.f176959A;
        if (c52367s != null && c52367s.m164714e() && abstractC6657h.mo28924c1(5) && this.f176959A.m164713d(abstractC6657h.mo4122f(), abstractC6657h)) {
            return m138774M0(abstractC6657h, abstractC34818g);
        }
        if (this.f176966n) {
            return this.f176977y != null ? m138754o1(abstractC6657h, abstractC34818g) : this.f176978z != null ? m138751m1(abstractC6657h, abstractC34818g) : m138775N0(abstractC6657h, abstractC34818g);
        }
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        abstractC6657h.mo28941r1(objMo138982y);
        if (abstractC6657h.mo4118c() && (objMo4127l0 = abstractC6657h.mo4127l0()) != null) {
            m138764A0(abstractC6657h, abstractC34818g, objMo138982y, objMo4127l0);
        }
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138982y);
        }
        if (this.f176974v && (clsM103962O = abstractC34818g.m103962O()) != null) {
            return m138756q1(abstractC6657h, abstractC34818g, objMo138982y, clsM103962O);
        }
        if (abstractC6657h.mo28924c1(5)) {
            String strMo4122f = abstractC6657h.mo4122f();
            do {
                abstractC6657h.mo4128l1();
                AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                if (abstractC44148uM164634t != null) {
                    try {
                        abstractC44148uM164634t.mo138870m(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, strMo4122f, abstractC34818g);
                    }
                } else {
                    m138784W0(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
                }
                strMo4122f = abstractC6657h.mo4125i1();
            } while (strMo4122f != null);
        }
        return objMo138982y;
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: Z0 */
    public AbstractC44131d mo138740Z0(C52348c c52348c) {
        return new C44130c(this, c52348c);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: b1 */
    public AbstractC44131d mo138742b1(boolean z14) {
        return new C44130c(this, z14);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (!abstractC6657h.mo28930g1()) {
            return m138745g1(abstractC6657h, abstractC34818g, abstractC6657h.mo28929g());
        }
        if (this.f176967o) {
            return m138758s1(abstractC6657h, abstractC34818g, abstractC6657h.mo4128l1());
        }
        abstractC6657h.mo4128l1();
        return this.f176959A != null ? m138777P0(abstractC6657h, abstractC34818g) : mo138739L0(abstractC6657h, abstractC34818g);
    }

    /* renamed from: f1 */
    public Exception m138744f1() {
        if (this.f176951C == null) {
            this.f176951C = new NullPointerException("JSON Creator returned null");
        }
        return this.f176951C;
    }

    /* renamed from: g1 */
    public final Object m138745g1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumC6659j enumC6659j) throws IOException {
        if (enumC6659j != null) {
            switch (a.f176953a[enumC6659j.ordinal()]) {
                case 1:
                    return m138776O0(abstractC6657h, abstractC34818g);
                case 2:
                    return m138773K0(abstractC6657h, abstractC34818g);
                case 3:
                    return m138771I0(abstractC6657h, abstractC34818g);
                case 4:
                    return m138772J0(abstractC6657h, abstractC34818g);
                case 5:
                case 6:
                    return m138770H0(abstractC6657h, abstractC34818g);
                case 7:
                    return m138748j1(abstractC6657h, abstractC34818g);
                case 8:
                    return mo138753o(abstractC6657h, abstractC34818g);
                case 9:
                case 10:
                    return this.f176967o ? m138758s1(abstractC6657h, abstractC34818g, enumC6659j) : this.f176959A != null ? m138777P0(abstractC6657h, abstractC34818g) : mo138739L0(abstractC6657h, abstractC34818g);
            }
        }
        return abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
    }

    /* renamed from: h1 */
    public final Object m138746h1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u) throws IOException {
        try {
            return abstractC44148u.m138940j(abstractC6657h, abstractC34818g);
        } catch (Exception e14) {
            this.m138788d1(e14, this.f176960h.m104054r(), abstractC44148u.getName(), abstractC34818g);
            return null;
        }
    }

    /* renamed from: i1 */
    public Object m138747i1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, C52355g c52355g) throws IOException {
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                if (enumC6659jMo4128l1.m28961m()) {
                    c52355g.m164679h(abstractC6657h, abstractC34818g, strMo4122f, obj);
                }
                if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                    try {
                        abstractC44148uM164634t.mo138870m(abstractC6657h, abstractC34818g, obj);
                    } catch (Exception e14) {
                        m138788d1(e14, obj, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
            } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                m138781T0(abstractC6657h, abstractC34818g, obj, strMo4122f);
            } else if (!c52355g.m164678g(abstractC6657h, abstractC34818g, strMo4122f, obj)) {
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
        return c52355g.m164676e(abstractC6657h, abstractC34818g, obj);
    }

    /* renamed from: j1 */
    public Object m138748j1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (!abstractC6657h.mo28940q1()) {
            return abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
        }
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4095t0();
        AbstractC6657h abstractC6657hM4056K1 = c1280yM104011y.m4056K1(abstractC6657h);
        abstractC6657hM4056K1.mo4128l1();
        Object objM138758s1 = this.f176967o ? m138758s1(abstractC6657hM4056K1, abstractC34818g, EnumC6659j.END_OBJECT) : mo138739L0(abstractC6657hM4056K1, abstractC34818g);
        abstractC6657hM4056K1.close();
        return objM138758s1;
    }

    /* renamed from: k1 */
    public Object m138749k1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        C52355g c52355gM164680i = this.f176978z.m164680i();
        C52370v c52370v = this.f176965m;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, this.f176959A);
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4122f);
            if (!c52373yM164720e.m164733i(strMo4122f) || abstractC44148uM164719d != null) {
                if (abstractC44148uM164719d == null) {
                    AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                    if (abstractC44148uM164634t != null) {
                        if (enumC6659jMo4128l1.m28961m()) {
                            c52355gM164680i.m164679h(abstractC6657h, abstractC34818g, strMo4122f, null);
                        }
                        if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                            c52373yM164720e.m164729e(abstractC44148uM164634t, abstractC44148uM164634t.m138940j(abstractC6657h, abstractC34818g));
                        } else {
                            abstractC6657h.mo28945u1();
                        }
                    } else if (!c52355gM164680i.m164678g(abstractC6657h, abstractC34818g, strMo4122f, null)) {
                        if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                            m138781T0(abstractC6657h, abstractC34818g, handledType(), strMo4122f);
                        } else {
                            C44147t c44147t = this.f176970r;
                            if (c44147t != null) {
                                c52373yM164720e.m164727c(c44147t, strMo4122f, c44147t.m138921b(abstractC6657h, abstractC34818g));
                            } else {
                                mo138792q0(abstractC6657h, abstractC34818g, this.f219015d, strMo4122f);
                            }
                        }
                    }
                } else if (!c52355gM164680i.m164678g(abstractC6657h, abstractC34818g, strMo4122f, null) && c52373yM164720e.m164726b(abstractC44148uM164719d, m138746h1(abstractC6657h, abstractC34818g, abstractC44148uM164719d))) {
                    abstractC6657h.mo4128l1();
                    try {
                        Object objM164718a = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                        if (objM164718a.getClass() == this.f176960h.m104054r()) {
                            return m138747i1(abstractC6657h, abstractC34818g, objM164718a, c52355gM164680i);
                        }
                        AbstractC34821j abstractC34821j = this.f176960h;
                        return abstractC34818g.mo103769q(abstractC34821j, String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", abstractC34821j, objM164718a.getClass()));
                    } catch (Exception e14) {
                        m138788d1(e14, this.f176960h.m104054r(), strMo4122f, abstractC34818g);
                    }
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        try {
            return c52355gM164680i.m164677f(abstractC6657h, abstractC34818g, c52373yM164720e, c52370v);
        } catch (Exception e15) {
            return this.m138789e1(e15, abstractC34818g);
        }
    }

    /* renamed from: l1 */
    public Object m138750l1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objM138789e1;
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
                        c52373yM164720e.m164729e(abstractC44148uM164634t, m138746h1(abstractC6657h, abstractC34818g, abstractC44148uM164634t));
                    } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                        m138781T0(abstractC6657h, abstractC34818g, handledType(), strMo4122f);
                    } else if (this.f176970r == null) {
                        c1280yM104011y.mo4102z0(strMo4122f);
                        c1280yM104011y.m4061N1(abstractC6657h);
                    } else {
                        C1280y c1280yM104007w = abstractC34818g.m104007w(abstractC6657h);
                        c1280yM104011y.mo4102z0(strMo4122f);
                        c1280yM104011y.m4052I1(c1280yM104007w);
                        try {
                            C44147t c44147t = this.f176970r;
                            c52373yM164720e.m164727c(c44147t, strMo4122f, c44147t.m138921b(c1280yM104007w.m4059M1(), abstractC34818g));
                        } catch (Exception e14) {
                            m138788d1(e14, this.f176960h.m104054r(), strMo4122f, abstractC34818g);
                        }
                    }
                } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, m138746h1(abstractC6657h, abstractC34818g, abstractC44148uM164719d))) {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    try {
                        objM138789e1 = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                    } catch (Exception e15) {
                        objM138789e1 = m138789e1(e15, abstractC34818g);
                    }
                    abstractC6657h.mo28941r1(objM138789e1);
                    while (enumC6659jMo4128l1 == EnumC6659j.FIELD_NAME) {
                        c1280yM104011y.m4061N1(abstractC6657h);
                        enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    }
                    EnumC6659j enumC6659j = EnumC6659j.END_OBJECT;
                    if (enumC6659jMo4128l1 != enumC6659j) {
                        abstractC34818g.m103961N0(this, enumC6659j, "Attempted to unwrap '%s' value", handledType().getName());
                    }
                    c1280yM104011y.mo4095t0();
                    if (objM138789e1.getClass() == this.f176960h.m104054r()) {
                        return this.f176977y.m164649b(abstractC6657h, abstractC34818g, objM138789e1, c1280yM104011y);
                    }
                    abstractC34818g.m103943E0(abstractC44148uM164719d, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                    return null;
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        try {
            return this.f176977y.m164649b(abstractC6657h, abstractC34818g, c52370v.m164718a(abstractC34818g, c52373yM164720e), c1280yM104011y);
        } catch (Exception e16) {
            m138789e1(e16, abstractC34818g);
            return null;
        }
    }

    /* renamed from: m1 */
    public Object m138751m1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (this.f176965m != null) {
            return m138749k1(abstractC6657h, abstractC34818g);
        }
        AbstractC34822k<Object> abstractC34822k = this.f176963k;
        return abstractC34822k != null ? this.f176962j.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g)) : m138752n1(abstractC6657h, abstractC34818g, this.f176962j.mo138982y(abstractC34818g));
    }

    /* renamed from: n1 */
    public Object m138752n1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return m138747i1(abstractC6657h, abstractC34818g, obj, this.f176978z.m164680i());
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
            return objMo138981x;
        }
        EnumC40596b enumC40596bM172176t = m172176t(abstractC34818g);
        boolean zM104002t0 = abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM104002t0 || enumC40596bM172176t != EnumC40596b.Fail) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j) {
                int i14 = a.f176954b[enumC40596bM172176t.ordinal()];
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

    /* renamed from: o1 */
    public Object m138754o1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        AbstractC34822k<Object> abstractC34822k = this.f176963k;
        if (abstractC34822k != null) {
            return this.f176962j.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g));
        }
        if (this.f176965m != null) {
            return m138750l1(abstractC6657h, abstractC34818g);
        }
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4088o1();
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        abstractC6657h.mo28941r1(objMo138982y);
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objMo138982y);
        }
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        String strMo4122f = abstractC6657h.mo28924c1(5) ? abstractC6657h.mo4122f() : null;
        while (strMo4122f != null) {
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            if (abstractC44148uM164634t != null) {
                if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                    try {
                        abstractC44148uM164634t.mo138870m(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
            } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                m138781T0(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
            } else if (this.f176970r == null) {
                c1280yM104011y.mo4102z0(strMo4122f);
                c1280yM104011y.m4061N1(abstractC6657h);
            } else {
                C1280y c1280yM104007w = abstractC34818g.m104007w(abstractC6657h);
                c1280yM104011y.mo4102z0(strMo4122f);
                c1280yM104011y.m4052I1(c1280yM104007w);
                try {
                    this.f176970r.m138922c(c1280yM104007w.m4059M1(), abstractC34818g, objMo138982y, strMo4122f);
                } catch (Exception e15) {
                    m138788d1(e15, objMo138982y, strMo4122f, abstractC34818g);
                }
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
        c1280yM104011y.mo4095t0();
        this.f176977y.m164649b(abstractC6657h, abstractC34818g, objMo138982y, c1280yM104011y);
        return objMo138982y;
    }

    /* renamed from: p1 */
    public Object m138755p1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4088o1();
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
            abstractC6657h.mo4128l1();
            if (abstractC44148uM164634t != null) {
                if (clsM103962O == null || abstractC44148uM164634t.mo138934J(clsM103962O)) {
                    try {
                        abstractC44148uM164634t.mo138870m(abstractC6657h, abstractC34818g, obj);
                    } catch (Exception e14) {
                        m138788d1(e14, obj, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
            } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                m138781T0(abstractC6657h, abstractC34818g, obj, strMo4122f);
            } else if (this.f176970r == null) {
                c1280yM104011y.mo4102z0(strMo4122f);
                c1280yM104011y.m4061N1(abstractC6657h);
            } else {
                C1280y c1280yM104007w = abstractC34818g.m104007w(abstractC6657h);
                c1280yM104011y.mo4102z0(strMo4122f);
                c1280yM104011y.m4052I1(c1280yM104007w);
                try {
                    this.f176970r.m138922c(c1280yM104007w.m4059M1(), abstractC34818g, obj, strMo4122f);
                } catch (Exception e15) {
                    m138788d1(e15, obj, strMo4122f, abstractC34818g);
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        c1280yM104011y.mo4095t0();
        this.f176977y.m164649b(abstractC6657h, abstractC34818g, obj, c1280yM104011y);
        return obj;
    }

    /* renamed from: q1 */
    public final Object m138756q1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, Class<?> cls) throws IOException {
        if (abstractC6657h.mo28924c1(5)) {
            String strMo4122f = abstractC6657h.mo4122f();
            do {
                abstractC6657h.mo4128l1();
                AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                if (abstractC44148uM164634t == null) {
                    m138784W0(abstractC6657h, abstractC34818g, obj, strMo4122f);
                } else if (abstractC44148uM164634t.mo138934J(cls)) {
                    try {
                        abstractC44148uM164634t.mo138870m(abstractC6657h, abstractC34818g, obj);
                    } catch (Exception e14) {
                        m138788d1(e14, obj, strMo4122f, abstractC34818g);
                    }
                } else {
                    abstractC6657h.mo28945u1();
                }
                strMo4122f = abstractC6657h.mo4125i1();
            } while (strMo4122f != null);
        }
        return obj;
    }

    /* renamed from: r1 */
    public final b m138757r1(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u, C52373y c52373y, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        b bVar = new b(abstractC34818g, unresolvedForwardReference, abstractC44148u.getType(), c52373y, abstractC44148u);
        unresolvedForwardReference.m49489v().m164734a(bVar);
        return bVar;
    }

    /* renamed from: s1 */
    public final Object m138758s1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumC6659j enumC6659j) throws IOException {
        Object objMo138982y = this.f176962j.mo138982y(abstractC34818g);
        abstractC6657h.mo28941r1(objMo138982y);
        if (abstractC6657h.mo28924c1(5)) {
            String strMo4122f = abstractC6657h.mo4122f();
            do {
                abstractC6657h.mo4128l1();
                AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                if (abstractC44148uM164634t != null) {
                    try {
                        abstractC44148uM164634t.mo138870m(abstractC6657h, abstractC34818g, objMo138982y);
                    } catch (Exception e14) {
                        m138788d1(e14, objMo138982y, strMo4122f, abstractC34818g);
                    }
                } else {
                    m138784W0(abstractC6657h, abstractC34818g, objMo138982y, strMo4122f);
                }
                strMo4122f = abstractC6657h.mo4125i1();
            } while (strMo4122f != null);
        }
        return objMo138982y;
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C44130c mo138741a1(Set<String> set, Set<String> set2) {
        return new C44130c(this, set, set2);
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: u1, reason: merged with bridge method [inline-methods] */
    public C44130c mo138743c1(C52367s c52367s) {
        return new C44130c(this, c52367s);
    }

    @Override // lj3.AbstractC44131d, ij3.AbstractC34822k
    public AbstractC34822k<Object> unwrappingDeserializer(AbstractC1272q abstractC1272q) {
        if (getClass() != C44130c.class || this.f176952D == abstractC1272q) {
            return this;
        }
        this.f176952D = abstractC1272q;
        try {
            return new C44130c(this, abstractC1272q);
        } finally {
            this.f176952D = null;
        }
    }

    @Override // lj3.AbstractC44131d
    /* renamed from: v0 */
    public Object mo138761v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        Object objM164718a;
        Object objM138789e1;
        C52370v c52370v = this.f176965m;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, this.f176959A);
        Class<?> clsM103962O = this.f176974v ? abstractC34818g.m103962O() : null;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        ArrayList arrayList = null;
        C1280y c1280yM104011y = null;
        while (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4122f);
            if (!c52373yM164720e.m164733i(strMo4122f) || abstractC44148uM164719d != null) {
                if (abstractC44148uM164719d == null) {
                    AbstractC44148u abstractC44148uM164634t = this.f176968p.m164634t(strMo4122f);
                    if (abstractC44148uM164634t != null) {
                        try {
                            c52373yM164720e.m164729e(abstractC44148uM164634t, m138746h1(abstractC6657h, abstractC34818g, abstractC44148uM164634t));
                        } catch (UnresolvedForwardReference e14) {
                            b bVarM138757r1 = m138757r1(abstractC34818g, abstractC44148uM164634t, c52373yM164720e, e14);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(bVarM138757r1);
                        }
                    } else if (C1268m.m3962c(strMo4122f, this.f176971s, this.f176972t)) {
                        m138781T0(abstractC6657h, abstractC34818g, handledType(), strMo4122f);
                    } else {
                        C44147t c44147t = this.f176970r;
                        if (c44147t != null) {
                            try {
                                c52373yM164720e.m164727c(c44147t, strMo4122f, c44147t.m138921b(abstractC6657h, abstractC34818g));
                            } catch (Exception e15) {
                                m138788d1(e15, this.f176960h.m104054r(), strMo4122f, abstractC34818g);
                            }
                        } else if (this.f176973u) {
                            abstractC6657h.mo28945u1();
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
                } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, m138746h1(abstractC6657h, abstractC34818g, abstractC44148uM164719d))) {
                    abstractC6657h.mo4128l1();
                    try {
                        objM138789e1 = c52370v.m164718a(abstractC34818g, c52373yM164720e);
                    } catch (Exception e16) {
                        objM138789e1 = m138789e1(e16, abstractC34818g);
                    }
                    if (objM138789e1 == null) {
                        return abstractC34818g.m103983b0(handledType(), null, m138744f1());
                    }
                    abstractC6657h.mo28941r1(objM138789e1);
                    if (objM138789e1.getClass() != this.f176960h.m104054r()) {
                        return m138782U0(abstractC6657h, abstractC34818g, objM138789e1, c1280yM104011y);
                    }
                    if (c1280yM104011y != null) {
                        objM138789e1 = m138783V0(abstractC34818g, objM138789e1, c1280yM104011y);
                    }
                    return deserialize(abstractC6657h, abstractC34818g, objM138789e1);
                }
            }
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        try {
            objM164718a = c52370v.m164718a(abstractC34818g, c52373yM164720e);
        } catch (Exception e17) {
            m138789e1(e17, abstractC34818g);
            objM164718a = null;
        }
        if (this.f176969q != null) {
            m138785X0(abstractC34818g, objM164718a);
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).m138763e(objM164718a);
            }
        }
        return c1280yM104011y != null ? objM164718a.getClass() != this.f176960h.m104054r() ? m138782U0(null, abstractC34818g, objM164718a, c1280yM104011y) : m138783V0(abstractC34818g, objM164718a, c1280yM104011y) : objM164718a;
    }

    public C44130c(AbstractC44131d abstractC44131d) {
        super(abstractC44131d, abstractC44131d.f176973u);
    }

    public C44130c(AbstractC44131d abstractC44131d, boolean z14) {
        super(abstractC44131d, z14);
    }

    public C44130c(AbstractC44131d abstractC44131d, AbstractC1272q abstractC1272q) {
        super(abstractC44131d, abstractC1272q);
    }

    public C44130c(AbstractC44131d abstractC44131d, C52367s c52367s) {
        super(abstractC44131d, c52367s);
    }

    public C44130c(AbstractC44131d abstractC44131d, Set<String> set, Set<String> set2) {
        super(abstractC44131d, set, set2);
    }

    public C44130c(AbstractC44131d abstractC44131d, C52348c c52348c) {
        super(abstractC44131d, c52348c);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ij3.AbstractC34822k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deserialize(bj3.AbstractC6657h r3, ij3.AbstractC34818g r4, java.lang.Object r5) throws java.lang.UnsupportedOperationException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            r2 = this;
            r3.mo28941r1(r5)
            mj3.e0[] r0 = r2.f176969q
            if (r0 == 0) goto La
            r2.m138785X0(r4, r5)
        La:
            mj3.d0 r0 = r2.f176977y
            if (r0 == 0) goto L13
            java.lang.Object r2 = r2.m138755p1(r3, r4, r5)
            return r2
        L13:
            mj3.g r0 = r2.f176978z
            if (r0 == 0) goto L1c
            java.lang.Object r2 = r2.m138752n1(r3, r4, r5)
            return r2
        L1c:
            boolean r0 = r3.mo28930g1()
            if (r0 == 0) goto L29
            java.lang.String r0 = r3.mo4125i1()
            if (r0 != 0) goto L34
            goto L60
        L29:
            r0 = 5
            boolean r0 = r3.mo28924c1(r0)
            if (r0 == 0) goto L60
            java.lang.String r0 = r3.mo4122f()
        L34:
            boolean r1 = r2.f176974v
            if (r1 == 0) goto L43
            java.lang.Class r1 = r4.m103962O()
            if (r1 == 0) goto L43
            java.lang.Object r2 = r2.m138756q1(r3, r4, r5, r1)
            return r2
        L43:
            r3.mo4128l1()
            mj3.c r1 = r2.f176968p
            lj3.u r1 = r1.m164634t(r0)
            if (r1 == 0) goto L57
            r1.mo138870m(r3, r4, r5)     // Catch: java.lang.Exception -> L52
            goto L5a
        L52:
            r1 = move-exception
            r2.m138788d1(r1, r5, r0, r4)
            goto L5a
        L57:
            r2.m138784W0(r3, r4, r5, r0)
        L5a:
            java.lang.String r0 = r3.mo4125i1()
            if (r0 != 0) goto L43
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: lj3.C44130c.deserialize(bj3.h, ij3.g, java.lang.Object):java.lang.Object");
    }
}
