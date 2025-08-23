package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import androidx.annotation.NonNull;

/* compiled from: AppOpsManagerCompat.java */
/* renamed from: androidx.core.app.e */
/* loaded from: classes.dex */
public final class C3735e {

    /* compiled from: AppOpsManagerCompat.java */
    /* renamed from: androidx.core.app.e$a */
    public static class a {
        /* renamed from: a */
        public static <T> T m16238a(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        /* renamed from: b */
        public static int m16239b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOp(str, str2);
        }

        /* renamed from: c */
        public static int m16240c(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        /* renamed from: d */
        public static String m16241d(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* compiled from: AppOpsManagerCompat.java */
    /* renamed from: androidx.core.app.e$b */
    public static class b {
        /* renamed from: a */
        public static int m16242a(AppOpsManager appOpsManager, @NonNull String str, int i14, @NonNull String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i14, str2);
        }

        @NonNull
        /* renamed from: b */
        public static String m16243b(@NonNull Context context) {
            return context.getOpPackageName();
        }

        /* renamed from: c */
        public static AppOpsManager m16244c(@NonNull Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* renamed from: a */
    public static int m16235a(@NonNull Context context, int i14, @NonNull String str, @NonNull String str2) {
        AppOpsManager appOpsManagerM16244c = b.m16244c(context);
        int iM16242a = b.m16242a(appOpsManagerM16244c, str, Binder.getCallingUid(), str2);
        return iM16242a != 0 ? iM16242a : b.m16242a(appOpsManagerM16244c, str, i14, b.m16243b(context));
    }

    /* renamed from: b */
    public static int m16236b(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        return a.m16240c((AppOpsManager) a.m16238a(context, AppOpsManager.class), str, str2);
    }

    /* renamed from: c */
    public static String m16237c(@NonNull String str) {
        return a.m16241d(str);
    }
}
