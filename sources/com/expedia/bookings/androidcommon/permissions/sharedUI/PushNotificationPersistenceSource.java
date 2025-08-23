package com.expedia.bookings.androidcommon.permissions.sharedUI;

import com.expedia.bookings.androidcommon.communicationCenter.PushNotificationPermissionState;
import com.expedia.bookings.androidcommon.communicationCenter.PushPromptTriggerLocation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;

/* compiled from: PushNotificationPersistenceSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "", "", "shouldShowBanner", "()Z", "", "onDismissPushOptIn", "()V", "Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "source", "setPushPromptSource", "(Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;)V", "Lsz2/a$a;", "(Lsz2/a$a;)V", "getPushPromptSource", "()Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "clearPushPromptSource", "getPushNotificationsPermissionAskedBefore", "value", "setPushNotificationsPermissionAskedBefore", "(Z)V", "Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;", "getPushNotificationPermissionState", "()Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;", "state", "setPushNotificationPermissionState", "(Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PushNotificationPersistenceSource {
    void clearPushPromptSource();

    @NotNull
    PushNotificationPermissionState getPushNotificationPermissionState();

    boolean getPushNotificationsPermissionAskedBefore();

    @NotNull
    PushPromptTriggerLocation getPushPromptSource();

    void onDismissPushOptIn();

    void setPushNotificationPermissionState(@NotNull PushNotificationPermissionState state);

    void setPushNotificationsPermissionAskedBefore(boolean value);

    void setPushPromptSource(@NotNull PushPromptTriggerLocation source);

    void setPushPromptSource(@NotNull InterfaceC71247a.a source);

    boolean shouldShowBanner();
}
