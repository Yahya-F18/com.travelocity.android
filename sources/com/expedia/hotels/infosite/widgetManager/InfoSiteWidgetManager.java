package com.expedia.hotels.infosite.widgetManager;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.packages.PackagesErrorData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSiteWidgetManager.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\b\u0010\u000e\u001a\u00020\u0006H&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&Jj\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\u001e2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010#2\u001a\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100%\u0018\u00010#H&¨\u0006&"}, m122960d2 = {"Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "", "showHotelFavoriteIcon", "", "shouldShowShareIcon", "changeAction", "", "resultsTemplateActions", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "isChangeDatesEnabled", "showPackagesNewPathErrorScreen", "navigateFromHotelDetailsToErrorScreen", "errorData", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "navigateToPackagesSearchScreen", "getLOBForReviewsScreen", "", "isPropertyPriceVisible", "showSTPPriceInRooms", "isPackageHotel", "isPreBundlePackageHotel", "shouldShowLoyalty", "shouldShowPriceDetails", "shouldShowPriceSummary", "shouldShowSimilarProperties", "getShareData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "offerResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "imageUrl", "", "evaluatedBucketId", "isScreenshotSharing", "regionId", "multiRoomAdults", "", "multiRoomChildren", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface InfoSiteWidgetManager {

    /* compiled from: InfoSiteWidgetManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ ShareData getShareData$default(InfoSiteWidgetManager infoSiteWidgetManager, HotelOffersResponse hotelOffersResponse, String str, String str2, boolean z14, String str3, Map map, Map map2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getShareData");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            String str4 = str;
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            return infoSiteWidgetManager.getShareData(hotelOffersResponse, str4, str2, z14, str3, map, map2);
        }
    }

    void changeAction(@NotNull ResultsTemplateActions resultsTemplateActions);

    int getLOBForReviewsScreen();

    @NotNull
    ShareData getShareData(@NotNull HotelOffersResponse offerResponse, String imageUrl, @NotNull String evaluatedBucketId, boolean isScreenshotSharing, String regionId, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren);

    boolean isChangeDatesEnabled();

    boolean isPackageHotel();

    boolean isPreBundlePackageHotel();

    boolean isPropertyPriceVisible();

    void navigateFromHotelDetailsToErrorScreen(PackagesErrorData errorData);

    void navigateToPackagesSearchScreen();

    boolean shouldShowLoyalty();

    boolean shouldShowPriceDetails();

    boolean shouldShowPriceSummary();

    boolean shouldShowShareIcon();

    boolean shouldShowSimilarProperties();

    boolean showHotelFavoriteIcon();

    boolean showPackagesNewPathErrorScreen();

    boolean showSTPPriceInRooms();
}
