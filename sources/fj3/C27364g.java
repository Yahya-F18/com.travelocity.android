package fj3;

import bj3.AbstractC6657h;
import bj3.AbstractC6660k;
import bj3.C6650a;
import bj3.C6656g;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import cj3.AbstractC8292b;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.fasterxml.jackson.core.JsonParseException;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ej3.C24961b;
import ej3.C24964e;
import gj3.C30204b;
import hj3.C32259c;
import hj3.C32265i;
import hj3.C32271o;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;

/* compiled from: ReaderBasedJsonParser.java */
/* renamed from: fj3.g */
/* loaded from: classes9.dex */
public class C27364g extends AbstractC8292b {

    /* renamed from: T */
    public Reader f100659T;

    /* renamed from: U */
    public char[] f100660U;

    /* renamed from: V */
    public boolean f100661V;

    /* renamed from: W */
    public AbstractC6660k f100662W;

    /* renamed from: X */
    public final C30204b f100663X;

    /* renamed from: Y */
    public final int f100664Y;

    /* renamed from: Z */
    public boolean f100665Z;

    /* renamed from: u0 */
    public long f100666u0;

    /* renamed from: v0 */
    public int f100667v0;

    /* renamed from: w0 */
    public int f100668w0;

    /* renamed from: x0 */
    public static final int f100656x0 = AbstractC6657h.a.ALLOW_TRAILING_COMMA.m28950l();

    /* renamed from: y0 */
    public static final int f100657y0 = AbstractC6657h.a.ALLOW_NUMERIC_LEADING_ZEROS.m28950l();

    /* renamed from: z0 */
    public static final int f100658z0 = AbstractC6657h.a.ALLOW_NON_NUMERIC_NUMBERS.m28950l();

    /* renamed from: A0 */
    public static final int f100650A0 = AbstractC6657h.a.ALLOW_MISSING_VALUES.m28950l();

    /* renamed from: B0 */
    public static final int f100651B0 = AbstractC6657h.a.ALLOW_SINGLE_QUOTES.m28950l();

    /* renamed from: C0 */
    public static final int f100652C0 = AbstractC6657h.a.ALLOW_UNQUOTED_FIELD_NAMES.m28950l();

    /* renamed from: D0 */
    public static final int f100653D0 = AbstractC6657h.a.ALLOW_COMMENTS.m28950l();

    /* renamed from: E0 */
    public static final int f100654E0 = AbstractC6657h.a.ALLOW_YAML_COMMENTS.m28950l();

    /* renamed from: F0 */
    public static final int[] f100655F0 = C24961b.m74138h();

    public C27364g(C24964e c24964e, int i14, Reader reader, AbstractC6660k abstractC6660k, C30204b c30204b, char[] cArr, int i15, int i16, boolean z14) {
        super(c24964e, i14);
        this.f100659T = reader;
        this.f100662W = abstractC6660k;
        this.f100660U = cArr;
        this.f42550t = i15;
        this.f42551u = i16;
        this.f42554x = i15;
        this.f42552v = -i15;
        this.f100663X = c30204b;
        this.f100664Y = c30204b.m90198m();
        this.f100661V = z14;
    }

    /* renamed from: Q2 */
    private final void m81359Q2() throws IOException {
        int i14;
        char c14;
        int i15 = this.f42550t;
        if (i15 + 4 < this.f42551u) {
            char[] cArr = this.f100660U;
            if (cArr[i15] == 'a' && cArr[i15 + 1] == 'l' && cArr[i15 + 2] == 's' && cArr[i15 + 3] == 'e' && ((c14 = cArr[(i14 = i15 + 4)]) < '0' || c14 == ']' || c14 == '}')) {
                this.f42550t = i14;
                return;
            }
        }
        m81376S2("false", 1);
    }

    /* renamed from: R2 */
    private final void m81360R2() throws IOException {
        int i14;
        char c14;
        int i15 = this.f42550t;
        if (i15 + 3 < this.f42551u) {
            char[] cArr = this.f100660U;
            if (cArr[i15] == 'u' && cArr[i15 + 1] == 'l' && cArr[i15 + 2] == 'l' && ((c14 = cArr[(i14 = i15 + 3)]) < '0' || c14 == ']' || c14 == '}')) {
                this.f42550t = i14;
                return;
            }
        }
        m81376S2("null", 1);
    }

    /* renamed from: U2 */
    private final void m81361U2() throws IOException {
        int i14;
        char c14;
        int i15 = this.f42550t;
        if (i15 + 3 < this.f42551u) {
            char[] cArr = this.f100660U;
            if (cArr[i15] == 'r' && cArr[i15 + 1] == 'u' && cArr[i15 + 2] == 'e' && ((c14 = cArr[(i14 = i15 + 3)]) < '0' || c14 == ']' || c14 == '}')) {
                this.f42550t = i14;
                return;
            }
        }
        m81376S2(InterfaceC20301b.a.f69438p, 1);
    }

    /* renamed from: A3 */
    public char m81362A3(String str, EnumC6659j enumC6659j) throws IOException {
        if (this.f42550t >= this.f42551u && !m81374O2()) {
            m34036H1(str, enumC6659j);
        }
        char[] cArr = this.f100660U;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        return cArr[i14];
    }

    /* renamed from: D2 */
    public final void m81363D2(String str, int i14, int i15) throws IOException {
        if (Character.isJavaIdentifierPart((char) i15)) {
            m81389g3(str.substring(0, i14));
        }
    }

    /* renamed from: E2 */
    public final void m81364E2(int i14) throws JsonParseException {
        if (i14 == 93) {
            m81403u3();
            if (!this.f42531B.m28953f()) {
                m34014l2(i14, '}');
            }
            this.f42531B = this.f42531B.m81334l();
            this.f42567f = EnumC6659j.END_ARRAY;
        }
        if (i14 == 125) {
            m81403u3();
            if (!this.f42531B.m28954g()) {
                m34014l2(i14, ']');
            }
            this.f42531B = this.f42531B.m81334l();
            this.f42567f = EnumC6659j.END_OBJECT;
        }
    }

