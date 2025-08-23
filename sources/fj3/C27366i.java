package fj3;

import bj3.AbstractC6657h;
import bj3.AbstractC6660k;
import bj3.C6650a;
import bj3.C6656g;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import cj3.AbstractC8292b;
import cj3.AbstractC8293c;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.fasterxml.jackson.core.JsonParseException;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ej3.C24961b;
import ej3.C24964e;
import gj3.C30203a;
import hj3.C32259c;
import hj3.C32265i;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okio.Utf8;
import org.msgpack.core.MessagePack;

/* compiled from: UTF8StreamJsonParser.java */
/* renamed from: fj3.i */
/* loaded from: classes9.dex */
public class C27366i extends AbstractC8292b {

    /* renamed from: T */
    public AbstractC6660k f100692T;

    /* renamed from: U */
    public final C30203a f100693U;

    /* renamed from: V */
    public int[] f100694V;

    /* renamed from: W */
    public boolean f100695W;

    /* renamed from: X */
    public int f100696X;

    /* renamed from: Y */
    public int f100697Y;

    /* renamed from: Z */
    public int f100698Z;

    /* renamed from: u0 */
    public int f100699u0;

    /* renamed from: v0 */
    public InputStream f100700v0;

    /* renamed from: w0 */
    public byte[] f100701w0;

    /* renamed from: x0 */
    public boolean f100702x0;

    /* renamed from: y0 */
    public static final int f100690y0 = AbstractC6657h.a.ALLOW_TRAILING_COMMA.m28950l();

    /* renamed from: z0 */
    public static final int f100691z0 = AbstractC6657h.a.ALLOW_NUMERIC_LEADING_ZEROS.m28950l();

    /* renamed from: A0 */
    public static final int f100682A0 = AbstractC6657h.a.ALLOW_NON_NUMERIC_NUMBERS.m28950l();

    /* renamed from: B0 */
    public static final int f100683B0 = AbstractC6657h.a.ALLOW_MISSING_VALUES.m28950l();

    /* renamed from: C0 */
    public static final int f100684C0 = AbstractC6657h.a.ALLOW_SINGLE_QUOTES.m28950l();

    /* renamed from: D0 */
    public static final int f100685D0 = AbstractC6657h.a.ALLOW_UNQUOTED_FIELD_NAMES.m28950l();

    /* renamed from: E0 */
    public static final int f100686E0 = AbstractC6657h.a.ALLOW_COMMENTS.m28950l();

    /* renamed from: F0 */
    public static final int f100687F0 = AbstractC6657h.a.ALLOW_YAML_COMMENTS.m28950l();

    /* renamed from: G0 */
    public static final int[] f100688G0 = C24961b.m74140j();

    /* renamed from: H0 */
    public static final int[] f100689H0 = C24961b.m74138h();

    public C27366i(C24964e c24964e, int i14, InputStream inputStream, AbstractC6660k abstractC6660k, C30203a c30203a, byte[] bArr, int i15, int i16, int i17, boolean z14) {
        super(c24964e, i14);
        this.f100694V = new int[16];
        this.f100700v0 = inputStream;
        this.f100692T = abstractC6660k;
        this.f100693U = c30203a;
        this.f100701w0 = bArr;
        this.f42550t = i15;
        this.f42551u = i16;
        this.f42554x = i15 - i17;
        this.f42552v = (-i15) + i17;
        this.f100702x0 = z14;
    }

    /* renamed from: D2 */
    private final void m81440D2(String str, int i14, int i15) throws IOException {
        if (Character.isJavaIdentifierPart((char) m81465I2(i15))) {
            m81511r3(str.substring(0, i14));
        }
    }

