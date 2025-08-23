package p316ib;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import p430mb.C46543a;
import p430mb.C46544b;
import p533qb.AbstractC62174d;
import p533qb.AbstractC62179i;
import p668vb.AbstractC77524b;
import sb.AbstractC68137a;

/* renamed from: ib.e */
/* loaded from: classes12.dex */
public class C33979e {

    /* renamed from: a */
    public static C33977c f128913a;

    /* renamed from: a */
    public static C33975a m101131a(FragmentActivity fragmentActivity) {
        C33977c c33977c = f128913a;
        Boolean bool = Boolean.FALSE;
        C46544b c46544b = C46543a.m146647b().f187016i;
        if (c46544b != null) {
            c46544b.m146650a();
        }
        C33975a c33975a = new C33975a();
        c33975a.m101094a(c33977c, fragmentActivity, bool);
        return c33975a;
    }

    /* renamed from: b */
    public static void m101132b(@NonNull C33977c c33977c, @NonNull Application application) {
        f128913a = c33977c;
        Context applicationContext = application.getApplicationContext();
        if (AbstractC77524b.f316096a == null) {
            AbstractC77524b.f316096a = applicationContext.getSharedPreferences("ArkoseLabsSDK", 0);
        }
        if (c33977c.m101113c() != null) {
            Application application2 = AbstractC62174d.f247480a;
            String strM101111a = c33977c.m101111a();
            Intrinsics.checkNotNullParameter(application, "application");
            AbstractC62174d.f247480a = application;
            String str = AbstractC62179i.f247488a;
            String debugUrl = AbstractC68137a.m213837a(strM101111a);
            Intrinsics.checkNotNullParameter(debugUrl, "debugUrl");
            AbstractC62179i.f247488a = debugUrl;
        }
        C46543a.m146647b().m146649c(application);
    }

    /* renamed from: c */
    public static C33975a m101133c(@NonNull FragmentActivity fragmentActivity) {
        C33977c c33977c = f128913a;
        Boolean bool = Boolean.TRUE;
        C46544b c46544b = C46543a.m146647b().f187016i;
        if (c46544b != null) {
            c46544b.m146650a();
        }
        C33975a c33975a = new C33975a();
        c33975a.m101094a(c33977c, fragmentActivity, bool);
        return c33975a;
    }
}
