package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import al3.C1344a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import pk3.AbstractC60512p;
import pk3.C60517u;

/* loaded from: classes10.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i14 = intent.getExtras().getInt("attemptNumber");
        C60517u.m189062f(context);
        AbstractC60512p.a aVarMo189026d = AbstractC60512p.m189054a().mo189024b(queryParameter).mo189026d(C1344a.m4317b(iIntValue));
        if (queryParameter2 != null) {
            aVarMo189026d.mo189025c(Base64.decode(queryParameter2, 0));
        }
        C60517u.m189060c().m189064e().m252378m(aVarMo189026d.mo189023a(), i14, new Runnable() { // from class: wk3.a
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m49523a();
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m49523a() {
    }
}
