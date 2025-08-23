package en3;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzed;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.C19305b;
import com.google.firebase.FirebaseApp;
import do3.C22837a;
import do3.InterfaceC22838b;
import do3.InterfaceC22840d;
import en3.InterfaceC25292a;
import fn3.C27661b;
import fn3.C27662c;
import fn3.C27663d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: en3.b */
/* loaded from: classes10.dex */
public class C25293b implements InterfaceC25292a {

    /* renamed from: c */
    public static volatile InterfaceC25292a f91195c;

    /* renamed from: a */
    public final AppMeasurementSdk f91196a;

    /* renamed from: b */
    public final Map<String, Object> f91197b;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
    /* renamed from: en3.b$a */
    public class a implements InterfaceC25292a.a {

        /* renamed from: a */
        public final /* synthetic */ String f91198a;

        /* renamed from: b */
        public final /* synthetic */ C25293b f91199b;

        public a(C25293b c25293b, String str) {
            this.f91198a = str;
            this.f91199b = c25293b;
        }
    }

    public C25293b(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f91196a = appMeasurementSdk;
        this.f91197b = new ConcurrentHashMap();
    }

    @NonNull
    @KeepForSdk
    /* renamed from: h */
    public static InterfaceC25292a m75067h(@NonNull FirebaseApp firebaseApp, @NonNull Context context, @NonNull InterfaceC22840d interfaceC22840d) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(interfaceC22840d);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f91195c == null) {
            synchronized (C25293b.class) {
                try {
                    if (f91195c == null) {
                        Bundle bundle = new Bundle(1);
                        if (firebaseApp.m53262v()) {
                            interfaceC22840d.mo66904a(C19305b.class, new Executor() { // from class: en3.d
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new InterfaceC22838b() { // from class: en3.c
                                @Override // do3.InterfaceC22838b
                                /* renamed from: a */
                                public final void mo53435a(C22837a c22837a) {
                                    C25293b.m75068i(c22837a);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", firebaseApp.m53261u());
                        }
                        f91195c = new C25293b(zzed.zza(context, (String) null, (String) null, (String) null, bundle).zzb());
                    }
                } finally {
                }
            }
        }
        return f91195c;
    }

    /* renamed from: i */
    public static /* synthetic */ void m75068i(C22837a c22837a) {
        boolean z14 = ((C19305b) c22837a.m66902a()).f63827a;
        synchronized (C25293b.class) {
            ((C25293b) Preconditions.checkNotNull(f91195c)).f91196a.zza(z14);
        }
    }

    @Override // en3.InterfaceC25292a
    @KeepForSdk
    /* renamed from: a */
    public void mo75059a(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (C27662c.m82246j(str) && C27662c.m82241e(str2, bundle) && C27662c.m82244h(str, str2, bundle)) {
            C27662c.m82240d(str, str2, bundle);
            this.f91196a.logEvent(str, str2, bundle);
        }
    }

    @Override // en3.InterfaceC25292a
    @KeepForSdk
    /* renamed from: b */
    public void mo75060b(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        if (C27662c.m82246j(str) && C27662c.m82242f(str, str2)) {
            this.f91196a.setUserProperty(str, str2, obj);
        }
    }

    @Override // en3.InterfaceC25292a
    @KeepForSdk
    /* renamed from: c */
    public int mo75061c(@NonNull String str) {
        return this.f91196a.getMaxUserProperties(str);
    }

    @Override // en3.InterfaceC25292a
    @KeepForSdk
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (str2 == null || C27662c.m82241e(str2, bundle)) {
            this.f91196a.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    @Override // en3.InterfaceC25292a
    @NonNull
    @KeepForSdk
    /* renamed from: d */
    public List<InterfaceC25292a.c> mo75062d(@NonNull String str, @NonNull String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.f91196a.getConditionalUserProperties(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(C27662c.m82238b(it.next()));
        }
        return arrayList;
    }

    @Override // en3.InterfaceC25292a
    @KeepForSdk
    /* renamed from: e */
    public void mo75063e(@NonNull InterfaceC25292a.c cVar) {
        if (C27662c.m82243g(cVar)) {
            this.f91196a.setConditionalUserProperty(C27662c.m82237a(cVar));
        }
    }

    @Override // en3.InterfaceC25292a
    @NonNull
    @KeepForSdk
    /* renamed from: f */
    public InterfaceC25292a.a mo75064f(@NonNull String str, @NonNull InterfaceC25292a.b bVar) {
        Preconditions.checkNotNull(bVar);
        if (!C27662c.m82246j(str) || m75069j(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f91196a;
        Object c27661b = AppMeasurement.FIAM_ORIGIN.equals(str) ? new C27661b(appMeasurementSdk, bVar) : "clx".equals(str) ? new C27663d(appMeasurementSdk, bVar) : null;
        if (c27661b == null) {
            return null;
        }
        this.f91197b.put(str, c27661b);
        return new a(this, str);
    }

    @Override // en3.InterfaceC25292a
    @NonNull
    @KeepForSdk
    /* renamed from: g */
    public Map<String, Object> mo75065g(boolean z14) {
        return this.f91196a.getUserProperties(null, null, z14);
    }

    /* renamed from: j */
    public final boolean m75069j(@NonNull String str) {
        return (str.isEmpty() || !this.f91197b.containsKey(str) || this.f91197b.get(str) == null) ? false : true;
    }
}