    /* renamed from: F2 */
    public byte[] m81365F2(C6650a c6650a) throws IOException {
        C32259c c32259cM34006d2 = m34006d2();
        while (true) {
            if (this.f42550t >= this.f42551u) {
                m81375P2();
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            this.f42550t = i14 + 1;
            char c14 = cArr[i14];
            if (c14 > ' ') {
                int iM28828g = c6650a.m28828g(c14);
                if (iM28828g < 0) {
                    if (c14 == '\"') {
                        return c32259cM34006d2.m95550v();
                    }
                    iM28828g = m34002Z1(c6650a, c14, 0);
                    if (iM28828g < 0) {
                        continue;
                    }
                }
                if (this.f42550t >= this.f42551u) {
                    m81375P2();
                }
                char[] cArr2 = this.f100660U;
                int i15 = this.f42550t;
                this.f42550t = i15 + 1;
                char c15 = cArr2[i15];
                int iM28828g2 = c6650a.m28828g(c15);
                if (iM28828g2 < 0) {
                    iM28828g2 = m34002Z1(c6650a, c15, 1);
                }
                int i16 = (iM28828g << 6) | iM28828g2;
                if (this.f42550t >= this.f42551u) {
                    m81375P2();
                }
                char[] cArr3 = this.f100660U;
                int i17 = this.f42550t;
                this.f42550t = i17 + 1;
                char c16 = cArr3[i17];
                int iM28828g3 = c6650a.m28828g(c16);
                if (iM28828g3 < 0) {
                    if (iM28828g3 != -2) {
                        if (c16 == '\"') {
                            c32259cM34006d2.m95540b(i16 >> 4);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                            return c32259cM34006d2.m95550v();
                        }
                        iM28828g3 = m34002Z1(c6650a, c16, 2);
                    }
                    if (iM28828g3 == -2) {
                        if (this.f42550t >= this.f42551u) {
                            m81375P2();
                        }
                        char[] cArr4 = this.f100660U;
                        int i18 = this.f42550t;
                        this.f42550t = i18 + 1;
                        char c17 = cArr4[i18];
                        if (!c6650a.m28845y(c17) && m34002Z1(c6650a, c17, 3) != -2) {
                            throw m34026y2(c6650a, c17, 3, "expected padding character '" + c6650a.m28840t() + "'");
                        }
                        c32259cM34006d2.m95540b(i16 >> 4);
                    }
                }
                int i19 = (i16 << 6) | iM28828g3;
                if (this.f42550t >= this.f42551u) {
                    m81375P2();
                }
                char[] cArr5 = this.f100660U;
                int i24 = this.f42550t;
                this.f42550t = i24 + 1;
                char c18 = cArr5[i24];
                int iM28828g4 = c6650a.m28828g(c18);
                if (iM28828g4 < 0) {
                    if (iM28828g4 != -2) {
                        if (c18 == '\"') {
                            c32259cM34006d2.m95542d(i19 >> 2);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                            return c32259cM34006d2.m95550v();
                        }
                        iM28828g4 = m34002Z1(c6650a, c18, 3);
                    }
                    if (iM28828g4 == -2) {
                        c32259cM34006d2.m95542d(i19 >> 2);
                    }
                }
                c32259cM34006d2.m95541c((i19 << 6) | iM28828g4);
            }
        }
    }

    /* renamed from: G2 */
    public final void m81366G2() throws IOException {
        int i14 = this.f42550t;
        int i15 = this.f42551u;
        if (i14 < i15) {
            int[] iArr = f100655F0;
            int length = iArr.length;
            while (true) {
                char[] cArr = this.f100660U;
                char c14 = cArr[i14];
                if (c14 >= length || iArr[c14] == 0) {
                    i14++;
                    if (i14 >= i15) {
                        break;
                    }
                } else if (c14 == '\"') {
                    C32271o c32271o = this.f42533D;
                    int i16 = this.f42550t;
                    c32271o.m95594x(cArr, i16, i14 - i16);
                    this.f42550t = i14 + 1;
                    return;
                }
            }
        }
        C32271o c32271o2 = this.f42533D;
        char[] cArr2 = this.f100660U;
        int i17 = this.f42550t;
        c32271o2.m95593w(cArr2, i17, i14 - i17);
        this.f42550t = i14;
        m81367H2();
    }

    /* renamed from: H2 */
    public void m81367H2() throws IOException {
        char[] cArrM95588r = this.f42533D.m95588r();
        int iM95589s = this.f42533D.m95589s();
        int[] iArr = f100655F0;
        int length = iArr.length;
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                m34036H1(": was expecting closing quote for a string value", EnumC6659j.VALUE_STRING);
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            this.f42550t = i14 + 1;
            char cMo34004b2 = cArr[i14];
            if (cMo34004b2 < length && iArr[cMo34004b2] != 0) {
                if (cMo34004b2 == '\"') {
                    this.f42533D.m95569B(iM95589s);
                    return;
                } else if (cMo34004b2 == '\\') {
                    cMo34004b2 = mo34004b2();
                } else if (cMo34004b2 < ' ') {
                    m34016n2(cMo34004b2, "string value");
                }
            }
            if (iM95589s >= cArrM95588r.length) {
                cArrM95588r = this.f42533D.m95587p();
                iM95589s = 0;
            }
            cArrM95588r[iM95589s] = cMo34004b2;
            iM95589s++;
        }
    }

    /* renamed from: I2 */
    public final String m81368I2(EnumC6659j enumC6659j) {
        if (enumC6659j == null) {
            return null;
        }
        int iM28959i = enumC6659j.m28959i();
        return iM28959i != 5 ? (iM28959i == 6 || iM28959i == 7 || iM28959i == 8) ? this.f42533D.m95583l() : enumC6659j.m28958b() : this.f42531B.mo4160b();
    }

