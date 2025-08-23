package cj3;

import bj3.AbstractC6657h;
import bj3.C6650a;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import ej3.C24963d;
import ej3.C24964e;
import ej3.C24967h;
import fj3.C27359b;
import fj3.C27361d;
import hj3.C32259c;
import hj3.C32265i;
import hj3.C32271o;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* compiled from: ParserBase.java */
/* renamed from: cj3.b */
/* loaded from: classes9.dex */
public abstract class AbstractC8292b extends AbstractC8293c {

    /* renamed from: S */
    public static final C32265i<EnumC6663n> f42529S = AbstractC6657h.f34948e;

    /* renamed from: A */
    public int f42530A;

    /* renamed from: B */
    public C27361d f42531B;

    /* renamed from: C */
    public EnumC6659j f42532C;

    /* renamed from: D */
    public final C32271o f42533D;

    /* renamed from: E */
    public char[] f42534E;

    /* renamed from: F */
    public boolean f42535F;

    /* renamed from: G */
    public C32259c f42536G;

    /* renamed from: H */
    public byte[] f42537H;

    /* renamed from: I */
    public int f42538I;

    /* renamed from: J */
    public int f42539J;

    /* renamed from: K */
    public long f42540K;

    /* renamed from: L */
    public double f42541L;

    /* renamed from: M */
    public BigInteger f42542M;

    /* renamed from: N */
    public BigDecimal f42543N;

    /* renamed from: O */
    public boolean f42544O;

    /* renamed from: P */
    public int f42545P;

    /* renamed from: Q */
    public int f42546Q;

    /* renamed from: R */
    public int f42547R;

    /* renamed from: r */
    public final C24964e f42548r;

    /* renamed from: s */
    public boolean f42549s;

    /* renamed from: t */
    public int f42550t;

    /* renamed from: u */
    public int f42551u;

    /* renamed from: v */
    public long f42552v;

    /* renamed from: w */
    public int f42553w;

    /* renamed from: x */
    public int f42554x;

    /* renamed from: y */
    public long f42555y;

    /* renamed from: z */
    public int f42556z;

    public AbstractC8292b(C24964e c24964e, int i14) {
        super(i14);
        this.f42553w = 1;
        this.f42556z = 1;
        this.f42538I = 0;
        this.f42548r = c24964e;
        this.f42533D = c24964e.m74171k();
        this.f42531B = C27361d.m81332o(AbstractC6657h.a.STRICT_DUPLICATE_DETECTION.m28949i(i14) ? C27359b.m81325f(this) : null);
    }

    /* renamed from: w2 */
    public static int[] m33995w2(int[] iArr, int i14) {
        return iArr == null ? new int[i14] : Arrays.copyOf(iArr, iArr.length + i14);
    }

    /* renamed from: A2 */
    public final EnumC6659j m33996A2(String str, double d14) {
        this.f42533D.m95595y(str);
        this.f42541L = d14;
        this.f42538I = 8;
        return EnumC6659j.VALUE_NUMBER_FLOAT;
    }

    /* renamed from: B2 */
    public final EnumC6659j m33997B2(boolean z14, int i14, int i15, int i16) {
        this.f42544O = z14;
        this.f42545P = i14;
        this.f42546Q = i15;
        this.f42547R = i16;
        this.f42538I = 0;
        return EnumC6659j.VALUE_NUMBER_FLOAT;
    }

