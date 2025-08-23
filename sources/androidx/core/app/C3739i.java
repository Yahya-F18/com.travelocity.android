package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import p308i3.C33550h;

/* compiled from: LocaleManagerCompat.java */
/* renamed from: androidx.core.app.i */
/* loaded from: classes.dex */
public final class C3739i {

    /* compiled from: LocaleManagerCompat.java */
    /* renamed from: androidx.core.app.i$a */
    public static class a {
        /* renamed from: a */
        public static C33550h m16271a(Configuration configuration) {
            return C33550h.m99659b(configuration.getLocales().toLanguageTags());
        }
    }

    /* compiled from: LocaleManagerCompat.java */
    /* renamed from: androidx.core.app.i$b */
    public static class b {
        /* renamed from: a */
        public static LocaleList m16272a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* renamed from: b */
        public static LocaleList m16273b(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    @NonNull
    /* renamed from: a */
    public static C33550h m16267a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return C33550h.m99659b(C3734d.m16234b(context));
        }
        Object objM16269c = m16269c(context);
        return objM16269c != null ? C33550h.m99661i(b.m16272a(objM16269c)) : C33550h.m99660d();
    }

    /* renamed from: b */
    public static C33550h m16268b(Configuration configuration) {
        return a.m16271a(configuration);
    }

    /* renamed from: c */
    public static Object m16269c(Context context) {
        return context.getSystemService(C20314k.a.f69542n);
    }

    @NonNull
    /* renamed from: d */
    public static C33550h m16270d(@NonNull Context context) {
        C33550h c33550hM99660d = C33550h.m99660d();
        if (Build.VERSION.SDK_INT < 33) {
            return m16268b(Resources.getSystem().getConfiguration());
        }
        Object objM16269c = m16269c(context);
        return objM16269c != null ? C33550h.m99661i(b.m16273b(objM16269c)) : c33550hM99660d;
    }
}