    /* renamed from: J2 */
    public EnumC6659j m81369J2() throws IOException {
        char[] cArrM95584m = this.f42533D.m95584m();
        int iM95589s = this.f42533D.m95589s();
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                m34036H1(": was expecting closing quote for a string value", EnumC6659j.VALUE_STRING);
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            this.f42550t = i14 + 1;
            char cMo34004b2 = cArr[i14];
            if (cMo34004b2 <= '\\') {
                if (cMo34004b2 == '\\') {
                    cMo34004b2 = mo34004b2();
                } else if (cMo34004b2 <= '\'') {
                    if (cMo34004b2 == '\'') {
                        this.f42533D.m95569B(iM95589s);
                        return EnumC6659j.VALUE_STRING;
                    }
                    if (cMo34004b2 < ' ') {
                        m34016n2(cMo34004b2, "string value");
                    }
                }
            }
            if (iM95589s >= cArrM95584m.length) {
                cArrM95584m = this.f42533D.m95587p();
                iM95589s = 0;
            }
            cArrM95584m[iM95589s] = cMo34004b2;
            iM95589s++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v4 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* renamed from: K2 */
    public bj3.EnumC6659j m81370K2(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v4 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* renamed from: L2 */
    public String m81371L2(int i14) throws IOException {
        if (i14 == 39 && (this.f34949d & f100651B0) != 0) {
            return m81380X2();
        }
        if ((this.f34949d & f100652C0) == 0) {
            m34039K1(i14, "was expecting double-quote to start field name");
        }
        int[] iArrM74139i = C24961b.m74139i();
        int length = iArrM74139i.length;
        if (!(i14 < length ? iArrM74139i[i14] == 0 : Character.isJavaIdentifierPart((char) i14))) {
            m34039K1(i14, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i15 = this.f42550t;
        int i16 = this.f100664Y;
        int i17 = this.f42551u;
        if (i15 < i17) {
            do {
                char[] cArr = this.f100660U;
                char c14 = cArr[i15];
                if (c14 < length) {
                    if (iArrM74139i[c14] != 0) {
                        int i18 = this.f42550t - 1;
                        this.f42550t = i15;
                        return this.f100663X.m90197l(cArr, i18, i15 - i18, i16);
                    }
                } else if (!Character.isJavaIdentifierPart(c14)) {
                    int i19 = this.f42550t - 1;
                    this.f42550t = i15;
                    return this.f100663X.m90197l(this.f100660U, i19, i15 - i19, i16);
                }
                i16 = (i16 * 33) + c14;
                i15++;
            } while (i15 < i17);
        }
        int i24 = this.f42550t - 1;
        this.f42550t = i15;
        return m81372M2(i24, i16, iArrM74139i);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[SYNTHETIC] */
    /* renamed from: M2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m81372M2(int r5, int r6, int[] r7) throws java.io.IOException {
        /*
            r4 = this;
            hj3.o r0 = r4.f42533D
            char[] r1 = r4.f100660U
            int r2 = r4.f42550t
            int r2 = r2 - r5
            r0.m95594x(r1, r5, r2)
            hj3.o r5 = r4.f42533D
            char[] r5 = r5.m95588r()
            hj3.o r0 = r4.f42533D
            int r0 = r0.m95589s()
            int r1 = r7.length
        L17:
            int r2 = r4.f42550t
            int r3 = r4.f42551u
            if (r2 < r3) goto L24
            boolean r2 = r4.m81374O2()
            if (r2 != 0) goto L24
            goto L37
        L24:
            char[] r2 = r4.f100660U
            int r3 = r4.f42550t
            char r2 = r2[r3]
            if (r2 >= r1) goto L31
            r3 = r7[r2]
            if (r3 == 0) goto L51
            goto L37
        L31:
            boolean r3 = java.lang.Character.isJavaIdentifierPart(r2)
            if (r3 != 0) goto L51
        L37:
            hj3.o r5 = r4.f42533D
            r5.m95569B(r0)
            hj3.o r5 = r4.f42533D
            char[] r7 = r5.m95590t()
            int r0 = r5.m95591u()
            int r5 = r5.m95570C()
            gj3.b r4 = r4.f100663X
            java.lang.String r4 = r4.m90197l(r7, r0, r5, r6)
            return r4
        L51:
            int r3 = r4.f42550t
            int r3 = r3 + 1
            r4.f42550t = r3
            int r6 = r6 * 33
            int r6 = r6 + r2
            int r3 = r0 + 1
            r5[r0] = r2
            int r0 = r5.length
            if (r3 < r0) goto L69
            hj3.o r5 = r4.f42533D
            char[] r5 = r5.m95587p()
            r0 = 0
            goto L17
        L69:
            r0 = r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27364g.m81372M2(int, int, int[]):java.lang.String");
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: N0 */
    public final String mo28918N0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            return enumC6659j == EnumC6659j.FIELD_NAME ? mo4138y() : super.mo28919V0(null);
        }
        if (this.f100665Z) {
            this.f100665Z = false;
            m81366G2();
        }
        return this.f42533D.m95583l();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* renamed from: N2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bj3.EnumC6659j m81373N2(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L8e
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L75
            r0 = 78
            if (r4 == r0) goto L5c
            r0 = 93
            if (r4 == r0) goto L3c
            r0 = 43
            if (r4 == r0) goto L1b
            r0 = 44
            if (r4 == r0) goto L45
            goto L9a
        L1b:
            int r4 = r3.f42550t
            int r0 = r3.f42551u
            if (r4 < r0) goto L2c
            boolean r4 = r3.m81374O2()
            if (r4 != 0) goto L2c
            bj3.j r4 = bj3.EnumC6659j.VALUE_NUMBER_INT
            r3.m34037I1(r4)
        L2c:
            char[] r4 = r3.f100660U
            int r0 = r3.f42550t
            int r1 = r0 + 1
            r3.f42550t = r1
            char r4 = r4[r0]
            r0 = 0
            bj3.j r3 = r3.m81370K2(r4, r0)
            return r3
        L3c:
            fj3.d r0 = r3.f42531B
            boolean r0 = r0.m28953f()
            if (r0 != 0) goto L45
            goto L9a
        L45:
            fj3.d r0 = r3.f42531B
            boolean r0 = r0.m28955h()
            if (r0 != 0) goto L9a
            int r0 = r3.f34949d
            int r2 = fj3.C27364g.f100650A0
            r0 = r0 & r2
            if (r0 == 0) goto L9a
            int r4 = r3.f42550t
            int r4 = r4 - r1
            r3.f42550t = r4
            bj3.j r3 = bj3.EnumC6659j.VALUE_NULL
            return r3
        L5c:
            java.lang.String r0 = "NaN"
            r3.m81376S2(r0, r1)
            int r1 = r3.f34949d
            int r2 = fj3.C27364g.f100658z0
            r1 = r1 & r2
            if (r1 == 0) goto L6f
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            bj3.j r3 = r3.m33996A2(r0, r1)
            return r3
        L6f:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m34031C1(r0)
            goto L9a
        L75:
            java.lang.String r0 = "Infinity"
            r3.m81376S2(r0, r1)
            int r1 = r3.f34949d
            int r2 = fj3.C27364g.f100658z0
            r1 = r1 & r2
            if (r1 == 0) goto L88
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            bj3.j r3 = r3.m33996A2(r0, r1)
            return r3
        L88:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m34031C1(r0)
            goto L9a
        L8e:
            int r0 = r3.f34949d
            int r1 = fj3.C27364g.f100651B0
            r0 = r0 & r1
            if (r0 == 0) goto L9a
            bj3.j r3 = r3.m81369J2()
            return r3
        L9a:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto Lb9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r3.m34017o2()
            r3.m81390h3(r0, r1)
        Lb9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "expected a valid value "
            r0.append(r1)
            java.lang.String r1 = r3.m34018p2()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.m34039K1(r4, r0)
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27364g.m81373N2(int):bj3.j");
    }

    /* renamed from: O2 */
    public boolean m81374O2() throws IOException {
        Reader reader = this.f100659T;
        if (reader != null) {
            char[] cArr = this.f100660U;
            int i14 = reader.read(cArr, 0, cArr.length);
            if (i14 > 0) {
                int i15 = this.f42551u;
                long j14 = i15;
                this.f42552v += j14;
                this.f42554x -= i15;
                this.f100666u0 -= j14;
                this.f42550t = 0;
                this.f42551u = i14;
                return true;
            }
            mo34000X1();
            if (i14 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f42551u);
            }
        }
        return false;
    }

    /* renamed from: P2 */
    public void m81375P2() throws IOException {
        if (m81374O2()) {
            return;
        }
        m34035G1();
    }

    /* renamed from: S2 */
    public final void m81376S2(String str, int i14) throws IOException {
        int i15;
        int length = str.length();
        if (this.f42550t + length >= this.f42551u) {
            m81377T2(str, i14);
            return;
        }
        do {
            if (this.f100660U[this.f42550t] != str.charAt(i14)) {
                m81389g3(str.substring(0, i14));
            }
            i15 = this.f42550t + 1;
            this.f42550t = i15;
            i14++;
        } while (i14 < length);
        char c14 = this.f100660U[i15];
        if (c14 < '0' || c14 == ']' || c14 == '}') {
            return;
        }
        m81363D2(str, i14, c14);
    }

    /* renamed from: T2 */
    public final void m81377T2(String str, int i14) throws IOException {
        int i15;
        char c14;
        int length = str.length();
        do {
            if ((this.f42550t >= this.f42551u && !m81374O2()) || this.f100660U[this.f42550t] != str.charAt(i14)) {
                m81389g3(str.substring(0, i14));
            }
            i15 = this.f42550t + 1;
            this.f42550t = i15;
            i14++;
        } while (i14 < length);
        if ((i15 < this.f42551u || m81374O2()) && (c14 = this.f100660U[this.f42550t]) >= '0' && c14 != ']' && c14 != '}') {
            m81363D2(str, i14, c14);
        }
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: V0 */
    public final String mo28919V0(String str) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            return enumC6659j == EnumC6659j.FIELD_NAME ? mo4138y() : super.mo28919V0(str);
        }
        if (this.f100665Z) {
            this.f100665Z = false;
            m81366G2();
        }
        return this.f42533D.m95583l();
    }

    /* renamed from: V2 */
    public final EnumC6659j m81378V2() {
        this.f42535F = false;
        EnumC6659j enumC6659j = this.f42532C;
        this.f42532C = null;
        if (enumC6659j == EnumC6659j.START_ARRAY) {
            this.f42531B = this.f42531B.m81335m(this.f42556z, this.f42530A);
        } else if (enumC6659j == EnumC6659j.START_OBJECT) {
            this.f42531B = this.f42531B.m81336n(this.f42556z, this.f42530A);
        }
        this.f42567f = enumC6659j;
        return enumC6659j;
    }

    /* renamed from: W2 */
    public final EnumC6659j m81379W2(int i14) throws IOException {
        if (i14 == 34) {
            this.f100665Z = true;
            EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
            this.f42567f = enumC6659j;
            return enumC6659j;
        }
        if (i14 == 91) {
            this.f42531B = this.f42531B.m81335m(this.f42556z, this.f42530A);
            EnumC6659j enumC6659j2 = EnumC6659j.START_ARRAY;
            this.f42567f = enumC6659j2;
            return enumC6659j2;
        }
        if (i14 == 102) {
            m81376S2("false", 1);
            EnumC6659j enumC6659j3 = EnumC6659j.VALUE_FALSE;
            this.f42567f = enumC6659j3;
            return enumC6659j3;
        }
        if (i14 == 110) {
            m81376S2("null", 1);
            EnumC6659j enumC6659j4 = EnumC6659j.VALUE_NULL;
            this.f42567f = enumC6659j4;
            return enumC6659j4;
        }
        if (i14 == 116) {
            m81376S2(InterfaceC20301b.a.f69438p, 1);
            EnumC6659j enumC6659j5 = EnumC6659j.VALUE_TRUE;
            this.f42567f = enumC6659j5;
            return enumC6659j5;
        }
        if (i14 == 123) {
            this.f42531B = this.f42531B.m81336n(this.f42556z, this.f42530A);
            EnumC6659j enumC6659j6 = EnumC6659j.START_OBJECT;
            this.f42567f = enumC6659j6;
            return enumC6659j6;
        }
        switch (i14) {
            case 44:
                if (!this.f42531B.m28955h() && (this.f34949d & f100650A0) != 0) {
                    this.f42550t--;
                    EnumC6659j enumC6659j7 = EnumC6659j.VALUE_NULL;
                    this.f42567f = enumC6659j7;
                    return enumC6659j7;
                }
                break;
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                EnumC6659j enumC6659jM81385c3 = m81385c3();
                this.f42567f = enumC6659jM81385c3;
                return enumC6659jM81385c3;
            case 46:
                EnumC6659j enumC6659jM81382Z2 = m81382Z2();
                this.f42567f = enumC6659jM81382Z2;
                return enumC6659jM81382Z2;
            default:
                switch (i14) {
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        EnumC6659j enumC6659jM81387e3 = m81387e3(i14);
                        this.f42567f = enumC6659jM81387e3;
                        return enumC6659jM81387e3;
                }
        }
        EnumC6659j enumC6659jM81373N2 = m81373N2(i14);
        this.f42567f = enumC6659jM81373N2;
        return enumC6659jM81373N2;
    }

    @Override // cj3.AbstractC8292b
    /* renamed from: X1 */
    public void mo34000X1() throws IOException {
        if (this.f100659T != null) {
            if (this.f42548r.m74174n() || m28925d1(AbstractC6657h.a.AUTO_CLOSE_SOURCE)) {
                this.f100659T.close();
            }
            this.f100659T = null;
        }
    }

    /* renamed from: X2 */
    public String m81380X2() throws IOException {
        int i14 = this.f42550t;
        int i15 = this.f100664Y;
        int i16 = this.f42551u;
        if (i14 < i16) {
            int[] iArr = f100655F0;
            int length = iArr.length;
            do {
                char[] cArr = this.f100660U;
                char c14 = cArr[i14];
                if (c14 != '\'') {
                    if (c14 < length && iArr[c14] != 0) {
                        break;
                    }
                    i15 = (i15 * 33) + c14;
                    i14++;
                } else {
                    int i17 = this.f42550t;
                    this.f42550t = i14 + 1;
                    return this.f100663X.m90197l(cArr, i17, i14 - i17, i15);
                }
            } while (i14 < i16);
        }
        int i18 = this.f42550t;
        this.f42550t = i14;
        return m81384b3(i18, i15, 39);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v13 ??, r10v9 ??, r10v5 ??, r10v4 ??, r10v3 ??, r10v8 ??, r10v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* renamed from: Y2 */
    public final bj3.EnumC6659j m81381Y2(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v13 ??, r10v9 ??, r10v5 ??, r10v4 ??, r10v3 ??, r10v8 ??, r10v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* renamed from: Z2 */
    public final EnumC6659j m81382Z2() throws IOException {
        if (!m28925d1(EnumC27362e.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.m81344i())) {
            return m81373N2(46);
        }
        int i14 = this.f42550t;
        return m81381Y2(46, i14 - 1, i14, false, 0);
    }

    /* renamed from: a3 */
    public final String m81383a3() throws IOException {
        int i14 = this.f42550t;
        int i15 = this.f100664Y;
        int[] iArr = f100655F0;
        while (true) {
            if (i14 >= this.f42551u) {
                break;
            }
            char[] cArr = this.f100660U;
            char c14 = cArr[i14];
            if (c14 >= iArr.length || iArr[c14] == 0) {
                i15 = (i15 * 33) + c14;
                i14++;
            } else if (c14 == '\"') {
                int i16 = this.f42550t;
                this.f42550t = i14 + 1;
                return this.f100663X.m90197l(cArr, i16, i14 - i16, i15);
            }
        }
        int i17 = this.f42550t;
        this.f42550t = i14;
        return m81384b3(i17, i15, 34);
    }

    @Override // cj3.AbstractC8292b
    /* renamed from: b2 */
    public char mo34004b2() throws IOException {
        if (this.f42550t >= this.f42551u && !m81374O2()) {
            m34036H1(" in character escape sequence", EnumC6659j.VALUE_STRING);
        }
        char[] cArr = this.f100660U;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        char c14 = cArr[i14];
        if (c14 == '\"' || c14 == '/' || c14 == '\\') {
            return c14;
        }
        if (c14 == 'b') {
            return '\b';
        }
        if (c14 == 'f') {
            return '\f';
        }
        if (c14 == 'n') {
            return '\n';
        }
        if (c14 == 'r') {
            return '\r';
        }
        if (c14 == 't') {
            return '\t';
        }
        if (c14 != 'u') {
            return m34008f2(c14);
        }
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                m34036H1(" in character escape sequence", EnumC6659j.VALUE_STRING);
            }
            char[] cArr2 = this.f100660U;
            int i17 = this.f42550t;
            this.f42550t = i17 + 1;
            char c15 = cArr2[i17];
            int iM74132b = C24961b.m74132b(c15);
            if (iM74132b < 0) {
                m34039K1(c15, "expected a hex-digit for character escape sequence");
            }
            i15 = (i15 << 4) | iM74132b;
        }
        return (char) i15;
    }

    /* renamed from: b3 */
    public final String m81384b3(int i14, int i15, int i16) throws IOException {
        this.f42533D.m95594x(this.f100660U, i14, this.f42550t - i14);
        char[] cArrM95588r = this.f42533D.m95588r();
        int iM95589s = this.f42533D.m95589s();
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                m34036H1(" in field name", EnumC6659j.FIELD_NAME);
            }
            char[] cArr = this.f100660U;
            int i17 = this.f42550t;
            this.f42550t = i17 + 1;
            char cMo34004b2 = cArr[i17];
            if (cMo34004b2 <= '\\') {
                if (cMo34004b2 == '\\') {
                    cMo34004b2 = mo34004b2();
                } else if (cMo34004b2 <= i16) {
                    if (cMo34004b2 == i16) {
                        this.f42533D.m95569B(iM95589s);
                        C32271o c32271o = this.f42533D;
                        return this.f100663X.m90197l(c32271o.m95590t(), c32271o.m95591u(), c32271o.m95570C(), i15);
                    }
                    if (cMo34004b2 < ' ') {
                        m34016n2(cMo34004b2, "name");
                    }
                }
            }
            i15 = (i15 * 33) + cMo34004b2;
            int i18 = iM95589s + 1;
            cArrM95588r[iM95589s] = cMo34004b2;
            if (i18 >= cArrM95588r.length) {
                cArrM95588r = this.f42533D.m95587p();
                iM95589s = 0;
            } else {
                iM95589s = i18;
            }
        }
    }

