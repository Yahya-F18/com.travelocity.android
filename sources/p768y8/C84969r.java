package p768y8;

import android.content.ComponentName;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;

/* compiled from: PackageManagerHelper.java */
/* renamed from: y8.r */
/* loaded from: classes12.dex */
public class C84969r {

    /* renamed from: a */
    public static final String f349917a = AbstractC4957v.m23600i("PackageManagerHelper");

    /* renamed from: a */
    public static int m267234a(@NonNull Context context, @NonNull String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    /* renamed from: b */
    public static boolean m267235b(int i14, boolean z14) {
        return i14 == 0 ? z14 : i14 == 1;
    }

    /* renamed from: c */
    public static void m267236c(@NonNull Context context, @NonNull Class<?> cls, boolean z14) {
        try {
            if (z14 == m267235b(m267234a(context, cls.getName()), false)) {
                AbstractC4957v.m23598e().mo23601a(f349917a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z14 ? 1 : 2, 1);
            AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
            String str = f349917a;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(cls.getName());
            sb4.append(" ");
            sb4.append(z14 ? "enabled" : "disabled");
            abstractC4957vM23598e.mo23601a(str, sb4.toString());
        } catch (Exception e14) {
            AbstractC4957v abstractC4957vM23598e2 = AbstractC4957v.m23598e();
            String str2 = f349917a;
            StringBuilder sb5 = new StringBuilder();
            sb5.append(cls.getName());
            sb5.append("could not be ");
            sb5.append(z14 ? "enabled" : "disabled");
            abstractC4957vM23598e2.mo23602b(str2, sb5.toString(), e14);
        }
    }
}
