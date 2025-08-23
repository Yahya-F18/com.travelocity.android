package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.NonNull;

/* compiled from: BundleCompat.java */
@Deprecated
/* renamed from: androidx.core.app.f */
/* loaded from: classes.dex */
public final class C3736f {
    /* renamed from: a */
    public static IBinder m16245a(@NonNull Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    /* renamed from: b */
    public static void m16246b(@NonNull Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
