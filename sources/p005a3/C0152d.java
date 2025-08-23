package p005a3;

import android.content.Context;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.core.app.C3735e;
import p397l3.C42821d;

/* compiled from: PermissionChecker.java */
/* renamed from: a3.d */
/* loaded from: classes.dex */
public final class C0152d {
    /* renamed from: a */
    public static int m396a(@NonNull Context context, @NonNull String str, int i14, int i15, String str2) {
        if (context.checkPermission(str, i14, i15) == -1) {
            return -1;
        }
        String strM16237c = C3735e.m16237c(str);
        if (strM16237c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i15);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i15 || !C42821d.m135045a(context.getPackageName(), str2)) ? C3735e.m16236b(context, strM16237c, str2) : C3735e.m16235a(context, i15, strM16237c, str2)) == 0 ? 0 : -2;
    }

    /* renamed from: b */
    public static int m397b(@NonNull Context context, @NonNull String str) {
        return m396a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
