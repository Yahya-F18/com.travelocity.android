package com.expedia.packages.error;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.packages.PackagesErrorAction;
import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.packages.C16389R;
import com.expedia.packages.error.tracking.PackagesErrorTracking;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0016J\u0018\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m122960d2 = {"Lcom/expedia/packages/error/PackagesErrorFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "sharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "errorDetails", "Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "errorTrackingImpl", "Lcom/expedia/packages/error/tracking/PackagesErrorTracking;", "toolbarDataProvider", "Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/packages/statemanagers/PackagesErrorDetails;Lcom/expedia/packages/error/tracking/PackagesErrorTracking;Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;)V", "navigationSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "searchParams", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "setNavigationSource", "", "Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;", "getToolbarTitle", "", "getToolbarSubTitle", "getErrorImage", "", "getErrorHeading", "getErrorBody", "getErrorButtonText", "handleErrorButtonClick", "trackErrorAction", "handleBackClick", "getPackagesToolbarData", "Lkotlin/Pair;", "isFromPackage", "", "isNoNearbyFlightsFoundError", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesErrorFragmentViewModel extends ErrorFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final PackagesErrorDetails errorDetails;

    @NotNull
    private final PackagesErrorTracking errorTrackingImpl;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;
    private PackagesNavigationSource navigationSource;

    @NotNull
    private final PackageSearchParams searchParams;

    @NotNull
    private final PackagesSharedViewModel sharedViewModel;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final PackageToolbarDataProvider toolbarDataProvider;

    /* compiled from: PackagesErrorFragmentViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PkgScreen.values().length];
            try {
                iArr[PkgScreen.HSR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PkgScreen.HIS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PkgScreen.UDP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PkgScreen.FSR2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PackagesErrorAction.values().length];
            try {
                iArr2[PackagesErrorAction.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PackagesErrorAction.GO_TO_SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PackagesErrorAction.HOTEL_FILTER_NO_RESULTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public PackagesErrorFragmentViewModel(@NotNull PackagesSharedViewModel sharedViewModel, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull StringSource stringSource, @NotNull PackagesErrorDetails errorDetails, @NotNull PackagesErrorTracking errorTrackingImpl, @NotNull PackageToolbarDataProvider toolbarDataProvider) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(errorDetails, "errorDetails");
        Intrinsics.checkNotNullParameter(errorTrackingImpl, "errorTrackingImpl");
        Intrinsics.checkNotNullParameter(toolbarDataProvider, "toolbarDataProvider");
        this.sharedViewModel = sharedViewModel;
        this.namedDrawableFinder = namedDrawableFinder;
        this.stringSource = stringSource;
        this.errorDetails = errorDetails;
        this.errorTrackingImpl = errorTrackingImpl;
        this.toolbarDataProvider = toolbarDataProvider;
        this.searchParams = sharedViewModel.getPackageSearchParams();
    }

    private final void trackErrorAction() {
        PackagesErrorData errorData = this.errorDetails.getErrorData();
        if ((errorData != null ? errorData.getLinkName() : null) != null && errorData.getReferrerId() != null) {
            PackagesErrorTracking packagesErrorTracking = this.errorTrackingImpl;
            String linkName = errorData.getLinkName();
            Intrinsics.m123813h(linkName, "null cannot be cast to non-null type kotlin.String");
            String referrerId = errorData.getReferrerId();
            Intrinsics.m123813h(referrerId, "null cannot be cast to non-null type kotlin.String");
            packagesErrorTracking.trackClickEvent(C41062e.m123518e(new Pair(linkName, referrerId)), this.errorDetails.getScreen());
        }
        this.errorTrackingImpl.clearExtensions();
        PackagesErrorDetails packagesErrorDetails = this.errorDetails;
        packagesErrorDetails.setErrorData(packagesErrorDetails.getScreen(), null, null, null);
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    @NotNull
    public String getErrorBody() {
        String body;
        PackagesErrorData errorData = this.errorDetails.getErrorData();
        return (errorData == null || (body = errorData.getBody()) == null) ? this.stringSource.fetch(C16389R.string.packages_default_error_body) : body;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    @NotNull
    public String getErrorButtonText() {
        String errorButton;
        PackagesErrorData errorData = this.errorDetails.getErrorData();
        return (errorData == null || (errorButton = errorData.getErrorButton()) == null) ? this.stringSource.fetch(C16389R.string.back_to_search) : errorButton;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    @NotNull
    public String getErrorHeading() {
        String heading;
        PackagesErrorData errorData = this.errorDetails.getErrorData();
        return (errorData == null || (heading = errorData.getHeading()) == null) ? this.stringSource.fetch(C10001R.string.default_results_screen_error_heading) : heading;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public int getErrorImage() {
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        PackagesErrorData errorData = this.errorDetails.getErrorData();
        Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName(errorData != null ? errorData.getIcon() : null);
        return iconDrawableIdFromName != null ? iconDrawableIdFromName.intValue() : C18515R.drawable.icon__search;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public Pair<String, String> getPackagesToolbarData() {
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    @NotNull
    public String getToolbarSubTitle() {
        String errorToolbarSubTitle;
        return (this.errorDetails.getScreen() != PkgScreen.UDP || (errorToolbarSubTitle = this.errorDetails.getErrorToolbarSubTitle()) == null) ? "" : errorToolbarSubTitle;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    @NotNull
    public String getToolbarTitle() {
        String errorToolbarTitle;
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.errorDetails.getScreen().ordinal()];
        return i14 != 1 ? i14 != 2 ? (i14 == 3 && (errorToolbarTitle = this.errorDetails.getErrorToolbarTitle()) != null) ? errorToolbarTitle : "" : this.toolbarDataProvider.getToolbarData(PkgScreen.HIS, this.searchParams).getTitle() : this.toolbarDataProvider.getToolbarData(PkgScreen.HSR, this.searchParams).getTitle();
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public void handleBackClick() {
        PackagesNavigationSource packagesNavigationSource = this.navigationSource;
        if (packagesNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            packagesNavigationSource = null;
        }
        packagesNavigationSource.navigateUp();
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public void handleErrorButtonClick() {
        String sessionId;
        MultiItemSessionInfo errorButtonSessionInfo;
        MultiItemSessionInfo errorButtonSessionInfo2;
        PackagesErrorData errorData = this.errorDetails.getErrorData();
        PackagesNavigationSource packagesNavigationSource = null;
        PackagesNavigationSource packagesNavigationSource2 = null;
        PackagesNavigationSource packagesNavigationSource3 = null;
        PackagesNavigationSource packagesNavigationSource4 = null;
        PackagesNavigationSource packagesNavigationSource5 = null;
        PackagesNavigationSource packagesNavigationSource6 = null;
        sessionId = null;
        String sessionId2 = null;
        PackagesNavigationSource packagesNavigationSource7 = null;
        PackagesNavigationSource packagesNavigationSource8 = null;
        PackagesErrorAction action = errorData != null ? errorData.getAction() : null;
        if (action == null) {
            PackagesNavigationSource packagesNavigationSource9 = this.navigationSource;
            if (packagesNavigationSource9 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                packagesNavigationSource2 = packagesNavigationSource9;
            }
            packagesNavigationSource2.navigateToSearch();
            return;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$1[action.ordinal()];
        if (i14 == 1) {
            PkgScreen screen = this.errorDetails.getScreen();
            int i15 = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
            if (i15 == 1) {
                PackagesNavigationSource packagesNavigationSource10 = this.navigationSource;
                if (packagesNavigationSource10 == null) {
                    Intrinsics.m123828w("navigationSource");
                } else {
                    packagesNavigationSource = packagesNavigationSource10;
                }
                packagesNavigationSource.navigateToHotelResultsFromErrorScreen(this.sharedViewModel.getPackageSearchParams());
            } else if (i15 == 2) {
                PackagesErrorData errorData2 = this.errorDetails.getErrorData();
                if (errorData2 == null || (errorButtonSessionInfo = errorData2.getErrorButtonSessionInfo()) == null || (sessionId = errorButtonSessionInfo.getSessionId()) == null) {
                    MultiItemSessionInfo session = this.sharedViewModel.getSession(screen);
                    Intrinsics.m123813h(session, "null cannot be cast to non-null type com.expedia.bookings.data.packages.MultiItemSessionInfo");
                    sessionId = session.getSessionId();
                }
                PackagesNavigationSource packagesNavigationSource11 = this.navigationSource;
                if (packagesNavigationSource11 == null) {
                    Intrinsics.m123828w("navigationSource");
                } else {
                    packagesNavigationSource8 = packagesNavigationSource11;
                }
                packagesNavigationSource8.navigateToFlightResultsFromErrorScreen(sessionId, this.sharedViewModel.getSearchHandler().getPriceToken(), this.sharedViewModel.getSearchHandler().getSelectedProducts());
            } else if (i15 == 3) {
                PackagesNavigationSource packagesNavigationSource12 = this.navigationSource;
                if (packagesNavigationSource12 == null) {
                    Intrinsics.m123828w("navigationSource");
                } else {
                    packagesNavigationSource7 = packagesNavigationSource12;
                }
                packagesNavigationSource7.navigateToUDPFromErrorScreenForPrimersFailure();
            } else if (i15 != 4) {
                PackagesNavigationSource packagesNavigationSource13 = this.navigationSource;
                if (packagesNavigationSource13 == null) {
                    Intrinsics.m123828w("navigationSource");
                } else {
                    packagesNavigationSource6 = packagesNavigationSource13;
                }
                packagesNavigationSource6.navigateToSearch();
            } else {
                PackagesNavigationSource packagesNavigationSource14 = this.navigationSource;
                if (packagesNavigationSource14 == null) {
                    Intrinsics.m123828w("navigationSource");
                    packagesNavigationSource14 = null;
                }
                PackagesErrorData errorData3 = this.errorDetails.getErrorData();
                if (errorData3 != null && (errorButtonSessionInfo2 = errorData3.getErrorButtonSessionInfo()) != null) {
                    sessionId2 = errorButtonSessionInfo2.getSessionId();
                }
                packagesNavigationSource14.navigateToRateDetailsFromErrorScreen(sessionId2);
            }
        } else if (i14 == 2) {
            PackagesNavigationSource packagesNavigationSource15 = this.navigationSource;
            if (packagesNavigationSource15 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                packagesNavigationSource5 = packagesNavigationSource15;
            }
            packagesNavigationSource5.navigateToSearch();
        } else if (i14 != 3) {
            PackagesNavigationSource packagesNavigationSource16 = this.navigationSource;
            if (packagesNavigationSource16 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                packagesNavigationSource3 = packagesNavigationSource16;
            }
            packagesNavigationSource3.navigateToSearch();
        } else {
            PackagesNavigationSource packagesNavigationSource17 = this.navigationSource;
            if (packagesNavigationSource17 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                packagesNavigationSource4 = packagesNavigationSource17;
            }
            packagesNavigationSource4.navigateToHotelResultsFromErrorScreen(this.sharedViewModel.getPackageSearchParams());
        }
        trackErrorAction();
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public boolean isFromPackage() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public boolean isNoNearbyFlightsFoundError() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel
    public void setNavigationSource(@NotNull NavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = (PackagesNavigationSource) navigationSource;
    }
}
