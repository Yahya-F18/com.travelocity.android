package cr3;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.EOFException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import okhttp3.HttpUrl;
import okio.Buffer;

/* compiled from: HttpUrl.java */
/* renamed from: cr3.q */
/* loaded from: classes11.dex */
public final class C20574q {

    /* renamed from: j */
    public static final char[] f70819j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public final String f70820a;

    /* renamed from: b */
    public final String f70821b;

    /* renamed from: c */
    public final String f70822c;

    /* renamed from: d */
    public final String f70823d;

    /* renamed from: e */
    public final int f70824e;

    /* renamed from: f */
    public final List<String> f70825f;

    /* renamed from: g */
    public final List<String> f70826g;

    /* renamed from: h */
    public final String f70827h;

    /* renamed from: i */
    public final String f70828i;

    /* compiled from: HttpUrl.java */
    /* renamed from: cr3.q$b */
    public static final class b {

        /* renamed from: a */
        public String f70829a;

        /* renamed from: d */
        public String f70832d;

        /* renamed from: f */
        public final List<String> f70834f;

        /* renamed from: g */
        public List<String> f70835g;

        /* renamed from: h */
        public String f70836h;

        /* renamed from: b */
        public String f70830b = "";

        /* renamed from: c */
        public String f70831c = "";

        /* renamed from: e */
        public int f70833e = -1;

        /* compiled from: HttpUrl.java */
        /* renamed from: cr3.q$b$a */
        public enum a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public b() {
            ArrayList arrayList = new ArrayList();
            this.f70834f = arrayList;
            arrayList.add("");
        }

        /* renamed from: A */
        public static int m60210A(String str, int i14, int i15) {
            int i16 = 0;
            while (i14 < i15) {
                char cCharAt = str.charAt(i14);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i16++;
                i14++;
            }
            return i16;
        }

        /* renamed from: d */
        public static String m60211d(String str, int i14, int i15) {
            String strM60189w = C20574q.m60189w(str, i14, i15, false);
            if (!strM60189w.startsWith("[") || !strM60189w.endsWith("]")) {
                return m60215h(strM60189w);
            }
            InetAddress inetAddressM60214g = m60214g(strM60189w, 1, strM60189w.length() - 1);
            if (inetAddressM60214g == null) {
                return null;
            }
            byte[] address = inetAddressM60214g.getAddress();
            if (address.length == 16) {
                return m60216l(address);
            }
            throw new AssertionError();
        }

