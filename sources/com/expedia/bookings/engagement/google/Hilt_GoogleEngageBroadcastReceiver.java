package com.expedia.bookings.engagement.google;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import ur3.C76318e;
import xr3.C83897f;

/* loaded from: classes4.dex */
public abstract class Hilt_GoogleEngageBroadcastReceiver extends BaseReceiver {
    private volatile boolean injected = false;
    private final Object injectedLock = new Object();

    public void inject(Context context) {
        if (this.injected) {
            return;
        }
        synchronized (this.injectedLock) {
            try {
                if (!this.injected) {
                    ((GoogleEngageBroadcastReceiver_GeneratedInjector) C76318e.m239065a(context)).injectGoogleEngageBroadcastReceiver((GoogleEngageBroadcastReceiver) C83897f.m264099a(this));
                    this.injected = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        inject(context);
        super.onReceive(context, intent);
    }
}
