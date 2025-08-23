package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.C19363i0;
import com.google.firebase.messaging.C19370m;
import java.util.concurrent.ExecutionException;

/* loaded from: classes10.dex */
public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {
    private static final String TAG = "FirebaseMessaging";

    private static Intent createServiceIntent(@NonNull Context context, @NonNull String str, @NonNull Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    public int onMessageReceive(@NonNull Context context, @NonNull CloudMessage cloudMessage) {
        try {
            return ((Integer) Tasks.await(new C19370m(context).m53574g(cloudMessage.getIntent()))).intValue();
        } catch (InterruptedException | ExecutionException e14) {
            Log.e(TAG, "Failed to send message to service.", e14);
            return TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    public void onNotificationDismissed(@NonNull Context context, @NonNull Bundle bundle) {
        Intent intentCreateServiceIntent = createServiceIntent(context, CloudMessagingReceiver.IntentActionKeys.NOTIFICATION_DISMISS, bundle);
        if (C19363i0.m53504D(intentCreateServiceIntent)) {
            C19363i0.m53527v(intentCreateServiceIntent);
        }
    }
}
