package p369k3;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* compiled from: BidiFormatter.java */
/* renamed from: k3.a */
/* loaded from: classes.dex */
public final class C38632a {

    /* renamed from: d */
    public static final InterfaceC38636e f149415d;

    /* renamed from: e */
    public static final String f149416e;

    /* renamed from: f */
    public static final String f149417f;

    /* renamed from: g */
    public static final C38632a f149418g;

    /* renamed from: h */
    public static final C38632a f149419h;

    /* renamed from: a */
    public final boolean f149420a;

    /* renamed from: b */
    public final int f149421b;

    /* renamed from: c */
    public final InterfaceC38636e f149422c;

    /* compiled from: BidiFormatter.java */
    /* renamed from: k3.a$a */
    public static final class a {

        /* renamed from: a */
        public boolean f149423a;

        /* renamed from: b */
        public int f149424b;

        /* renamed from: c */
        public InterfaceC38636e f149425c;

        public a() {
            m115527c(C38632a.m115517e(Locale.getDefault()));
        }

        /* renamed from: b */
        public static C38632a m115525b(boolean z14) {
            return z14 ? C38632a.f149419h : C38632a.f149418g;
        }

        /* renamed from: a */
        public C38632a m115526a() {
            return (this.f149424b == 2 && this.f149425c == C38632a.f149415d) ? m115525b(this.f149423a) : new C38632a(this.f149423a, this.f149424b, this.f149425c);
        }

        /* renamed from: c */
        public final void m115527c(boolean z14) {
            this.f149423a = z14;
            this.f149425c = C38632a.f149415d;
            this.f149424b = 2;
        }
    }

    /* compiled from: BidiFormatter.java */
    /* renamed from: k3.a$b */
    public static class b {

        /* renamed from: f */
        public static final byte[] f149426f = new byte[1792];

        /* renamed from: a */
        public final CharSequence f149427a;

        /* renamed from: b */
        public final boolean f149428b;

        /* renamed from: c */
        public final int f149429c;

        /* renamed from: d */
        public int f149430d;

        /* renamed from: e */
        public char f149431e;

        static {
            for (int i14 = 0; i14 < 1792; i14++) {
                f149426f[i14] = Character.getDirectionality(i14);
            }
        }

        public b(CharSequence charSequence, boolean z14) {
            this.f149427a = charSequence;
            this.f149428b = z14;
            this.f149429c = charSequence.length();
        }

        /* renamed from: c */
        public static byte m115528c(char c14) {
            return c14 < 1792 ? f149426f[c14] : Character.getDirectionality(c14);
        }

        /* renamed from: a */
        public byte m115529a() {
            char cCharAt = this.f149427a.charAt(this.f149430d - 1);
            this.f149431e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f149427a, this.f149430d);
                this.f149430d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f149430d--;
            byte bM115528c = m115528c(this.f149431e);
            if (this.f149428b) {
                char c14 = this.f149431e;
                if (c14 == '>') {
                    return m115535h();
                }
                if (c14 == ';') {
                    return m115533f();
                }
            }
            return bM115528c;
        }

