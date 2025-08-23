package cj3;

import bj3.AbstractC6657h;
import bj3.C6650a;
import bj3.EnumC6659j;
import com.expedia.flights.shared.FlightsConstants;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.exc.InputCoercionException;
import com.fasterxml.jackson.core.p153io.JsonEOFException;
import ej3.C24967h;
import hj3.C32259c;
import hj3.C32273q;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: ParserMinimalBase.java */
/* renamed from: cj3.c */
/* loaded from: classes9.dex */
public abstract class AbstractC8293c extends AbstractC6657h {

    /* renamed from: h */
    public static final byte[] f42557h = new byte[0];

    /* renamed from: i */
    public static final int[] f42558i = new int[0];

    /* renamed from: j */
    public static final BigInteger f42559j;

    /* renamed from: k */
    public static final BigInteger f42560k;

    /* renamed from: l */
    public static final BigInteger f42561l;

    /* renamed from: m */
    public static final BigInteger f42562m;

    /* renamed from: n */
    public static final BigDecimal f42563n;

    /* renamed from: o */
    public static final BigDecimal f42564o;

    /* renamed from: p */
    public static final BigDecimal f42565p;

    /* renamed from: q */
    public static final BigDecimal f42566q;

    /* renamed from: f */
    public EnumC6659j f42567f;