    /* renamed from: C2 */
    public final EnumC6659j m33998C2(boolean z14, int i14) {
        this.f42544O = z14;
        this.f42545P = i14;
        this.f42546Q = 0;
        this.f42547R = 0;
        this.f42538I = 0;
        return EnumC6659j.VALUE_NUMBER_INT;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: I */
    public BigDecimal mo4105I() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 16) == 0) {
            if (i14 == 0) {
                m34010h2(16);
            }
            if ((this.f42538I & 16) == 0) {
                m34019q2();
            }
        }
        return this.f42543N;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: J */
    public double mo4106J() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 8) == 0) {
            if (i14 == 0) {
                m34010h2(8);
            }
            if ((this.f42538I & 8) == 0) {
                m34021s2();
            }
        }
        return this.f42541L;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Q */
    public float mo4108Q() throws IOException {
        return (float) mo4106J();
    }

    /* renamed from: W1 */
    public void m33999W1(int i14, int i15) {
        int iM28950l = AbstractC6657h.a.STRICT_DUPLICATE_DETECTION.m28950l();
        if ((i15 & iM28950l) == 0 || (i14 & iM28950l) == 0) {
            return;
        }
        if (this.f42531B.m81338q() == null) {
            this.f42531B = this.f42531B.m81343v(C27359b.m81325f(this));
        } else {
            this.f42531B = this.f42531B.m81343v(null);
        }
    }

    /* renamed from: X1 */
    public abstract void mo34000X1() throws IOException;

    @Override // bj3.AbstractC6657h
    /* renamed from: Y */
    public int mo4111Y() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 1) == 0) {
            if (i14 == 0) {
                return m34009g2();
            }
            if ((i14 & 1) == 0) {
                m34022t2();
            }
        }
        return this.f42539J;
    }

    /* renamed from: Y1 */
    public C24963d m34001Y1() {
        return AbstractC6657h.a.INCLUDE_SOURCE_IN_LOCATION.m28949i(this.f34949d) ? this.f42548r.m74172l() : C24963d.m74147r();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Z */
    public long mo4113Z() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 2) == 0) {
            if (i14 == 0) {
                m34010h2(2);
            }
            if ((this.f42538I & 2) == 0) {
                m34023u2();
            }
        }
        return this.f42540K;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: Z0 */
    public boolean mo4114Z0() {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.VALUE_STRING) {
            return true;
        }
        if (enumC6659j == EnumC6659j.FIELD_NAME) {
            return this.f42535F;
        }
        return false;
    }

    /* renamed from: Z1 */
    public final int m34002Z1(C6650a c6650a, char c14, int i14) throws IOException {
        if (c14 != '\\') {
            throw m34025x2(c6650a, c14, i14);
        }
        char cMo34004b2 = mo34004b2();
        if (cMo34004b2 <= ' ' && i14 == 0) {
            return -1;
        }
        int iM28828g = c6650a.m28828g(cMo34004b2);
        if (iM28828g >= 0 || (iM28828g == -2 && i14 >= 2)) {
            return iM28828g;
        }
        throw m34025x2(c6650a, cMo34004b2, i14);
    }

    /* renamed from: a2 */
    public final int m34003a2(C6650a c6650a, int i14, int i15) throws IOException {
        if (i14 != 92) {
            throw m34025x2(c6650a, i14, i15);
        }
        char cMo34004b2 = mo34004b2();
        if (cMo34004b2 <= ' ' && i15 == 0) {
            return -1;
        }
        int iM28829h = c6650a.m28829h(cMo34004b2);
        if (iM28829h >= 0 || iM28829h == -2) {
            return iM28829h;
        }
        throw m34025x2(c6650a, cMo34004b2, i15);
    }

    /* renamed from: b2 */
    public abstract char mo34004b2() throws IOException;

    @Override // bj3.AbstractC6657h
    /* renamed from: c0 */
    public AbstractC6657h.b mo4119c0() throws IOException {
        if (this.f42538I == 0) {
            m34010h2(0);
        }
        if (this.f42567f != EnumC6659j.VALUE_NUMBER_INT) {
            return (this.f42538I & 16) != 0 ? AbstractC6657h.b.BIG_DECIMAL : AbstractC6657h.b.DOUBLE;
        }
        int i14 = this.f42538I;
        return (i14 & 1) != 0 ? AbstractC6657h.b.INT : (i14 & 2) != 0 ? AbstractC6657h.b.LONG : AbstractC6657h.b.BIG_INTEGER;
    }

    /* renamed from: c2 */
    public final int m34005c2() throws JsonParseException {
        mo4140y1();
        return -1;
    }

    @Override // bj3.AbstractC6657h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f42549s) {
            return;
        }
        this.f42550t = Math.max(this.f42550t, this.f42551u);
        this.f42549s = true;
        try {
            mo34000X1();
        } finally {
            mo34013k2();
        }
    }

    /* renamed from: d2 */
    public C32259c m34006d2() {
        C32259c c32259c = this.f42536G;
        if (c32259c == null) {
            this.f42536G = new C32259c();
        } else {
            c32259c.m95547m();
        }
        return this.f42536G;
    }

    /* renamed from: e2 */
    public void m34007e2(C6650a c6650a) throws IOException {
        m34031C1(c6650a.m28841u());
    }

    /* renamed from: f2 */
    public char m34008f2(char c14) throws JsonProcessingException {
        if (m28925d1(AbstractC6657h.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER) || (c14 == '\'' && m28925d1(AbstractC6657h.a.ALLOW_SINGLE_QUOTES))) {
            return c14;
        }
        m34031C1("Unrecognized character escape " + AbstractC8293c.m34028x1(c14));
        return c14;
    }

    /* renamed from: g2 */
    public int m34009g2() throws IOException {
        if (this.f42549s) {
            m34031C1("Internal error: _parseNumericValue called when parser instance closed");
        }
        if (this.f42567f != EnumC6659j.VALUE_NUMBER_INT || this.f42545P > 9) {
            m34010h2(1);
            if ((this.f42538I & 1) == 0) {
                m34022t2();
            }
            return this.f42539J;
        }
        int iM95581j = this.f42533D.m95581j(this.f42544O);
        this.f42539J = iM95581j;
        this.f42538I = 1;
        return iM95581j;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: h1 */
    public boolean mo4123h1() {
        if (this.f42567f != EnumC6659j.VALUE_NUMBER_FLOAT || (this.f42538I & 8) == 0) {
            return false;
        }
        double d14 = this.f42541L;
        return Double.isNaN(d14) || Double.isInfinite(d14);
    }

    /* renamed from: h2 */
    public void m34010h2(int i14) throws IOException {
        if (this.f42549s) {
            m34031C1("Internal error: _parseNumericValue called when parser instance closed");
        }
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_NUMBER_INT) {
            if (enumC6659j == EnumC6659j.VALUE_NUMBER_FLOAT) {
                m34011i2(i14);
                return;
            } else {
                m34032D1("Current token (%s) not numeric, can not use numeric value accessors", enumC6659j);
                return;
            }
        }
        int i15 = this.f42545P;
        if (i15 <= 9) {
            this.f42539J = this.f42533D.m95581j(this.f42544O);
            this.f42538I = 1;
            return;
        }
        if (i15 > 18) {
            m34012j2(i14);
            return;
        }
        long jM95582k = this.f42533D.m95582k(this.f42544O);
        if (i15 == 10) {
            if (this.f42544O) {
                if (jM95582k >= -2147483648L) {
                    this.f42539J = (int) jM95582k;
                    this.f42538I = 1;
                    return;
                }
            } else if (jM95582k <= 2147483647L) {
                this.f42539J = (int) jM95582k;
                this.f42538I = 1;
                return;
            }
        }
        this.f42540K = jM95582k;
        this.f42538I = 2;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: i0 */
    public Number mo4124i0() throws IOException {
        if (this.f42538I == 0) {
            m34010h2(0);
        }
        if (this.f42567f == EnumC6659j.VALUE_NUMBER_INT) {
            int i14 = this.f42538I;
            if ((i14 & 1) != 0) {
                return Integer.valueOf(this.f42539J);
            }
            if ((i14 & 2) != 0) {
                return Long.valueOf(this.f42540K);
            }
            if ((i14 & 4) != 0) {
                return this.f42542M;
            }
            m34040L1();
        }
        int i15 = this.f42538I;
        if ((i15 & 16) != 0) {
            return this.f42543N;
        }
        if ((i15 & 8) == 0) {
            m34040L1();
        }
        return Double.valueOf(this.f42541L);
    }

    /* renamed from: i2 */
    public final void m34011i2(int i14) throws IOException {
        try {
            if (i14 == 16) {
                this.f42543N = this.f42533D.m95579h();
                this.f42538I = 16;
            } else {
                this.f42541L = this.f42533D.m95580i();
                this.f42538I = 8;
            }
        } catch (NumberFormatException e14) {
            m34042N1("Malformed numeric value (" + m34030B1(this.f42533D.m95583l()) + ")", e14);
        }
    }

    /* renamed from: j2 */
    public final void m34012j2(int i14) throws IOException {
        String strM95583l = this.f42533D.m95583l();
        try {
            int i15 = this.f42545P;
            char[] cArrM95590t = this.f42533D.m95590t();
            int iM95591u = this.f42533D.m95591u();
            boolean z14 = this.f42544O;
            if (z14) {
                iM95591u++;
            }
            if (C24967h.m74197b(cArrM95590t, iM95591u, i15, z14)) {
                this.f42540K = Long.parseLong(strM95583l);
                this.f42538I = 2;
                return;
            }
            if (i14 == 1 || i14 == 2) {
                m34015m2(i14, strM95583l);
            }
            if (i14 != 8 && i14 != 32) {
                this.f42542M = new BigInteger(strM95583l);
                this.f42538I = 4;
                return;
            }
            this.f42541L = C24967h.m74203h(strM95583l);
            this.f42538I = 8;
        } catch (NumberFormatException e14) {
            m34042N1("Malformed numeric value (" + m34030B1(strM95583l) + ")", e14);
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: k0 */
    public Number mo28933k0() throws IOException {
        if (this.f42567f == EnumC6659j.VALUE_NUMBER_INT) {
            if (this.f42538I == 0) {
                m34010h2(0);
            }
            int i14 = this.f42538I;
            if ((i14 & 1) != 0) {
                return Integer.valueOf(this.f42539J);
            }
            if ((i14 & 2) != 0) {
                return Long.valueOf(this.f42540K);
            }
            if ((i14 & 4) != 0) {
                return this.f42542M;
            }
            m34040L1();
        }
        if (this.f42538I == 0) {
            m34010h2(16);
        }
        int i15 = this.f42538I;
        if ((i15 & 16) != 0) {
            return this.f42543N;
        }
        if ((i15 & 8) == 0) {
            m34040L1();
        }
        return Double.valueOf(this.f42541L);
    }

    /* renamed from: k2 */
    public void mo34013k2() throws IOException {
        this.f42533D.m95592v();
        char[] cArr = this.f42534E;
        if (cArr != null) {
            this.f42534E = null;
            this.f42548r.m74177q(cArr);
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: l */
    public BigInteger mo4126l() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 4) == 0) {
            if (i14 == 0) {
                m34010h2(4);
            }
            if ((this.f42538I & 4) == 0) {
                m34020r2();
            }
        }
        return this.f42542M;
    }

    /* renamed from: l2 */
    public void m34014l2(int i14, char c14) throws JsonParseException {
        C27361d c27361dMo4129m0 = mo4129m0();
        m34031C1(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i14), Character.valueOf(c14), c27361dMo4129m0.m28956j(), c27361dMo4129m0.m81342u(m34001Y1())));
    }

    /* renamed from: m2 */
    public void m34015m2(int i14, String str) throws IOException {
        if (i14 == 1) {
            m34045Q1(str);
        } else {
            m34048T1(str);
        }
    }

    /* renamed from: n2 */
    public void m34016n2(int i14, String str) throws JsonParseException {
        if (!m28925d1(AbstractC6657h.a.ALLOW_UNQUOTED_CONTROL_CHARS) || i14 > 32) {
            m34031C1("Illegal unquoted character (" + AbstractC8293c.m34028x1((char) i14) + "): has to be escaped using backslash to be included in " + str);
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: o1 */
    public AbstractC6657h mo28939o1(int i14, int i15) {
        int i16 = this.f34949d;
        int i17 = (i14 & i15) | ((~i15) & i16);
        int i18 = i16 ^ i17;
        if (i18 != 0) {
            this.f34949d = i17;
            m33999W1(i17, i18);
        }
        return this;
    }

    /* renamed from: o2 */
    public String m34017o2() throws IOException {
        return m34018p2();
    }

    /* renamed from: p2 */
    public String m34018p2() throws IOException {
        return m28925d1(AbstractC6657h.a.ALLOW_NON_NUMERIC_NUMBERS) ? "(JSON String, Number (or 'NaN'/'INF'/'+INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    /* renamed from: q2 */
    public void m34019q2() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 8) != 0) {
            this.f42543N = C24967h.m74200e(mo4132q0());
        } else if ((i14 & 4) != 0) {
            this.f42543N = new BigDecimal(this.f42542M);
        } else if ((i14 & 2) != 0) {
            this.f42543N = BigDecimal.valueOf(this.f42540K);
        } else if ((i14 & 1) != 0) {
            this.f42543N = BigDecimal.valueOf(this.f42539J);
        } else {
            m34040L1();
        }
        this.f42538I |= 16;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: r1 */
    public void mo28941r1(Object obj) {
        this.f42531B.mo4163i(obj);
    }

    /* renamed from: r2 */
    public void m34020r2() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 16) != 0) {
            this.f42542M = this.f42543N.toBigInteger();
        } else if ((i14 & 2) != 0) {
            this.f42542M = BigInteger.valueOf(this.f42540K);
        } else if ((i14 & 1) != 0) {
            this.f42542M = BigInteger.valueOf(this.f42539J);
        } else if ((i14 & 8) != 0) {
            this.f42542M = BigDecimal.valueOf(this.f42541L).toBigInteger();
        } else {
            m34040L1();
        }
        this.f42538I |= 4;
    }

    @Override // bj3.AbstractC6657h
    @Deprecated
    /* renamed from: s1 */
    public AbstractC6657h mo28943s1(int i14) {
        int i15 = this.f34949d ^ i14;
        if (i15 != 0) {
            this.f34949d = i14;
            m33999W1(i14, i15);
        }
        return this;
    }

    /* renamed from: s2 */
    public void m34021s2() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 16) != 0) {
            this.f42541L = this.f42543N.doubleValue();
        } else if ((i14 & 4) != 0) {
            this.f42541L = this.f42542M.doubleValue();
        } else if ((i14 & 2) != 0) {
            this.f42541L = this.f42540K;
        } else if ((i14 & 1) != 0) {
            this.f42541L = this.f42539J;
        } else {
            m34040L1();
        }
        this.f42538I |= 8;
    }

    /* renamed from: t2 */
    public void m34022t2() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 2) != 0) {
            long j14 = this.f42540K;
            int i15 = (int) j14;
            if (i15 != j14) {
                m34046R1(mo4132q0(), mo28929g());
            }
            this.f42539J = i15;
        } else if ((i14 & 4) != 0) {
            if (AbstractC8293c.f42559j.compareTo(this.f42542M) > 0 || AbstractC8293c.f42560k.compareTo(this.f42542M) < 0) {
                m34044P1();
            }
            this.f42539J = this.f42542M.intValue();
        } else if ((i14 & 8) != 0) {
            double d14 = this.f42541L;
            if (d14 < -2.147483648E9d || d14 > 2.147483647E9d) {
                m34044P1();
            }
            this.f42539J = (int) this.f42541L;
        } else if ((i14 & 16) != 0) {
            if (AbstractC8293c.f42565p.compareTo(this.f42543N) > 0 || AbstractC8293c.f42566q.compareTo(this.f42543N) < 0) {
                m34044P1();
            }
            this.f42539J = this.f42543N.intValue();
        } else {
            m34040L1();
        }
        this.f42538I |= 1;
    }

    /* renamed from: u2 */
    public void m34023u2() throws IOException {
        int i14 = this.f42538I;
        if ((i14 & 1) != 0) {
            this.f42540K = this.f42539J;
        } else if ((i14 & 4) != 0) {
            if (AbstractC8293c.f42561l.compareTo(this.f42542M) > 0 || AbstractC8293c.f42562m.compareTo(this.f42542M) < 0) {
                m34047S1();
            }
            this.f42540K = this.f42542M.longValue();
        } else if ((i14 & 8) != 0) {
            double d14 = this.f42541L;
            if (d14 < -9.223372036854776E18d || d14 > 9.223372036854776E18d) {
                m34047S1();
            }
            this.f42540K = (long) this.f42541L;
        } else if ((i14 & 16) != 0) {
            if (AbstractC8293c.f42563n.compareTo(this.f42543N) > 0 || AbstractC8293c.f42564o.compareTo(this.f42543N) < 0) {
                m34047S1();
            }
            this.f42540K = this.f42543N.longValue();
        } else {
            m34040L1();
        }
        this.f42538I |= 2;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: v2, reason: merged with bridge method [inline-methods] */
    public C27361d mo4129m0() {
        return this.f42531B;
    }

    /* renamed from: x2 */
    public IllegalArgumentException m34025x2(C6650a c6650a, int i14, int i15) throws IllegalArgumentException {
        return m34026y2(c6650a, i14, i15, null);
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: y */
    public String mo4138y() throws IOException {
        C27361d c27361dMo4162e;
        EnumC6659j enumC6659j = this.f42567f;
        return ((enumC6659j == EnumC6659j.START_OBJECT || enumC6659j == EnumC6659j.START_ARRAY) && (c27361dMo4162e = this.f42531B.mo4162e()) != null) ? c27361dMo4162e.mo4160b() : this.f42531B.mo4160b();
    }

    @Override // cj3.AbstractC8293c
    /* renamed from: y1 */
    public void mo4140y1() throws JsonParseException {
        if (this.f42531B.m28955h()) {
            return;
        }
        m34036H1(String.format(": expected close marker for %s (start marker at %s)", this.f42531B.m28953f() ? "Array" : "Object", this.f42531B.m81342u(m34001Y1())), null);
    }

    /* renamed from: y2 */
    public IllegalArgumentException m34026y2(C6650a c6650a, int i14, int i15, String str) throws IllegalArgumentException {
        String str2;
        if (i14 <= 32) {
            str2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", Integer.toHexString(i14), Integer.valueOf(i15 + 1));
        } else if (c6650a.m28846z(i14)) {
            str2 = "Unexpected padding character ('" + c6650a.m28840t() + "') as character #" + (i15 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(i14) || Character.isISOControl(i14)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(i14) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + ((char) i14) + "' (code 0x" + Integer.toHexString(i14) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        return new IllegalArgumentException(str2);
    }

    /* renamed from: z2 */
    public final EnumC6659j m34027z2(boolean z14, int i14, int i15, int i16) {
        return (i15 >= 1 || i16 >= 1) ? m33997B2(z14, i14, i15, i16) : m33998C2(z14, i14);
    }
}
