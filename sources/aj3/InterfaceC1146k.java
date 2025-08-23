package aj3;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: JsonFormat.java */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: aj3.k */
/* loaded from: classes3.dex */
public @interface InterfaceC1146k {

    /* compiled from: JsonFormat.java */
    /* renamed from: aj3.k$a */
    public enum a {
        ACCEPT_SINGLE_VALUE_AS_ARRAY,
        ACCEPT_CASE_INSENSITIVE_PROPERTIES,
        ACCEPT_CASE_INSENSITIVE_VALUES,
        WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS,
        WRITE_DATES_WITH_ZONE_ID,
        WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED,
        WRITE_SORTED_MAP_ENTRIES,
        ADJUST_DATES_TO_CONTEXT_TIME_ZONE
    }

    /* compiled from: JsonFormat.java */
    /* renamed from: aj3.k$b */
    public static class b {

        /* renamed from: c */
        public static final b f5899c = new b(0, 0);

        /* renamed from: a */
        public final int f5900a;

        /* renamed from: b */
        public final int f5901b;

        public b(int i14, int i15) {
            this.f5900a = i14;
            this.f5901b = i15;
        }

        /* renamed from: a */
        public static b m3646a(InterfaceC1146k interfaceC1146k) {
            return m3647b(interfaceC1146k.with(), interfaceC1146k.without());
        }

        /* renamed from: b */
        public static b m3647b(a[] aVarArr, a[] aVarArr2) {
            int iOrdinal = 0;
            for (a aVar : aVarArr) {
                iOrdinal |= 1 << aVar.ordinal();
            }
            int iOrdinal2 = 0;
            for (a aVar2 : aVarArr2) {
                iOrdinal2 |= 1 << aVar2.ordinal();
            }
            return new b(iOrdinal, iOrdinal2);
        }

        /* renamed from: c */
        public static b m3648c() {
            return f5899c;
        }

        /* renamed from: d */
        public Boolean m3649d(a aVar) {
            int iOrdinal = 1 << aVar.ordinal();
            if ((this.f5901b & iOrdinal) != 0) {
                return Boolean.FALSE;
            }
            if ((this.f5900a & iOrdinal) != 0) {
                return Boolean.TRUE;
            }
            return null;
        }

        /* renamed from: e */
        public b m3650e(b bVar) {
            if (bVar != null) {
                int i14 = bVar.f5901b;
                int i15 = bVar.f5900a;
                if (i14 != 0 || i15 != 0) {
                    int i16 = this.f5900a;
                    if (i16 == 0 && this.f5901b == 0) {
                        return bVar;
                    }
                    int i17 = ((~i14) & i16) | i15;
                    int i18 = this.f5901b;
                    int i19 = i14 | ((~i15) & i18);
                    if (i17 != i16 || i19 != i18) {
                        return new b(i17, i19);
                    }
                }
            }
            return this;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f5900a == this.f5900a && bVar.f5901b == this.f5901b;
        }

        public int hashCode() {
            return this.f5901b + this.f5900a;
        }

        public String toString() {
            return this == f5899c ? "EMPTY" : String.format("(enabled=0x%x,disabled=0x%x)", Integer.valueOf(this.f5900a), Integer.valueOf(this.f5901b));
        }
    }

    /* compiled from: JsonFormat.java */
    /* renamed from: aj3.k$c */
    public enum c {
        ANY,
        NATURAL,
        SCALAR,
        ARRAY,
        OBJECT,
        NUMBER,
        NUMBER_FLOAT,
        NUMBER_INT,
        STRING,
        BOOLEAN,
        BINARY;

        /* renamed from: a */
        public boolean m3651a() {
            return this == NUMBER || this == NUMBER_INT || this == NUMBER_FLOAT;
        }
    }

    /* compiled from: JsonFormat.java */
    /* renamed from: aj3.k$d */
    public static class d implements Serializable {

        /* renamed from: k */
        public static final d f5914k = new d();
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final String f5915d;

        /* renamed from: e */
        public final c f5916e;

        /* renamed from: f */
        public final Locale f5917f;

        /* renamed from: g */
        public final String f5918g;

        /* renamed from: h */
        public final Boolean f5919h;

        /* renamed from: i */
        public final b f5920i;

        /* renamed from: j */
        public transient TimeZone f5921j;

        public d() {
            this("", c.ANY, "", "", b.m3648c(), null);
        }

        /* renamed from: a */
        public static <T> boolean m3652a(T t14, T t15) {
            if (t14 == null) {
                return t15 == null;
            }
            if (t15 == null) {
                return false;
            }
            return t14.equals(t15);
        }

        /* renamed from: b */
        public static final d m3653b() {
            return f5914k;
        }

        /* renamed from: c */
        public static d m3654c(boolean z14) {
            return new d("", null, null, null, null, b.m3648c(), Boolean.valueOf(z14));
        }

        /* renamed from: d */
        public static final d m3655d(InterfaceC1146k interfaceC1146k) {
            return interfaceC1146k == null ? f5914k : new d(interfaceC1146k);
        }

        /* renamed from: q */
        public static d m3656q(d dVar, d dVar2) {
            return dVar == null ? dVar2 : dVar.m3669s(dVar2);
        }

