package com.expedia.deeplink.lodging;

import com.expedia.bookings.apollographql.Property.fragment.PropertyData;
import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.data.lodging.LodgingDetailParams;
import com.expedia.deeplink.handler.ShoppingDeepLinkHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PropertyTravelAdTrackingInfoInput;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingDetailDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lokhttp3/HttpUrl;", "deepLink", "Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;", "shoppingDeepLinkHandler", "Lcom/expedia/data/lodging/LodgingDetailParams;", "parseLodgingDetailsDeepLink", "(Lokhttp3/HttpUrl;Lcom/expedia/deeplink/handler/ShoppingDeepLinkHandler;)Lcom/expedia/data/lodging/LodgingDetailParams;", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "adTrackingInfo", "Lmd0/m33;", "parseAdTrackingInfoInput", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;)Lmd0/m33;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingDetailDeepLinkParserKt {
    @NotNull
    public static final PropertyTravelAdTrackingInfoInput parseAdTrackingInfoInput(@NotNull PropertyData.TrackingInfo adTrackingInfo) {
        Intrinsics.checkNotNullParameter(adTrackingInfo, "adTrackingInfo");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertyTravelAdTrackingInfoInput(companion.m146519c(adTrackingInfo.getBeaconIssued()), companion.m146519c(adTrackingInfo.getCandidateHmGuid()), companion.m146519c(adTrackingInfo.getPosition()), companion.m146519c(adTrackingInfo.getRank()), companion.m146519c(adTrackingInfo.getSlots()), companion.m146519c(adTrackingInfo.getTestVersionOverride()), adTrackingInfo.getTrackingData());
    }

    @NotNull
    public static final LodgingDetailParams parseLodgingDetailsDeepLink(@NotNull HttpUrl deepLink, @NotNull ShoppingDeepLinkHandler shoppingDeepLinkHandler) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(shoppingDeepLinkHandler, "shoppingDeepLinkHandler");
        LodgingDetailParams.Builder builder = new LodgingDetailParams.Builder();
        DeepLink deepLink2 = shoppingDeepLinkHandler.parseDeepLink(deepLink, false);
        if (deepLink2 instanceof HotelDeepLink) {
            HotelDeepLink hotelDeepLink = (HotelDeepLink) deepLink2;
            String hotelId = hotelDeepLink.getHotelId();
            if (hotelId == null) {
                hotelId = "";
            }
            builder.setId(hotelId);
            builder.setMCTC(hotelDeepLink.getMctc());
            builder.lodgingSearchParams(LodgingResultsDeepLinkParserKt.parseLodgingSearchParams(hotelDeepLink, shoppingDeepLinkHandler));
            PropertyData.TrackingInfo adTrackingInfo = hotelDeepLink.getAdTrackingInfo();
            if (adTrackingInfo != null) {
                builder.adTrackingInfoInput(parseAdTrackingInfoInput(adTrackingInfo));
            }
        }
        return builder.build();
    }
}
