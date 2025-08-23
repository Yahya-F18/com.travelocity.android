package bj3;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import hj3.C32265i;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: JsonParser.java */
/* renamed from: bj3.h */
/* loaded from: classes9.dex */
public abstract class AbstractC6657h implements Closeable {

    /* renamed from: e */
    public static final C32265i<EnumC6663n> f34948e = C32265i.m95556a(EnumC6663n.values());

    /* renamed from: d */
    public int f34949d;

    /* compiled from: JsonParser.java */
    /* renamed from: bj3.h$a */
    public enum a {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true);


        /* renamed from: d */
        public final boolean f34966d;

        /* renamed from: e */
        public final int f34967e = 1 << ordinal();

        a(boolean z14) {
            this.f34966d = z14;
        }

        /* renamed from: a */
        public static int m28947a() {
            int iM28950l = 0;
            for (a aVar : values()) {
                if (aVar.m28948b()) {
                    iM28950l |= aVar.m28950l();
                }
            }
            return iM28950l;
        }

        /* renamed from: b */
        public boolean m28948b() {
            return this.f34966d;
        }

        /* renamed from: i */
        public boolean m28949i(int i14) {
            return (this.f34967e & i14) != 0;
        }

        /* renamed from: l */
        public int m28950l() {
            return this.f34967e;
        }
    }

    /* compiled from: JsonParser.java */
    /* renamed from: bj3.h$b */
    public enum b {
        INT,
        LONG,
        BIG_INTEGER,
        FLOAT,
        DOUBLE,
        BIG_DECIMAL
    }

    public AbstractC6657h() {
    }

    @Deprecated
    /* renamed from: A */
    public abstract int mo28913A();

    /* renamed from: C0 */
    public Object mo4104C0() throws IOException {
        return null;
    }

    /* renamed from: E0 */
    public int mo28914E0() throws IOException {
        return mo28915J0(0);
    }

    /* renamed from: I */
    public abstract BigDecimal mo4105I() throws IOException;

    /* renamed from: J */
    public abstract double mo4106J() throws IOException;

    /* renamed from: K0 */
    public long mo28916K0() throws IOException {
        return mo28917L0(0L);
    }

    /* renamed from: N0 */
    public String mo28918N0() throws IOException {
        return mo28919V0(null);
    }

    /* renamed from: O */
    public Object mo4107O() throws IOException {
        return null;
    }

    /* renamed from: Q */
    public abstract float mo4108Q() throws IOException;

    /* renamed from: V0 */
    public abstract String mo28919V0(String str) throws IOException;

    /* renamed from: W0 */
    public abstract boolean mo28920W0();

    /* renamed from: Y */
    public abstract int mo4111Y() throws IOException;

    /* renamed from: Z */
    public abstract long mo4113Z() throws IOException;

    /* renamed from: Z0 */
    public abstract boolean mo4114Z0();

    /* renamed from: a */
    public JsonParseException m28921a(String str) {
        return new JsonParseException(this, str).m49466f(null);
    }

    /* renamed from: b */
    public void m28922b() {
        throw new UnsupportedOperationException("Operation not supported by parser of type " + getClass().getName());
    }

    /* renamed from: b1 */
    public abstract boolean mo28923b1(EnumC6659j enumC6659j);

    /* renamed from: c */
    public boolean mo4118c() {
        return false;
    }

    /* renamed from: c0 */
    public abstract b mo4119c0() throws IOException;

    /* renamed from: c1 */
    public abstract boolean mo28924c1(int i14);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    /* renamed from: d */
    public boolean mo4121d() {
        return false;
    }

    /* renamed from: d1 */
    public boolean m28925d1(a aVar) {
        return aVar.m28949i(this.f34949d);
    }

    /* renamed from: e */
    public abstract void mo28926e();

    /* renamed from: e1 */
    public boolean mo28927e1() {
        return mo28929g() == EnumC6659j.VALUE_NUMBER_INT;
    }

    /* renamed from: f */
    public String mo4122f() throws IOException {
        return mo4138y();
    }

    /* renamed from: f1 */
    public boolean mo28928f1() {
        return mo28929g() == EnumC6659j.START_ARRAY;
    }

    /* renamed from: g */
    public EnumC6659j mo28929g() {
        return mo28946z();
    }

    /* renamed from: g1 */
    public boolean mo28930g1() {
        return mo28929g() == EnumC6659j.START_OBJECT;
    }

    /* renamed from: h */
    public int mo28931h() {
        return mo28913A();
    }

    /* renamed from: h1 */
    public boolean mo4123h1() throws IOException {
        return false;
    }

    /* renamed from: i0 */
    public abstract Number mo4124i0() throws IOException;

    /* renamed from: i1 */
    public String mo4125i1() throws IOException {
        if (mo4128l1() == EnumC6659j.FIELD_NAME) {
            return mo4138y();
        }
        return null;
    }

    /* renamed from: j1 */
    public int mo28932j1(int i14) throws IOException {
        return mo4128l1() == EnumC6659j.VALUE_NUMBER_INT ? mo4111Y() : i14;
    }

    /* renamed from: k0 */
    public Number mo28933k0() throws IOException {
        return mo4124i0();
    }

    /* renamed from: k1 */
    public String mo28934k1() throws IOException {
        if (mo4128l1() == EnumC6659j.VALUE_STRING) {
            return mo4132q0();
        }
        return null;
    }

    /* renamed from: l */
    public abstract BigInteger mo4126l() throws IOException;

    /* renamed from: l0 */
    public Object mo4127l0() throws IOException {
        return null;
    }

    /* renamed from: l1 */
    public abstract EnumC6659j mo4128l1() throws IOException;

    /* renamed from: m */
    public byte[] m28935m() throws IOException {
        return mo4133r(C6651b.m28847a());
    }

    /* renamed from: m0 */
    public abstract AbstractC6658i mo4129m0();

    /* renamed from: m1 */
    public abstract EnumC6659j mo28936m1() throws IOException;

    /* renamed from: n0 */
    public C32265i<EnumC6663n> mo4130n0() {
        return f34948e;
    }

    /* renamed from: o0 */
    public short mo28938o0() throws IOException {
        int iMo4111Y = mo4111Y();
        if (iMo4111Y < -32768 || iMo4111Y > 32767) {
            throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of Java short", mo4132q0()), EnumC6659j.VALUE_NUMBER_INT, Short.TYPE);
        }
        return (short) iMo4111Y;
    }

    /* renamed from: o1 */
    public AbstractC6657h mo28939o1(int i14, int i15) {
        return mo28943s1((i14 & i15) | (this.f34949d & (~i15)));
    }

    /* renamed from: p1 */
    public int mo4131p1(C6650a c6650a, OutputStream outputStream) throws IOException {
        m28922b();
        return 0;
    }

    /* renamed from: q0 */
    public abstract String mo4132q0() throws IOException;

    /* renamed from: q1 */
    public boolean mo28940q1() {
        return false;
    }

    /* renamed from: r */
    public abstract byte[] mo4133r(C6650a c6650a) throws IOException;

    /* renamed from: r1 */
    public void mo28941r1(Object obj) {
        AbstractC6658i abstractC6658iMo4129m0 = mo4129m0();
        if (abstractC6658iMo4129m0 != null) {
            abstractC6658iMo4129m0.mo4163i(obj);
        }
    }

    /* renamed from: s */
    public byte mo28942s() throws IOException {
        int iMo4111Y = mo4111Y();
        if (iMo4111Y < -128 || iMo4111Y > 255) {
            throw new InputCoercionException(this, String.format("Numeric value (%s) out of range of Java byte", mo4132q0()), EnumC6659j.VALUE_NUMBER_INT, Byte.TYPE);
        }
        return (byte) iMo4111Y;
    }

    @Deprecated
    /* renamed from: s1 */
    public AbstractC6657h mo28943s1(int i14) {
        this.f34949d = i14;
        return this;
    }

    /* renamed from: t0 */
    public abstract char[] mo4134t0() throws IOException;

    /* renamed from: t1 */
    public void mo28944t1(InterfaceC6652c interfaceC6652c) {
        throw new UnsupportedOperationException("Parser of type " + getClass().getName() + " does not support schema of type '" + interfaceC6652c.m28849a() + "'");
    }

    /* renamed from: u1 */
    public abstract AbstractC6657h mo28945u1() throws IOException;

    /* renamed from: v */
    public abstract AbstractC6660k mo4135v();

    /* renamed from: w0 */
    public abstract int mo4136w0() throws IOException;

    /* renamed from: x */
    public abstract C6656g mo4137x();

    /* renamed from: y */
    public abstract String mo4138y() throws IOException;

    /* renamed from: y0 */
    public abstract int mo4139y0() throws IOException;

    /* renamed from: z */
    public abstract EnumC6659j mo28946z();

    /* renamed from: z0 */
    public abstract C6656g mo4141z0();

    public AbstractC6657h(int i14) {
        this.f34949d = i14;
    }

    /* renamed from: J0 */
    public int mo28915J0(int i14) throws IOException {
        return i14;
    }

    /* renamed from: L0 */
    public long mo28917L0(long j14) throws IOException {
        return j14;
    }

    /* renamed from: n1 */
    public AbstractC6657h mo28937n1(int i14, int i15) {
        return this;
    }
}
