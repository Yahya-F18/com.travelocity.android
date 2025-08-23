package com.squareup.picasso;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import com.expedia.bookings.utils.Constants;
import cr3.C20576s;
import cr3.EnumC20577t;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ThreadFactory;

/* compiled from: Utils.java */
/* renamed from: com.squareup.picasso.e0 */
/* loaded from: classes11.dex */
public final class C20369e0 {

    /* renamed from: a */
    public static final StringBuilder f69787a = new StringBuilder();

    /* compiled from: Utils.java */
    /* renamed from: com.squareup.picasso.e0$a */
    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendMessageDelayed(obtainMessage(), 1000L);
        }
    }

    /* compiled from: Utils.java */
    @TargetApi(11)
    /* renamed from: com.squareup.picasso.e0$b */
    public static class b {
        /* renamed from: a */
        public static int m59199a(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }
    }

    /* compiled from: Utils.java */
    @TargetApi(12)
    /* renamed from: com.squareup.picasso.e0$c */
    public static class c {
        /* renamed from: a */
        public static int m59200a(Bitmap bitmap) {
            return bitmap.getByteCount();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.squareup.picasso.e0$d */
    public static class d {
        /* renamed from: a */
        public static Downloader m59201a(Context context) {
            return new C20382r(context);
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.squareup.picasso.e0$e */
    public static class e extends Thread {
        public e(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.squareup.picasso.e0$f */
    public static class f implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new e(runnable);
        }
    }

    /* renamed from: a */
    public static long m59174a(File file) {
        long blockCount;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCount = (statFs.getBlockCount() * statFs.getBlockSize()) / 50;
        } catch (IllegalArgumentException unused) {
            blockCount = 5242880;
        }
        return Math.max(Math.min(blockCount, 52428800L), 5242880L);
    }

    /* renamed from: b */
    public static int m59175b(Context context) {
        ActivityManager activityManager = (ActivityManager) m59190q(context, "activity");
        boolean z14 = (context.getApplicationInfo().flags & Constants.DEFAULT_MAX_CACHE_SIZE) != 0;
        int memoryClass = activityManager.getMemoryClass();
        if (z14) {
            memoryClass = b.m59199a(activityManager);
        }
        return (memoryClass * Constants.DEFAULT_MAX_CACHE_SIZE) / 7;
    }

    /* renamed from: c */
    public static void m59176c() {
        if (!m59193t()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    /* renamed from: d */
    public static void m59177d() {
        if (m59193t()) {
            throw new IllegalStateException("Method call should not happen from the main thread.");
        }
    }

    /* renamed from: e */
    public static <T> T m59178e(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: f */
    public static void m59179f(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: g */
    public static File m59180g(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: h */
    public static Downloader m59181h(Context context) {
        try {
            List<EnumC20577t> list = C20576s.f70843B;
            return d.m59201a(context);
        } catch (ClassNotFoundException unused) {
            return new C20367d0(context);
        }
    }

    /* renamed from: i */
    public static String m59182i(C20385u c20385u) {
        StringBuilder sb4 = f69787a;
        String strM59183j = m59183j(c20385u, sb4);
        sb4.setLength(0);
        return strM59183j;
    }

    /* renamed from: j */
    public static String m59183j(C20385u c20385u, StringBuilder sb4) {
        String str = c20385u.f69871f;
        if (str != null) {
            sb4.ensureCapacity(str.length() + 50);
            sb4.append(c20385u.f69871f);
        } else {
            Uri uri = c20385u.f69869d;
            if (uri != null) {
                String string = uri.toString();
                sb4.ensureCapacity(string.length() + 50);
                sb4.append(string);
            } else {
                sb4.ensureCapacity(50);
                sb4.append(c20385u.f69870e);
            }
        }
        sb4.append('\n');
        if (c20385u.f69878m != 0.0f) {
            sb4.append("rotation:");
            sb4.append(c20385u.f69878m);
            if (c20385u.f69881p) {
                sb4.append('@');
                sb4.append(c20385u.f69879n);
                sb4.append('x');
                sb4.append(c20385u.f69880o);
            }
            sb4.append('\n');
        }
        if (c20385u.m59259c()) {
            sb4.append("resize:");
            sb4.append(c20385u.f69873h);
            sb4.append('x');
            sb4.append(c20385u.f69874i);
            sb4.append('\n');
        }
        if (c20385u.f69875j) {
            sb4.append("centerCrop");
            sb4.append('\n');
        } else if (c20385u.f69876k) {
            sb4.append("centerInside");
            sb4.append('\n');
        }
        List<InterfaceC20365c0> list = c20385u.f69872g;
        if (list != null) {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                sb4.append(c20385u.f69872g.get(i14).key());
                sb4.append('\n');
            }
        }
        return sb4.toString();
    }

    /* renamed from: k */
    public static void m59184k(Looper looper) {
        a aVar = new a(looper);
        aVar.sendMessageDelayed(aVar.obtainMessage(), 1000L);
    }

    /* renamed from: l */
    public static int m59185l(Bitmap bitmap) {
        int iM59200a = c.m59200a(bitmap);
        if (iM59200a >= 0) {
            return iM59200a;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    /* renamed from: m */
    public static String m59186m(RunnableC20364c runnableC20364c) {
        return m59187n(runnableC20364c, "");
    }

    /* renamed from: n */
    public static String m59187n(RunnableC20364c runnableC20364c, String str) {
        StringBuilder sb4 = new StringBuilder(str);
        AbstractC20360a abstractC20360aM59152h = runnableC20364c.m59152h();
        if (abstractC20360aM59152h != null) {
            sb4.append(abstractC20360aM59152h.f69741b.m59260d());
        }
        List<AbstractC20360a> listM59153i = runnableC20364c.m59153i();
        if (listM59153i != null) {
            int size = listM59153i.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (i14 > 0 || abstractC20360aM59152h != null) {
                    sb4.append(", ");
                }
                sb4.append(listM59153i.get(i14).f69741b.m59260d());
            }
        }
        return sb4.toString();
    }

    /* renamed from: o */
    public static int m59188o(Resources resources, C20385u c20385u) throws FileNotFoundException {
        Uri uri;
        int i14 = c20385u.f69870e;
        if (i14 != 0 || (uri = c20385u.f69869d) == null) {
            return i14;
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + c20385u.f69869d);
        }
        List<String> pathSegments = c20385u.f69869d.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + c20385u.f69869d);
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + c20385u.f69869d);
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        throw new FileNotFoundException("More than two path segments: " + c20385u.f69869d);
    }

    /* renamed from: p */
    public static Resources m59189p(Context context, C20385u c20385u) throws FileNotFoundException {
        Uri uri;
        if (c20385u.f69870e != 0 || (uri = c20385u.f69869d) == null) {
            return context.getResources();
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + c20385u.f69869d);
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + c20385u.f69869d);
        }
    }

    /* renamed from: q */
    public static <T> T m59190q(Context context, String str) {
        return (T) context.getSystemService(str);
    }

    /* renamed from: r */
    public static boolean m59191r(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: s */
    public static boolean m59192s(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    /* renamed from: t */
    public static boolean m59193t() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: u */
    public static boolean m59194u(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[12];
        return inputStream.read(bArr, 0, 12) == 12 && "RIFF".equals(new String(bArr, 0, 4, "US-ASCII")) && "WEBP".equals(new String(bArr, 8, 4, "US-ASCII"));
    }

    /* renamed from: v */
    public static void m59195v(String str, String str2, String str3) {
        m59196w(str, str2, str3, "");
    }

    /* renamed from: w */
    public static void m59196w(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }

    /* renamed from: x */
    public static boolean m59197x(String str) {
        if (str == null) {
            return false;
        }
        String[] strArrSplit = str.split(" ", 2);
        if ("CACHE".equals(strArrSplit[0])) {
            return true;
        }
        if (strArrSplit.length == 1) {
            return false;
        }
        try {
            if ("CONDITIONAL_CACHE".equals(strArrSplit[0])) {
                if (Integer.parseInt(strArrSplit[1]) == 304) {
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
        }
        return false;
    }

    /* renamed from: y */
    public static byte[] m59198y(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i14 = inputStream.read(bArr);
            if (-1 == i14) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i14);
        }
    }
}