        /* renamed from: e */
        public Boolean m3657e(a aVar) {
            return this.f5920i.m3649d(aVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f5916e == dVar.f5916e && this.f5920i.equals(dVar.f5920i) && m3652a(this.f5919h, dVar.f5919h) && m3652a(this.f5918g, dVar.f5918g) && m3652a(this.f5915d, dVar.f5915d) && m3652a(this.f5921j, dVar.f5921j) && m3652a(this.f5917f, dVar.f5917f);
        }

        /* renamed from: f */
        public Boolean m3658f() {
            return this.f5919h;
        }

        /* renamed from: g */
        public Locale m3659g() {
            return this.f5917f;
        }

        /* renamed from: h */
        public String m3660h() {
            return this.f5915d;
        }

        public int hashCode() {
            String str = this.f5918g;
            int iHashCode = str == null ? 1 : str.hashCode();
            String str2 = this.f5915d;
            if (str2 != null) {
                iHashCode ^= str2.hashCode();
            }
            int iHashCode2 = iHashCode + this.f5916e.hashCode();
            Boolean bool = this.f5919h;
            if (bool != null) {
                iHashCode2 ^= bool.hashCode();
            }
            Locale locale = this.f5917f;
            if (locale != null) {
                iHashCode2 += locale.hashCode();
            }
            return this.f5920i.hashCode() ^ iHashCode2;
        }

        /* renamed from: i */
        public c m3661i() {
            return this.f5916e;
        }

        /* renamed from: j */
        public TimeZone m3662j() {
            TimeZone timeZone = this.f5921j;
            if (timeZone != null) {
                return timeZone;
            }
            String str = this.f5918g;
            if (str == null) {
                return null;
            }
            TimeZone timeZone2 = TimeZone.getTimeZone(str);
            this.f5921j = timeZone2;
            return timeZone2;
        }

        /* renamed from: l */
        public boolean m3663l() {
            return this.f5919h != null;
        }

        /* renamed from: m */
        public boolean m3664m() {
            return this.f5917f != null;
        }

        /* renamed from: n */
        public boolean m3665n() {
            String str = this.f5915d;
            return str != null && str.length() > 0;
        }

        /* renamed from: o */
        public boolean m3666o() {
            return this.f5916e != c.ANY;
        }

        /* renamed from: p */
        public boolean m3667p() {
            if (this.f5921j != null) {
                return true;
            }
            String str = this.f5918g;
            return (str == null || str.isEmpty()) ? false : true;
        }

        /* renamed from: r */
        public d m3668r(Boolean bool) {
            return bool == this.f5919h ? this : new d(this.f5915d, this.f5916e, this.f5917f, this.f5918g, this.f5921j, this.f5920i, bool);
        }

        /* renamed from: s */
        public final d m3669s(d dVar) {
            d dVar2;
            TimeZone timeZone;
            if (dVar == null || dVar == (dVar2 = f5914k) || dVar == this) {
                return this;
            }
            if (this == dVar2) {
                return dVar;
            }
            String str = dVar.f5915d;
            if (str == null || str.isEmpty()) {
                str = this.f5915d;
            }
            String str2 = str;
            c cVar = dVar.f5916e;
            if (cVar == c.ANY) {
                cVar = this.f5916e;
            }
            c cVar2 = cVar;
            Locale locale = dVar.f5917f;
            if (locale == null) {
                locale = this.f5917f;
            }
            Locale locale2 = locale;
            b bVar = this.f5920i;
            b bVarM3650e = bVar == null ? dVar.f5920i : bVar.m3650e(dVar.f5920i);
            Boolean bool = dVar.f5919h;
            if (bool == null) {
                bool = this.f5919h;
            }
            Boolean bool2 = bool;
            String str3 = dVar.f5918g;
            if (str3 == null || str3.isEmpty()) {
                str3 = this.f5918g;
                timeZone = this.f5921j;
            } else {
                timeZone = dVar.f5921j;
            }
            return new d(str2, cVar2, locale2, str3, timeZone, bVarM3650e, bool2);
        }

        public String toString() {
            return String.format("JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)", this.f5915d, this.f5916e, this.f5919h, this.f5917f, this.f5918g, this.f5920i);
        }

        public d(InterfaceC1146k interfaceC1146k) {
            this(interfaceC1146k.pattern(), interfaceC1146k.shape(), interfaceC1146k.locale(), interfaceC1146k.timezone(), b.m3646a(interfaceC1146k), interfaceC1146k.lenient().m3695a());
        }

        public d(String str, c cVar, String str2, String str3, b bVar, Boolean bool) {
            this(str, cVar, (str2 == null || str2.length() == 0 || "##default".equals(str2)) ? null : new Locale(str2), (str3 == null || str3.length() == 0 || "##default".equals(str3)) ? null : str3, null, bVar, bool);
        }

        public d(String str, c cVar, Locale locale, String str2, TimeZone timeZone, b bVar, Boolean bool) {
            this.f5915d = str == null ? "" : str;
            this.f5916e = cVar == null ? c.ANY : cVar;
            this.f5917f = locale;
            this.f5921j = timeZone;
            this.f5918g = str2;
            this.f5920i = bVar == null ? b.m3648c() : bVar;
            this.f5919h = bool;
        }
    }

    EnumC1157p0 lenient() default EnumC1157p0.DEFAULT;

    String locale() default "##default";

    String pattern() default "";

    c shape() default c.ANY;

    String timezone() default "##default";

    a[] with() default {};

    a[] without() default {};
}
