package pj3;

import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.EnumC34827p;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import jj3.InterfaceC37009e;
import kj3.AbstractC40607m;
import pj3.AbstractC60333a;
import qj3.C62506a;

/* compiled from: DefaultAccessorNamingStrategy.java */
/* renamed from: pj3.x */
/* loaded from: classes10.dex */
public class C60366x extends AbstractC60333a {

    /* renamed from: a */
    public final AbstractC40607m<?> f240074a;

    /* renamed from: b */
    public final C60339d f240075b;

    /* renamed from: c */
    public final boolean f240076c;

    /* renamed from: d */
    public final String f240077d;

    /* renamed from: e */
    public final String f240078e;

    /* renamed from: f */
    public final String f240079f;

    /* compiled from: DefaultAccessorNamingStrategy.java */
    /* renamed from: pj3.x$a */
    public interface a {
    }

    /* compiled from: DefaultAccessorNamingStrategy.java */
    /* renamed from: pj3.x$b */
    public static class b extends AbstractC60333a.a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final String f240080d;

        /* renamed from: e */
        public final String f240081e;

        /* renamed from: f */
        public final String f240082f;

        /* renamed from: g */
        public final String f240083g;

        public b() {
            this("set", "with", "get", "is", null);
        }

        @Override // pj3.AbstractC60333a.a
        /* renamed from: a */
        public AbstractC60333a mo188283a(AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC34814c abstractC34814c) {
            AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121988E() ? abstractC40607m.m121997g() : null;
            InterfaceC37009e.a aVarMo103790F = abstractC34813bM121997g != null ? abstractC34813bM121997g.mo103790F(c60339d) : null;
            return new C60366x(abstractC40607m, c60339d, aVarMo103790F == null ? this.f240081e : aVarMo103790F.f142002b, this.f240082f, this.f240083g, null);
        }

        @Override // pj3.AbstractC60333a.a
        /* renamed from: b */
        public AbstractC60333a mo188284b(AbstractC40607m<?> abstractC40607m, C60339d c60339d) {
            return new C60366x(abstractC40607m, c60339d, this.f240080d, this.f240082f, this.f240083g, null);
        }

        @Override // pj3.AbstractC60333a.a
        /* renamed from: c */
        public AbstractC60333a mo188285c(AbstractC40607m<?> abstractC40607m, C60339d c60339d) {
            return new c(abstractC40607m, c60339d);
        }

        public b(String str, String str2, String str3, String str4, a aVar) {
            this.f240080d = str;
            this.f240081e = str2;
            this.f240082f = str3;
            this.f240083g = str4;
        }
    }

    /* compiled from: DefaultAccessorNamingStrategy.java */
    /* renamed from: pj3.x$c */
    public static class c extends C60366x {

        /* renamed from: g */
        public final Set<String> f240084g;

        public c(AbstractC40607m<?> abstractC40607m, C60339d c60339d) {
            super(abstractC40607m, c60339d, null, "get", "is", null);
            this.f240084g = new HashSet();
            String[] strArrM194670b = C62506a.m194670b(c60339d.mo188296e());
            for (String str : strArrM194670b) {
                this.f240084g.add(str);
            }
        }

        @Override // pj3.C60366x, pj3.AbstractC60333a
        /* renamed from: c */
        public String mo188281c(C60353k c60353k, String str) {
            return this.f240084g.contains(str) ? str : super.mo188281c(c60353k, str);
        }
    }

    public C60366x(AbstractC40607m<?> abstractC40607m, C60339d c60339d, String str, String str2, String str3, a aVar) {
        this.f240074a = abstractC40607m;
        this.f240075b = c60339d;
        this.f240076c = abstractC40607m.m121989F(EnumC34827p.USE_STD_BEAN_NAMING);
        this.f240079f = str;
        this.f240077d = str2;
        this.f240078e = str3;
    }

    @Override // pj3.AbstractC60333a
    /* renamed from: a */
    public String mo188279a(C60353k c60353k, String str) {
        if (this.f240078e == null) {
            return null;
        }
        Class<?> clsMo188296e = c60353k.mo188296e();
        if ((clsMo188296e == Boolean.class || clsMo188296e == Boolean.TYPE) && str.startsWith(this.f240078e)) {
            return this.f240076c ? m188583h(str, 2) : m188582g(str, 2);
        }
        return null;
    }

    @Override // pj3.AbstractC60333a
    /* renamed from: b */
    public String mo188280b(C60353k c60353k, String str) {
        String str2 = this.f240079f;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        return this.f240076c ? m188583h(str, this.f240079f.length()) : m188582g(str, this.f240079f.length());
    }

    @Override // pj3.AbstractC60333a
    /* renamed from: c */
    public String mo188281c(C60353k c60353k, String str) {
        String str2 = this.f240077d;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        if ("getCallbacks".equals(str)) {
            if (m188580e(c60353k)) {
                return null;
            }
        } else if ("getMetaClass".equals(str) && m188581f(c60353k)) {
            return null;
        }
        return this.f240076c ? m188583h(str, this.f240077d.length()) : m188582g(str, this.f240077d.length());
    }

    /* renamed from: e */
    public boolean m188580e(C60353k c60353k) {
        Class<?> clsMo188296e = c60353k.mo188296e();
        if (clsMo188296e.isArray()) {
            String name = clsMo188296e.getComponentType().getName();
            if (name.contains(".cglib")) {
                return name.startsWith("net.sf.cglib") || name.startsWith("org.hibernate.repackage.cglib") || name.startsWith("org.springframework.cglib");
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m188581f(C60353k c60353k) {
        return c60353k.mo188296e().getName().startsWith("groovy.lang");
    }

    /* renamed from: g */
    public String m188582g(String str, int i14) {
        int length = str.length();
        if (length == i14) {
            return null;
        }
        char cCharAt = str.charAt(i14);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i14);
        }
        StringBuilder sb4 = new StringBuilder(length - i14);
        sb4.append(lowerCase);
        while (true) {
            i14++;
            if (i14 >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i14);
            char lowerCase2 = Character.toLowerCase(cCharAt2);
            if (cCharAt2 == lowerCase2) {
                sb4.append((CharSequence) str, i14, length);
                break;
            }
            sb4.append(lowerCase2);
        }
        return sb4.toString();
    }

    /* renamed from: h */
    public String m188583h(String str, int i14) {
        int length = str.length();
        if (length == i14) {
            return null;
        }
        char cCharAt = str.charAt(i14);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i14);
        }
        int i15 = i14 + 1;
        if (i15 < length && Character.isUpperCase(str.charAt(i15))) {
            return str.substring(i14);
        }
        StringBuilder sb4 = new StringBuilder(length - i14);
        sb4.append(lowerCase);
        sb4.append((CharSequence) str, i15, length);
        return sb4.toString();
    }

    @Override // pj3.AbstractC60333a
    /* renamed from: d */
    public String mo188282d(C60347h c60347h, String str) {
        return str;
    }
}
