package com.expedia.bookings.androidcommon.receiver;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p036b5.C6015a;

/* loaded from: classes3.dex */
public class ActivityKillReceiver extends BaseReceiver {
    public static final String BROADCAST_KILL_ACTIVITY_INTENT = "com.expedia.bookings.activity.KILL";
    private Activity mActivity;

    public ActivityKillReceiver(Activity activity) {
        this.mActivity = activity;
    }

    public void onCreate() {
        C6015a.m26802b(this.mActivity).m26804c(this, new IntentFilter(BROADCAST_KILL_ACTIVITY_INTENT));
    }

    public void onDestroy() {
        C6015a.m26802b(this.mActivity).m26806e(this);
    }

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (BROADCAST_KILL_ACTIVITY_INTENT.equals(intent.getAction())) {
            this.mActivity.finish();
        }
    }
}
