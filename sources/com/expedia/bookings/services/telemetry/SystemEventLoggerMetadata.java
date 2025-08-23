package com.expedia.bookings.services.telemetry;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemEventLoggerMetadata.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rJ\b\u0010\u000f\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/services/telemetry/SystemEventLoggerMetadata;", "", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "featureCheck", "Lcom/expedia/bookings/services/telemetry/TelemetryFeatureCheck;", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/services/telemetry/TelemetryFeatureCheck;)V", "getMetadataForTelemetryEvent", "", "", "safeGetSignInType", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SystemEventLoggerMetadata {

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final TelemetryFeatureCheck featureCheck;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final UserState userState;

    public SystemEventLoggerMetadata(@NotNull UserState userState, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull IPOSInfoProvider posInfoProvider, @NotNull TelemetryFeatureCheck featureCheck) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(featureCheck, "featureCheck");
        this.userState = userState;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.posInfoProvider = posInfoProvider;
        this.featureCheck = featureCheck;
    }

    private final String safeGetSignInType() {
        try {
            return this.userState.getSignInType().name();
        } catch (Exception e14) {
            return "ERROR:" + e14.getMessage();
        }
    }

    @NotNull
    public final Map<String, String> getMetadataForTelemetryEvent() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("guid", this.deviceUserAgentIdProvider.getGuid());
        linkedHashMap.put("isUserAuthenticated", String.valueOf(this.userState.isUserAuthenticated()));
        linkedHashMap.put("userSignInType", safeGetSignInType());
        linkedHashMap.put("siteId", String.valueOf(this.posInfoProvider.getSiteId()));
        linkedHashMap.put("isUsingBatchedEndpoint", String.valueOf(this.featureCheck.shouldLogToBatchedEndpoint()));
        return linkedHashMap;
    }
}
