package com.salesforce.marketingcloud.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.util.j */
/* loaded from: classes11.dex */
public final class C20354j {

    /* renamed from: d */
    private static final String f69699d = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

    /* renamed from: e */
    private static final String f69700e = "^|^";

    /* renamed from: f */
    private static final String f69701f = "\\^\\|\\^";

    /* renamed from: i */
    private static Boolean f69704i;

    /* renamed from: a */
    public static final Locale f69696a = Locale.US;

    /* renamed from: b */
    public static final Charset f69697b = Charset.forName("UTF-8");

    /* renamed from: c */
    static final String f69698c = C20144g.m57918a("Utils");

    /* renamed from: g */
    private static final char[] f69702g = "0123456789ABCDEF".toCharArray();

    /* renamed from: h */
    private static final TimeZone f69703h = TimeZone.getTimeZone("UTC");

    private C20354j() {
    }

    /* renamed from: a */
    public static int m59068a(int i14) {
        return Build.VERSION.SDK_INT >= 31 ? i14 | 67108864 : i14;
    }

    /* renamed from: b */
    public static int m59080b(int i14) {
        return Build.VERSION.SDK_INT >= 31 ? i14 | 33554432 : i14;
    }

    /* renamed from: c */
    public static boolean m59084c() {
        return true;
    }

    /* renamed from: d */
    public static Set<String> m59086d(String str) {
        TreeSet treeSet = new TreeSet();
        if (str != null && !TextUtils.isEmpty(str)) {
            for (String str2 : str.split(f69701f)) {
                if (str2 != null && !str2.isEmpty()) {
                    treeSet.add(str2);
                }
            }
        }
        return treeSet;
    }

    /* renamed from: e */
    public static Date m59087e(String str) throws ParseException {
        if (str == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f69699d, f69696a);
        simpleDateFormat.setTimeZone(f69703h);
        return simpleDateFormat.parse(str);
    }

    /* renamed from: f */
    public static String m59088f(String str) {
        try {
            StringBuilder sb4 = new StringBuilder(new BigInteger(1, MessageDigest.getInstance("SHA-256").digest(str.getBytes(f69697b))).toString(16));
            while (sb4.length() < 64) {
                sb4.insert(0, '0');
            }
            return sb4.toString();
        } catch (Throwable th4) {
            C20144g.m57928b(f69698c, th4, "sha-256 failed", new Object[0]);
            return "";
        }
    }

    /* renamed from: a */
    private static void m59075a(StringBuilder sb4, String str, String str2) {
        sb4.append(str);
        sb4.append(f69700e);
        sb4.append(str2);
        sb4.append(f69700e);
    }

    /* renamed from: b */
    public static String m59081b(String str) {
        return m59070a(str, "SHA-256", "UTF-8");
    }

    /* renamed from: c */
    public static Map<String, String> m59083c(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split(f69701f);
            for (int i14 = 0; i14 < strArrSplit.length; i14 += 2) {
                int i15 = i14 + 1;
                map.put(strArrSplit[i14], i15 < strArrSplit.length ? strArrSplit[i15] : "");
            }
        }
        return map;
    }

    /* renamed from: a */
    private static String m59074a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i14 = 0; i14 < bArr.length; i14++) {
            byte b14 = bArr[i14];
            int i15 = i14 * 2;
            char[] cArr2 = f69702g;
            cArr[i15] = cArr2[(b14 & 255) >>> 4];
            cArr[i15 + 1] = cArr2[b14 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static int m59079b() {
        return TimeZone.getDefault().getOffset(new Date().getTime()) / 1000;
    }

    /* renamed from: c */
    private static boolean m59085c(@NonNull Context context) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        try {
            Class<?> cls = Class.forName(context.getApplicationContext().getClass().getName().replace(TypeaheadConstants.DOT_VALUE + context.getApplicationContext().getClass().getSimpleName(), "") + ".BuildConfig");
            Field field = cls.getField("DEBUG");
            field.setAccessible(true);
            boolean z14 = field.getBoolean(null);
            C20144g.m57931c(f69698c, "isDebugBuild set to %s for clazz %s", Boolean.valueOf(z14), cls.getCanonicalName());
            return z14;
        } catch (Exception e14) {
            boolean zM59082b = m59082b(context);
            C20144g.m57923a(f69698c, "isDebugBuild determination failed with Exception [%s].  isDebugBuild set to: %s", e14.getMessage(), Boolean.valueOf(zM59082b));
            return zM59082b;
        }
    }

    /* renamed from: a */
    private static boolean m59076a() {
        return MarketingCloudSdk.isReady() || MarketingCloudSdk.isInitializing();
    }

    /* renamed from: b */
    private static boolean m59082b(@NonNull Context context) {
        try {
        } catch (PackageManager.NameNotFoundException unused) {
            C20144g.m57937e(f69698c, "Failed to determine if app was in debug mode.", new Object[0]);
        }
        return (context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.flags & 2) != 0;
    }

    /* renamed from: a */
    public static String m59069a(String str) {
        return m59070a(str, "SHA-256", "UTF-8");
    }

    /* renamed from: a */
    private static String m59070a(@NonNull String str, @NonNull String str2, @NonNull String str3) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            byte[] bytes = str.getBytes(str3);
            messageDigest.update(bytes, 0, bytes.length);
            return m59074a(messageDigest.digest());
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m59071a(Date date) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f69699d, f69696a);
        simpleDateFormat.setTimeZone(f69703h);
        return simpleDateFormat.format(date);
    }

    /* renamed from: a */
    public static boolean m59078a(@NonNull Context context) {
        if (f69704i == null) {
            f69704i = Boolean.valueOf(m59085c(context));
        }
        return f69704i.booleanValue();
    }

    /* renamed from: a */
    public static String m59072a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return "";
        }
        HashMap map2 = new HashMap(map);
        StringBuilder sb4 = new StringBuilder();
        for (Map.Entry entry : map2.entrySet()) {
            m59075a(sb4, (String) entry.getKey(), (String) entry.getValue());
        }
        return sb4.toString();
    }

    /* renamed from: a */
    public static synchronized String m59073a(Set<String> set) {
        if (set == null) {
            return null;
        }
        try {
            StringBuilder sb4 = new StringBuilder();
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                sb4.append(it.next());
                sb4.append(f69700e);
            }
            return sb4.toString();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: a */
    public static boolean m59077a(long j14, long j15) throws InterruptedException {
        if (j14 > 0) {
            long jMin = Math.min(j15, j14);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jCurrentTimeMillis2 = jCurrentTimeMillis;
            boolean z14 = false;
            while (true) {
                long j16 = jCurrentTimeMillis + j14;
                if (j16 <= jCurrentTimeMillis2 || z14 || m59076a()) {
                    break;
                }
                long j17 = jCurrentTimeMillis2 + jMin > j16 ? j16 - jCurrentTimeMillis2 : jMin;
                try {
                    C20144g.m57934d(f69698c, "Marketing Cloud SDK is not yet initializing.  Trying again in %sms. %s", Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    Thread.sleep(j17);
                } catch (Exception e14) {
                    C20144g.m57928b(f69698c, e14, "Encountered exception while waiting for SDK initialization to be triggered by the application.", new Object[0]);
                    z14 = true;
                }
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
        }
        return m59076a();
    }
}
