package up3;

import com.google.gson.stream.MalformedJsonException;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import op3.AbstractC58189f;
import pp3.C60790f;

/* compiled from: JsonReader.java */
/* renamed from: up3.a */
/* loaded from: classes10.dex */
public class C76131a implements Closeable {

    /* renamed from: d */
    public final Reader f308673d;

    /* renamed from: l */
    public long f308681l;

    /* renamed from: m */
    public int f308682m;

    /* renamed from: n */
    public String f308683n;

    /* renamed from: o */
    public int[] f308684o;

    /* renamed from: q */
    public String[] f308686q;

    /* renamed from: r */
    public int[] f308687r;

    /* renamed from: e */
    public boolean f308674e = false;

    /* renamed from: f */
    public final char[] f308675f = new char[1024];

    /* renamed from: g */
    public int f308676g = 0;

    /* renamed from: h */
    public int f308677h = 0;

    /* renamed from: i */
    public int f308678i = 0;

    /* renamed from: j */
    public int f308679j = 0;

    /* renamed from: k */
    public int f308680k = 0;

    /* renamed from: p */
    public int f308685p = 1;

    /* compiled from: JsonReader.java */
    /* renamed from: up3.a$a */
    public class a extends AbstractC58189f {
        @Override // op3.AbstractC58189f
        /* renamed from: a */
        public void mo182052a(C76131a c76131a) throws IOException {
            if (c76131a instanceof C60790f) {
                ((C60790f) c76131a).m189868y0();
                return;
            }
            int iM238410e = c76131a.f308680k;
            if (iM238410e == 0) {
                iM238410e = c76131a.m238410e();
            }
            if (iM238410e == 13) {
                c76131a.f308680k = 9;
                return;
            }
            if (iM238410e == 12) {
                c76131a.f308680k = 8;
                return;
            }
            if (iM238410e == 14) {
                c76131a.f308680k = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + c76131a.mo189855I() + c76131a.m238418v());
        }
    }

    static {
        AbstractC58189f.f231468a = new a();
    }

    public C76131a(Reader reader) {
        int[] iArr = new int[32];
        this.f308684o = iArr;
        iArr[0] = 6;
        this.f308686q = new String[32];
        this.f308687r = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f308673d = reader;
    }

