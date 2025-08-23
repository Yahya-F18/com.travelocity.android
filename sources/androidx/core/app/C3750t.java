package androidx.core.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: PendingIntentCompat.java */
/* renamed from: androidx.core.app.t */
/* loaded from: classes.dex */
public final class C3750t {
    /* renamed from: a */
    public static int m16438a(boolean z14, int i14) {
        int i15;
        if (!z14) {
            i15 = 67108864;
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                return i14;
            }
            i15 = 33554432;
        }
        return i15 | i14;
    }

    /* renamed from: b */
    public static PendingIntent m16439b(@NonNull Context context, int i14, @NonNull Intent intent, int i15, boolean z14) {
        return PendingIntent.getActivity(context, i14, intent, m16438a(z14, i15));
    }
}
