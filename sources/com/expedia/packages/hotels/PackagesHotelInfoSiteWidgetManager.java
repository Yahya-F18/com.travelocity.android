package com.expedia.packages.hotels;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.packages.hotels.helpers.PackageHotelDetailsHelper;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesHotelInfoSiteWidgetManager.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0016J\b\u0010$\u001a\u00020\u001cH\u0016J\u0012\u0010%\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020\u001fH\u0016J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u001cH\u0016J\b\u0010,\u001a\u00020\u001cH\u0016J\b\u0010-\u001a\u00020\u001cH\u0016J\b\u0010.\u001a\u00020\u001cH\u0016J\b\u0010/\u001a\u00020\u001cH\u0016J\b\u00100\u001a\u00020\u001cH\u0016J\b\u00101\u001a\u00020\u001cH\u0016Jf\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u00192\u0006\u00107\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u001c2\b\u00109\u001a\u0004\u0018\u00010\u00192\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0018\u00010;2\u001a\u0010<\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0=\u0018\u00010;H\u0016J\b\u0010>\u001a\u00020\u0019H\u0002J\u0010\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020AH\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, m122960d2 = {"Lcom/expedia/packages/hotels/PackagesHotelInfoSiteWidgetManager;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "navigationSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "pkgSearchVm", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "posInfo", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "brandNameProvider", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "<init>", "(Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "getNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "packagesErrorDetails", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "getPackagesErrorDetails", "()Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "setPackagesErrorDetails", "(Lcom/expedia/packages/statemanagers/PackagesErrorDetails;)V", "packageHotelDetailsHelper", "Lcom/expedia/packages/hotels/helpers/PackageHotelDetailsHelper;", "countryCode", "", "brandName", "showHotelFavoriteIcon", "", "shouldShowShareIcon", "changeAction", "", "resultsTemplateActions", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "isChangeDatesEnabled", "showPackagesNewPathErrorScreen", "isPropertyPriceVisible", "navigateFromHotelDetailsToErrorScreen", "errorData", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "navigateToPackagesSearchScreen", "getLOBForReviewsScreen", "", "showSTPPriceInRooms", "isPackageHotel", "isPreBundlePackageHotel", "shouldShowPriceSummary", "shouldShowPriceDetails", "shouldShowLoyalty", "shouldShowSimilarProperties", "getShareData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "offerResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse;", "imageUrl", "evaluatedBucketId", "isScreenshotSharing", "regionId", "multiRoomAdults", "", "multiRoomChildren", "", "getBucketId", "getBucketIdFromTnLValue", "tnLMVTValue", "Lcom/expedia/bookings/data/tnl/TnLMVTValue;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesHotelInfoSiteWidgetManager implements InfoSiteWidgetManager {
    public static final int $stable = 8;

    @NotNull
    private final String brandName;

    @NotNull
    private final BrandNameSource brandNameProvider;

    @NotNull
    private final String countryCode;
    private final PackagesNavigationSource navigationSource;

    @NotNull
    private final PackageHotelDetailsHelper packageHotelDetailsHelper;
    public PackagesErrorDetails packagesErrorDetails;

    @NotNull
    private final PackagesSharedViewModel pkgSearchVm;

    @NotNull
    private final IPOSInfoProvider posInfo;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PackagesHotelInfoSiteWidgetManager(PackagesNavigationSource packagesNavigationSource, @NotNull TnLEvaluator tnLEvaluator, @NotNull PackagesSharedViewModel pkgSearchVm, @NotNull IPOSInfoProvider posInfo, @NotNull BrandNameSource brandNameProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(pkgSearchVm, "pkgSearchVm");
        Intrinsics.checkNotNullParameter(posInfo, "posInfo");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.navigationSource = packagesNavigationSource;
        this.tnLEvaluator = tnLEvaluator;
        this.pkgSearchVm = pkgSearchVm;
        this.posInfo = posInfo;
        this.brandNameProvider = brandNameProvider;
        this.packageHotelDetailsHelper = new PackageHotelDetailsHelper();
        this.countryCode = posInfo.getTwoLetterCountryCode();
        this.brandName = brandNameProvider.getBrandConfigFlavor();
    }

    private final String getBucketId() {
        return Intrinsics.m123810e(this.brandName, "hcom") ? getBucketIdFromTnLValue(TnLMVTValue.HCOM_IN_APP_SHARING_OPTIMIZATION) : "0";
    }

    private final String getBucketIdFromTnLValue(TnLMVTValue tnLMVTValue) {
        return this.tnLEvaluator.isVariantOne(tnLMVTValue, true) ? "1" : this.tnLEvaluator.isVariantTwo(tnLMVTValue, true) ? "2" : this.tnLEvaluator.isVariantNth(tnLMVTValue, 3, true) ? Constants.PROMOTION_ID : "0";
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public void changeAction(@NotNull ResultsTemplateActions resultsTemplateActions) {
        Intrinsics.checkNotNullParameter(resultsTemplateActions, "resultsTemplateActions");
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        if (packagesNavigationSource != null) {
            packagesNavigationSource.handleChangeAction(resultsTemplateActions);
        }
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public int getLOBForReviewsScreen() {
        return 1;
    }

    public final PackagesNavigationSource getNavigationSource() {
        return this.navigationSource;
    }

    @NotNull
    public final PackagesErrorDetails getPackagesErrorDetails() {
        PackagesErrorDetails packagesErrorDetails = this.packagesErrorDetails;
        if (packagesErrorDetails != null) {
            return packagesErrorDetails;
        }
        Intrinsics.m123828w("packagesErrorDetails");
        return null;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    @NotNull
    public ShareData getShareData(@NotNull HotelOffersResponse offerResponse, String imageUrl, @NotNull String evaluatedBucketId, boolean isScreenshotSharing, String regionId, Map<Integer, Integer> multiRoomAdults, Map<Integer, ? extends List<Integer>> multiRoomChildren) {
        Intrinsics.checkNotNullParameter(offerResponse, "offerResponse");
        Intrinsics.checkNotNullParameter(evaluatedBucketId, "evaluatedBucketId");
        return this.packageHotelDetailsHelper.getSharedData(offerResponse, this.brandNameProvider.getBrandName(), this.pkgSearchVm, getBucketId(), regionId);
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isChangeDatesEnabled() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isPackageHotel() {
        return true;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isPreBundlePackageHotel() {
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        if (packagesNavigationSource != null) {
            return packagesNavigationSource.isPackagesSearchResultsFragmentPresent();
        }
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean isPropertyPriceVisible() {
        return this.navigationSource == null;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public void navigateFromHotelDetailsToErrorScreen(PackagesErrorData errorData) {
        PackagesErrorDetails.DefaultImpls.setErrorData$default(getPackagesErrorDetails(), PkgScreen.HIS, null, null, errorData, 6, null);
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        if (packagesNavigationSource != null) {
            packagesNavigationSource.navigateFromHotelDetailsToErrorScreen();
        }
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public void navigateToPackagesSearchScreen() {
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        if (packagesNavigationSource != null) {
            packagesNavigationSource.navigateToSearch();
        }
    }

    public final void setPackagesErrorDetails(@NotNull PackagesErrorDetails packagesErrorDetails) {
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "<set-?>");
        this.packagesErrorDetails = packagesErrorDetails;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowLoyalty() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowPriceDetails() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowPriceSummary() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowShareIcon() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.PACKAGES_SHAREABLE_LINK_HOTEL, false, 2, null);
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean shouldShowSimilarProperties() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean showHotelFavoriteIcon() {
        return false;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean showPackagesNewPathErrorScreen() {
        return this.navigationSource != null;
    }

    @Override // com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager
    public boolean showSTPPriceInRooms() {
        return false;
    }
}