    /* renamed from: l */
    private String m238400l(boolean z14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append('$');
        int i14 = 0;
        while (true) {
            int i15 = this.f308685p;
            if (i14 >= i15) {
                return sb4.toString();
            }
            int i16 = this.f308684o[i14];
            if (i16 == 1 || i16 == 2) {
                int i17 = this.f308687r[i14];
                if (z14 && i17 > 0 && i14 == i15 - 1) {
                    i17--;
                }
                sb4.append('[');
                sb4.append(i17);
                sb4.append(']');
            } else if (i16 == 3 || i16 == 4 || i16 == 5) {
                sb4.append('.');
                String str = this.f308686q[i14];
                if (str != null) {
                    sb4.append(str);
                }
            }
            i14++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        m238407c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m238401A() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r6.f308676g
            int r4 = r3 + r2
            int r5 = r6.f308677h
            if (r4 >= r5) goto L4e
            char[] r4 = r6.f308675f
            int r3 = r3 + r2
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L5c
            r4 = 10
            if (r3 == r4) goto L5c
            r4 = 12
            if (r3 == r4) goto L5c
            r4 = 13
            if (r3 == r4) goto L5c
            r4 = 32
            if (r3 == r4) goto L5c
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5c
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5c
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5c
            r4 = 58
            if (r3 == r4) goto L5c
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5c;
                case 92: goto L4a;
                case 93: goto L5c;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r6.m238407c()
            goto L5c
        L4e:
            char[] r3 = r6.f308675f
            int r3 = r3.length
            if (r2 >= r3) goto L5e
            int r3 = r2 + 1
            boolean r3 = r6.m238411h(r3)
            if (r3 == 0) goto L5c
            goto L3
        L5c:
            r1 = r2
            goto L7e
        L5e:
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L6b:
            char[] r3 = r6.f308675f
            int r4 = r6.f308676g
            r0.append(r3, r4, r2)
            int r3 = r6.f308676g
            int r3 = r3 + r2
            r6.f308676g = r3
            r2 = 1
            boolean r2 = r6.m238411h(r2)
            if (r2 != 0) goto L2
        L7e:
            if (r0 != 0) goto L8a
            java.lang.String r0 = new java.lang.String
            char[] r2 = r6.f308675f
            int r3 = r6.f308676g
            r0.<init>(r2, r3, r1)
            goto L95
        L8a:
            char[] r2 = r6.f308675f
            int r3 = r6.f308676g
            r0.append(r2, r3, r1)
            java.lang.String r0 = r0.toString()
        L95:
            int r2 = r6.f308676g
            int r2 = r2 + r1
            r6.f308676g = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: up3.C76131a.m238401A():java.lang.String");
    }

    /* renamed from: I */
    public EnumC76132b mo189855I() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        switch (iM238410e) {
            case 1:
                return EnumC76132b.BEGIN_OBJECT;
            case 2:
                return EnumC76132b.END_OBJECT;
            case 3:
                return EnumC76132b.BEGIN_ARRAY;
            case 4:
                return EnumC76132b.END_ARRAY;
            case 5:
            case 6:
                return EnumC76132b.BOOLEAN;
            case 7:
                return EnumC76132b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC76132b.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC76132b.NAME;
            case 15:
            case 16:
                return EnumC76132b.NUMBER;
            case 17:
                return EnumC76132b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: J */
    public final int m238402J() throws IOException {
        String str;
        String str2;
        int i14;
        char c14 = this.f308675f[this.f308676g];
        if (c14 == 't' || c14 == 'T') {
            str = InterfaceC20301b.a.f69438p;
            str2 = "TRUE";
            i14 = 5;
        } else if (c14 == 'f' || c14 == 'F') {
            str = "false";
            str2 = "FALSE";
            i14 = 6;
        } else {
            if (c14 != 'n' && c14 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i14 = 7;
        }
        int length = str.length();
        for (int i15 = 1; i15 < length; i15++) {
            if (this.f308676g + i15 >= this.f308677h && !m238411h(i15 + 1)) {
                return 0;
            }
            char c15 = this.f308675f[this.f308676g + i15];
            if (c15 != str.charAt(i15) && c15 != str2.charAt(i15)) {
                return 0;
            }
        }
        if ((this.f308676g + length < this.f308677h || m238411h(length + 1)) && m238417s(this.f308675f[this.f308676g + length])) {
            return 0;
        }
        this.f308676g += length;
        this.f308680k = i14;
        return i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        if (m238417s(r14) != false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
    
        if (r9 != 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0097, code lost:
    
        if (r10 == 0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009d, code lost:
    
        if (r11 != Long.MIN_VALUE) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009f, code lost:
    
        if (r13 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a3, code lost:
    
        if (r11 != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00a5, code lost:
    
        if (r13 != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a7, code lost:
    
        if (r13 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00aa, code lost:
    
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ab, code lost:
    
        r19.f308681l = r11;
        r19.f308676g += r8;
        r19.f308680k = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b6, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b7, code lost:
    
        if (r9 == 2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ba, code lost:
    
        if (r9 == 4) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00bd, code lost:
    
        if (r9 != 7) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c0, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c1, code lost:
    
        r19.f308682m = r8;
        r19.f308680k = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c7, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c8, code lost:
    
        return r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e1  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m238403O() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: up3.C76131a.m238403O():int");
    }

    /* renamed from: Q */
    public final void m238404Q(int i14) {
        int i15 = this.f308685p;
        int[] iArr = this.f308684o;
        if (i15 == iArr.length) {
            int i16 = i15 * 2;
            this.f308684o = Arrays.copyOf(iArr, i16);
            this.f308687r = Arrays.copyOf(this.f308687r, i16);
            this.f308686q = (String[]) Arrays.copyOf(this.f308686q, i16);
        }
        int[] iArr2 = this.f308684o;
        int i17 = this.f308685p;
        this.f308685p = i17 + 1;
        iArr2[i17] = i14;
    }

    /* renamed from: Y */
    public final char m238405Y() throws IOException {
        int i14;
        if (this.f308676g == this.f308677h && !m238411h(1)) {
            throw m238415m0("Unterminated escape sequence");
        }
        char[] cArr = this.f308675f;
        int i15 = this.f308676g;
        int i16 = i15 + 1;
        this.f308676g = i16;
        char c14 = cArr[i15];
        if (c14 == '\n') {
            this.f308678i++;
            this.f308679j = i16;
            return c14;
        }
        if (c14 == '\"' || c14 == '\'' || c14 == '/' || c14 == '\\') {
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
            throw m238415m0("Invalid escape sequence");
        }
        if (i15 + 5 > this.f308677h && !m238411h(4)) {
            throw m238415m0("Unterminated escape sequence");
        }
        int i17 = this.f308676g;
        int i18 = i17 + 4;
        char c15 = 0;
        while (i17 < i18) {
            char c16 = this.f308675f[i17];
            char c17 = (char) (c15 << 4);
            if (c16 >= '0' && c16 <= '9') {
                i14 = c16 - '0';
            } else if (c16 >= 'a' && c16 <= 'f') {
                i14 = c16 - 'W';
            } else {
                if (c16 < 'A' || c16 > 'F') {
                    throw new NumberFormatException("\\u" + new String(this.f308675f, this.f308676g, 4));
                }
                i14 = c16 - '7';
            }
            c15 = (char) (c17 + i14);
            i17++;
        }
        this.f308676g += 4;
        return c15;
    }

    /* renamed from: Z */
    public final void m238406Z(boolean z14) {
        this.f308674e = z14;
    }

    /* renamed from: a */
    public void mo189856a() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 3) {
            m238404Q(1);
            this.f308687r[this.f308685p - 1] = 0;
            this.f308680k = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + mo189855I() + m238418v());
        }
    }

    /* renamed from: b */
    public void mo189857b() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 1) {
            m238404Q(3);
            this.f308680k = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + mo189855I() + m238418v());
        }
    }

    /* renamed from: c */
    public final void m238407c() throws IOException {
        if (!this.f308674e) {
            throw m238415m0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* renamed from: c0 */
    public final void m238408c0(char c14) throws IOException {
        char[] cArr = this.f308675f;
        do {
            int i14 = this.f308676g;
            int i15 = this.f308677h;
            while (i14 < i15) {
                int i16 = i14 + 1;
                char c15 = cArr[i14];
                if (c15 == c14) {
                    this.f308676g = i16;
                    return;
                }
                if (c15 == '\\') {
                    this.f308676g = i16;
                    m238405Y();
                    i14 = this.f308676g;
                    i15 = this.f308677h;
                } else {
                    if (c15 == '\n') {
                        this.f308678i++;
                        this.f308679j = i16;
                    }
                    i14 = i16;
                }
            }
            this.f308676g = i14;
        } while (m238411h(1));
        throw m238415m0("Unterminated string");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f308680k = 0;
        this.f308684o[0] = 8;
        this.f308685p = 1;
        this.f308673d.close();
    }

    /* renamed from: d */
    public final void m238409d() throws IOException {
        m238419x(true);
        int i14 = this.f308676g;
        this.f308676g = i14 - 1;
        if (i14 + 4 <= this.f308677h || m238411h(5)) {
            int i15 = this.f308676g;
            char[] cArr = this.f308675f;
            if (cArr[i15] == ')' && cArr[i15 + 1] == ']' && cArr[i15 + 2] == '}' && cArr[i15 + 3] == '\'' && cArr[i15 + 4] == '\n') {
                this.f308676g = i15 + 5;
            }
        }
    }

    /* renamed from: e */
    public int m238410e() throws IOException {
        int iM238419x;
        int[] iArr = this.f308684o;
        int i14 = this.f308685p;
        int i15 = iArr[i14 - 1];
        if (i15 == 1) {
            iArr[i14 - 1] = 2;
        } else if (i15 == 2) {
            int iM238419x2 = m238419x(true);
            if (iM238419x2 != 44) {
                if (iM238419x2 != 59) {
                    if (iM238419x2 != 93) {
                        throw m238415m0("Unterminated array");
                    }
                    this.f308680k = 4;
                    return 4;
                }
                m238407c();
            }
        } else {
            if (i15 == 3 || i15 == 5) {
                iArr[i14 - 1] = 4;
                if (i15 == 5 && (iM238419x = m238419x(true)) != 44) {
                    if (iM238419x != 59) {
                        if (iM238419x != 125) {
                            throw m238415m0("Unterminated object");
                        }
                        this.f308680k = 2;
                        return 2;
                    }
                    m238407c();
                }
                int iM238419x3 = m238419x(true);
                if (iM238419x3 == 34) {
                    this.f308680k = 13;
                    return 13;
                }
                if (iM238419x3 == 39) {
                    m238407c();
                    this.f308680k = 12;
                    return 12;
                }
                if (iM238419x3 == 125) {
                    if (i15 == 5) {
                        throw m238415m0("Expected name");
                    }
                    this.f308680k = 2;
                    return 2;
                }
                m238407c();
                this.f308676g--;
                if (!m238417s((char) iM238419x3)) {
                    throw m238415m0("Expected name");
                }
                this.f308680k = 14;
                return 14;
            }
            if (i15 == 4) {
                iArr[i14 - 1] = 5;
                int iM238419x4 = m238419x(true);
                if (iM238419x4 != 58) {
                    if (iM238419x4 != 61) {
                        throw m238415m0("Expected ':'");
                    }
                    m238407c();
                    if (this.f308676g < this.f308677h || m238411h(1)) {
                        char[] cArr = this.f308675f;
                        int i16 = this.f308676g;
                        if (cArr[i16] == '>') {
                            this.f308676g = i16 + 1;
                        }
                    }
                }
            } else if (i15 == 6) {
                if (this.f308674e) {
                    m238409d();
                }
                this.f308684o[this.f308685p - 1] = 7;
            } else if (i15 == 7) {
                if (m238419x(false) == -1) {
                    this.f308680k = 17;
                    return 17;
                }
                m238407c();
                this.f308676g--;
            } else if (i15 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM238419x5 = m238419x(true);
        if (iM238419x5 == 34) {
            this.f308680k = 9;
            return 9;
        }
        if (iM238419x5 == 39) {
            m238407c();
            this.f308680k = 8;
            return 8;
        }
        if (iM238419x5 != 44 && iM238419x5 != 59) {
            if (iM238419x5 == 91) {
                this.f308680k = 3;
                return 3;
            }
            if (iM238419x5 != 93) {
                if (iM238419x5 == 123) {
                    this.f308680k = 1;
                    return 1;
                }
                this.f308676g--;
                int iM238402J = m238402J();
                if (iM238402J != 0) {
                    return iM238402J;
                }
                int iM238403O = m238403O();
                if (iM238403O != 0) {
                    return iM238403O;
                }
                if (!m238417s(this.f308675f[this.f308676g])) {
                    throw m238415m0("Expected value");
                }
                m238407c();
                this.f308680k = 10;
                return 10;
            }
            if (i15 == 1) {
                this.f308680k = 4;
                return 4;
            }
        }
        if (i15 != 1 && i15 != 2) {
            throw m238415m0("Unexpected value");
        }
        m238407c();
        this.f308676g--;
        this.f308680k = 7;
        return 7;
    }

    /* renamed from: f */
    public void mo189858f() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + mo189855I() + m238418v());
        }
        int i14 = this.f308685p;
        this.f308685p = i14 - 1;
        int[] iArr = this.f308687r;
        int i15 = i14 - 2;
        iArr[i15] = iArr[i15] + 1;
        this.f308680k = 0;
    }

    /* renamed from: g */
    public void mo189859g() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + mo189855I() + m238418v());
        }
        int i14 = this.f308685p;
        int i15 = i14 - 1;
        this.f308685p = i15;
        this.f308686q[i15] = null;
        int[] iArr = this.f308687r;
        int i16 = i14 - 2;
        iArr[i16] = iArr[i16] + 1;
        this.f308680k = 0;
    }

    public String getPath() {
        return m238400l(false);
    }

    /* renamed from: h */
    public final boolean m238411h(int i14) throws IOException {
        int i15;
        int i16;
        char[] cArr = this.f308675f;
        int i17 = this.f308679j;
        int i18 = this.f308676g;
        this.f308679j = i17 - i18;
        int i19 = this.f308677h;
        if (i19 != i18) {
            int i24 = i19 - i18;
            this.f308677h = i24;
            System.arraycopy(cArr, i18, cArr, 0, i24);
        } else {
            this.f308677h = 0;
        }
        this.f308676g = 0;
        do {
            Reader reader = this.f308673d;
            int i25 = this.f308677h;
            int i26 = reader.read(cArr, i25, cArr.length - i25);
            if (i26 == -1) {
                return false;
            }
            i15 = this.f308677h + i26;
            this.f308677h = i15;
            if (this.f308678i == 0 && (i16 = this.f308679j) == 0 && i15 > 0 && cArr[0] == 65279) {
                this.f308676g++;
                this.f308679j = i16 + 1;
                i14++;
            }
        } while (i15 < i14);
        return true;
    }

    public boolean hasNext() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        return (iM238410e == 2 || iM238410e == 4 || iM238410e == 17) ? false : true;
    }

    /* renamed from: i0 */
    public final boolean m238412i0(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.f308676g + length > this.f308677h && !m238411h(length)) {
                return false;
            }
            char[] cArr = this.f308675f;
            int i14 = this.f308676g;
            if (cArr[i14] != '\n') {
                for (int i15 = 0; i15 < length; i15++) {
                    if (this.f308675f[this.f308676g + i15] != str.charAt(i15)) {
                        break;
                    }
                }
                return true;
            }
            this.f308678i++;
            this.f308679j = i14 + 1;
            this.f308676g++;
        }
    }

