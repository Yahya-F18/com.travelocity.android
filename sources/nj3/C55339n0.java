package nj3;

import ak3.C1263h;
import ak3.C1274s;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jj3.InterfaceC37005a;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44146s;
import sj3.AbstractC68909e;
import zj3.C87928o;
import zj3.EnumC87919f;

/* compiled from: UntypedObjectDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.n0 */
/* loaded from: classes10.dex */
public class C55339n0 extends AbstractC55315b0<Object> implements InterfaceC44146s, InterfaceC44136i {

    /* renamed from: o */
    public static final Object[] f219109o = new Object[0];
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public AbstractC34822k<Object> f219110h;

    /* renamed from: i */
    public AbstractC34822k<Object> f219111i;

    /* renamed from: j */
    public AbstractC34822k<Object> f219112j;

    /* renamed from: k */
    public AbstractC34822k<Object> f219113k;

    /* renamed from: l */
    public AbstractC34821j f219114l;

    /* renamed from: m */
    public AbstractC34821j f219115m;

    /* renamed from: n */
    public final boolean f219116n;

    /* compiled from: UntypedObjectDeserializer.java */
    @InterfaceC37005a
    /* renamed from: nj3.n0$a */
    public static class a extends AbstractC55315b0<Object> {

        /* renamed from: i */
        public static final a f219117i = new a();
        private static final long serialVersionUID = 1;

        /* renamed from: h */
        public final boolean f219118h;

        public a() {
            this(false);
        }

        /* renamed from: u0 */
        private void m172311u0(Map<String, Object> map, String str, Object obj, Object obj2) {
            if (obj instanceof List) {
                ((List) obj).add(obj2);
                map.put(str, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj);
                arrayList.add(obj2);
                map.put(str, arrayList);
            }
        }

        /* renamed from: v0 */
        public static a m172312v0(boolean z14) {
            return z14 ? new a(true) : f219117i;
        }

        @Override // ij3.AbstractC34822k
        public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            switch (abstractC6657h.mo28931h()) {
                case 1:
                    if (abstractC6657h.mo4128l1() == EnumC6659j.END_OBJECT) {
                        return new LinkedHashMap(2);
                    }
                    break;
                case 2:
                    return new LinkedHashMap(2);
                case 3:
                    return abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY ? abstractC34818g.m104002t0(EnumC34819h.USE_JAVA_ARRAY_FOR_JSON_ARRAY) ? C55339n0.f219109o : new ArrayList(2) : abstractC34818g.m104002t0(EnumC34819h.USE_JAVA_ARRAY_FOR_JSON_ARRAY) ? m172315x0(abstractC6657h, abstractC34818g) : m172314w0(abstractC6657h, abstractC34818g);
                case 4:
                default:
                    return abstractC34818g.m103990i0(Object.class, abstractC6657h);
                case 5:
                    break;
                case 6:
                    return abstractC6657h.mo4132q0();
                case 7:
                    return abstractC34818g.m103998q0(AbstractC55315b0.f219013f) ? m172166m(abstractC6657h, abstractC34818g) : abstractC6657h.mo4124i0();
                case 8:
                    return abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC6657h.mo4105I() : abstractC6657h.mo4124i0();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return abstractC6657h.mo4107O();
            }
            return m172316y0(abstractC6657h, abstractC34818g);
        }

