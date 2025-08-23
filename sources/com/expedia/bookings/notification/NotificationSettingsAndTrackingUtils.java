package com.expedia.bookings.notification;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.analytics.legacy.carnival.model.PushNotificationConstants;
import com.expedia.bookings.androidcommon.communicationCenter.PushNotificationPermissionState;
import com.expedia.bookings.androidcommon.communicationCenter.PushPromptTriggerLocation;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.NotificationsEnabled;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.marketing.carnival.PushDeeplinkCreator;
import com.expedia.bookings.services.ClientLogServices;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.NotificationTrackingUtils;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: NotificationSettingsAndTrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,Bi\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\f\u0010!\u001a\u00020\"*\u00020 H\u0002J\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationSettingsAndTrackingUtils;", "Lcom/expedia/bookings/notification/INotificationUtils;", "storageSource", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "permissionsCheckSource", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "bucketingUtil", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "ncPersistenceSource", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "notificationTrackingUtils", "Lcom/expedia/bookings/utils/NotificationTrackingUtils;", "pushDeeplinkCreator", "Lcom/expedia/bookings/marketing/carnival/PushDeeplinkCreator;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "clientLogServices", "Lcom/expedia/bookings/services/ClientLogServices;", "posSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "communicationCenterTracking", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "pushNotificationsBySalesforceSource", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/StorageSource;Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;Lcom/expedia/bookings/utils/NotificationTrackingUtils;Lcom/expedia/bookings/marketing/carnival/PushDeeplinkCreator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/services/ClientLogServices;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/communications/tracking/CommunicationCenterTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;)V", "monitorNotificationPermission", "", "trackPushReceived", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "marketingLink", "", "trackSFMCPushClick", "deeplink", "Landroid/net/Uri;", "bundle", "Landroid/os/Bundle;", "handlePushNotificationsPermissionState", "notificationsEnabled", "", "hasStatusChanged", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationSettingsAndTrackingUtils implements INotificationUtils {

    @NotNull
    private static final String olacid = "olacid";

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final ClientLogServices clientLogServices;

    @NotNull
    private final CommunicationCenterTracking communicationCenterTracking;

    @NotNull
    private final PushNotificationPersistenceSource ncPersistenceSource;

    @NotNull
    private final NotificationTrackingUtils notificationTrackingUtils;

    @NotNull
    private final PermissionsCheckSource permissionsCheckSource;

    @NotNull
    private final PointOfSaleSource posSource;

    @NotNull
    private final PushDeeplinkCreator pushDeeplinkCreator;

    @NotNull
    private final PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource;

    @NotNull
    private final StorageSource storageSource;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    public static final int $stable = 8;

    public NotificationSettingsAndTrackingUtils(@NotNull StorageSource storageSource, @NotNull PermissionsCheckSource permissionsCheckSource, @NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull PushNotificationPersistenceSource ncPersistenceSource, @NotNull NotificationTrackingUtils notificationTrackingUtils, @NotNull PushDeeplinkCreator pushDeeplinkCreator, @NotNull StringSource stringSource, @NotNull ClientLogServices clientLogServices, @NotNull PointOfSaleSource posSource, @NotNull CommunicationCenterTracking communicationCenterTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource) {
        Intrinsics.checkNotNullParameter(storageSource, "storageSource");
        Intrinsics.checkNotNullParameter(permissionsCheckSource, "permissionsCheckSource");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(ncPersistenceSource, "ncPersistenceSource");
        Intrinsics.checkNotNullParameter(notificationTrackingUtils, "notificationTrackingUtils");
        Intrinsics.checkNotNullParameter(pushDeeplinkCreator, "pushDeeplinkCreator");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(clientLogServices, "clientLogServices");
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "communicationCenterTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(pushNotificationsBySalesforceSource, "pushNotificationsBySalesforceSource");
        this.storageSource = storageSource;
        this.permissionsCheckSource = permissionsCheckSource;
        this.bucketingUtil = bucketingUtil;
        this.ncPersistenceSource = ncPersistenceSource;
        this.notificationTrackingUtils = notificationTrackingUtils;
        this.pushDeeplinkCreator = pushDeeplinkCreator;
        this.stringSource = stringSource;
        this.clientLogServices = clientLogServices;
        this.posSource = posSource;
        this.communicationCenterTracking = communicationCenterTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.pushNotificationsBySalesforceSource = pushNotificationsBySalesforceSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePushNotificationsPermissionState(boolean notificationsEnabled, boolean hasStatusChanged) {
        if (!this.ncPersistenceSource.getPushNotificationsPermissionAskedBefore()) {
            this.ncPersistenceSource.setPushNotificationPermissionState(PushNotificationPermissionState.NEVER_REQUESTED);
        } else if (hasStatusChanged) {
            this.ncPersistenceSource.setPushNotificationPermissionState(notificationsEnabled ? PushNotificationPermissionState.SHOULD_REQUEST : PushNotificationPermissionState.SHOULD_NOT_REQUEST);
            this.ncPersistenceSource.setPushNotificationsPermissionAskedBefore(false);
        }
    }

    private final String marketingLink(RemoteMessage remoteMessage) {
        String str = remoteMessage.getData().get(PushNotificationConstants.KEY_PAYLOAD_MARKETING);
        PushDeeplinkCreator pushDeeplinkCreator = this.pushDeeplinkCreator;
        String str2 = remoteMessage.getData().get("_od");
        if (str2 == null) {
            str2 = "";
        }
        Uri deeplinkToUseOnClick = pushDeeplinkCreator.getDeeplinkToUseOnClick(str2);
        NotificationTrackingUtils notificationTrackingUtils = this.notificationTrackingUtils;
        String queryParameter = deeplinkToUseOnClick.getQueryParameter(olacid);
        StringSource stringSource = this.stringSource;
        String twoLetterCountryCode = this.posSource.getPointOfSale().getTwoLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
        return notificationTrackingUtils.getMarketLinkForOmnitureTracking(str, queryParameter, stringSource, twoLetterCountryCode);
    }

    @Override // com.expedia.bookings.notification.INotificationUtils
    public void monitorNotificationPermission() {
        final boolean z14 = Build.VERSION.SDK_INT < 33;
        this.permissionsCheckSource.observeNotificationsEnabled().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.notification.NotificationSettingsAndTrackingUtils.monitorNotificationPermission.1

            /* compiled from: NotificationSettingsAndTrackingUtils.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.bookings.notification.NotificationSettingsAndTrackingUtils$monitorNotificationPermission$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[PushPromptTriggerLocation.values().length];
                    try {
                        iArr[PushPromptTriggerLocation.COMMUNICATION_CENTER_POPULATED_STATE_BANNER.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[PushPromptTriggerLocation.COMMUNICATION_CENTER_EMPTY_STATE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[PushPromptTriggerLocation.MESSAGES_TAB_EMPTY_STATE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(NotificationsEnabled notificationsEnabled) {
                Intrinsics.checkNotNullParameter(notificationsEnabled, "<destruct>");
                boolean value = notificationsEnabled.getValue();
                boolean z15 = NotificationSettingsAndTrackingUtils.this.storageSource.getBoolean("notificationPermission", z14) != value;
                if (TnLEvaluator.DefaultImpls.isVariant$default(NotificationSettingsAndTrackingUtils.this.tnLEvaluator, TnLMVTValue.FF_ENABLE_PUSH_STATE_CHANGE_TRACKING, false, 2, null)) {
                    if (value) {
                        NotificationSettingsAndTrackingUtils.this.communicationCenterTracking.trackPushNotificationsPermissionEnabled();
                    } else {
                        NotificationSettingsAndTrackingUtils.this.communicationCenterTracking.trackPushNotificationsPermissionDisabled();
                    }
                }
                if (z15) {
                    NotificationSettingsAndTrackingUtils.this.pushNotificationsBySalesforceSource.reactToPushPermissionUpdate(value);
                    NotificationSettingsAndTrackingUtils.this.storageSource.putBoolean("notificationPermission", value);
                }
                NotificationSettingsAndTrackingUtils.this.handlePushNotificationsPermissionState(value, z15);
                if (z15 && value) {
                    int i14 = WhenMappings.$EnumSwitchMapping$0[NotificationSettingsAndTrackingUtils.this.ncPersistenceSource.getPushPromptSource().ordinal()];
                    if (i14 == 1) {
                        if (CommunicationCenterBucketingUtil.DefaultImpls.isCommunicationCenterEnabled$default(NotificationSettingsAndTrackingUtils.this.bucketingUtil, false, 1, null)) {
                            NotificationSettingsAndTrackingUtils.this.communicationCenterTracking.trackPushOptInReminderSuccess();
                        }
                        NotificationSettingsAndTrackingUtils.this.ncPersistenceSource.clearPushPromptSource();
                    } else if (i14 == 2) {
                        NotificationSettingsAndTrackingUtils.this.ncPersistenceSource.setPushPromptSource(PushPromptTriggerLocation.COMMUNICATION_CENTER_EMPTY_STATE);
                        NotificationSettingsAndTrackingUtils.this.communicationCenterTracking.trackEmptyStatePushEnabled();
                    } else if (i14 != 3) {
                        NotificationSettingsAndTrackingUtils.this.ncPersistenceSource.setPushPromptSource(PushPromptTriggerLocation.UNKNOWN);
                    } else {
                        NotificationSettingsAndTrackingUtils.this.ncPersistenceSource.setPushPromptSource(PushPromptTriggerLocation.MESSAGES_TAB_EMPTY_STATE);
                        NotificationSettingsAndTrackingUtils.this.communicationCenterTracking.trackMessageTabEmptyStatePushEnableSuccess();
                    }
                }
            }
        });
    }

    @Override // com.expedia.bookings.notification.INotificationUtils
    public void trackPushReceived(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.communicationCenterTracking.trackSFMCPushNotificationReceivedImpression(marketingLink(message));
    }

    @Override // com.expedia.bookings.notification.INotificationUtils
    public void trackSFMCPushClick(@NotNull Uri deeplink, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString(PushNotificationConstants.KEY_PAYLOAD_MARKETING);
        NotificationTrackingUtils notificationTrackingUtils = this.notificationTrackingUtils;
        String queryParameter = deeplink.getQueryParameter(olacid);
        StringSource stringSource = this.stringSource;
        String twoLetterCountryCode = this.posSource.getPointOfSale().getTwoLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
        String marketLinkForOmnitureTracking = notificationTrackingUtils.getMarketLinkForOmnitureTracking(string, queryParameter, stringSource, twoLetterCountryCode);
        String string2 = bundle.getString(PushNotificationConstants.KEY_PAYLOAD_MARKETING_DETAIL);
        this.communicationCenterTracking.trackSFMCPushNotificationClick(marketLinkForOmnitureTracking);
        this.clientLogServices.logCGPNotificationTap(marketLinkForOmnitureTracking, string2);
    }
}
