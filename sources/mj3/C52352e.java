package mj3;

import ak3.C1263h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34817f;
import ij3.EnumC34827p;
import java.lang.reflect.Member;
import java.util.HashMap;
import kj3.AbstractC40607m;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import nj3.C55325g0;
import pj3.AbstractC60351j;
import pj3.AbstractC60357o;
import pj3.C60356n;

/* compiled from: CreatorCollector.java */
/* renamed from: mj3.e */
/* loaded from: classes10.dex */
public class C52352e {

    /* renamed from: j */
    public static final String[] f209664j = {"default", "from-String", "from-int", "from-long", "from-big-integer", "from-double", "from-big-decimal", "from-boolean", "delegate", "property-based", "array-delegate"};

    /* renamed from: a */
    public final AbstractC34814c f209665a;

    /* renamed from: b */
    public final boolean f209666b;

    /* renamed from: c */
    public final boolean f209667c;

    /* renamed from: d */
    public final AbstractC60357o[] f209668d = new AbstractC60357o[11];

    /* renamed from: e */
    public int f209669e = 0;

    /* renamed from: f */
    public boolean f209670f = false;

    /* renamed from: g */
    public AbstractC44148u[] f209671g;

    /* renamed from: h */
    public AbstractC44148u[] f209672h;

    /* renamed from: i */
    public AbstractC44148u[] f209673i;

    public C52352e(AbstractC34814c abstractC34814c, AbstractC40607m<?> abstractC40607m) {
        this.f209665a = abstractC34814c;
        this.f209666b = abstractC40607m.m121993b();
        this.f209667c = abstractC40607m.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
    }