        /* renamed from: e */
        public static boolean m60212e(String str) {
            for (int i14 = 0; i14 < str.length(); i14++) {
                char cCharAt = str.charAt(i14);
                if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public static boolean m60213f(String str, int i14, int i15, byte[] bArr, int i16) {
            int i17 = i16;
            while (i14 < i15) {
                if (i17 == bArr.length) {
                    return false;
                }
                if (i17 != i16) {
                    if (str.charAt(i14) != '.') {
                        return false;
                    }
                    i14++;
                }
                int i18 = i14;
                int i19 = 0;
                while (i18 < i15) {
                    char cCharAt = str.charAt(i18);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    if ((i19 == 0 && i14 != i18) || (i19 = ((i19 * 10) + cCharAt) - 48) > 255) {
                        return false;
                    }
                    i18++;
                }
                if (i18 - i14 == 0) {
                    return false;
                }
                bArr[i17] = (byte) i19;
                i17++;
                i14 = i18;
            }
            return i17 == i16 + 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
        
            if (r4 == 16) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
        
            if (r5 != (-1)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x007e, code lost:
        
            r12 = r4 - r5;
            java.lang.System.arraycopy(r1, r5, r1, 16 - r12, r12);
            java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
        
            return java.net.InetAddress.getByAddress(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
        
            throw new java.lang.AssertionError();
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.net.InetAddress m60214g(java.lang.String r12, int r13, int r14) {
            /*
                r0 = 16
                byte[] r1 = new byte[r0]
                r2 = 0
                r3 = -1
                r4 = r2
                r5 = r3
                r6 = r5
            L9:
                r7 = 0
                if (r13 >= r14) goto L79
                if (r4 != r0) goto Lf
                return r7
            Lf:
                int r8 = r13 + 2
                r9 = 2
                if (r8 > r14) goto L27
                java.lang.String r10 = "::"
                boolean r10 = r12.regionMatches(r13, r10, r2, r9)
                if (r10 == 0) goto L27
                if (r5 == r3) goto L1f
                return r7
            L1f:
                int r4 = r4 + 2
                r5 = r4
                if (r8 != r14) goto L25
                goto L79
            L25:
                r6 = r8
                goto L4b
            L27:
                if (r4 == 0) goto L34
                java.lang.String r8 = ":"
                r10 = 1
                boolean r8 = r12.regionMatches(r13, r8, r2, r10)
                if (r8 == 0) goto L36
                int r13 = r13 + 1
            L34:
                r6 = r13
                goto L4b
            L36:
                java.lang.String r8 = "."
                boolean r13 = r12.regionMatches(r13, r8, r2, r10)
                if (r13 == 0) goto L4a
                int r13 = r4 + (-2)
                boolean r12 = m60213f(r12, r6, r14, r1, r13)
                if (r12 != 0) goto L47
                return r7
            L47:
                int r4 = r4 + 2
                goto L79
            L4a:
                return r7
            L4b:
                r8 = r2
                r13 = r6
            L4d:
                if (r13 >= r14) goto L60
                char r10 = r12.charAt(r13)
                int r10 = cr3.C20574q.m60183h(r10)
                if (r10 != r3) goto L5a
                goto L60
            L5a:
                int r8 = r8 << 4
                int r8 = r8 + r10
                int r13 = r13 + 1
                goto L4d
            L60:
                int r10 = r13 - r6
                if (r10 == 0) goto L78
                r11 = 4
                if (r10 <= r11) goto L68
                goto L78
            L68:
                int r7 = r4 + 1
                int r10 = r8 >>> 8
                r10 = r10 & 255(0xff, float:3.57E-43)
                byte r10 = (byte) r10
                r1[r4] = r10
                int r4 = r4 + r9
                r8 = r8 & 255(0xff, float:3.57E-43)
                byte r8 = (byte) r8
                r1[r7] = r8
                goto L9
            L78:
                return r7
            L79:
                if (r4 == r0) goto L8a
                if (r5 != r3) goto L7e
                return r7
            L7e:
                int r12 = r4 - r5
                int r13 = 16 - r12
                java.lang.System.arraycopy(r1, r5, r1, r13, r12)
                int r0 = r0 - r4
                int r0 = r0 + r5
                java.util.Arrays.fill(r1, r5, r0, r2)
            L8a:
                java.net.InetAddress r12 = java.net.InetAddress.getByAddress(r1)     // Catch: java.net.UnknownHostException -> L8f
                return r12
            L8f:
                java.lang.AssertionError r12 = new java.lang.AssertionError
                r12.<init>()
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: cr3.C20574q.b.m60214g(java.lang.String, int, int):java.net.InetAddress");
        }

        /* renamed from: h */
        public static String m60215h(String str) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                if (m60212e(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: l */
        public static String m60216l(byte[] bArr) {
            int i14 = -1;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i16 < bArr.length) {
                int i18 = i16;
                while (i18 < 16 && bArr[i18] == 0 && bArr[i18 + 1] == 0) {
                    i18 += 2;
                }
                int i19 = i18 - i16;
                if (i19 > i17) {
                    i14 = i16;
                    i17 = i19;
                }
                i16 = i18 + 2;
            }
            Buffer buffer = new Buffer();
            while (i15 < bArr.length) {
                if (i15 == i14) {
                    buffer.writeByte(58);
                    i15 += i17;
                    if (i15 == 16) {
                        buffer.writeByte(58);
                    }
                } else {
                    if (i15 > 0) {
                        buffer.writeByte(58);
                    }
                    buffer.writeHexadecimalUnsignedLong(((bArr[i15] & 255) << 8) | (bArr[i15 + 1] & 255));
                    i15 += 2;
                }
            }
            return buffer.readUtf8();
        }

        /* renamed from: p */
        public static int m60217p(String str, int i14, int i15) throws NumberFormatException {
            int i16;
            try {
                i16 = Integer.parseInt(C20574q.m60180e(str, i14, i15, "", false, false, true));
            } catch (NumberFormatException unused) {
            }
            if (i16 <= 0 || i16 > 65535) {
                return -1;
            }
            return i16;
        }

        /* renamed from: s */
        public static int m60218s(String str, int i14, int i15) {
            while (i14 < i15) {
                char cCharAt = str.charAt(i14);
                if (cCharAt == ':') {
                    return i14;
                }
                if (cCharAt == '[') {
                    do {
                        i14++;
                        if (i14 < i15) {
                        }
                    } while (str.charAt(i14) != ']');
                }
                i14++;
            }
            return i15;
        }

        /* renamed from: x */
        public static int m60219x(String str, int i14, int i15) {
            if (i15 - i14 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i14);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i14++;
                    if (i14 >= i15) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i14);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i14;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* renamed from: a */
        public b m60220a(String str) throws EOFException {
            if (str == null) {
                throw new IllegalArgumentException("pathSegment == null");
            }
            m60231t(str, 0, str.length(), false, false);
            return this;
        }

        /* renamed from: b */
        public b m60221b(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (this.f70835g == null) {
                this.f70835g = new ArrayList();
            }
            this.f70835g.add(C20574q.m60181f(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, false, true, true));
            this.f70835g.add(str2 != null ? C20574q.m60181f(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, false, true, true) : null);
            return this;
        }

        /* renamed from: c */
        public C20574q m60222c() {
            if (this.f70829a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f70832d != null) {
                return new C20574q(this);
            }
            throw new IllegalStateException("host == null");
        }

        /* renamed from: i */
        public int m60223i() {
            int i14 = this.f70833e;
            return i14 != -1 ? i14 : C20574q.m60184i(this.f70829a);
        }

        /* renamed from: j */
        public b m60224j(String str) {
            this.f70835g = str != null ? C20574q.m60175E(C20574q.m60181f(str, HttpUrl.QUERY_ENCODE_SET, true, true, true)) : null;
            return this;
        }

        /* renamed from: k */
        public b m60225k(String str) {
            if (str == null) {
                throw new IllegalArgumentException("host == null");
            }
            String strM60211d = m60211d(str, 0, str.length());
            if (strM60211d != null) {
                this.f70832d = strM60211d;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* renamed from: m */
        public final boolean m60226m(String str) {
            return str.equals(TypeaheadConstants.DOT_VALUE) || str.equalsIgnoreCase("%2e");
        }

        /* renamed from: n */
        public final boolean m60227n(String str) {
            return str.equals(TypeaheadConstants.TWO_DOT_VALUE) || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        /* renamed from: o */
        public a m60228o(C20574q c20574q, String str) throws NumberFormatException, EOFException {
            int iM60185j;
            int i14;
            String str2 = str;
            int iM60235y = m60235y(str2, 0, str2.length());
            int iM60236z = m60236z(str2, iM60235y, str2.length());
            if (m60219x(str2, iM60235y, iM60236z) != -1) {
                if (str2.regionMatches(true, iM60235y, "https:", 0, 6)) {
                    this.f70829a = CarSearchUrlQueryParams.SCHEME_HTTPS;
                    iM60235y += 6;
                    str2 = str;
                } else {
                    str2 = str;
                    if (!str2.regionMatches(true, iM60235y, "http:", 0, 5)) {
                        return a.UNSUPPORTED_SCHEME;
                    }
                    this.f70829a = "http";
                    iM60235y += 5;
                }
            } else {
                if (c20574q == null) {
                    return a.MISSING_SCHEME;
                }
                this.f70829a = c20574q.f70820a;
            }
            int iM60210A = m60210A(str2, iM60235y, iM60236z);
            if (iM60210A >= 2 || c20574q == null || !c20574q.f70820a.equals(this.f70829a)) {
                int i15 = iM60235y + iM60210A;
                boolean z14 = false;
                boolean z15 = false;
                while (true) {
                    iM60185j = C20574q.m60185j(str2, i15, iM60236z, "@/\\?#");
                    char cCharAt = iM60185j != iM60236z ? str2.charAt(iM60185j) : (char) 65535;
                    if (cCharAt == 65535 || cCharAt == '#' || cCharAt == '/' || cCharAt == '\\' || cCharAt == '?') {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z14) {
                            i14 = iM60185j;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(this.f70831c);
                            sb4.append("%40");
                            str2 = str;
                            sb4.append(C20574q.m60180e(str2, i15, i14, " \"':;<=>@[]^`{}|/\\?#", true, false, true));
                            this.f70831c = sb4.toString();
                        } else {
                            int iM60185j2 = C20574q.m60185j(str2, i15, iM60185j, ":");
                            String strM60180e = C20574q.m60180e(str2, i15, iM60185j2, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                            if (z15) {
                                strM60180e = this.f70830b + "%40" + strM60180e;
                            }
                            this.f70830b = strM60180e;
                            if (iM60185j2 != iM60185j) {
                                i14 = iM60185j;
                                this.f70831c = C20574q.m60180e(str, iM60185j2 + 1, i14, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                                z14 = true;
                            } else {
                                i14 = iM60185j;
                            }
                            str2 = str;
                            z15 = true;
                        }
                        i15 = i14 + 1;
                    }
                }
                iM60235y = iM60185j;
                int iM60218s = m60218s(str2, i15, iM60235y);
                int i16 = iM60218s + 1;
                if (i16 < iM60235y) {
                    this.f70832d = m60211d(str2, i15, iM60218s);
                    int iM60217p = m60217p(str2, i16, iM60235y);
                    this.f70833e = iM60217p;
                    if (iM60217p == -1) {
                        return a.INVALID_PORT;
                    }
                } else {
                    this.f70832d = m60211d(str2, i15, iM60218s);
                    this.f70833e = C20574q.m60184i(this.f70829a);
                }
                if (this.f70832d == null) {
                    return a.INVALID_HOST;
                }
            } else {
                this.f70830b = c20574q.m60205p();
                this.f70831c = c20574q.m60201l();
                this.f70832d = c20574q.f70823d;
                this.f70833e = c20574q.f70824e;
                this.f70834f.clear();
                this.f70834f.addAll(c20574q.m60203n());
                if (iM60235y == iM60236z || str2.charAt(iM60235y) == '#') {
                    m60224j(c20574q.m60204o());
                }
            }
            int iM60185j3 = C20574q.m60185j(str2, iM60235y, iM60236z, "?#");
            m60233v(str2, iM60235y, iM60185j3);
            if (iM60185j3 < iM60236z && str2.charAt(iM60185j3) == '?') {
                int iM60185j4 = C20574q.m60185j(str2, iM60185j3, iM60236z, "#");
                this.f70835g = C20574q.m60175E(C20574q.m60180e(str2, iM60185j3 + 1, iM60185j4, HttpUrl.QUERY_ENCODE_SET, true, true, true));
                iM60185j3 = iM60185j4;
            }
            if (iM60185j3 < iM60236z && str2.charAt(iM60185j3) == '#') {
                this.f70836h = C20574q.m60180e(str2, iM60185j3 + 1, iM60236z, "", true, false, false);
            }
            return a.SUCCESS;
        }

        /* renamed from: q */
        public final void m60229q() {
            if (!this.f70834f.remove(r0.size() - 1).isEmpty() || this.f70834f.isEmpty()) {
                this.f70834f.add("");
            } else {
                this.f70834f.set(r2.size() - 1, "");
            }
        }

        /* renamed from: r */
        public b m60230r(int i14) {
            if (i14 > 0 && i14 <= 65535) {
                this.f70833e = i14;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i14);
        }

        /* renamed from: t */
        public final void m60231t(String str, int i14, int i15, boolean z14, boolean z15) throws EOFException {
            String strM60180e = C20574q.m60180e(str, i14, i15, HttpUrl.PATH_SEGMENT_ENCODE_SET, z15, false, true);
            if (m60226m(strM60180e)) {
                return;
            }
            if (m60227n(strM60180e)) {
                m60229q();
                return;
            }
            if (this.f70834f.get(r9.size() - 1).isEmpty()) {
                this.f70834f.set(r9.size() - 1, strM60180e);
            } else {
                this.f70834f.add(strM60180e);
            }
            if (z14) {
                this.f70834f.add("");
            }
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f70829a);
            sb4.append("://");
            if (!this.f70830b.isEmpty() || !this.f70831c.isEmpty()) {
                sb4.append(this.f70830b);
                if (!this.f70831c.isEmpty()) {
                    sb4.append(':');
                    sb4.append(this.f70831c);
                }
                sb4.append('@');
            }
            if (this.f70832d.indexOf(58) != -1) {
                sb4.append('[');
                sb4.append(this.f70832d);
                sb4.append(']');
            } else {
                sb4.append(this.f70832d);
            }
            int iM60223i = m60223i();
            if (iM60223i != C20574q.m60184i(this.f70829a)) {
                sb4.append(':');
                sb4.append(iM60223i);
            }
            C20574q.m60188v(sb4, this.f70834f);
            if (this.f70835g != null) {
                sb4.append('?');
                C20574q.m60186s(sb4, this.f70835g);
            }
            if (this.f70836h != null) {
                sb4.append('#');
                sb4.append(this.f70836h);
            }
            return sb4.toString();
        }

        /* renamed from: u */
        public b m60232u() {
            int size = this.f70834f.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f70834f.set(i14, C20574q.m60181f(this.f70834f.get(i14), HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, false, true));
            }
            List<String> list = this.f70835g;
            if (list != null) {
                int size2 = list.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    String str = this.f70835g.get(i15);
                    if (str != null) {
                        this.f70835g.set(i15, C20574q.m60181f(str, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true));
                    }
                }
            }
            String str2 = this.f70836h;
            if (str2 != null) {
                this.f70836h = C20574q.m60181f(str2, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, false, false);
            }
            return this;
        }

        /* renamed from: v */
        public final void m60233v(String str, int i14, int i15) throws EOFException {
            if (i14 == i15) {
                return;
            }
            char cCharAt = str.charAt(i14);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f70834f.clear();
                this.f70834f.add("");
                i14++;
            } else {
                List<String> list = this.f70834f;
                list.set(list.size() - 1, "");
            }
            int i16 = i14;
            while (i16 < i15) {
                int iM60185j = C20574q.m60185j(str, i16, i15, "/\\");
                boolean z14 = iM60185j < i15;
                b bVar = this;
                String str2 = str;
                bVar.m60231t(str2, i16, iM60185j, z14, true);
                if (z14) {
                    iM60185j++;
                }
                i16 = iM60185j;
                this = bVar;
                str = str2;
            }
        }

        /* renamed from: w */
        public b m60234w(String str) {
            if (str == null) {
                throw new IllegalArgumentException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.f70829a = "http";
                return this;
            }
            if (str.equalsIgnoreCase(CarSearchUrlQueryParams.SCHEME_HTTPS)) {
                this.f70829a = CarSearchUrlQueryParams.SCHEME_HTTPS;
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + str);
        }

        /* renamed from: y */
        public final int m60235y(String str, int i14, int i15) {
            while (i14 < i15) {
                char cCharAt = str.charAt(i14);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i14;
                }
                i14++;
            }
            return i15;
        }

        /* renamed from: z */
        public final int m60236z(String str, int i14, int i15) {
            for (int i16 = i15 - 1; i16 >= i14; i16--) {
                char cCharAt = str.charAt(i16);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i16 + 1;
                }
            }
            return i14;
        }
    }

    /* renamed from: E */
    public static List<String> m60175E(String str) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        while (i14 <= str.length()) {
            int iIndexOf = str.indexOf(38, i14);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i14);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i14, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i14, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i14 = iIndexOf + 1;
        }
        return arrayList;
    }

    /* renamed from: e */
    public static String m60180e(String str, int i14, int i15, String str2, boolean z14, boolean z15, boolean z16) throws EOFException {
        int iCharCount = i14;
        while (iCharCount < i15) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z16) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && !z14) || (iCodePointAt == 43 && z15)))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i14, iCharCount);
                m60182g(buffer, str, iCharCount, i15, str2, z14, z15, z16);
                return buffer.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i14, i15);
    }

    /* renamed from: f */
    public static String m60181f(String str, String str2, boolean z14, boolean z15, boolean z16) {
        return m60180e(str, 0, str.length(), str2, z14, z15, z16);
    }

    /* renamed from: g */
    public static void m60182g(Buffer buffer, String str, int i14, int i15, String str2, boolean z14, boolean z15, boolean z16) throws EOFException {
        Buffer buffer2 = null;
        while (i14 < i15) {
            int iCodePointAt = str.codePointAt(i14);
            if (!z14 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z15) {
                    buffer.writeUtf8(z14 ? FlightsConstants.PLUS_OPERATOR : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z16) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && !z14))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.writeUtf8CodePoint(iCodePointAt);
                    while (!buffer2.exhausted()) {
                        byte b14 = buffer2.readByte();
                        buffer.writeByte(37);
                        char[] cArr = f70819j;
                        buffer.writeByte((int) cArr[((b14 & 255) >> 4) & 15]);
                        buffer.writeByte((int) cArr[b14 & 15]);
                    }
                } else {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                }
            }
            i14 += Character.charCount(iCodePointAt);
        }
    }

    /* renamed from: h */
    public static int m60183h(char c14) {
        if (c14 >= '0' && c14 <= '9') {
            return c14 - '0';
        }
        if (c14 >= 'a' && c14 <= 'f') {
            return c14 - 'W';
        }
        if (c14 < 'A' || c14 > 'F') {
            return -1;
        }
        return c14 - '7';
    }

    /* renamed from: i */
    public static int m60184i(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals(CarSearchUrlQueryParams.SCHEME_HTTPS)) {
            return Defaults.TLS_PORT;
        }
        return -1;
    }

    /* renamed from: j */
    public static int m60185j(String str, int i14, int i15, String str2) {
        while (i14 < i15) {
            if (str2.indexOf(str.charAt(i14)) != -1) {
                return i14;
            }
            i14++;
        }
        return i15;
    }

    /* renamed from: s */
    public static void m60186s(StringBuilder sb4, List<String> list) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14 += 2) {
            String str = list.get(i14);
            String str2 = list.get(i14 + 1);
            if (i14 > 0) {
                sb4.append('&');
            }
            sb4.append(str);
            if (str2 != null) {
                sb4.append('=');
                sb4.append(str2);
            }
        }
    }

    /* renamed from: u */
    public static C20574q m60187u(String str) {
        b bVar = new b();
        if (bVar.m60228o(null, str) == b.a.SUCCESS) {
            return bVar.m60222c();
        }
        return null;
    }

    /* renamed from: v */
    public static void m60188v(StringBuilder sb4, List<String> list) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            sb4.append('/');
            sb4.append(list.get(i14));
        }
    }

    /* renamed from: w */
    public static String m60189w(String str, int i14, int i15, boolean z14) {
        for (int i16 = i14; i16 < i15; i16++) {
            char cCharAt = str.charAt(i16);
            if (cCharAt == '%' || (cCharAt == '+' && z14)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i14, i16);
                m60191z(buffer, str, i16, i15, z14);
                return buffer.readUtf8();
            }
        }
        return str.substring(i14, i15);
    }

    /* renamed from: x */
    public static String m60190x(String str, boolean z14) {
        return m60189w(str, 0, str.length(), z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m60191z(okio.Buffer r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = m60183h(r2)
            char r3 = r6.charAt(r1)
            int r3 = m60183h(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.writeByte(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.writeByte(r1)
            goto L3c
        L39:
            r5.writeUtf8CodePoint(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cr3.C20574q.m60191z(okio.Buffer, java.lang.String, int, int, boolean):void");
    }

    /* renamed from: A */
    public int m60192A() {
        return this.f70824e;
    }

    /* renamed from: B */
    public String m60193B() {
        if (this.f70826g == null) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        m60186s(sb4, this.f70826g);
        return sb4.toString();
    }

    /* renamed from: C */
    public String m60194C(String str) {
        List<String> list = this.f70826g;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14 += 2) {
            if (str.equals(this.f70826g.get(i14))) {
                return this.f70826g.get(i14 + 1);
            }
        }
        return null;
    }

    /* renamed from: D */
    public Set<String> m60195D() {
        if (this.f70826g == null) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f70826g.size();
        for (int i14 = 0; i14 < size; i14 += 2) {
            linkedHashSet.add(this.f70826g.get(i14));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    /* renamed from: F */
    public C20574q m60196F(String str) {
        b bVar = new b();
        if (bVar.m60228o(this, str) == b.a.SUCCESS) {
            return bVar.m60222c();
        }
        return null;
    }

    /* renamed from: G */
    public String m60197G() {
        return this.f70820a;
    }

    /* renamed from: H */
    public URI m60198H() {
        try {
            return new URI(m60208t().m60232u().toString());
        } catch (URISyntaxException unused) {
            throw new IllegalStateException("not valid as a java.net.URI: " + this.f70828i);
        }
    }

    /* renamed from: I */
    public URL m60199I() {
        try {
            return new URL(this.f70828i);
        } catch (MalformedURLException e14) {
            throw new RuntimeException(e14);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C20574q) && ((C20574q) obj).f70828i.equals(this.f70828i);
    }

    public int hashCode() {
        return this.f70828i.hashCode();
    }

    /* renamed from: k */
    public String m60200k() {
        if (this.f70827h == null) {
            return null;
        }
        return this.f70828i.substring(this.f70828i.indexOf(35) + 1);
    }

    /* renamed from: l */
    public String m60201l() {
        if (this.f70822c.isEmpty()) {
            return "";
        }
        return this.f70828i.substring(this.f70828i.indexOf(58, this.f70820a.length() + 3) + 1, this.f70828i.indexOf(64));
    }

    /* renamed from: m */
    public String m60202m() {
        int iIndexOf = this.f70828i.indexOf(47, this.f70820a.length() + 3);
        String str = this.f70828i;
        return this.f70828i.substring(iIndexOf, m60185j(str, iIndexOf, str.length(), "?#"));
    }

    /* renamed from: n */
    public List<String> m60203n() {
        int iIndexOf = this.f70828i.indexOf(47, this.f70820a.length() + 3);
        String str = this.f70828i;
        int iM60185j = m60185j(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iM60185j) {
            int i14 = iIndexOf + 1;
            int iM60185j2 = m60185j(this.f70828i, i14, iM60185j, AgentHeaderCreator.AGENT_DIVIDER);
            arrayList.add(this.f70828i.substring(i14, iM60185j2));
            iIndexOf = iM60185j2;
        }
        return arrayList;
    }

    /* renamed from: o */
    public String m60204o() {
        if (this.f70826g == null) {
            return null;
        }
        int iIndexOf = this.f70828i.indexOf(63);
        int i14 = iIndexOf + 1;
        String str = this.f70828i;
        return this.f70828i.substring(i14, m60185j(str, iIndexOf + 2, str.length(), "#"));
    }

    /* renamed from: p */
    public String m60205p() {
        if (this.f70821b.isEmpty()) {
            return "";
        }
        int length = this.f70820a.length() + 3;
        String str = this.f70828i;
        return this.f70828i.substring(length, m60185j(str, length, str.length(), ":@"));
    }

    /* renamed from: q */
    public String m60206q() {
        return this.f70823d;
    }

    /* renamed from: r */
    public boolean m60207r() {
        return this.f70820a.equals(CarSearchUrlQueryParams.SCHEME_HTTPS);
    }

    /* renamed from: t */
    public b m60208t() {
        b bVar = new b();
        bVar.f70829a = this.f70820a;
        bVar.f70830b = m60205p();
        bVar.f70831c = m60201l();
        bVar.f70832d = this.f70823d;
        bVar.f70833e = this.f70824e != m60184i(this.f70820a) ? this.f70824e : -1;
        bVar.f70834f.clear();
        bVar.f70834f.addAll(m60203n());
        bVar.m60224j(m60204o());
        bVar.f70836h = m60200k();
        return bVar;
    }

    public String toString() {
        return this.f70828i;
    }

    /* renamed from: y */
    public final List<String> m60209y(List<String> list, boolean z14) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            arrayList.add(next != null ? m60190x(next, z14) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public C20574q(b bVar) {
        this.f70820a = bVar.f70829a;
        this.f70821b = m60190x(bVar.f70830b, false);
        this.f70822c = m60190x(bVar.f70831c, false);
        this.f70823d = bVar.f70832d;
        this.f70824e = bVar.m60223i();
        this.f70825f = m60209y(bVar.f70834f, false);
        List<String> list = bVar.f70835g;
        this.f70826g = list != null ? m60209y(list, true) : null;
        String str = bVar.f70836h;
        this.f70827h = str != null ? m60190x(str, false) : null;
        this.f70828i = bVar.toString();
    }
}