    /* renamed from: g */
    public EnumC6659j f42568g;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        f42559j = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        f42560k = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        f42561l = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        f42562m = bigIntegerValueOf4;
        f42563n = new BigDecimal(bigIntegerValueOf3);
        f42564o = new BigDecimal(bigIntegerValueOf4);
        f42565p = new BigDecimal(bigIntegerValueOf);
        f42566q = new BigDecimal(bigIntegerValueOf2);
    }

    public AbstractC8293c(int i14) {
        super(i14);
    }

    /* renamed from: x1 */
    public static final String m34028x1(int i14) {
        char c14 = (char) i14;
        if (Character.isISOControl(c14)) {
            return "(CTRL-CHAR, code " + i14 + ")";
        }
        if (i14 <= 255) {
            return "'" + c14 + "' (code " + i14 + ")";
        }
        return "'" + c14 + "' (code " + i14 + " / 0x" + Integer.toHexString(i14) + ")";
    }

    @Override // bj3.AbstractC6657h
    @Deprecated
    /* renamed from: A */
    public int mo28913A() {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == null) {
            return 0;
        }
        return enumC6659j.m28959i();
    }

    /* renamed from: A1 */
    public String m34029A1(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith(FlightsConstants.MINUS_OPERATOR)) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    /* renamed from: B1 */
    public String m34030B1(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith(FlightsConstants.MINUS_OPERATOR)) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    /* renamed from: C1 */
    public final void m34031C1(String str) throws JsonParseException {
        throw m28921a(str);
    }

    /* renamed from: D1 */
    public final void m34032D1(String str, Object obj) throws JsonParseException {
        throw m28921a(String.format(str, obj));
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: E0 */
    public int mo28914E0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        return (enumC6659j == EnumC6659j.VALUE_NUMBER_INT || enumC6659j == EnumC6659j.VALUE_NUMBER_FLOAT) ? mo4111Y() : mo28915J0(0);
    }

    /* renamed from: E1 */
    public final void m34033E1(String str, Object obj, Object obj2) throws JsonParseException {
        throw m28921a(String.format(str, obj, obj2));
    }

    /* renamed from: F1 */
    public void m34034F1(String str, EnumC6659j enumC6659j, Class<?> cls) throws InputCoercionException {
        throw new InputCoercionException(this, str, enumC6659j, cls);
    }

    /* renamed from: G1 */
    public void m34035G1() throws JsonParseException {
        m34036H1(" in " + this.f42567f, this.f42567f);
    }

    /* renamed from: H1 */
    public void m34036H1(String str, EnumC6659j enumC6659j) throws JsonParseException {
        throw new JsonEOFException(this, enumC6659j, "Unexpected end-of-input" + str);
    }

    /* renamed from: I1 */
    public void m34037I1(EnumC6659j enumC6659j) throws JsonParseException {
        m34036H1(enumC6659j == EnumC6659j.VALUE_STRING ? " in a String value" : (enumC6659j == EnumC6659j.VALUE_NUMBER_INT || enumC6659j == EnumC6659j.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value", enumC6659j);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: J0 */
    public int mo28915J0(int i14) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.VALUE_NUMBER_INT || enumC6659j == EnumC6659j.VALUE_NUMBER_FLOAT) {
            return mo4111Y();
        }
        if (enumC6659j != null) {
            int iM28959i = enumC6659j.m28959i();
            if (iM28959i == 6) {
                String strMo4132q0 = mo4132q0();
                if (m34053z1(strMo4132q0)) {
                    return 0;
                }
                return C24967h.m74198c(strMo4132q0, i14);
            }
            switch (iM28959i) {
                case 9:
                    return 1;
                case 10:
                case 11:
                    return 0;
                case 12:
                    Object objMo4107O = mo4107O();
                    if (objMo4107O instanceof Number) {
                        return ((Number) objMo4107O).intValue();
                    }
                default:
                    return i14;
            }
        }
        return i14;
    }

    /* renamed from: J1 */
    public void m34038J1(int i14) throws JsonParseException {
        m34039K1(i14, "Expected space separating root-level values");
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: K0 */
    public long mo28916K0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        return (enumC6659j == EnumC6659j.VALUE_NUMBER_INT || enumC6659j == EnumC6659j.VALUE_NUMBER_FLOAT) ? mo4113Z() : mo28917L0(0L);
    }

    /* renamed from: K1 */
    public void m34039K1(int i14, String str) throws JsonParseException {
        if (i14 < 0) {
            m34035G1();
        }
        String str2 = String.format("Unexpected character (%s)", m34028x1(i14));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        m34031C1(str2);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: L0 */
    public long mo28917L0(long j14) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.VALUE_NUMBER_INT || enumC6659j == EnumC6659j.VALUE_NUMBER_FLOAT) {
            return mo4113Z();
        }
        if (enumC6659j != null) {
            int iM28959i = enumC6659j.m28959i();
            if (iM28959i == 6) {
                String strMo4132q0 = mo4132q0();
                if (m34053z1(strMo4132q0)) {
                    return 0L;
                }
                return C24967h.m74199d(strMo4132q0, j14);
            }
            switch (iM28959i) {
                case 9:
                    return 1L;
                case 10:
                case 11:
                    return 0L;
                case 12:
                    Object objMo4107O = mo4107O();
                    if (objMo4107O instanceof Number) {
                        return ((Number) objMo4107O).longValue();
                    }
                default:
                    return j14;
            }
        }
        return j14;
    }

    /* renamed from: L1 */
    public final void m34040L1() {
        C32273q.m95602c();
    }

    /* renamed from: M1 */
    public void m34041M1(int i14) throws JsonParseException {
        m34031C1("Illegal character (" + m34028x1((char) i14) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: N0 */
    public String mo28918N0() throws IOException {
        return mo28919V0(null);
    }

    /* renamed from: N1 */
    public final void m34042N1(String str, Throwable th4) throws JsonParseException {
        throw m34051v1(str, th4);
    }

    /* renamed from: O1 */
    public void m34043O1(String str) throws JsonParseException {
        m34031C1("Invalid numeric value: " + str);
    }

    /* renamed from: P1 */
    public void m34044P1() throws IOException {
        m34045Q1(mo4132q0());
    }

    /* renamed from: Q1 */
    public void m34045Q1(String str) throws IOException {
        m34046R1(str, mo28929g());
    }

    /* renamed from: R1 */
    public void m34046R1(String str, EnumC6659j enumC6659j) throws IOException {
        m34034F1(String.format("Numeric value (%s) out of range of int (%d - %s)", m34029A1(str), Integer.MIN_VALUE, Integer.MAX_VALUE), enumC6659j, Integer.TYPE);
    }

    /* renamed from: S1 */
    public void m34047S1() throws IOException {
        m34048T1(mo4132q0());
    }

    /* renamed from: T1 */
    public void m34048T1(String str) throws IOException {
        m34049U1(str, mo28929g());
    }

    /* renamed from: U1 */
    public void m34049U1(String str, EnumC6659j enumC6659j) throws IOException {
        m34034F1(String.format("Numeric value (%s) out of range of long (%d - %s)", m34029A1(str), Long.MIN_VALUE, Long.MAX_VALUE), enumC6659j, Long.TYPE);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: V0 */
    public String mo28919V0(String str) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        return enumC6659j == EnumC6659j.VALUE_STRING ? mo4132q0() : enumC6659j == EnumC6659j.FIELD_NAME ? mo4138y() : (enumC6659j == null || enumC6659j == EnumC6659j.VALUE_NULL || !enumC6659j.m28961m()) ? str : mo4132q0();
    }

    /* renamed from: V1 */
    public void m34050V1(int i14, String str) throws JsonParseException {
        String str2 = String.format("Unexpected character (%s) in numeric value", m34028x1(i14));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        m34031C1(str2);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: W0 */
    public boolean mo28920W0() {
        return this.f42567f != null;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: b1 */
    public boolean mo28923b1(EnumC6659j enumC6659j) {
        return this.f42567f == enumC6659j;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: c1 */
    public boolean mo28924c1(int i14) {
        EnumC6659j enumC6659j = this.f42567f;
        return enumC6659j == null ? i14 == 0 : enumC6659j.m28959i() == i14;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: e */
    public void mo28926e() {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != null) {
            this.f42568g = enumC6659j;
            this.f42567f = null;
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: e1 */
    public boolean mo28927e1() {
        return this.f42567f == EnumC6659j.VALUE_NUMBER_INT;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: f1 */
    public boolean mo28928f1() {
        return this.f42567f == EnumC6659j.START_ARRAY;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: g */
    public EnumC6659j mo28929g() {
        return this.f42567f;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: g1 */
    public boolean mo28930g1() {
        return this.f42567f == EnumC6659j.START_OBJECT;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: h */
    public int mo28931h() {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == null) {
            return 0;
        }
        return enumC6659j.m28959i();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: l1 */
    public abstract EnumC6659j mo4128l1() throws IOException;

    @Override // bj3.AbstractC6657h
    /* renamed from: m1 */
    public EnumC6659j mo28936m1() throws IOException {
        EnumC6659j enumC6659jMo4128l1 = mo4128l1();
        return enumC6659jMo4128l1 == EnumC6659j.FIELD_NAME ? mo4128l1() : enumC6659jMo4128l1;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: q0 */
    public abstract String mo4132q0() throws IOException;

    @Override // bj3.AbstractC6657h
    /* renamed from: u1 */
    public AbstractC6657h mo28945u1() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.START_OBJECT || enumC6659j == EnumC6659j.START_ARRAY) {
            int i14 = 1;
            while (true) {
                EnumC6659j enumC6659jMo4128l1 = mo4128l1();
                if (enumC6659jMo4128l1 == null) {
                    mo4140y1();
                    return this;
                }
                if (enumC6659jMo4128l1.m28963q()) {
                    i14++;
                } else if (enumC6659jMo4128l1.m28962p()) {
                    i14--;
                    if (i14 == 0) {
                        break;
                    }
                } else if (enumC6659jMo4128l1 == EnumC6659j.NOT_AVAILABLE) {
                    m34032D1("Not enough content available for `skipChildren()`: non-blocking parser? (%s)", getClass().getName());
                }
            }
        }
        return this;
    }

    /* renamed from: v1 */
    public final JsonParseException m34051v1(String str, Throwable th4) {
        return new JsonParseException(this, str, th4);
    }

    /* renamed from: w1 */
    public void m34052w1(String str, C32259c c32259c, C6650a c6650a) throws IOException {
        try {
            c6650a.m28826e(str, c32259c);
        } catch (IllegalArgumentException e14) {
            m34031C1(e14.getMessage());
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: y */
    public abstract String mo4138y() throws IOException;

    /* renamed from: y1 */
    public abstract void mo4140y1() throws JsonParseException;

    @Override // bj3.AbstractC6657h
    /* renamed from: z */
    public EnumC6659j mo28946z() {
        return this.f42567f;
    }

    /* renamed from: z1 */
    public boolean m34053z1(String str) {
        return "null".equals(str);
    }
}
