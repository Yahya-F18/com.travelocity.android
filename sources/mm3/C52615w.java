package mm3;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: Strings.java */
/* renamed from: mm3.w */
/* loaded from: classes10.dex */
public final class C52615w {
    /* renamed from: a */
    public static String m165333a(String str) {
        return C52608p.m165275a(str);
    }

    /* renamed from: b */
    public static boolean m165334b(String str) {
        return C52608p.m165279e(str);
    }

    /* renamed from: c */
    public static String m165335c(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        int i14 = 0;
        if (objArr == null) {
            objArr = new Object[]{"(Object[])null"};
        } else {
            for (int i15 = 0; i15 < objArr.length; i15++) {
                objArr[i15] = m165336d(objArr[i15]);
            }
        }
        StringBuilder sb4 = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i16 = 0;
        while (i14 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i16)) != -1) {
            sb4.append((CharSequence) strValueOf, i16, iIndexOf);
            sb4.append(objArr[i14]);
            i16 = iIndexOf + 2;
            i14++;
        }
        sb4.append((CharSequence) strValueOf, i16, strValueOf.length());
        if (i14 < objArr.length) {
            sb4.append(" [");
            sb4.append(objArr[i14]);
            for (int i17 = i14 + 1; i17 < objArr.length; i17++) {
                sb4.append(", ");
                sb4.append(objArr[i17]);
            }
            sb4.append(']');
        }
        return sb4.toString();
    }

    /* renamed from: d */
    public static String m165336d(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e14) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str, (Throwable) e14);
            return "<" + str + " threw " + e14.getClass().getName() + ">";
        }
    }

    /* renamed from: e */
    public static String m165337e(String str) {
        return C52608p.m165278d(str);
    }
}
