package com.salesforce.marketingcloud.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.room.AbstractC4758x;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.concurrent.TimeUnit;
import p005a3.C0149a;

/* loaded from: classes11.dex */
public class NotificationOpenActivity extends FragmentActivity {

    /* renamed from: b */
    private static final String f69271b = C20144g.m57918a("NotificationOpenActivity");

    /* renamed from: a */
    private BroadcastReceiver f69272a;

    /* renamed from: com.salesforce.marketingcloud.notifications.NotificationOpenActivity$a */
    public class C20249a extends BroadcastReceiver {
        public C20249a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            NotificationOpenActivity.this.m58579a();
        }
    }

    @NonNull
    /* renamed from: a */
    public static Intent m58577a(@NonNull Context context, @NonNull Bundle bundle) {
        return new Intent(context, (Class<?>) NotificationOpenActivity.class).setAction(NotificationManager.ACTION_NOTIFICATION_CLICKED).putExtras(bundle).setFlags(8388608);
    }

    /* renamed from: b */
    private void m58578b(Context context, Bundle bundle) {
        context.sendBroadcast(new Intent(C20250a.f69274n).putExtras(bundle).setPackage(context.getPackageName()));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null) {
            m58579a();
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(C20250a.f69275o);
        intentFilter.setPriority(AbstractC4758x.MAX_BIND_PARAMETER_CNT);
        C20249a c20249a = new C20249a();
        this.f69272a = c20249a;
        C0149a.registerReceiver(this, c20249a, intentFilter, 4);
        PowerManager.WakeLock wakeLockNewWakeLock = null;
        try {
            try {
                PowerManager powerManager = (PowerManager) getSystemService("power");
                String str = f69271b;
                wakeLockNewWakeLock = powerManager.newWakeLock(1, str);
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(TimeUnit.SECONDS.toMillis(30L));
                if (!C20354j.m59077a(500L, 50L) || MarketingCloudSdk.getInstance() == null) {
                    C20144g.m57937e(str, "MarketingCloudSdk#init must be called in your application's onCreate", new Object[0]);
                } else if (NotificationManager.ACTION_NOTIFICATION_CLICKED.equals(getIntent().getAction())) {
                    m58578b(getApplicationContext(), getIntent().getExtras());
                }
                if (!wakeLockNewWakeLock.isHeld()) {
                    return;
                }
            } catch (Exception e14) {
                C20144g.m57928b(f69271b, e14, "Encountered exception while handling action: %s", getIntent().getAction());
                if (0 == 0 || !wakeLockNewWakeLock.isHeld()) {
                    return;
                }
            }
            try {
                wakeLockNewWakeLock.release();
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            if (0 != 0 && wakeLockNewWakeLock.isHeld()) {
                try {
                    wakeLockNewWakeLock.release();
                } catch (Exception unused2) {
                }
            }
            throw th4;
        }
    }

    /* renamed from: a */
    public void m58579a() {
        BroadcastReceiver broadcastReceiver = this.f69272a;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
                C20144g.m57937e(f69271b, "com.salesforce.marketingcloud.notifications.open.RECEIVED Receiver is not registered.", new Object[0]);
            }
        }
        if (isFinishing()) {
            return;
        }
        finish();
    }
}
