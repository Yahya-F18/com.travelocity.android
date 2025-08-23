package com.expedia.communications.util;

import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ur1.CommunicationCenterAppContext;

/* compiled from: CommunicationCenterAppContextProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/communications/util/CommunicationCenterAppContextProvider;", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "networkConnectivity", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "ccPersistenceSource", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "pushNotificationsEnableChecker", "<init>", "(Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;Lcom/expedia/communications/util/PushNotificationsEnableChecker;)V", "", "isInternetConnectionAvailable", "()Z", "shouldDisplayPushOptInReminder", "isPushPermissionDisabled", "Lur1/e;", "provideAppContext", "()Lur1/e;", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "Lcom/expedia/communications/util/PushNotificationsEnableChecker;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterAppContextProvider implements CommunicationCenterAppContextSource {
    public static final int $stable = 8;

    @NotNull
    private final PushNotificationPersistenceSource ccPersistenceSource;

    @NotNull
    private final NetworkConnectivity networkConnectivity;

    @NotNull
    private final PushNotificationsEnableChecker pushNotificationsEnableChecker;

    public CommunicationCenterAppContextProvider(@NotNull NetworkConnectivity networkConnectivity, @NotNull PushNotificationPersistenceSource ccPersistenceSource, @NotNull PushNotificationsEnableChecker pushNotificationsEnableChecker) {
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(ccPersistenceSource, "ccPersistenceSource");
        Intrinsics.checkNotNullParameter(pushNotificationsEnableChecker, "pushNotificationsEnableChecker");
        this.networkConnectivity = networkConnectivity;
        this.ccPersistenceSource = ccPersistenceSource;
        this.pushNotificationsEnableChecker = pushNotificationsEnableChecker;
    }

    private final boolean isInternetConnectionAvailable() {
        return this.networkConnectivity.hasInternetCapability();
    }

    private final boolean isPushPermissionDisabled() {
        return !this.pushNotificationsEnableChecker.arePushNotificationsEnabled();
    }

    private final boolean shouldDisplayPushOptInReminder() {
        return isPushPermissionDisabled() && this.ccPersistenceSource.shouldShowBanner();
    }

    @Override // com.expedia.communications.util.CommunicationCenterAppContextSource
    @NotNull
    public CommunicationCenterAppContext provideAppContext() {
        return new CommunicationCenterAppContext(isInternetConnectionAvailable(), shouldDisplayPushOptInReminder());
    }
}
