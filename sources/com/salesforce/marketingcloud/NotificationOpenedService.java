package com.salesforce.marketingcloud;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.notifications.C20250a;
import com.salesforce.marketingcloud.notifications.NotificationManager;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class NotificationOpenedService extends IntentService {

    /* renamed from: a */
    private static final String f68177a = C20144g.m57918a("NotificationOpenedService");

    public NotificationOpenedService() {
        super(f68177a);
    }

    /* renamed from: a */
    private static void m57560a(Context context, Bundle bundle) {
        context.sendBroadcast(new Intent(C20250a.f69274n).putExtras(bundle).setPackage(context.getPackageName()));
    }

    @NonNull
    /* renamed from: b */
    public static Intent m57561b(@NonNull Context context, @NonNull Bundle bundle) {
        return new Intent(context, (Class<?>) NotificationOpenedService.class).setAction(NotificationManager.ACTION_NOTIFICATION_CLICKED).putExtras(bundle);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = null;
        try {
            try {
                PowerManager powerManager = (PowerManager) getSystemService("power");
                String str = f68177a;
                wakeLockNewWakeLock = powerManager.newWakeLock(1, str);
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(TimeUnit.SECONDS.toMillis(30L));
                if (!C20354j.m59077a(500L, 50L) || MarketingCloudSdk.getInstance() == null) {
                    C20144g.m57937e(str, "MarketingCloudSdk#init must be called in your application's onCreate", new Object[0]);
                } else if (NotificationManager.ACTION_NOTIFICATION_CLICKED.equals(intent.getAction())) {
                    m57560a(getApplicationContext(), intent.getExtras());
                }
                if (!wakeLockNewWakeLock.isHeld()) {
                    return;
                }
            } catch (Throwable th4) {
                if (0 != 0 && wakeLockNewWakeLock.isHeld()) {
                    try {
                        wakeLockNewWakeLock.release();
                    } catch (Exception unused) {
                    }
                }
                throw th4;
            }
        } catch (Exception e14) {
            C20144g.m57928b(f68177a, e14, "Encountered exception while handling action: %s", intent.getAction());
            if (0 == 0 || !wakeLockNewWakeLock.isHeld()) {
                return;
            }
        }
        try {
            wakeLockNewWakeLock.release();
        } catch (Exception unused2) {
        }
    }
}
