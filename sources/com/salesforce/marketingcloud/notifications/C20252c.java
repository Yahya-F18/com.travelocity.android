package com.salesforce.marketingcloud.notifications;

import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.C3743m;
import com.salesforce.marketingcloud.notifications.NotificationManager;

/* renamed from: com.salesforce.marketingcloud.notifications.c */
/* loaded from: classes11.dex */
public class C20252c extends C20251b {
    public C20252c(@NonNull int i14, NotificationManager.NotificationChannelIdProvider notificationChannelIdProvider) {
        super(i14, null, null, notificationChannelIdProvider);
    }

    @Override // com.salesforce.marketingcloud.notifications.C20251b, com.salesforce.marketingcloud.notifications.NotificationManager.NotificationBuilder
    @NonNull
    public C3743m.e setupNotificationBuilder(@NonNull Context context, @NonNull NotificationMessage notificationMessage) {
        C3743m.e eVarM58588a = C20251b.m58588a(context, notificationMessage, m58592a(context, notificationMessage), this.f69298d);
        PendingIntent pendingIntentM58594c = m58594c(context, notificationMessage);
        if (pendingIntentM58594c != null) {
            eVarM58588a.m16323j(NotificationManager.redirectIntentForAnalytics(context, pendingIntentM58594c, notificationMessage, true));
        }
        return eVarM58588a;
    }
}
