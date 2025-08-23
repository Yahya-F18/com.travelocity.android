package bj3;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.type.C18756c;
import hj3.C32265i;
import hj3.C32273q;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: JsonGenerator.java */
/* renamed from: bj3.f */
/* loaded from: classes9.dex */
public abstract class AbstractC6655f implements Closeable, Flushable {

    /* renamed from: e */
    public static final C32265i<EnumC6664o> f34923e;

    /* renamed from: f */
    public static final C32265i<EnumC6664o> f34924f;

    /* renamed from: g */
    public static final C32265i<EnumC6664o> f34925g;

    /* renamed from: d */
    public InterfaceC6661l f34926d;

    /* compiled from: JsonGenerator.java */
    /* renamed from: bj3.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34927a;

        static {
            int[] iArr = new int[C18756c.a.values().length];
            f34927a = iArr;
            try {
                iArr[C18756c.a.PARENT_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34927a[C18756c.a.PAYLOAD_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34927a[C18756c.a.METADATA_PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34927a[C18756c.a.WRAPPER_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34927a[C18756c.a.WRAPPER_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: JsonGenerator.java */
    /* renamed from: bj3.f$b */
    public enum b {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        ESCAPE_NON_ASCII(false),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);


        /* renamed from: d */
        public final boolean f34939d;

        /* renamed from: e */
        public final int f34940e = 1 << ordinal();

        b(boolean z14) {
            this.f34939d = z14;
        }

        /* renamed from: a */
        public static int m28907a() {
            int iM28910l = 0;
            for (b bVar : values()) {
                if (bVar.m28908b()) {
                    iM28910l |= bVar.m28910l();
                }
            }
            return iM28910l;
        }

        /* renamed from: b */
        public boolean m28908b() {
            return this.f34939d;
        }

        /* renamed from: i */
        public boolean m28909i(int i14) {
            return (this.f34940e & i14) != 0;
        }