    /* renamed from: c3 */
    public final EnumC6659j m81385c3() throws IOException {
        int i14 = this.f42550t;
        int i15 = i14 - 1;
        int i16 = this.f42551u;
        if (i14 >= i16) {
            return m81386d3(true, i15);
        }
        int i17 = i14 + 1;
        char c14 = this.f100660U[i14];
        char c15 = '9';
        if (c14 > '9' || c14 < '0') {
            this.f42550t = i17;
            return m81370K2(c14, true);
        }
        if (c14 == '0') {
            return m81386d3(true, i15);
        }
        int i18 = 1;
        while (i17 < i16) {
            char c16 = c15;
            int i19 = i17 + 1;
            char c17 = this.f100660U[i17];
            if (c17 < '0' || c17 > c16) {
                if (c17 == '.' || c17 == 'e' || c17 == 'E') {
                    this.f42550t = i19;
                    return m81381Y2(c17, i15, i19, true, i18);
                }
                this.f42550t = i17;
                if (this.f42531B.m28955h()) {
                    m81407y3(c17);
                }
                this.f42533D.m95594x(this.f100660U, i15, i17 - i15);
                return m33998C2(true, i18);
            }
            i18++;
            i17 = i19;
            c15 = c16;
        }
        return m81386d3(true, i15);
    }

