package ak3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import bj3.AbstractC6658i;
import bj3.AbstractC6660k;
import bj3.C6650a;
import bj3.C6656g;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import bj3.InterfaceC6662m;
import cj3.AbstractC8293c;
import com.fasterxml.jackson.core.JacksonException;
import fj3.C27363f;
import hj3.C32259c;
import hj3.C32265i;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import ij3.InterfaceC34824m;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* compiled from: TokenBuffer.java */
/* renamed from: ak3.y */
/* loaded from: classes10.dex */
public class C1280y extends AbstractC6655f {

    /* renamed from: w */
    public static final int f6482w = AbstractC6655f.b.m28907a();

    /* renamed from: h */
    public AbstractC6660k f6483h;

    /* renamed from: i */
    public AbstractC6658i f6484i;

    /* renamed from: k */
    public boolean f6486k;

    /* renamed from: l */
    public boolean f6487l;

    /* renamed from: m */
    public boolean f6488m;

    /* renamed from: n */
    public boolean f6489n;

    /* renamed from: o */
    public boolean f6490o;

    /* renamed from: p */
    public c f6491p;

    /* renamed from: q */
    public c f6492q;

    /* renamed from: r */
    public int f6493r;

    /* renamed from: s */
    public Object f6494s;

    /* renamed from: t */
    public Object f6495t;

    /* renamed from: u */
    public boolean f6496u = false;

    /* renamed from: j */
    public int f6485j = f6482w;

    /* renamed from: v */
    public C27363f f6497v = C27363f.m81346q(null);

    /* compiled from: TokenBuffer.java */
    /* renamed from: ak3.y$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6498a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f6499b;

        static {
            int[] iArr = new int[AbstractC6657h.b.values().length];
            f6499b = iArr;
            try {
                iArr[AbstractC6657h.b.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6499b[AbstractC6657h.b.BIG_INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6499b[AbstractC6657h.b.BIG_DECIMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6499b[AbstractC6657h.b.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6499b[AbstractC6657h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[EnumC6659j.values().length];
            f6498a = iArr2;
            try {
                iArr2[EnumC6659j.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6498a[EnumC6659j.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6498a[EnumC6659j.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6498a[EnumC6659j.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6498a[EnumC6659j.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6498a[EnumC6659j.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6498a[EnumC6659j.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6498a[EnumC6659j.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6498a[EnumC6659j.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6498a[EnumC6659j.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6498a[EnumC6659j.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6498a[EnumC6659j.VALUE_EMBEDDED_OBJECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* compiled from: TokenBuffer.java */
    /* renamed from: ak3.y$b */
    public static final class b extends AbstractC8293c {

        /* renamed from: A */
        public C6656g f6500A;

        /* renamed from: r */
        public AbstractC6660k f6501r;

        /* renamed from: s */
        public final boolean f6502s;

        /* renamed from: t */
        public final boolean f6503t;

        /* renamed from: u */
        public final boolean f6504u;

        /* renamed from: v */
        public c f6505v;

        /* renamed from: w */
        public int f6506w;

        /* renamed from: x */
        public C1281z f6507x;

        /* renamed from: y */
        public boolean f6508y;

        /* renamed from: z */
        public transient C32259c f6509z;

