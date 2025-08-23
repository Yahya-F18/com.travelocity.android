package p459o;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: KeyguardUtils.java */
/* renamed from: o.e */
/* loaded from: classes.dex */
public class C56444e {

    /* compiled from: KeyguardUtils.java */
    /* renamed from: o.e$a */
    public static class a {
        /* renamed from: a */
        public static KeyguardManager m175814a(@NonNull Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }

        /* renamed from: b */
        public static boolean m175815b(@NonNull KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }
    }

    /* renamed from: a */
    public static KeyguardManager m175812a(@NonNull Context context) {
        return a.m175814a(context);
    }

    /* renamed from: b */
    public static boolean m175813b(@NonNull Context context) {
        KeyguardManager keyguardManagerM175812a = m175812a(context);
        if (keyguardManagerM175812a == null) {
            return false;
        }
        return a.m175815b(keyguardManagerM175812a);
    }
}
