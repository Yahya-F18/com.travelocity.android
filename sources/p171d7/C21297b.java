package p171d7;

import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4186f;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52594c;

/* compiled from: WebvttCssParser.java */
/* renamed from: d7.b */
/* loaded from: classes12.dex */
public final class C21297b {

    /* renamed from: c */
    public static final Pattern f73415c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d */
    public static final Pattern f73416d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a */
    public final C4212y f73417a = new C4212y();

    /* renamed from: b */
    public final StringBuilder f73418b = new StringBuilder();

    /* renamed from: b */
    public static boolean m62527b(C4212y c4212y) {
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        byte[] bArrM19408e = c4212y.m19408e();
        if (iM19409f + 2 > iM19410g) {
            return false;
        }
        int i14 = iM19409f + 1;
        if (bArrM19408e[iM19409f] != 47) {
            return false;
        }
        int i15 = iM19409f + 2;
        if (bArrM19408e[i14] != 42) {
            return false;
        }
        while (true) {
            int i16 = i15 + 1;
            if (i16 >= iM19410g) {
                c4212y.m19402V(iM19410g - c4212y.m19409f());
                return true;
            }
            if (((char) bArrM19408e[i15]) == '*' && ((char) bArrM19408e[i16]) == '/') {
                i15 += 2;
                iM19410g = i15;
            } else {
                i15 = i16;
            }
        }
    }

    /* renamed from: c */
    public static boolean m62528c(C4212y c4212y) {
        char cM62535k = m62535k(c4212y, c4212y.m19409f());
        if (cM62535k != '\t' && cM62535k != '\n' && cM62535k != '\f' && cM62535k != '\r' && cM62535k != ' ') {
            return false;
        }
        c4212y.m19402V(1);
        return true;
    }

