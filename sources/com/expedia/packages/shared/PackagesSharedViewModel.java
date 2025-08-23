package com.expedia.packages.shared;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.data.packages.CarSearchCriteria;
import com.expedia.bookings.data.packages.MultiItemSearchContext;
import com.expedia.bookings.data.packages.MultiItemSessionData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.packages.details.PackagesDetailsDataHandler;
import com.expedia.packages.search.PackagesSearchHandler;
import com.expedia.packages.shared.data.SelectedProducts;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.util.Optional;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;

/* compiled from: PackagesSharedViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0004H&¢\u0006\u0004\b\u001a\u0010\bJ=\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH&¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0%0$H&¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H&¢\u0006\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00106\u001a\u0002038&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001e\u0010<\u001a\u0004\u0018\u0001078&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010A\u001a\u0004\u0018\u00010\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001e\u0010H\u001a\u0004\u0018\u00010\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010>\"\u0004\bG\u0010@R\u001c\u0010M\u001a\u00020\u00108&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010S\u001a\u00020N8&@&X¦\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0014\u0010T\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010JR\u0014\u0010U\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010JR\u0014\u0010V\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010JR\u0014\u0010W\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010J¨\u0006X"}, m122960d2 = {"Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "<init>", "()V", "Lws3/q;", "Lcom/expedia/util/Optional;", "Lcom/expedia/bookings/data/packages/MultiItemSessionData;", "getInitiateSessionResultSubscription", "()Lws3/q;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "getPackageSearchParams", "()Lcom/expedia/bookings/data/packages/PackageSearchParams;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "session", "Lcom/expedia/packages/shared/PkgScreen;", "pkgScreen", "", "setNextScreen", "", "setSession", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;Lcom/expedia/packages/shared/PkgScreen;Z)V", "getSession", "(Lcom/expedia/packages/shared/PkgScreen;)Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getOrSetSessionFromMisID", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "getPrimersResponseSubject", "", "dealMarker", "sessionId", "priceToken", "Lcom/expedia/packages/shared/data/SelectedProducts;", "selectProducts", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/shared/data/SelectedProducts;)Lws3/q;", "primers", "(Ljava/lang/String;Ljava/lang/String;)V", "Lvt3/b;", "Lkotlin/Pair;", "getSessionIDAndPriceTokenSubscription", "()Lvt3/b;", "Lcom/expedia/bookings/data/packages/MultiItemSearchContext;", "searchContext", "setSearchContext", "(Lcom/expedia/bookings/data/packages/MultiItemSearchContext;)V", "Lcom/expedia/bookings/data/packages/CarSearchCriteria;", "getCarSearchContext", "()Lcom/expedia/bookings/data/packages/CarSearchCriteria;", "Lcom/expedia/packages/search/PackagesSearchHandler;", "getSearchHandler", "()Lcom/expedia/packages/search/PackagesSearchHandler;", "searchHandler", "Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "getFlightsRateDetailsFragmentDataHandler", "()Lcom/expedia/packages/details/PackagesDetailsDataHandler;", "flightsRateDetailsFragmentDataHandler", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "getChangeFlightAction", "()Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "setChangeFlightAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;)V", "changeFlightAction", "getChangeHotelSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setChangeHotelSessionInfo", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "changeHotelSessionInfo", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "getPackageErrorDetails", "()Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packageErrorDetails", "getPrimersCallSessionInfo", "setPrimersCallSessionInfo", "primersCallSessionInfo", "getNavigateFromFlightsToHotels", "()Z", "setNavigateFromFlightsToHotels", "(Z)V", "navigateFromFlightsToHotels", "Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;", "getMultiItemSessionInitializer", "()Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;", "setMultiItemSessionInitializer", "(Lcom/expedia/packages/shared/PackageMultiItemSessionInitializer;)V", "multiItemSessionInitializer", "isAppShellMotionEnabled", "isSharedUIUdpEnabled", "isPackagesNativeDeepLinkEnabled", "isPackagesFlightDetailsLinkTnlEnabled", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesSharedViewModel extends FlightsSharedViewModel {
    public static final int $stable = 0;

    public static /* synthetic */ void setSession$default(PackagesSharedViewModel packagesSharedViewModel, MultiItemSessionInfo multiItemSessionInfo, PkgScreen pkgScreen, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSession");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        packagesSharedViewModel.setSession(multiItemSessionInfo, pkgScreen, z14);
    }

    public abstract CarSearchCriteria getCarSearchContext();

    public abstract ResultsTemplateActions.PackagesStepIndicatorItemAction getChangeFlightAction();

    public abstract MultiItemSessionInfo getChangeHotelSessionInfo();

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public abstract PackagesDetailsDataHandler getFlightsRateDetailsFragmentDataHandler();

    @NotNull
    public abstract AbstractC80849q<Optional<MultiItemSessionData>> getInitiateSessionResultSubscription();

    @NotNull
    public abstract PackageMultiItemSessionInitializer getMultiItemSessionInitializer();

    public abstract boolean getNavigateFromFlightsToHotels();

    public abstract MultiItemSessionInfo getOrSetSessionFromMisID(@NotNull PkgScreen pkgScreen);

    @NotNull
    public abstract PackagesErrorDetails getPackageErrorDetails();

    @NotNull
    public abstract PackageSearchParams getPackageSearchParams();

    public abstract MultiItemSessionInfo getPrimersCallSessionInfo();

    @NotNull
    public abstract AbstractC80849q<EGResult<ShoppingPathPrimers>> getPrimersResponseSubject();

    @Override // com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel
    @NotNull
    public abstract PackagesSearchHandler getSearchHandler();

    public abstract MultiItemSessionInfo getSession(@NotNull PkgScreen pkgScreen);

    @NotNull
    public abstract C78332b<Pair<String, String>> getSessionIDAndPriceTokenSubscription();

    public abstract boolean isAppShellMotionEnabled();

    public abstract boolean isPackagesFlightDetailsLinkTnlEnabled();

    public abstract boolean isPackagesNativeDeepLinkEnabled();

    public abstract boolean isSharedUIUdpEnabled();

    public abstract void primers(@NotNull String sessionId, @NotNull String priceToken);

    @NotNull
    public abstract AbstractC80849q<EGResult<MultiItemSessionData>> selectProducts(String dealMarker, @NotNull String sessionId, @NotNull String priceToken, @NotNull SelectedProducts selectProducts);

    public abstract void setChangeFlightAction(ResultsTemplateActions.PackagesStepIndicatorItemAction packagesStepIndicatorItemAction);

    public abstract void setChangeHotelSessionInfo(MultiItemSessionInfo multiItemSessionInfo);

    public abstract void setMultiItemSessionInitializer(@NotNull PackageMultiItemSessionInitializer packageMultiItemSessionInitializer);

    public abstract void setNavigateFromFlightsToHotels(boolean z14);

    public abstract void setPrimersCallSessionInfo(MultiItemSessionInfo multiItemSessionInfo);

    public abstract void setSearchContext(@NotNull MultiItemSearchContext searchContext);

    public abstract void setSession(@NotNull MultiItemSessionInfo session, @NotNull PkgScreen pkgScreen, boolean setNextScreen);
}
