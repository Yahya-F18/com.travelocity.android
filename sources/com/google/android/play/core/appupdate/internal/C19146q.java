package com.google.android.play.core.appupdate.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.q */
/* loaded from: classes10.dex */
public final class C19146q {

    /* renamed from: a */
    public final String f63279a;

    public C19146q(String str) {
        this.f63279a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* renamed from: f */
    public static String m52179f(String str, String str2, Object... objArr) {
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
    public final int m52180a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m52179f(this.f63279a, str, objArr));
        }
        return 0;
    }

    /* renamed from: b */
    public final int m52181b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m52179f(this.f63279a, str, objArr));
        }
        return 0;
    }

    /* renamed from: c */
    public final int m52182c(Throwable th4, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m52179f(this.f63279a, str, objArr), th4);
        }
        return 0;
    }

    /* renamed from: d */
    public final int m52183d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m52179f(this.f63279a, str, objArr));
        }
        return 0;
    }

    /* renamed from: e */
    public final int m52184e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m52179f(this.f63279a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
        return 0;
    }
}
