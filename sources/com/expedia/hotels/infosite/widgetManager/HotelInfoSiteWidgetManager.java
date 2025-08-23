package com.expedia.hotels.infosite.widgetManager;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pq2.C60876a;

/* compiled from: HotelInfoSiteWidgetManager.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016Jf\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\"2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010'2\u001a\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150)\u0018\u00010'H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m122960d2 = {"Lcom/expedia/hotels/infosite/widgetManager/HotelInfoSiteWidgetManager;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "showHotelFavoriteIcon", "", "shouldShowShareIcon", "changeAction", "", "resultsTemplateActions", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "isChangeDatesEnabled", "showPackagesNewPathErrorScreen", "isPropertyPriceVisible", "navigateFromHotelDetailsToErrorScreen", "errorData", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "navigateToPackagesSearchScreen", "getLOBForReviewsScreen", "", "showSTPPriceInRooms", "isPackageHotel", "isPreBundlePackageHotel", "shouldShowPriceDetails", "shouldShowLoyalty", "shouldShowPriceSummary", "shouldShowSimilarProperties", "getShareData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "offerResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "imageUrl", "", "evaluatedBucketId", "isScreenshotSharing", "regionId", "multiRoomAdults", "", "multiRoomChildren", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelInfoSiteWidgetManager implements InfoSiteWidgetManager {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public HotelInfoSiteWidgetManager(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public void changeAction(@NotNull ResultsTemplateActions resultsTemplateActions) {
        Intrinsics.checkNotNullParameter(resultsTemplateActions, "resultsTemplateActions");
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public int getLOBForReviewsScreen() {
        return 2;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    @NotNull
    public ShareData getShareData(@NotNull HotelOffersResponse offerResponse, String imageUrl, @NotNull String evaluatedBucketId, boolean isScreenshotSharing, String regionId, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        Intrinsics.checkNotNullParameter(evaluatedBucketId, "evaluatedBucketId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = offerResponse.hotelId;
        String str2 = offerResponse.hotelName;
        String str3 = str2 == null ? "" : str2;
        String str4 = offerResponse.parentRegion;
        String str5 = (str4 == null && (str4 = offerResponse.hotelCity) == null) ? "" : str4;
        String str6 = str + ";Hotels.Infosite";
        String str7 = offerResponse.checkInDate;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("startDate", str7);
        String str8 = offerResponse.checkOutDate;
        if (str8 == null) {
            str8 = "";
        }
        linkedHashMap.put("endDate", str8);
        C60876a.m190252d(linkedHashMap, multiRoomAdults, multiRoomChildren);
        String str9 = imageUrl == null ? "" : imageUrl;
        Intrinsics.m123812g(str);
        Intrinsics.m123812g(str);
        return new ShareData.HotelInfo(str3, str5, str9, str, str6, evaluatedBucketId, linkedHashMap, regionId, isScreenshotSharing, str);
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isChangeDatesEnabled() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isPackageHotel() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isPreBundlePackageHotel() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isPropertyPriceVisible() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowLoyalty() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowPriceDetails() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowPriceSummary() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowShareIcon() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue = TnLMVTValue.SHARE_BUTTON_HOTEL_PDP;
        return tnLEvaluator.isControl(tnLMVTValue, true) || this.tnLEvaluator.isVariantOne(tnLMVTValue, true);
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowSimilarProperties() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean showHotelFavoriteIcon() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean showPackagesNewPathErrorScreen() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean showSTPPriceInRooms() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public void navigateToPackagesSearchScreen() {
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public void navigateFromHotelDetailsToErrorScreen(PackagesErrorData errorData) {
    }
}
