package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.marketing.salesforce.notificationStrategies.PriceAlertsNotificationStrategy;
import ur3.C76318e;
import xr3.C83897f;

/* renamed from: com.expedia.bookings.marketing.salesforce.notificationStrategies.Hilt_PriceAlertsNotificationStrategy_NotificationActionTrackingReceiver */
/* loaded from: classes4.dex */
public abstract class AbstractC11993x8097f1be extends BaseReceiver {
    private volatile boolean injected = false;
    private final Object injectedLock = new Object();

    public void inject(Context context) {
        if (this.injected) {
            return;
        }
        synchronized (this.injectedLock) {
            try {
                if (!this.injected) {
                    ((InterfaceC11994xe452196c) C76318e.m239065a(context)).mo39808xecef9579((PriceAlertsNotificationStrategy.NotificationActionTrackingReceiver) C83897f.m264099a(this));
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
