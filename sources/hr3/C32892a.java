package hr3;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import javax.security.auth.x500.X500Principal;

/* compiled from: DistinguishedNameParser.java */
/* renamed from: hr3.a */
/* loaded from: classes11.dex */
public final class C32892a {

    /* renamed from: a */
    public final String f123969a;

    /* renamed from: b */
    public final int f123970b;

    /* renamed from: c */
    public int f123971c;

    /* renamed from: d */
    public int f123972d;

    /* renamed from: e */
    public int f123973e;

    /* renamed from: f */
    public int f123974f;

    /* renamed from: g */
    public char[] f123975g;

    public C32892a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f123969a = name;
        this.f123970b = name.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r2 = r8.f123972d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        return new java.lang.String(r1, r2, r8.f123973e - r2);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m97616a() {
        /*
            r8 = this;
            int r0 = r8.f123971c
            r8.f123972d = r0
            r8.f123973e = r0
        L6:
            int r0 = r8.f123971c
            int r1 = r8.f123970b
            if (r0 < r1) goto L19
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f123975g
            int r2 = r8.f123972d
            int r8 = r8.f123973e
            int r8 = r8 - r2
            r0.<init>(r1, r2, r8)
            return r0
        L19:
            char[] r1 = r8.f123975g
            char r2 = r1[r0]
            r3 = 44
            r4 = 43
            r5 = 59
            r6 = 32
            if (r2 == r6) goto L5c
            if (r2 == r5) goto L51
            r5 = 92
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L51
            if (r2 == r3) goto L51
            int r3 = r8.f123973e
            int r4 = r3 + 1
            r8.f123973e = r4
            r1[r3] = r2
            int r0 = r0 + 1
            r8.f123971c = r0
            goto L6
        L3e:
            int r0 = r8.f123973e
            int r2 = r0 + 1
            r8.f123973e = r2
            char r2 = r8.m97619d()
            r1[r0] = r2
            int r0 = r8.f123971c
            int r0 = r0 + 1
            r8.f123971c = r0
            goto L6
        L51:
            java.lang.String r0 = new java.lang.String
            int r2 = r8.f123972d
            int r8 = r8.f123973e
            int r8 = r8 - r2
            r0.<init>(r1, r2, r8)
            return r0
        L5c:
            int r2 = r8.f123973e
            r8.f123974f = r2
            int r0 = r0 + 1
            r8.f123971c = r0
            int r0 = r2 + 1
            r8.f123973e = r0
            r1[r2] = r6
        L6a:
            int r0 = r8.f123971c
            int r1 = r8.f123970b
            if (r0 >= r1) goto L83
            char[] r2 = r8.f123975g
            char r7 = r2[r0]
            if (r7 != r6) goto L83
            int r1 = r8.f123973e
            int r7 = r1 + 1
            r8.f123973e = r7
            r2[r1] = r6
            int r0 = r0 + 1
            r8.f123971c = r0
            goto L6a
        L83:
            if (r0 == r1) goto L8f
            char[] r1 = r8.f123975g
            char r0 = r1[r0]
            if (r0 == r3) goto L8f
            if (r0 == r4) goto L8f
            if (r0 != r5) goto L6
        L8f:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r8.f123975g
            int r2 = r8.f123972d
            int r8 = r8.f123974f
            int r8 = r8 - r2
            r0.<init>(r1, r2, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hr3.C32892a.m97616a():java.lang.String");
    }

    /* renamed from: b */
    public String m97617b(String str) {
        this.f123971c = 0;
        this.f123972d = 0;
        this.f123973e = 0;
        this.f123974f = 0;
        this.f123975g = this.f123969a.toCharArray();
        String strM97622g = m97622g();
        if (strM97622g == null) {
            return null;
        }
        do {
            int i14 = this.f123971c;
            if (i14 == this.f123970b) {
                return null;
            }
            char c14 = this.f123975g[i14];
            String strM97616a = c14 != '\"' ? c14 != '#' ? (c14 == '+' || c14 == ',' || c14 == ';') ? "" : m97616a() : m97621f() : m97623h();
            if (str.equalsIgnoreCase(strM97622g)) {
                return strM97616a;
            }
            int i15 = this.f123971c;
            if (i15 >= this.f123970b) {
                return null;
            }
            char c15 = this.f123975g[i15];
            if (c15 != ',' && c15 != ';' && c15 != '+') {
                throw new IllegalStateException("Malformed DN: " + this.f123969a);
            }
            this.f123971c = i15 + 1;
            strM97622g = m97622g();
        } while (strM97622g != null);
        throw new IllegalStateException("Malformed DN: " + this.f123969a);
    }

    /* renamed from: c */
    public final int m97618c(int i14) {
        int i15;
        int i16;
        int i17 = i14 + 1;
        if (i17 >= this.f123970b) {
            throw new IllegalStateException("Malformed DN: " + this.f123969a);
        }
        char[] cArr = this.f123975g;
        char c14 = cArr[i14];
        if (c14 >= '0' && c14 <= '9') {
            i15 = c14 - '0';
        } else if (c14 >= 'a' && c14 <= 'f') {
            i15 = c14 - 'W';
        } else {
            if (c14 < 'A' || c14 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f123969a);
            }
            i15 = c14 - '7';
        }
        char c15 = cArr[i17];
        if (c15 >= '0' && c15 <= '9') {
            i16 = c15 - '0';
        } else if (c15 >= 'a' && c15 <= 'f') {
            i16 = c15 - 'W';
        } else {
            if (c15 < 'A' || c15 > 'F') {
                throw new IllegalStateException("Malformed DN: " + this.f123969a);
            }
            i16 = c15 - '7';
        }
        return (i15 << 4) + i16;
    }

