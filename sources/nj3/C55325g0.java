package nj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34817f;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.BigInteger;
import jj3.InterfaceC37005a;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import pj3.AbstractC60357o;

/* compiled from: StdValueInstantiator.java */
@InterfaceC37005a
/* renamed from: nj3.g0 */
/* loaded from: classes10.dex */
public class C55325g0 extends AbstractC44150w implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final String f219035d;

    /* renamed from: e */
    public final Class<?> f219036e;

    /* renamed from: f */
    public AbstractC60357o f219037f;

    /* renamed from: g */
    public AbstractC60357o f219038g;

    /* renamed from: h */
    public AbstractC44148u[] f219039h;

    /* renamed from: i */
    public AbstractC34821j f219040i;

    /* renamed from: j */
    public AbstractC60357o f219041j;

    /* renamed from: k */
    public AbstractC44148u[] f219042k;

    /* renamed from: l */
    public AbstractC34821j f219043l;

    /* renamed from: m */
    public AbstractC60357o f219044m;

    /* renamed from: n */
    public AbstractC44148u[] f219045n;

    /* renamed from: o */
    public AbstractC60357o f219046o;

    /* renamed from: p */
    public AbstractC60357o f219047p;

    /* renamed from: q */
    public AbstractC60357o f219048q;

    /* renamed from: r */
    public AbstractC60357o f219049r;

    /* renamed from: s */
    public AbstractC60357o f219050s;

    /* renamed from: t */
    public AbstractC60357o f219051t;

    /* renamed from: u */
    public AbstractC60357o f219052u;

    public C55325g0(C34817f c34817f, AbstractC34821j abstractC34821j) {
        this.f219035d = abstractC34821j == null ? "UNKNOWN TYPE" : abstractC34821j.toString();
        this.f219036e = abstractC34821j == null ? Object.class : abstractC34821j.m104054r();
    }

    /* renamed from: T */
    public static Double m172223T(BigDecimal bigDecimal) {
        double dDoubleValue = bigDecimal.doubleValue();
        if (Double.isInfinite(dDoubleValue)) {
            return null;
        }
        return Double.valueOf(dDoubleValue);
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: A */
    public AbstractC60357o mo138952A() {
        return this.f219044m;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: B */
    public AbstractC34821j mo138953B(C34817f c34817f) {
        return this.f219043l;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: C */
    public AbstractC60357o mo138954C() {
        return this.f219037f;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: D */
    public AbstractC60357o mo138955D() {
        return this.f219041j;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: E */
    public AbstractC34821j mo138956E(C34817f c34817f) {
        return this.f219040i;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: F */
    public AbstractC44148u[] mo138957F(C34817f c34817f) {
        return this.f219039h;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: G */
    public Class<?> mo138958G() {
        return this.f219036e;
    }

    /* renamed from: H */
    public final Object m172224H(AbstractC60357o abstractC60357o, AbstractC44148u[] abstractC44148uArr, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        if (abstractC60357o == null) {
            throw new IllegalStateException("No delegate constructor for " + m172234R());
        }
        try {
            if (abstractC44148uArr == null) {
                return abstractC60357o.mo188384t(obj);
            }
            int length = abstractC44148uArr.length;
            Object[] objArr = new Object[length];
            for (int i14 = 0; i14 < length; i14++) {
                AbstractC44148u abstractC44148u = abstractC44148uArr[i14];
                if (abstractC44148u == null) {
                    objArr[i14] = obj;
                } else {
                    objArr[i14] = abstractC34818g.m103952J(abstractC44148u.mo138874s(), abstractC44148u, null);
                }
            }
            return abstractC60357o.mo188383s(objArr);
        } catch (Throwable th4) {
            throw m172235S(abstractC34818g, th4);
        }
    }

    /* renamed from: I */
    public void m172225I(AbstractC60357o abstractC60357o, AbstractC34821j abstractC34821j, AbstractC44148u[] abstractC44148uArr) {
        this.f219044m = abstractC60357o;
        this.f219043l = abstractC34821j;
        this.f219045n = abstractC44148uArr;
    }

    /* renamed from: J */
    public void m172226J(AbstractC60357o abstractC60357o) {
        this.f219051t = abstractC60357o;
    }

    /* renamed from: K */
    public void m172227K(AbstractC60357o abstractC60357o) {
        this.f219049r = abstractC60357o;
    }

    /* renamed from: L */
    public void m172228L(AbstractC60357o abstractC60357o) {
        this.f219052u = abstractC60357o;
    }

    /* renamed from: M */
    public void m172229M(AbstractC60357o abstractC60357o) {
        this.f219050s = abstractC60357o;
    }

    /* renamed from: N */
    public void m172230N(AbstractC60357o abstractC60357o) {
        this.f219047p = abstractC60357o;
    }

    /* renamed from: O */
    public void m172231O(AbstractC60357o abstractC60357o) {
        this.f219048q = abstractC60357o;
    }

    /* renamed from: P */
    public void m172232P(AbstractC60357o abstractC60357o, AbstractC60357o abstractC60357o2, AbstractC34821j abstractC34821j, AbstractC44148u[] abstractC44148uArr, AbstractC60357o abstractC60357o3, AbstractC44148u[] abstractC44148uArr2) {
        this.f219037f = abstractC60357o;
        this.f219041j = abstractC60357o2;
        this.f219040i = abstractC34821j;
        this.f219042k = abstractC44148uArr;
        this.f219038g = abstractC60357o3;
        this.f219039h = abstractC44148uArr2;
    }

    /* renamed from: Q */
    public void m172233Q(AbstractC60357o abstractC60357o) {
        this.f219046o = abstractC60357o;
    }

    /* renamed from: R */
    public String m172234R() {
        return this.f219035d;
    }

    /* renamed from: S */
    public JsonMappingException m172235S(AbstractC34818g abstractC34818g, Throwable th4) {
        Throwable cause;
        if (((th4 instanceof ExceptionInInitializerError) || (th4 instanceof InvocationTargetException)) && (cause = th4.getCause()) != null) {
            th4 = cause;
        }
        return m172236U(abstractC34818g, th4);
    }

    /* renamed from: U */
    public JsonMappingException m172236U(AbstractC34818g abstractC34818g, Throwable th4) {
        return th4 instanceof JsonMappingException ? (JsonMappingException) th4 : abstractC34818g.m103999r0(mo138958G(), th4);
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: a */
    public boolean mo138959a() {
        return this.f219051t != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: b */
    public boolean mo138960b() {
        return this.f219049r != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: c */
    public boolean mo138961c() {
        return this.f219052u != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: d */
    public boolean mo138962d() {
        return this.f219050s != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: e */
    public boolean mo138963e() {
        return this.f219047p != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: f */
    public boolean mo138964f() {
        return this.f219048q != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: g */
    public boolean mo138965g() {
        return this.f219038g != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: h */
    public boolean mo138966h() {
        return this.f219046o != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: i */
    public boolean mo138967i() {
        return this.f219043l != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: j */
    public boolean mo138968j() {
        return this.f219037f != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: l */
    public boolean mo138969l() {
        return this.f219040i != null;
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: m */
    public boolean mo138970m() {
        return mo138968j() || mo138969l() || mo138967i() || mo138965g() || mo138966h() || mo138963e() || mo138964f() || mo138962d() || mo138961c();
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: o */
    public Object mo138972o(AbstractC34818g abstractC34818g, BigDecimal bigDecimal) throws IOException {
        Double dM172223T;
        AbstractC60357o abstractC60357o = this.f219051t;
        if (abstractC60357o != null) {
            try {
                return abstractC60357o.mo188384t(bigDecimal);
            } catch (Throwable th4) {
                return abstractC34818g.m103983b0(this.f219051t.mo188377l(), bigDecimal, this.m172235S(abstractC34818g, th4));
            }
        }
        if (this.f219050s == null || (dM172223T = m172223T(bigDecimal)) == null) {
            return super.mo138972o(abstractC34818g, bigDecimal);
        }
        try {
            return this.f219050s.mo188384t(dM172223T);
        } catch (Throwable th5) {
            return abstractC34818g.m103983b0(this.f219050s.mo188377l(), dM172223T, this.m172235S(abstractC34818g, th5));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: p */
    public Object mo138973p(AbstractC34818g abstractC34818g, BigInteger bigInteger) throws IOException {
        AbstractC60357o abstractC60357o = this.f219049r;
        if (abstractC60357o == null) {
            return super.mo138973p(abstractC34818g, bigInteger);
        }
        try {
            return abstractC60357o.mo188384t(bigInteger);
        } catch (Throwable th4) {
            return abstractC34818g.m103983b0(this.f219049r.mo188377l(), bigInteger, this.m172235S(abstractC34818g, th4));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: q */
    public Object mo138974q(AbstractC34818g abstractC34818g, boolean z14) throws IOException {
        if (this.f219052u == null) {
            return super.mo138974q(abstractC34818g, z14);
        }
        Boolean boolValueOf = Boolean.valueOf(z14);
        try {
            return this.f219052u.mo188384t(boolValueOf);
        } catch (Throwable th4) {
            return abstractC34818g.m103983b0(this.f219052u.mo188377l(), boolValueOf, this.m172235S(abstractC34818g, th4));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: r */
    public Object mo138975r(AbstractC34818g abstractC34818g, double d14) throws IOException {
        if (this.f219050s != null) {
            Double dValueOf = Double.valueOf(d14);
            try {
                return this.f219050s.mo188384t(dValueOf);
            } catch (Throwable th4) {
                return abstractC34818g.m103983b0(this.f219050s.mo188377l(), dValueOf, this.m172235S(abstractC34818g, th4));
            }
        }
        if (this.f219051t == null) {
            return super.mo138975r(abstractC34818g, d14);
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d14);
        try {
            return this.f219051t.mo188384t(bigDecimalValueOf);
        } catch (Throwable th5) {
            return abstractC34818g.m103983b0(this.f219051t.mo188377l(), bigDecimalValueOf, this.m172235S(abstractC34818g, th5));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: s */
    public Object mo138976s(AbstractC34818g abstractC34818g, int i14) throws IOException {
        if (this.f219047p != null) {
            Integer numValueOf = Integer.valueOf(i14);
            try {
                return this.f219047p.mo188384t(numValueOf);
            } catch (Throwable th4) {
                return abstractC34818g.m103983b0(this.f219047p.mo188377l(), numValueOf, this.m172235S(abstractC34818g, th4));
            }
        }
        if (this.f219048q != null) {
            Long lValueOf = Long.valueOf(i14);
            try {
                return this.f219048q.mo188384t(lValueOf);
            } catch (Throwable th5) {
                return abstractC34818g.m103983b0(this.f219048q.mo188377l(), lValueOf, this.m172235S(abstractC34818g, th5));
            }
        }
        if (this.f219049r == null) {
            return super.mo138976s(abstractC34818g, i14);
        }
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i14);
        try {
            return this.f219049r.mo188384t(bigIntegerValueOf);
        } catch (Throwable th6) {
            return abstractC34818g.m103983b0(this.f219049r.mo188377l(), bigIntegerValueOf, this.m172235S(abstractC34818g, th6));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: t */
    public Object mo138977t(AbstractC34818g abstractC34818g, long j14) throws IOException {
        if (this.f219048q != null) {
            Long lValueOf = Long.valueOf(j14);
            try {
                return this.f219048q.mo188384t(lValueOf);
            } catch (Throwable th4) {
                return abstractC34818g.m103983b0(this.f219048q.mo188377l(), lValueOf, this.m172235S(abstractC34818g, th4));
            }
        }
        if (this.f219049r == null) {
            return super.mo138977t(abstractC34818g, j14);
        }
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j14);
        try {
            return this.f219049r.mo188384t(bigIntegerValueOf);
        } catch (Throwable th5) {
            return abstractC34818g.m103983b0(this.f219049r.mo188377l(), bigIntegerValueOf, this.m172235S(abstractC34818g, th5));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: u */
    public Object mo138978u(AbstractC34818g abstractC34818g, Object[] objArr) throws IOException {
        AbstractC60357o abstractC60357o = this.f219038g;
        if (abstractC60357o == null) {
            return super.mo138978u(abstractC34818g, objArr);
        }
        try {
            return abstractC60357o.mo188383s(objArr);
        } catch (Exception e14) {
            return abstractC34818g.m103983b0(this.f219036e, objArr, this.m172235S(abstractC34818g, e14));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: w */
    public Object mo138980w(AbstractC34818g abstractC34818g, String str) throws IOException {
        AbstractC60357o abstractC60357o = this.f219046o;
        if (abstractC60357o == null) {
            return super.mo138980w(abstractC34818g, str);
        }
        try {
            return abstractC60357o.mo188384t(str);
        } catch (Throwable th4) {
            return abstractC34818g.m103983b0(this.f219046o.mo188377l(), str, this.m172235S(abstractC34818g, th4));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: x */
    public Object mo138981x(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        AbstractC60357o abstractC60357o = this.f219044m;
        return (abstractC60357o != null || this.f219041j == null) ? m172224H(abstractC60357o, this.f219045n, abstractC34818g, obj) : mo138983z(abstractC34818g, obj);
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: y */
    public Object mo138982y(AbstractC34818g abstractC34818g) throws IOException {
        AbstractC60357o abstractC60357o = this.f219037f;
        if (abstractC60357o == null) {
            return super.mo138982y(abstractC34818g);
        }
        try {
            return abstractC60357o.mo188382r();
        } catch (Exception e14) {
            return abstractC34818g.m103983b0(this.f219036e, null, this.m172235S(abstractC34818g, e14));
        }
    }

    @Override // lj3.AbstractC44150w
    /* renamed from: z */
    public Object mo138983z(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        AbstractC60357o abstractC60357o;
        AbstractC60357o abstractC60357o2 = this.f219041j;
        return (abstractC60357o2 != null || (abstractC60357o = this.f219044m) == null) ? m172224H(abstractC60357o2, this.f219042k, abstractC34818g, obj) : m172224H(abstractC60357o, this.f219045n, abstractC34818g, obj);
    }
}
