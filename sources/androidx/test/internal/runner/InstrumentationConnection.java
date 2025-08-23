package androidx.test.internal.runner;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Messenger;
import android.util.Log;
import androidx.test.internal.util.LogUtil;
import androidx.test.internal.util.ParcelableIBinder;

/* loaded from: classes12.dex */
public class InstrumentationConnection {

    public class MessengerReceiver extends BroadcastReceiver {
        final /* synthetic */ InstrumentationConnection this$0;

        public MessengerReceiver(InstrumentationConnection instrumentationConnection) {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LogUtil.m22922d("InstrConnection", "Broadcast received", new Object[0]);
            Bundle bundleExtra = intent.getBundleExtra("new_instrumentation_binder");
            if (bundleExtra == null) {
                Log.w("InstrConnection", "Broadcast intent doesn't contain any extras, ignoring it..");
                return;
            }
            ParcelableIBinder parcelableIBinder = (ParcelableIBinder) bundleExtra.getParcelable("new_instrumentation_binder");
            if (parcelableIBinder == null) {
                return;
            }
            new Messenger(parcelableIBinder.m22924a());
            throw null;
        }
    }
}
