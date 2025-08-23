package com.expedia.bookings.marketing.salesforce;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesforceNotificationChannelsForOAndAbove.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelsForOAndAbove;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelInitializer;", "notificationManager", "Landroid/app/NotificationManager;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Landroid/app/NotificationManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "channelIdMarketing", "", "channelNameMarketing", "channelIdTransactional", "channelNameTransactional", "initializeChannels", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SalesforceNotificationChannelsForOAndAbove implements SalesforceNotificationChannelInitializer {
    public static final int $stable = 8;

    @NotNull
    private final String channelIdMarketing;

    @NotNull
    private final String channelIdTransactional;

    @NotNull
    private final String channelNameMarketing;

    @NotNull
    private final String channelNameTransactional;

    @NotNull
    private final NotificationManager notificationManager;

    public SalesforceNotificationChannelsForOAndAbove(@NotNull NotificationManager notificationManager, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.notificationManager = notificationManager;
        this.channelIdMarketing = stringSource.fetch(C9869R.string.salesforce_notification_channel_id_marketing);
        this.channelNameMarketing = stringSource.fetch(C9869R.string.salesforce_notification_channel_name_marketing);
        this.channelIdTransactional = stringSource.fetch(C9869R.string.salesforce_notification_channel_id_transactional);
        this.channelNameTransactional = stringSource.fetch(C9869R.string.salesforce_notification_channel_name_transactional);
    }

    @Override // com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelInitializer
    public void initializeChannels() {
        if (this.notificationManager.getNotificationChannel(this.channelIdMarketing) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(this.channelIdMarketing, this.channelNameMarketing, 3);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(-65536);
            notificationChannel.enableVibration(true);
            this.notificationManager.createNotificationChannel(notificationChannel);
        }
        if (this.notificationManager.getNotificationChannel(this.channelIdTransactional) == null) {
            NotificationChannel notificationChannel2 = new NotificationChannel(this.channelIdTransactional, this.channelNameTransactional, 3);
            notificationChannel2.enableLights(true);
            notificationChannel2.setLightColor(-65536);
            notificationChannel2.enableVibration(true);
            this.notificationManager.createNotificationChannel(notificationChannel2);
        }
    }
}
