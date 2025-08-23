package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p007a5.AbstractC0241a;

/* compiled from: com.google.android.gms:play-services-auth@@21.3.0 */
/* loaded from: classes10.dex */
public final class zbc extends AbstractC0241a implements SignInConnectionListener {
    private final Semaphore zba;
    private final Set zbb;

    public zbc(Context context, Set set) {
        super(context);
        this.zba = new Semaphore(0);
        this.zbb = set;
    }

    @Override // p007a5.AbstractC0241a
    public final /* bridge */ /* synthetic */ Object loadInBackground() throws InterruptedException {
        Iterator it = this.zbb.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            if (((GoogleApiClient) it.next()).maybeSignIn(this)) {
                i14++;
            }
        }
        try {
            this.zba.tryAcquire(i14, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e14) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e14);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.SignInConnectionListener
    public final void onComplete() {
        this.zba.release();
    }

    @Override // p007a5.C0242b
    public final void onStartLoading() {
        this.zba.drainPermits();
        forceLoad();
    }
}
