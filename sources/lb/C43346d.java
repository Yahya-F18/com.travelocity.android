package lb;

import android.content.Context;
import android.content.pm.Signature;
import java.util.ArrayList;
import p668vb.C77523a;

/* renamed from: lb.d */
/* loaded from: classes12.dex */
public final class C43346d extends AbstractC43350f implements InterfaceC43353g0 {

    /* renamed from: b */
    public final Context f173375b;

    public C43346d(Context context) {
        this.f173375b = context;
    }

    @Override // lb.InterfaceC43353g0
    /* renamed from: a */
    public final ArrayList mo136749a() {
        ArrayList arrayList = new ArrayList();
        C77523a.f316094b.m243260b(4, "AppInformation", "Collecting signals", new Throwable[0]);
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__app_id", new InterfaceC43348e() { // from class: lb.a
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173369a.m136750c();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__app_version", new InterfaceC43348e() { // from class: lb.b
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173371a.m136752e();
            }
        });
        AbstractC43350f.m136760b(arrayList, "mobile_sdk__app_signing_credential", new InterfaceC43348e() { // from class: lb.c
            @Override // lb.InterfaceC43348e
            public final Object value() {
                return this.f173373a.m136751d();
            }
        });
        return arrayList;
    }

    /* renamed from: c */
    public final String m136750c() {
        return this.f173375b.getPackageManager().getPackageInfo(this.f173375b.getPackageName(), 0).packageName;
    }

    /* renamed from: d */
    public final String m136751d() {
        StringBuilder sb4 = new StringBuilder();
        for (Signature signature : this.f173375b.getPackageManager().getPackageInfo(this.f173375b.getPackageName(), 64).signatures) {
            sb4.append(new String(signature.toByteArray()));
        }
        return AbstractC43350f.m136759a(sb4.toString());
    }

    /* renamed from: e */
    public final String m136752e() {
        return this.f173375b.getPackageManager().getPackageInfo(this.f173375b.getPackageName(), 0).versionName;
    }
}