        /* renamed from: l */
        public int m28910l() {
            return this.f34940e;
        }
    }

    static {
        C32265i<EnumC6664o> c32265iM95556a = C32265i.m95556a(EnumC6664o.values());
        f34923e = c32265iM95556a;
        f34924f = c32265iM95556a.m95558c(EnumC6664o.CAN_WRITE_FORMATTED_NUMBERS);
        f34925g = c32265iM95556a.m95558c(EnumC6664o.CAN_WRITE_BINARY_NATIVELY);
    }

    @Deprecated
    /* renamed from: A */
    public abstract AbstractC6655f mo4041A(int i14);

    /* renamed from: C0 */
    public abstract void mo4044C0() throws IOException;

    /* renamed from: E0 */
    public abstract void mo4047E0(double d14) throws IOException;

    /* renamed from: I */
    public abstract AbstractC6655f mo28882I(int i14);

    /* renamed from: J */
    public AbstractC6655f m28883J(InterfaceC6661l interfaceC6661l) {
        this.f34926d = interfaceC6661l;
        return this;
    }

    /* renamed from: J0 */
    public abstract void mo4053J0(float f14) throws IOException;

    /* renamed from: K0 */
    public abstract void mo4055K0(int i14) throws IOException;

    /* renamed from: L0 */
    public abstract void mo4057L0(long j14) throws IOException;

    /* renamed from: N0 */
    public abstract void mo4060N0(String str) throws IOException;

    /* renamed from: O */
    public AbstractC6655f mo28884O(InterfaceC6662m interfaceC6662m) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: Q */
    public void m28885Q(double[] dArr, int i14, int i15) throws IOException {
        if (dArr == null) {
            throw new IllegalArgumentException("null array");
        }
        m28890c(dArr.length, i14, i15);
        mo4086n1(dArr, i15);
        int i16 = i15 + i14;
        while (i14 < i16) {
            mo4047E0(dArr[i14]);
            i14++;
        }
        mo4090q0();
    }

    /* renamed from: V0 */
    public abstract void mo4067V0(BigDecimal bigDecimal) throws IOException;

    /* renamed from: W0 */
    public abstract void mo4068W0(BigInteger bigInteger) throws IOException;

    /* renamed from: Y */
    public void m28886Y(int[] iArr, int i14, int i15) throws IOException {
        if (iArr == null) {
            throw new IllegalArgumentException("null array");
        }
        m28890c(iArr.length, i14, i15);
        mo4086n1(iArr, i15);
        int i16 = i15 + i14;
        while (i14 < i16) {
            mo4055K0(iArr[i14]);
            i14++;
        }
        mo4090q0();
    }

    /* renamed from: Z */
    public void m28887Z(long[] jArr, int i14, int i15) throws IOException {
        if (jArr == null) {
            throw new IllegalArgumentException("null array");
        }
        m28890c(jArr.length, i14, i15);
        mo4086n1(jArr, i15);
        int i16 = i15 + i14;
        while (i14 < i16) {
            mo4057L0(jArr[i14]);
            i14++;
        }
        mo4090q0();
    }

    /* renamed from: Z0 */
    public void mo4069Z0(short s14) throws IOException {
        mo4055K0(s14);
    }

    /* renamed from: a */
    public void m28888a(String str) throws JsonGenerationException {
        throw new JsonGenerationException(str, this);
    }

    /* renamed from: b */
    public final void m28889b() {
        C32273q.m95602c();
    }

    /* renamed from: b1 */
    public void mo4070b1(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    /* renamed from: c */
    public final void m28890c(int i14, int i15, int i16) {
        if (i15 < 0 || i15 + i16 > i14) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i14)));
        }
    }

    /* renamed from: c0 */
    public abstract int mo4071c0(C6650a c6650a, InputStream inputStream, int i14) throws IOException;

    /* renamed from: c1 */
    public void m28891c1(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Object Ids", this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    /* renamed from: d */
    public void m28892d(Object obj) throws IOException {
        if (obj == null) {
            mo4044C0();
            return;
        }
        if (obj instanceof String) {
            mo4094s1((String) obj);
            return;
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number instanceof Integer) {
                mo4055K0(number.intValue());
                return;
            }
            if (number instanceof Long) {
                mo4057L0(number.longValue());
                return;
            }
            if (number instanceof Double) {
                mo4047E0(number.doubleValue());
                return;
            }
            if (number instanceof Float) {
                mo4053J0(number.floatValue());
                return;
            }
            if (number instanceof Short) {
                mo4069Z0(number.shortValue());
                return;
            }
            if (number instanceof Byte) {
                mo4069Z0(number.byteValue());
                return;
            }
            if (number instanceof BigInteger) {
                mo4068W0((BigInteger) number);
                return;
            }
            if (number instanceof BigDecimal) {
                mo4067V0((BigDecimal) number);
                return;
            } else if (number instanceof AtomicInteger) {
                mo4055K0(((AtomicInteger) number).get());
                return;
            } else if (number instanceof AtomicLong) {
                mo4057L0(((AtomicLong) number).get());
                return;
            }
        } else if (obj instanceof byte[]) {
            m28897l0((byte[]) obj);
            return;
        } else if (obj instanceof Boolean) {
            mo4085n0(((Boolean) obj).booleanValue());
            return;
        } else if (obj instanceof AtomicBoolean) {
            mo4085n0(((AtomicBoolean) obj).get());
            return;
        }
        throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + obj.getClass().getName() + ")");
    }

    /* renamed from: e */
    public boolean m28894e() {
        return true;
    }

    /* renamed from: e1 */
    public abstract void mo4072e1(char c14) throws IOException;

    /* renamed from: f */
    public boolean mo4073f() {
        return false;
    }

    /* renamed from: f1 */
    public void mo4074f1(InterfaceC6662m interfaceC6662m) throws IOException {
        mo4076g1(interfaceC6662m.getValue());
    }

    public abstract void flush() throws IOException;

    /* renamed from: g */
    public boolean mo4075g() {
        return false;
    }

    /* renamed from: g1 */
    public abstract void mo4076g1(String str) throws IOException;

    /* renamed from: h */
    public boolean mo4077h() {
        return false;
    }

    /* renamed from: h1 */
    public abstract void mo4078h1(char[] cArr, int i14, int i15) throws IOException;

    /* renamed from: i0 */
    public int m28895i0(InputStream inputStream, int i14) throws IOException {
        return mo4071c0(C6651b.m28847a(), inputStream, i14);
    }

    /* renamed from: i1 */
    public void mo28896i1(InterfaceC6662m interfaceC6662m) throws IOException {
        mo4079j1(interfaceC6662m.getValue());
    }

    /* renamed from: j1 */
    public abstract void mo4079j1(String str) throws IOException;

    /* renamed from: k0 */
    public abstract void mo4080k0(C6650a c6650a, byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: k1 */
    public abstract void mo4081k1() throws IOException;

    /* renamed from: l */
    public abstract AbstractC6655f mo4082l(b bVar);

    /* renamed from: l0 */
    public void m28897l0(byte[] bArr) throws IOException {
        mo4080k0(C6651b.m28847a(), bArr, 0, bArr.length);
    }

    @Deprecated
    /* renamed from: l1 */
    public void m28898l1(int i14) throws IOException {
        mo4081k1();
    }

    /* renamed from: m */
    public abstract int mo4083m();

    /* renamed from: m0 */
    public void m28899m0(byte[] bArr, int i14, int i15) throws IOException {
        mo4080k0(C6651b.m28847a(), bArr, i14, i15);
    }

    /* renamed from: m1 */
    public void mo4084m1(Object obj) throws IOException {
        mo4081k1();
        mo28906z(obj);
    }

    /* renamed from: n0 */
    public abstract void mo4085n0(boolean z14) throws IOException;

    /* renamed from: n1 */
    public void mo4086n1(Object obj, int i14) throws IOException {
        m28898l1(i14);
        mo28906z(obj);
    }

    /* renamed from: o0 */
    public void mo4087o0(Object obj) throws IOException {
        if (obj == null) {
            mo4044C0();
        } else {
            if (obj instanceof byte[]) {
                m28897l0((byte[]) obj);
                return;
            }
            throw new JsonGenerationException("No native support for writing embedded objects of type " + obj.getClass().getName(), this);
        }
    }

    /* renamed from: o1 */
    public abstract void mo4088o1() throws IOException;

    /* renamed from: p1 */
    public void mo4089p1(Object obj) throws IOException {
        mo4088o1();
        mo28906z(obj);
    }

    /* renamed from: q0 */
    public abstract void mo4090q0() throws IOException;

    /* renamed from: q1 */
    public void mo4091q1(Object obj, int i14) throws IOException {
        mo4088o1();
        mo28906z(obj);
    }

    /* renamed from: r */
    public abstract AbstractC6658i mo4092r();

    /* renamed from: r1 */
    public abstract void mo4093r1(InterfaceC6662m interfaceC6662m) throws IOException;

    /* renamed from: s */
    public InterfaceC6661l m28900s() {
        return this.f34926d;
    }

    /* renamed from: s1 */
    public abstract void mo4094s1(String str) throws IOException;

    /* renamed from: t0 */
    public abstract void mo4095t0() throws IOException;

    /* renamed from: t1 */
    public abstract void mo4096t1(char[] cArr, int i14, int i15) throws IOException;

    /* renamed from: u1 */
    public void m28901u1(String str, String str2) throws IOException {
        mo4102z0(str);
        mo4094s1(str2);
    }

    /* renamed from: v */
    public abstract boolean mo4097v(b bVar);

    /* renamed from: v1 */
    public void mo4098v1(Object obj) throws IOException {
        throw new JsonGenerationException("No native support for writing Type Ids", this);
    }

    /* renamed from: w0 */
    public void m28902w0(long j14) throws IOException {
        mo4102z0(Long.toString(j14));
    }

    /* renamed from: w1 */
    public C18756c m28903w1(C18756c c18756c) throws IOException {
        Object obj = c18756c.f61045c;
        EnumC6659j enumC6659j = c18756c.f61048f;
        if (mo4077h()) {
            c18756c.f61049g = false;
            mo4098v1(obj);
        } else {
            String strValueOf = obj instanceof String ? (String) obj : String.valueOf(obj);
            c18756c.f61049g = true;
            C18756c.a aVar = c18756c.f61047e;
            if (enumC6659j != EnumC6659j.START_OBJECT && aVar.m49471a()) {
                aVar = C18756c.a.WRAPPER_ARRAY;
                c18756c.f61047e = aVar;
            }
            int i14 = a.f34927a[aVar.ordinal()];
            if (i14 != 1 && i14 != 2) {
                if (i14 == 3) {
                    mo4089p1(c18756c.f61043a);
                    m28901u1(c18756c.f61046d, strValueOf);
                    return c18756c;
                }
                if (i14 != 4) {
                    mo4081k1();
                    mo4094s1(strValueOf);
                } else {
                    mo4088o1();
                    mo4102z0(strValueOf);
                }
            }
        }
        if (enumC6659j == EnumC6659j.START_OBJECT) {
            mo4089p1(c18756c.f61043a);
            return c18756c;
        }
        if (enumC6659j == EnumC6659j.START_ARRAY) {
            mo4081k1();
        }
        return c18756c;
    }

    public abstract void writeObject(Object obj) throws IOException;

    /* renamed from: x1 */
    public C18756c m28905x1(C18756c c18756c) throws IOException {
        EnumC6659j enumC6659j = c18756c.f61048f;
        if (enumC6659j == EnumC6659j.START_OBJECT) {
            mo4095t0();
        } else if (enumC6659j == EnumC6659j.START_ARRAY) {
            mo4090q0();
        }
        if (c18756c.f61049g) {
            int i14 = a.f34927a[c18756c.f61047e.ordinal()];
            if (i14 == 1) {
                Object obj = c18756c.f61045c;
                m28901u1(c18756c.f61046d, obj instanceof String ? (String) obj : String.valueOf(obj));
            } else if (i14 != 2 && i14 != 3) {
                if (i14 != 5) {
                    mo4095t0();
                    return c18756c;
                }
                mo4090q0();
                return c18756c;
            }
        }
        return c18756c;
    }

    /* renamed from: y */
    public AbstractC6655f mo4099y(int i14, int i15) {
        return mo4041A((i14 & i15) | (mo4083m() & (~i15)));
    }

    /* renamed from: y0 */
    public abstract void mo4100y0(InterfaceC6662m interfaceC6662m) throws IOException;

    /* renamed from: z */
    public void mo28906z(Object obj) {
        AbstractC6658i abstractC6658iMo4092r = mo4092r();
        if (abstractC6658iMo4092r != null) {
            abstractC6658iMo4092r.mo4163i(obj);
        }
    }

    /* renamed from: z0 */
    public abstract void mo4102z0(String str) throws IOException;

    /* renamed from: d1 */
    public void m28893d1(String str) throws IOException {
    }

    /* renamed from: x */
    public AbstractC6655f m28904x(int i14, int i15) {
        return this;
    }
}