    /* renamed from: a */
    public final AbstractC34821j m164651a(AbstractC34818g abstractC34818g, AbstractC60357o abstractC60357o, AbstractC44148u[] abstractC44148uArr) throws JsonMappingException {
        if (!this.f209670f || abstractC60357o == null) {
            return null;
        }
        int i14 = 0;
        if (abstractC44148uArr != null) {
            int length = abstractC44148uArr.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length) {
                    break;
                }
                if (abstractC44148uArr[i15] == null) {
                    i14 = i15;
                    break;
                }
                i15++;
            }
        }
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34821j abstractC34821jMo188386x = abstractC60357o.mo188386x(i14);
        AbstractC34813b abstractC34813bM121997g = c34817fMo103761l.m121997g();
        if (abstractC34813bM121997g == null) {
            return abstractC34821jMo188386x;
        }
        C60356n c60356nM188525u = abstractC60357o.m188525u(i14);
        Object objMo103836n = abstractC34813bM121997g.mo103836n(c60356nM188525u);
        return objMo103836n != null ? abstractC34821jMo188386x.mo104042Y(abstractC34818g.mo103940D(c60356nM188525u, objMo103836n)) : abstractC34813bM121997g.mo103852v0(c34817fMo103761l, c60356nM188525u, abstractC34821jMo188386x);
    }

    /* renamed from: b */
    public final <T extends AbstractC60351j> T m164652b(T t14) throws SecurityException {
        if (t14 != null && this.f209666b) {
            C1263h.m3892g((Member) t14.mo188293b(), this.f209667c);
        }
        return t14;
    }

    /* renamed from: c */
    public boolean m164653c(AbstractC60357o abstractC60357o) {
        return C1263h.m3865L(abstractC60357o.mo188377l()) && "valueOf".equals(abstractC60357o.mo188295d());
    }

    /* renamed from: d */
    public void m164654d(int i14, boolean z14, AbstractC60357o abstractC60357o, AbstractC60357o abstractC60357o2) {
        throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", f209664j[i14], z14 ? "explicitly marked" : "implicitly discovered", abstractC60357o, abstractC60357o2));
    }

    /* renamed from: e */
    public void m164655e(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 6, z14);
    }

    /* renamed from: f */
    public void m164656f(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 4, z14);
    }

    /* renamed from: g */
    public void m164657g(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 7, z14);
    }

    /* renamed from: h */
    public void m164658h(AbstractC60357o abstractC60357o, boolean z14, AbstractC44148u[] abstractC44148uArr, int i14) {
        if (abstractC60357o.mo188386x(i14).mo104020C()) {
            if (m164669s(abstractC60357o, 10, z14)) {
                this.f209672h = abstractC44148uArr;
            }
        } else if (m164669s(abstractC60357o, 8, z14)) {
            this.f209671g = abstractC44148uArr;
        }
    }

    /* renamed from: i */
    public void m164659i(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 5, z14);
    }

    /* renamed from: j */
    public void m164660j(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 2, z14);
    }

    /* renamed from: k */
    public void m164661k(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 3, z14);
    }

    /* renamed from: l */
    public void m164662l(AbstractC60357o abstractC60357o, boolean z14, AbstractC44148u[] abstractC44148uArr) {
        Integer num;
        if (m164669s(abstractC60357o, 9, z14)) {
            if (abstractC44148uArr.length > 1) {
                HashMap map = new HashMap();
                int length = abstractC44148uArr.length;
                for (int i14 = 0; i14 < length; i14++) {
                    String name = abstractC44148uArr[i14].getName();
                    if ((!name.isEmpty() || abstractC44148uArr[i14].mo138874s() == null) && (num = (Integer) map.put(name, Integer.valueOf(i14))) != null) {
                        throw new IllegalArgumentException(String.format("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", name, num, Integer.valueOf(i14), C1263h.m3877X(this.f209665a.m103883q())));
                    }
                }
            }
            this.f209673i = abstractC44148uArr;
        }
    }

    /* renamed from: m */
    public void m164663m(AbstractC60357o abstractC60357o, boolean z14) {
        m164669s(abstractC60357o, 1, z14);
    }

    /* renamed from: n */
    public AbstractC44150w m164664n(AbstractC34818g abstractC34818g) throws JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        AbstractC34821j abstractC34821jM164651a = m164651a(abstractC34818g, this.f209668d[8], this.f209671g);
        AbstractC34821j abstractC34821jM164651a2 = m164651a(abstractC34818g, this.f209668d[10], this.f209672h);
        C55325g0 c55325g0 = new C55325g0(c34817fMo103761l, this.f209665a.m103892z());
        AbstractC60357o[] abstractC60357oArr = this.f209668d;
        c55325g0.m172232P(abstractC60357oArr[0], abstractC60357oArr[8], abstractC34821jM164651a, this.f209671g, abstractC60357oArr[9], this.f209673i);
        c55325g0.m172225I(this.f209668d[10], abstractC34821jM164651a2, this.f209672h);
        c55325g0.m172233Q(this.f209668d[1]);
        c55325g0.m172230N(this.f209668d[2]);
        c55325g0.m172231O(this.f209668d[3]);
        c55325g0.m172227K(this.f209668d[4]);
        c55325g0.m172229M(this.f209668d[5]);
        c55325g0.m172226J(this.f209668d[6]);
        c55325g0.m172228L(this.f209668d[7]);
        return c55325g0;
    }

    /* renamed from: o */
    public boolean m164665o() {
        return this.f209668d[0] != null;
    }

    /* renamed from: p */
    public boolean m164666p() {
        return this.f209668d[8] != null;
    }

    /* renamed from: q */
    public boolean m164667q() {
        return this.f209668d[9] != null;
    }

    /* renamed from: r */
    public void m164668r(AbstractC60357o abstractC60357o) {
        this.f209668d[0] = (AbstractC60357o) m164652b(abstractC60357o);
    }

    /* renamed from: s */
    public boolean m164669s(AbstractC60357o abstractC60357o, int i14, boolean z14) {
        boolean z15;
        int i15 = 1 << i14;
        this.f209670f = true;
        AbstractC60357o abstractC60357o2 = this.f209668d[i14];
        if (abstractC60357o2 != null) {
            if ((this.f209669e & i15) == 0) {
                z15 = !z14;
            } else {
                if (!z14) {
                    return false;
                }
                z15 = true;
            }
            if (z15 && abstractC60357o2.getClass() == abstractC60357o.getClass()) {
                Class<?> clsMo188387y = abstractC60357o2.mo188387y(0);
                Class<?> clsMo188387y2 = abstractC60357o.mo188387y(0);
                if (clsMo188387y == clsMo188387y2) {
                    if (m164653c(abstractC60357o)) {
                        return false;
                    }
                    if (!m164653c(abstractC60357o2)) {
                        m164654d(i14, z14, abstractC60357o2, abstractC60357o);
                    }
                } else {
                    if (clsMo188387y2.isAssignableFrom(clsMo188387y)) {
                        return false;
                    }
                    if (!clsMo188387y.isAssignableFrom(clsMo188387y2)) {
                        if (clsMo188387y.isPrimitive() == clsMo188387y2.isPrimitive()) {
                            m164654d(i14, z14, abstractC60357o2, abstractC60357o);
                        } else if (clsMo188387y.isPrimitive()) {
                            return false;
                        }
                    }
                }
            }
        }
        if (z14) {
            this.f209669e |= i15;
        }
        this.f209668d[i14] = (AbstractC60357o) m164652b(abstractC60357o);
        return true;
    }
}