    /* renamed from: k0 */
    public final void m238413k0() throws IOException {
        char c14;
        do {
            if (this.f308676g >= this.f308677h && !m238411h(1)) {
                return;
            }
            char[] cArr = this.f308675f;
            int i14 = this.f308676g;
            int i15 = i14 + 1;
            this.f308676g = i15;
            c14 = cArr[i14];
            if (c14 == '\n') {
                this.f308678i++;
                this.f308679j = i15;
                return;
            }
        } while (c14 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
    
        m238407c();
     */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m238414l0() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.f308676g
            int r2 = r1 + r0
            int r3 = r4.f308677h
            if (r2 >= r3) goto L51
            char[] r2 = r4.f308675f
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.m238407c()
        L4b:
            int r1 = r4.f308676g
            int r1 = r1 + r0
            r4.f308676g = r1
            return
        L51:
            int r1 = r1 + r0
            r4.f308676g = r1
            r0 = 1
            boolean r0 = r4.m238411h(r0)
            if (r0 != 0) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: up3.C76131a.m238414l0():void");
    }

    /* renamed from: m */
    public String mo189861m() {
        return m238400l(true);
    }

    /* renamed from: m0 */
    public final IOException m238415m0(String str) throws IOException {
        throw new MalformedJsonException(str + m238418v());
    }

    public boolean nextBoolean() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 5) {
            this.f308680k = 0;
            int[] iArr = this.f308687r;
            int i14 = this.f308685p - 1;
            iArr[i14] = iArr[i14] + 1;
            return true;
        }
        if (iM238410e == 6) {
            this.f308680k = 0;
            int[] iArr2 = this.f308687r;
            int i15 = this.f308685p - 1;
            iArr2[i15] = iArr2[i15] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + mo189855I() + m238418v());
    }

    public double nextDouble() throws IOException, NumberFormatException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 15) {
            this.f308680k = 0;
            int[] iArr = this.f308687r;
            int i14 = this.f308685p - 1;
            iArr[i14] = iArr[i14] + 1;
            return this.f308681l;
        }
        if (iM238410e == 16) {
            this.f308683n = new String(this.f308675f, this.f308676g, this.f308682m);
            this.f308676g += this.f308682m;
        } else if (iM238410e == 8 || iM238410e == 9) {
            this.f308683n = m238420z(iM238410e == 8 ? '\'' : '\"');
        } else if (iM238410e == 10) {
            this.f308683n = m238401A();
        } else if (iM238410e != 11) {
            throw new IllegalStateException("Expected a double but was " + mo189855I() + m238418v());
        }
        this.f308680k = 11;
        double d14 = Double.parseDouble(this.f308683n);
        if (!this.f308674e && (Double.isNaN(d14) || Double.isInfinite(d14))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + d14 + m238418v());
        }
        this.f308683n = null;
        this.f308680k = 0;
        int[] iArr2 = this.f308687r;
        int i15 = this.f308685p - 1;
        iArr2[i15] = iArr2[i15] + 1;
        return d14;
    }

    public int nextInt() throws IOException, NumberFormatException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 15) {
            long j14 = this.f308681l;
            int i14 = (int) j14;
            if (j14 == i14) {
                this.f308680k = 0;
                int[] iArr = this.f308687r;
                int i15 = this.f308685p - 1;
                iArr[i15] = iArr[i15] + 1;
                return i14;
            }
            throw new NumberFormatException("Expected an int but was " + this.f308681l + m238418v());
        }
        if (iM238410e == 16) {
            this.f308683n = new String(this.f308675f, this.f308676g, this.f308682m);
            this.f308676g += this.f308682m;
        } else {
            if (iM238410e != 8 && iM238410e != 9 && iM238410e != 10) {
                throw new IllegalStateException("Expected an int but was " + mo189855I() + m238418v());
            }
            if (iM238410e == 10) {
                this.f308683n = m238401A();
            } else {
                this.f308683n = m238420z(iM238410e == 8 ? '\'' : '\"');
            }
            try {
                int i16 = Integer.parseInt(this.f308683n);
                this.f308680k = 0;
                int[] iArr2 = this.f308687r;
                int i17 = this.f308685p - 1;
                iArr2[i17] = iArr2[i17] + 1;
                return i16;
            } catch (NumberFormatException unused) {
            }
        }
        this.f308680k = 11;
        double d14 = Double.parseDouble(this.f308683n);
        int i18 = (int) d14;
        if (i18 != d14) {
            throw new NumberFormatException("Expected an int but was " + this.f308683n + m238418v());
        }
        this.f308683n = null;
        this.f308680k = 0;
        int[] iArr3 = this.f308687r;
        int i19 = this.f308685p - 1;
        iArr3[i19] = iArr3[i19] + 1;
        return i18;
    }

    public long nextLong() throws IOException, NumberFormatException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 15) {
            this.f308680k = 0;
            int[] iArr = this.f308687r;
            int i14 = this.f308685p - 1;
            iArr[i14] = iArr[i14] + 1;
            return this.f308681l;
        }
        if (iM238410e == 16) {
            this.f308683n = new String(this.f308675f, this.f308676g, this.f308682m);
            this.f308676g += this.f308682m;
        } else {
            if (iM238410e != 8 && iM238410e != 9 && iM238410e != 10) {
                throw new IllegalStateException("Expected a long but was " + mo189855I() + m238418v());
            }
            if (iM238410e == 10) {
                this.f308683n = m238401A();
            } else {
                this.f308683n = m238420z(iM238410e == 8 ? '\'' : '\"');
            }
            try {
                long j14 = Long.parseLong(this.f308683n);
                this.f308680k = 0;
                int[] iArr2 = this.f308687r;
                int i15 = this.f308685p - 1;
                iArr2[i15] = iArr2[i15] + 1;
                return j14;
            } catch (NumberFormatException unused) {
            }
        }
        this.f308680k = 11;
        double d14 = Double.parseDouble(this.f308683n);
        long j15 = (long) d14;
        if (j15 != d14) {
            throw new NumberFormatException("Expected a long but was " + this.f308683n + m238418v());
        }
        this.f308683n = null;
        this.f308680k = 0;
        int[] iArr3 = this.f308687r;
        int i16 = this.f308685p - 1;
        iArr3[i16] = iArr3[i16] + 1;
        return j15;
    }

    public String nextName() throws IOException {
        String strM238420z;
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 14) {
            strM238420z = m238401A();
        } else if (iM238410e == 12) {
            strM238420z = m238420z('\'');
        } else {
            if (iM238410e != 13) {
                throw new IllegalStateException("Expected a name but was " + mo189855I() + m238418v());
            }
            strM238420z = m238420z('\"');
        }
        this.f308680k = 0;
        this.f308686q[this.f308685p - 1] = strM238420z;
        return strM238420z;
    }

    public String nextString() throws IOException {
        String str;
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 10) {
            str = m238401A();
        } else if (iM238410e == 8) {
            str = m238420z('\'');
        } else if (iM238410e == 9) {
            str = m238420z('\"');
        } else if (iM238410e == 11) {
            str = this.f308683n;
            this.f308683n = null;
        } else if (iM238410e == 15) {
            str = Long.toString(this.f308681l);
        } else {
            if (iM238410e != 16) {
                throw new IllegalStateException("Expected a string but was " + mo189855I() + m238418v());
            }
            str = new String(this.f308675f, this.f308676g, this.f308682m);
            this.f308676g += this.f308682m;
        }
        this.f308680k = 0;
        int[] iArr = this.f308687r;
        int i14 = this.f308685p - 1;
        iArr[i14] = iArr[i14] + 1;
        return str;
    }

    /* renamed from: r */
    public final boolean m238416r() {
        return this.f308674e;
    }

    /* renamed from: s */
    public final boolean m238417s(char c14) throws IOException {
        if (c14 == '\t' || c14 == '\n' || c14 == '\f' || c14 == '\r' || c14 == ' ') {
            return false;
        }
        if (c14 != '#') {
            if (c14 == ',') {
                return false;
            }
            if (c14 != '/' && c14 != '=') {
                if (c14 == '{' || c14 == '}' || c14 == ':') {
                    return false;
                }
                if (c14 != ';') {
                    switch (c14) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m238407c();
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void skipValue() throws IOException {
        int i14 = 0;
        do {
            int iM238410e = this.f308680k;
            if (iM238410e == 0) {
                iM238410e = m238410e();
            }
            switch (iM238410e) {
                case 1:
                    m238404Q(3);
                    i14++;
                    this.f308680k = 0;
                    break;
                case 2:
                    if (i14 == 0) {
                        this.f308686q[this.f308685p - 1] = null;
                    }
                    this.f308685p--;
                    i14--;
                    this.f308680k = 0;
                    break;
                case 3:
                    m238404Q(1);
                    i14++;
                    this.f308680k = 0;
                    break;
                case 4:
                    this.f308685p--;
                    i14--;
                    this.f308680k = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.f308680k = 0;
                    break;
                case 8:
                    m238408c0('\'');
                    this.f308680k = 0;
                    break;
                case 9:
                    m238408c0('\"');
                    this.f308680k = 0;
                    break;
                case 10:
                    m238414l0();
                    this.f308680k = 0;
                    break;
                case 12:
                    m238408c0('\'');
                    if (i14 == 0) {
                        this.f308686q[this.f308685p - 1] = "<skipped>";
                    }
                    this.f308680k = 0;
                    break;
                case 13:
                    m238408c0('\"');
                    if (i14 == 0) {
                        this.f308686q[this.f308685p - 1] = "<skipped>";
                    }
                    this.f308680k = 0;
                    break;
                case 14:
                    m238414l0();
                    if (i14 == 0) {
                        this.f308686q[this.f308685p - 1] = "<skipped>";
                    }
                    this.f308680k = 0;
                    break;
                case 16:
                    this.f308676g += this.f308682m;
                    this.f308680k = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i14 > 0);
        int[] iArr = this.f308687r;
        int i15 = this.f308685p - 1;
        iArr[i15] = iArr[i15] + 1;
    }

    public String toString() {
        return getClass().getSimpleName() + m238418v();
    }

    /* renamed from: v */
    public String m238418v() {
        return " at line " + (this.f308678i + 1) + " column " + ((this.f308676g - this.f308679j) + 1) + " path " + getPath();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        return r5;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m238419x(boolean r9) throws java.io.IOException {
        /*
            r8 = this;
            char[] r0 = r8.f308675f
            int r1 = r8.f308676g
            int r2 = r8.f308677h
        L6:
            r3 = 1
            if (r1 != r2) goto L34
            r8.f308676g = r1
            boolean r1 = r8.m238411h(r3)
            if (r1 != 0) goto L30
            if (r9 != 0) goto L15
            r8 = -1
            return r8
        L15:
            java.io.EOFException r9 = new java.io.EOFException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "End of input"
            r0.append(r1)
            java.lang.String r8 = r8.m238418v()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r9.<init>(r8)
            throw r9
        L30:
            int r1 = r8.f308676g
            int r2 = r8.f308677h
        L34:
            int r4 = r1 + 1
            char r5 = r0[r1]
            r6 = 10
            if (r5 != r6) goto L45
            int r1 = r8.f308678i
            int r1 = r1 + r3
            r8.f308678i = r1
            r8.f308679j = r4
            goto Lb2
        L45:
            r6 = 32
            if (r5 == r6) goto Lb2
            r6 = 13
            if (r5 == r6) goto Lb2
            r6 = 9
            if (r5 != r6) goto L52
            goto Lb2
        L52:
            r6 = 47
            if (r5 != r6) goto L9d
            r8.f308676g = r4
            r7 = 2
            if (r4 != r2) goto L69
            r8.f308676g = r1
            boolean r1 = r8.m238411h(r7)
            int r2 = r8.f308676g
            int r2 = r2 + r3
            r8.f308676g = r2
            if (r1 != 0) goto L69
            goto L76
        L69:
            r8.m238407c()
            int r1 = r8.f308676g
            char r2 = r0[r1]
            r3 = 42
            if (r2 == r3) goto L83
            if (r2 == r6) goto L77
        L76:
            return r5
        L77:
            int r1 = r1 + 1
            r8.f308676g = r1
            r8.m238413k0()
            int r1 = r8.f308676g
            int r2 = r8.f308677h
            goto L6
        L83:
            int r1 = r1 + 1
            r8.f308676g = r1
        */
        //  java.lang.String r1 = "*/"
        /*
            boolean r1 = r8.m238412i0(r1)
            if (r1 == 0) goto L96
            int r1 = r8.f308676g
            int r1 = r1 + r7
            int r2 = r8.f308677h
            goto L6
        L96:
            java.lang.String r9 = "Unterminated comment"
            java.io.IOException r8 = r8.m238415m0(r9)
            throw r8
        L9d:
            r1 = 35
            if (r5 != r1) goto Laf
            r8.f308676g = r4
            r8.m238407c()
            r8.m238413k0()
            int r1 = r8.f308676g
            int r2 = r8.f308677h
            goto L6
        Laf:
            r8.f308676g = r4
            return r5
        Lb2:
            r1 = r4
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: up3.C76131a.m238419x(boolean):int");
    }

    /* renamed from: y */
    public void mo189867y() throws IOException {
        int iM238410e = this.f308680k;
        if (iM238410e == 0) {
            iM238410e = m238410e();
        }
        if (iM238410e == 7) {
            this.f308680k = 0;
            int[] iArr = this.f308687r;
            int i14 = this.f308685p - 1;
            iArr[i14] = iArr[i14] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + mo189855I() + m238418v());
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        r1.append(r0, r3, r2 - r3);
        r9.f308676g = r2;
     */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m238420z(char r10) throws java.io.IOException {
        /*
            r9 = this;
            char[] r0 = r9.f308675f
            r1 = 0
        L3:
            int r2 = r9.f308676g
            int r3 = r9.f308677h
        L7:
            r4 = r3
            r3 = r2
        L9:
            r5 = 16
            r6 = 1
            if (r2 >= r4) goto L5a
            int r7 = r2 + 1
            char r2 = r0[r2]
            if (r2 != r10) goto L28
            r9.f308676g = r7
            int r7 = r7 - r3
            int r7 = r7 - r6
            if (r1 != 0) goto L20
            java.lang.String r9 = new java.lang.String
            r9.<init>(r0, r3, r7)
            return r9
        L20:
            r1.append(r0, r3, r7)
            java.lang.String r9 = r1.toString()
            return r9
        L28:
            r8 = 92
            if (r2 != r8) goto L4d
            r9.f308676g = r7
            int r7 = r7 - r3
            int r2 = r7 + (-1)
            if (r1 != 0) goto L3e
            int r7 = r7 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r4 = java.lang.Math.max(r7, r5)
            r1.<init>(r4)
        L3e:
            r1.append(r0, r3, r2)
            char r2 = r9.m238405Y()
            r1.append(r2)
            int r2 = r9.f308676g
            int r3 = r9.f308677h
            goto L7
        L4d:
            r5 = 10
            if (r2 != r5) goto L58
            int r2 = r9.f308678i
            int r2 = r2 + r6
            r9.f308678i = r2
            r9.f308679j = r7
        L58:
            r2 = r7
            goto L9
        L5a:
            if (r1 != 0) goto L6a
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6a:
            int r4 = r2 - r3
            r1.append(r0, r3, r4)
            r9.f308676g = r2
            boolean r2 = r9.m238411h(r6)
            if (r2 == 0) goto L78
            goto L3
        L78:
            java.lang.String r10 = "Unterminated string"
            java.io.IOException r9 = r9.m238415m0(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: up3.C76131a.m238420z(char):java.lang.String");
    }
}
