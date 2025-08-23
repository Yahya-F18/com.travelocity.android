package up3;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: JsonWriter.java */
/* renamed from: up3.c */
/* loaded from: classes10.dex */
public class C76133c implements Closeable, Flushable {

    /* renamed from: m */
    public static final Pattern f308699m = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: n */
    public static final String[] f308700n = new String[128];

    /* renamed from: o */
    public static final String[] f308701o;

    /* renamed from: d */
    public final Writer f308702d;

    /* renamed from: e */
    public int[] f308703e = new int[32];

    /* renamed from: f */
    public int f308704f = 0;

    /* renamed from: g */
    public String f308705g;

    /* renamed from: h */
    public String f308706h;

    /* renamed from: i */
    public boolean f308707i;

    /* renamed from: j */
    public boolean f308708j;

    /* renamed from: k */
    public String f308709k;

    /* renamed from: l */
    public boolean f308710l;

    static {
        for (int i14 = 0; i14 <= 31; i14++) {
            f308700n[i14] = String.format("\\u%04x", Integer.valueOf(i14));
        }
        String[] strArr = f308700n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f308701o = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C76133c(Writer writer) {
        m238422A(6);
        this.f308706h = ":";
        this.f308710l = true;
        Objects.requireNonNull(writer, "out == null");
        this.f308702d = writer;
    }

    /* renamed from: r */
    public static boolean m238421r(Class<? extends Number> cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    /* renamed from: A */
    public final void m238422A(int i14) {
        int i15 = this.f308704f;
        int[] iArr = this.f308703e;
        if (i15 == iArr.length) {
            this.f308703e = Arrays.copyOf(iArr, i15 * 2);
        }
        int[] iArr2 = this.f308703e;
        int i16 = this.f308704f;
        this.f308704f = i16 + 1;
        iArr2[i16] = i14;
    }

    /* renamed from: I */
    public final void m238423I(int i14) {
        this.f308703e[this.f308704f - 1] = i14;
    }

    /* renamed from: J */
    public final void m238424J(boolean z14) {
        this.f308708j = z14;
    }

    /* renamed from: O */
    public final void m238425O(String str) {
        if (str.length() == 0) {
            this.f308705g = null;
            this.f308706h = ":";
        } else {
            this.f308705g = str;
            this.f308706h = ": ";
        }
    }

    /* renamed from: Q */
    public final void m238426Q(boolean z14) {
        this.f308707i = z14;
    }

    /* renamed from: Y */
    public final void m238427Y(boolean z14) {
        this.f308710l = z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m238428Z(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f308708j
            if (r0 == 0) goto L7
            java.lang.String[] r0 = up3.C76133c.f308701o
            goto L9
        L7:
            java.lang.String[] r0 = up3.C76133c.f308700n
        L9:
            java.io.Writer r1 = r8.f308702d
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f308702d
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f308702d
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f308702d
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r8 = r8.f308702d
            r8.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: up3.C76133c.m238428Z(java.lang.String):void");
    }

    /* renamed from: a */
    public final void m238429a() throws IOException {
        int iM238438z = m238438z();
        if (iM238438z == 5) {
            this.f308702d.write(44);
        } else if (iM238438z != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m238436v();
        m238423I(4);
    }

    /* renamed from: b */
    public final void m238430b() throws IOException {
        int iM238438z = m238438z();
        if (iM238438z == 1) {
            m238423I(2);
            m238436v();
            return;
        }
        if (iM238438z == 2) {
            this.f308702d.append(',');
            m238436v();
        } else {
            if (iM238438z == 4) {
                this.f308702d.append((CharSequence) this.f308706h);
                m238423I(5);
                return;
            }
            if (iM238438z != 6) {
                if (iM238438z != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f308707i) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m238423I(7);
        }
    }

    /* renamed from: c */
    public C76133c mo189870c() throws IOException {
        m238435o0();
        return m238437y(1, '[');
    }

    /* renamed from: c0 */
    public C76133c mo189871c0(double d14) throws IOException {
        m238435o0();
        if (this.f308707i || !(Double.isNaN(d14) || Double.isInfinite(d14))) {
            m238430b();
            this.f308702d.append((CharSequence) Double.toString(d14));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d14);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f308702d.close();
        int i14 = this.f308704f;
        if (i14 > 1 || (i14 == 1 && this.f308703e[i14 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f308704f = 0;
    }

    /* renamed from: d */
    public C76133c mo189872d() throws IOException {
        m238435o0();
        return m238437y(3, '{');
    }

    /* renamed from: e */
    public final C76133c m238431e(int i14, int i15, char c14) throws IOException {
        int iM238438z = m238438z();
        if (iM238438z != i15 && iM238438z != i14) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f308709k != null) {
            throw new IllegalStateException("Dangling name: " + this.f308709k);
        }
        this.f308704f--;
        if (iM238438z == i15) {
            m238436v();
        }
        this.f308702d.write(c14);
        return this;
    }

    /* renamed from: f */
    public C76133c mo189873f() throws IOException {
        return m238431e(1, 2, ']');
    }

    public void flush() throws IOException {
        if (this.f308704f == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f308702d.flush();
    }

    /* renamed from: g */
    public C76133c mo189874g() throws IOException {
        return m238431e(3, 5, '}');
    }

    /* renamed from: h */
    public final boolean m238432h() {
        return this.f308710l;
    }

    /* renamed from: i0 */
    public C76133c mo189875i0(long j14) throws IOException {
        m238435o0();
        m238430b();
        this.f308702d.write(Long.toString(j14));
        return this;
    }

    /* renamed from: k0 */
    public C76133c mo189876k0(Boolean bool) throws IOException {
        if (bool == null) {
            return mo189884x();
        }
        m238435o0();
        m238430b();
        this.f308702d.write(bool.booleanValue() ? InterfaceC20301b.a.f69438p : "false");
        return this;
    }

    /* renamed from: l */
    public final boolean m238433l() {
        return this.f308708j;
    }

    /* renamed from: l0 */
    public C76133c mo189877l0(Number number) throws IOException {
        if (number == null) {
            return mo189884x();
        }
        m238435o0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!m238421r(cls) && !f308699m.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.f308707i) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        m238430b();
        this.f308702d.append((CharSequence) string);
        return this;
    }

    /* renamed from: m */
    public boolean m238434m() {
        return this.f308707i;
    }

    /* renamed from: m0 */
    public C76133c mo189878m0(String str) throws IOException {
        if (str == null) {
            return mo189884x();
        }
        m238435o0();
        m238430b();
        m238428Z(str);
        return this;
    }

    /* renamed from: n0 */
    public C76133c mo189879n0(boolean z14) throws IOException {
        m238435o0();
        m238430b();
        this.f308702d.write(z14 ? InterfaceC20301b.a.f69438p : "false");
        return this;
    }

    /* renamed from: o0 */
    public final void m238435o0() throws IOException {
        if (this.f308709k != null) {
            m238429a();
            m238428Z(this.f308709k);
            this.f308709k = null;
        }
    }

    /* renamed from: s */
    public C76133c mo189881s(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f308709k != null) {
            throw new IllegalStateException();
        }
        if (this.f308704f == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f308709k = str;
        return this;
    }

    /* renamed from: v */
    public final void m238436v() throws IOException {
        if (this.f308705g == null) {
            return;
        }
        this.f308702d.write(10);
        int i14 = this.f308704f;
        for (int i15 = 1; i15 < i14; i15++) {
            this.f308702d.write(this.f308705g);
        }
    }

    /* renamed from: x */
    public C76133c mo189884x() throws IOException {
        if (this.f308709k != null) {
            if (!this.f308710l) {
                this.f308709k = null;
                return this;
            }
            m238435o0();
        }
        m238430b();
        this.f308702d.write("null");
        return this;
    }

    /* renamed from: y */
    public final C76133c m238437y(int i14, char c14) throws IOException {
        m238430b();
        m238422A(i14);
        this.f308702d.write(c14);
        return this;
    }

    /* renamed from: z */
    public final int m238438z() {
        int i14 = this.f308704f;
        if (i14 != 0) {
            return this.f308703e[i14 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }
}
