package gj0;

import ej0.C24934e;
import ej0.EnumC24936g;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kj0.C40553b;
import kj0.InterfaceC40552a;

/* compiled from: ConfigProvider.java */
/* renamed from: gj0.b */
/* loaded from: classes17.dex */
public final class C30190b {

    /* renamed from: c */
    public static final InterfaceC40552a f112826c = C40553b.m121811a(C30190b.class);

    /* renamed from: a */
    public final boolean f112827a;

    /* renamed from: b */
    public final b[] f112828b;

    /* compiled from: ConfigProvider.java */
    /* renamed from: gj0.b$a */
    public static final class a {

        /* renamed from: a */
        public static final C30190b f112829a = C30190b.m90090b();
    }

    /* compiled from: ConfigProvider.java */
    /* renamed from: gj0.b$b */
    public static abstract class b {
        /* renamed from: a */
        public abstract String mo90115a(String str);

        /* renamed from: b */
        public final String m90116b(String str, String... strArr) {
            String strMo90115a = mo90115a(str);
            if (strMo90115a != null) {
                return strMo90115a;
            }
            for (String str2 : strArr) {
                String strMo90115a2 = mo90115a(str2);
                if (strMo90115a2 != null) {
                    return strMo90115a2;
                }
            }
            return null;
        }

        /* renamed from: c */
        public abstract EnumC24936g mo90117c();
    }

    public C30190b(b... bVarArr) {
        this(true, bVarArr);
    }

    /* renamed from: b */
    public static C30190b m90090b() {
        return new C30190b(new b[0]);
    }

    /* renamed from: j */
    public static C30190b m90091j() {
        return a.f112829a;
    }

