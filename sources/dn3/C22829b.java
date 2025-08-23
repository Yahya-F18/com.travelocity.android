package dn3;

import com.google.android.gms.internal.measurement.zzdi;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* renamed from: dn3.b */
/* loaded from: classes10.dex */
public final class C22829b extends ThreadPoolExecutor {
    public C22829b(FirebaseAnalytics firebaseAnalytics, int i14, int i15, long j14, TimeUnit timeUnit, BlockingQueue blockingQueue) {
        super(0, 1, 30L, timeUnit, blockingQueue);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        super.execute(zzdi.zza().zza(runnable));
    }
}
