package com.expedia.analytics.legacy.carnival;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.firebase.messaging.RemoteMessage;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpPushNotificationsBySalesforceProvider.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\bH\u0016J$\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u000eH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/analytics/legacy/carnival/NoOpPushNotificationsBySalesforceProvider;", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "<init>", "()V", "configure", "", "setDevicePushToken", "token", "", "handleNotification", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "setProfileAttributes", C20314k.a.f69536h, "", "clearProfileAttribute", "name", "setProfileId", "id", "trackEvent", "eventName", "", "isSalesforceMessage", "", "reactToPushPermissionUpdate", "isEnabled", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NoOpPushNotificationsBySalesforceProvider implements PushNotificationsBySalesforceSource {
    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void clearProfileAttribute(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void handleNotification(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public boolean isSalesforceMessage(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void setDevicePushToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void setProfileAttributes(@NotNull Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void setProfileId(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void trackEvent(@NotNull String eventName, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void configure() {
    }

    @Override // com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource
    public void reactToPushPermissionUpdate(boolean isEnabled) {
    }
}
