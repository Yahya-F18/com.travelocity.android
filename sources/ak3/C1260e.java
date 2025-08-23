package ak3;

import aj3.InterfaceC1160r;
import ij3.AbstractC34821j;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* compiled from: BeanUtil.java */
/* renamed from: ak3.e */
/* loaded from: classes10.dex */
public class C1260e {
    /* renamed from: a */
    public static String m3850a(AbstractC34821j abstractC34821j) {
        String str;
        String str2;
        String name = abstractC34821j.m104054r().getName();
        if (m3852c(name)) {
            if (name.indexOf(46, 10) >= 0) {
                return null;
            }
            str = "Java 8 date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-jsr310";
        } else {
            if (!m3853d(name)) {
                return null;
            }
            str = "Joda date/time";
            str2 = "com.fasterxml.jackson.datatype:jackson-datatype-joda";
        }
        return String.format("%s type %s not supported by default: add Module \"%s\" to enable handling", str, C1263h.m3860G(abstractC34821j), str2);
    }

    /* renamed from: b */
    public static Object m3851b(AbstractC34821j abstractC34821j) {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        Class<?> clsM3883b0 = C1263h.m3883b0(clsM104054r);
        if (clsM3883b0 != null) {
            return C1263h.m3904m(clsM3883b0);
        }
        if (abstractC34821j.mo104022E() || abstractC34821j.mo49469b()) {
            return InterfaceC1160r.a.NON_EMPTY;
        }
        if (clsM104054r == String.class) {
            return "";
        }
        if (abstractC34821j.m104032O(Date.class)) {
            return new Date(0L);
        }
        if (!abstractC34821j.m104032O(Calendar.class)) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(0L);
        return gregorianCalendar;
    }

    /* renamed from: c */
    public static boolean m3852c(String str) {
        return str.startsWith("java.time.");
    }

    /* renamed from: d */
    public static boolean m3853d(String str) {
        return str.startsWith("org.joda.time.");
    }
}
