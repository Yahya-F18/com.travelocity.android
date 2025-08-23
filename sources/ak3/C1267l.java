package ak3;

import bj3.InterfaceC6662m;
import java.io.Serializable;
import kj3.AbstractC40607m;

/* compiled from: EnumValues.java */
/* renamed from: ak3.l */
/* loaded from: classes10.dex */
public final class C1267l implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Class<Enum<?>> f6433d;

    /* renamed from: e */
    public final Enum<?>[] f6434e;

    /* renamed from: f */
    public final InterfaceC6662m[] f6435f;

    public C1267l(Class<Enum<?>> cls, InterfaceC6662m[] interfaceC6662mArr) {
        this.f6433d = cls;
        this.f6434e = cls.getEnumConstants();
        this.f6435f = interfaceC6662mArr;
    }

    /* renamed from: a */
    public static C1267l m3956a(Class<Enum<?>> cls, InterfaceC6662m[] interfaceC6662mArr) {
        return new C1267l(cls, interfaceC6662mArr);
    }

    /* renamed from: b */
    public static C1267l m3957b(AbstractC40607m<?> abstractC40607m, Class<Enum<?>> cls) {
        Class<? extends Enum<?>> clsM3912r = C1263h.m3912r(cls);
        Enum<?>[] enumArr = (Enum[]) clsM3912r.getEnumConstants();
        if (enumArr == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
        }
        String[] strArrMo103840p = abstractC40607m.m121997g().mo103840p(clsM3912r, enumArr, new String[enumArr.length]);
        InterfaceC6662m[] interfaceC6662mArr = new InterfaceC6662m[enumArr.length];
        int length = enumArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            Enum<?> r54 = enumArr[i14];
            String strName = strArrMo103840p[i14];
            if (strName == null) {
                strName = r54.name();
            }
            interfaceC6662mArr[r54.ordinal()] = abstractC40607m.m121994d(strName);
        }
        return m3956a(cls, interfaceC6662mArr);
    }

    /* renamed from: c */
    public Class<Enum<?>> m3958c() {
        return this.f6433d;
    }

    /* renamed from: d */
    public InterfaceC6662m m3959d(Enum<?> r14) {
        return this.f6435f[r14.ordinal()];
    }
}
