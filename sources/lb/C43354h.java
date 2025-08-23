package lb;

import android.content.Context;
import android.provider.Settings;
import java.util.ArrayList;

/* renamed from: lb.h */
/* loaded from: classes12.dex */
public final class C43354h implements InterfaceC43353g0 {

    /* renamed from: a */
    public final Context f173389a;

    public C43354h(Context context) {
        this.f173389a = context;
    }

    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C43351f0("mobile_sdk__keyboard", Boolean.valueOf(this.f173389a.getResources().getConfiguration().keyboard != 1)));
        arrayList.add(new C43351f0("mobile_sdk__adb_enabled", Integer.valueOf(Settings.Global.getInt(this.f173389a.getContentResolver(), "adb_enabled", 0))));
        return arrayList;
    }
}
