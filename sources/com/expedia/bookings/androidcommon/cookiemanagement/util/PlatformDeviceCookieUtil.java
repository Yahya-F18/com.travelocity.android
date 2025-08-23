package com.expedia.bookings.androidcommon.cookiemanagement.util;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformDeviceCookieUtil.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/util/PlatformDeviceCookieUtil;", "", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "egCookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "featureConfiguration", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "setupCookies", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlatformDeviceCookieUtil {

    @NotNull
    public static final String DUAID = "DUAID";

    @NotNull
    public static final String GUID = "guid";

    /* renamed from: HA */
    @NotNull
    public static final String f47585HA = "ha-device-id";

    @NotNull
    public static final String HAV = "hav";

    @NotNull
    public static final String MC1 = "MC1";

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final EGCookieHandler egCookieHandler;

    @NotNull
    private final ProductFlavourFeatureConfig featureConfiguration;
    public static final int $stable = 8;

    public PlatformDeviceCookieUtil(@NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull EGCookieHandler egCookieHandler, @NotNull ProductFlavourFeatureConfig featureConfiguration) {
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.egCookieHandler = egCookieHandler;
        this.featureConfiguration = featureConfiguration;
    }

    public final void setupCookies() {
        DeviceUserAgentIdProvider deviceUserAgentIdProvider = this.deviceUserAgentIdProvider;
        this.egCookieHandler.setCookie(MC1, "GUID=" + deviceUserAgentIdProvider.getGuid());
        this.egCookieHandler.setCookie(DUAID, deviceUserAgentIdProvider.getDuaid());
        if (this.featureConfiguration.shouldInitGuidCookie()) {
            this.egCookieHandler.setCookie("guid", deviceUserAgentIdProvider.getDuaid());
        }
        if (this.featureConfiguration.shouldInitHavAndHaDeviceID()) {
            this.egCookieHandler.removeCookie(HAV);
            this.egCookieHandler.removeCookie(f47585HA);
            this.egCookieHandler.setCookie(HAV, deviceUserAgentIdProvider.getDuaid());
            this.egCookieHandler.setCookie(f47585HA, deviceUserAgentIdProvider.getDuaid());
        }
    }
}
