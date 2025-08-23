package com.salesforce.marketingcloud.proximity;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.proximity.AbstractC20257e;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.proximity.d */
/* loaded from: classes11.dex */
class C20256d extends AbstractC20257e {

    /* renamed from: i */
    private final boolean f69323i;

    /* renamed from: j */
    private final JSONObject f69324j;

    public C20256d(boolean z14, JSONObject jSONObject) {
        this.f69323i = z14;
        this.f69324j = jSONObject;
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        c20051a.m57523d(this.f69323i);
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: b */
    public void mo58622b(List<C20255c> list) {
        C20144g.m57934d(AbstractC20257e.f69329h, "unmonitorBeaconRegions call ignored because of unsupported device.", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: c */
    public void mo58624c() {
        C20144g.m57934d(AbstractC20257e.f69329h, "stopMonitoringBeaconRegions() call ignored because of unsupported device.", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() {
        return this.f69324j;
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: a */
    public void mo58619a(List<C20255c> list) {
        C20144g.m57934d(AbstractC20257e.f69329h, "monitorBeaconRegions call ignored because of unsupported device.", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: b */
    public void mo58621b(@NonNull AbstractC20257e.a aVar) {
        C20144g.m57934d(AbstractC20257e.f69329h, "unregisterProximityEventListener(%s) call ignored because of unsupported device.", aVar != null ? aVar.getClass().getSimpleName() : "null");
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e
    /* renamed from: a */
    public void mo58618a(@NonNull AbstractC20257e.a aVar) {
        C20144g.m57934d(AbstractC20257e.f69329h, "registerProximityEventListener(%s) call ignored because of unsupported device.", aVar != null ? aVar.getClass().getSimpleName() : "null");
    }
}
