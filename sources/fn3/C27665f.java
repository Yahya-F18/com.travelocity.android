package fn3;

import android.os.Bundle;
import com.expedia.cars.utils.Navigation;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: fn3.f */
/* loaded from: classes10.dex */
public final class C27665f implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a */
    public final /* synthetic */ C27663d f101983a;

    public C27665f(C27663d c27663d) {
        this.f101983a = c27663d;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjt
    public final void onEvent(String str, String str2, Bundle bundle, long j14) {
        if (str == null || !C27662c.m82245i(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j14);
        bundle2.putBundle(Navigation.CAR_SEARCH_PARAMS, bundle);
        this.f101983a.f101979a.mo75066a(3, bundle2);
    }
}
