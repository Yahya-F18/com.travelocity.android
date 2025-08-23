package ln3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kn3.C40948g;

/* compiled from: BlockingAnalyticsEventLogger.java */
/* renamed from: ln3.c */
/* loaded from: classes10.dex */
public class C44431c implements InterfaceC44430b, InterfaceC44429a {

    /* renamed from: a */
    public final C44433e f178336a;

    /* renamed from: b */
    public final int f178337b;

    /* renamed from: c */
    public final TimeUnit f178338c;

    /* renamed from: e */
    public CountDownLatch f178340e;

    /* renamed from: d */
    public final Object f178339d = new Object();

    /* renamed from: f */
    public boolean f178341f = false;

    public C44431c(@NonNull C44433e c44433e, int i14, TimeUnit timeUnit) {
        this.f178336a = c44433e;
        this.f178337b = i14;
        this.f178338c = timeUnit;
    }

    @Override // ln3.InterfaceC44430b
    /* renamed from: b */
    public void mo139882b(@NonNull String str, @NonNull Bundle bundle) {
        CountDownLatch countDownLatch = this.f178340e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    @Override // ln3.InterfaceC44429a
    public void logEvent(@NonNull String str, Bundle bundle) {
        synchronized (this.f178339d) {
            try {
                C40948g.m122788f().m122796i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f178340e = new CountDownLatch(1);
                this.f178341f = false;
                this.f178336a.logEvent(str, bundle);
                C40948g.m122788f().m122796i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f178340e.await(this.f178337b, this.f178338c)) {
                        this.f178341f = true;
                        C40948g.m122788f().m122796i("App exception callback received from Analytics listener.");
                    } else {
                        C40948g.m122788f().m122798k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    C40948g.m122788f().m122792d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f178340e = null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
