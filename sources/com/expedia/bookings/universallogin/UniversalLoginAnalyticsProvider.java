package com.expedia.bookings.universallogin;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC76995a;

/* compiled from: UniversalLoginAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginAnalyticsProvider;", "Lv03/a;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "", "eventName", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "properties", "", "sendEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UniversalLoginAnalyticsProvider extends OmnitureTracking implements InterfaceC76995a {
    public static final int $stable = 0;

    @Override // v03.InterfaceC76995a
    public void sendEvent(@NotNull String eventName, String linkName, @NotNull Map<String, String> properties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(properties, "properties");
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(eventName);
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            appAnalyticsCreateTrackLinkEvent.setOthers(entry.getKey(), entry.getValue());
        }
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, linkName, null, false, null, 14, null);
    }
}
