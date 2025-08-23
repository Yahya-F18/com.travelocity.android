package cr3;

import fr3.C27928g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* compiled from: Headers.java */
/* renamed from: cr3.p */
/* loaded from: classes11.dex */
public final class C20573p {

    /* renamed from: a */
    public final String[] f70817a;

    /* compiled from: Headers.java */
    /* renamed from: cr3.p$b */
    public static final class b {

        /* renamed from: a */
        public final List<String> f70818a = new ArrayList(20);

        /* renamed from: b */
        public b m60168b(String str, String str2) {
            m60172f(str, str2);
            return m60170d(str, str2);
        }

        /* renamed from: c */
        public b m60169c(String str) {
            int iIndexOf = str.indexOf(":", 1);
            return iIndexOf != -1 ? m60170d(str.substring(0, iIndexOf), str.substring(iIndexOf + 1)) : str.startsWith(":") ? m60170d("", str.substring(1)) : m60170d("", str);
        }

        /* renamed from: d */
        public b m60170d(String str, String str2) {
            this.f70818a.add(str);
            this.f70818a.add(str2.trim());
            return this;
        }

        /* renamed from: e */
        public C20573p m60171e() {
            return new C20573p(this);
        }

        /* renamed from: f */
        public final void m60172f(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i14 = 0; i14 < length; i14++) {
                char cCharAt = str.charAt(i14);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i14), str));
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            int length2 = str2.length();
            for (int i15 = 0; i15 < length2; i15++) {
                char cCharAt2 = str2.charAt(i15);
                if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i15), str2));
                }
            }
        }

        /* renamed from: g */
        public b m60173g(String str) {
            int i14 = 0;
            while (i14 < this.f70818a.size()) {
                if (str.equalsIgnoreCase(this.f70818a.get(i14))) {
                    this.f70818a.remove(i14);
                    this.f70818a.remove(i14);
                    i14 -= 2;
                }
                i14 += 2;
            }
            return this;
        }

        /* renamed from: h */
        public b m60174h(String str, String str2) {
            m60172f(str, str2);
            m60173g(str);
            m60170d(str, str2);
            return this;
        }
    }

    /* renamed from: b */
    public static String m60159b(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public String m60160a(String str) {
        return m60159b(this.f70817a, str);
    }

    /* renamed from: c */
    public Date m60161c(String str) {
        String strM60160a = m60160a(str);
        if (strM60160a != null) {
            return C27928g.m83166b(strM60160a);
        }
        return null;
    }

    /* renamed from: d */
    public String m60162d(int i14) {
        int i15 = i14 * 2;
        if (i15 < 0) {
            return null;
        }
        String[] strArr = this.f70817a;
        if (i15 >= strArr.length) {
            return null;
        }
        return strArr[i15];
    }

    /* renamed from: e */
    public b m60163e() {
        b bVar = new b();
        Collections.addAll(bVar.f70818a, this.f70817a);
        return bVar;
    }

    /* renamed from: f */
    public int m60164f() {
        return this.f70817a.length / 2;
    }

    /* renamed from: g */
    public String m60165g(int i14) {
        int i15 = (i14 * 2) + 1;
        if (i15 < 0) {
            return null;
        }
        String[] strArr = this.f70817a;
        if (i15 >= strArr.length) {
            return null;
        }
        return strArr[i15];
    }

    /* renamed from: h */
    public List<String> m60166h(String str) {
        int iM60164f = m60164f();
        ArrayList arrayList = null;
        for (int i14 = 0; i14 < iM60164f; i14++) {
            if (str.equalsIgnoreCase(m60162d(i14))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m60165g(i14));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        int iM60164f = m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            sb4.append(m60162d(i14));
            sb4.append(": ");
            sb4.append(m60165g(i14));
            sb4.append("\n");
        }
        return sb4.toString();
    }

    public C20573p(b bVar) {
        this.f70817a = (String[]) bVar.f70818a.toArray(new String[bVar.f70818a.size()]);
    }
}
