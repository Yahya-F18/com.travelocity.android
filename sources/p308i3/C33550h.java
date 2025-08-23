package p308i3;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import java.util.Locale;
import p369k3.C38634c;

/* compiled from: LocaleListCompat.java */
/* renamed from: i3.h */
/* loaded from: classes.dex */
public final class C33550h {

    /* renamed from: b */
    public static final C33550h f126725b = m99658a(new Locale[0]);

    /* renamed from: a */
    public final InterfaceC33551i f126726a;

    /* compiled from: LocaleListCompat.java */
    /* renamed from: i3.h$a */
    public static class a {

        /* renamed from: a */
        public static final Locale[] f126727a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        /* renamed from: a */
        public static Locale m99667a(String str) {
            return Locale.forLanguageTag(str);
        }

        /* renamed from: b */
        public static boolean m99668b(Locale locale) {
            for (Locale locale2 : f126727a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: c */
        public static boolean m99669c(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || m99668b(locale) || m99668b(locale2)) {
                return false;
            }
            String strM115541a = C38634c.m115541a(locale);
            if (!strM115541a.isEmpty()) {
                return strM115541a.equals(C38634c.m115541a(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    /* compiled from: LocaleListCompat.java */
    /* renamed from: i3.h$b */
    public static class b {
        /* renamed from: a */
        public static LocaleList m99670a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        /* renamed from: b */
        public static LocaleList m99671b() {
            return LocaleList.getAdjustedDefault();
        }

        /* renamed from: c */
        public static LocaleList m99672c() {
            return LocaleList.getDefault();
        }
    }

    public C33550h(InterfaceC33551i interfaceC33551i) {
        this.f126726a = interfaceC33551i;
    }

    @NonNull
    /* renamed from: a */
    public static C33550h m99658a(@NonNull Locale... localeArr) {
        return m99661i(b.m99670a(localeArr));
    }

    @NonNull
    /* renamed from: b */
    public static C33550h m99659b(String str) {
        if (str == null || str.isEmpty()) {
            return m99660d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i14 = 0; i14 < length; i14++) {
            localeArr[i14] = a.m99667a(strArrSplit[i14]);
        }
        return m99658a(localeArr);
    }

    @NonNull
    /* renamed from: d */
    public static C33550h m99660d() {
        return f126725b;
    }

    @NonNull
    /* renamed from: i */
    public static C33550h m99661i(@NonNull LocaleList localeList) {
        return new C33550h(new C33552j(localeList));
    }

    /* renamed from: c */
    public Locale m99662c(int i14) {
        return this.f126726a.get(i14);
    }

    /* renamed from: e */
    public boolean m99663e() {
        return this.f126726a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C33550h) && this.f126726a.equals(((C33550h) obj).f126726a);
    }

    /* renamed from: f */
    public int m99664f() {
        return this.f126726a.size();
    }

    @NonNull
    /* renamed from: g */
    public String m99665g() {
        return this.f126726a.mo99673a();
    }

    /* renamed from: h */
    public Object m99666h() {
        return this.f126726a.mo99674b();
    }

    public int hashCode() {
        return this.f126726a.hashCode();
    }

    @NonNull
    public String toString() {
        return this.f126726a.toString();
    }
}
