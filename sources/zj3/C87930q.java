package zj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* compiled from: TypeParser.java */
/* renamed from: zj3.q */
/* loaded from: classes10.dex */
public class C87930q implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C87928o f363945d;

    /* compiled from: TypeParser.java */
    /* renamed from: zj3.q$a */
    public static final class a extends StringTokenizer {

        /* renamed from: a */
        public final String f363946a;

        /* renamed from: b */
        public int f363947b;

        /* renamed from: c */
        public String f363948c;

        public a(String str) {
            super(str, "<,>", true);
            this.f363946a = str;
        }

        /* renamed from: a */
        public String m276629a() {
            return this.f363946a;
        }

        /* renamed from: b */
        public String m276630b() {
            return this.f363946a.substring(this.f363947b);
        }

        /* renamed from: c */
        public void m276631c(String str) {
            this.f363948c = str;
        }

        @Override // java.util.StringTokenizer
        public boolean hasMoreTokens() {
            return this.f363948c != null || super.hasMoreTokens();
        }

        @Override // java.util.StringTokenizer
        public String nextToken() {
            String str = this.f363948c;
            if (str != null) {
                this.f363948c = null;
                return str;
            }
            String strNextToken = super.nextToken();
            this.f363947b += strNextToken.length();
            return strNextToken.trim();
        }
    }

    public C87930q(C87928o c87928o) {
        this.f363945d = c87928o;
    }

    /* renamed from: a */
    public IllegalArgumentException m276624a(a aVar, String str) {
        return new IllegalArgumentException(String.format("Failed to parse type '%s' (remaining: '%s'): %s", aVar.m276629a(), aVar.m276630b(), str));
    }

    /* renamed from: b */
    public Class<?> m276625b(String str, a aVar) {
        try {
            return this.f363945d.m276594L(str);
        } catch (Exception e14) {
            C1263h.m3899j0(e14);
            throw this.m276624a(aVar, "Cannot locate class '" + str + "', problem: " + e14.getMessage());
        }
    }

    /* renamed from: c */
    public AbstractC34821j m276626c(String str) throws IllegalArgumentException {
        a aVar = new a(str.trim());
        AbstractC34821j abstractC34821jM276627d = m276627d(aVar);
        if (aVar.hasMoreTokens()) {
            throw m276624a(aVar, "Unexpected tokens after complete type");
        }
        return abstractC34821jM276627d;
    }

    /* renamed from: d */
    public AbstractC34821j m276627d(a aVar) throws IllegalArgumentException {
        if (!aVar.hasMoreTokens()) {
            throw m276624a(aVar, "Unexpected end-of-string");
        }
        Class<?> clsM276625b = m276625b(aVar.nextToken(), aVar);
        if (aVar.hasMoreTokens()) {
            String strNextToken = aVar.nextToken();
            if ("<".equals(strNextToken)) {
                return this.f363945d.m276607i(null, clsM276625b, C87927n.m276565d(clsM276625b, m276628e(aVar)));
            }
            aVar.m276631c(strNextToken);
        }
        return this.f363945d.m276607i(null, clsM276625b, C87927n.m276570i());
    }

    /* renamed from: e */
    public List<AbstractC34821j> m276628e(a aVar) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        while (aVar.hasMoreTokens()) {
            arrayList.add(m276627d(aVar));
            if (!aVar.hasMoreTokens()) {
                break;
            }
            String strNextToken = aVar.nextToken();
            if (">".equals(strNextToken)) {
                return arrayList;
            }
            if (!",".equals(strNextToken)) {
                throw m276624a(aVar, "Unexpected token '" + strNextToken + "', expected ',' or '>')");
            }
        }
        throw m276624a(aVar, "Unexpected end-of-string");
    }
}
