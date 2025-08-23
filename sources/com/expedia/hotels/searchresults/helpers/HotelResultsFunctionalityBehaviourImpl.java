package com.expedia.hotels.searchresults.helpers;

import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelResultsFunctionalityBehaviourImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0003¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviourImpl;", "Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "<init>", "()V", "", "shouldShowFavouritesMenuItem", "()Z", "shouldShowStepIndicator", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "resultsTemplateActions", "", "changeAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "isShopWithPointsEnabled", "shouldShowUDSSwitch", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", "showPackagesNewPathErrorScreen", "Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "packagesErrorAction", "navigateFromHotelResultsToErrorScreen", "(Lcom/expedia/bookings/data/packages/PackagesErrorAction;)V", "navigateToPackagesSearchScreen", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelResultsFunctionalityBehaviourImpl implements HotelResultsFunctionalityBehaviour {
    public static final int $stable = 0;

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public void changeAction(@NotNull ResultsTemplateActions resultsTemplateActions) {
        Intrinsics.checkNotNullParameter(resultsTemplateActions, "resultsTemplateActions");
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    @NotNull
    public xx1 getLineOfBusiness() {
        return xx1.f206408l;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean isShopWithPointsEnabled() {
        return true;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public void navigateFromHotelResultsToErrorScreen(@NotNull PackagesErrorAction packagesErrorAction) {
        Intrinsics.checkNotNullParameter(packagesErrorAction, "packagesErrorAction");
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean shouldShowFavouritesMenuItem() {
        return true;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean shouldShowStepIndicator() {
        return false;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean shouldShowUDSSwitch() {
        return true;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean showPackagesNewPathErrorScreen() {
        return false;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public void navigateToPackagesSearchScreen() {
    }
}
