package com.onetrust.otpublishers.headless.Internal.Log;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.BranchConstants;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes11.dex */
public class OTLogger {

    /* renamed from: a */
    public static int f64856a = 4;

    /* renamed from: b */
    public static String f64857b;

    /* renamed from: c */
    public static File f64858c;

    /* renamed from: d */
    public static BufferedWriter f64859d;

    /* renamed from: e */
    public static int f64860e;

    /* renamed from: f */
    public static int f64861f;

    /* renamed from: g */
    public static boolean f64862g;

    /* renamed from: h */
    public static boolean f64863h;

    /* renamed from: a */
    public static int m55341a(int i14, @NonNull String str, @NonNull String str2) {
        int i15 = f64856a;
        int iV = -1;
        if (i15 != -1 && i15 <= i14) {
            switch (i14) {
                case 2:
                    iV = Log.v(str, str2);
                    break;
                case 3:
                    iV = Log.d(str, str2);
                    break;
                case 4:
                    iV = Log.i(str, str2);
                    break;
                case 5:
                    iV = Log.w(str, str2);
                    break;
                case 6:
                    iV = Log.e(str, str2);
                    break;
                case 7:
                    iV = Log.wtf(str, str2);
                    break;
            }
        }
        if ((f64863h && f64862g) || (f64862g && i14 > 3)) {
            m55344d(i14, str, str2, null);
        }
        return iV;
    }

    /* renamed from: b */
    public static int m55342b(@NonNull String str, @NonNull String str2) throws IOException {
        if (!C19598b.m55455u(str2)) {
            m55341a(4, "OTLogger", "device : " + str + " - " + str2);
        }
        m55344d(4, str, str2, null);
        return Log.v(str, str2);
    }

    /* renamed from: c */
    public static String m55343c(@NonNull String str, @NonNull String str2, String str3) {
        String str4;
        try {
            str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        } catch (Exception e14) {
            Log.e("OTLogger", "Error : " + e14.getMessage());
            str4 = null;
        }
        return String.format("%s: /%s %s - %s", str4, str, str2, str3);
    }

    /* renamed from: d */
    public static void m55344d(int i14, @NonNull String str, String str2, Throwable th4) throws IOException {
        if (i14 >= f64860e && f64859d != null) {
            try {
                if (m55345e()) {
                    f64859d = new BufferedWriter(new FileWriter(f64858c, true));
                }
                f64859d.write(m55343c(i14 == 2 ? "V" : i14 == 3 ? "D" : i14 == 4 ? "I" : i14 == 5 ? "W" : i14 == 6 ? "E" : i14 == 7 ? "A" : "", str, str2));
                f64859d.newLine();
                f64859d.flush();
            } catch (IOException e14) {
                Log.e("OTLogger", "Error : " + e14.getMessage());
            }
        }
        if (f64859d == null) {
            Log.e("OTLogger", "You have to call OTLogger.open(...) before starting to log");
        }
    }

    /* renamed from: e */
    public static boolean m55345e() throws IOException {
        try {
            if (f64858c.length() <= f64861f) {
                return false;
            }
            File file = new File(f64857b + ".old");
            if (file.exists()) {
                Log.v("OTLogger", "file deleted : " + file.delete());
            }
            Log.v("OTLogger", "file renamed : " + f64858c.renameTo(file));
            File file2 = new File(f64857b);
            f64858c = file2;
            Log.v("OTLogger", "file created  : " + file2.createNewFile());
            return true;
        } catch (IOException e14) {
            Log.e("OTLogger", "Error : " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: f */
    public static int m55346f(@NonNull String str, @NonNull String str2) {
        return m55341a(6, str, str2);
    }

    /* renamed from: g */
    public static int m55347g(@NonNull String str, @NonNull String str2) {
        return m55341a(4, str, str2);
    }

    @Keep
    public static void open(@NonNull String str, int i14, int i15) throws IOException {
        f64857b = str;
        f64860e = i14;
        f64861f = i15;
        File file = new File(f64857b);
        f64858c = file;
        if (!file.exists()) {
            try {
                Log.v("OTLogger", "file deleted in open method : " + f64858c.createNewFile());
                f64859d = new BufferedWriter(new FileWriter(f64858c, true));
                m55342b("***********************************", "DEVICE LOGS -***********************************");
                m55342b("MODEL", Build.MODEL);
                m55342b("Manufacture", Build.MANUFACTURER);
                m55342b("SDK", Build.VERSION.SDK);
                m55342b(BranchConstants.BRAND_KEYWORD, Build.BRAND);
                m55342b("Version Code", Build.VERSION.RELEASE);
                m55342b("***********************************", "SDK LOGS -***********************************");
            } catch (IOException e14) {
                Log.e("OTLogger", "Error : " + e14.getMessage());
            }
        }
        m55345e();
        try {
            f64859d = new BufferedWriter(new FileWriter(f64858c, true));
        } catch (IOException e15) {
            Log.e("OTLogger", Log.getStackTraceString(e15));
        }
    }
}
