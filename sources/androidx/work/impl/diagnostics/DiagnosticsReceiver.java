package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4905h0;
import androidx.work.AbstractC4957v;
import androidx.work.C4960y;
import androidx.work.impl.workers.DiagnosticsWorker;

/* loaded from: classes12.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String TAG = AbstractC4957v.m23600i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC4957v.m23598e().mo23601a(TAG, "Requesting diagnostics");
        try {
            AbstractC4905h0.m23405j(context).m23412e(C4960y.m23612e(DiagnosticsWorker.class));
        } catch (IllegalStateException e14) {
            AbstractC4957v.m23598e().mo23604d(TAG, "WorkManager is not initialized", e14);
        }
    }
}