    /* renamed from: d */
    public final char m97619d() {
        int i14 = this.f123971c + 1;
        this.f123971c = i14;
        if (i14 == this.f123970b) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f123969a);
        }
        char c14 = this.f123975g[i14];
        if (c14 != ' ' && c14 != '%' && c14 != '\\' && c14 != '_' && c14 != '\"' && c14 != '#') {
            switch (c14) {
                default:
                    switch (c14) {
                        case ';':
                        case '<':
                        case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                        case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                            break;
                        default:
                            return m97620e();
                    }
                case '*':
                case '+':
                case ',':
                    return c14;
            }
        }
        return c14;
    }

    /* renamed from: e */
    public final char m97620e() {
        int i14;
        int i15;
        int iM97618c = m97618c(this.f123971c);
        this.f123971c++;
        if (iM97618c < 128) {
            return (char) iM97618c;
        }
        if (iM97618c < 192 || iM97618c > 247) {
            return '?';
        }
        if (iM97618c <= 223) {
            i14 = iM97618c & 31;
            i15 = 1;
        } else if (iM97618c <= 239) {
            i14 = iM97618c & 15;
            i15 = 2;
        } else {
            i14 = iM97618c & 7;
            i15 = 3;
        }
        for (int i16 = 0; i16 < i15; i16++) {
            int i17 = this.f123971c;
            int i18 = i17 + 1;
            this.f123971c = i18;
            if (i18 == this.f123970b || this.f123975g[i18] != '\\') {
                return '?';
            }
            int i19 = i17 + 2;
            this.f123971c = i19;
            int iM97618c2 = m97618c(i19);
            this.f123971c++;
            if ((iM97618c2 & 192) != 128) {
                return '?';
            }
            i14 = (i14 << 6) + (iM97618c2 & 63);
        }
        return (char) i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r6.f123973e = r0;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m97621f() {
        /*
            r6 = this;
            int r0 = r6.f123971c
            int r1 = r0 + 4
            int r2 = r6.f123970b
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r2) goto L98
            r6.f123972d = r0
            int r0 = r0 + 1
            r6.f123971c = r0
        L10:
            int r0 = r6.f123971c
            int r1 = r6.f123970b
            if (r0 == r1) goto L54
            char[] r1 = r6.f123975g
            char r2 = r1[r0]
            r4 = 43
            if (r2 == r4) goto L54
            r4 = 44
            if (r2 == r4) goto L54
            r4 = 59
            if (r2 != r4) goto L27
            goto L54
        L27:
            r4 = 32
            if (r2 != r4) goto L42
            r6.f123973e = r0
            int r0 = r0 + 1
            r6.f123971c = r0
        L31:
            int r0 = r6.f123971c
            int r1 = r6.f123970b
            if (r0 >= r1) goto L56
            char[] r1 = r6.f123975g
            char r1 = r1[r0]
            if (r1 != r4) goto L56
            int r0 = r0 + 1
            r6.f123971c = r0
            goto L31
        L42:
            r4 = 65
            if (r2 < r4) goto L4f
            r4 = 70
            if (r2 > r4) goto L4f
            int r2 = r2 + 32
            char r2 = (char) r2
            r1[r0] = r2
        L4f:
            int r0 = r0 + 1
            r6.f123971c = r0
            goto L10
        L54:
            r6.f123973e = r0
        L56:
            int r0 = r6.f123973e
            int r1 = r6.f123972d
            int r0 = r0 - r1
            r2 = 5
            if (r0 < r2) goto L81
            r2 = r0 & 1
            if (r2 == 0) goto L81
            int r2 = r0 / 2
            byte[] r3 = new byte[r2]
            int r1 = r1 + 1
            r4 = 0
        L69:
            if (r4 >= r2) goto L77
            int r5 = r6.m97618c(r1)
            byte r5 = (byte) r5
            r3[r4] = r5
            int r1 = r1 + 2
            int r4 = r4 + 1
            goto L69
        L77:
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.f123975g
            int r6 = r6.f123972d
            r1.<init>(r2, r6, r0)
            return r1
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r6 = r6.f123969a
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
        L98:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r6 = r6.f123969a
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hr3.C32892a.m97621f():java.lang.String");
    }

    /* renamed from: g */
    public final String m97622g() {
        int i14;
        int i15;
        int i16;
        int i17;
        char c14;
        int i18;
        int i19;
        char c15;
        char c16;
        while (true) {
            i14 = this.f123971c;
            i15 = this.f123970b;
            if (i14 >= i15 || this.f123975g[i14] != ' ') {
                break;
            }
            this.f123971c = i14 + 1;
        }
        if (i14 == i15) {
            return null;
        }
        this.f123972d = i14;
        this.f123971c = i14 + 1;
        while (true) {
            i16 = this.f123971c;
            i17 = this.f123970b;
            if (i16 >= i17 || (c16 = this.f123975g[i16]) == '=' || c16 == ' ') {
                break;
            }
            this.f123971c = i16 + 1;
        }
        if (i16 >= i17) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f123969a);
        }
        this.f123973e = i16;
        if (this.f123975g[i16] == ' ') {
            while (true) {
                i18 = this.f123971c;
                i19 = this.f123970b;
                if (i18 >= i19 || (c15 = this.f123975g[i18]) == '=' || c15 != ' ') {
                    break;
                }
                this.f123971c = i18 + 1;
            }
            if (this.f123975g[i18] != '=' || i18 == i19) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f123969a);
            }
        }
        this.f123971c++;
        while (true) {
            int i24 = this.f123971c;
            if (i24 >= this.f123970b || this.f123975g[i24] != ' ') {
                break;
            }
            this.f123971c = i24 + 1;
        }
        int i25 = this.f123973e;
        int i26 = this.f123972d;
        if (i25 - i26 > 4) {
            char[] cArr = this.f123975g;
            if (cArr[i26 + 3] == '.' && (((c14 = cArr[i26]) == 'O' || c14 == 'o') && ((cArr[i26 + 1] == 'I' || cArr[i26 + 1] == 'i') && (cArr[i26 + 2] == 'D' || cArr[i26 + 2] == 'd')))) {
                this.f123972d = i26 + 4;
            }
        }
        char[] cArr2 = this.f123975g;
        int i27 = this.f123972d;
        return new String(cArr2, i27, i25 - i27);
    }

    /* renamed from: h */
    public final String m97623h() {
        int i14 = this.f123971c + 1;
        this.f123971c = i14;
        this.f123972d = i14;
        this.f123973e = i14;
        while (true) {
            int i15 = this.f123971c;
            if (i15 == this.f123970b) {
                throw new IllegalStateException("Unexpected end of DN: " + this.f123969a);
            }
            char[] cArr = this.f123975g;
            char c14 = cArr[i15];
            if (c14 == '\"') {
                this.f123971c = i15 + 1;
                while (true) {
                    int i16 = this.f123971c;
                    if (i16 >= this.f123970b || this.f123975g[i16] != ' ') {
                        break;
                    }
                    this.f123971c = i16 + 1;
                }
                char[] cArr2 = this.f123975g;
                int i17 = this.f123972d;
                return new String(cArr2, i17, this.f123973e - i17);
            }
            if (c14 == '\\') {
                cArr[this.f123973e] = m97619d();
            } else {
                cArr[this.f123973e] = c14;
            }
            this.f123971c++;
            this.f123973e++;
        }
    }
}
