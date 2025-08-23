package com.salesforce.marketingcloud.messages.push;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCService;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.util.C20354j;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class MCFirebaseMessagingService extends FirebaseMessagingService {

    /* renamed from: a */
    private static final String f69241a = C20144g.m57918a("MCFirebaseMessagingService");

    /* renamed from: a */
    public static void m58550a(RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            C20144g.m57937e(f69241a, "RemoteMessage was null.", new Object[0]);
            return;
        }
        String str = (remoteMessage.getData() == null || !remoteMessage.getData().containsKey(NotificationMessage.NOTIF_KEY_ID)) ? "Unknown Message" : remoteMessage.getData().get(NotificationMessage.NOTIF_KEY_ID);
        String str2 = f69241a;
        C20144g.m57934d(str2, "onMessageReceived() for MessageID: '%s'", str);
        MarketingCloudSdk marketingCloudSdkM58548a = m58548a();
        if (marketingCloudSdkM58548a == null) {
            C20144g.m57937e(str2, "Marketing Cloud SDK init failed.  Push message ignored.", new Object[0]);
        } else {
            marketingCloudSdkM58548a.getPushMessageManager().handleMessage(remoteMessage);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        C20144g.m57934d(f69241a, "onMessageReceived()", new Object[0]);
        m58550a(remoteMessage);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        m58549a(this);
    }

    /* renamed from: a */
    public static void m58549a(@NonNull Context context) {
        MarketingCloudSdk marketingCloudSdkM58548a = m58548a();
        if (marketingCloudSdkM58548a == null) {
            C20144g.m57937e(f69241a, "Marketing Cloud SDK init failed.  Unable to update push token.", new Object[0]);
            return;
        }
        String strSenderId = marketingCloudSdkM58548a.getMarketingCloudConfig().senderId();
        if (strSenderId != null) {
            MCService.m57537b(context, strSenderId);
        } else {
            C20144g.m57923a(f69241a, "Received new token intent but senderId was not set.", new Object[0]);
        }
    }

    /* renamed from: a */
    private static MarketingCloudSdk m58548a() {
        if (C20354j.m59077a(ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN, 50L) && MarketingCloudSdk.getInstance() != null) {
            return MarketingCloudSdk.getInstance();
        }
        C20144g.m57937e(f69241a, "MarketingCloudSdk#init must be called in your application's onCreate", new Object[0]);
        return null;
    }
}
