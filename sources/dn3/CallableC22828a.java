package dn3;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: dn3.a */
/* loaded from: classes10.dex */
public final class CallableC22828a implements Callable<String> {

    /* renamed from: d */
    public final /* synthetic */ FirebaseAnalytics f79061d;

    public CallableC22828a(FirebaseAnalytics firebaseAnalytics) {
        this.f79061d = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.f79061d.f63813a.zze();
    }
}