    /* renamed from: e */
    public static void m62529e(String str, C21298c c21298c) {
        Matcher matcher = f73416d.matcher(C52594c.m165221e(str));
        if (!matcher.matches()) {
            C4203p.m19342h("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) C4176a.m19074e(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                c21298c.m62562t(3);
                break;
            case "em":
                c21298c.m62562t(2);
                break;
            case "px":
                c21298c.m62562t(1);
                break;
            default:
                throw new IllegalStateException();
        }
        c21298c.m62561s(Float.parseFloat((String) C4176a.m19074e(matcher.group(1))));
    }

    /* renamed from: f */
    public static String m62530f(C4212y c4212y, StringBuilder sb4) {
        boolean z14 = false;
        sb4.setLength(0);
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        while (iM19409f < iM19410g && !z14) {
            char c14 = (char) c4212y.m19408e()[iM19409f];
            if ((c14 < 'A' || c14 > 'Z') && ((c14 < 'a' || c14 > 'z') && !((c14 >= '0' && c14 <= '9') || c14 == '#' || c14 == '-' || c14 == '.' || c14 == '_'))) {
                z14 = true;
            } else {
                iM19409f++;
                sb4.append(c14);
            }
        }
        c4212y.m19402V(iM19409f - c4212y.m19409f());
        return sb4.toString();
    }

    /* renamed from: g */
    public static String m62531g(C4212y c4212y, StringBuilder sb4) {
        m62538n(c4212y);
        if (c4212y.m19404a() == 0) {
            return null;
        }
        String strM62530f = m62530f(c4212y, sb4);
        if (!"".equals(strM62530f)) {
            return strM62530f;
        }
        return "" + ((char) c4212y.m19388H());
    }

    /* renamed from: h */
    public static String m62532h(C4212y c4212y, StringBuilder sb4) {
        StringBuilder sb5 = new StringBuilder();
        boolean z14 = false;
        while (!z14) {
            int iM19409f = c4212y.m19409f();
            String strM62531g = m62531g(c4212y, sb4);
            if (strM62531g == null) {
                return null;
            }
            if ("}".equals(strM62531g) || ";".equals(strM62531g)) {
                c4212y.m19401U(iM19409f);
                z14 = true;
            } else {
                sb5.append(strM62531g);
            }
        }
        return sb5.toString();
    }

    /* renamed from: i */
    public static String m62533i(C4212y c4212y, StringBuilder sb4) {
        m62538n(c4212y);
        if (c4212y.m19404a() < 5 || !"::cue".equals(c4212y.m19385E(5))) {
            return null;
        }
        int iM19409f = c4212y.m19409f();
        String strM62531g = m62531g(c4212y, sb4);
        if (strM62531g == null) {
            return null;
        }
        if ("{".equals(strM62531g)) {
            c4212y.m19401U(iM19409f);
            return "";
        }
        String strM62536l = "(".equals(strM62531g) ? m62536l(c4212y) : null;
        if (")".equals(m62531g(c4212y, sb4))) {
            return strM62536l;
        }
        return null;
    }

    /* renamed from: j */
    public static void m62534j(C4212y c4212y, C21298c c21298c, StringBuilder sb4) {
        m62538n(c4212y);
        String strM62530f = m62530f(c4212y, sb4);
        if (!"".equals(strM62530f) && ":".equals(m62531g(c4212y, sb4))) {
            m62538n(c4212y);
            String strM62532h = m62532h(c4212y, sb4);
            if (strM62532h == null || "".equals(strM62532h)) {
                return;
            }
            int iM19409f = c4212y.m19409f();
            String strM62531g = m62531g(c4212y, sb4);
            if (!";".equals(strM62531g)) {
                if (!"}".equals(strM62531g)) {
                    return;
                } else {
                    c4212y.m19401U(iM19409f);
                }
            }
            if ("color".equals(strM62530f)) {
                c21298c.m62559q(C4186f.m19142b(strM62532h));
                return;
            }
            if ("background-color".equals(strM62530f)) {
                c21298c.m62556n(C4186f.m19142b(strM62532h));
                return;
            }
            boolean z14 = true;
            if ("ruby-position".equals(strM62530f)) {
                if ("over".equals(strM62532h)) {
                    c21298c.m62564v(1);
                    return;
                } else {
                    if ("under".equals(strM62532h)) {
                        c21298c.m62564v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM62530f)) {
                if (!OTCCPAGeolocationConstants.ALL.equals(strM62532h) && !strM62532h.startsWith("digits")) {
                    z14 = false;
                }
                c21298c.m62558p(z14);
                return;
            }
            if ("text-decoration".equals(strM62530f)) {
                if ("underline".equals(strM62532h)) {
                    c21298c.m62542A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM62530f)) {
                c21298c.m62560r(strM62532h);
                return;
            }
            if ("font-weight".equals(strM62530f)) {
                if ("bold".equals(strM62532h)) {
                    c21298c.m62557o(true);
                }
            } else if ("font-style".equals(strM62530f)) {
                if ("italic".equals(strM62532h)) {
                    c21298c.m62563u(true);
                }
            } else if ("font-size".equals(strM62530f)) {
                m62529e(strM62532h, c21298c);
            }
        }
    }

    /* renamed from: k */
    public static char m62535k(C4212y c4212y, int i14) {
        return (char) c4212y.m19408e()[i14];
    }

    /* renamed from: l */
    public static String m62536l(C4212y c4212y) {
        int iM19409f = c4212y.m19409f();
        int iM19410g = c4212y.m19410g();
        boolean z14 = false;
        while (iM19409f < iM19410g && !z14) {
            int i14 = iM19409f + 1;
            z14 = ((char) c4212y.m19408e()[iM19409f]) == ')';
            iM19409f = i14;
        }
        return c4212y.m19385E((iM19409f - 1) - c4212y.m19409f()).trim();
    }

    /* renamed from: m */
    public static void m62537m(C4212y c4212y) {
        while (!TextUtils.isEmpty(c4212y.m19422s())) {
        }
    }

    /* renamed from: n */
    public static void m62538n(C4212y c4212y) {
        while (true) {
            for (boolean z14 = true; c4212y.m19404a() > 0 && z14; z14 = false) {
                if (m62528c(c4212y) || m62527b(c4212y)) {
                    break;
                }
            }
            return;
        }
    }

    /* renamed from: a */
    public final void m62539a(C21298c c21298c, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f73415c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c21298c.m62568z((String) C4176a.m19074e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM19271l1 = C4197k0.m19271l1(str, "\\.");
        String str2 = strArrM19271l1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            c21298c.m62567y(str2.substring(0, iIndexOf2));
            c21298c.m62566x(str2.substring(iIndexOf2 + 1));
        } else {
            c21298c.m62567y(str2);
        }
        if (strArrM19271l1.length > 1) {
            c21298c.m62565w((String[]) C4197k0.m19231X0(strArrM19271l1, 1, strArrM19271l1.length));
        }
    }

    /* renamed from: d */
    public List<C21298c> m62540d(C4212y c4212y) {
        this.f73418b.setLength(0);
        int iM19409f = c4212y.m19409f();
        m62537m(c4212y);
        this.f73417a.m19399S(c4212y.m19408e(), c4212y.m19409f());
        this.f73417a.m19401U(iM19409f);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM62533i = m62533i(this.f73417a, this.f73418b);
            if (strM62533i == null || !"{".equals(m62531g(this.f73417a, this.f73418b))) {
                break;
            }
            C21298c c21298c = new C21298c();
            m62539a(c21298c, strM62533i);
            String str = null;
            boolean z14 = false;
            while (!z14) {
                int iM19409f2 = this.f73417a.m19409f();
                String strM62531g = m62531g(this.f73417a, this.f73418b);
                boolean z15 = strM62531g == null || "}".equals(strM62531g);
                if (!z15) {
                    this.f73417a.m19401U(iM19409f2);
                    m62534j(this.f73417a, c21298c, this.f73418b);
                }
                str = strM62531g;
                z14 = z15;
            }
            if ("}".equals(str)) {
                arrayList.add(c21298c);
            }
        }
        return arrayList;
    }
}
