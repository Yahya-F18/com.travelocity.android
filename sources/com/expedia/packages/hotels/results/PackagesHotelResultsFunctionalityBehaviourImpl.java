package com.expedia.packages.hotels.results;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesHotelResultsFunctionalityBehaviourImpl.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/packages/hotels/results/PackagesHotelResultsFunctionalityBehaviourImpl;", "Lcom/expedia/hotels/searchresults/helpers/HotelResultsFunctionalityBehaviour;", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "packagesErrorDetails", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packagesNavigationSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "resultsTemplateActions", "", "changeAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "", "shouldShowFavouritesMenuItem", "()Z", "shouldShowStepIndicator", "isShopWithPointsEnabled", "shouldShowUDSSwitch", "Lmd0/xx1;", "getLineOfBusiness", "()Lmd0/xx1;", "showPackagesNewPathErrorScreen", "Lcom/expedia/bookings/data/packages/PackagesErrorAction;", "packagesErrorAction", "navigateFromHotelResultsToErrorScreen", "(Lcom/expedia/bookings/data/packages/PackagesErrorAction;)V", "navigateToPackagesSearchScreen", "()V", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "getPackagesErrorDetails", "()Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getPackagesNavigationSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesHotelResultsFunctionalityBehaviourImpl implements HotelResultsFunctionalityBehaviour {
    public static final int $stable = 8;

    @NotNull
    private final PackagesErrorDetails packagesErrorDetails;

    @NotNull
    private final PackagesNavigationSource packagesNavigationSource;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: PackagesHotelResultsFunctionalityBehaviourImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackagesErrorAction.values().length];
            try {
                iArr[PackagesErrorAction.HOTEL_SEARCH_NO_RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackagesErrorAction.HOTEL_MAP_SEARCH_NO_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackagesErrorAction.HOTEL_FILTER_NO_RESULTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackagesErrorAction.HOTEL_PINNED_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PackagesHotelResultsFunctionalityBehaviourImpl(@NotNull PackagesErrorDetails packagesErrorDetails, @NotNull PackagesNavigationSource packagesNavigationSource, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(packagesErrorDetails, "packagesErrorDetails");
        Intrinsics.checkNotNullParameter(packagesNavigationSource, "packagesNavigationSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.packagesErrorDetails = packagesErrorDetails;
        this.packagesNavigationSource = packagesNavigationSource;
        this.stringSource = stringSource;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public void changeAction(@NotNull ResultsTemplateActions resultsTemplateActions) {
        Intrinsics.checkNotNullParameter(resultsTemplateActions, "resultsTemplateActions");
        this.packagesNavigationSource.handleChangeAction(resultsTemplateActions);
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    @NotNull
    public xx1 getLineOfBusiness() {
        return xx1.f206409m;
    }

    @NotNull
    public final PackagesErrorDetails getPackagesErrorDetails() {
        return this.packagesErrorDetails;
    }

    @NotNull
    public final PackagesNavigationSource getPackagesNavigationSource() {
        return this.packagesNavigationSource;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean isShopWithPointsEnabled() {
        return false;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public void navigateFromHotelResultsToErrorScreen(@NotNull PackagesErrorAction packagesErrorAction) {
        String strFetch;
        String strFetch2;
        String strFetch3;
        String strFetch4;
        String strFetch5;
        Intrinsics.checkNotNullParameter(packagesErrorAction, "packagesErrorAction");
        int i14 = WhenMappings.$EnumSwitchMapping$0[packagesErrorAction.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                strFetch3 = this.stringSource.fetch(C10001R.string.error_no_result_message);
                strFetch4 = this.stringSource.fetch(C10001R.string.edit_search);
                strFetch5 = this.stringSource.fetch(C15181R.string.visible_map_area);
            } else if (i14 == 3) {
                strFetch = this.stringSource.fetch(C10001R.string.error_no_filter_result_message);
                strFetch2 = this.stringSource.fetch(C10001R.string.reset_filter);
            } else if (i14 != 4) {
                strFetch3 = null;
                strFetch5 = "";
                strFetch4 = strFetch5;
            } else {
                strFetch = this.stringSource.fetch(C10001R.string.error_no_pinned_result_message);
                strFetch2 = this.stringSource.fetch(C10001R.string.nearby_results);
            }
            this.packagesErrorDetails.setErrorData(PkgScreen.HSR, "", "", new PackagesErrorData("", strFetch5, strFetch3, strFetch4, null, null, null, C41077t.m123590j(), packagesErrorAction));
            this.packagesNavigationSource.navigateFromHotelResultsToErrorScreen();
        }
        strFetch = this.stringSource.fetch(C10001R.string.error_no_result_message);
        strFetch2 = this.stringSource.fetch(C10001R.string.edit_search);
        strFetch3 = strFetch;
        strFetch4 = strFetch2;
        strFetch5 = "";
        this.packagesErrorDetails.setErrorData(PkgScreen.HSR, "", "", new PackagesErrorData("", strFetch5, strFetch3, strFetch4, null, null, null, C41077t.m123590j(), packagesErrorAction));
        this.packagesNavigationSource.navigateFromHotelResultsToErrorScreen();
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public void navigateToPackagesSearchScreen() {
        this.packagesNavigationSource.navigateToSearch();
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean shouldShowFavouritesMenuItem() {
        return false;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean shouldShowStepIndicator() {
        return true;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean shouldShowUDSSwitch() {
        return false;
    }

    @Override // com.expedia.hotels.searchresults.helpers.HotelResultsFunctionalityBehaviour
    public boolean showPackagesNewPathErrorScreen() {
        return true;
    }
}
