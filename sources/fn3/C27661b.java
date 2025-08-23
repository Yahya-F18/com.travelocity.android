package fn3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import en3.InterfaceC25292a;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: fn3.b */
/* loaded from: classes10.dex */
public final class C27661b {

    /* renamed from: a */
    public Set<String> f101969a;

    /* renamed from: b */
    public InterfaceC25292a.b f101970b;

    /* renamed from: c */
    public AppMeasurementSdk f101971c;

    /* renamed from: d */
    public C27664e f101972d;

    public C27661b(AppMeasurementSdk appMeasurementSdk, InterfaceC25292a.b bVar) {
        this.f101970b = bVar;
        this.f101971c = appMeasurementSdk;
        C27664e c27664e = new C27664e(this);
        this.f101972d = c27664e;
        this.f101971c.registerOnMeasurementEventListener(c27664e);
        this.f101969a = new HashSet();
    }
}
