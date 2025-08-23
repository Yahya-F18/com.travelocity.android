package com.expedia.bookings.launch;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.util.SystemTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BadgeHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010 \u001a\u00020!H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/launch/BadgeHelperImpl;", "Lcom/expedia/bookings/launch/BadgeHelper;", "notificationManager", "Landroid/app/NotificationManager;", "notificationBuilderProvider", "Lcom/expedia/bookings/launch/NotificationBuilderProvider;", "systemTimeSource", "Lcom/expedia/util/SystemTimeSource;", "channelProvider", "Lcom/expedia/bookings/launch/NotificationChannelProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "bucketingUtil", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "<init>", "(Landroid/app/NotificationManager;Lcom/expedia/bookings/launch/NotificationBuilderProvider;Lcom/expedia/util/SystemTimeSource;Lcom/expedia/bookings/launch/NotificationChannelProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;)V", "showBadge", "", "context", "Landroid/content/Context;", "count", "", "generateNotification", "Landroid/app/Notification;", "notificationChannelId", "", "getTitleText", "getBodyText", "getPendingIntent", "Landroid/app/PendingIntent;", "createNotificationChannel", "Landroid/app/NotificationChannel;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BadgeHelperImpl implements BadgeHelper {
    private static final int COUNT_MAX_LIMIT = 100;
    public static final int DEFAULT_ALERT_NOTIFICATION_ID = 32154;

    @NotNull
    public static final String DEFAULT_NOTIFICATION_CHANNEL_ID = "channel_default";

    @NotNull
    public static final String DEFAULT_NOTIFICATION_CHANNEL_NAME = "default";

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final NotificationChannelProvider channelProvider;

    @NotNull
    private final NotificationBuilderProvider notificationBuilderProvider;

    @NotNull
    private final NotificationManager notificationManager;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemTimeSource systemTimeSource;
    public static final int $stable = 8;
    private static final int SMALL_ICON = C9869R.drawable.ic_stat_notify;
    private static final int NOTIFICATION_COLOR = C9869R.color.splash_screen_bg;
    private static final int TITLE = C9869R.plurals.notification_title_unread_notification_badge_TEMPLATE;
    private static final int BODY = C9869R.string.notification_body_unread_notifications_badge_variant_TEMPLATE;

    public BadgeHelperImpl(@NotNull NotificationManager notificationManager, @NotNull NotificationBuilderProvider notificationBuilderProvider, @NotNull SystemTimeSource systemTimeSource, @NotNull NotificationChannelProvider channelProvider, @NotNull StringSource stringSource, @NotNull BrandNameSource brandNameSource, @NotNull CommunicationCenterBucketingUtil bucketingUtil) {
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(notificationBuilderProvider, "notificationBuilderProvider");
        Intrinsics.checkNotNullParameter(systemTimeSource, "systemTimeSource");
        Intrinsics.checkNotNullParameter(channelProvider, "channelProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.notificationManager = notificationManager;
        this.notificationBuilderProvider = notificationBuilderProvider;
        this.systemTimeSource = systemTimeSource;
        this.channelProvider = channelProvider;
        this.stringSource = stringSource;
        this.brandNameSource = brandNameSource;
        this.bucketingUtil = bucketingUtil;
    }

    private final NotificationChannel createNotificationChannel() {
        NotificationChannel notificationChannelProvide = this.channelProvider.provide("channel_default", "default", 3);
        notificationChannelProvide.setLightColor(-65536);
        notificationChannelProvide.setShowBadge(true);
        return notificationChannelProvide;
    }

    private final Notification generateNotification(Context context, String notificationChannelId, int count) {
        Notification notificationM16316b = this.notificationBuilderProvider.provide(context, notificationChannelId).m16338y(SMALL_ICON).m16314E(this.systemTimeSource.currentTimeMillis()).m16322i(true).m16321h(context.getColor(NOTIFICATION_COLOR)).m16325l(getTitleText(count)).m16324k(getBodyText(count)).m16333t(count).m16318e(true).m16319f(2).m16323j(getPendingIntent(context)).m16316b();
        Intrinsics.checkNotNullExpressionValue(notificationM16316b, "build(...)");
        return notificationM16316b;
    }

    private final String getBodyText(int count) {
        return this.bucketingUtil.isNewUpdatesNotificationEnabled() ? this.stringSource.fetchWithFormat(BODY, this.brandNameSource.getBrandName()) : this.stringSource.template(C9869R.plurals.notification_body_unread_notifications_badge_TEMPLATE, count).put("count", count).format().toString();
    }

    private final PendingIntent getPendingIntent(Context context) {
        Intent launchIntent = NavUtils.getLaunchIntent(context);
        Intrinsics.checkNotNullExpressionValue(launchIntent, "getLaunchIntent(...)");
        launchIntent.putExtra(PhoneLaunchActivity.ARG_EXTERNAL_NOTIFICATION, true);
        PendingIntent activity = PendingIntent.getActivity(context, 104, launchIntent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    private final String getTitleText(int count) {
        if (this.bucketingUtil.isNewUpdatesNotificationEnabled()) {
            return this.stringSource.template(TITLE, count).put("count", count > 100 ? "100+" : String.valueOf(count)).format().toString();
        }
        return this.stringSource.fetch(C9869R.string.notification_title_unread_notifications_badge);
    }

    @Override // com.expedia.bookings.launch.BadgeHelper
    public void showBadge(@NotNull Context context, int count) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationChannel notificationChannelCreateNotificationChannel = createNotificationChannel();
        this.notificationManager.createNotificationChannel(notificationChannelCreateNotificationChannel);
        String id4 = notificationChannelCreateNotificationChannel.getId();
        Intrinsics.m123812g(id4);
        this.notificationManager.notify(DEFAULT_ALERT_NOTIFICATION_ID, generateNotification(context, id4, count));
    }
}
