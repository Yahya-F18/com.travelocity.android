package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import p594s3.ExecutorC67140i;

/* compiled from: ProfileInstaller.java */
/* renamed from: androidx.profileinstaller.c */
/* loaded from: classes12.dex */
public class C4647c {

    /* renamed from: a */
    public static final c f25665a = new a();

    /* renamed from: b */
    @NonNull
    public static final c f25666b = new b();

    /* compiled from: ProfileInstaller.java */
    /* renamed from: androidx.profileinstaller.c$b */
    public class b implements c {
        @Override // androidx.profileinstaller.C4647c.c
        /* renamed from: a */
        public void mo22113a(int i14, Object obj) {
            String str;
            switch (i14) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i14 == 6 || i14 == 7 || i14 == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            } else {
                Log.d("ProfileInstaller", str);
            }
        }

        @Override // androidx.profileinstaller.C4647c.c
        /* renamed from: b */
        public void mo22114b(int i14, Object obj) {
            Log.d("ProfileInstaller", i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? "" : "DIAGNOSTIC_PROFILE_IS_COMPRESSED" : "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST" : "DIAGNOSTIC_REF_PROFILE_EXISTS" : "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST" : "DIAGNOSTIC_CURRENT_PROFILE_EXISTS");
        }
    }

    /* compiled from: ProfileInstaller.java */
    /* renamed from: androidx.profileinstaller.c$c */
    public interface c {
        /* renamed from: a */
        void mo22113a(int i14, Object obj);

        /* renamed from: b */
        void mo22114b(int i14, Object obj);
    }

    /* renamed from: b */
    public static boolean m22140b(@NonNull File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    /* renamed from: c */
    public static void m22141c(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar) {
        m22140b(context.getFilesDir());
        m22144f(executor, cVar, 11, null);
    }

    /* renamed from: d */
    public static boolean m22142d(PackageInfo packageInfo, File file, c cVar) throws IOException {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j14 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z14 = j14 == packageInfo.lastUpdateTime;
                if (z14) {
                    cVar.mo22113a(2, null);
                }
                return z14;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: e */
    public static void m22143e(@NonNull PackageInfo packageInfo, @NonNull File file) throws IOException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: f */
    public static void m22144f(@NonNull Executor executor, @NonNull final c cVar, final int i14, final Object obj) {
        executor.execute(new Runnable() { // from class: s7.e
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo22113a(i14, obj);
            }
        });
    }

    /* renamed from: g */
    public static boolean m22145g(@NonNull AssetManager assetManager, @NonNull String str, @NonNull PackageInfo packageInfo, @NonNull File file, @NonNull String str2, @NonNull Executor executor, @NonNull c cVar) throws IOException {
        C4646b c4646b = new C4646b(assetManager, executor, cVar, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!c4646b.m22131e()) {
            return false;
        }
        boolean zM22138m = c4646b.m22134h().m22137l().m22138m();
        if (zM22138m) {
            m22143e(packageInfo, file);
        }
        return zM22138m;
    }

    /* renamed from: h */
    public static void m22146h(@NonNull Context context) throws PackageManager.NameNotFoundException {
        m22147i(context, new ExecutorC67140i(), f25665a);
    }

    /* renamed from: i */
    public static void m22147i(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar) throws PackageManager.NameNotFoundException {
        m22148j(context, executor, cVar, false);
    }

    /* renamed from: j */
    public static void m22148j(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar, boolean z14) throws PackageManager.NameNotFoundException {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z15 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z14 && m22142d(packageInfo, filesDir, cVar)) {
                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                C4648d.m22152c(context, false);
                return;
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            if (m22145g(assets, packageName, packageInfo, filesDir, name, executor, cVar) && z14) {
                z15 = true;
            }
            C4648d.m22152c(context, z15);
        } catch (PackageManager.NameNotFoundException e14) {
            cVar.mo22113a(7, e14);
            C4648d.m22152c(context, false);
        }
    }

    /* renamed from: k */
    public static void m22149k(@NonNull Context context, @NonNull Executor executor, @NonNull c cVar) throws PackageManager.NameNotFoundException, IOException {
        try {
            m22143e(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            m22144f(executor, cVar, 10, null);
        } catch (PackageManager.NameNotFoundException e14) {
            m22144f(executor, cVar, 7, e14);
        }
    }

    /* compiled from: ProfileInstaller.java */
    /* renamed from: androidx.profileinstaller.c$a */
    public class a implements c {
        @Override // androidx.profileinstaller.C4647c.c
        /* renamed from: a */
        public void mo22113a(int i14, Object obj) {
        }

        @Override // androidx.profileinstaller.C4647c.c
        /* renamed from: b */
        public void mo22114b(int i14, Object obj) {
        }
    }
}
