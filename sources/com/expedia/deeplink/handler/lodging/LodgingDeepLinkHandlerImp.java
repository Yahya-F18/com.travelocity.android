package com.expedia.deeplink.handler.lodging;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.deeplink.ComparePropertiesDeepLink;
import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.bookings.deeplink.HotelEmptyDeeplink;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expedia.cars.utils.CarConstants;
import com.expedia.deeplink.handler.LobDeepLinkHandler;
import com.expedia.deeplink.handler.ShoppingDeepLinkRoute;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: LodgingDeepLinkHandlerImp.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/deeplink/handler/lodging/LodgingDeepLinkHandlerImp;", "Lcom/expedia/deeplink/handler/LobDeepLinkHandler;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "flavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Ltz2/u;", "telemetryProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Ltz2/u;)V", "telemetry", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "hotelDeeplink", "", "logHotelIDBlank", "(Ltz2/u;Lcom/expedia/bookings/deeplink/HotelDeepLink;)V", "Lcom/expedia/bookings/deeplink/DeepLink;", "deeplink", "", "isAppropriateHandler", "(Lcom/expedia/bookings/deeplink/DeepLink;)Z", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkRoute;", "extractRoute", "(Lcom/expedia/bookings/deeplink/DeepLink;)Lcom/expedia/deeplink/handler/ShoppingDeepLinkRoute;", "sanitizeLobDeeplink", "(Lcom/expedia/bookings/deeplink/DeepLink;)Lcom/expedia/bookings/deeplink/DeepLink;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Ltz2/u;", "", "", "loggedDeeplinkHashes", "Ljava/util/Set;", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "getLineOfBusiness", "()Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingDeepLinkHandlerImp implements LobDeepLinkHandler {
    public static final int $stable = 8;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final ProductFlavourFeatureConfig flavourFeatureConfig;

    @NotNull
    private final LineOfBusiness lineOfBusiness;

    @NotNull
    private final Set<Integer> loggedDeeplinkHashes;

    @NotNull
    private final InterfaceC74589u telemetryProvider;

    public LodgingDeepLinkHandlerImp(@NotNull ProductFlavourFeatureConfig flavourFeatureConfig, @NotNull CalendarRules calendarRules, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(flavourFeatureConfig, "flavourFeatureConfig");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.flavourFeatureConfig = flavourFeatureConfig;
        this.calendarRules = calendarRules;
        this.telemetryProvider = telemetryProvider;
        this.loggedDeeplinkHashes = new LinkedHashSet();
        this.lineOfBusiness = LineOfBusiness.HOTELS;
    }

    private final void logHotelIDBlank(InterfaceC74589u telemetry, HotelDeepLink hotelDeeplink) {
        InterfaceC74589u.a.m234666c(telemetry, new SystemEvent("LODGING_PDP_CONTAINER_DEEPLINK_HANDLER", EnumC86408b.f356600e), C41076s.m123584f(TuplesKt.m122991a(TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "Hotel ID empty with URL=" + hotelDeeplink.getDeepLinkUrl())), null, null, 12, null);
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    public ShoppingDeepLinkRoute extractRoute(@NotNull DeepLink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (deeplink instanceof HotelEmptyDeeplink) {
            return ShoppingDeepLinkRoute.PRODUCT_SEARCH_FORM;
        }
        if (!(deeplink instanceof HotelDeepLink)) {
            if (deeplink instanceof ComparePropertiesDeepLink) {
                return ShoppingDeepLinkRoute.PRODUCT_COMPARE;
            }
            return null;
        }
        HotelDeepLink hotelDeepLink = (HotelDeepLink) deeplink;
        HttpUrl deepLinkUrl = hotelDeepLink.getDeepLinkUrl();
        int iHashCode = deepLinkUrl != null ? deepLinkUrl.hashCode() : 0;
        String hotelId = hotelDeepLink.getHotelId();
        if (hotelId != null && StringsKt.m130339n0(hotelId) && this.flavourFeatureConfig.isHcomBrand() && !this.loggedDeeplinkHashes.contains(Integer.valueOf(iHashCode))) {
            logHotelIDBlank(this.telemetryProvider, hotelDeepLink);
            this.loggedDeeplinkHashes.add(Integer.valueOf(iHashCode));
        }
        String hotelId2 = hotelDeepLink.getHotelId();
        if (hotelId2 != null && !StringsKt.m130339n0(hotelId2)) {
            return ShoppingDeepLinkRoute.PRODUCT_DETAILS_PAGE;
        }
        if (hotelDeepLink.getSelectedHotelId() == null && hotelDeepLink.getDeepLinkUrl() == null) {
            return null;
        }
        return ShoppingDeepLinkRoute.PRODUCT_SEARCH_RESULT;
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    @NotNull
    public LineOfBusiness getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    public boolean isAppropriateHandler(@NotNull DeepLink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        return (deeplink instanceof HotelEmptyDeeplink) || (deeplink instanceof HotelDeepLink);
    }

    @Override // com.expedia.deeplink.handler.LobDeepLinkHandler
    @NotNull
    public DeepLink sanitizeLobDeeplink(@NotNull DeepLink deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (!(deeplink instanceof HotelDeepLink)) {
            return deeplink;
        }
        HotelDeepLink hotelDeepLinkCopy$default = HotelDeepLink.copy$default((HotelDeepLink) deeplink, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, -1, -1, 63, null);
        GuestValidatorKt.sanitizeGuest(hotelDeepLinkCopy$default);
        DateValidatorKt.sanitizeDates(hotelDeepLinkCopy$default, this.calendarRules, this.flavourFeatureConfig);
        return hotelDeepLinkCopy$default;
    }
}
