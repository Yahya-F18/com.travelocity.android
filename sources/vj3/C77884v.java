package vj3;

import bj3.AbstractC6657h;
import bj3.AbstractC6658i;
import bj3.AbstractC6660k;
import bj3.C6650a;
import bj3.C6656g;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import cj3.AbstractC8293c;
import com.fasterxml.jackson.core.JacksonException;
import hj3.C32265i;
import ij3.AbstractC34823l;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import vj3.AbstractC77877o;

/* compiled from: TreeTraversingParser.java */
/* renamed from: vj3.v */
/* loaded from: classes10.dex */
public class C77884v extends AbstractC8293c {

    /* renamed from: r */
    public AbstractC6660k f319036r;

    /* renamed from: s */
    public AbstractC77877o f319037s;

    /* renamed from: t */
    public boolean f319038t;

    /* compiled from: TreeTraversingParser.java */
    /* renamed from: vj3.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f319039a;

        static {
            int[] iArr = new int[EnumC6659j.values().length];
            f319039a = iArr;
            try {
                iArr[EnumC6659j.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f319039a[EnumC6659j.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f319039a[EnumC6659j.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f319039a[EnumC6659j.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f319039a[EnumC6659j.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f319039a[EnumC6659j.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f319039a[EnumC6659j.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f319039a[EnumC6659j.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f319039a[EnumC6659j.VALUE_EMBEDDED_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C77884v(AbstractC34823l abstractC34823l, AbstractC6660k abstractC6660k) {
        super(0);
        this.f319036r = abstractC6660k;
        this.f319037s = new AbstractC77877o.c(abstractC34823l, null);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: I */
    public BigDecimal mo4105I() throws IOException {
        return m244855X1().mo104070q();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: J */
    public double mo4106J() throws IOException {
        return m244855X1().mo104071s();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: O */
    public Object mo4107O() {
        AbstractC34823l abstractC34823lM244854W1;
        if (this.f319038t || (abstractC34823lM244854W1 = m244854W1()) == null) {
            return null;
        }
        if (abstractC34823lM244854W1.m104064B()) {
            return ((C77882t) abstractC34823lM244854W1).m244851F();
        }
        if (abstractC34823lM244854W1.m104076y()) {
            return ((C77866d) abstractC34823lM244854W1).mo104069p();
        }
        return null;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Q */
    public float mo4108Q() throws IOException {
        return (float) m244855X1().mo104071s();
    }

    /* renamed from: W1 */
    public AbstractC34823l m244854W1() {
        AbstractC77877o abstractC77877o;
        if (this.f319038t || (abstractC77877o = this.f319037s) == null) {
            return null;
        }
        return abstractC77877o.mo244838k();
    }

    /* renamed from: X1 */
    public AbstractC34823l m244855X1() throws JacksonException {
        AbstractC34823l abstractC34823lM244854W1 = m244854W1();
        if (abstractC34823lM244854W1 != null && abstractC34823lM244854W1.m104063A()) {
            return abstractC34823lM244854W1;
        }
        throw m28921a("Current token (" + (abstractC34823lM244854W1 == null ? null : abstractC34823lM244854W1.mo28983i()) + ") not numeric, cannot use numeric value accessors");
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Y */
    public int mo4111Y() throws IOException {
        AbstractC77880r abstractC77880r = (AbstractC77880r) m244855X1();
        if (!abstractC77880r.mo244807E()) {
            m34044P1();
        }
        return abstractC77880r.mo244809G();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Z */
    public long mo4113Z() throws IOException {
        AbstractC77880r abstractC77880r = (AbstractC77880r) m244855X1();
        if (!abstractC77880r.mo244808F()) {
            m34047S1();
        }
        return abstractC77880r.mo244810J();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Z0 */
    public boolean mo4114Z0() {
        return false;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: c0 */
    public AbstractC6657h.b mo4119c0() throws IOException {
        AbstractC34823l abstractC34823lM244855X1 = m244855X1();
        if (abstractC34823lM244855X1 == null) {
            return null;
        }
        return abstractC34823lM244855X1.mo28982b();
    }

    @Override // bj3.AbstractC6657h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f319038t) {
            return;
        }
        this.f319038t = true;
        this.f319037s = null;
        this.f42567f = null;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: h1 */
    public boolean mo4123h1() {
        if (this.f319038t) {
            return false;
        }
        AbstractC34823l abstractC34823lM244854W1 = m244854W1();
        if (abstractC34823lM244854W1 instanceof AbstractC77880r) {
            return ((AbstractC77880r) abstractC34823lM244854W1).mo244817H();
        }
        return false;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: i0 */
    public Number mo4124i0() throws IOException {
        return m244855X1().mo104065C();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: l */
    public BigInteger mo4126l() throws IOException {
        return m244855X1().mo104068o();
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: l1 */
    public EnumC6659j mo4128l1() throws IOException {
        EnumC6659j enumC6659jMo244840m = this.f319037s.mo244840m();
        this.f42567f = enumC6659jMo244840m;
        if (enumC6659jMo244840m == null) {
            this.f319038t = true;
            return null;
        }
        int i14 = a.f319039a[enumC6659jMo244840m.ordinal()];
        if (i14 == 1) {
            this.f319037s = this.f319037s.mo244842o();
        } else if (i14 == 2) {
            this.f319037s = this.f319037s.mo244841n();
        } else if (i14 == 3 || i14 == 4) {
            this.f319037s = this.f319037s.m244839l();
        }
        return this.f42567f;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: m0 */
    public AbstractC6658i mo4129m0() {
        return this.f319037s;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: n0 */
    public C32265i<EnumC6663n> mo4130n0() {
        return AbstractC6657h.f34948e;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: p1 */
    public int mo4131p1(C6650a c6650a, OutputStream outputStream) throws IOException {
        byte[] bArrMo4133r = mo4133r(c6650a);
        if (bArrMo4133r == null) {
            return 0;
        }
        outputStream.write(bArrMo4133r, 0, bArrMo4133r.length);
        return bArrMo4133r.length;
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: q0 */
    public String mo4132q0() {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == null) {
            return null;
        }
        switch (a.f319039a[enumC6659j.ordinal()]) {
            case 5:
                return this.f319037s.mo4160b();
            case 6:
                return m244854W1().mo104066D();
            case 7:
            case 8:
                return String.valueOf(m244854W1().mo104065C());
            case 9:
                AbstractC34823l abstractC34823lM244854W1 = m244854W1();
                if (abstractC34823lM244854W1 != null && abstractC34823lM244854W1.m104076y()) {
                    return abstractC34823lM244854W1.mo104067n();
                }
                break;
        }
        return this.f42567f.m28958b();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: r */
    public byte[] mo4133r(C6650a c6650a) throws IOException {
        AbstractC34823l abstractC34823lM244854W1 = m244854W1();
        if (abstractC34823lM244854W1 != null) {
            return abstractC34823lM244854W1 instanceof C77883u ? ((C77883u) abstractC34823lM244854W1).m244853E(c6650a) : abstractC34823lM244854W1.mo104069p();
        }
        return null;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: t0 */
    public char[] mo4134t0() throws IOException {
        return mo4132q0().toCharArray();
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: u1 */
    public AbstractC6657h mo28945u1() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.START_OBJECT) {
            this.f319037s = this.f319037s.m244839l();
            this.f42567f = EnumC6659j.END_OBJECT;
            return this;
        }
        if (enumC6659j == EnumC6659j.START_ARRAY) {
            this.f319037s = this.f319037s.m244839l();
            this.f42567f = EnumC6659j.END_ARRAY;
        }
        return this;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: v */
    public AbstractC6660k mo4135v() {
        return this.f319036r;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: w0 */
    public int mo4136w0() throws IOException {
        return mo4132q0().length();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: x */
    public C6656g mo4137x() {
        return C6656g.f34941j;
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: y */
    public String mo4138y() {
        AbstractC77877o abstractC77877oM244839l = this.f319037s;
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.START_OBJECT || enumC6659j == EnumC6659j.START_ARRAY) {
            abstractC77877oM244839l = abstractC77877oM244839l.m244839l();
        }
        if (abstractC77877oM244839l == null) {
            return null;
        }
        return abstractC77877oM244839l.mo4160b();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: y0 */
    public int mo4139y0() throws IOException {
        return 0;
    }

    @Override // cj3.AbstractC8293c
    /* renamed from: y1 */
    public void mo4140y1() {
        m34040L1();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: z0 */
    public C6656g mo4141z0() {
        return C6656g.f34941j;
    }
}
