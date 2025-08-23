package ak3;

import ij3.AbstractC34813b;
import ij3.C34817f;
import ij3.EnumC34827p;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import pj3.AbstractC60351j;

/* compiled from: EnumResolver.java */
/* renamed from: ak3.k */
/* loaded from: classes10.dex */
public class C1266k implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Class<Enum<?>> f6427d;

    /* renamed from: e */
    public final Enum<?>[] f6428e;

    /* renamed from: f */
    public final HashMap<String, Enum<?>> f6429f;

    /* renamed from: g */
    public final Enum<?> f6430g;

    /* renamed from: h */
    public final boolean f6431h;

    /* renamed from: i */
    public final boolean f6432i;

    public C1266k(Class<Enum<?>> cls, Enum<?>[] enumArr, HashMap<String, Enum<?>> map, Enum<?> r44, boolean z14, boolean z15) {
        this.f6427d = cls;
        this.f6428e = enumArr;
        this.f6429f = map;
        this.f6430g = r44;
        this.f6431h = z14;
        this.f6432i = z15;
    }

    /* renamed from: a */
    public static C1266k m3938a(Class<?> cls, AbstractC34813b abstractC34813b, boolean z14) {
        Class<Enum<?>> clsM3941d = m3941d(cls);
        Enum<?>[] enumArrM3942e = m3942e(cls);
        String[] strArrMo103840p = abstractC34813b.mo103840p(clsM3941d, enumArrM3942e, new String[enumArrM3942e.length]);
        String[][] strArr = new String[strArrMo103840p.length][];
        abstractC34813b.mo103838o(clsM3941d, enumArrM3942e, strArr);
        HashMap map = new HashMap();
        int length = enumArrM3942e.length;
        for (int i14 = 0; i14 < length; i14++) {
            Enum<?> r74 = enumArrM3942e[i14];
            String strName = strArrMo103840p[i14];
            if (strName == null) {
                strName = r74.name();
            }
            map.put(strName, r74);
            String[] strArr2 = strArr[i14];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!map.containsKey(str)) {
                        map.put(str, r74);
                    }
                }
            }
        }
        return new C1266k(clsM3941d, enumArrM3942e, map, m3943f(abstractC34813b, clsM3941d), z14, false);
    }

    /* renamed from: b */
    public static C1266k m3939b(Class<?> cls, AbstractC60351j abstractC60351j, AbstractC34813b abstractC34813b, boolean z14) {
        Class<Enum<?>> clsM3941d = m3941d(cls);
        Enum<?>[] enumArrM3942e = m3942e(cls);
        HashMap map = new HashMap();
        int length = enumArrM3942e.length;
        while (true) {
            length--;
            if (length < 0) {
                return new C1266k(clsM3941d, enumArrM3942e, map, m3943f(abstractC34813b, clsM3941d), z14, m3944h(abstractC60351j.mo188296e()));
            }
            Enum<?> r44 = enumArrM3942e[length];
            try {
                Object objMo188379o = abstractC60351j.mo188379o(r44);
                if (objMo188379o != null) {
                    map.put(objMo188379o.toString(), r44);
                }
            } catch (Exception e14) {
                throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + r44 + ": " + e14.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static C1266k m3940c(Class<?> cls, AbstractC34813b abstractC34813b, boolean z14) {
        Class<Enum<?>> clsM3941d = m3941d(cls);
        Enum<?>[] enumArrM3942e = m3942e(cls);
        HashMap map = new HashMap();
        String[][] strArr = new String[enumArrM3942e.length][];
        if (abstractC34813b != null) {
            abstractC34813b.mo103838o(clsM3941d, enumArrM3942e, strArr);
        }
        int length = enumArrM3942e.length;
        while (true) {
            length--;
            if (length < 0) {
                return new C1266k(clsM3941d, enumArrM3942e, map, m3943f(abstractC34813b, clsM3941d), z14, false);
            }
            Enum<?> r44 = enumArrM3942e[length];
            map.put(r44.toString(), r44);
            String[] strArr2 = strArr[length];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!map.containsKey(str)) {
                        map.put(str, r44);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public static Enum<?>[] m3942e(Class<?> cls) {
        Enum<?>[] enumConstants = m3941d(cls).getEnumConstants();
        if (enumConstants != null) {
            return enumConstants;
        }
        throw new IllegalArgumentException("No enum constants for class " + cls.getName());
    }

    /* renamed from: f */
    public static Enum<?> m3943f(AbstractC34813b abstractC34813b, Class<?> cls) {
        if (abstractC34813b != null) {
            return abstractC34813b.mo103829j(m3941d(cls));
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m3944h(Class<?> cls) {
        if (cls.isPrimitive()) {
            cls = C1263h.m3909o0(cls);
        }
        return cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class;
    }

    /* renamed from: i */
    public static C1266k m3945i(C34817f c34817f, Class<?> cls) {
        return m3938a(cls, c34817f.m121997g(), c34817f.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_ENUMS));
    }

    /* renamed from: l */
    public static C1266k m3946l(C34817f c34817f, Class<?> cls, AbstractC60351j abstractC60351j) {
        return m3939b(cls, abstractC60351j, c34817f.m121997g(), c34817f.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_ENUMS));
    }

    /* renamed from: m */
    public static C1266k m3947m(C34817f c34817f, Class<?> cls) {
        return m3940c(cls, c34817f.m121997g(), c34817f.m121989F(EnumC34827p.ACCEPT_CASE_INSENSITIVE_ENUMS));
    }

    /* renamed from: g */
    public Enum<?> m3948g(String str) {
        for (Map.Entry<String, Enum<?>> entry : this.f6429f.entrySet()) {
            if (str.equalsIgnoreCase(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    /* renamed from: j */
    public C1264i m3949j() {
        return C1264i.m3930b(this.f6429f);
    }

    /* renamed from: n */
    public Enum<?> m3950n(String str) {
        Enum<?> r04 = this.f6429f.get(str);
        return (r04 == null && this.f6431h) ? m3948g(str) : r04;
    }

    /* renamed from: o */
    public Enum<?> m3951o() {
        return this.f6430g;
    }

    /* renamed from: p */
    public Class<Enum<?>> m3952p() {
        return this.f6427d;
    }

    /* renamed from: q */
    public Collection<String> m3953q() {
        return this.f6429f.keySet();
    }

    /* renamed from: r */
    public Enum<?>[] m3954r() {
        return this.f6428e;
    }

    /* renamed from: s */
    public boolean m3955s() {
        return this.f6432i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static Class<Enum<?>> m3941d(Class<?> cls) {
        return cls;
    }
}
