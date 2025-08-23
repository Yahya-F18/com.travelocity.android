package gm3;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.i */
/* loaded from: classes10.dex */
public final class C30376i {

    /* renamed from: a */
    public final String f113645a;

    public C30376i(String str) {
        this.f113645a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* renamed from: f */
    public static String m90736f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e14) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e14);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    /* renamed from: a */
    public final int m90737a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m90736f(this.f113645a, "Already connected to the service.", objArr));
        }
        return 0;
    }

    /* renamed from: b */
    public final int m90738b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m90736f(this.f113645a, "Play Store app is either not installed or not the official version", objArr));
        }
        return 0;
    }

    /* renamed from: c */
    public final int m90739c(Throwable th4, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m90736f(this.f113645a, str, objArr), th4);
        }
        return 0;
    }

    /* renamed from: d */
    public final int m90740d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m90736f(this.f113645a, str, objArr));
        }
        return 0;
    }

    /* renamed from: e */
    public final int m90741e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m90736f(this.f113645a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
        return 0;
    }
}
