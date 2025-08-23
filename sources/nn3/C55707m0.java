package nn3;

import android.content.Context;

/* compiled from: InstallerPackageNameProvider.java */
/* renamed from: nn3.m0 */
/* loaded from: classes10.dex */
public class C55707m0 {

    /* renamed from: a */
    public String f220808a;

    /* renamed from: b */
    public static String m173788b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    /* renamed from: a */
    public synchronized String m173789a(Context context) {
        try {
            if (this.f220808a == null) {
                this.f220808a = m173788b(context);
            }
        } finally {
        }
        return "".equals(this.f220808a) ? null : this.f220808a;
    }
}
