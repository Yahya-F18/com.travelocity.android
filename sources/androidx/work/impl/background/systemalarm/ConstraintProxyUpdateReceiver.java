package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import p567r8.C63848p0;
import p768y8.C84969r;

/* loaded from: classes12.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    static final String ACTION = "androidx.work.impl.background.systemalarm.UpdateProxies";
    static final String KEY_BATTERY_CHARGING_PROXY_ENABLED = "KEY_BATTERY_CHARGING_PROXY_ENABLED";
    static final String KEY_BATTERY_NOT_LOW_PROXY_ENABLED = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";
    static final String KEY_NETWORK_STATE_PROXY_ENABLED = "KEY_NETWORK_STATE_PROXY_ENABLED";
    static final String KEY_STORAGE_NOT_LOW_PROXY_ENABLED = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";
    static final String TAG = AbstractC4957v.m23600i("ConstrntProxyUpdtRecvr");

    /* renamed from: androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$a */
    public class RunnableC4911a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Intent f26911d;

        /* renamed from: e */
        public final /* synthetic */ Context f26912e;

        /* renamed from: f */
        public final /* synthetic */ BroadcastReceiver.PendingResult f26913f;

        public RunnableC4911a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f26911d = intent;
            this.f26912e = context;
            this.f26913f = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f26911d.getBooleanExtra(ConstraintProxyUpdateReceiver.KEY_BATTERY_NOT_LOW_PROXY_ENABLED, false);
                boolean booleanExtra2 = this.f26911d.getBooleanExtra(ConstraintProxyUpdateReceiver.KEY_BATTERY_CHARGING_PROXY_ENABLED, false);
                boolean booleanExtra3 = this.f26911d.getBooleanExtra(ConstraintProxyUpdateReceiver.KEY_STORAGE_NOT_LOW_PROXY_ENABLED, false);
                boolean booleanExtra4 = this.f26911d.getBooleanExtra(ConstraintProxyUpdateReceiver.KEY_NETWORK_STATE_PROXY_ENABLED, false);
                AbstractC4957v.m23598e().mo23601a(ConstraintProxyUpdateReceiver.TAG, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                C84969r.m267236c(this.f26912e, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                C84969r.m267236c(this.f26912e, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                C84969r.m267236c(this.f26912e, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                C84969r.m267236c(this.f26912e, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f26913f.finish();
            }
        }
    }

    @NonNull
    public static Intent newConstraintProxyUpdateIntent(@NonNull Context context, boolean z14, boolean z15, boolean z16, boolean z17) {
        Intent intent = new Intent(ACTION);
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra(KEY_BATTERY_NOT_LOW_PROXY_ENABLED, z14).putExtra(KEY_BATTERY_CHARGING_PROXY_ENABLED, z15).putExtra(KEY_STORAGE_NOT_LOW_PROXY_ENABLED, z16).putExtra(KEY_NETWORK_STATE_PROXY_ENABLED, z17);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (ACTION.equals(action)) {
            C63848p0.m198601t(context).m198615z().m953b(new RunnableC4911a(intent, context, goAsync()));
            return;
        }
        AbstractC4957v.m23598e().mo23601a(TAG, "Ignoring unknown action " + action);
    }
}
