package lb;

import android.content.Context;
import android.provider.Settings;
import java.util.ArrayList;
import p668vb.C77523a;

/* renamed from: lb.x */
/* loaded from: classes12.dex */
public final class C43376x extends AbstractC43350f implements InterfaceC43353g0 {

    /* renamed from: b */
    public final Context f173406b;

    public C43376x(Context context) {
        this.f173406b = context;
    }

    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "IdInformation", "Collecting signals", new Throwable[0]);
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__id_for_vendor", new InterfaceC43348e() { // from class: lb.w
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173405a.m136778c();
            }
        });
        return arrayList;
    }

    /* renamed from: c */
    public final String m136778c() {
        return Settings.Secure.getString(this.f173406b.getContentResolver(), "android_id");
    }
}
