package com.expedia.packages.hotels.results;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSelectedData;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import gc2.ProductActionParamFragment;
import kotlin.Metadata;
import kotlin.Pair;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import xs3.C83961b;

/* compiled from: PackagesHotelResultsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u001c0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001e¨\u0006%"}, m122960d2 = {"Lcom/expedia/packages/hotels/results/PackagesHotelResultsFragmentViewModel;", "", "", "passAndUpdateHotelSessionInfo", "()V", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelSearchParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getMultiItemSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "Lmd0/ge3;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "updateFilterCriteria", "(Lmd0/ge3;)V", "", "shouldShowPackagesNewLoading", "()Z", "Lgc2/f;", "data", "isInBoundFlight", "defaultChangeFlightAction", "(Lgc2/f;Z)V", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "Lvt3/a;", "Lkotlin/Pair;", "getResultsReceived", "()Lvt3/a;", "resultsReceived", "getSessionInfoSubject", "sessionInfoSubject", "Lcom/expedia/bookings/data/hotels/HotelSelectedData;", "getHotelSelectedSubject", "hotelSelectedSubject", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesHotelResultsFragmentViewModel {
    void defaultChangeFlightAction(@NotNull ProductActionParamFragment data, boolean isInBoundFlight);

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    HotelSearchParams getHotelSearchParams();

    @NotNull
    C78331a<HotelSelectedData> getHotelSelectedSubject();

    MultiItemSessionInfo getMultiItemSessionInfo();

    @NotNull
    C78331a<Pair<MultiItemSessionInfo, HotelSearchParams>> getResultsReceived();

    @NotNull
    C78331a<MultiItemSessionInfo> getSessionInfoSubject();

    void passAndUpdateHotelSessionInfo();

    boolean shouldShowPackagesNewLoading();

    void updateFilterCriteria(ShoppingSearchCriteriaInput packageSearchParams);
}