        @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
        public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h != 1 && iMo28931h != 3) {
                switch (iMo28931h) {
                    case 5:
                        break;
                    case 6:
                        return abstractC6657h.mo4132q0();
                    case 7:
                        return abstractC34818g.m104002t0(EnumC34819h.USE_BIG_INTEGER_FOR_INTS) ? abstractC6657h.mo4126l() : abstractC6657h.mo4124i0();
                    case 8:
                        return abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC6657h.mo4105I() : abstractC6657h.mo4124i0();
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    case 12:
                        return abstractC6657h.mo4107O();
                    default:
                        return abstractC34818g.m103990i0(Object.class, abstractC6657h);
                }
            }
            return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
        }

        @Override // ij3.AbstractC34822k
        public EnumC87919f logicalType() {
            return EnumC87919f.Untyped;
        }

        @Override // ij3.AbstractC34822k
        public Boolean supportsUpdate(C34817f c34817f) {
            if (this.f219118h) {
                return Boolean.FALSE;
            }
            return null;
        }

        /* renamed from: t0 */
        public Object m172313t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<String, Object> map, String str, Object obj, Object obj2, String str2) throws IOException {
            boolean zM104000s0 = abstractC34818g.m104000s0(EnumC6663n.DUPLICATE_PROPERTIES);
            if (zM104000s0) {
                m172311u0(map, str, obj, obj2);
            }
            while (str2 != null) {
                abstractC6657h.mo4128l1();
                Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
                Object objPut = map.put(str2, objDeserialize);
                if (objPut != null && zM104000s0) {
                    m172311u0(map, str2, objPut, objDeserialize);
                }
                str2 = abstractC6657h.mo4125i1();
            }
            return map;
        }

        /* renamed from: w0 */
        public Object m172314w0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            int i14 = 2;
            if (enumC6659jMo4128l1 == enumC6659j) {
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(objDeserialize);
                return arrayList;
            }
            Object objDeserialize2 = deserialize(abstractC6657h, abstractC34818g);
            if (abstractC6657h.mo4128l1() == enumC6659j) {
                ArrayList arrayList2 = new ArrayList(2);
                arrayList2.add(objDeserialize);
                arrayList2.add(objDeserialize2);
                return arrayList2;
            }
            C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
            Object[] objArrM3981i = c1274sM104008w0.m3981i();
            objArrM3981i[0] = objDeserialize;
            objArrM3981i[1] = objDeserialize2;
            int i15 = 2;
            while (true) {
                Object objDeserialize3 = deserialize(abstractC6657h, abstractC34818g);
                i14++;
                if (i15 >= objArrM3981i.length) {
                    objArrM3981i = c1274sM104008w0.m3975c(objArrM3981i);
                    i15 = 0;
                }
                int i16 = i15 + 1;
                objArrM3981i[i15] = objDeserialize3;
                if (abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY) {
                    ArrayList arrayList3 = new ArrayList(i14);
                    c1274sM104008w0.m3977e(objArrM3981i, i16, arrayList3);
                    return arrayList3;
                }
                i15 = i16;
            }
        }

        /* renamed from: x0 */
        public Object[] m172315x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
            Object[] objArrM3981i = c1274sM104008w0.m3981i();
            int i14 = 0;
            while (true) {
                Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
                if (i14 >= objArrM3981i.length) {
                    objArrM3981i = c1274sM104008w0.m3975c(objArrM3981i);
                    i14 = 0;
                }
                int i15 = i14 + 1;
                objArrM3981i[i14] = objDeserialize;
                if (abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY) {
                    return c1274sM104008w0.m3978f(objArrM3981i, i15);
                }
                i14 = i15;
            }
        }

        /* renamed from: y0 */
        public Object m172316y0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strMo4122f = abstractC6657h.mo4122f();
            abstractC6657h.mo4128l1();
            Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
            String strMo4125i1 = abstractC6657h.mo4125i1();
            if (strMo4125i1 == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(2);
                linkedHashMap.put(strMo4122f, objDeserialize);
                return linkedHashMap;
            }
            abstractC6657h.mo4128l1();
            Object objDeserialize2 = deserialize(abstractC6657h, abstractC34818g);
            String strMo4125i12 = abstractC6657h.mo4125i1();
            if (strMo4125i12 == null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
                linkedHashMap2.put(strMo4122f, objDeserialize);
                return linkedHashMap2.put(strMo4125i1, objDeserialize2) != null ? m172313t0(abstractC6657h, abstractC34818g, linkedHashMap2, strMo4122f, objDeserialize, objDeserialize2, strMo4125i12) : linkedHashMap2;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put(strMo4122f, objDeserialize);
            if (linkedHashMap3.put(strMo4125i1, objDeserialize2) != null) {
                return m172313t0(abstractC6657h, abstractC34818g, linkedHashMap3, strMo4122f, objDeserialize, objDeserialize2, strMo4125i12);
            }
            String strMo4125i13 = strMo4125i12;
            do {
                abstractC6657h.mo4128l1();
                Object objDeserialize3 = deserialize(abstractC6657h, abstractC34818g);
                Object objPut = linkedHashMap3.put(strMo4125i13, objDeserialize3);
                if (objPut != null) {
                    return m172313t0(abstractC6657h, abstractC34818g, linkedHashMap3, strMo4125i13, objPut, objDeserialize3, abstractC6657h.mo4125i1());
                }
                strMo4125i13 = abstractC6657h.mo4125i1();
            } while (strMo4125i13 != null);
            return linkedHashMap3;
        }

        public a(boolean z14) {
            super((Class<?>) Object.class);
            this.f219118h = z14;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
        
            if (r5.mo4128l1() == bj3.EnumC6659j.END_OBJECT) goto L28;
         */
        @Override // ij3.AbstractC34822k
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object deserialize(bj3.AbstractC6657h r5, ij3.AbstractC34818g r6, java.lang.Object r7) throws java.io.IOException {
            /*
                r4 = this;
                boolean r0 = r4.f219118h
                if (r0 == 0) goto L9
                java.lang.Object r4 = r4.deserialize(r5, r6)
                return r4
            L9:
                int r0 = r5.mo28931h()
                r1 = 1
                if (r0 == r1) goto L3d
                r1 = 2
                if (r0 == r1) goto L45
                r1 = 3
                if (r0 == r1) goto L1d
                r1 = 4
                if (r0 == r1) goto L45
                r1 = 5
                if (r0 == r1) goto L46
                goto L6f
            L1d:
                bj3.j r0 = r5.mo4128l1()
                bj3.j r1 = bj3.EnumC6659j.END_ARRAY
                if (r0 != r1) goto L26
                goto L45
            L26:
                boolean r0 = r7 instanceof java.util.Collection
                if (r0 == 0) goto L6f
                r0 = r7
                java.util.Collection r0 = (java.util.Collection) r0
            L2d:
                java.lang.Object r1 = r4.deserialize(r5, r6)
                r0.add(r1)
                bj3.j r1 = r5.mo4128l1()
                bj3.j r2 = bj3.EnumC6659j.END_ARRAY
                if (r1 != r2) goto L2d
                return r7
            L3d:
                bj3.j r0 = r5.mo4128l1()
                bj3.j r1 = bj3.EnumC6659j.END_OBJECT
                if (r0 != r1) goto L46
            L45:
                return r7
            L46:
                boolean r0 = r7 instanceof java.util.Map
                if (r0 == 0) goto L6f
                r0 = r7
                java.util.Map r0 = (java.util.Map) r0
                java.lang.String r1 = r5.mo4122f()
            L51:
                r5.mo4128l1()
                java.lang.Object r2 = r0.get(r1)
                if (r2 == 0) goto L5f
                java.lang.Object r3 = r4.deserialize(r5, r6, r2)
                goto L63
            L5f:
                java.lang.Object r3 = r4.deserialize(r5, r6)
            L63:
                if (r3 == r2) goto L68
                r0.put(r1, r3)
            L68:
                java.lang.String r1 = r5.mo4125i1()
                if (r1 != 0) goto L51
                return r7
            L6f:
                java.lang.Object r4 = r4.deserialize(r5, r6)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: nj3.C55339n0.a.deserialize(bj3.h, ij3.g, java.lang.Object):java.lang.Object");
        }
    }

    @Deprecated
    public C55339n0() {
        this((AbstractC34821j) null, (AbstractC34821j) null);
    }

    /* renamed from: A0 */
    public Object m172302A0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strMo4122f;
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            strMo4122f = abstractC6657h.mo4125i1();
        } else if (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            strMo4122f = abstractC6657h.mo4122f();
        } else {
            if (enumC6659jMo28929g != EnumC6659j.END_OBJECT) {
                return abstractC34818g.m103990i0(handledType(), abstractC6657h);
            }
            strMo4122f = null;
        }
        String str = strMo4122f;
        if (str == null) {
            return new LinkedHashMap(2);
        }
        abstractC6657h.mo4128l1();
        Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
        String strMo4125i1 = abstractC6657h.mo4125i1();
        if (strMo4125i1 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(2);
            linkedHashMap.put(str, objDeserialize);
            return linkedHashMap;
        }
        abstractC6657h.mo4128l1();
        Object objDeserialize2 = deserialize(abstractC6657h, abstractC34818g);
        String strMo4125i12 = abstractC6657h.mo4125i1();
        if (strMo4125i12 == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
            linkedHashMap2.put(str, objDeserialize);
            return linkedHashMap2.put(strMo4125i1, objDeserialize2) != null ? m172306v0(abstractC6657h, abstractC34818g, linkedHashMap2, str, objDeserialize, objDeserialize2, strMo4125i12) : linkedHashMap2;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put(str, objDeserialize);
        if (linkedHashMap3.put(strMo4125i1, objDeserialize2) != null) {
            return m172306v0(abstractC6657h, abstractC34818g, linkedHashMap3, str, objDeserialize, objDeserialize2, strMo4125i12);
        }
        String strMo4125i13 = strMo4125i12;
        do {
            abstractC6657h.mo4128l1();
            Object objDeserialize3 = deserialize(abstractC6657h, abstractC34818g);
            Object objPut = linkedHashMap3.put(strMo4125i13, objDeserialize3);
            if (objPut != null) {
                return m172306v0(abstractC6657h, abstractC34818g, linkedHashMap3, strMo4125i13, objPut, objDeserialize3, abstractC6657h.mo4125i1());
            }
            strMo4125i13 = abstractC6657h.mo4125i1();
        } while (strMo4125i13 != null);
        return linkedHashMap3;
    }

    /* renamed from: B0 */
    public Object m172303B0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<Object, Object> map) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_OBJECT) {
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        }
        if (enumC6659jMo28929g == EnumC6659j.END_OBJECT) {
            return map;
        }
        String strMo4122f = abstractC6657h.mo4122f();
        do {
            abstractC6657h.mo4128l1();
            Object obj = map.get(strMo4122f);
            Object objDeserialize = obj != null ? deserialize(abstractC6657h, abstractC34818g, obj) : deserialize(abstractC6657h, abstractC34818g);
            if (objDeserialize != obj) {
                map.put(strMo4122f, objDeserialize);
            }
            strMo4122f = abstractC6657h.mo4125i1();
        } while (strMo4122f != null);
        return map;
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        boolean z14 = interfaceC34815d == null && Boolean.FALSE.equals(abstractC34818g.mo103761l().m122020P(Object.class));
        return (this.f219112j == null && this.f219113k == null && this.f219110h == null && this.f219111i == null && getClass() == C55339n0.class) ? a.m172312v0(z14) : z14 != this.f219116n ? new C55339n0(this, z14) : this;
    }

    @Override // lj3.InterfaceC44146s
    /* renamed from: b */
    public void mo138787b(AbstractC34818g abstractC34818g) throws JsonMappingException {
        AbstractC34821j abstractC34821jM103938C = abstractC34818g.m103938C(Object.class);
        AbstractC34821j abstractC34821jM103938C2 = abstractC34818g.m103938C(String.class);
        C87928o c87928oMo103763m = abstractC34818g.mo103763m();
        AbstractC34821j abstractC34821j = this.f219114l;
        if (abstractC34821j == null) {
            this.f219111i = m172304t0(m172305u0(abstractC34818g, c87928oMo103763m.m276623z(List.class, abstractC34821jM103938C)));
        } else {
            this.f219111i = m172305u0(abstractC34818g, abstractC34821j);
        }
        AbstractC34821j abstractC34821j2 = this.f219115m;
        if (abstractC34821j2 == null) {
            this.f219110h = m172304t0(m172305u0(abstractC34818g, c87928oMo103763m.m276587D(Map.class, abstractC34821jM103938C2, abstractC34821jM103938C)));
        } else {
            this.f219110h = m172305u0(abstractC34818g, abstractC34821j2);
        }
        this.f219112j = m172304t0(m172305u0(abstractC34818g, abstractC34821jM103938C2));
        this.f219113k = m172304t0(m172305u0(abstractC34818g, c87928oMo103763m.m276593J(Number.class)));
        AbstractC34821j abstractC34821jM276583Q = C87928o.m276583Q();
        this.f219110h = abstractC34818g.m103987f0(this.f219110h, null, abstractC34821jM276583Q);
        this.f219111i = abstractC34818g.m103987f0(this.f219111i, null, abstractC34821jM276583Q);
        this.f219112j = abstractC34818g.m103987f0(this.f219112j, null, abstractC34821jM276583Q);
        this.f219113k = abstractC34818g.m103987f0(this.f219113k, null, abstractC34821jM276583Q);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        switch (abstractC6657h.mo28931h()) {
            case 1:
            case 2:
            case 5:
                AbstractC34822k<Object> abstractC34822k = this.f219110h;
                return abstractC34822k != null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : m172302A0(abstractC6657h, abstractC34818g);
            case 3:
                if (abstractC34818g.m104002t0(EnumC34819h.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    return m172310z0(abstractC6657h, abstractC34818g);
                }
                AbstractC34822k<Object> abstractC34822k2 = this.f219111i;
                return abstractC34822k2 != null ? abstractC34822k2.deserialize(abstractC6657h, abstractC34818g) : m172308x0(abstractC6657h, abstractC34818g);
            case 4:
            default:
                return abstractC34818g.m103990i0(Object.class, abstractC6657h);
            case 6:
                AbstractC34822k<Object> abstractC34822k3 = this.f219112j;
                return abstractC34822k3 != null ? abstractC34822k3.deserialize(abstractC6657h, abstractC34818g) : abstractC6657h.mo4132q0();
            case 7:
                AbstractC34822k<Object> abstractC34822k4 = this.f219113k;
                return abstractC34822k4 != null ? abstractC34822k4.deserialize(abstractC6657h, abstractC34818g) : abstractC34818g.m103998q0(AbstractC55315b0.f219013f) ? m172166m(abstractC6657h, abstractC34818g) : abstractC6657h.mo4124i0();
            case 8:
                AbstractC34822k<Object> abstractC34822k5 = this.f219113k;
                return abstractC34822k5 != null ? abstractC34822k5.deserialize(abstractC6657h, abstractC34818g) : abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC6657h.mo4105I() : abstractC6657h.mo4124i0();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return abstractC6657h.mo4107O();
        }
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h != 1 && iMo28931h != 3) {
            switch (iMo28931h) {
                case 5:
                    break;
                case 6:
                    AbstractC34822k<Object> abstractC34822k = this.f219112j;
                    return abstractC34822k != null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC6657h.mo4132q0();
                case 7:
                    AbstractC34822k<Object> abstractC34822k2 = this.f219113k;
                    return abstractC34822k2 != null ? abstractC34822k2.deserialize(abstractC6657h, abstractC34818g) : abstractC34818g.m103998q0(AbstractC55315b0.f219013f) ? m172166m(abstractC6657h, abstractC34818g) : abstractC6657h.mo4124i0();
                case 8:
                    AbstractC34822k<Object> abstractC34822k3 = this.f219113k;
                    return abstractC34822k3 != null ? abstractC34822k3.deserialize(abstractC6657h, abstractC34818g) : abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC6657h.mo4105I() : abstractC6657h.mo4124i0();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return abstractC6657h.mo4107O();
                default:
                    return abstractC34818g.m103990i0(Object.class, abstractC6657h);
            }
        }
        return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Untyped;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return null;
    }

    /* renamed from: t0 */
    public AbstractC34822k<Object> m172304t0(AbstractC34822k<Object> abstractC34822k) {
        if (C1263h.m3868O(abstractC34822k)) {
            return null;
        }
        return abstractC34822k;
    }

    /* renamed from: u0 */
    public AbstractC34822k<Object> m172305u0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws JsonMappingException {
        return abstractC34818g.m103956L(abstractC34821j);
    }

    /* renamed from: v0 */
    public Object m172306v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Map<String, Object> map, String str, Object obj, Object obj2, String str2) throws IOException {
        boolean zM104000s0 = abstractC34818g.m104000s0(EnumC6663n.DUPLICATE_PROPERTIES);
        if (zM104000s0) {
            m172307w0(map, str, obj, obj2);
        }
        while (str2 != null) {
            abstractC6657h.mo4128l1();
            Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
            Object objPut = map.put(str2, objDeserialize);
            if (objPut != null && zM104000s0) {
                m172307w0(map, str, objPut, objDeserialize);
            }
            str2 = abstractC6657h.mo4125i1();
        }
        return map;
    }

    /* renamed from: w0 */
    public final void m172307w0(Map<String, Object> map, String str, Object obj, Object obj2) {
        if (obj instanceof List) {
            ((List) obj).add(obj2);
            map.put(str, obj);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            arrayList.add(obj2);
            map.put(str, arrayList);
        }
    }

    /* renamed from: x0 */
    public Object m172308x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
        int i14 = 2;
        if (enumC6659jMo4128l1 == enumC6659j) {
            return new ArrayList(2);
        }
        Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
        if (abstractC6657h.mo4128l1() == enumC6659j) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(objDeserialize);
            return arrayList;
        }
        Object objDeserialize2 = deserialize(abstractC6657h, abstractC34818g);
        if (abstractC6657h.mo4128l1() == enumC6659j) {
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(objDeserialize);
            arrayList2.add(objDeserialize2);
            return arrayList2;
        }
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        Object[] objArrM3981i = c1274sM104008w0.m3981i();
        objArrM3981i[0] = objDeserialize;
        objArrM3981i[1] = objDeserialize2;
        int i15 = 2;
        while (true) {
            Object objDeserialize3 = deserialize(abstractC6657h, abstractC34818g);
            i14++;
            if (i15 >= objArrM3981i.length) {
                objArrM3981i = c1274sM104008w0.m3975c(objArrM3981i);
                i15 = 0;
            }
            int i16 = i15 + 1;
            objArrM3981i[i15] = objDeserialize3;
            if (abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY) {
                ArrayList arrayList3 = new ArrayList(i14);
                c1274sM104008w0.m3977e(objArrM3981i, i16, arrayList3);
                return arrayList3;
            }
            i15 = i16;
        }
    }

    /* renamed from: y0 */
    public Object m172309y0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Collection<Object> collection) throws IOException {
        while (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
            collection.add(deserialize(abstractC6657h, abstractC34818g));
        }
        return collection;
    }

    /* renamed from: z0 */
    public Object[] m172310z0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY) {
            return f219109o;
        }
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        Object[] objArrM3981i = c1274sM104008w0.m3981i();
        int i14 = 0;
        while (true) {
            Object objDeserialize = deserialize(abstractC6657h, abstractC34818g);
            if (i14 >= objArrM3981i.length) {
                objArrM3981i = c1274sM104008w0.m3975c(objArrM3981i);
                i14 = 0;
            }
            int i15 = i14 + 1;
            objArrM3981i[i14] = objDeserialize;
            if (abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY) {
                return c1274sM104008w0.m3978f(objArrM3981i, i15);
            }
            i14 = i15;
        }
    }

    public C55339n0(AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) {
        super((Class<?>) Object.class);
        this.f219114l = abstractC34821j;
        this.f219115m = abstractC34821j2;
        this.f219116n = false;
    }

    public C55339n0(C55339n0 c55339n0, boolean z14) {
        super((Class<?>) Object.class);
        this.f219110h = c55339n0.f219110h;
        this.f219111i = c55339n0.f219111i;
        this.f219112j = c55339n0.f219112j;
        this.f219113k = c55339n0.f219113k;
        this.f219114l = c55339n0.f219114l;
        this.f219115m = c55339n0.f219115m;
        this.f219116n = z14;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        if (this.f219116n) {
            return deserialize(abstractC6657h, abstractC34818g);
        }
        switch (abstractC6657h.mo28931h()) {
            case 1:
            case 2:
            case 5:
                AbstractC34822k<Object> abstractC34822k = this.f219110h;
                if (abstractC34822k == null) {
                    if (!(obj instanceof Map)) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 3:
                AbstractC34822k<Object> abstractC34822k2 = this.f219111i;
                if (abstractC34822k2 == null) {
                    if (!(obj instanceof Collection)) {
                        if (!abstractC34818g.m104002t0(EnumC34819h.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                            break;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 6:
                AbstractC34822k<Object> abstractC34822k3 = this.f219112j;
                if (abstractC34822k3 == null) {
                    break;
                } else {
                    break;
                }
            case 7:
                AbstractC34822k<Object> abstractC34822k4 = this.f219113k;
                if (abstractC34822k4 == null) {
                    if (!abstractC34818g.m103998q0(AbstractC55315b0.f219013f)) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 8:
                AbstractC34822k<Object> abstractC34822k5 = this.f219113k;
                if (abstractC34822k5 == null) {
                    if (!abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS)) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
        }
        return deserialize(abstractC6657h, abstractC34818g);
    }
}
