package p005a3;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.core.app.C3739i;
import androidx.core.app.C3747q;
import java.io.File;
import java.util.concurrent.Executor;
import p034b3.C5939h;
import p308i3.C33547e;
import p308i3.C33550h;
import p397l3.C42821d;

/* compiled from: ContextCompat.java */
@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: a3.a */
/* loaded from: classes.dex */
public class C0149a {
    private static final String DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int RECEIVER_EXPORTED = 2;
    public static final int RECEIVER_NOT_EXPORTED = 4;
    public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1;
    private static final String TAG = "ContextCompat";
    private static final Object sSync = new Object();

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$a */
    public static class a {
        /* renamed from: a */
        public static File m380a(Context context) {
            return context.getCodeCacheDir();
        }

        /* renamed from: b */
        public static Drawable m381b(Context context, int i14) {
            return context.getDrawable(i14);
        }

        /* renamed from: c */
        public static File m382c(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$b */
    public static class b {
        /* renamed from: a */
        public static int m383a(Context context, int i14) {
            return context.getColor(i14);
        }

        /* renamed from: b */
        public static <T> T m384b(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }

        /* renamed from: c */
        public static String m385c(Context context, Class<?> cls) {
            return context.getSystemServiceName(cls);
        }
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$c */
    public static class c {
        /* renamed from: a */
        public static Context m386a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }

        /* renamed from: b */
        public static File m387b(Context context) {
            return context.getDataDir();
        }

        /* renamed from: c */
        public static boolean m388c(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$d */
    public static class d {
        /* renamed from: a */
        public static Intent m389a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i14) {
            return ((i14 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i14 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, C0149a.obtainAndCheckReceiverPermission(context), handler);
        }

        /* renamed from: b */
        public static ComponentName m390b(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$e */
    public static class e {
        /* renamed from: a */
        public static Executor m391a(Context context) {
            return context.getMainExecutor();
        }
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$f */
    public static class f {
        @NonNull
        /* renamed from: a */
        public static Context m392a(@NonNull Context context, String str) {
            return context.createAttributionContext(str);
        }

        /* renamed from: b */
        public static String m393b(Context context) {
            return context.getAttributionTag();
        }

        /* renamed from: c */
        public static Display m394c(Context context) {
            try {
                return context.getDisplay();
            } catch (UnsupportedOperationException unused) {
                Log.w(C0149a.TAG, "The context:" + context + " is not associated with any display. Return a fallback display instead.");
                return ((DisplayManager) context.getSystemService(DisplayManager.class)).getDisplay(0);
            }
        }
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: a3.a$g */
    public static class g {
        /* renamed from: a */
        public static Intent m395a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i14) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i14);
        }
    }

    public static int checkSelfPermission(@NonNull Context context, @NonNull String str) {
        C42821d.m135048d(str, "permission must be non-null");
        return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : C3747q.m16418c(context).m16421a() ? 0 : -1;
    }

    @NonNull
    public static Context createAttributionContext(@NonNull Context context, String str) {
        return Build.VERSION.SDK_INT >= 30 ? f.m392a(context, str) : context;
    }

    public static Context createDeviceProtectedStorageContext(@NonNull Context context) {
        return c.m386a(context);
    }

    private static File createFilesDir(File file) {
        synchronized (sSync) {
            try {
                if (!file.exists()) {
                    if (file.mkdirs()) {
                        return file;
                    }
                    Log.w(TAG, "Unable to create files subdir " + file.getPath());
                }
                return file;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public static String getAttributionTag(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return f.m393b(context);
        }
        return null;
    }

    @NonNull
    public static File getCodeCacheDir(@NonNull Context context) {
        return a.m380a(context);
    }

    public static int getColor(@NonNull Context context, int i14) {
        return b.m383a(context, i14);
    }

    public static ColorStateList getColorStateList(@NonNull Context context, int i14) {
        return C5939h.m26622d(context.getResources(), i14, context.getTheme());
    }

    @NonNull
    public static Context getContextForLanguage(@NonNull Context context) {
        C33550h c33550hM16267a = C3739i.m16267a(context);
        if (Build.VERSION.SDK_INT > 32 || c33550hM16267a.m99663e()) {
            return context;
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        C33547e.m99653b(configuration, c33550hM16267a);
        return context.createConfigurationContext(configuration);
    }

    public static File getDataDir(@NonNull Context context) {
        return c.m387b(context);
    }

    @NonNull
    public static Display getDisplayOrDefault(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 30 ? f.m394c(context) : ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    public static Drawable getDrawable(@NonNull Context context, int i14) {
        return a.m381b(context, i14);
    }

    @NonNull
    public static File[] getExternalCacheDirs(@NonNull Context context) {
        return context.getExternalCacheDirs();
    }

    @NonNull
    public static File[] getExternalFilesDirs(@NonNull Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    @NonNull
    public static Executor getMainExecutor(@NonNull Context context) {
        return e.m391a(context);
    }

    public static File getNoBackupFilesDir(@NonNull Context context) {
        return a.m382c(context);
    }

    @NonNull
    public static File[] getObbDirs(@NonNull Context context) {
        return context.getObbDirs();
    }

    @NonNull
    public static String getString(@NonNull Context context, int i14) {
        return getContextForLanguage(context).getString(i14);
    }

    public static <T> T getSystemService(@NonNull Context context, @NonNull Class<T> cls) {
        return (T) b.m384b(context, cls);
    }

    public static String getSystemServiceName(@NonNull Context context, @NonNull Class<?> cls) {
        return b.m385c(context, cls);
    }

    public static boolean isDeviceProtectedStorage(@NonNull Context context) {
        return c.m388c(context);
    }

    public static String obtainAndCheckReceiverPermission(Context context) {
        String str = context.getPackageName() + DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX;
        if (C0152d.m397b(context, str) == 0) {
            return str;
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    public static Intent registerReceiver(@NonNull Context context, BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter, int i14) {
        return registerReceiver(context, broadcastReceiver, intentFilter, null, null, i14);
    }

    public static boolean startActivities(@NonNull Context context, @NonNull Intent[] intentArr) {
        return startActivities(context, intentArr, null);
    }

    public static void startActivity(@NonNull Context context, @NonNull Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    public static void startForegroundService(@NonNull Context context, @NonNull Intent intent) {
        d.m390b(context, intent);
    }

    public static Intent registerReceiver(@NonNull Context context, BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter, String str, Handler handler, int i14) {
        int i15 = i14 & 1;
        if (i15 != 0 && (i14 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i15 != 0) {
            i14 |= 2;
        }
        int i16 = i14;
        int i17 = i16 & 2;
        if (i17 == 0 && (i16 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i17 == 0 || (i16 & 4) == 0) {
            return Build.VERSION.SDK_INT >= 33 ? g.m395a(context, broadcastReceiver, intentFilter, str, handler, i16) : d.m389a(context, broadcastReceiver, intentFilter, str, handler, i16);
        }
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    }

    public static boolean startActivities(@NonNull Context context, @NonNull Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }
}
