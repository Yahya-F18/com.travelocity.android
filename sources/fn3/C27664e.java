package fn3;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.p063eg.clickstream.serde.Key;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: fn3.e */
/* loaded from: classes10.dex */
public final class C27664e implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a */
    public final /* synthetic */ C27661b f101982a;

    public C27664e(C27661b c27661b) {
        this.f101982a = c27661b;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjt
    public final void onEvent(String str, String str2, Bundle bundle, long j14) {
        if (this.f101982a.f101969a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(Key.EVENTS, C27662c.m82239c(str2));
            this.f101982a.f101970b.mo75066a(2, bundle2);
        }
    }
}
