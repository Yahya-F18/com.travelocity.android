package com.expedia.bookings.notification;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.androidcommon.startup.EntryPoint;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.firebasepush.PushNotificationsByFirebase;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationMessageReceiveHandler.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationMessageReceiveHandler;", "", "pushNotificationsBySalesforceSource", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "featureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "pushNotificationsByFirebase", "Lcom/expedia/bookings/firebasepush/PushNotificationsByFirebase;", "notificationUtils", "Lcom/expedia/bookings/notification/INotificationUtils;", "salesforceNotificationValidator", "Lcom/expedia/bookings/notification/SalesforceNotificationValidator;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "<init>", "(Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/firebasepush/PushNotificationsByFirebase;Lcom/expedia/bookings/notification/INotificationUtils;Lcom/expedia/bookings/notification/SalesforceNotificationValidator;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;)V", "handleMessageReceived", "", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "routeMessageToSalesforce", "", "routeMessageToFirebase", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationMessageReceiveHandler {
    public static final int $stable = 8;

    @NotNull
    private final EntryPointTracker entryPointTracker;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfiguration;

    @NotNull
    private final INotificationUtils notificationUtils;

    @NotNull
    private final PushNotificationsByFirebase pushNotificationsByFirebase;

    @NotNull
    private final PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource;

    @NotNull
    private final SalesforceNotificationValidator salesforceNotificationValidator;

    public NotificationMessageReceiveHandler(@NotNull PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, @NotNull BaseFeatureConfigurationInterface featureConfiguration, @NotNull PushNotificationsByFirebase pushNotificationsByFirebase, @NotNull INotificationUtils notificationUtils, @NotNull SalesforceNotificationValidator salesforceNotificationValidator, @NotNull EntryPointTracker entryPointTracker) {
        Intrinsics.checkNotNullParameter(pushNotificationsBySalesforceSource, "pushNotificationsBySalesforceSource");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        Intrinsics.checkNotNullParameter(pushNotificationsByFirebase, "pushNotificationsByFirebase");
        Intrinsics.checkNotNullParameter(notificationUtils, "notificationUtils");
        Intrinsics.checkNotNullParameter(salesforceNotificationValidator, "salesforceNotificationValidator");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        this.pushNotificationsBySalesforceSource = pushNotificationsBySalesforceSource;
        this.featureConfiguration = featureConfiguration;
        this.pushNotificationsByFirebase = pushNotificationsByFirebase;
        this.notificationUtils = notificationUtils;
        this.salesforceNotificationValidator = salesforceNotificationValidator;
        this.entryPointTracker = entryPointTracker;
    }

    private final boolean routeMessageToFirebase(RemoteMessage message) {
        return this.featureConfiguration.shouldUseFirebaseCloudMessaging() && this.pushNotificationsByFirebase.isFirebaseMessage(message);
    }

    private final boolean routeMessageToSalesforce(RemoteMessage message) {
        return this.featureConfiguration.shouldUseSalesforceMarketingCloud() && this.pushNotificationsBySalesforceSource.isSalesforceMessage(message);
    }

    public final void handleMessageReceived(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        EntryPointTracker entryPointTracker = this.entryPointTracker;
        String simpleName = NotificationMessageReceiveHandler.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        entryPointTracker.record(new EntryPoint.BroadcastReceiver(simpleName, message.m53394b()));
        if (!routeMessageToSalesforce(message)) {
            if (routeMessageToFirebase(message)) {
                this.pushNotificationsByFirebase.handleNotification(message);
            }
        } else {
            this.notificationUtils.trackPushReceived(message);
            if (this.salesforceNotificationValidator.shouldShowNotification(message.getData().get("_od"))) {
                this.pushNotificationsBySalesforceSource.handleNotification(message);
            }
        }
    }
}
