package com.expedia.bookings.marketing.salesforce.notificationStrategies;

import android.content.Context;
import androidx.core.app.C3743m;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.marketing.salesforce.SalesforceContentIntentBuilder;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseNotificationBuilderProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/BaseNotificationBuilderProvider;", "", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationManagerWrapper;", "notificationManagerWrapper", "Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;", "contentIntentBuilder", "<init>", "(Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationManagerWrapper;Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;)V", "Landroid/content/Context;", "context", "Lcom/salesforce/marketingcloud/notifications/NotificationMessage;", "notificationMessage", "", "autoCancel", "Landroidx/core/app/m$e;", "getNotificationBuilder", "(Landroid/content/Context;Lcom/salesforce/marketingcloud/notifications/NotificationMessage;Z)Landroidx/core/app/m$e;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/bookings/marketing/salesforce/notificationStrategies/NotificationManagerWrapper;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceContentIntentBuilder;", "", "channelNameTransactional", "Ljava/lang/String;", "channelIdTransactional", "channelIdMarketing", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BaseNotificationBuilderProvider {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final String channelIdMarketing;

    @NotNull
    private final String channelIdTransactional;

    @NotNull
    private final String channelNameTransactional;

    @NotNull
    private final SalesforceContentIntentBuilder contentIntentBuilder;

    @NotNull
    private final NotificationManagerWrapper notificationManagerWrapper;

    public BaseNotificationBuilderProvider(@NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull StringSource stringSource, @NotNull NotificationManagerWrapper notificationManagerWrapper, @NotNull SalesforceContentIntentBuilder contentIntentBuilder) {
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(notificationManagerWrapper, "notificationManagerWrapper");
        Intrinsics.checkNotNullParameter(contentIntentBuilder, "contentIntentBuilder");
        this.bucketingUtil = bucketingUtil;
        this.notificationManagerWrapper = notificationManagerWrapper;
        this.contentIntentBuilder = contentIntentBuilder;
        this.channelNameTransactional = stringSource.fetch(C9869R.string.salesforce_notification_channel_name_transactional);
        this.channelIdTransactional = stringSource.fetch(C9869R.string.salesforce_notification_channel_id_transactional);
        this.channelIdMarketing = stringSource.fetch(C9869R.string.salesforce_notification_channel_id_marketing);
    }

    public static /* synthetic */ C3743m.e getNotificationBuilder$default(BaseNotificationBuilderProvider baseNotificationBuilderProvider, Context context, NotificationMessage notificationMessage, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = !CommunicationCenterBucketingUtil.DefaultImpls.isCommunicationCenterEnabled$default(baseNotificationBuilderProvider.bucketingUtil, false, 1, null);
        }
        return baseNotificationBuilderProvider.getNotificationBuilder(context, notificationMessage, z14);
    }

    @NotNull
    public final C3743m.e getNotificationBuilder(@NotNull Context context, @NotNull NotificationMessage notificationMessage, boolean autoCancel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationMessage, "notificationMessage");
        String str = this.channelNameTransactional;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = notificationMessage.customKeys().get(BaseNotificationBuilderProviderKt.CUSTOM_KEY_CATEGORY);
        Boolean boolValueOf = null;
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 != null) {
                boolValueOf = Boolean.valueOf(StringsKt.m130301U(lowerCase2, lowerCase, false, 2, null));
            }
        }
        C3743m.e eVarM16321h = this.notificationManagerWrapper.getNotificationBuilder(context, notificationMessage, BoolExtensionsKt.orFalse(boolValueOf) ? this.channelIdTransactional : this.channelIdMarketing, C9869R.drawable.ic_stat_notify).m16322i(true).m16321h(context.getColor(C9869R.color.splash_screen_bg));
        Intrinsics.checkNotNullExpressionValue(eVarM16321h, "setColor(...)");
        eVarM16321h.m16318e(autoCancel);
        eVarM16321h.m16323j(this.notificationManagerWrapper.redirectIntentForAnalytics(context, SalesforceContentIntentBuilder.getNotificationPendingIntent$default(this.contentIntentBuilder, context, notificationMessage.url(), notificationMessage.payload(), 0, 8, null), notificationMessage, autoCancel));
        return eVarM16321h;
    }
}