    /* renamed from: d3 */
    public final EnumC6659j m81386d3(boolean z14, int i14) throws IOException {
        int i15;
        char cM81362A3;
        boolean z15;
        int i16;
        char cM81408z3;
        if (z14) {
            i14++;
        }
        this.f42550t = i14;
        char[] cArrM95584m = this.f42533D.m95584m();
        int i17 = 0;
        if (z14) {
            cArrM95584m[0] = '-';
            i15 = 1;
        } else {
            i15 = 0;
        }
        int i18 = this.f42550t;
        if (i18 < this.f42551u) {
            char[] cArr = this.f100660U;
            this.f42550t = i18 + 1;
            cM81362A3 = cArr[i18];
        } else {
            cM81362A3 = m81362A3("No digit following minus sign", EnumC6659j.VALUE_NUMBER_INT);
        }
        if (cM81362A3 == '0') {
            cM81362A3 = m81406x3();
        }
        int i19 = 0;
        while (cM81362A3 >= '0' && cM81362A3 <= '9') {
            i19++;
            if (i15 >= cArrM95584m.length) {
                cArrM95584m = this.f42533D.m95587p();
                i15 = 0;
            }
            int i24 = i15 + 1;
            cArrM95584m[i15] = cM81362A3;
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                cM81362A3 = 0;
                i15 = i24;
                z15 = true;
                break;
            }
            char[] cArr2 = this.f100660U;
            int i25 = this.f42550t;
            this.f42550t = i25 + 1;
            cM81362A3 = cArr2[i25];
            i15 = i24;
        }
        z15 = false;
        if (i19 == 0) {
            return m81370K2(cM81362A3, z14);
        }
        if (cM81362A3 == '.') {
            if (i15 >= cArrM95584m.length) {
                cArrM95584m = this.f42533D.m95587p();
                i15 = 0;
            }
            cArrM95584m[i15] = cM81362A3;
            i15++;
            i16 = 0;
            while (true) {
                if (this.f42550t >= this.f42551u && !m81374O2()) {
                    z15 = true;
                    break;
                }
                char[] cArr3 = this.f100660U;
                int i26 = this.f42550t;
                this.f42550t = i26 + 1;
                cM81362A3 = cArr3[i26];
                if (cM81362A3 < '0' || cM81362A3 > '9') {
                    break;
                }
                i16++;
                if (i15 >= cArrM95584m.length) {
                    cArrM95584m = this.f42533D.m95587p();
                    i15 = 0;
                }
                cArrM95584m[i15] = cM81362A3;
                i15++;
            }
            if (i16 == 0) {
                m34050V1(cM81362A3, "Decimal point not followed by a digit");
            }
        } else {
            i16 = 0;
        }
        if (cM81362A3 == 'e' || cM81362A3 == 'E') {
            if (i15 >= cArrM95584m.length) {
                cArrM95584m = this.f42533D.m95587p();
                i15 = 0;
            }
            int i27 = i15 + 1;
            cArrM95584m[i15] = cM81362A3;
            int i28 = this.f42550t;
            if (i28 < this.f42551u) {
                char[] cArr4 = this.f100660U;
                this.f42550t = i28 + 1;
                cM81408z3 = cArr4[i28];
            } else {
                cM81408z3 = m81408z3("expected a digit for number exponent");
            }
            if (cM81408z3 == '-' || cM81408z3 == '+') {
                if (i27 >= cArrM95584m.length) {
                    cArrM95584m = this.f42533D.m95587p();
                    i27 = 0;
                }
                int i29 = i27 + 1;
                cArrM95584m[i27] = cM81408z3;
                int i34 = this.f42550t;
                if (i34 < this.f42551u) {
                    char[] cArr5 = this.f100660U;
                    this.f42550t = i34 + 1;
                    cM81408z3 = cArr5[i34];
                } else {
                    cM81408z3 = m81408z3("expected a digit for number exponent");
                }
                i27 = i29;
            }
            int i35 = 0;
            cM81362A3 = cM81408z3;
            while (cM81362A3 <= '9' && cM81362A3 >= '0') {
                i35++;
                if (i27 >= cArrM95584m.length) {
                    cArrM95584m = this.f42533D.m95587p();
                    i27 = 0;
                }
                i15 = i27 + 1;
                cArrM95584m[i27] = cM81362A3;
                if (this.f42550t >= this.f42551u && !m81374O2()) {
                    z15 = true;
                    break;
                }
                char[] cArr6 = this.f100660U;
                int i36 = this.f42550t;
                this.f42550t = i36 + 1;
                cM81362A3 = cArr6[i36];
                i27 = i15;
            }
            i15 = i27;
            i17 = i35;
            if (i17 == 0) {
                m34050V1(cM81362A3, "Exponent indicator not followed by a digit");
            }
        }
        if (!z15) {
            this.f42550t--;
            if (this.f42531B.m28955h()) {
                m81407y3(cM81362A3);
            }
        }
        this.f42533D.m95569B(i15);
        return m34027z2(z14, i19, i16, i17);
    }

    /* renamed from: e3 */
    public final EnumC6659j m81387e3(int i14) throws IOException {
        int i15 = this.f42550t;
        int i16 = i15 - 1;
        int i17 = this.f42551u;
        char c14 = '0';
        if (i14 == 48) {
            return m81386d3(false, i16);
        }
        int i18 = 1;
        while (i15 < i17) {
            char c15 = c14;
            int i19 = i15 + 1;
            char c16 = this.f100660U[i15];
            if (c16 < c15 || c16 > '9') {
                if (c16 == '.' || c16 == 'e' || c16 == 'E') {
                    this.f42550t = i19;
                    return m81381Y2(c16, i16, i19, false, i18);
                }
                this.f42550t = i15;
                if (this.f42531B.m28955h()) {
                    m81407y3(c16);
                }
                this.f42533D.m95594x(this.f100660U, i16, i15 - i16);
                return m33998C2(false, i18);
            }
            i18++;
            i15 = i19;
            c14 = c15;
        }
        this.f42550t = i16;
        return m81386d3(false, i16);
    }

    /* renamed from: f3 */
    public int m81388f3(C6650a c6650a, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (this.f42550t >= this.f42551u) {
                m81375P2();
            }
            char[] cArr = this.f100660U;
            int i16 = this.f42550t;
            this.f42550t = i16 + 1;
            char c14 = cArr[i16];
            if (c14 > ' ') {
                int iM28828g = c6650a.m28828g(c14);
                if (iM28828g < 0) {
                    if (c14 == '\"') {
                        break;
                    }
                    iM28828g = m34002Z1(c6650a, c14, 0);
                    if (iM28828g < 0) {
                        continue;
                    }
                }
                if (i14 > length) {
                    i15 += i14;
                    outputStream.write(bArr, 0, i14);
                    i14 = 0;
                }
                if (this.f42550t >= this.f42551u) {
                    m81375P2();
                }
                char[] cArr2 = this.f100660U;
                int i17 = this.f42550t;
                this.f42550t = i17 + 1;
                char c15 = cArr2[i17];
                int iM28828g2 = c6650a.m28828g(c15);
                if (iM28828g2 < 0) {
                    iM28828g2 = m34002Z1(c6650a, c15, 1);
                }
                int i18 = (iM28828g << 6) | iM28828g2;
                if (this.f42550t >= this.f42551u) {
                    m81375P2();
                }
                char[] cArr3 = this.f100660U;
                int i19 = this.f42550t;
                this.f42550t = i19 + 1;
                char c16 = cArr3[i19];
                int iM28828g3 = c6650a.m28828g(c16);
                if (iM28828g3 < 0) {
                    if (iM28828g3 != -2) {
                        if (c16 == '\"') {
                            int i24 = i14 + 1;
                            bArr[i14] = (byte) (i18 >> 4);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                            i14 = i24;
                        } else {
                            iM28828g3 = m34002Z1(c6650a, c16, 2);
                        }
                    }
                    if (iM28828g3 == -2) {
                        if (this.f42550t >= this.f42551u) {
                            m81375P2();
                        }
                        char[] cArr4 = this.f100660U;
                        int i25 = this.f42550t;
                        this.f42550t = i25 + 1;
                        char c17 = cArr4[i25];
                        if (!c6650a.m28845y(c17) && m34002Z1(c6650a, c17, 3) != -2) {
                            throw m34026y2(c6650a, c17, 3, "expected padding character '" + c6650a.m28840t() + "'");
                        }
                        bArr[i14] = (byte) (i18 >> 4);
                        i14++;
                    }
                }
                int i26 = (i18 << 6) | iM28828g3;
                if (this.f42550t >= this.f42551u) {
                    m81375P2();
                }
                char[] cArr5 = this.f100660U;
                int i27 = this.f42550t;
                this.f42550t = i27 + 1;
                char c18 = cArr5[i27];
                int iM28828g4 = c6650a.m28828g(c18);
                if (iM28828g4 < 0) {
                    if (iM28828g4 != -2) {
                        if (c18 == '\"') {
                            int i28 = i14 + 1;
                            bArr[i14] = (byte) (i26 >> 10);
                            i14 += 2;
                            bArr[i28] = (byte) (i26 >> 2);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                        } else {
                            iM28828g4 = m34002Z1(c6650a, c18, 3);
                        }
                    }
                    if (iM28828g4 == -2) {
                        int i29 = i14 + 1;
                        bArr[i14] = (byte) (i26 >> 10);
                        i14 += 2;
                        bArr[i29] = (byte) (i26 >> 2);
                    }
                }
                int i34 = (i26 << 6) | iM28828g4;
                bArr[i14] = (byte) (i34 >> 16);
                int i35 = i14 + 2;
                bArr[i14 + 1] = (byte) (i34 >> 8);
                i14 += 3;
                bArr[i35] = (byte) i34;
            }
        }
        this.f100665Z = false;
        if (i14 <= 0) {
            return i15;
        }
        int i36 = i15 + i14;
        outputStream.write(bArr, 0, i14);
        return i36;
    }

    /* renamed from: g3 */
    public void m81389g3(String str) throws IOException {
        m81390h3(str, m34017o2());
    }

    /* renamed from: h3 */
    public void m81390h3(String str, String str2) throws IOException {
        StringBuilder sb4 = new StringBuilder(str);
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                break;
            }
            char c14 = this.f100660U[this.f42550t];
            if (!Character.isJavaIdentifierPart(c14)) {
                break;
            }
            this.f42550t++;
            sb4.append(c14);
            if (sb4.length() >= 256) {
                sb4.append("...");
                break;
            }
        }
        m34033E1("Unrecognized token '%s': was expecting %s", sb4, str2);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: i1 */
    public String mo4125i1() throws IOException {
        EnumC6659j enumC6659jM81385c3;
        this.f42538I = 0;
        EnumC6659j enumC6659j = this.f42567f;
        EnumC6659j enumC6659j2 = EnumC6659j.FIELD_NAME;
        if (enumC6659j == enumC6659j2) {
            m81378V2();
            return null;
        }
        if (this.f100665Z) {
            m81399q3();
        }
        int iM81400r3 = m81400r3();
        if (iM81400r3 < 0) {
            close();
            this.f42567f = null;
            return null;
        }
        this.f42537H = null;
        if (iM81400r3 == 93 || iM81400r3 == 125) {
            m81364E2(iM81400r3);
            return null;
        }
        if (this.f42531B.m81337p()) {
            iM81400r3 = m81396n3(iM81400r3);
            if ((this.f34949d & f100656x0) != 0 && (iM81400r3 == 93 || iM81400r3 == 125)) {
                m81364E2(iM81400r3);
                return null;
            }
        }
        if (!this.f42531B.m28954g()) {
            m81403u3();
            m81379W2(iM81400r3);
            return null;
        }
        m81404v3();
        String strM81383a3 = iM81400r3 == 34 ? m81383a3() : m81371L2(iM81400r3);
        this.f42531B.m81341t(strM81383a3);
        this.f42567f = enumC6659j2;
        int iM81394l3 = m81394l3();
        m81403u3();
        if (iM81394l3 == 34) {
            this.f100665Z = true;
            this.f42532C = EnumC6659j.VALUE_STRING;
            return strM81383a3;
        }
        if (iM81394l3 == 45) {
            enumC6659jM81385c3 = m81385c3();
        } else if (iM81394l3 == 46) {
            enumC6659jM81385c3 = m81382Z2();
        } else if (iM81394l3 == 91) {
            enumC6659jM81385c3 = EnumC6659j.START_ARRAY;
        } else if (iM81394l3 == 102) {
            m81359Q2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_FALSE;
        } else if (iM81394l3 == 110) {
            m81360R2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_NULL;
        } else if (iM81394l3 == 116) {
            m81361U2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_TRUE;
        } else if (iM81394l3 != 123) {
            switch (iM81394l3) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    enumC6659jM81385c3 = m81387e3(iM81394l3);
                    break;
                default:
                    enumC6659jM81385c3 = m81373N2(iM81394l3);
                    break;
            }
        } else {
            enumC6659jM81385c3 = EnumC6659j.START_OBJECT;
        }
        this.f42532C = enumC6659jM81385c3;
        return strM81383a3;
    }

    /* renamed from: i3 */
    public final int m81391i3() throws IOException {
        char c14;
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                throw m28921a("Unexpected end-of-input within/between " + this.f42531B.m28956j() + " entries");
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            int i15 = i14 + 1;
            this.f42550t = i15;
            c14 = cArr[i14];
            if (c14 > ' ') {
                if (c14 == '/') {
                    m81397o3();
                } else if (c14 != '#' || !m81402t3()) {
                    break;
                }
            } else if (c14 < ' ') {
                if (c14 == '\n') {
                    this.f42553w++;
                    this.f42554x = i15;
                } else if (c14 == '\r') {
                    m81393k3();
                } else if (c14 != '\t') {
                    m34041M1(c14);
                }
            }
        }
        return c14;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: j1 */
    public final int mo28932j1(int i14) throws IOException {
        if (this.f42567f == EnumC6659j.FIELD_NAME) {
            this.f42535F = false;
            EnumC6659j enumC6659j = this.f42532C;
            this.f42532C = null;
            this.f42567f = enumC6659j;
            if (enumC6659j == EnumC6659j.VALUE_NUMBER_INT) {
                return mo4111Y();
            }
            if (enumC6659j == EnumC6659j.START_ARRAY) {
                this.f42531B = this.f42531B.m81335m(this.f42556z, this.f42530A);
                return i14;
            }
            if (enumC6659j == EnumC6659j.START_OBJECT) {
                this.f42531B = this.f42531B.m81336n(this.f42556z, this.f42530A);
                return i14;
            }
        } else if (mo4128l1() == EnumC6659j.VALUE_NUMBER_INT) {
            return mo4111Y();
        }
        return i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        m34036H1(" in a comment", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        return;
     */
    /* renamed from: j3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m81392j3() throws java.io.IOException {
        /*
            r3 = this;
        L0:
            int r0 = r3.f42550t
            int r1 = r3.f42551u
            if (r0 < r1) goto Lc
            boolean r0 = r3.m81374O2()
            if (r0 == 0) goto L26
        Lc:
            char[] r0 = r3.f100660U
            int r1 = r3.f42550t
            int r2 = r1 + 1
            r3.f42550t = r2
            char r0 = r0[r1]
            r1 = 42
            if (r0 > r1) goto L0
            if (r0 != r1) goto L3c
            int r0 = r3.f42551u
            if (r2 < r0) goto L2d
            boolean r0 = r3.m81374O2()
            if (r0 != 0) goto L2d
        L26:
            java.lang.String r0 = " in a comment"
            r1 = 0
            r3.m34036H1(r0, r1)
            return
        L2d:
            char[] r0 = r3.f100660U
            int r1 = r3.f42550t
            char r0 = r0[r1]
            r2 = 47
            if (r0 != r2) goto L0
            int r1 = r1 + 1
            r3.f42550t = r1
            return
        L3c:
            r1 = 32
            if (r0 >= r1) goto L0
            r1 = 10
            if (r0 != r1) goto L4d
            int r0 = r3.f42553w
            int r0 = r0 + 1
            r3.f42553w = r0
            r3.f42554x = r2
            goto L0
        L4d:
            r1 = 13
            if (r0 != r1) goto L55
            r3.m81393k3()
            goto L0
        L55:
            r1 = 9
            if (r0 == r1) goto L0
            r3.m34041M1(r0)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27364g.m81392j3():void");
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: k1 */
    public final String mo28934k1() throws IOException {
        if (this.f42567f != EnumC6659j.FIELD_NAME) {
            if (mo4128l1() == EnumC6659j.VALUE_STRING) {
                return mo4132q0();
            }
            return null;
        }
        this.f42535F = false;
        EnumC6659j enumC6659j = this.f42532C;
        this.f42532C = null;
        this.f42567f = enumC6659j;
        if (enumC6659j == EnumC6659j.VALUE_STRING) {
            if (this.f100665Z) {
                this.f100665Z = false;
                m81366G2();
            }
            return this.f42533D.m95583l();
        }
        if (enumC6659j == EnumC6659j.START_ARRAY) {
            this.f42531B = this.f42531B.m81335m(this.f42556z, this.f42530A);
        } else if (enumC6659j == EnumC6659j.START_OBJECT) {
            this.f42531B = this.f42531B.m81336n(this.f42556z, this.f42530A);
        }
        return null;
    }

    @Override // cj3.AbstractC8292b
    /* renamed from: k2 */
    public void mo34013k2() throws IOException {
        char[] cArr;
        super.mo34013k2();
        this.f100663X.m90203r();
        if (!this.f100661V || (cArr = this.f100660U) == null) {
            return;
        }
        this.f100660U = null;
        this.f42548r.m74179s(cArr);
    }

    /* renamed from: k3 */
    public final void m81393k3() throws IOException {
        if (this.f42550t < this.f42551u || m81374O2()) {
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            if (cArr[i14] == '\n') {
                this.f42550t = i14 + 1;
            }
        }
        this.f42553w++;
        this.f42554x = this.f42550t;
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: l1 */
    public final EnumC6659j mo4128l1() throws IOException {
        EnumC6659j enumC6659jM81385c3;
        EnumC6659j enumC6659j = this.f42567f;
        EnumC6659j enumC6659j2 = EnumC6659j.FIELD_NAME;
        if (enumC6659j == enumC6659j2) {
            return m81378V2();
        }
        this.f42538I = 0;
        if (this.f100665Z) {
            m81399q3();
        }
        int iM81400r3 = m81400r3();
        if (iM81400r3 < 0) {
            close();
            this.f42567f = null;
            return null;
        }
        this.f42537H = null;
        if (iM81400r3 == 93 || iM81400r3 == 125) {
            m81364E2(iM81400r3);
            return this.f42567f;
        }
        if (this.f42531B.m81337p()) {
            iM81400r3 = m81396n3(iM81400r3);
            if ((this.f34949d & f100656x0) != 0 && (iM81400r3 == 93 || iM81400r3 == 125)) {
                m81364E2(iM81400r3);
                return this.f42567f;
            }
        }
        boolean zM28954g = this.f42531B.m28954g();
        if (zM28954g) {
            m81404v3();
            this.f42531B.m81341t(iM81400r3 == 34 ? m81383a3() : m81371L2(iM81400r3));
            this.f42567f = enumC6659j2;
            iM81400r3 = m81394l3();
        }
        m81403u3();
        if (iM81400r3 == 34) {
            this.f100665Z = true;
            enumC6659jM81385c3 = EnumC6659j.VALUE_STRING;
        } else if (iM81400r3 == 91) {
            if (!zM28954g) {
                this.f42531B = this.f42531B.m81335m(this.f42556z, this.f42530A);
            }
            enumC6659jM81385c3 = EnumC6659j.START_ARRAY;
        } else if (iM81400r3 == 102) {
            m81359Q2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_FALSE;
        } else if (iM81400r3 == 110) {
            m81360R2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_NULL;
        } else if (iM81400r3 == 116) {
            m81361U2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_TRUE;
        } else if (iM81400r3 == 123) {
            if (!zM28954g) {
                this.f42531B = this.f42531B.m81336n(this.f42556z, this.f42530A);
            }
            enumC6659jM81385c3 = EnumC6659j.START_OBJECT;
        } else if (iM81400r3 == 125) {
            m34039K1(iM81400r3, "expected a value");
            m81361U2();
            enumC6659jM81385c3 = EnumC6659j.VALUE_TRUE;
        } else if (iM81400r3 == 45) {
            enumC6659jM81385c3 = m81385c3();
        } else if (iM81400r3 != 46) {
            switch (iM81400r3) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    enumC6659jM81385c3 = m81387e3(iM81400r3);
                    break;
                default:
                    enumC6659jM81385c3 = m81373N2(iM81400r3);
                    break;
            }
        } else {
            enumC6659jM81385c3 = m81382Z2();
        }
        if (zM28954g) {
            this.f42532C = enumC6659jM81385c3;
            return this.f42567f;
        }
        this.f42567f = enumC6659jM81385c3;
        return enumC6659jM81385c3;
    }

    /* renamed from: l3 */
    public final int m81394l3() throws IOException {
        int i14 = this.f42550t;
        if (i14 + 4 >= this.f42551u) {
            return m81395m3(false);
        }
        char[] cArr = this.f100660U;
        char c14 = cArr[i14];
        if (c14 == ':') {
            int i15 = i14 + 1;
            this.f42550t = i15;
            char c15 = cArr[i15];
            if (c15 > ' ') {
                if (c15 == '/' || c15 == '#') {
                    return m81395m3(true);
                }
                this.f42550t = i14 + 2;
                return c15;
            }
            if (c15 == ' ' || c15 == '\t') {
                int i16 = i14 + 2;
                this.f42550t = i16;
                char c16 = cArr[i16];
                if (c16 > ' ') {
                    if (c16 == '/' || c16 == '#') {
                        return m81395m3(true);
                    }
                    this.f42550t = i14 + 3;
                    return c16;
                }
            }
            return m81395m3(true);
        }
        if (c14 == ' ' || c14 == '\t') {
            int i17 = i14 + 1;
            this.f42550t = i17;
            c14 = cArr[i17];
        }
        if (c14 != ':') {
            return m81395m3(false);
        }
        int i18 = this.f42550t;
        int i19 = i18 + 1;
        this.f42550t = i19;
        char c17 = cArr[i19];
        if (c17 > ' ') {
            if (c17 == '/' || c17 == '#') {
                return m81395m3(true);
            }
            this.f42550t = i18 + 2;
            return c17;
        }
        if (c17 == ' ' || c17 == '\t') {
            int i24 = i18 + 2;
            this.f42550t = i24;
            char c18 = cArr[i24];
            if (c18 > ' ') {
                if (c18 == '/' || c18 == '#') {
                    return m81395m3(true);
                }
                this.f42550t = i18 + 3;
                return c18;
            }
        }
        return m81395m3(true);
    }

    /* renamed from: m3 */
    public final int m81395m3(boolean z14) throws IOException {
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                m34036H1(" within/between " + this.f42531B.m28956j() + " entries", null);
                return -1;
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            int i15 = i14 + 1;
            this.f42550t = i15;
            char c14 = cArr[i14];
            if (c14 > ' ') {
                if (c14 == '/') {
                    m81397o3();
                } else if (c14 != '#' || !m81402t3()) {
                    if (z14) {
                        return c14;
                    }
                    if (c14 != ':') {
                        m34039K1(c14, "was expecting a colon to separate field name and value");
                    }
                    z14 = true;
                }
            } else if (c14 < ' ') {
                if (c14 == '\n') {
                    this.f42553w++;
                    this.f42554x = i15;
                } else if (c14 == '\r') {
                    m81393k3();
                } else if (c14 != '\t') {
                    m34041M1(c14);
                }
            }
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: n0 */
    public C32265i<EnumC6663n> mo4130n0() {
        return AbstractC8292b.f42529S;
    }

    /* renamed from: n3 */
    public final int m81396n3(int i14) throws IOException {
        if (i14 != 44) {
            m34039K1(i14, "was expecting comma to separate " + this.f42531B.m28956j() + " entries");
        }
        while (true) {
            int i15 = this.f42550t;
            if (i15 >= this.f42551u) {
                return m81391i3();
            }
            char[] cArr = this.f100660U;
            int i16 = i15 + 1;
            this.f42550t = i16;
            char c14 = cArr[i15];
            if (c14 > ' ') {
                if (c14 != '/' && c14 != '#') {
                    return c14;
                }
                this.f42550t = i15;
                return m81391i3();
            }
            if (c14 < ' ') {
                if (c14 == '\n') {
                    this.f42553w++;
                    this.f42554x = i16;
                } else if (c14 == '\r') {
                    m81393k3();
                } else if (c14 != '\t') {
                    m34041M1(c14);
                }
            }
        }
    }

    /* renamed from: o3 */
    public final void m81397o3() throws IOException {
        if ((this.f34949d & f100653D0) == 0) {
            m34039K1(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f42550t >= this.f42551u && !m81374O2()) {
            m34036H1(" in a comment", null);
        }
        char[] cArr = this.f100660U;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        char c14 = cArr[i14];
        if (c14 == '/') {
            m81398p3();
        } else if (c14 == '*') {
            m81392j3();
        } else {
            m34039K1(c14, "was expecting either '*' or '/' for a comment");
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: p1 */
    public int mo4131p1(C6650a c6650a, OutputStream outputStream) throws IOException {
        if (!this.f100665Z || this.f42567f != EnumC6659j.VALUE_STRING) {
            byte[] bArrMo4133r = mo4133r(c6650a);
            outputStream.write(bArrMo4133r);
            return bArrMo4133r.length;
        }
        byte[] bArrM74164d = this.f42548r.m74164d();
        try {
            return m81388f3(c6650a, outputStream, bArrM74164d);
        } finally {
            this.f42548r.m74175o(bArrM74164d);
        }
    }

    /* renamed from: p3 */
    public final void m81398p3() throws IOException {
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                return;
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            int i15 = i14 + 1;
            this.f42550t = i15;
            char c14 = cArr[i14];
            if (c14 < ' ') {
                if (c14 == '\n') {
                    this.f42553w++;
                    this.f42554x = i15;
                    return;
                } else if (c14 == '\r') {
                    m81393k3();
                    return;
                } else if (c14 != '\t') {
                    m34041M1(c14);
                }
            }
        }
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: q0 */
    public final String mo4132q0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            return m81368I2(enumC6659j);
        }
        if (this.f100665Z) {
            this.f100665Z = false;
            m81366G2();
        }
        return this.f42533D.m95583l();
    }

    /* renamed from: q3 */
    public final void m81399q3() throws IOException {
        this.f100665Z = false;
        int i14 = this.f42550t;
        int i15 = this.f42551u;
        char[] cArr = this.f100660U;
        while (true) {
            if (i14 >= i15) {
                this.f42550t = i14;
                if (!m81374O2()) {
                    m34036H1(": was expecting closing quote for a string value", EnumC6659j.VALUE_STRING);
                }
                i14 = this.f42550t;
                i15 = this.f42551u;
            }
            int i16 = i14 + 1;
            char c14 = cArr[i14];
            if (c14 <= '\\') {
                if (c14 == '\\') {
                    this.f42550t = i16;
                    mo34004b2();
                    i14 = this.f42550t;
                    i15 = this.f42551u;
                } else if (c14 <= '\"') {
                    if (c14 == '\"') {
                        this.f42550t = i16;
                        return;
                    } else if (c14 < ' ') {
                        this.f42550t = i16;
                        m34016n2(c14, "string value");
                    }
                }
            }
            i14 = i16;
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: r */
    public byte[] mo4133r(C6650a c6650a) throws IOException {
        byte[] bArr;
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == EnumC6659j.VALUE_EMBEDDED_OBJECT && (bArr = this.f42537H) != null) {
            return bArr;
        }
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            m34031C1("Current token (" + this.f42567f + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f100665Z) {
            try {
                this.f42537H = m81365F2(c6650a);
                this.f100665Z = false;
            } catch (IllegalArgumentException e14) {
                throw m28921a("Failed to decode VALUE_STRING as base64 (" + c6650a + "): " + e14.getMessage());
            }
        } else if (this.f42537H == null) {
            C32259c c32259cM34006d2 = m34006d2();
            m34052w1(mo4132q0(), c32259cM34006d2, c6650a);
            this.f42537H = c32259cM34006d2.m95550v();
        }
        return this.f42537H;
    }

    /* renamed from: r3 */
    public final int m81400r3() throws IOException {
        if (this.f42550t >= this.f42551u && !m81374O2()) {
            return m34005c2();
        }
        char[] cArr = this.f100660U;
        int i14 = this.f42550t;
        int i15 = i14 + 1;
        this.f42550t = i15;
        char c14 = cArr[i14];
        if (c14 > ' ') {
            if (c14 != '/' && c14 != '#') {
                return c14;
            }
            this.f42550t = i14;
            return m81401s3();
        }
        if (c14 != ' ') {
            if (c14 == '\n') {
                this.f42553w++;
                this.f42554x = i15;
            } else if (c14 == '\r') {
                m81393k3();
            } else if (c14 != '\t') {
                m34041M1(c14);
            }
        }
        while (true) {
            int i16 = this.f42550t;
            if (i16 >= this.f42551u) {
                return m81401s3();
            }
            char[] cArr2 = this.f100660U;
            int i17 = i16 + 1;
            this.f42550t = i17;
            char c15 = cArr2[i16];
            if (c15 > ' ') {
                if (c15 != '/' && c15 != '#') {
                    return c15;
                }
                this.f42550t = i16;
                return m81401s3();
            }
            if (c15 != ' ') {
                if (c15 == '\n') {
                    this.f42553w++;
                    this.f42554x = i17;
                } else if (c15 == '\r') {
                    m81393k3();
                } else if (c15 != '\t') {
                    m34041M1(c15);
                }
            }
        }
    }

    /* renamed from: s3 */
    public final int m81401s3() throws IOException {
        char c14;
        while (true) {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                return m34005c2();
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            int i15 = i14 + 1;
            this.f42550t = i15;
            c14 = cArr[i14];
            if (c14 > ' ') {
                if (c14 == '/') {
                    m81397o3();
                } else if (c14 != '#' || !m81402t3()) {
                    break;
                }
            } else if (c14 != ' ') {
                if (c14 == '\n') {
                    this.f42553w++;
                    this.f42554x = i15;
                } else if (c14 == '\r') {
                    m81393k3();
                } else if (c14 != '\t') {
                    m34041M1(c14);
                }
            }
        }
        return c14;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: t0 */
    public final char[] mo4134t0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == null) {
            return null;
        }
        int iM28959i = enumC6659j.m28959i();
        if (iM28959i != 5) {
            if (iM28959i != 6) {
                if (iM28959i != 7 && iM28959i != 8) {
                    return this.f42567f.m28957a();
                }
            } else if (this.f100665Z) {
                this.f100665Z = false;
                m81366G2();
            }
            return this.f42533D.m95590t();
        }
        if (!this.f42535F) {
            String strMo4160b = this.f42531B.mo4160b();
            int length = strMo4160b.length();
            char[] cArr = this.f42534E;
            if (cArr == null) {
                this.f42534E = this.f42548r.m74166f(length);
            } else if (cArr.length < length) {
                this.f42534E = new char[length];
            }
            strMo4160b.getChars(0, length, this.f42534E, 0);
            this.f42535F = true;
        }
        return this.f42534E;
    }

    /* renamed from: t3 */
    public final boolean m81402t3() throws IOException {
        if ((this.f34949d & f100654E0) == 0) {
            return false;
        }
        m81398p3();
        return true;
    }

    /* renamed from: u3 */
    public final void m81403u3() {
        int i14 = this.f42550t;
        this.f42555y = this.f42552v + i14;
        this.f42556z = this.f42553w;
        this.f42530A = i14 - this.f42554x;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: v */
    public AbstractC6660k mo4135v() {
        return this.f100662W;
    }

    /* renamed from: v3 */
    public final void m81404v3() {
        int i14 = this.f42550t;
        this.f100666u0 = i14;
        this.f100667v0 = this.f42553w;
        this.f100668w0 = i14 - this.f42554x;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: w0 */
    public final int mo4136w0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j == null) {
            return 0;
        }
        int iM28959i = enumC6659j.m28959i();
        if (iM28959i == 5) {
            return this.f42531B.mo4160b().length();
        }
        if (iM28959i != 6) {
            if (iM28959i != 7 && iM28959i != 8) {
                return this.f42567f.m28957a().length;
            }
        } else if (this.f100665Z) {
            this.f100665Z = false;
            m81366G2();
        }
        return this.f42533D.m95570C();
    }

    /* renamed from: w3 */
    public final char m81405w3() throws IOException {
        char c14;
        if ((this.f42550t >= this.f42551u && !m81374O2()) || (c14 = this.f100660U[this.f42550t]) < '0' || c14 > '9') {
            return '0';
        }
        if ((this.f34949d & f100657y0) == 0) {
            m34043O1("Leading zeroes not allowed");
        }
        this.f42550t++;
        if (c14 != '0') {
            return c14;
        }
        do {
            if (this.f42550t >= this.f42551u && !m81374O2()) {
                return c14;
            }
            char[] cArr = this.f100660U;
            int i14 = this.f42550t;
            c14 = cArr[i14];
            if (c14 < '0' || c14 > '9') {
                return '0';
            }
            this.f42550t = i14 + 1;
        } while (c14 == '0');
        return c14;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: x */
    public C6656g mo4137x() {
        return new C6656g(m34001Y1(), -1L, this.f42550t + this.f42552v, this.f42553w, (this.f42550t - this.f42554x) + 1);
    }

    /* renamed from: x3 */
    public final char m81406x3() throws IOException {
        char c14;
        int i14 = this.f42550t;
        if (i14 >= this.f42551u || ((c14 = this.f100660U[i14]) >= '0' && c14 <= '9')) {
            return m81405w3();
        }
        return '0';
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // bj3.AbstractC6657h
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo4139y0() throws java.io.IOException {
        /*
            r3 = this;
            bj3.j r0 = r3.f42567f
            r1 = 0
            if (r0 == 0) goto L24
            int r0 = r0.m28959i()
            r2 = 6
            if (r0 == r2) goto L14
            r2 = 7
            if (r0 == r2) goto L1d
            r2 = 8
            if (r0 == r2) goto L1d
            goto L24
        L14:
            boolean r0 = r3.f100665Z
            if (r0 == 0) goto L1d
            r3.f100665Z = r1
            r3.m81366G2()
        L1d:
            hj3.o r3 = r3.f42533D
            int r3 = r3.m95591u()
            return r3
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27364g.mo4139y0():int");
    }

    /* renamed from: y3 */
    public final void m81407y3(int i14) throws IOException {
        int i15 = this.f42550t + 1;
        this.f42550t = i15;
        if (i14 != 9) {
            if (i14 == 10) {
                this.f42553w++;
                this.f42554x = i15;
            } else if (i14 == 13) {
                m81393k3();
            } else if (i14 != 32) {
                m34038J1(i14);
            }
        }
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: z0 */
    public C6656g mo4141z0() {
        if (this.f42567f != EnumC6659j.FIELD_NAME) {
            return new C6656g(m34001Y1(), -1L, this.f42555y - 1, this.f42556z, this.f42530A);
        }
        return new C6656g(m34001Y1(), -1L, this.f42552v + (this.f100666u0 - 1), this.f100667v0, this.f100668w0);
    }

    @Deprecated
    /* renamed from: z3 */
    public char m81408z3(String str) throws IOException {
        return m81362A3(str, null);
    }

    public C27364g(C24964e c24964e, int i14, Reader reader, AbstractC6660k abstractC6660k, C30204b c30204b) {
        super(c24964e, i14);
        this.f100659T = reader;
        this.f100660U = c24964e.m74168h();
        this.f42550t = 0;
        this.f42551u = 0;
        this.f100662W = abstractC6660k;
        this.f100663X = c30204b;
        this.f100664Y = c30204b.m90198m();
        this.f100661V = true;
    }
}
