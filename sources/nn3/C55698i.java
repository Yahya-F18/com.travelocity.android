package nn3;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import com.expedia.flights.shared.FlightsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import kn3.C40948g;

/* compiled from: CommonUtils.java */
/* renamed from: nn3.i */
/* loaded from: classes10.dex */
public class C55698i {

    /* renamed from: a */
    public static final char[] f220775a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 nn3.i$a, still in use, count: 1, list:
  (r0v0 nn3.i$a) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 nn3.i$a) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* compiled from: CommonUtils.java */
    /* renamed from: nn3.i$a */
    public static final class a {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* renamed from: n */
        public static final Map<String, a> f220786n;

        static {
            HashMap map = new HashMap(4);
            f220786n = map;
            map.put("armeabi-v7a", new a());
            map.put("armeabi", new a());
            map.put("arm64-v8a", new a());
            map.put("x86", new a());
        }

        public a() {
        }

        /* renamed from: b */
        public static a m173759b() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                C40948g.m122788f().m122796i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            a aVar = f220786n.get(str.toLowerCase(Locale.US));
            return aVar == null ? UNKNOWN : aVar;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f220787o.clone();
        }
    }

    /* renamed from: A */
    public static String m173731A(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    /* renamed from: a */
    public static long m173732a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* renamed from: b */
    public static synchronized long m173733b(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* renamed from: c */
    public static long m173734c(String str) {
        long blockSize = new StatFs(str).getBlockSize();
        return (r0.getBlockCount() * blockSize) - (blockSize * r0.getAvailableBlocks());
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: d */
    public static boolean m173735d(Context context) {
        if (!m173736e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* renamed from: e */
    public static boolean m173736e(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: f */
    public static void m173737f(Closeable closeable, String str) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e14) {
                C40948g.m122788f().m122793e(str, e14);
            }
        }
    }

    /* renamed from: g */
    public static void m173738g(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e14) {
                throw e14;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: h */
    public static String m173739h(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace(FlightsConstants.MINUS_OPERATOR, "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb4 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb4.append((String) it.next());
            }
            String string = sb4.toString();
            if (string.length() > 0) {
                return m173757z(string);
            }
        }
        return null;
    }

    /* renamed from: i */
    public static boolean m173740i(Context context, String str, boolean z14) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iM173747p = m173747p(context, str, "bool");
            if (iM173747p > 0) {
                return resources.getBoolean(iM173747p);
            }
            int iM173747p2 = m173747p(context, str, "string");
            if (iM173747p2 > 0) {
                return Boolean.parseBoolean(context.getString(iM173747p2));
            }
        }
        return z14;
    }

    /* renamed from: j */
    public static List<C55692f> m173741j(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        int iM173747p = m173747p(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM173747p2 = m173747p(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM173747p3 = m173747p(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iM173747p == 0 || iM173747p2 == 0 || iM173747p3 == 0) {
            C40948g.m122788f().m122790b(String.format("Could not find resources: %d %d %d", Integer.valueOf(iM173747p), Integer.valueOf(iM173747p2), Integer.valueOf(iM173747p3)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iM173747p);
        String[] stringArray2 = context.getResources().getStringArray(iM173747p2);
        String[] stringArray3 = context.getResources().getStringArray(iM173747p3);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            C40948g.m122788f().m122790b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i14 = 0; i14 < stringArray3.length; i14++) {
            arrayList.add(new C55692f(stringArray[i14], stringArray2[i14], stringArray3[i14]));
        }
        return arrayList;
    }

    /* renamed from: k */
    public static int m173742k() {
        return a.m173759b().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* renamed from: l */
    public static int m173743l() {
        boolean zM173754w = m173754w();
        ?? r04 = zM173754w;
        if (m173755x()) {
            r04 = (zM173754w ? 1 : 0) | 2;
        }
        return m173753v() ? r04 | 4 : r04;
    }

    /* renamed from: m */
    public static String m173744m(Context context) {
        int iM173747p = m173747p(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM173747p == 0) {
            iM173747p = m173747p(context, "com.crashlytics.android.build_id", "string");
        }
        if (iM173747p != 0) {
            return context.getResources().getString(iM173747p);
        }
        return null;
    }

    /* renamed from: n */
    public static boolean m173745n(Context context) {
        return (m173754w() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    /* renamed from: o */
    public static String m173746o(Context context) throws Resources.NotFoundException {
        int i14 = context.getApplicationContext().getApplicationInfo().icon;
        if (i14 <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i14);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* renamed from: p */
    public static int m173747p(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m173746o(context));
    }

    /* renamed from: q */
    public static SharedPreferences m173748q(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* renamed from: r */
    public static String m173749r(String str, String str2) {
        return m173750s(str.getBytes(), str2);
    }

    /* renamed from: s */
    public static String m173750s(byte[] bArr, String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m173751t(messageDigest.digest());
        } catch (NoSuchAlgorithmException e14) {
            C40948g.m122788f().m122793e("Could not create hashing algorithm: " + str + ", returning empty string.", e14);
            return "";
        }
    }

    /* renamed from: t */
    public static String m173751t(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i14 = 0; i14 < bArr.length; i14++) {
            byte b14 = bArr[i14];
            int i15 = i14 * 2;
            char[] cArr2 = f220775a;
            cArr[i15] = cArr2[(b14 & 255) >>> 4];
            cArr[i15 + 1] = cArr2[b14 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: u */
    public static boolean m173752u(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: v */
    public static boolean m173753v() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* renamed from: w */
    public static boolean m173754w() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    /* renamed from: x */
    public static boolean m173755x() {
        boolean zM173754w = m173754w();
        String str = Build.TAGS;
        if ((zM173754w || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM173754w && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* renamed from: y */
    public static boolean m173756y(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* renamed from: z */
    public static String m173757z(String str) {
        return m173749r(str, "SHA-1");
    }
}
