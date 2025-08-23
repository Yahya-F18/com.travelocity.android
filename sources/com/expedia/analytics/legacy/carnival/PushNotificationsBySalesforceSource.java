package com.expedia.analytics.legacy.carnival;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.firebase.messaging.RemoteMessage;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushNotificationsBySalesforceSource.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\n\u001a\u00020\u00032\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H&J$\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\fH&J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0014H&¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "", "configure", "", "setDevicePushToken", "token", "", "handleNotification", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "setProfileAttributes", C20314k.a.f69536h, "", "clearProfileAttribute", "name", "setProfileId", "id", "trackEvent", "eventName", "isSalesforceMessage", "", "reactToPushPermissionUpdate", "isEnabled", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PushNotificationsBySalesforceSource {
    void clearProfileAttribute(@NotNull String name);

    void configure();

    void handleNotification(@NotNull RemoteMessage message);

    boolean isSalesforceMessage(@NotNull RemoteMessage message);

    void reactToPushPermissionUpdate(boolean isEnabled);

    void setDevicePushToken(@NotNull String token);

    void setProfileAttributes(@NotNull Map<String, String> attributes);

    void setProfileId(@NotNull String id4);

    void trackEvent(@NotNull String eventName, @NotNull Map<String, ? extends Object> attributes);
}
