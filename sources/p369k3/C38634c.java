package p369k3;

import android.icu.util.ULocale;
import androidx.annotation.NonNull;
import java.util.Locale;

/* compiled from: ICUCompat.java */
/* renamed from: k3.c */
/* loaded from: classes.dex */
public final class C38634c {

    /* compiled from: ICUCompat.java */
    /* renamed from: k3.c$a */
    public static class a {
        /* renamed from: a */
        public static ULocale m115542a(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        /* renamed from: b */
        public static ULocale m115543b(Locale locale) {
            return ULocale.forLocale(locale);
        }

        /* renamed from: c */
        public static String m115544c(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    /* renamed from: a */
    public static String m115541a(@NonNull Locale locale) {
        return a.m115544c(a.m115542a(a.m115543b(locale)));
    }
}