    /* renamed from: F3 */
    private final int m81441F3() throws IOException {
        if (this.f42550t >= this.f42551u && !m81488V2()) {
            return m34005c2();
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        int i15 = i14 + 1;
        this.f42550t = i15;
        int i16 = bArr[i14] & 255;
        if (i16 > 32) {
            if (i16 != 47 && i16 != 35) {
                return i16;
            }
            this.f42550t = i14;
            return m81442G3();
        }
        if (i16 != 32) {
            if (i16 == 10) {
                this.f42553w++;
                this.f42554x = i15;
            } else if (i16 == 13) {
                m81513u3();
            } else if (i16 != 9) {
                m34041M1(i16);
            }
        }
        while (true) {
            int i17 = this.f42550t;
            if (i17 >= this.f42551u) {
                return m81442G3();
            }
            byte[] bArr2 = this.f100701w0;
            int i18 = i17 + 1;
            this.f42550t = i18;
            int i19 = bArr2[i17] & 255;
            if (i19 > 32) {
                if (i19 != 47 && i19 != 35) {
                    return i19;
                }
                this.f42550t = i17;
                return m81442G3();
            }
            if (i19 != 32) {
                if (i19 == 10) {
                    this.f42553w++;
                    this.f42554x = i18;
                } else if (i19 == 13) {
                    m81513u3();
                } else if (i19 != 9) {
                    m34041M1(i19);
                }
            }
        }
    }

    /* renamed from: G3 */
    private final int m81442G3() throws IOException {
        int i14;
        while (true) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                return m34005c2();
            }
            byte[] bArr = this.f100701w0;
            int i15 = this.f42550t;
            int i16 = i15 + 1;
            this.f42550t = i16;
            i14 = bArr[i15] & 255;
            if (i14 > 32) {
                if (i14 == 47) {
                    m81454x3();
                } else if (i14 != 35 || !m81443H3()) {
                    break;
                }
            } else if (i14 != 32) {
                if (i14 == 10) {
                    this.f42553w++;
                    this.f42554x = i16;
                } else if (i14 == 13) {
                    m81513u3();
                } else if (i14 != 9) {
                    m34041M1(i14);
                }
            }
        }
        return i14;
    }

    /* renamed from: H3 */
    private final boolean m81443H3() throws IOException {
        if ((this.f34949d & f100687F0) == 0) {
            return false;
        }
        m81455y3();
        return true;
    }

    /* renamed from: I3 */
    private final void m81444I3() {
        this.f42556z = this.f42553w;
        int i14 = this.f42550t;
        this.f42555y = this.f42552v + i14;
        this.f42530A = i14 - this.f42554x;
    }

    /* renamed from: J3 */
    private final void m81445J3() {
        this.f100698Z = this.f42553w;
        int i14 = this.f42550t;
        this.f100697Y = i14;
        this.f100699u0 = i14 - this.f42554x;
    }

    /* renamed from: L3 */
    private final void m81446L3(int i14) throws IOException {
        int i15 = this.f42550t + 1;
        this.f42550t = i15;
        if (i14 != 9) {
            if (i14 == 10) {
                this.f42553w++;
                this.f42554x = i15;
            } else if (i14 == 13) {
                m81513u3();
            } else if (i14 != 32) {
                m34038J1(i14);
            }
        }
    }

    /* renamed from: a3 */
    private final void m81447a3(String str, int i14) throws IOException {
        int i15;
        int i16;
        int length = str.length();
        do {
            if ((this.f42550t >= this.f42551u && !m81488V2()) || this.f100701w0[this.f42550t] != str.charAt(i14)) {
                m81511r3(str.substring(0, i14));
            }
            i15 = this.f42550t + 1;
            this.f42550t = i15;
            i14++;
        } while (i14 < length);
        if ((i15 < this.f42551u || m81488V2()) && (i16 = this.f100701w0[this.f42550t] & 255) >= 48 && i16 != 93 && i16 != 125) {
            m81440D2(str, i14, i16);
        }
    }

    /* renamed from: c3 */
    private final EnumC6659j m81448c3() {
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

    /* renamed from: d3 */
    private final EnumC6659j m81449d3(int i14) throws IOException {
        if (i14 == 34) {
            this.f100695W = true;
            EnumC6659j enumC6659j = EnumC6659j.VALUE_STRING;
            this.f42567f = enumC6659j;
            return enumC6659j;
        }
        if (i14 == 45) {
            EnumC6659j enumC6659jM81503j3 = m81503j3();
            this.f42567f = enumC6659jM81503j3;
            return enumC6659jM81503j3;
        }
        if (i14 == 46) {
            EnumC6659j enumC6659jM81501h3 = m81501h3();
            this.f42567f = enumC6659jM81501h3;
            return enumC6659jM81501h3;
        }
        if (i14 == 91) {
            this.f42531B = this.f42531B.m81335m(this.f42556z, this.f42530A);
            EnumC6659j enumC6659j2 = EnumC6659j.START_ARRAY;
            this.f42567f = enumC6659j2;
            return enumC6659j2;
        }
        if (i14 == 102) {
            m81492X2();
            EnumC6659j enumC6659j3 = EnumC6659j.VALUE_FALSE;
            this.f42567f = enumC6659j3;
            return enumC6659j3;
        }
        if (i14 == 110) {
            m81494Y2();
            EnumC6659j enumC6659j4 = EnumC6659j.VALUE_NULL;
            this.f42567f = enumC6659j4;
            return enumC6659j4;
        }
        if (i14 == 116) {
            m81498b3();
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
                EnumC6659j enumC6659jM81505l3 = m81505l3(i14);
                this.f42567f = enumC6659jM81505l3;
                return enumC6659jM81505l3;
            default:
                EnumC6659j enumC6659jM81486U2 = m81486U2(i14);
                this.f42567f = enumC6659jM81486U2;
                return enumC6659jM81486U2;
        }
    }

    /* renamed from: e3 */
    public static final int m81450e3(int i14, int i15) {
        return i15 == 4 ? i14 : i14 | ((-1) << (i15 << 3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        m34036H1(" in a comment", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0049, code lost:
    
        return;
     */
    /* renamed from: t3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m81451t3() throws java.io.IOException {
        /*
            r5 = this;
            int[] r0 = ej3.C24961b.m74137g()
        L4:
            int r1 = r5.f42550t
            int r2 = r5.f42551u
            if (r1 < r2) goto L10
            boolean r1 = r5.m81488V2()
            if (r1 == 0) goto L43
        L10:
            byte[] r1 = r5.f100701w0
            int r2 = r5.f42550t
            int r3 = r2 + 1
            r5.f42550t = r3
            r1 = r1[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = r0[r1]
            if (r2 == 0) goto L4
            r4 = 2
            if (r2 == r4) goto L6e
            r4 = 3
            if (r2 == r4) goto L6a
            r4 = 4
            if (r2 == r4) goto L66
            r4 = 10
            if (r2 == r4) goto L5d
            r4 = 13
            if (r2 == r4) goto L59
            r4 = 42
            if (r2 == r4) goto L39
            r5.m81507n3(r1)
            goto L4
        L39:
            int r1 = r5.f42551u
            if (r3 < r1) goto L4a
            boolean r1 = r5.m81488V2()
            if (r1 != 0) goto L4a
        L43:
            java.lang.String r0 = " in a comment"
            r1 = 0
            r5.m34036H1(r0, r1)
            return
        L4a:
            byte[] r1 = r5.f100701w0
            int r2 = r5.f42550t
            r1 = r1[r2]
            r3 = 47
            if (r1 != r3) goto L4
            int r2 = r2 + 1
            r5.f42550t = r2
            return
        L59:
            r5.m81513u3()
            goto L4
        L5d:
            int r1 = r5.f42553w
            int r1 = r1 + 1
            r5.f42553w = r1
            r5.f42554x = r3
            goto L4
        L66:
            r5.m81458C3(r1)
            goto L4
        L6a:
            r5.m81457B3()
            goto L4
        L6e:
            r5.m81456A3()
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27366i.m81451t3():void");
    }

    /* renamed from: v3 */
    private final int m81452v3() throws IOException {
        int i14 = this.f42550t;
        if (i14 + 4 >= this.f42551u) {
            return m81453w3(false);
        }
        byte[] bArr = this.f100701w0;
        byte b14 = bArr[i14];
        if (b14 == 58) {
            int i15 = i14 + 1;
            this.f42550t = i15;
            byte b15 = bArr[i15];
            if (b15 > 32) {
                if (b15 == 47 || b15 == 35) {
                    return m81453w3(true);
                }
                this.f42550t = i14 + 2;
                return b15;
            }
            if (b15 == 32 || b15 == 9) {
                int i16 = i14 + 2;
                this.f42550t = i16;
                byte b16 = bArr[i16];
                if (b16 > 32) {
                    if (b16 == 47 || b16 == 35) {
                        return m81453w3(true);
                    }
                    this.f42550t = i14 + 3;
                    return b16;
                }
            }
            return m81453w3(true);
        }
        if (b14 == 32 || b14 == 9) {
            int i17 = i14 + 1;
            this.f42550t = i17;
            b14 = bArr[i17];
        }
        if (b14 != 58) {
            return m81453w3(false);
        }
        int i18 = this.f42550t;
        int i19 = i18 + 1;
        this.f42550t = i19;
        byte b17 = bArr[i19];
        if (b17 > 32) {
            if (b17 == 47 || b17 == 35) {
                return m81453w3(true);
            }
            this.f42550t = i18 + 2;
            return b17;
        }
        if (b17 == 32 || b17 == 9) {
            int i24 = i18 + 2;
            this.f42550t = i24;
            byte b18 = bArr[i24];
            if (b18 > 32) {
                if (b18 == 47 || b18 == 35) {
                    return m81453w3(true);
                }
                this.f42550t = i18 + 3;
                return b18;
            }
        }
        return m81453w3(true);
    }

    /* renamed from: w3 */
    private final int m81453w3(boolean z14) throws IOException {
        while (true) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                m34036H1(" within/between " + this.f42531B.m28956j() + " entries", null);
                return -1;
            }
            byte[] bArr = this.f100701w0;
            int i14 = this.f42550t;
            int i15 = i14 + 1;
            this.f42550t = i15;
            int i16 = bArr[i14] & 255;
            if (i16 > 32) {
                if (i16 == 47) {
                    m81454x3();
                } else if (i16 != 35 || !m81443H3()) {
                    if (z14) {
                        return i16;
                    }
                    if (i16 != 58) {
                        m34039K1(i16, "was expecting a colon to separate field name and value");
                    }
                    z14 = true;
                }
            } else if (i16 != 32) {
                if (i16 == 10) {
                    this.f42553w++;
                    this.f42554x = i15;
                } else if (i16 == 13) {
                    m81513u3();
                } else if (i16 != 9) {
                    m34041M1(i16);
                }
            }
        }
    }

    /* renamed from: x3 */
    private final void m81454x3() throws IOException {
        if ((this.f34949d & f100686E0) == 0) {
            m34039K1(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f42550t >= this.f42551u && !m81488V2()) {
            m34036H1(" in a comment", null);
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        int i15 = bArr[i14] & 255;
        if (i15 == 47) {
            m81455y3();
        } else if (i15 == 42) {
            m81451t3();
        } else {
            m34039K1(i15, "was expecting either '*' or '/' for a comment");
        }
    }

    /* renamed from: y3 */
    private final void m81455y3() throws IOException {
        int[] iArrM74137g = C24961b.m74137g();
        while (true) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                return;
            }
            byte[] bArr = this.f100701w0;
            int i14 = this.f42550t;
            int i15 = i14 + 1;
            this.f42550t = i15;
            int i16 = bArr[i14] & 255;
            int i17 = iArrM74137g[i16];
            if (i17 != 0) {
                if (i17 == 2) {
                    m81456A3();
                } else if (i17 == 3) {
                    m81457B3();
                } else if (i17 == 4) {
                    m81458C3(i16);
                } else if (i17 == 10) {
                    this.f42553w++;
                    this.f42554x = i15;
                    return;
                } else if (i17 == 13) {
                    m81513u3();
                    return;
                } else if (i17 != 42 && i17 < 0) {
                    m81507n3(i16);
                }
            }
        }
    }

    /* renamed from: A3 */
    public final void m81456A3() throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        int i15 = i14 + 1;
        this.f42550t = i15;
        byte b14 = bArr[i14];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i15);
        }
    }

    /* renamed from: B3 */
    public final void m81457B3() throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        int i15 = i14 + 1;
        this.f42550t = i15;
        byte b14 = bArr[i14];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i15);
        }
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr2 = this.f100701w0;
        int i16 = this.f42550t;
        int i17 = i16 + 1;
        this.f42550t = i17;
        byte b15 = bArr2[i16];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            m81510q3(b15 & 255, i17);
        }
    }

    /* renamed from: C3 */
    public final void m81458C3(int i14) throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i15 = this.f42550t;
        int i16 = i15 + 1;
        this.f42550t = i16;
        byte b14 = bArr[i15];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i16);
        }
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr2 = this.f100701w0;
        int i17 = this.f42550t;
        int i18 = i17 + 1;
        this.f42550t = i18;
        byte b15 = bArr2[i17];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            m81510q3(b15 & 255, i18);
        }
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr3 = this.f100701w0;
        int i19 = this.f42550t;
        int i24 = i19 + 1;
        this.f42550t = i24;
        byte b16 = bArr3[i19];
        if ((b16 & MessagePack.Code.NIL) != 128) {
            m81510q3(b16 & 255, i24);
        }
    }

    /* renamed from: D3 */
    public final int m81459D3() throws IOException {
        while (true) {
            int i14 = this.f42550t;
            if (i14 >= this.f42551u) {
                return m81461E3();
            }
            byte[] bArr = this.f100701w0;
            int i15 = i14 + 1;
            this.f42550t = i15;
            int i16 = bArr[i14] & 255;
            if (i16 > 32) {
                if (i16 != 47 && i16 != 35) {
                    return i16;
                }
                this.f42550t = i14;
                return m81461E3();
            }
            if (i16 != 32) {
                if (i16 == 10) {
                    this.f42553w++;
                    this.f42554x = i15;
                } else if (i16 == 13) {
                    m81513u3();
                } else if (i16 != 9) {
                    m34041M1(i16);
                }
            }
        }
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: E0 */
    public int mo28914E0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_NUMBER_INT && enumC6659j != EnumC6659j.VALUE_NUMBER_FLOAT) {
            return super.mo28915J0(0);
        }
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

    /* renamed from: E2 */
    public final void m81460E2() throws JsonParseException {
        m81444I3();
        if (!this.f42531B.m28953f()) {
            m34014l2(93, '}');
        }
        this.f42531B = this.f42531B.m81334l();
    }

    /* renamed from: E3 */
    public final int m81461E3() throws IOException {
        int i14;
        while (true) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                throw m28921a("Unexpected end-of-input within/between " + this.f42531B.m28956j() + " entries");
            }
            byte[] bArr = this.f100701w0;
            int i15 = this.f42550t;
            int i16 = i15 + 1;
            this.f42550t = i16;
            i14 = bArr[i15] & 255;
            if (i14 > 32) {
                if (i14 == 47) {
                    m81454x3();
                } else if (i14 != 35 || !m81443H3()) {
                    break;
                }
            } else if (i14 != 32) {
                if (i14 == 10) {
                    this.f42553w++;
                    this.f42554x = i16;
                } else if (i14 == 13) {
                    m81513u3();
                } else if (i14 != 9) {
                    m34041M1(i14);
                }
            }
        }
        return i14;
    }

    /* renamed from: F2 */
    public final void m81462F2() throws JsonParseException {
        m81444I3();
        if (!this.f42531B.m28954g()) {
            m34014l2(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, ']');
        }
        this.f42531B = this.f42531B.m81334l();
    }

    /* renamed from: G2 */
    public final EnumC6659j m81463G2(int i14) throws JsonParseException {
        if (i14 == 125) {
            m81462F2();
            EnumC6659j enumC6659j = EnumC6659j.END_OBJECT;
            this.f42567f = enumC6659j;
            return enumC6659j;
        }
        m81460E2();
        EnumC6659j enumC6659j2 = EnumC6659j.END_ARRAY;
        this.f42567f = enumC6659j2;
        return enumC6659j2;
    }

    /* renamed from: H2 */
    public final byte[] m81464H2(C6650a c6650a) throws IOException {
        C32259c c32259cM34006d2 = m34006d2();
        while (true) {
            if (this.f42550t >= this.f42551u) {
                m81490W2();
            }
            byte[] bArr = this.f100701w0;
            int i14 = this.f42550t;
            this.f42550t = i14 + 1;
            int i15 = bArr[i14] & 255;
            if (i15 > 32) {
                int iM28829h = c6650a.m28829h(i15);
                if (iM28829h < 0) {
                    if (i15 == 34) {
                        return c32259cM34006d2.m95550v();
                    }
                    iM28829h = m34003a2(c6650a, i15, 0);
                    if (iM28829h < 0) {
                        continue;
                    }
                }
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr2 = this.f100701w0;
                int i16 = this.f42550t;
                this.f42550t = i16 + 1;
                int i17 = bArr2[i16] & 255;
                int iM28829h2 = c6650a.m28829h(i17);
                if (iM28829h2 < 0) {
                    iM28829h2 = m34003a2(c6650a, i17, 1);
                }
                int i18 = (iM28829h << 6) | iM28829h2;
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr3 = this.f100701w0;
                int i19 = this.f42550t;
                this.f42550t = i19 + 1;
                int i24 = bArr3[i19] & 255;
                int iM28829h3 = c6650a.m28829h(i24);
                if (iM28829h3 < 0) {
                    if (iM28829h3 != -2) {
                        if (i24 == 34) {
                            c32259cM34006d2.m95540b(i18 >> 4);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                            return c32259cM34006d2.m95550v();
                        }
                        iM28829h3 = m34003a2(c6650a, i24, 2);
                    }
                    if (iM28829h3 == -2) {
                        if (this.f42550t >= this.f42551u) {
                            m81490W2();
                        }
                        byte[] bArr4 = this.f100701w0;
                        int i25 = this.f42550t;
                        this.f42550t = i25 + 1;
                        int i26 = bArr4[i25] & 255;
                        if (!c6650a.m28846z(i26) && m34003a2(c6650a, i26, 3) != -2) {
                            throw m34026y2(c6650a, i26, 3, "expected padding character '" + c6650a.m28840t() + "'");
                        }
                        c32259cM34006d2.m95540b(i18 >> 4);
                    }
                }
                int i27 = (i18 << 6) | iM28829h3;
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr5 = this.f100701w0;
                int i28 = this.f42550t;
                this.f42550t = i28 + 1;
                int i29 = bArr5[i28] & 255;
                int iM28829h4 = c6650a.m28829h(i29);
                if (iM28829h4 < 0) {
                    if (iM28829h4 != -2) {
                        if (i29 == 34) {
                            c32259cM34006d2.m95542d(i27 >> 2);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                            return c32259cM34006d2.m95550v();
                        }
                        iM28829h4 = m34003a2(c6650a, i29, 3);
                    }
                    if (iM28829h4 == -2) {
                        c32259cM34006d2.m95542d(i27 >> 2);
                    }
                }
                c32259cM34006d2.m95541c((i27 << 6) | iM28829h4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* renamed from: I2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m81465I2(int r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = r7 & 255(0xff, float:3.57E-43)
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L69
            r1 = r7 & 224(0xe0, float:3.14E-43)
            r2 = 2
            r3 = 1
            r4 = 192(0xc0, float:2.69E-43)
            if (r1 != r4) goto L12
            r0 = r7 & 31
        L10:
            r7 = r3
            goto L2c
        L12:
            r1 = r7 & 240(0xf0, float:3.36E-43)
            r4 = 224(0xe0, float:3.14E-43)
            if (r1 != r4) goto L1c
            r0 = r7 & 15
            r7 = r2
            goto L2c
        L1c:
            r1 = r7 & 248(0xf8, float:3.48E-43)
            r4 = 240(0xf0, float:3.36E-43)
            if (r1 != r4) goto L26
            r0 = r7 & 7
            r7 = 3
            goto L2c
        L26:
            r7 = r7 & 255(0xff, float:3.57E-43)
            r6.m81508o3(r7)
            goto L10
        L2c:
            int r1 = r6.m81481R3()
            r4 = r1 & 192(0xc0, float:2.69E-43)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == r5) goto L3b
            r4 = r1 & 255(0xff, float:3.57E-43)
            r6.m81509p3(r4)
        L3b:
            int r0 = r0 << 6
            r1 = r1 & 63
            r0 = r0 | r1
            if (r7 <= r3) goto L69
            int r1 = r6.m81481R3()
            r3 = r1 & 192(0xc0, float:2.69E-43)
            if (r3 == r5) goto L4f
            r3 = r1 & 255(0xff, float:3.57E-43)
            r6.m81509p3(r3)
        L4f:
            int r0 = r0 << 6
            r1 = r1 & 63
            r0 = r0 | r1
            if (r7 <= r2) goto L69
            int r7 = r6.m81481R3()
            r1 = r7 & 192(0xc0, float:2.69E-43)
            if (r1 == r5) goto L63
            r1 = r7 & 255(0xff, float:3.57E-43)
            r6.m81509p3(r1)
        L63:
            int r6 = r0 << 6
            r7 = r7 & 63
            r6 = r6 | r7
            return r6
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27366i.m81465I2(int):int");
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: J0 */
    public int mo28915J0(int i14) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_NUMBER_INT && enumC6659j != EnumC6659j.VALUE_NUMBER_FLOAT) {
            return super.mo28915J0(i14);
        }
        int i15 = this.f42538I;
        if ((i15 & 1) == 0) {
            if (i15 == 0) {
                return m34009g2();
            }
            if ((i15 & 1) == 0) {
                m34022t2();
            }
        }
        return this.f42539J;
    }

    /* renamed from: J2 */
    public final int m81466J2(int i14) throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i15 = this.f42550t;
        int i16 = i15 + 1;
        this.f42550t = i16;
        byte b14 = bArr[i15];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i16);
        }
        return ((i14 & 31) << 6) | (b14 & Utf8.REPLACEMENT_BYTE);
    }

    /* renamed from: K2 */
    public final int m81467K2(int i14) throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        int i15 = i14 & 15;
        byte[] bArr = this.f100701w0;
        int i16 = this.f42550t;
        int i17 = i16 + 1;
        this.f42550t = i17;
        byte b14 = bArr[i16];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i17);
        }
        int i18 = (i15 << 6) | (b14 & Utf8.REPLACEMENT_BYTE);
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr2 = this.f100701w0;
        int i19 = this.f42550t;
        int i24 = i19 + 1;
        this.f42550t = i24;
        byte b15 = bArr2[i19];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            m81510q3(b15 & 255, i24);
        }
        return (i18 << 6) | (b15 & Utf8.REPLACEMENT_BYTE);
    }

    /* renamed from: K3 */
    public final int m81468K3() throws IOException {
        int i14;
        if ((this.f42550t >= this.f42551u && !m81488V2()) || (i14 = this.f100701w0[this.f42550t] & 255) < 48 || i14 > 57) {
            return 48;
        }
        if ((this.f34949d & f100691z0) == 0) {
            m34043O1("Leading zeroes not allowed");
        }
        this.f42550t++;
        if (i14 != 48) {
            return i14;
        }
        do {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                return i14;
            }
            byte[] bArr = this.f100701w0;
            int i15 = this.f42550t;
            i14 = bArr[i15] & 255;
            if (i14 < 48 || i14 > 57) {
                return 48;
            }
            this.f42550t = i15 + 1;
        } while (i14 == 48);
        return i14;
    }

    /* renamed from: L2 */
    public final int m81469L2(int i14) throws IOException {
        int i15 = i14 & 15;
        byte[] bArr = this.f100701w0;
        int i16 = this.f42550t;
        int i17 = i16 + 1;
        this.f42550t = i17;
        byte b14 = bArr[i16];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i17);
        }
        int i18 = (i15 << 6) | (b14 & Utf8.REPLACEMENT_BYTE);
        byte[] bArr2 = this.f100701w0;
        int i19 = this.f42550t;
        int i24 = i19 + 1;
        this.f42550t = i24;
        byte b15 = bArr2[i19];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            m81510q3(b15 & 255, i24);
        }
        return (i18 << 6) | (b15 & Utf8.REPLACEMENT_BYTE);
    }

    /* renamed from: M2 */
    public final int m81470M2(int i14) throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i15 = this.f42550t;
        int i16 = i15 + 1;
        this.f42550t = i16;
        byte b14 = bArr[i15];
        if ((b14 & MessagePack.Code.NIL) != 128) {
            m81510q3(b14 & 255, i16);
        }
        int i17 = ((i14 & 7) << 6) | (b14 & Utf8.REPLACEMENT_BYTE);
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr2 = this.f100701w0;
        int i18 = this.f42550t;
        int i19 = i18 + 1;
        this.f42550t = i19;
        byte b15 = bArr2[i18];
        if ((b15 & MessagePack.Code.NIL) != 128) {
            m81510q3(b15 & 255, i19);
        }
        int i24 = (i17 << 6) | (b15 & Utf8.REPLACEMENT_BYTE);
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr3 = this.f100701w0;
        int i25 = this.f42550t;
        int i26 = i25 + 1;
        this.f42550t = i26;
        byte b16 = bArr3[i25];
        if ((b16 & MessagePack.Code.NIL) != 128) {
            m81510q3(b16 & 255, i26);
        }
        return ((i24 << 6) | (b16 & Utf8.REPLACEMENT_BYTE)) - 65536;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    /* renamed from: M3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m81471M3(int[] r18, int r19, int r20) throws com.fasterxml.jackson.core.JsonParseException {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27366i.m81471M3(int[], int, int):java.lang.String");
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: N0 */
    public String mo28918N0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            return enumC6659j == EnumC6659j.FIELD_NAME ? mo4138y() : super.mo28919V0(null);
        }
        if (!this.f100695W) {
            return this.f42533D.m95583l();
        }
        this.f100695W = false;
        return m81472N2();
    }

    /* renamed from: N2 */
    public String m81472N2() throws IOException {
        int i14 = this.f42550t;
        if (i14 >= this.f42551u) {
            m81490W2();
            i14 = this.f42550t;
        }
        char[] cArrM95584m = this.f42533D.m95584m();
        int[] iArr = f100688G0;
        int iMin = Math.min(this.f42551u, cArrM95584m.length + i14);
        byte[] bArr = this.f100701w0;
        int i15 = 0;
        while (true) {
            if (i14 >= iMin) {
                break;
            }
            int i16 = bArr[i14] & 255;
            if (iArr[i16] == 0) {
                i14++;
                cArrM95584m[i15] = (char) i16;
                i15++;
            } else if (i16 == 34) {
                this.f42550t = i14 + 1;
                return this.f42533D.m95568A(i15);
            }
        }
        this.f42550t = i14;
        m81476P2(cArrM95584m, i15);
        return this.f42533D.m95583l();
    }

    /* renamed from: N3 */
    public final String m81473N3(int i14, int i15) throws JsonParseException {
        int iM81450e3 = m81450e3(i14, i15);
        String strM90181w = this.f100693U.m90181w(iM81450e3);
        if (strM90181w != null) {
            return strM90181w;
        }
        int[] iArr = this.f100694V;
        iArr[0] = iM81450e3;
        return m81471M3(iArr, 1, i15);
    }

    /* renamed from: O2 */
    public void m81474O2() throws IOException {
        int i14 = this.f42550t;
        if (i14 >= this.f42551u) {
            m81490W2();
            i14 = this.f42550t;
        }
        char[] cArrM95584m = this.f42533D.m95584m();
        int[] iArr = f100688G0;
        int iMin = Math.min(this.f42551u, cArrM95584m.length + i14);
        byte[] bArr = this.f100701w0;
        int i15 = 0;
        while (true) {
            if (i14 >= iMin) {
                break;
            }
            int i16 = bArr[i14] & 255;
            if (iArr[i16] == 0) {
                i14++;
                cArrM95584m[i15] = (char) i16;
                i15++;
            } else if (i16 == 34) {
                this.f42550t = i14 + 1;
                this.f42533D.m95569B(i15);
                return;
            }
        }
        this.f42550t = i14;
        m81476P2(cArrM95584m, i15);
    }

    /* renamed from: O3 */
    public final String m81475O3(int i14, int i15, int i16) throws JsonParseException {
        int iM81450e3 = m81450e3(i15, i16);
        String strM90182x = this.f100693U.m90182x(i14, iM81450e3);
        if (strM90182x != null) {
            return strM90182x;
        }
        int[] iArr = this.f100694V;
        iArr[0] = i14;
        iArr[1] = iM81450e3;
        return m81471M3(iArr, 2, i16);
    }

    /* renamed from: P2 */
    public final void m81476P2(char[] cArr, int i14) throws IOException {
        int[] iArr = f100688G0;
        byte[] bArr = this.f100701w0;
        while (true) {
            int i15 = this.f42550t;
            if (i15 >= this.f42551u) {
                m81490W2();
                i15 = this.f42550t;
            }
            int i16 = 0;
            if (i14 >= cArr.length) {
                cArr = this.f42533D.m95587p();
                i14 = 0;
            }
            int iMin = Math.min(this.f42551u, (cArr.length - i14) + i15);
            while (true) {
                if (i15 >= iMin) {
                    this.f42550t = i15;
                    break;
                }
                int i17 = i15 + 1;
                int iMo34004b2 = bArr[i15] & 255;
                int i18 = iArr[iMo34004b2];
                if (i18 != 0) {
                    this.f42550t = i17;
                    if (iMo34004b2 == 34) {
                        this.f42533D.m95569B(i14);
                        return;
                    }
                    if (i18 == 1) {
                        iMo34004b2 = mo34004b2();
                    } else if (i18 == 2) {
                        iMo34004b2 = m81466J2(iMo34004b2);
                    } else if (i18 == 3) {
                        iMo34004b2 = this.f42551u - i17 >= 2 ? m81469L2(iMo34004b2) : m81467K2(iMo34004b2);
                    } else if (i18 == 4) {
                        int iM81470M2 = m81470M2(iMo34004b2);
                        int i19 = i14 + 1;
                        cArr[i14] = (char) ((iM81470M2 >> 10) | 55296);
                        if (i19 >= cArr.length) {
                            cArr = this.f42533D.m95587p();
                            i14 = 0;
                        } else {
                            i14 = i19;
                        }
                        iMo34004b2 = (iM81470M2 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                    } else if (iMo34004b2 < 32) {
                        m34016n2(iMo34004b2, "string value");
                    } else {
                        m81507n3(iMo34004b2);
                    }
                    if (i14 >= cArr.length) {
                        cArr = this.f42533D.m95587p();
                    } else {
                        i16 = i14;
                    }
                    i14 = i16 + 1;
                    cArr[i16] = (char) iMo34004b2;
                } else {
                    cArr[i14] = (char) iMo34004b2;
                    i15 = i17;
                    i14++;
                }
            }
        }
    }

    /* renamed from: P3 */
    public final String m81477P3(int i14, int i15, int i16, int i17) throws JsonParseException {
        int iM81450e3 = m81450e3(i16, i17);
        String strM90183y = this.f100693U.m90183y(i14, i15, iM81450e3);
        if (strM90183y != null) {
            return strM90183y;
        }
        int[] iArr = this.f100694V;
        iArr[0] = i14;
        iArr[1] = i15;
        iArr[2] = m81450e3(iM81450e3, i17);
        return m81471M3(iArr, 3, i17);
    }

    /* renamed from: Q2 */
    public final String m81478Q2(EnumC6659j enumC6659j) {
        if (enumC6659j == null) {
            return null;
        }
        int iM28959i = enumC6659j.m28959i();
        return iM28959i != 5 ? (iM28959i == 6 || iM28959i == 7 || iM28959i == 8) ? this.f42533D.m95583l() : enumC6659j.m28958b() : this.f42531B.mo4160b();
    }

    /* renamed from: Q3 */
    public final String m81479Q3(int[] iArr, int i14, int i15, int i16) throws JsonParseException {
        if (i14 >= iArr.length) {
            iArr = AbstractC8292b.m33995w2(iArr, iArr.length);
            this.f100694V = iArr;
        }
        int i17 = i14 + 1;
        iArr[i14] = m81450e3(i15, i16);
        String strM90184z = this.f100693U.m90184z(iArr, i17);
        return strM90184z == null ? m81471M3(iArr, i17, i16) : strM90184z;
    }

    /* renamed from: R2 */
    public EnumC6659j m81480R2() throws IOException {
        char[] cArrM95584m = this.f42533D.m95584m();
        int[] iArr = f100688G0;
        byte[] bArr = this.f100701w0;
        int i14 = 0;
        while (true) {
            if (this.f42550t >= this.f42551u) {
                m81490W2();
            }
            if (i14 >= cArrM95584m.length) {
                cArrM95584m = this.f42533D.m95587p();
                i14 = 0;
            }
            int i15 = this.f42551u;
            int length = this.f42550t + (cArrM95584m.length - i14);
            if (length < i15) {
                i15 = length;
            }
            while (true) {
                int i16 = this.f42550t;
                if (i16 < i15) {
                    int i17 = i16 + 1;
                    this.f42550t = i17;
                    int iMo34004b2 = bArr[i16] & 255;
                    if (iMo34004b2 == 39) {
                        this.f42533D.m95569B(i14);
                        return EnumC6659j.VALUE_STRING;
                    }
                    int i18 = iArr[iMo34004b2];
                    if (i18 == 0 || iMo34004b2 == 34) {
                        cArrM95584m[i14] = (char) iMo34004b2;
                        i14++;
                    } else {
                        if (i18 == 1) {
                            iMo34004b2 = mo34004b2();
                        } else if (i18 == 2) {
                            iMo34004b2 = m81466J2(iMo34004b2);
                        } else if (i18 == 3) {
                            iMo34004b2 = this.f42551u - i17 >= 2 ? m81469L2(iMo34004b2) : m81467K2(iMo34004b2);
                        } else if (i18 != 4) {
                            if (iMo34004b2 < 32) {
                                m34016n2(iMo34004b2, "string value");
                            }
                            m81507n3(iMo34004b2);
                        } else {
                            int iM81470M2 = m81470M2(iMo34004b2);
                            int i19 = i14 + 1;
                            cArrM95584m[i14] = (char) ((iM81470M2 >> 10) | 55296);
                            if (i19 >= cArrM95584m.length) {
                                cArrM95584m = this.f42533D.m95587p();
                                i14 = 0;
                            } else {
                                i14 = i19;
                            }
                            iMo34004b2 = 56320 | (iM81470M2 & 1023);
                        }
                        if (i14 >= cArrM95584m.length) {
                            cArrM95584m = this.f42533D.m95587p();
                            i14 = 0;
                        }
                        cArrM95584m[i14] = (char) iMo34004b2;
                        i14++;
                    }
                }
            }
        }
    }

    /* renamed from: R3 */
    public final int m81481R3() throws IOException {
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        return bArr[i14] & 255;
    }

    /* renamed from: S2 */
    public EnumC6659j m81482S2(int i14, boolean z14) throws IOException {
        String str;
        while (i14 == 73) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                m34037I1(EnumC6659j.VALUE_NUMBER_FLOAT);
            }
            byte[] bArr = this.f100701w0;
            int i15 = this.f42550t;
            this.f42550t = i15 + 1;
            i14 = bArr[i15];
            if (i14 != 78) {
                if (i14 != 110) {
                    break;
                }
                str = z14 ? "-Infinity" : "+Infinity";
            } else {
                str = z14 ? "-INF" : "+INF";
            }
            m81496Z2(str, 3);
            if ((this.f34949d & f100682A0) != 0) {
                return m33996A2(str, z14 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            m34032D1("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
        }
        m34050V1(i14, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    /* renamed from: S3 */
    public final String m81483S3(int[] iArr, int i14, int i15, int i16, int i17) throws IOException {
        int[] iArr2 = f100689H0;
        while (true) {
            if (iArr2[i16] != 0) {
                if (i16 == 34) {
                    break;
                }
                if (i16 != 92) {
                    m34016n2(i16, "name");
                } else {
                    i16 = mo34004b2();
                }
                if (i16 > 127) {
                    int i18 = 0;
                    if (i17 >= 4) {
                        if (i14 >= iArr.length) {
                            iArr = AbstractC8292b.m33995w2(iArr, iArr.length);
                            this.f100694V = iArr;
                        }
                        iArr[i14] = i15;
                        i14++;
                        i15 = 0;
                        i17 = 0;
                    }
                    if (i16 < 2048) {
                        i15 = (i15 << 8) | (i16 >> 6) | 192;
                        i17++;
                    } else {
                        int i19 = (i15 << 8) | (i16 >> 12) | 224;
                        int i24 = i17 + 1;
                        if (i24 >= 4) {
                            if (i14 >= iArr.length) {
                                iArr = AbstractC8292b.m33995w2(iArr, iArr.length);
                                this.f100694V = iArr;
                            }
                            iArr[i14] = i19;
                            i14++;
                            i24 = 0;
                        } else {
                            i18 = i19;
                        }
                        i15 = (i18 << 8) | ((i16 >> 6) & 63) | 128;
                        i17 = i24 + 1;
                    }
                    i16 = (i16 & 63) | 128;
                }
            }
            if (i17 < 4) {
                i17++;
                i15 = (i15 << 8) | i16;
            } else {
                if (i14 >= iArr.length) {
                    iArr = AbstractC8292b.m33995w2(iArr, iArr.length);
                    this.f100694V = iArr;
                }
                iArr[i14] = i15;
                i15 = i16;
                i14++;
                i17 = 1;
            }
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                m34036H1(" in field name", EnumC6659j.FIELD_NAME);
            }
            byte[] bArr = this.f100701w0;
            int i25 = this.f42550t;
            this.f42550t = i25 + 1;
            i16 = bArr[i25] & 255;
        }
        if (i17 > 0) {
            if (i14 >= iArr.length) {
                iArr = AbstractC8292b.m33995w2(iArr, iArr.length);
                this.f100694V = iArr;
            }
            iArr[i14] = m81450e3(i15, i17);
            i14++;
        }
        String strM90184z = this.f100693U.m90184z(iArr, i14);
        return strM90184z == null ? m81471M3(iArr, i14, i17) : strM90184z;
    }

    /* renamed from: T2 */
    public String m81484T2(int i14) throws IOException {
        if (i14 == 39 && (this.f34949d & f100684C0) != 0) {
            return m81499f3();
        }
        if ((this.f34949d & f100685D0) == 0) {
            m34039K1((char) m81465I2(i14), "was expecting double-quote to start field name");
        }
        int[] iArrM74141k = C24961b.m74141k();
        if (iArrM74141k[i14] != 0) {
            m34039K1(i14, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArrM33995w2 = this.f100694V;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (i15 < 4) {
                i15++;
                i14 |= i17 << 8;
            } else {
                if (i16 >= iArrM33995w2.length) {
                    iArrM33995w2 = AbstractC8292b.m33995w2(iArrM33995w2, iArrM33995w2.length);
                    this.f100694V = iArrM33995w2;
                }
                iArrM33995w2[i16] = i17;
                i16++;
                i15 = 1;
            }
            i17 = i14;
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                m34036H1(" in field name", EnumC6659j.FIELD_NAME);
            }
            byte[] bArr = this.f100701w0;
            int i18 = this.f42550t;
            i14 = bArr[i18] & 255;
            if (iArrM74141k[i14] != 0) {
                break;
            }
            this.f42550t = i18 + 1;
        }
        if (i15 > 0) {
            if (i16 >= iArrM33995w2.length) {
                iArrM33995w2 = AbstractC8292b.m33995w2(iArrM33995w2, iArrM33995w2.length);
                this.f100694V = iArrM33995w2;
            }
            iArrM33995w2[i16] = i17;
            i16++;
        }
        String strM90184z = this.f100693U.m90184z(iArrM33995w2, i16);
        return strM90184z == null ? m81471M3(iArrM33995w2, i16, i15) : strM90184z;
    }

    /* renamed from: T3 */
    public final String m81485T3(int i14, int i15, int i16) throws IOException {
        int[] iArr = this.f100694V;
        iArr[0] = this.f100696X;
        int i17 = 1;
        iArr[1] = i15;
        iArr[2] = i16;
        byte[] bArr = this.f100701w0;
        int[] iArr2 = f100689H0;
        int i18 = i14;
        int i19 = 3;
        while (true) {
            int i24 = this.f42550t;
            if (i24 + 4 > this.f42551u) {
                return m81483S3(this.f100694V, i19, 0, i18, 0);
            }
            int i25 = i24 + 1;
            this.f42550t = i25;
            int i26 = bArr[i24] & 255;
            if (iArr2[i26] != 0) {
                if (i26 == 34) {
                    return m81479Q3(this.f100694V, i19, i18, i17);
                }
                return m81483S3(this.f100694V, i19, i18, i26, 1);
            }
            int i27 = i17;
            int i28 = i19;
            int i29 = i18;
            int[] iArr3 = iArr2;
            int i34 = (i29 << 8) | i26;
            int i35 = i24 + 2;
            this.f42550t = i35;
            int i36 = bArr[i25] & 255;
            if (iArr3[i36] != 0) {
                return i36 == 34 ? m81479Q3(this.f100694V, i28, i34, 2) : m81483S3(this.f100694V, i28, i34, i36, 2);
            }
            int i37 = (i34 << 8) | i36;
            int i38 = i24 + 3;
            this.f42550t = i38;
            int i39 = bArr[i35] & 255;
            if (iArr3[i39] != 0) {
                return i39 == 34 ? m81479Q3(this.f100694V, i28, i37, 3) : m81483S3(this.f100694V, i28, i37, i39, 3);
            }
            int i44 = (i37 << 8) | i39;
            this.f42550t = i24 + 4;
            int i45 = bArr[i38] & 255;
            if (iArr3[i45] != 0) {
                return i45 == 34 ? m81479Q3(this.f100694V, i28, i44, 4) : m81483S3(this.f100694V, i28, i44, i45, 4);
            }
            int[] iArr4 = this.f100694V;
            if (i28 >= iArr4.length) {
                this.f100694V = AbstractC8292b.m33995w2(iArr4, i28);
            }
            this.f100694V[i28] = i44;
            i18 = i45;
            iArr2 = iArr3;
            i19 = i28 + 1;
            i17 = i27;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r4 != 44) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r3.f42531B.m28953f() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
    
        if (r3.f42531B.m28955h() != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if ((r3.f34949d & fj3.C27366i.f100683B0) == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        r3.f42550t--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        return bj3.EnumC6659j.VALUE_NULL;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    /* renamed from: U2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bj3.EnumC6659j m81486U2(int r4) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27366i.m81486U2(int):bj3.j");
    }

    /* renamed from: U3 */
    public final String m81487U3(int i14) throws IOException {
        byte[] bArr = this.f100701w0;
        int[] iArr = f100689H0;
        int i15 = this.f42550t;
        int i16 = i15 + 1;
        this.f42550t = i16;
        int i17 = bArr[i15] & 255;
        if (iArr[i17] != 0) {
            return i17 == 34 ? m81475O3(this.f100696X, i14, 1) : m81493X3(this.f100696X, i14, i17, 1);
        }
        int i18 = (i14 << 8) | i17;
        int i19 = i15 + 2;
        this.f42550t = i19;
        int i24 = bArr[i16] & 255;
        if (iArr[i24] != 0) {
            return i24 == 34 ? m81475O3(this.f100696X, i18, 2) : m81493X3(this.f100696X, i18, i24, 2);
        }
        int i25 = (i18 << 8) | i24;
        int i26 = i15 + 3;
        this.f42550t = i26;
        int i27 = bArr[i19] & 255;
        if (iArr[i27] != 0) {
            return i27 == 34 ? m81475O3(this.f100696X, i25, 3) : m81493X3(this.f100696X, i25, i27, 3);
        }
        int i28 = (i25 << 8) | i27;
        this.f42550t = i15 + 4;
        int i29 = bArr[i26] & 255;
        return iArr[i29] != 0 ? i29 == 34 ? m81475O3(this.f100696X, i28, 4) : m81493X3(this.f100696X, i28, i29, 4) : m81489V3(i29, i28);
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: V0 */
    public String mo28919V0(String str) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            return enumC6659j == EnumC6659j.FIELD_NAME ? mo4138y() : super.mo28919V0(str);
        }
        if (!this.f100695W) {
            return this.f42533D.m95583l();
        }
        this.f100695W = false;
        return m81472N2();
    }

    /* renamed from: V2 */
    public final boolean m81488V2() throws IOException {
        byte[] bArr;
        int length;
        InputStream inputStream = this.f100700v0;
        if (inputStream == null || (length = (bArr = this.f100701w0).length) == 0) {
            return false;
        }
        int i14 = inputStream.read(bArr, 0, length);
        if (i14 > 0) {
            int i15 = this.f42551u;
            this.f42552v += i15;
            this.f42554x -= i15;
            this.f100697Y -= i15;
            this.f42550t = 0;
            this.f42551u = i14;
            return true;
        }
        mo34000X1();
        if (i14 == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.f100701w0.length + " bytes");
        }
        return false;
    }

    /* renamed from: V3 */
    public final String m81489V3(int i14, int i15) throws IOException {
        byte[] bArr = this.f100701w0;
        int[] iArr = f100689H0;
        int i16 = this.f42550t;
        int i17 = i16 + 1;
        this.f42550t = i17;
        int i18 = bArr[i16] & 255;
        if (iArr[i18] != 0) {
            return i18 == 34 ? m81477P3(this.f100696X, i15, i14, 1) : m81495Y3(this.f100696X, i15, i14, i18, 1);
        }
        int i19 = (i14 << 8) | i18;
        int i24 = i16 + 2;
        this.f42550t = i24;
        int i25 = bArr[i17] & 255;
        if (iArr[i25] != 0) {
            return i25 == 34 ? m81477P3(this.f100696X, i15, i19, 2) : m81495Y3(this.f100696X, i15, i19, i25, 2);
        }
        int i26 = (i19 << 8) | i25;
        int i27 = i16 + 3;
        this.f42550t = i27;
        int i28 = bArr[i24] & 255;
        if (iArr[i28] != 0) {
            return i28 == 34 ? m81477P3(this.f100696X, i15, i26, 3) : m81495Y3(this.f100696X, i15, i26, i28, 3);
        }
        int i29 = (i26 << 8) | i28;
        this.f42550t = i16 + 4;
        int i34 = bArr[i27] & 255;
        return iArr[i34] != 0 ? i34 == 34 ? m81477P3(this.f100696X, i15, i29, 4) : m81495Y3(this.f100696X, i15, i29, i34, 4) : m81485T3(i34, i15, i29);
    }

    /* renamed from: W2 */
    public void m81490W2() throws IOException {
        if (m81488V2()) {
            return;
        }
        m34035G1();
    }

    /* renamed from: W3 */
    public final String m81491W3(int i14, int i15, int i16) throws IOException {
        return m81483S3(this.f100694V, 0, i14, i15, i16);
    }

    @Override // cj3.AbstractC8292b
    /* renamed from: X1 */
    public void mo34000X1() throws IOException {
        if (this.f100700v0 != null) {
            if (this.f42548r.m74174n() || m28925d1(AbstractC6657h.a.AUTO_CLOSE_SOURCE)) {
                this.f100700v0.close();
            }
            this.f100700v0 = null;
        }
    }

    /* renamed from: X2 */
    public final void m81492X2() throws IOException {
        int i14;
        int i15 = this.f42550t;
        if (i15 + 4 < this.f42551u) {
            byte[] bArr = this.f100701w0;
            int i16 = i15 + 1;
            if (bArr[i15] == 97) {
                int i17 = i15 + 2;
                if (bArr[i16] == 108) {
                    int i18 = i15 + 3;
                    if (bArr[i17] == 115) {
                        int i19 = i15 + 4;
                        if (bArr[i18] == 101 && ((i14 = bArr[i19] & 255) < 48 || i14 == 93 || i14 == 125)) {
                            this.f42550t = i19;
                            return;
                        }
                    }
                }
            }
        }
        m81447a3("false", 1);
    }

    /* renamed from: X3 */
    public final String m81493X3(int i14, int i15, int i16, int i17) throws IOException {
        int[] iArr = this.f100694V;
        iArr[0] = i14;
        return m81483S3(iArr, 1, i15, i16, i17);
    }

    /* renamed from: Y2 */
    public final void m81494Y2() throws IOException {
        int i14;
        int i15 = this.f42550t;
        if (i15 + 3 < this.f42551u) {
            byte[] bArr = this.f100701w0;
            int i16 = i15 + 1;
            if (bArr[i15] == 117) {
                int i17 = i15 + 2;
                if (bArr[i16] == 108) {
                    int i18 = i15 + 3;
                    if (bArr[i17] == 108 && ((i14 = bArr[i18] & 255) < 48 || i14 == 93 || i14 == 125)) {
                        this.f42550t = i18;
                        return;
                    }
                }
            }
        }
        m81447a3("null", 1);
    }

    /* renamed from: Y3 */
    public final String m81495Y3(int i14, int i15, int i16, int i17, int i18) throws IOException {
        int[] iArr = this.f100694V;
        iArr[0] = i14;
        iArr[1] = i15;
        return m81483S3(iArr, 2, i16, i17, i18);
    }

    /* renamed from: Z2 */
    public final void m81496Z2(String str, int i14) throws IOException {
        int i15;
        int length = str.length();
        if (this.f42550t + length >= this.f42551u) {
            m81447a3(str, i14);
            return;
        }
        do {
            if (this.f100701w0[this.f42550t] != str.charAt(i14)) {
                m81511r3(str.substring(0, i14));
            }
            i15 = this.f42550t + 1;
            this.f42550t = i15;
            i14++;
        } while (i14 < length);
        int i16 = this.f100701w0[i15] & 255;
        if (i16 < 48 || i16 == 93 || i16 == 125) {
            return;
        }
        m81440D2(str, i14, i16);
    }

    /* renamed from: Z3 */
    public String m81497Z3() throws IOException {
        if (this.f42550t >= this.f42551u && !m81488V2()) {
            m34036H1(": was expecting closing '\"' for name", EnumC6659j.FIELD_NAME);
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        int i15 = bArr[i14] & 255;
        return i15 == 34 ? "" : m81483S3(this.f100694V, 0, 0, i15, 0);
    }

    @Override // cj3.AbstractC8292b
    /* renamed from: b2 */
    public char mo34004b2() throws IOException {
        if (this.f42550t >= this.f42551u && !m81488V2()) {
            m34036H1(" in character escape sequence", EnumC6659j.VALUE_STRING);
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        byte b14 = bArr[i14];
        if (b14 == 34 || b14 == 47 || b14 == 92) {
            return (char) b14;
        }
        if (b14 == 98) {
            return '\b';
        }
        if (b14 == 102) {
            return '\f';
        }
        if (b14 == 110) {
            return '\n';
        }
        if (b14 == 114) {
            return '\r';
        }
        if (b14 == 116) {
            return '\t';
        }
        if (b14 != 117) {
            return m34008f2((char) m81465I2(b14));
        }
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                m34036H1(" in character escape sequence", EnumC6659j.VALUE_STRING);
            }
            byte[] bArr2 = this.f100701w0;
            int i17 = this.f42550t;
            this.f42550t = i17 + 1;
            byte b15 = bArr2[i17];
            int iM74132b = C24961b.m74132b(b15);
            if (iM74132b < 0) {
                m34039K1(b15 & 255, "expected a hex-digit for character escape sequence");
            }
            i15 = (i15 << 4) | iM74132b;
        }
        return (char) i15;
    }

    /* renamed from: b3 */
    public final void m81498b3() throws IOException {
        int i14;
        int i15 = this.f42550t;
        if (i15 + 3 < this.f42551u) {
            byte[] bArr = this.f100701w0;
            int i16 = i15 + 1;
            if (bArr[i15] == 114) {
                int i17 = i15 + 2;
                if (bArr[i16] == 117) {
                    int i18 = i15 + 3;
                    if (bArr[i17] == 101 && ((i14 = bArr[i18] & 255) < 48 || i14 == 93 || i14 == 125)) {
                        this.f42550t = i18;
                        return;
                    }
                }
            }
        }
        m81447a3(InterfaceC20301b.a.f69438p, 1);
    }

    /* renamed from: f3 */
    public String m81499f3() throws IOException {
        if (this.f42550t >= this.f42551u && !m81488V2()) {
            m34036H1(": was expecting closing ''' for field name", EnumC6659j.FIELD_NAME);
        }
        byte[] bArr = this.f100701w0;
        int i14 = this.f42550t;
        this.f42550t = i14 + 1;
        int iMo34004b2 = bArr[i14] & 255;
        if (iMo34004b2 == 39) {
            return "";
        }
        int[] iArrM33995w2 = this.f100694V;
        int[] iArr = f100689H0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (iMo34004b2 != 39) {
            if (iArr[iMo34004b2] != 0 && iMo34004b2 != 34) {
                if (iMo34004b2 != 92) {
                    m34016n2(iMo34004b2, "name");
                } else {
                    iMo34004b2 = mo34004b2();
                }
                if (iMo34004b2 > 127) {
                    if (i15 >= 4) {
                        if (i16 >= iArrM33995w2.length) {
                            iArrM33995w2 = AbstractC8292b.m33995w2(iArrM33995w2, iArrM33995w2.length);
                            this.f100694V = iArrM33995w2;
                        }
                        iArrM33995w2[i16] = i17;
                        i17 = 0;
                        i16++;
                        i15 = 0;
                    }
                    if (iMo34004b2 < 2048) {
                        i17 = (i17 << 8) | (iMo34004b2 >> 6) | 192;
                        i15++;
                    } else {
                        int i18 = (i17 << 8) | (iMo34004b2 >> 12) | 224;
                        int i19 = i15 + 1;
                        if (i19 >= 4) {
                            if (i16 >= iArrM33995w2.length) {
                                iArrM33995w2 = AbstractC8292b.m33995w2(iArrM33995w2, iArrM33995w2.length);
                                this.f100694V = iArrM33995w2;
                            }
                            iArrM33995w2[i16] = i18;
                            i18 = 0;
                            i16++;
                            i19 = 0;
                        }
                        i17 = (i18 << 8) | ((iMo34004b2 >> 6) & 63) | 128;
                        i15 = i19 + 1;
                    }
                    iMo34004b2 = (iMo34004b2 & 63) | 128;
                }
            }
            if (i15 < 4) {
                i15++;
                iMo34004b2 |= i17 << 8;
            } else {
                if (i16 >= iArrM33995w2.length) {
                    iArrM33995w2 = AbstractC8292b.m33995w2(iArrM33995w2, iArrM33995w2.length);
                    this.f100694V = iArrM33995w2;
                }
                iArrM33995w2[i16] = i17;
                i16++;
                i15 = 1;
            }
            i17 = iMo34004b2;
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                m34036H1(" in field name", EnumC6659j.FIELD_NAME);
            }
            byte[] bArr2 = this.f100701w0;
            int i24 = this.f42550t;
            this.f42550t = i24 + 1;
            iMo34004b2 = bArr2[i24] & 255;
        }
        if (i15 > 0) {
            if (i16 >= iArrM33995w2.length) {
                iArrM33995w2 = AbstractC8292b.m33995w2(iArrM33995w2, iArrM33995w2.length);
                this.f100694V = iArrM33995w2;
            }
            iArrM33995w2[i16] = m81450e3(i17, i15);
            i16++;
        }
        String strM90184z = this.f100693U.m90184z(iArrM33995w2, i16);
        return strM90184z == null ? m81471M3(iArrM33995w2, i16, i15) : strM90184z;
    }

    /* renamed from: g3 */
    public final EnumC6659j m81500g3(char[] cArr, int i14, int i15, boolean z14, int i16) throws IOException {
        int i17;
        boolean z15;
        int i18 = 0;
        if (i15 == 46) {
            if (i14 >= cArr.length) {
                cArr = this.f42533D.m95587p();
                i14 = 0;
            }
            cArr[i14] = (char) i15;
            i14++;
            i17 = 0;
            while (true) {
                if (this.f42550t >= this.f42551u && !m81488V2()) {
                    z15 = true;
                    break;
                }
                byte[] bArr = this.f100701w0;
                int i19 = this.f42550t;
                this.f42550t = i19 + 1;
                i15 = bArr[i19] & 255;
                if (i15 < 48 || i15 > 57) {
                    break;
                }
                i17++;
                if (i14 >= cArr.length) {
                    cArr = this.f42533D.m95587p();
                    i14 = 0;
                }
                cArr[i14] = (char) i15;
                i14++;
            }
            z15 = false;
            if (i17 == 0) {
                m34050V1(i15, "Decimal point not followed by a digit");
            }
        } else {
            i17 = 0;
            z15 = false;
        }
        if (i15 == 101 || i15 == 69) {
            if (i14 >= cArr.length) {
                cArr = this.f42533D.m95587p();
                i14 = 0;
            }
            int i24 = i14 + 1;
            cArr[i14] = (char) i15;
            if (this.f42550t >= this.f42551u) {
                m81490W2();
            }
            byte[] bArr2 = this.f100701w0;
            int i25 = this.f42550t;
            this.f42550t = i25 + 1;
            int i26 = bArr2[i25] & 255;
            if (i26 == 45 || i26 == 43) {
                if (i24 >= cArr.length) {
                    cArr = this.f42533D.m95587p();
                    i24 = 0;
                }
                int i27 = i24 + 1;
                cArr[i24] = (char) i26;
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr3 = this.f100701w0;
                int i28 = this.f42550t;
                this.f42550t = i28 + 1;
                i26 = bArr3[i28] & 255;
                i24 = i27;
            }
            i15 = i26;
            int i29 = 0;
            while (i15 >= 48 && i15 <= 57) {
                i29++;
                if (i24 >= cArr.length) {
                    cArr = this.f42533D.m95587p();
                    i24 = 0;
                }
                int i34 = i24 + 1;
                cArr[i24] = (char) i15;
                if (this.f42550t >= this.f42551u && !m81488V2()) {
                    i18 = i29;
                    z15 = true;
                    i14 = i34;
                    break;
                }
                byte[] bArr4 = this.f100701w0;
                int i35 = this.f42550t;
                this.f42550t = i35 + 1;
                i15 = bArr4[i35] & 255;
                i24 = i34;
            }
            i18 = i29;
            i14 = i24;
            if (i18 == 0) {
                m34050V1(i15, "Exponent indicator not followed by a digit");
            }
        }
        if (!z15) {
            this.f42550t--;
            if (this.f42531B.m28955h()) {
                m81446L3(i15);
            }
        }
        this.f42533D.m95569B(i14);
        return m33997B2(z14, i16, i17, i18);
    }

    /* renamed from: h3 */
    public final EnumC6659j m81501h3() throws IOException {
        return !m28925d1(EnumC27362e.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.m81344i()) ? m81486U2(46) : m81500g3(this.f42533D.m95584m(), 0, 46, false, 0);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: i1 */
    public String mo4125i1() throws IOException {
        EnumC6659j enumC6659jM81503j3;
        this.f42538I = 0;
        EnumC6659j enumC6659j = this.f42567f;
        EnumC6659j enumC6659j2 = EnumC6659j.FIELD_NAME;
        if (enumC6659j == enumC6659j2) {
            m81448c3();
            return null;
        }
        if (this.f100695W) {
            m81514z3();
        }
        int iM81441F3 = m81441F3();
        if (iM81441F3 < 0) {
            close();
            this.f42567f = null;
            return null;
        }
        this.f42537H = null;
        if (iM81441F3 == 93) {
            m81460E2();
            this.f42567f = EnumC6659j.END_ARRAY;
            return null;
        }
        if (iM81441F3 == 125) {
            m81462F2();
            this.f42567f = EnumC6659j.END_OBJECT;
            return null;
        }
        if (this.f42531B.m81337p()) {
            if (iM81441F3 != 44) {
                m34039K1(iM81441F3, "was expecting comma to separate " + this.f42531B.m28956j() + " entries");
            }
            iM81441F3 = m81459D3();
            if ((this.f34949d & f100690y0) != 0 && (iM81441F3 == 93 || iM81441F3 == 125)) {
                m81463G2(iM81441F3);
                return null;
            }
        }
        if (!this.f42531B.m28954g()) {
            m81444I3();
            m81449d3(iM81441F3);
            return null;
        }
        m81445J3();
        String strM81502i3 = m81502i3(iM81441F3);
        this.f42531B.m81341t(strM81502i3);
        this.f42567f = enumC6659j2;
        int iM81452v3 = m81452v3();
        m81444I3();
        if (iM81452v3 == 34) {
            this.f100695W = true;
            this.f42532C = EnumC6659j.VALUE_STRING;
            return strM81502i3;
        }
        if (iM81452v3 == 45) {
            enumC6659jM81503j3 = m81503j3();
        } else if (iM81452v3 == 46) {
            enumC6659jM81503j3 = m81501h3();
        } else if (iM81452v3 == 91) {
            enumC6659jM81503j3 = EnumC6659j.START_ARRAY;
        } else if (iM81452v3 == 102) {
            m81492X2();
            enumC6659jM81503j3 = EnumC6659j.VALUE_FALSE;
        } else if (iM81452v3 == 110) {
            m81494Y2();
            enumC6659jM81503j3 = EnumC6659j.VALUE_NULL;
        } else if (iM81452v3 == 116) {
            m81498b3();
            enumC6659jM81503j3 = EnumC6659j.VALUE_TRUE;
        } else if (iM81452v3 != 123) {
            switch (iM81452v3) {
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
                    enumC6659jM81503j3 = m81505l3(iM81452v3);
                    break;
                default:
                    enumC6659jM81503j3 = m81486U2(iM81452v3);
                    break;
            }
        } else {
            enumC6659jM81503j3 = EnumC6659j.START_OBJECT;
        }
        this.f42532C = enumC6659jM81503j3;
        return strM81502i3;
    }

    /* renamed from: i3 */
    public final String m81502i3(int i14) throws IOException {
        if (i14 != 34) {
            return m81484T2(i14);
        }
        int i15 = this.f42550t;
        if (i15 + 13 > this.f42551u) {
            return m81497Z3();
        }
        byte[] bArr = this.f100701w0;
        int[] iArr = f100689H0;
        int i16 = i15 + 1;
        this.f42550t = i16;
        int i17 = bArr[i15] & 255;
        if (iArr[i17] != 0) {
            return i17 == 34 ? "" : m81491W3(0, i17, 0);
        }
        int i18 = i15 + 2;
        this.f42550t = i18;
        int i19 = bArr[i16] & 255;
        if (iArr[i19] != 0) {
            return i19 == 34 ? m81473N3(i17, 1) : m81491W3(i17, i19, 1);
        }
        int i24 = i19 | (i17 << 8);
        int i25 = i15 + 3;
        this.f42550t = i25;
        int i26 = bArr[i18] & 255;
        if (iArr[i26] != 0) {
            return i26 == 34 ? m81473N3(i24, 2) : m81491W3(i24, i26, 2);
        }
        int i27 = (i24 << 8) | i26;
        int i28 = i15 + 4;
        this.f42550t = i28;
        int i29 = bArr[i25] & 255;
        if (iArr[i29] != 0) {
            return i29 == 34 ? m81473N3(i27, 3) : m81491W3(i27, i29, 3);
        }
        int i34 = (i27 << 8) | i29;
        this.f42550t = i15 + 5;
        int i35 = bArr[i28] & 255;
        if (iArr[i35] != 0) {
            return i35 == 34 ? m81473N3(i34, 4) : m81491W3(i34, i35, 4);
        }
        this.f100696X = i34;
        return m81487U3(i35);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: j1 */
    public int mo28932j1(int i14) throws IOException {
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

    /* renamed from: j3 */
    public EnumC6659j m81503j3() throws IOException {
        int i14;
        int i15;
        char[] cArrM95584m = this.f42533D.m95584m();
        cArrM95584m[0] = '-';
        if (this.f42550t >= this.f42551u) {
            m81490W2();
        }
        byte[] bArr = this.f100701w0;
        int i16 = this.f42550t;
        this.f42550t = i16 + 1;
        int iM81468K3 = bArr[i16] & 255;
        if (iM81468K3 <= 48) {
            if (iM81468K3 != 48) {
                return m81482S2(iM81468K3, true);
            }
            iM81468K3 = m81468K3();
        } else if (iM81468K3 > 57) {
            return m81482S2(iM81468K3, true);
        }
        cArrM95584m[1] = (char) iM81468K3;
        int i17 = 2;
        int iMin = Math.min(this.f42551u, (this.f42550t + cArrM95584m.length) - 2);
        int i18 = 1;
        while (true) {
            i14 = this.f42550t;
            if (i14 >= iMin) {
                return m81504k3(cArrM95584m, i17, true, i18);
            }
            byte[] bArr2 = this.f100701w0;
            this.f42550t = i14 + 1;
            i15 = bArr2[i14] & 255;
            if (i15 < 48 || i15 > 57) {
                break;
            }
            i18++;
            cArrM95584m[i17] = (char) i15;
            i17++;
        }
        if (i15 == 46 || i15 == 101 || i15 == 69) {
            return m81500g3(cArrM95584m, i17, i15, true, i18);
        }
        this.f42550t = i14;
        this.f42533D.m95569B(i17);
        if (this.f42531B.m28955h()) {
            m81446L3(i15);
        }
        return m33998C2(true, i18);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: k1 */
    public String mo28934k1() throws IOException {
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
            if (!this.f100695W) {
                return this.f42533D.m95583l();
            }
            this.f100695W = false;
            return m81472N2();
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
        byte[] bArr;
        byte[] bArr2;
        super.mo34013k2();
        this.f100693U.m90157G();
        if (!this.f100702x0 || (bArr = this.f100701w0) == null || bArr == (bArr2 = AbstractC8293c.f42557h)) {
            return;
        }
        this.f100701w0 = bArr2;
        this.f42548r.m74178r(bArr);
    }

    /* renamed from: k3 */
    public final EnumC6659j m81504k3(char[] cArr, int i14, boolean z14, int i15) throws IOException {
        int i16;
        int i17;
        char[] cArrM95587p = cArr;
        int i18 = i14;
        int i19 = i15;
        while (true) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                this.f42533D.m95569B(i18);
                return m33998C2(z14, i19);
            }
            byte[] bArr = this.f100701w0;
            i16 = this.f42550t;
            this.f42550t = i16 + 1;
            i17 = bArr[i16] & 255;
            if (i17 > 57 || i17 < 48) {
                break;
            }
            if (i18 >= cArrM95587p.length) {
                i18 = 0;
                cArrM95587p = this.f42533D.m95587p();
            }
            cArrM95587p[i18] = (char) i17;
            i19++;
            i18++;
        }
        if (i17 == 46 || i17 == 101 || i17 == 69) {
            return m81500g3(cArrM95587p, i18, i17, z14, i19);
        }
        this.f42550t = i16;
        this.f42533D.m95569B(i18);
        if (this.f42531B.m28955h()) {
            m81446L3(this.f100701w0[this.f42550t] & 255);
        }
        return m33998C2(z14, i19);
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: l1 */
    public EnumC6659j mo4128l1() throws IOException {
        EnumC6659j enumC6659jM81503j3;
        EnumC6659j enumC6659j = this.f42567f;
        EnumC6659j enumC6659j2 = EnumC6659j.FIELD_NAME;
        if (enumC6659j == enumC6659j2) {
            return m81448c3();
        }
        this.f42538I = 0;
        if (this.f100695W) {
            m81514z3();
        }
        int iM81441F3 = m81441F3();
        if (iM81441F3 < 0) {
            close();
            this.f42567f = null;
            return null;
        }
        this.f42537H = null;
        if (iM81441F3 == 93) {
            m81460E2();
            EnumC6659j enumC6659j3 = EnumC6659j.END_ARRAY;
            this.f42567f = enumC6659j3;
            return enumC6659j3;
        }
        if (iM81441F3 == 125) {
            m81462F2();
            EnumC6659j enumC6659j4 = EnumC6659j.END_OBJECT;
            this.f42567f = enumC6659j4;
            return enumC6659j4;
        }
        if (this.f42531B.m81337p()) {
            if (iM81441F3 != 44) {
                m34039K1(iM81441F3, "was expecting comma to separate " + this.f42531B.m28956j() + " entries");
            }
            iM81441F3 = m81459D3();
            if ((this.f34949d & f100690y0) != 0 && (iM81441F3 == 93 || iM81441F3 == 125)) {
                return m81463G2(iM81441F3);
            }
        }
        if (!this.f42531B.m28954g()) {
            m81444I3();
            return m81449d3(iM81441F3);
        }
        m81445J3();
        this.f42531B.m81341t(m81502i3(iM81441F3));
        this.f42567f = enumC6659j2;
        int iM81452v3 = m81452v3();
        m81444I3();
        if (iM81452v3 == 34) {
            this.f100695W = true;
            this.f42532C = EnumC6659j.VALUE_STRING;
            return this.f42567f;
        }
        if (iM81452v3 == 45) {
            enumC6659jM81503j3 = m81503j3();
        } else if (iM81452v3 == 46) {
            enumC6659jM81503j3 = m81501h3();
        } else if (iM81452v3 == 91) {
            enumC6659jM81503j3 = EnumC6659j.START_ARRAY;
        } else if (iM81452v3 == 102) {
            m81492X2();
            enumC6659jM81503j3 = EnumC6659j.VALUE_FALSE;
        } else if (iM81452v3 == 110) {
            m81494Y2();
            enumC6659jM81503j3 = EnumC6659j.VALUE_NULL;
        } else if (iM81452v3 == 116) {
            m81498b3();
            enumC6659jM81503j3 = EnumC6659j.VALUE_TRUE;
        } else if (iM81452v3 != 123) {
            switch (iM81452v3) {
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
                    enumC6659jM81503j3 = m81505l3(iM81452v3);
                    break;
                default:
                    enumC6659jM81503j3 = m81486U2(iM81452v3);
                    break;
            }
        } else {
            enumC6659jM81503j3 = EnumC6659j.START_OBJECT;
        }
        this.f42532C = enumC6659jM81503j3;
        return this.f42567f;
    }

    /* renamed from: l3 */
    public EnumC6659j m81505l3(int i14) throws IOException {
        int i15;
        int i16;
        char[] cArrM95584m = this.f42533D.m95584m();
        if (i14 == 48) {
            i14 = m81468K3();
        }
        cArrM95584m[0] = (char) i14;
        int iMin = Math.min(this.f42551u, (this.f42550t + cArrM95584m.length) - 1);
        int i17 = 1;
        int i18 = 1;
        while (true) {
            i15 = this.f42550t;
            if (i15 >= iMin) {
                return m81504k3(cArrM95584m, i17, false, i18);
            }
            byte[] bArr = this.f100701w0;
            this.f42550t = i15 + 1;
            i16 = bArr[i15] & 255;
            if (i16 < 48 || i16 > 57) {
                break;
            }
            i18++;
            cArrM95584m[i17] = (char) i16;
            i17++;
        }
        if (i16 == 46 || i16 == 101 || i16 == 69) {
            return m81500g3(cArrM95584m, i17, i16, false, i18);
        }
        this.f42550t = i15;
        this.f42533D.m95569B(i17);
        if (this.f42531B.m28955h()) {
            m81446L3(i16);
        }
        return m33998C2(false, i18);
    }

    /* renamed from: m3 */
    public int m81506m3(C6650a c6650a, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (this.f42550t >= this.f42551u) {
                m81490W2();
            }
            byte[] bArr2 = this.f100701w0;
            int i16 = this.f42550t;
            this.f42550t = i16 + 1;
            int i17 = bArr2[i16] & 255;
            if (i17 > 32) {
                int iM28829h = c6650a.m28829h(i17);
                if (iM28829h < 0) {
                    if (i17 == 34) {
                        break;
                    }
                    iM28829h = m34003a2(c6650a, i17, 0);
                    if (iM28829h < 0) {
                        continue;
                    }
                }
                if (i14 > length) {
                    i15 += i14;
                    outputStream.write(bArr, 0, i14);
                    i14 = 0;
                }
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr3 = this.f100701w0;
                int i18 = this.f42550t;
                this.f42550t = i18 + 1;
                int i19 = bArr3[i18] & 255;
                int iM28829h2 = c6650a.m28829h(i19);
                if (iM28829h2 < 0) {
                    iM28829h2 = m34003a2(c6650a, i19, 1);
                }
                int i24 = (iM28829h << 6) | iM28829h2;
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr4 = this.f100701w0;
                int i25 = this.f42550t;
                this.f42550t = i25 + 1;
                int i26 = bArr4[i25] & 255;
                int iM28829h3 = c6650a.m28829h(i26);
                if (iM28829h3 < 0) {
                    if (iM28829h3 != -2) {
                        if (i26 == 34) {
                            int i27 = i14 + 1;
                            bArr[i14] = (byte) (i24 >> 4);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                            i14 = i27;
                        } else {
                            iM28829h3 = m34003a2(c6650a, i26, 2);
                        }
                    }
                    if (iM28829h3 == -2) {
                        if (this.f42550t >= this.f42551u) {
                            m81490W2();
                        }
                        byte[] bArr5 = this.f100701w0;
                        int i28 = this.f42550t;
                        this.f42550t = i28 + 1;
                        int i29 = bArr5[i28] & 255;
                        if (!c6650a.m28846z(i29) && m34003a2(c6650a, i29, 3) != -2) {
                            throw m34026y2(c6650a, i29, 3, "expected padding character '" + c6650a.m28840t() + "'");
                        }
                        bArr[i14] = (byte) (i24 >> 4);
                        i14++;
                    }
                }
                int i34 = (i24 << 6) | iM28829h3;
                if (this.f42550t >= this.f42551u) {
                    m81490W2();
                }
                byte[] bArr6 = this.f100701w0;
                int i35 = this.f42550t;
                this.f42550t = i35 + 1;
                int i36 = bArr6[i35] & 255;
                int iM28829h4 = c6650a.m28829h(i36);
                if (iM28829h4 < 0) {
                    if (iM28829h4 != -2) {
                        if (i36 == 34) {
                            int i37 = i14 + 1;
                            bArr[i14] = (byte) (i34 >> 10);
                            i14 += 2;
                            bArr[i37] = (byte) (i34 >> 2);
                            if (c6650a.m28844x()) {
                                this.f42550t--;
                                m34007e2(c6650a);
                            }
                        } else {
                            iM28829h4 = m34003a2(c6650a, i36, 3);
                        }
                    }
                    if (iM28829h4 == -2) {
                        int i38 = i14 + 1;
                        bArr[i14] = (byte) (i34 >> 10);
                        i14 += 2;
                        bArr[i38] = (byte) (i34 >> 2);
                    }
                }
                int i39 = (i34 << 6) | iM28829h4;
                bArr[i14] = (byte) (i39 >> 16);
                int i44 = i14 + 2;
                bArr[i14 + 1] = (byte) (i39 >> 8);
                i14 += 3;
                bArr[i44] = (byte) i39;
            }
        }
        this.f100695W = false;
        if (i14 <= 0) {
            return i15;
        }
        int i45 = i15 + i14;
        outputStream.write(bArr, 0, i14);
        return i45;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: n0 */
    public C32265i<EnumC6663n> mo4130n0() {
        return AbstractC8292b.f42529S;
    }

    /* renamed from: n3 */
    public void m81507n3(int i14) throws JsonParseException {
        if (i14 < 32) {
            m34041M1(i14);
        }
        m81508o3(i14);
    }

    /* renamed from: o3 */
    public void m81508o3(int i14) throws JsonParseException {
        m34031C1("Invalid UTF-8 start byte 0x" + Integer.toHexString(i14));
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: p1 */
    public int mo4131p1(C6650a c6650a, OutputStream outputStream) throws IOException {
        if (!this.f100695W || this.f42567f != EnumC6659j.VALUE_STRING) {
            byte[] bArrMo4133r = mo4133r(c6650a);
            outputStream.write(bArrMo4133r);
            return bArrMo4133r.length;
        }
        byte[] bArrM74164d = this.f42548r.m74164d();
        try {
            return m81506m3(c6650a, outputStream, bArrM74164d);
        } finally {
            this.f42548r.m74175o(bArrM74164d);
        }
    }

    /* renamed from: p3 */
    public void m81509p3(int i14) throws JsonParseException {
        m34031C1("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i14));
    }

    @Override // cj3.AbstractC8293c, bj3.AbstractC6657h
    /* renamed from: q0 */
    public String mo4132q0() throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING) {
            return m81478Q2(enumC6659j);
        }
        if (!this.f100695W) {
            return this.f42533D.m95583l();
        }
        this.f100695W = false;
        return m81472N2();
    }

    /* renamed from: q3 */
    public void m81510q3(int i14, int i15) throws JsonParseException {
        this.f42550t = i15;
        m81509p3(i14);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: r */
    public byte[] mo4133r(C6650a c6650a) throws IOException {
        EnumC6659j enumC6659j = this.f42567f;
        if (enumC6659j != EnumC6659j.VALUE_STRING && (enumC6659j != EnumC6659j.VALUE_EMBEDDED_OBJECT || this.f42537H == null)) {
            m34031C1("Current token (" + this.f42567f + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f100695W) {
            try {
                this.f42537H = m81464H2(c6650a);
                this.f100695W = false;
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
    public void m81511r3(String str) throws IOException {
        m81512s3(str, m34017o2());
    }

    /* renamed from: s3 */
    public void m81512s3(String str, String str2) throws IOException {
        StringBuilder sb4 = new StringBuilder(str);
        while (true) {
            if (this.f42550t >= this.f42551u && !m81488V2()) {
                break;
            }
            byte[] bArr = this.f100701w0;
            int i14 = this.f42550t;
            this.f42550t = i14 + 1;
            char cM81465I2 = (char) m81465I2(bArr[i14]);
            if (!Character.isJavaIdentifierPart(cM81465I2)) {
                break;
            }
            sb4.append(cM81465I2);
            if (sb4.length() >= 256) {
                sb4.append("...");
                break;
            }
        }
        m34033E1("Unrecognized token '%s': was expecting %s", sb4, str2);
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: t0 */
    public char[] mo4134t0() throws IOException {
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
            } else if (this.f100695W) {
                this.f100695W = false;
                m81474O2();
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

    /* renamed from: u3 */
    public final void m81513u3() throws IOException {
        if (this.f42550t < this.f42551u || m81488V2()) {
            byte[] bArr = this.f100701w0;
            int i14 = this.f42550t;
            if (bArr[i14] == 10) {
                this.f42550t = i14 + 1;
            }
        }
        this.f42553w++;
        this.f42554x = this.f42550t;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: v */
    public AbstractC6660k mo4135v() {
        return this.f100692T;
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: w0 */
    public int mo4136w0() throws IOException {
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
        } else if (this.f100695W) {
            this.f100695W = false;
            m81474O2();
        }
        return this.f42533D.m95570C();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: x */
    public C6656g mo4137x() {
        return new C6656g(m34001Y1(), this.f42552v + this.f42550t, -1L, this.f42553w, (this.f42550t - this.f42554x) + 1);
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
    public int mo4139y0() throws java.io.IOException {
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
            boolean r0 = r3.f100695W
            if (r0 == 0) goto L1d
            r3.f100695W = r1
            r3.m81474O2()
        L1d:
            hj3.o r3 = r3.f42533D
            int r3 = r3.m95591u()
            return r3
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27366i.mo4139y0():int");
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: z0 */
    public C6656g mo4141z0() {
        if (this.f42567f != EnumC6659j.FIELD_NAME) {
            return new C6656g(m34001Y1(), this.f42555y - 1, -1L, this.f42556z, this.f42530A);
        }
        return new C6656g(m34001Y1(), this.f42552v + (this.f100697Y - 1), -1L, this.f100698Z, this.f100699u0);
    }

    /* renamed from: z3 */
    public void m81514z3() throws IOException {
        this.f100695W = false;
        int[] iArr = f100688G0;
        byte[] bArr = this.f100701w0;
        while (true) {
            int i14 = this.f42550t;
            int i15 = this.f42551u;
            if (i14 >= i15) {
                m81490W2();
                i14 = this.f42550t;
                i15 = this.f42551u;
            }
            while (true) {
                if (i14 >= i15) {
                    this.f42550t = i14;
                    break;
                }
                int i16 = i14 + 1;
                int i17 = bArr[i14] & 255;
                int i18 = iArr[i17];
                if (i18 != 0) {
                    this.f42550t = i16;
                    if (i17 == 34) {
                        return;
                    }
                    if (i18 == 1) {
                        mo34004b2();
                    } else if (i18 == 2) {
                        m81456A3();
                    } else if (i18 == 3) {
                        m81457B3();
                    } else if (i18 == 4) {
                        m81458C3(i17);
                    } else if (i17 < 32) {
                        m34016n2(i17, "string value");
                    } else {
                        m81507n3(i17);
                    }
                } else {
                    i14 = i16;
                }
            }
        }
    }
}
