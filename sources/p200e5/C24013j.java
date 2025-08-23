package p200e5;

import androidx.media3.common.util.C4197k0;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Arrays;

/* compiled from: ColorInfo.java */
/* renamed from: e5.j */
/* loaded from: classes.dex */
public final class C24013j {

    /* renamed from: h */
    public static final C24013j f84506h = new b().m70662d(1).m70661c(2).m70663e(3).m70659a();

    /* renamed from: i */
    public static final C24013j f84507i = new b().m70662d(1).m70661c(1).m70663e(2).m70659a();

    /* renamed from: j */
    public static final String f84508j = C4197k0.m19193E0(0);

    /* renamed from: k */
    public static final String f84509k = C4197k0.m19193E0(1);

    /* renamed from: l */
    public static final String f84510l = C4197k0.m19193E0(2);

    /* renamed from: m */
    public static final String f84511m = C4197k0.m19193E0(3);

    /* renamed from: n */
    public static final String f84512n = C4197k0.m19193E0(4);

    /* renamed from: o */
    public static final String f84513o = C4197k0.m19193E0(5);

    /* renamed from: p */
    @Deprecated
    public static final InterfaceC24009h<C24013j> f84514p = new C23997b();

    /* renamed from: a */
    public final int f84515a;

    /* renamed from: b */
    public final int f84516b;

    /* renamed from: c */
    public final int f84517c;

    /* renamed from: d */
    public final byte[] f84518d;

    /* renamed from: e */
    public final int f84519e;

    /* renamed from: f */
    public final int f84520f;

    /* renamed from: g */
    public int f84521g;

    /* compiled from: ColorInfo.java */
    /* renamed from: e5.j$b */
    public static final class b {

        /* renamed from: a */
        public int f84522a;

        /* renamed from: b */
        public int f84523b;

        /* renamed from: c */
        public int f84524c;

        /* renamed from: d */
        public byte[] f84525d;

        /* renamed from: e */
        public int f84526e;

        /* renamed from: f */
        public int f84527f;

        /* renamed from: a */
        public C24013j m70659a() {
            return new C24013j(this.f84522a, this.f84523b, this.f84524c, this.f84525d, this.f84526e, this.f84527f);
        }

        /* renamed from: b */
        public b m70660b(int i14) {
            this.f84527f = i14;
            return this;
        }

        /* renamed from: c */
        public b m70661c(int i14) {
            this.f84523b = i14;
            return this;
        }

        /* renamed from: d */
        public b m70662d(int i14) {
            this.f84522a = i14;
            return this;
        }

        /* renamed from: e */
        public b m70663e(int i14) {
            this.f84524c = i14;
            return this;
        }

        /* renamed from: f */
        public b m70664f(byte[] bArr) {
            this.f84525d = bArr;
            return this;
        }

        /* renamed from: g */
        public b m70665g(int i14) {
            this.f84526e = i14;
            return this;
        }

        public b() {
            this.f84522a = -1;
            this.f84523b = -1;
            this.f84524c = -1;
            this.f84526e = -1;
            this.f84527f = -1;
        }

        public b(C24013j c24013j) {
            this.f84522a = c24013j.f84515a;
            this.f84523b = c24013j.f84516b;
            this.f84524c = c24013j.f84517c;
            this.f84525d = c24013j.f84518d;
            this.f84526e = c24013j.f84519e;
            this.f84527f = c24013j.f84520f;
        }
    }

    /* renamed from: b */
    public static String m70646b(int i14) {
        if (i14 == -1) {
            return "NA";
        }
        return i14 + "bit Chroma";
    }

    /* renamed from: c */
    public static String m70647c(int i14) {
        return i14 != -1 ? i14 != 1 ? i14 != 2 ? "Undefined color range" : "Limited range" : "Full range" : "Unset color range";
    }

    /* renamed from: d */
    public static String m70648d(int i14) {
        return i14 != -1 ? i14 != 6 ? i14 != 1 ? i14 != 2 ? "Undefined color space" : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    /* renamed from: e */
    public static String m70649e(int i14) {
        return i14 != -1 ? i14 != 10 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 6 ? i14 != 7 ? "Undefined color transfer" : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    /* renamed from: h */
    public static boolean m70650h(C24013j c24013j) {
        if (c24013j == null) {
            return false;
        }
        int i14 = c24013j.f84517c;
        return i14 == 7 || i14 == 6;
    }

    /* renamed from: j */
    public static int m70651j(int i14) {
        if (i14 == 1) {
            return 1;
        }
        if (i14 != 9) {
            return (i14 == 4 || i14 == 5 || i14 == 6 || i14 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* renamed from: k */
    public static int m70652k(int i14) {
        if (i14 == 1) {
            return 3;
        }
        if (i14 == 4) {
            return 10;
        }
        if (i14 == 13) {
            return 2;
        }
        if (i14 == 16) {
            return 6;
        }
        if (i14 != 18) {
            return (i14 == 6 || i14 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* renamed from: l */
    public static String m70653l(int i14) {
        if (i14 == -1) {
            return "NA";
        }
        return i14 + "bit Luma";
    }

    /* renamed from: a */
    public b m70654a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24013j.class == obj.getClass()) {
            C24013j c24013j = (C24013j) obj;
            if (this.f84515a == c24013j.f84515a && this.f84516b == c24013j.f84516b && this.f84517c == c24013j.f84517c && Arrays.equals(this.f84518d, c24013j.f84518d) && this.f84519e == c24013j.f84519e && this.f84520f == c24013j.f84520f) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m70655f() {
        return (this.f84519e == -1 || this.f84520f == -1) ? false : true;
    }

    /* renamed from: g */
    public boolean m70656g() {
        return (this.f84515a == -1 || this.f84516b == -1 || this.f84517c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f84521g == 0) {
            this.f84521g = ((((((((((527 + this.f84515a) * 31) + this.f84516b) * 31) + this.f84517c) * 31) + Arrays.hashCode(this.f84518d)) * 31) + this.f84519e) * 31) + this.f84520f;
        }
        return this.f84521g;
    }

    /* renamed from: i */
    public boolean m70657i() {
        return m70655f() || m70656g();
    }

    /* renamed from: m */
    public String m70658m() {
        String str;
        String strM19196G = m70656g() ? C4197k0.m19196G("%s/%s/%s", m70648d(this.f84515a), m70647c(this.f84516b), m70649e(this.f84517c)) : "NA/NA/NA";
        if (m70655f()) {
            str = this.f84519e + AgentHeaderCreator.AGENT_DIVIDER + this.f84520f;
        } else {
            str = "NA/NA";
        }
        return strM19196G + AgentHeaderCreator.AGENT_DIVIDER + str;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("ColorInfo(");
        sb4.append(m70648d(this.f84515a));
        sb4.append(", ");
        sb4.append(m70647c(this.f84516b));
        sb4.append(", ");
        sb4.append(m70649e(this.f84517c));
        sb4.append(", ");
        sb4.append(this.f84518d != null);
        sb4.append(", ");
        sb4.append(m70653l(this.f84519e));
        sb4.append(", ");
        sb4.append(m70646b(this.f84520f));
        sb4.append(")");
        return sb4.toString();
    }

    public C24013j(int i14, int i15, int i16, byte[] bArr, int i17, int i18) {
        this.f84515a = i14;
        this.f84516b = i15;
        this.f84517c = i16;
        this.f84518d = bArr;
        this.f84519e = i17;
        this.f84520f = i18;
    }
}
