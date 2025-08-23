package com.salesforce.marketingcloud.location;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.location.a */
/* loaded from: classes11.dex */
final class C20171a extends AbstractC20176f {

    /* renamed from: q */
    private final JSONObject f68844q;

    /* renamed from: r */
    private final Boolean f68845r;

    /* renamed from: s */
    private final Exception f68846s;

    /* renamed from: t */
    private final boolean f68847t;

    /* renamed from: u */
    private final boolean f68848u;

    public C20171a(MarketingCloudConfig marketingCloudConfig, Boolean bool, boolean z14, Exception exc) {
        this.f68847t = marketingCloudConfig.geofencingEnabled();
        this.f68848u = marketingCloudConfig.proximityEnabled();
        this.f68845r = bool;
        this.f68846s = exc;
        this.f68844q = AbstractC20176f.m58217a(marketingCloudConfig, bool, z14, exc);
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        if (!this.f68847t && !this.f68848u) {
            c20051a.m57520b(false);
            return;
        }
        c20051a.m57520b(true);
        Exception exc = this.f68846s;
        if (exc == null) {
            Boolean bool = this.f68845r;
            if (bool == null || bool.booleanValue()) {
                return;
            }
            c20051a.m57517a(AbstractC20176f.f68866e);
            return;
        }
        String message = exc.getMessage();
        if (message != null) {
            c20051a.m57517a(message);
        }
        Exception exc2 = this.f68846s;
        if (exc2 instanceof C20177g) {
            c20051a.m57515a(((C20177g) exc2).m58219a());
        }
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: b */
    public void mo58185b() {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. unmonitorAllGeofences ignored", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() {
        return this.f68844q;
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58184a(C20172b... c20172bArr) {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. monitorGeofences ignored", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: b */
    public void mo58186b(InterfaceC20173c interfaceC20173c) {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. unregisterForGeofenceRegionEvents ignored", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58181a(InterfaceC20173c interfaceC20173c) {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. registerForGeofenceRegionEvents ignored", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: b */
    public void mo58187b(InterfaceC20175e interfaceC20175e) {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. unregisterForLocationUpdate ignored", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58182a(InterfaceC20175e interfaceC20175e) {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. registerForLocationUpdate ignored", new Object[0]);
    }

    @Override // com.salesforce.marketingcloud.location.AbstractC20176f
    /* renamed from: a */
    public void mo58183a(List<String> list) {
        C20144g.m57937e(AbstractC20176f.f68869h, "LocationManager unavailable. unmonitorGeofences ignored", new Object[0]);
    }
}