        public b(c cVar, AbstractC6660k abstractC6660k, boolean z14, boolean z15, AbstractC6658i abstractC6658i) {
            super(0);
            this.f6500A = null;
            this.f6505v = cVar;
            this.f6506w = -1;
            this.f6501r = abstractC6660k;
            this.f6507x = C1281z.m4159m(abstractC6658i);
            this.f6502s = z14;
            this.f6503t = z15;
            this.f6504u = z14 || z15;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: C0 */
        public Object mo4104C0() {
            return this.f6505v.m4150i(this.f6506w);
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: I */
        public BigDecimal mo4105I() throws IOException {
            Number numberMo4124i0 = mo4124i0();
            if (numberMo4124i0 instanceof BigDecimal) {
                return (BigDecimal) numberMo4124i0;
            }
            int i14 = a.f6499b[mo4119c0().ordinal()];
            if (i14 != 1) {
                if (i14 == 2) {
                    return new BigDecimal((BigInteger) numberMo4124i0);
                }
                if (i14 != 5) {
                    return BigDecimal.valueOf(numberMo4124i0.doubleValue());
                }
            }
            return BigDecimal.valueOf(numberMo4124i0.longValue());
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: J */
        public double mo4106J() throws IOException {
            return mo4124i0().doubleValue();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: O */
        public Object mo4107O() {
            if (this.f42567f == EnumC6659j.VALUE_EMBEDDED_OBJECT) {
                return m4115Z1();
            }
            return null;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: Q */
        public float mo4108Q() throws IOException {
            return mo4124i0().floatValue();
        }

        /* renamed from: W1 */
        public final void m4109W1() throws JacksonException {
            EnumC6659j enumC6659j = this.f42567f;
            if (enumC6659j == null || !enumC6659j.m28960l()) {
                throw m28921a("Current token (" + this.f42567f + ") not numeric, cannot use numeric value accessors");
            }
        }

        /* renamed from: X1 */
        public int m4110X1(Number number) throws IOException {
            if (number instanceof Long) {
                long jLongValue = number.longValue();
                int i14 = (int) jLongValue;
                if (i14 != jLongValue) {
                    m34044P1();
                }
                return i14;
            }
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (AbstractC8293c.f42559j.compareTo(bigInteger) > 0 || AbstractC8293c.f42560k.compareTo(bigInteger) < 0) {
                    m34044P1();
                }
            } else {
                if ((number instanceof Double) || (number instanceof Float)) {
                    double dDoubleValue = number.doubleValue();
                    if (dDoubleValue < -2.147483648E9d || dDoubleValue > 2.147483647E9d) {
                        m34044P1();
                    }
                    return (int) dDoubleValue;
                }
                if (number instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) number;
                    if (AbstractC8293c.f42565p.compareTo(bigDecimal) > 0 || AbstractC8293c.f42566q.compareTo(bigDecimal) < 0) {
                        m34044P1();
                    }
                } else {
                    m34040L1();
                }
            }
            return number.intValue();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: Y */
        public int mo4111Y() throws IOException {
            Number numberMo4124i0 = this.f42567f == EnumC6659j.VALUE_NUMBER_INT ? (Number) m4115Z1() : mo4124i0();
            return ((numberMo4124i0 instanceof Integer) || m4116a2(numberMo4124i0)) ? numberMo4124i0.intValue() : m4110X1(numberMo4124i0);
        }

        /* renamed from: Y1 */
        public long m4112Y1(Number number) throws IOException {
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (AbstractC8293c.f42561l.compareTo(bigInteger) > 0 || AbstractC8293c.f42562m.compareTo(bigInteger) < 0) {
                    m34047S1();
                }
            } else {
                if ((number instanceof Double) || (number instanceof Float)) {
                    double dDoubleValue = number.doubleValue();
                    if (dDoubleValue < -9.223372036854776E18d || dDoubleValue > 9.223372036854776E18d) {
                        m34047S1();
                    }
                    return (long) dDoubleValue;
                }
                if (number instanceof BigDecimal) {
                    BigDecimal bigDecimal = (BigDecimal) number;
                    if (AbstractC8293c.f42563n.compareTo(bigDecimal) > 0 || AbstractC8293c.f42564o.compareTo(bigDecimal) < 0) {
                        m34047S1();
                    }
                } else {
                    m34040L1();
                }
            }
            return number.longValue();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: Z */
        public long mo4113Z() throws IOException {
            Number numberMo4124i0 = this.f42567f == EnumC6659j.VALUE_NUMBER_INT ? (Number) m4115Z1() : mo4124i0();
            return ((numberMo4124i0 instanceof Long) || m4117b2(numberMo4124i0)) ? numberMo4124i0.longValue() : m4112Y1(numberMo4124i0);
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: Z0 */
        public boolean mo4114Z0() {
            return false;
        }

        /* renamed from: Z1 */
        public final Object m4115Z1() {
            return this.f6505v.m4151j(this.f6506w);
        }

        /* renamed from: a2 */
        public final boolean m4116a2(Number number) {
            return (number instanceof Short) || (number instanceof Byte);
        }

        /* renamed from: b2 */
        public final boolean m4117b2(Number number) {
            return (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: c */
        public boolean mo4118c() {
            return this.f6503t;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: c0 */
        public AbstractC6657h.b mo4119c0() throws IOException {
            Number numberMo4124i0 = mo4124i0();
            if (numberMo4124i0 instanceof Integer) {
                return AbstractC6657h.b.INT;
            }
            if (numberMo4124i0 instanceof Long) {
                return AbstractC6657h.b.LONG;
            }
            if (numberMo4124i0 instanceof Double) {
                return AbstractC6657h.b.DOUBLE;
            }
            if (numberMo4124i0 instanceof BigDecimal) {
                return AbstractC6657h.b.BIG_DECIMAL;
            }
            if (numberMo4124i0 instanceof BigInteger) {
                return AbstractC6657h.b.BIG_INTEGER;
            }
            if (numberMo4124i0 instanceof Float) {
                return AbstractC6657h.b.FLOAT;
            }
            if (numberMo4124i0 instanceof Short) {
                return AbstractC6657h.b.INT;
            }
            return null;
        }

        /* renamed from: c2 */
        public void m4120c2(C6656g c6656g) {
            this.f6500A = c6656g;
        }

        @Override // bj3.AbstractC6657h, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f6508y) {
                return;
            }
            this.f6508y = true;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: d */
        public boolean mo4121d() {
            return this.f6502s;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: f */
        public String mo4122f() {
            EnumC6659j enumC6659j = this.f42567f;
            return (enumC6659j == EnumC6659j.START_OBJECT || enumC6659j == EnumC6659j.START_ARRAY) ? this.f6507x.mo4162e().mo4160b() : this.f6507x.mo4160b();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: h1 */
        public boolean mo4123h1() {
            if (this.f42567f == EnumC6659j.VALUE_NUMBER_FLOAT) {
                Object objM4115Z1 = m4115Z1();
                if (objM4115Z1 instanceof Double) {
                    Double d14 = (Double) objM4115Z1;
                    return d14.isNaN() || d14.isInfinite();
                }
                if (objM4115Z1 instanceof Float) {
                    Float f14 = (Float) objM4115Z1;
                    return f14.isNaN() || f14.isInfinite();
                }
            }
            return false;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: i0 */
        public final Number mo4124i0() throws IOException {
            m4109W1();
            Object objM4115Z1 = m4115Z1();
            if (objM4115Z1 instanceof Number) {
                return (Number) objM4115Z1;
            }
            if (objM4115Z1 instanceof String) {
                String str = (String) objM4115Z1;
                return str.indexOf(46) >= 0 ? Double.valueOf(Double.parseDouble(str)) : Long.valueOf(Long.parseLong(str));
            }
            if (objM4115Z1 == null) {
                return null;
            }
            throw new IllegalStateException("Internal error: entry should be a Number, but is of type " + objM4115Z1.getClass().getName());
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: i1 */
        public String mo4125i1() throws IOException {
            c cVar;
            if (!this.f6508y && (cVar = this.f6505v) != null) {
                int i14 = this.f6506w + 1;
                if (i14 < 16) {
                    EnumC6659j enumC6659jM4158q = cVar.m4158q(i14);
                    EnumC6659j enumC6659j = EnumC6659j.FIELD_NAME;
                    if (enumC6659jM4158q == enumC6659j) {
                        this.f6506w = i14;
                        this.f42567f = enumC6659j;
                        Object objM4151j = this.f6505v.m4151j(i14);
                        String string = objM4151j instanceof String ? (String) objM4151j : objM4151j.toString();
                        this.f6507x.m4167o(string);
                        return string;
                    }
                }
                if (mo4128l1() == EnumC6659j.FIELD_NAME) {
                    return mo4122f();
                }
            }
            return null;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: l */
        public BigInteger mo4126l() throws IOException {
            Number numberMo4124i0 = mo4124i0();
            return numberMo4124i0 instanceof BigInteger ? (BigInteger) numberMo4124i0 : mo4119c0() == AbstractC6657h.b.BIG_DECIMAL ? ((BigDecimal) numberMo4124i0).toBigInteger() : BigInteger.valueOf(numberMo4124i0.longValue());
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: l0 */
        public Object mo4127l0() {
            return this.f6505v.m4149h(this.f6506w);
        }

        @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
        /* renamed from: l1 */
        public EnumC6659j mo4128l1() throws IOException {
            c cVar;
            if (this.f6508y || (cVar = this.f6505v) == null) {
                return null;
            }
            int i14 = this.f6506w + 1;
            this.f6506w = i14;
            if (i14 >= 16) {
                this.f6506w = 0;
                c cVarM4153l = cVar.m4153l();
                this.f6505v = cVarM4153l;
                if (cVarM4153l == null) {
                    return null;
                }
            }
            EnumC6659j enumC6659jM4158q = this.f6505v.m4158q(this.f6506w);
            this.f42567f = enumC6659jM4158q;
            if (enumC6659jM4158q == EnumC6659j.FIELD_NAME) {
                Object objM4115Z1 = m4115Z1();
                this.f6507x.m4167o(objM4115Z1 instanceof String ? (String) objM4115Z1 : objM4115Z1.toString());
            } else if (enumC6659jM4158q == EnumC6659j.START_OBJECT) {
                this.f6507x = this.f6507x.m4165l();
            } else if (enumC6659jM4158q == EnumC6659j.START_ARRAY) {
                this.f6507x = this.f6507x.m4164k();
            } else if (enumC6659jM4158q == EnumC6659j.END_OBJECT || enumC6659jM4158q == EnumC6659j.END_ARRAY) {
                this.f6507x = this.f6507x.m4166n();
            } else {
                this.f6507x.m4168p();
            }
            return this.f42567f;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: m0 */
        public AbstractC6658i mo4129m0() {
            return this.f6507x;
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
            if (enumC6659j == EnumC6659j.VALUE_STRING || enumC6659j == EnumC6659j.FIELD_NAME) {
                Object objM4115Z1 = m4115Z1();
                return objM4115Z1 instanceof String ? (String) objM4115Z1 : C1263h.m3881a0(objM4115Z1);
            }
            if (enumC6659j == null) {
                return null;
            }
            int i14 = a.f6498a[enumC6659j.ordinal()];
            return (i14 == 7 || i14 == 8) ? C1263h.m3881a0(m4115Z1()) : this.f42567f.m28958b();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: r */
        public byte[] mo4133r(C6650a c6650a) throws IOException {
            if (this.f42567f == EnumC6659j.VALUE_EMBEDDED_OBJECT) {
                Object objM4115Z1 = m4115Z1();
                if (objM4115Z1 instanceof byte[]) {
                    return (byte[]) objM4115Z1;
                }
            }
            if (this.f42567f != EnumC6659j.VALUE_STRING) {
                throw m28921a("Current token (" + this.f42567f + ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary");
            }
            String strMo4132q0 = mo4132q0();
            if (strMo4132q0 == null) {
                return null;
            }
            C32259c c32259c = this.f6509z;
            if (c32259c == null) {
                c32259c = new C32259c(100);
                this.f6509z = c32259c;
            } else {
                c32259c.m95547m();
            }
            m34052w1(strMo4132q0, c32259c, c6650a);
            return c32259c.m95550v();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: t0 */
        public char[] mo4134t0() {
            String strMo4132q0 = mo4132q0();
            if (strMo4132q0 == null) {
                return null;
            }
            return strMo4132q0.toCharArray();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: v */
        public AbstractC6660k mo4135v() {
            return this.f6501r;
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: w0 */
        public int mo4136w0() {
            String strMo4132q0 = mo4132q0();
            if (strMo4132q0 == null) {
                return 0;
            }
            return strMo4132q0.length();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: x */
        public C6656g mo4137x() {
            C6656g c6656g = this.f6500A;
            return c6656g == null ? C6656g.f34941j : c6656g;
        }

        @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
        /* renamed from: y */
        public String mo4138y() {
            return mo4122f();
        }

        @Override // bj3.AbstractC6657h
        /* renamed from: y0 */
        public int mo4139y0() {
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
            return mo4137x();
        }
    }

    /* compiled from: TokenBuffer.java */
    /* renamed from: ak3.y$c */
    public static final class c {

        /* renamed from: e */
        public static final EnumC6659j[] f6510e;

        /* renamed from: a */
        public c f6511a;

        /* renamed from: b */
        public long f6512b;

        /* renamed from: c */
        public final Object[] f6513c = new Object[16];

        /* renamed from: d */
        public TreeMap<Integer, Object> f6514d;

        static {
            EnumC6659j[] enumC6659jArr = new EnumC6659j[16];
            f6510e = enumC6659jArr;
            EnumC6659j[] enumC6659jArrValues = EnumC6659j.values();
            System.arraycopy(enumC6659jArrValues, 1, enumC6659jArr, 1, Math.min(15, enumC6659jArrValues.length - 1));
        }

        /* renamed from: a */
        public final int m4142a(int i14) {
            return i14 + i14 + 1;
        }

        /* renamed from: b */
        public final int m4143b(int i14) {
            return i14 + i14;
        }

        /* renamed from: c */
        public c m4144c(int i14, EnumC6659j enumC6659j) {
            if (i14 < 16) {
                m4154m(i14, enumC6659j);
                return null;
            }
            c cVar = new c();
            this.f6511a = cVar;
            cVar.m4154m(0, enumC6659j);
            return this.f6511a;
        }

        /* renamed from: d */
        public c m4145d(int i14, EnumC6659j enumC6659j, Object obj) {
            if (i14 < 16) {
                m4155n(i14, enumC6659j, obj);
                return null;
            }
            c cVar = new c();
            this.f6511a = cVar;
            cVar.m4155n(0, enumC6659j, obj);
            return this.f6511a;
        }

        /* renamed from: e */
        public c m4146e(int i14, EnumC6659j enumC6659j, Object obj, Object obj2) {
            if (i14 < 16) {
                m4156o(i14, enumC6659j, obj, obj2);
                return null;
            }
            c cVar = new c();
            this.f6511a = cVar;
            cVar.m4156o(0, enumC6659j, obj, obj2);
            return this.f6511a;
        }

        /* renamed from: f */
        public c m4147f(int i14, EnumC6659j enumC6659j, Object obj, Object obj2, Object obj3) {
            if (i14 < 16) {
                m4157p(i14, enumC6659j, obj, obj2, obj3);
                return null;
            }
            c cVar = new c();
            this.f6511a = cVar;
            cVar.m4157p(0, enumC6659j, obj, obj2, obj3);
            return this.f6511a;
        }

        /* renamed from: g */
        public final void m4148g(int i14, Object obj, Object obj2) {
            if (this.f6514d == null) {
                this.f6514d = new TreeMap<>();
            }
            if (obj != null) {
                this.f6514d.put(Integer.valueOf(m4142a(i14)), obj);
            }
            if (obj2 != null) {
                this.f6514d.put(Integer.valueOf(m4143b(i14)), obj2);
            }
        }

        /* renamed from: h */
        public Object m4149h(int i14) {
            TreeMap<Integer, Object> treeMap = this.f6514d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(m4142a(i14)));
        }

        /* renamed from: i */
        public Object m4150i(int i14) {
            TreeMap<Integer, Object> treeMap = this.f6514d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(m4143b(i14)));
        }

        /* renamed from: j */
        public Object m4151j(int i14) {
            return this.f6513c[i14];
        }

        /* renamed from: k */
        public boolean m4152k() {
            return this.f6514d != null;
        }

        /* renamed from: l */
        public c m4153l() {
            return this.f6511a;
        }

        /* renamed from: m */
        public final void m4154m(int i14, EnumC6659j enumC6659j) {
            long jOrdinal = enumC6659j.ordinal();
            if (i14 > 0) {
                jOrdinal <<= i14 << 2;
            }
            this.f6512b |= jOrdinal;
        }

        /* renamed from: n */
        public final void m4155n(int i14, EnumC6659j enumC6659j, Object obj) {
            this.f6513c[i14] = obj;
            long jOrdinal = enumC6659j.ordinal();
            if (i14 > 0) {
                jOrdinal <<= i14 << 2;
            }
            this.f6512b |= jOrdinal;
        }

        /* renamed from: o */
        public final void m4156o(int i14, EnumC6659j enumC6659j, Object obj, Object obj2) {
            long jOrdinal = enumC6659j.ordinal();
            if (i14 > 0) {
                jOrdinal <<= i14 << 2;
            }
            this.f6512b = jOrdinal | this.f6512b;
            m4148g(i14, obj, obj2);
        }

        /* renamed from: p */
        public final void m4157p(int i14, EnumC6659j enumC6659j, Object obj, Object obj2, Object obj3) {
            this.f6513c[i14] = obj;
            long jOrdinal = enumC6659j.ordinal();
            if (i14 > 0) {
                jOrdinal <<= i14 << 2;
            }
            this.f6512b = jOrdinal | this.f6512b;
            m4148g(i14, obj2, obj3);
        }

        /* renamed from: q */
        public EnumC6659j m4158q(int i14) {
            long j14 = this.f6512b;
            if (i14 > 0) {
                j14 >>= i14 << 2;
            }
            return f6510e[((int) j14) & 15];
        }
    }

    public C1280y(AbstractC6660k abstractC6660k, boolean z14) {
        this.f6483h = abstractC6660k;
        c cVar = new c();
        this.f6492q = cVar;
        this.f6491p = cVar;
        this.f6493r = 0;
        this.f6487l = z14;
        this.f6488m = z14;
        this.f6489n = z14 || z14;
    }

    @Override // bj3.AbstractC6655f
    @Deprecated
    /* renamed from: A */
    public AbstractC6655f mo4041A(int i14) {
        this.f6485j = i14;
        return this;
    }

    /* renamed from: A1 */
    public final void m4042A1(StringBuilder sb4) {
        Object objM4149h = this.f6492q.m4149h(this.f6493r - 1);
        if (objM4149h != null) {
            sb4.append("[objectId=");
            sb4.append(String.valueOf(objM4149h));
            sb4.append(']');
        }
        Object objM4150i = this.f6492q.m4150i(this.f6493r - 1);
        if (objM4150i != null) {
            sb4.append("[typeId=");
            sb4.append(String.valueOf(objM4150i));
            sb4.append(']');
        }
    }

    /* renamed from: B1 */
    public final void m4043B1(EnumC6659j enumC6659j) {
        c cVarM4146e = this.f6496u ? this.f6492q.m4146e(this.f6493r, enumC6659j, this.f6495t, this.f6494s) : this.f6492q.m4144c(this.f6493r, enumC6659j);
        if (cVarM4146e == null) {
            this.f6493r++;
        } else {
            this.f6492q = cVarM4146e;
            this.f6493r = 1;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: C0 */
    public void mo4044C0() throws IOException {
        m4045C1(EnumC6659j.VALUE_NULL);
    }

    /* renamed from: C1 */
    public final void m4045C1(EnumC6659j enumC6659j) {
        this.f6497v.m81358x();
        c cVarM4146e = this.f6496u ? this.f6492q.m4146e(this.f6493r, enumC6659j, this.f6495t, this.f6494s) : this.f6492q.m4144c(this.f6493r, enumC6659j);
        if (cVarM4146e == null) {
            this.f6493r++;
        } else {
            this.f6492q = cVarM4146e;
            this.f6493r = 1;
        }
    }

    /* renamed from: D1 */
    public final void m4046D1(EnumC6659j enumC6659j, Object obj) {
        this.f6497v.m81358x();
        c cVarM4147f = this.f6496u ? this.f6492q.m4147f(this.f6493r, enumC6659j, obj, this.f6495t, this.f6494s) : this.f6492q.m4145d(this.f6493r, enumC6659j, obj);
        if (cVarM4147f == null) {
            this.f6493r++;
        } else {
            this.f6492q = cVarM4147f;
            this.f6493r = 1;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: E0 */
    public void mo4047E0(double d14) throws IOException {
        m4046D1(EnumC6659j.VALUE_NUMBER_FLOAT, Double.valueOf(d14));
    }

    /* renamed from: E1 */
    public final void m4048E1(AbstractC6657h abstractC6657h) throws IOException {
        Object objMo4104C0 = abstractC6657h.mo4104C0();
        this.f6494s = objMo4104C0;
        if (objMo4104C0 != null) {
            this.f6496u = true;
        }
        Object objMo4127l0 = abstractC6657h.mo4127l0();
        this.f6495t = objMo4127l0;
        if (objMo4127l0 != null) {
            this.f6496u = true;
        }
    }

    /* renamed from: F1 */
    public void m4049F1(AbstractC6657h abstractC6657h) throws IOException {
        int i14 = 1;
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            if (enumC6659jMo4128l1 == null) {
                return;
            }
            int i15 = a.f6498a[enumC6659jMo4128l1.ordinal()];
            if (i15 == 1) {
                if (this.f6489n) {
                    m4048E1(abstractC6657h);
                }
                mo4088o1();
            } else if (i15 == 2) {
                mo4095t0();
                i14--;
                if (i14 == 0) {
                    return;
                }
            } else if (i15 == 3) {
                if (this.f6489n) {
                    m4048E1(abstractC6657h);
                }
                mo4081k1();
            } else if (i15 == 4) {
                mo4090q0();
                i14--;
                if (i14 == 0) {
                    return;
                }
            } else if (i15 != 5) {
                m4050G1(abstractC6657h, enumC6659jMo4128l1);
            } else {
                if (this.f6489n) {
                    m4048E1(abstractC6657h);
                }
                mo4102z0(abstractC6657h.mo4122f());
            }
            i14++;
        }
    }

    /* renamed from: G1 */
    public final void m4050G1(AbstractC6657h abstractC6657h, EnumC6659j enumC6659j) throws IOException {
        if (this.f6489n) {
            m4048E1(abstractC6657h);
        }
        switch (a.f6498a[enumC6659j.ordinal()]) {
            case 6:
                if (abstractC6657h.mo4114Z0()) {
                    mo4096t1(abstractC6657h.mo4134t0(), abstractC6657h.mo4139y0(), abstractC6657h.mo4136w0());
                    return;
                } else {
                    mo4094s1(abstractC6657h.mo4132q0());
                    return;
                }
            case 7:
                int i14 = a.f6499b[abstractC6657h.mo4119c0().ordinal()];
                if (i14 == 1) {
                    mo4055K0(abstractC6657h.mo4111Y());
                    return;
                } else if (i14 != 2) {
                    mo4057L0(abstractC6657h.mo4113Z());
                    return;
                } else {
                    mo4068W0(abstractC6657h.mo4126l());
                    return;
                }
            case 8:
                if (this.f6490o) {
                    mo4067V0(abstractC6657h.mo4105I());
                    return;
                } else {
                    m4046D1(EnumC6659j.VALUE_NUMBER_FLOAT, abstractC6657h.mo28933k0());
                    return;
                }
            case 9:
                mo4085n0(true);
                return;
            case 10:
                mo4085n0(false);
                return;
            case 11:
                mo4044C0();
                return;
            case 12:
                writeObject(abstractC6657h.mo4107O());
                return;
            default:
                throw new RuntimeException("Internal error: unexpected token: " + enumC6659j);
        }
    }

    /* renamed from: H1 */
    public void m4051H1() {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    /* renamed from: I1 */
    public C1280y m4052I1(C1280y c1280y) throws IOException {
        if (!this.f6487l) {
            this.f6487l = c1280y.mo4077h();
        }
        if (!this.f6488m) {
            this.f6488m = c1280y.mo4075g();
        }
        this.f6489n = this.f6487l || this.f6488m;
        AbstractC6657h abstractC6657hM4054J1 = c1280y.m4054J1();
        while (abstractC6657hM4054J1.mo4128l1() != null) {
            m4061N1(abstractC6657hM4054J1);
        }
        return this;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: J0 */
    public void mo4053J0(float f14) throws IOException {
        m4046D1(EnumC6659j.VALUE_NUMBER_FLOAT, Float.valueOf(f14));
    }

    /* renamed from: J1 */
    public AbstractC6657h m4054J1() {
        return m4058L1(this.f6483h);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: K0 */
    public void mo4055K0(int i14) throws IOException {
        m4046D1(EnumC6659j.VALUE_NUMBER_INT, Integer.valueOf(i14));
    }

    /* renamed from: K1 */
    public AbstractC6657h m4056K1(AbstractC6657h abstractC6657h) {
        b bVar = new b(this.f6491p, abstractC6657h.mo4135v(), this.f6487l, this.f6488m, this.f6484i);
        bVar.m4120c2(abstractC6657h.mo4141z0());
        return bVar;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: L0 */
    public void mo4057L0(long j14) throws IOException {
        m4046D1(EnumC6659j.VALUE_NUMBER_INT, Long.valueOf(j14));
    }

    /* renamed from: L1 */
    public AbstractC6657h m4058L1(AbstractC6660k abstractC6660k) {
        return new b(this.f6491p, abstractC6660k, this.f6487l, this.f6488m, this.f6484i);
    }

    /* renamed from: M1 */
    public AbstractC6657h m4059M1() throws IOException {
        AbstractC6657h abstractC6657hM4058L1 = m4058L1(this.f6483h);
        abstractC6657hM4058L1.mo4128l1();
        return abstractC6657hM4058L1;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: N0 */
    public void mo4060N0(String str) throws IOException {
        m4046D1(EnumC6659j.VALUE_NUMBER_FLOAT, str);
    }

    /* renamed from: N1 */
    public void m4061N1(AbstractC6657h abstractC6657h) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.FIELD_NAME) {
            if (this.f6489n) {
                m4048E1(abstractC6657h);
            }
            mo4102z0(abstractC6657h.mo4122f());
            enumC6659jMo28929g = abstractC6657h.mo4128l1();
        } else if (enumC6659jMo28929g == null) {
            throw new IllegalStateException("No token available from argument `JsonParser`");
        }
        int i14 = a.f6498a[enumC6659jMo28929g.ordinal()];
        if (i14 == 1) {
            if (this.f6489n) {
                m4048E1(abstractC6657h);
            }
            mo4088o1();
            m4049F1(abstractC6657h);
            return;
        }
        if (i14 == 2) {
            mo4095t0();
            return;
        }
        if (i14 != 3) {
            if (i14 != 4) {
                m4050G1(abstractC6657h, enumC6659jMo28929g);
                return;
            } else {
                mo4090q0();
                return;
            }
        }
        if (this.f6489n) {
            m4048E1(abstractC6657h);
        }
        mo4081k1();
        m4049F1(abstractC6657h);
    }

    /* renamed from: O1 */
    public C1280y m4062O1(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659jMo4128l1;
        if (!abstractC6657h.mo28923b1(EnumC6659j.FIELD_NAME)) {
            m4061N1(abstractC6657h);
            return this;
        }
        mo4088o1();
        do {
            m4061N1(abstractC6657h);
            enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
        } while (enumC6659jMo4128l1 == EnumC6659j.FIELD_NAME);
        EnumC6659j enumC6659j = EnumC6659j.END_OBJECT;
        if (enumC6659jMo4128l1 != enumC6659j) {
            abstractC34818g.m103963O0(C1280y.class, enumC6659j, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got " + enumC6659jMo4128l1, new Object[0]);
        }
        mo4095t0();
        return this;
    }

    /* renamed from: P1 */
    public EnumC6659j m4063P1() {
        return this.f6491p.m4158q(0);
    }

    /* renamed from: Q1 */
    public C1280y m4064Q1(boolean z14) {
        this.f6490o = z14;
        return this;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: R1, reason: merged with bridge method [inline-methods] */
    public final C27363f mo4092r() {
        return this.f6497v;
    }

    /* renamed from: S1 */
    public void m4066S1(AbstractC6655f abstractC6655f) throws IOException {
        c cVarM4153l = this.f6491p;
        boolean z14 = this.f6489n;
        boolean z15 = z14 && cVarM4153l.m4152k();
        int i14 = -1;
        while (true) {
            i14++;
            if (i14 >= 16) {
                cVarM4153l = cVarM4153l.m4153l();
                if (cVarM4153l == null) {
                    return;
                }
                z15 = z14 && cVarM4153l.m4152k();
                i14 = 0;
            }
            EnumC6659j enumC6659jM4158q = cVarM4153l.m4158q(i14);
            if (enumC6659jM4158q == null) {
                return;
            }
            if (z15) {
                Object objM4149h = cVarM4153l.m4149h(i14);
                if (objM4149h != null) {
                    abstractC6655f.mo4070b1(objM4149h);
                }
                Object objM4150i = cVarM4153l.m4150i(i14);
                if (objM4150i != null) {
                    abstractC6655f.mo4098v1(objM4150i);
                }
            }
            switch (a.f6498a[enumC6659jM4158q.ordinal()]) {
                case 1:
                    abstractC6655f.mo4088o1();
                    break;
                case 2:
                    abstractC6655f.mo4095t0();
                    break;
                case 3:
                    abstractC6655f.mo4081k1();
                    break;
                case 4:
                    abstractC6655f.mo4090q0();
                    break;
                case 5:
                    Object objM4151j = cVarM4153l.m4151j(i14);
                    if (!(objM4151j instanceof InterfaceC6662m)) {
                        abstractC6655f.mo4102z0((String) objM4151j);
                        break;
                    } else {
                        abstractC6655f.mo4100y0((InterfaceC6662m) objM4151j);
                        break;
                    }
                case 6:
                    Object objM4151j2 = cVarM4153l.m4151j(i14);
                    if (!(objM4151j2 instanceof InterfaceC6662m)) {
                        abstractC6655f.mo4094s1((String) objM4151j2);
                        break;
                    } else {
                        abstractC6655f.mo4093r1((InterfaceC6662m) objM4151j2);
                        break;
                    }
                case 7:
                    Object objM4151j3 = cVarM4153l.m4151j(i14);
                    if (!(objM4151j3 instanceof Integer)) {
                        if (!(objM4151j3 instanceof BigInteger)) {
                            if (!(objM4151j3 instanceof Long)) {
                                if (!(objM4151j3 instanceof Short)) {
                                    abstractC6655f.mo4055K0(((Number) objM4151j3).intValue());
                                    break;
                                } else {
                                    abstractC6655f.mo4069Z0(((Short) objM4151j3).shortValue());
                                    break;
                                }
                            } else {
                                abstractC6655f.mo4057L0(((Long) objM4151j3).longValue());
                                break;
                            }
                        } else {
                            abstractC6655f.mo4068W0((BigInteger) objM4151j3);
                            break;
                        }
                    } else {
                        abstractC6655f.mo4055K0(((Integer) objM4151j3).intValue());
                        break;
                    }
                case 8:
                    Object objM4151j4 = cVarM4153l.m4151j(i14);
                    if (!(objM4151j4 instanceof Double)) {
                        if (!(objM4151j4 instanceof BigDecimal)) {
                            if (!(objM4151j4 instanceof Float)) {
                                if (objM4151j4 != null) {
                                    if (!(objM4151j4 instanceof String)) {
                                        m28888a(String.format("Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize", objM4151j4.getClass().getName()));
                                        break;
                                    } else {
                                        abstractC6655f.mo4060N0((String) objM4151j4);
                                        break;
                                    }
                                } else {
                                    abstractC6655f.mo4044C0();
                                    break;
                                }
                            } else {
                                abstractC6655f.mo4053J0(((Float) objM4151j4).floatValue());
                                break;
                            }
                        } else {
                            abstractC6655f.mo4067V0((BigDecimal) objM4151j4);
                            break;
                        }
                    } else {
                        abstractC6655f.mo4047E0(((Double) objM4151j4).doubleValue());
                        break;
                    }
                case 9:
                    abstractC6655f.mo4085n0(true);
                    break;
                case 10:
                    abstractC6655f.mo4085n0(false);
                    break;
                case 11:
                    abstractC6655f.mo4044C0();
                    break;
                case 12:
                    Object objM4151j5 = cVarM4153l.m4151j(i14);
                    if (!(objM4151j5 instanceof C1276u)) {
                        if (!(objM4151j5 instanceof InterfaceC34824m)) {
                            abstractC6655f.mo4087o0(objM4151j5);
                            break;
                        } else {
                            abstractC6655f.writeObject(objM4151j5);
                            break;
                        }
                    } else {
                        ((C1276u) objM4151j5).m3993b(abstractC6655f);
                        break;
                    }
                default:
                    throw new RuntimeException("Internal error: should never end up through this code path");
            }
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: V0 */
    public void mo4067V0(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            mo4044C0();
        } else {
            m4046D1(EnumC6659j.VALUE_NUMBER_FLOAT, bigDecimal);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: W0 */
    public void mo4068W0(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            mo4044C0();
        } else {
            m4046D1(EnumC6659j.VALUE_NUMBER_INT, bigInteger);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: Z0 */
    public void mo4069Z0(short s14) throws IOException {
        m4046D1(EnumC6659j.VALUE_NUMBER_INT, Short.valueOf(s14));
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: b1 */
    public void mo4070b1(Object obj) {
        this.f6495t = obj;
        this.f6496u = true;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: c0 */
    public int mo4071c0(C6650a c6650a, InputStream inputStream, int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // bj3.AbstractC6655f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6486k = true;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: e1 */
    public void mo4072e1(char c14) throws IOException {
        m4051H1();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: f */
    public boolean mo4073f() {
        return true;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: f1 */
    public void mo4074f1(InterfaceC6662m interfaceC6662m) throws IOException {
        m4051H1();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: g */
    public boolean mo4075g() {
        return this.f6488m;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: g1 */
    public void mo4076g1(String str) throws IOException {
        m4051H1();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: h */
    public boolean mo4077h() {
        return this.f6487l;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: h1 */
    public void mo4078h1(char[] cArr, int i14, int i15) throws IOException {
        m4051H1();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: j1 */
    public void mo4079j1(String str) throws IOException {
        m4046D1(EnumC6659j.VALUE_EMBEDDED_OBJECT, new C1276u(str));
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: k0 */
    public void mo4080k0(C6650a c6650a, byte[] bArr, int i14, int i15) throws IOException {
        byte[] bArr2 = new byte[i15];
        System.arraycopy(bArr, i14, bArr2, 0, i15);
        writeObject(bArr2);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: k1 */
    public final void mo4081k1() throws IOException {
        this.f6497v.m81358x();
        m4043B1(EnumC6659j.START_ARRAY);
        this.f6497v = this.f6497v.m81348m();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: l */
    public AbstractC6655f mo4082l(AbstractC6655f.b bVar) {
        this.f6485j = (~bVar.m28910l()) & this.f6485j;
        return this;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: m */
    public int mo4083m() {
        return this.f6485j;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: m1 */
    public void mo4084m1(Object obj) throws IOException {
        this.f6497v.m81358x();
        m4043B1(EnumC6659j.START_ARRAY);
        this.f6497v = this.f6497v.m81349n(obj);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: n0 */
    public void mo4085n0(boolean z14) throws IOException {
        m4045C1(z14 ? EnumC6659j.VALUE_TRUE : EnumC6659j.VALUE_FALSE);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: n1 */
    public void mo4086n1(Object obj, int i14) throws IOException {
        this.f6497v.m81358x();
        m4043B1(EnumC6659j.START_ARRAY);
        this.f6497v = this.f6497v.m81349n(obj);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: o0 */
    public void mo4087o0(Object obj) throws IOException {
        m4046D1(EnumC6659j.VALUE_EMBEDDED_OBJECT, obj);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: o1 */
    public final void mo4088o1() throws IOException {
        this.f6497v.m81358x();
        m4043B1(EnumC6659j.START_OBJECT);
        this.f6497v = this.f6497v.m81350o();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: p1 */
    public void mo4089p1(Object obj) throws IOException {
        this.f6497v.m81358x();
        m4043B1(EnumC6659j.START_OBJECT);
        this.f6497v = this.f6497v.m81351p(obj);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: q0 */
    public final void mo4090q0() throws IOException {
        m4101y1(EnumC6659j.END_ARRAY);
        C27363f c27363fMo4162e = this.f6497v.mo4162e();
        if (c27363fMo4162e != null) {
            this.f6497v = c27363fMo4162e;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: q1 */
    public void mo4091q1(Object obj, int i14) throws IOException {
        this.f6497v.m81358x();
        m4043B1(EnumC6659j.START_OBJECT);
        this.f6497v = this.f6497v.m81351p(obj);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: r1 */
    public void mo4093r1(InterfaceC6662m interfaceC6662m) throws IOException {
        if (interfaceC6662m == null) {
            mo4044C0();
        } else {
            m4046D1(EnumC6659j.VALUE_STRING, interfaceC6662m);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: s1 */
    public void mo4094s1(String str) throws IOException {
        if (str == null) {
            mo4044C0();
        } else {
            m4046D1(EnumC6659j.VALUE_STRING, str);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: t0 */
    public final void mo4095t0() throws IOException {
        m4101y1(EnumC6659j.END_OBJECT);
        C27363f c27363fMo4162e = this.f6497v.mo4162e();
        if (c27363fMo4162e != null) {
            this.f6497v = c27363fMo4162e;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: t1 */
    public void mo4096t1(char[] cArr, int i14, int i15) throws IOException {
        mo4094s1(new String(cArr, i14, i15));
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[TokenBuffer: ");
        AbstractC6657h abstractC6657hM4054J1 = m4054J1();
        int i14 = 0;
        boolean z14 = this.f6487l || this.f6488m;
        while (true) {
            try {
                EnumC6659j enumC6659jMo4128l1 = abstractC6657hM4054J1.mo4128l1();
                if (enumC6659jMo4128l1 == null) {
                    break;
                }
                if (z14) {
                    m4042A1(sb4);
                }
                if (i14 < 100) {
                    if (i14 > 0) {
                        sb4.append(", ");
                    }
                    sb4.append(enumC6659jMo4128l1.toString());
                    if (enumC6659jMo4128l1 == EnumC6659j.FIELD_NAME) {
                        sb4.append('(');
                        sb4.append(abstractC6657hM4054J1.mo4122f());
                        sb4.append(')');
                    }
                }
                i14++;
            } catch (IOException e14) {
                throw new IllegalStateException(e14);
            }
        }
        if (i14 >= 100) {
            sb4.append(" ... (truncated ");
            sb4.append(i14 - 100);
            sb4.append(" entries)");
        }
        sb4.append(']');
        return sb4.toString();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: v */
    public boolean mo4097v(AbstractC6655f.b bVar) {
        return (this.f6485j & bVar.m28910l()) != 0;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: v1 */
    public void mo4098v1(Object obj) {
        this.f6494s = obj;
        this.f6496u = true;
    }

    @Override // bj3.AbstractC6655f
    public void writeObject(Object obj) throws IOException {
        if (obj == null) {
            mo4044C0();
            return;
        }
        if (obj.getClass() == byte[].class || (obj instanceof C1276u)) {
            m4046D1(EnumC6659j.VALUE_EMBEDDED_OBJECT, obj);
            return;
        }
        AbstractC6660k abstractC6660k = this.f6483h;
        if (abstractC6660k == null) {
            m4046D1(EnumC6659j.VALUE_EMBEDDED_OBJECT, obj);
        } else {
            abstractC6660k.mo28964a(this, obj);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: y */
    public AbstractC6655f mo4099y(int i14, int i15) {
        this.f6485j = (i14 & i15) | (mo4083m() & (~i15));
        return this;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: y0 */
    public void mo4100y0(InterfaceC6662m interfaceC6662m) throws IOException {
        this.f6497v.m81357w(interfaceC6662m.getValue());
        m4103z1(interfaceC6662m);
    }

    /* renamed from: y1 */
    public final void m4101y1(EnumC6659j enumC6659j) {
        c cVarM4144c = this.f6492q.m4144c(this.f6493r, enumC6659j);
        if (cVarM4144c == null) {
            this.f6493r++;
        } else {
            this.f6492q = cVarM4144c;
            this.f6493r = 1;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: z0 */
    public final void mo4102z0(String str) throws IOException {
        this.f6497v.m81357w(str);
        m4103z1(str);
    }

    /* renamed from: z1 */
    public final void m4103z1(Object obj) {
        c cVarM4147f = this.f6496u ? this.f6492q.m4147f(this.f6493r, EnumC6659j.FIELD_NAME, obj, this.f6495t, this.f6494s) : this.f6492q.m4145d(this.f6493r, EnumC6659j.FIELD_NAME, obj);
        if (cVarM4147f == null) {
            this.f6493r++;
        } else {
            this.f6492q = cVarM4147f;
            this.f6493r = 1;
        }
    }

    public C1280y(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) {
        this.f6483h = abstractC6657h.mo4135v();
        this.f6484i = abstractC6657h.mo4129m0();
        c cVar = new c();
        this.f6492q = cVar;
        this.f6491p = cVar;
        this.f6493r = 0;
        this.f6487l = abstractC6657h.mo4121d();
        boolean zMo4118c = abstractC6657h.mo4118c();
        this.f6488m = zMo4118c;
        this.f6489n = this.f6487l || zMo4118c;
        this.f6490o = abstractC34818g != null ? abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) : false;
    }

    @Override // bj3.AbstractC6655f, java.io.Flushable
    public void flush() throws IOException {
    }
}