        /* renamed from: b */
        public byte m115530b() {
            char cCharAt = this.f149427a.charAt(this.f149430d);
            this.f149431e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f149427a, this.f149430d);
                this.f149430d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f149430d++;
            byte bM115528c = m115528c(this.f149431e);
            if (this.f149428b) {
                char c14 = this.f149431e;
                if (c14 == '<') {
                    return m115536i();
                }
                if (c14 == '&') {
                    return m115534g();
                }
            }
            return bM115528c;
        }

        /* renamed from: d */
        public int m115531d() {
            this.f149430d = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (this.f149430d < this.f149429c && i14 == 0) {
                byte bM115530b = m115530b();
                if (bM115530b != 0) {
                    if (bM115530b == 1 || bM115530b == 2) {
                        if (i16 == 0) {
                            return 1;
                        }
                    } else if (bM115530b != 9) {
                        switch (bM115530b) {
                            case 14:
                            case 15:
                                i16++;
                                i15 = -1;
                                continue;
                            case 16:
                            case 17:
                                i16++;
                                i15 = 1;
                                continue;
                            case 18:
                                i16--;
                                i15 = 0;
                                continue;
                        }
                    }
                } else if (i16 == 0) {
                    return -1;
                }
                i14 = i16;
            }
            if (i14 == 0) {
                return 0;
            }
            if (i15 != 0) {
                return i15;
            }
            while (this.f149430d > 0) {
                switch (m115529a()) {
                    case 14:
                    case 15:
                        if (i14 == i16) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i14 == i16) {
                            return 1;
                        }
                        break;
                    case 18:
                        i16++;
                        continue;
                }
                i16--;
            }
            return 0;
        }

        /* renamed from: e */
        public int m115532e() {
            this.f149430d = this.f149429c;
            int i14 = 0;
            while (true) {
                int i15 = i14;
                while (this.f149430d > 0) {
                    byte bM115529a = m115529a();
                    if (bM115529a != 0) {
                        if (bM115529a == 1 || bM115529a == 2) {
                            if (i14 == 0) {
                                return 1;
                            }
                            if (i15 == 0) {
                                break;
                            }
                        } else if (bM115529a != 9) {
                            switch (bM115529a) {
                                case 14:
                                case 15:
                                    if (i15 == i14) {
                                        return -1;
                                    }
                                    i14--;
                                    break;
                                case 16:
                                case 17:
                                    if (i15 == i14) {
                                        return 1;
                                    }
                                    i14--;
                                    break;
                                case 18:
                                    i14++;
                                    break;
                                default:
                                    if (i15 != 0) {
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        if (i14 == 0) {
                            return -1;
                        }
                        if (i15 == 0) {
                            break;
                        }
                    }
                }
                return 0;
            }
        }

        /* renamed from: f */
        public final byte m115533f() {
            char cCharAt;
            int i14 = this.f149430d;
            do {
                int i15 = this.f149430d;
                if (i15 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f149427a;
                int i16 = i15 - 1;
                this.f149430d = i16;
                cCharAt = charSequence.charAt(i16);
                this.f149431e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f149430d = i14;
            this.f149431e = ';';
            return (byte) 13;
        }

        /* renamed from: g */
        public final byte m115534g() {
            char cCharAt;
            do {
                int i14 = this.f149430d;
                if (i14 >= this.f149429c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f149427a;
                this.f149430d = i14 + 1;
                cCharAt = charSequence.charAt(i14);
                this.f149431e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        public final byte m115535h() {
            char cCharAt;
            int i14 = this.f149430d;
            while (true) {
                int i15 = this.f149430d;
                if (i15 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f149427a;
                int i16 = i15 - 1;
                this.f149430d = i16;
                char cCharAt2 = charSequence.charAt(i16);
                this.f149431e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i17 = this.f149430d;
                        if (i17 > 0) {
                            CharSequence charSequence2 = this.f149427a;
                            int i18 = i17 - 1;
                            this.f149430d = i18;
                            cCharAt = charSequence2.charAt(i18);
                            this.f149431e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f149430d = i14;
            this.f149431e = '>';
            return (byte) 13;
        }

        /* renamed from: i */
        public final byte m115536i() {
            char cCharAt;
            int i14 = this.f149430d;
            while (true) {
                int i15 = this.f149430d;
                if (i15 >= this.f149429c) {
                    this.f149430d = i14;
                    this.f149431e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f149427a;
                this.f149430d = i15 + 1;
                char cCharAt2 = charSequence.charAt(i15);
                this.f149431e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i16 = this.f149430d;
                        if (i16 < this.f149429c) {
                            CharSequence charSequence2 = this.f149427a;
                            this.f149430d = i16 + 1;
                            cCharAt = charSequence2.charAt(i16);
                            this.f149431e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }
    }

    static {
        InterfaceC38636e interfaceC38636e = C38637f.f149442c;
        f149415d = interfaceC38636e;
        f149416e = Character.toString((char) 8206);
        f149417f = Character.toString((char) 8207);
        f149418g = new C38632a(false, 2, interfaceC38636e);
        f149419h = new C38632a(true, 2, interfaceC38636e);
    }

    public C38632a(boolean z14, int i14, InterfaceC38636e interfaceC38636e) {
        this.f149420a = z14;
        this.f149421b = i14;
        this.f149422c = interfaceC38636e;
    }

    /* renamed from: a */
    public static int m115514a(CharSequence charSequence) {
        return new b(charSequence, false).m115531d();
    }

    /* renamed from: b */
    public static int m115515b(CharSequence charSequence) {
        return new b(charSequence, false).m115532e();
    }

    /* renamed from: c */
    public static C38632a m115516c() {
        return new a().m115526a();
    }

    /* renamed from: e */
    public static boolean m115517e(Locale locale) {
        return C38638g.m115556a(locale) == 1;
    }

    /* renamed from: d */
    public boolean m115518d() {
        return (this.f149421b & 2) != 0;
    }

    /* renamed from: f */
    public final String m115519f(CharSequence charSequence, InterfaceC38636e interfaceC38636e) {
        boolean zIsRtl = interfaceC38636e.isRtl(charSequence, 0, charSequence.length());
        return (this.f149420a || !(zIsRtl || m115515b(charSequence) == 1)) ? this.f149420a ? (!zIsRtl || m115515b(charSequence) == -1) ? f149417f : "" : "" : f149416e;
    }

    /* renamed from: g */
    public final String m115520g(CharSequence charSequence, InterfaceC38636e interfaceC38636e) {
        boolean zIsRtl = interfaceC38636e.isRtl(charSequence, 0, charSequence.length());
        return (this.f149420a || !(zIsRtl || m115514a(charSequence) == 1)) ? this.f149420a ? (!zIsRtl || m115514a(charSequence) == -1) ? f149417f : "" : "" : f149416e;
    }

    /* renamed from: h */
    public CharSequence m115521h(CharSequence charSequence) {
        return m115522i(charSequence, this.f149422c, true);
    }

    /* renamed from: i */
    public CharSequence m115522i(CharSequence charSequence, InterfaceC38636e interfaceC38636e, boolean z14) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = interfaceC38636e.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m115518d() && z14) {
            spannableStringBuilder.append((CharSequence) m115520g(charSequence, zIsRtl ? C38637f.f149441b : C38637f.f149440a));
        }
        if (zIsRtl != this.f149420a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z14) {
            spannableStringBuilder.append((CharSequence) m115519f(charSequence, zIsRtl ? C38637f.f149441b : C38637f.f149440a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: j */
    public String m115523j(String str) {
        return m115524k(str, this.f149422c, true);
    }

    /* renamed from: k */
    public String m115524k(String str, InterfaceC38636e interfaceC38636e, boolean z14) {
        if (str == null) {
            return null;
        }
        return m115522i(str, interfaceC38636e, z14).toString();
    }
}
