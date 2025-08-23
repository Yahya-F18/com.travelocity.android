package p308i3;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* compiled from: ConfigurationCompat.java */
/* renamed from: i3.e */
/* loaded from: classes.dex */
public final class C33547e {

    /* compiled from: ConfigurationCompat.java */
    /* renamed from: i3.e$a */
    public static class a {
        /* renamed from: a */
        public static LocaleList m99654a(Configuration configuration) {
            return configuration.getLocales();
        }

        /* renamed from: b */
        public static void m99655b(@NonNull Configuration configuration, @NonNull C33550h c33550h) {
            configuration.setLocales((LocaleList) c33550h.m99666h());
        }
    }

    @NonNull
    /* renamed from: a */
    public static C33550h m99652a(@NonNull Configuration configuration) {
        return C33550h.m99661i(a.m99654a(configuration));
    }

    /* renamed from: b */
    public static void m99653b(@NonNull Configuration configuration, @NonNull C33550h c33550h) {
        a.m99655b(configuration, c33550h);
    }
}
