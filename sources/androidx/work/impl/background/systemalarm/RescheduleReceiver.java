package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.AbstractC4957v;
import p567r8.C63848p0;

/* loaded from: classes12.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    private static final String TAG = AbstractC4957v.m23600i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC4957v.m23598e().mo23601a(TAG, "Received intent " + intent);
        try {
            C63848p0.m198601t(context).m198604C(goAsync());
        } catch (IllegalStateException e14) {
            AbstractC4957v.m23598e().mo23604d(TAG, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e14);
        }
    }
}
