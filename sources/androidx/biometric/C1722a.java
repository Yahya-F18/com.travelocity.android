package androidx.biometric;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: DeviceUtils.java */
/* renamed from: androidx.biometric.a */
/* loaded from: classes.dex */
public class C1722a {
    /* renamed from: a */
    public static boolean m5930a(@NonNull Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return m5931b(context, str, C1721R.array.assume_strong_biometrics_models);
    }

    /* renamed from: b */
    public static boolean m5931b(@NonNull Context context, String str, int i14) throws Resources.NotFoundException {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i14)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
