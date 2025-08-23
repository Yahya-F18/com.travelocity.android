package mm3;

/* compiled from: CharMatcher.java */
/* renamed from: mm3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC52596d implements InterfaceC52610r<Character> {

    /* compiled from: CharMatcher.java */
    /* renamed from: mm3.d$a */
    public static abstract class a extends AbstractC52596d {
        @Override // mm3.InterfaceC52610r
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch4) {
            return super.m165229b(ch4);
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: mm3.d$b */
    public static final class b extends a {

        /* renamed from: d */
        public final char f210583d;

        public b(char c14) {
            this.f210583d = c14;
        }

        @Override // mm3.AbstractC52596d
        /* renamed from: e */
        public boolean mo165231e(char c14) {
            return c14 == this.f210583d;
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC52596d.m165227g(this.f210583d) + "')";
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: mm3.d$c */
    public static abstract class c extends a {

        /* renamed from: d */
        public final String f210584d;

        public c(String str) {
            this.f210584d = (String) C52609q.m165296q(str);
        }

        public final String toString() {
            return this.f210584d;
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: mm3.d$d */
    public static final class d extends c {

        /* renamed from: e */
        public static final AbstractC52596d f210585e = new d();

        public d() {
            super("CharMatcher.none()");
        }

        @Override // mm3.AbstractC52596d
        /* renamed from: c */
        public int mo165230c(CharSequence charSequence, int i14) {
            C52609q.m165299t(i14, charSequence.length());
            return -1;
        }

        @Override // mm3.AbstractC52596d
        /* renamed from: e */
        public boolean mo165231e(char c14) {
            return false;
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: mm3.d$e */
    public static final class e extends c {

        /* renamed from: e */
        public static final int f210586e = Integer.numberOfLeadingZeros(31);

        /* renamed from: f */
        public static final AbstractC52596d f210587f = new e();

        public e() {
            super("CharMatcher.whitespace()");
        }

        @Override // mm3.AbstractC52596d
        /* renamed from: e */
        public boolean mo165231e(char c14) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c14) >>> f210586e) == c14;
        }
    }

    /* renamed from: d */
    public static AbstractC52596d m165225d(char c14) {
        return new b(c14);
    }

    /* renamed from: f */
    public static AbstractC52596d m165226f() {
        return d.f210585e;
    }

    /* renamed from: g */
    public static String m165227g(char c14) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i14 = 0; i14 < 4; i14++) {
            cArr[5 - i14] = "0123456789ABCDEF".charAt(c14 & 15);
            c14 = (char) (c14 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* renamed from: h */
    public static AbstractC52596d m165228h() {
        return e.f210587f;
    }

    @Deprecated
    /* renamed from: b */
    public boolean m165229b(Character ch4) {
        return mo165231e(ch4.charValue());
    }

    /* renamed from: c */
    public int mo165230c(CharSequence charSequence, int i14) {
        int length = charSequence.length();
        C52609q.m165299t(i14, length);
        while (i14 < length) {
            if (mo165231e(charSequence.charAt(i14))) {
                return i14;
            }
            i14++;
        }
        return -1;
    }

    /* renamed from: e */
    public abstract boolean mo165231e(char c14);
}
