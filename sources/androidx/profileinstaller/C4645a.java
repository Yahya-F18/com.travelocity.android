package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;

/* compiled from: BenchmarkOperation.java */
/* renamed from: androidx.profileinstaller.a */
/* loaded from: classes12.dex */
public class C4645a {

    /* compiled from: BenchmarkOperation.java */
    /* renamed from: androidx.profileinstaller.a$a */
    public static class a {
        /* renamed from: a */
        public static File m22124a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* compiled from: BenchmarkOperation.java */
    /* renamed from: androidx.profileinstaller.a$b */
    public static class b {
        /* renamed from: a */
        public static Context m22125a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* renamed from: a */
    public static boolean m22122a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z14 = true;
        for (File file2 : fileArrListFiles) {
            z14 = m22122a(file2) && z14;
        }
        return z14;
    }

    /* renamed from: b */
    public static void m22123b(@NonNull Context context, @NonNull ProfileInstallReceiver.C4641a c4641a) {
        if (m22122a(Build.VERSION.SDK_INT >= 34 ? b.m22125a(context).getCacheDir() : a.m22124a(b.m22125a(context)))) {
            c4641a.mo22113a(14, null);
        } else {
            c4641a.mo22113a(15, null);
        }
    }
}