    /* renamed from: a */
    public final void m90092a(String str, Map<String, String> map, EnumC24936g enumC24936g) {
        if (!this.f112827a || map.isEmpty()) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb4.length() > 0) {
                sb4.append(',');
            }
            sb4.append(entry.getKey());
            sb4.append(':');
            sb4.append(entry.getValue());
        }
        C24934e.m74052a().m74053b(str, sb4.toString(), enumC24936g);
    }

    /* renamed from: c */
    public final <T> T m90093c(String str, T t14, Class<T> cls, String... strArr) {
        String strM90116b;
        T t15;
        for (b bVar : this.f112828b) {
            try {
                strM90116b = bVar.m90116b(str, strArr);
                t15 = (T) C30189a.m90089l(strM90116b, cls);
            } catch (NumberFormatException unused) {
            }
            if (t15 != null) {
                if (this.f112827a) {
                    C24934e.m74052a().m74053b(str, strM90116b, bVar.mo90117c());
                }
                return t15;
            }
            continue;
        }
        if (this.f112827a && t14 != null) {
            C24934e.m74052a().m74053b(str, t14, EnumC24936g.DEFAULT);
        }
        return t14;
    }

    /* renamed from: d */
    public Boolean m90094d(String str) {
        return (Boolean) m90093c(str, null, Boolean.class, new String[0]);
    }

    /* renamed from: e */
    public boolean m90095e(String str, boolean z14, String... strArr) {
        return ((Boolean) m90093c(str, Boolean.valueOf(z14), Boolean.class, strArr)).booleanValue();
    }

    /* renamed from: f */
    public String m90096f() {
        String strM90118d;
        for (b bVar : this.f112828b) {
            if ((bVar instanceof C30191c) && (strM90118d = ((C30191c) bVar).m90118d()) != null) {
                return strM90118d;
            }
        }
        return "no config file present";
    }

    /* renamed from: g */
    public Double m90097g(String str) {
        return (Double) m90093c(str, null, Double.class, new String[0]);
    }

    /* renamed from: h */
    public <T extends Enum<T>> T m90098h(String str, Class<T> cls, T t14) {
        String strM90110u = m90110u(str);
        if (strM90110u != null) {
            try {
                return (T) Enum.valueOf(cls, strM90110u);
            } catch (Exception unused) {
                f112826c.mo121810f("failed to parse {} for {}, defaulting to {}", strM90110u, str, t14);
            }
        }
        if (this.f112827a) {
            C24934e.m74052a().m74053b(str, String.valueOf(t14), EnumC24936g.DEFAULT);
        }
        return t14;
    }

    /* renamed from: i */
    public float m90099i(String str, float f14) {
        return ((Float) m90093c(str, Float.valueOf(f14), Float.class, new String[0])).floatValue();
    }

    /* renamed from: k */
    public int m90100k(String str, int i14, String... strArr) {
        return ((Integer) m90093c(str, Integer.valueOf(i14), Integer.class, strArr)).intValue();
    }

    /* renamed from: l */
    public Integer m90101l(String str) {
        return (Integer) m90093c(str, null, Integer.class, new String[0]);
    }

    /* renamed from: m */
    public BitSet m90102m(String str, BitSet bitSet) {
        String strM90110u = m90110u(str);
        if (strM90110u != null) {
            try {
                return C30189a.m90080c(strM90110u, str);
            } catch (NumberFormatException e14) {
                f112826c.mo121807c("Invalid configuration for {}", str, e14);
            }
        }
        if (this.f112827a) {
            C24934e.m74052a().m74053b(str, C30189a.m90087j(bitSet), EnumC24936g.DEFAULT);
        }
        return bitSet;
    }

    /* renamed from: n */
    public List<String> m90103n(String str) {
        return C30189a.m90081d(m90110u(str));
    }

    /* renamed from: o */
    public List<String> m90104o(String str, List<String> list) {
        if (m90110u(str) != null) {
            return C30189a.m90081d(m90110u(str));
        }
        if (this.f112827a && list != null) {
            C24934e.m74052a().m74053b(str, String.join(",", list), EnumC24936g.DEFAULT);
        }
        return list;
    }

    /* renamed from: p */
    public long m90105p(String str, long j14, String... strArr) {
        return ((Long) m90093c(str, Long.valueOf(j14), Long.class, strArr)).longValue();
    }

    /* renamed from: q */
    public Map<String, String> m90106q(String str) {
        HashMap map = new HashMap();
        EnumC24936g enumC24936gMo90117c = EnumC24936g.DEFAULT;
        for (int length = this.f112828b.length - 1; length >= 0; length--) {
            Map<String, String> mapM90083f = C30189a.m90083f(this.f112828b[length].mo90115a(str), str);
            if (!mapM90083f.isEmpty()) {
                enumC24936gMo90117c = this.f112828b[length].mo90117c();
            }
            map.putAll(mapM90083f);
        }
        m90092a(str, map, enumC24936gMo90117c);
        return map;
    }

    /* renamed from: r */
    public Map<String, String> m90107r(String str, boolean z14, String... strArr) {
        HashMap map = new HashMap();
        EnumC24936g enumC24936gMo90117c = EnumC24936g.DEFAULT;
        for (String str2 : strArr) {
            for (int length = this.f112828b.length - 1; length >= 0; length--) {
                Map<String, String> mapM90085h = C30189a.m90085h(this.f112828b[length].mo90115a(str2), str2, str, z14);
                if (!mapM90085h.isEmpty()) {
                    enumC24936gMo90117c = this.f112828b[length].mo90117c();
                }
                map.putAll(mapM90085h);
            }
            m90092a(str2, map, enumC24936gMo90117c);
        }
        return map;
    }

    /* renamed from: s */
    public Map<String, String> m90108s(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EnumC24936g enumC24936gMo90117c = EnumC24936g.DEFAULT;
        for (int length = this.f112828b.length - 1; length >= 0; length--) {
            Map<String, String> mapM90086i = C30189a.m90086i(this.f112828b[length].mo90115a(str), str);
            if (!mapM90086i.isEmpty()) {
                enumC24936gMo90117c = this.f112828b[length].mo90117c();
            }
            linkedHashMap.putAll(mapM90086i);
        }
        m90092a(str, linkedHashMap, enumC24936gMo90117c);
        return linkedHashMap;
    }

    /* renamed from: t */
    public List<String> m90109t(String str) {
        return C30189a.m90082e(m90110u(str), " ");
    }

    /* renamed from: u */
    public String m90110u(String str) {
        return m90111v(str, null, new String[0]);
    }

    /* renamed from: v */
    public String m90111v(String str, String str2, String... strArr) {
        for (b bVar : this.f112828b) {
            String strM90116b = bVar.m90116b(str, strArr);
            if (strM90116b != null) {
                if (this.f112827a) {
                    C24934e.m74052a().m74053b(str, strM90116b, bVar.mo90117c());
                }
                return strM90116b;
            }
        }
        if (this.f112827a && str2 != null) {
            C24934e.m74052a().m74053b(str, str2, EnumC24936g.DEFAULT);
        }
        return str2;
    }

    /* renamed from: w */
    public boolean m90112w(Iterable<String> iterable, String str, String str2, boolean z14) {
        String str3;
        Iterator<String> it = iterable.iterator();
        boolean z15 = z14;
        while (it.hasNext()) {
            String str4 = str + it.next() + str2;
            if (str4.startsWith("trace.")) {
                str3 = str4;
            } else {
                str3 = "trace." + str4;
            }
            boolean zM90095e = m90095e(str3, z14, str4);
            z15 = z14 ? z15 & zM90095e : z15 | zM90095e;
        }
        return z15;
    }

    /* renamed from: x */
    public boolean m90113x(String str) {
        String strM90110u = m90110u(str);
        return (strM90110u == null || strM90110u.isEmpty()) ? false : true;
    }

    public C30190b(boolean z14, b... bVarArr) {
        this.f112827a = z14;
        this.f112828b = bVarArr;
    }
}
