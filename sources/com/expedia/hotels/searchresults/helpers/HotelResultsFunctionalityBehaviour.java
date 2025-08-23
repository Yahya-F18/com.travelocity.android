package com.expedia.hotels.searchresults.helpers;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import kotlin.Metadata;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelResultsFunctionalityBehaviour.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "", "", "shouldShowFavouritesMenuItem", "()Z", "shouldShowStepIndicator", "isShopWithPointsEnabled", "shouldShowUDSSwitch", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "resultsTemplateActions", "", "changeAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "showPackagesNewPathErrorScreen", "Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "packagesErrorAction", "navigateFromHotelResultsToErrorScreen", "(Lcom/expedia/bookings/data/packages/PackagesErrorAction;)V", "navigateToPackagesSearchScreen", "()V", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface HotelResultsFunctionalityBehaviour {
    void changeAction(@NotNull ResultsTemplateActions resultsTemplateActions);

    @NotNull
    xx1 getLineOfBusiness();

    boolean isShopWithPointsEnabled();

    void navigateFromHotelResultsToErrorScreen(@NotNull PackagesErrorAction packagesErrorAction);

    void navigateToPackagesSearchScreen();

    boolean shouldShowFavouritesMenuItem();

    boolean shouldShowStepIndicator();

    boolean shouldShowUDSSwitch();

    boolean showPackagesNewPathErrorScreen();
}
