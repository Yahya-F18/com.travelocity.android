package com.salesforce.marketingcloud.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.app.C3743m;
import com.google.firebase.messaging.RemoteMessage;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.NotificationOpenedService;
import com.salesforce.marketingcloud.internal.C20159h;
import com.salesforce.marketingcloud.internal.C20160i;
import com.salesforce.marketingcloud.util.C20354j;

/* loaded from: classes11.dex */
public abstract class NotificationManager {

    @NonNull
    @MCKeep
    public static final String ACTION_NOTIFICATION_CLICKED = "com.salesforce.marketingcloud.NOTIFICATION_CLICKED";

    @NonNull
    @MCKeep
    public static final String DEFAULT_CHANNEL_ID = "com.salesforce.marketingcloud.DEFAULT_CHANNEL";

    @NonNull
    @MCKeep
    public static final String DEFAULT_FOREGROUND_CHANNEL_ID = "com.salesforce.marketingcloud.DEFAULT_FOREGROUND_CHANNEL";

    /* renamed from: d */
    static final String f69268d = C20144g.m57918a("NotificationManager");

    /* renamed from: e */
    @NonNull
    private static final String f69269e = "com.salesforce.marketingcloud.notifications.EXTRA_MESSAGE";

    @MCKeep
    public interface NotificationBuilder {
        @NonNull
        C3743m.e setupNotificationBuilder(@NonNull Context context, @NonNull NotificationMessage notificationMessage);
    }

    @MCKeep
    public interface NotificationChannelIdProvider {
        @NonNull
        String getNotificationChannelId(@NonNull Context context, @NonNull NotificationMessage notificationMessage);
    }

    @MCKeep
    public interface NotificationLaunchIntentProvider {
        PendingIntent getNotificationPendingIntent(@NonNull Context context, @NonNull NotificationMessage notificationMessage);
    }

    @MCKeep
    public interface NotificationMessageDisplayedListener {
        void onNotificationMessageDisplayed(@NonNull NotificationMessage notificationMessage);
    }

    @MCKeep
    public interface ShouldShowNotificationListener {
        boolean shouldShowNotification(@NonNull NotificationMessage notificationMessage);
    }

    @NonNull
    /* renamed from: a */
    public static Intent m58569a(@NonNull Intent intent, @NonNull NotificationMessage notificationMessage) {
        return intent.putExtra(f69269e, C20160i.m58106a(notificationMessage));
    }

    @MCKeep
    public static void cancelNotificationMessage(@NonNull Context context, @NonNull NotificationMessage notificationMessage) {
        if (notificationMessage.notificationId() >= 0) {
            ((android.app.NotificationManager) context.getSystemService("notification")).cancel("com.marketingcloud.salesforce.notifications.TAG", notificationMessage.notificationId());
        }
    }

    @NonNull
    @MCKeep
    public static String createDefaultNotificationChannel(@NonNull Context context) {
        return C20251b.m58590b(context, false);
    }

    @NonNull
    @MCKeep
    public static String createForegroundNotificationChannel(@NonNull Context context) {
        return C20251b.m58589a(context, false);
    }

    @MCKeep
    public static NotificationMessage extractMessage(@NonNull Intent intent) {
        try {
            return (NotificationMessage) C20160i.m58105a(intent.getByteArrayExtra(f69269e), NotificationMessage.CREATOR);
        } catch (Exception e14) {
            C20144g.m57928b(f69268d, e14, "Unable to retrieve NotificationMessage from Intent (%s).", intent);
            return null;
        }
    }

    @NonNull
    @MCKeep
    public static C3743m.e getDefaultNotificationBuilder(@NonNull Context context, @NonNull NotificationMessage notificationMessage, @NonNull String str, int i14) {
        return C20251b.m58588a(context, notificationMessage, str, i14);
    }

    @MCKeep
    public static PendingIntent redirectIntentForAnalytics(@NonNull Context context, @NonNull PendingIntent pendingIntent, @NonNull RemoteMessage remoteMessage, boolean z14) {
        try {
            return redirectIntentForAnalytics(context, pendingIntent, C20159h.m58100a(remoteMessage.getData()), z14);
        } catch (Exception e14) {
            C20144g.m57928b(f69268d, e14, "Failed to create {NotificationMessage} from {RemoteMessage}, not processing {PendingIntent} for analytics.", new Object[0]);
            return null;
        }
    }

    @MCKeep
    public abstract boolean areNotificationsEnabled();

    @MCKeep
    public abstract void disableNotifications();

    @MCKeep
    public abstract void enableNotifications();

    @MCKeep
    public abstract void registerNotificationMessageDisplayedListener(@NonNull NotificationMessageDisplayedListener notificationMessageDisplayedListener);

    @MCKeep
    public abstract void setShouldShowNotificationListener(ShouldShowNotificationListener shouldShowNotificationListener);

    @MCKeep
    public abstract void unregisterNotificationMessageDisplayedListener(@NonNull NotificationMessageDisplayedListener notificationMessageDisplayedListener);

    @NonNull
    @MCKeep
    public static String createDefaultNotificationChannel(@NonNull Context context, boolean z14) {
        return C20251b.m58590b(context, z14);
    }

    @NonNull
    @MCKeep
    public static PendingIntent redirectIntentForAnalytics(@NonNull Context context, @NonNull PendingIntent pendingIntent, @NonNull NotificationMessage notificationMessage, boolean z14) {
        Bundle bundle = new Bundle(3);
        bundle.putByteArray(f69269e, C20160i.m58106a(notificationMessage));
        bundle.putParcelable("com.salesforce.marketingcloud.notifications.EXTRA_OPEN_INTENT", pendingIntent);
        bundle.putBoolean("com.salesforce.marketingcloud.notifications.EXTRA_AUTO_CANCEL", z14);
        Uri uriFromParts = Uri.fromParts("mcsdk", "pushOpen", String.valueOf(System.currentTimeMillis()));
        int iM59068a = C20354j.m59068a(1073741824);
        return Build.VERSION.SDK_INT >= 31 ? PendingIntent.getActivity(context, 0, NotificationOpenActivity.m58577a(context, bundle).setData(uriFromParts), iM59068a) : PendingIntent.getService(context, 0, NotificationOpenedService.m57561b(context, bundle).setData(uriFromParts), iM59068a);
    }
}
