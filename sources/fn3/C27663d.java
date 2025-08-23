package fn3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import en3.InterfaceC25292a;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: fn3.d */
/* loaded from: classes10.dex */
public final class C27663d {

    /* renamed from: a */
    public InterfaceC25292a.b f101979a;

    /* renamed from: b */
    public AppMeasurementSdk f101980b;

    /* renamed from: c */
    public C27665f f101981c;

    public C27663d(AppMeasurementSdk appMeasurementSdk, InterfaceC25292a.b bVar) {
        this.f101979a = bVar;
        this.f101980b = appMeasurementSdk;
        C27665f c27665f = new C27665f(this);
        this.f101981c = c27665f;
        this.f101980b.registerOnMeasurementEventListener(c27665f);
    }
}
