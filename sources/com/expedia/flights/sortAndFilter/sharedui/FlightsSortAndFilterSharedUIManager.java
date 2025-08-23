package com.expedia.flights.sortAndFilter.sharedui;

import br2.InterfaceC6925j;
import com.expedia.bookings.androidcommon.filters.utils.FilterExtensionsKt;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel;
import com.expedia.bookings.androidcommon.navigation.NavigationSource;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.sortAndFilter.tracking.FlightsSortAndFilterTrackingProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.DateValueInput;
import md0.NumberValueInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilters;
import vt3.C78332b;

/* compiled from: FlightsSortAndFilterSharedUIManager.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0004\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020\u000e2\n\u0010$\u001a\u00060\"j\u0002`#¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010\r\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010,R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\"\u00102\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/flights/sortAndFilter/sharedui/FlightsSortAndFilterSharedUIManager;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterSharedUIViewModel;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "searchHandler", "Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProvider;", "trackingProvider", "<init>", "(Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProvider;)V", "Lmd0/ge3;", "input", "replaceNullFiltersWithEmptyList", "(Lmd0/ge3;)Lmd0/ge3;", "Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;", "navigationSource", "", "setNavigationSource", "(Lcom/expedia/bookings/androidcommon/navigation/NavigationSource;)V", "newSearchCriteria", "filtersApplied", "(Lmd0/ge3;)V", "navigateBack", "()V", "Lzj/cb;", "getSortAndFilters", "()Lzj/cb;", "getSearchCriteria", "()Lmd0/ge3;", "trackFilterPageLoad", "", "isSortAndFilterSharedUIEnabled", "()Z", "", "getDynamicFooterProvider", "()Ljava/lang/Void;", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "(I)V", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProvider;", "getTrackingProvider", "()Lcom/expedia/flights/sortAndFilter/tracking/FlightsSortAndFilterTrackingProvider;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Lvt3/b;", "navigationBackPressed", "Lvt3/b;", "getNavigationBackPressed", "()Lvt3/b;", "doneClicked", "getDoneClicked", "", "legNumberSetter", "Ljava/lang/Number;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsSortAndFilterSharedUIManager implements SortAndFilterSharedUIViewModel {
    public static final int $stable = 8;
    private final C78332b<Unit> doneClicked;
    private Number legNumberSetter;

    @NotNull
    private final C78332b<Unit> navigationBackPressed;
    private FlightsNavigationSource navigationSource;

    @NotNull
    private final FlightsSearchHandler searchHandler;

    @NotNull
    private final FlightsSortAndFilterTrackingProvider trackingProvider;

    public FlightsSortAndFilterSharedUIManager(@NotNull FlightsSearchHandler searchHandler, @NotNull FlightsSortAndFilterTrackingProvider trackingProvider) {
        Intrinsics.checkNotNullParameter(searchHandler, "searchHandler");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        this.searchHandler = searchHandler;
        this.trackingProvider = trackingProvider;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.navigationBackPressed = c78332bM246056c;
    }

    private final ShoppingSearchCriteriaInput replaceNullFiltersWithEmptyList(ShoppingSearchCriteriaInput input) {
        if (input == null || input.m150482g().m146515a() != null || input.m150481f().m146515a() != null) {
            return input;
        }
        AbstractC46506w0<List<BooleanValueInput>> abstractC46506w0M150478c = input.m150478c();
        AbstractC46506w0<List<NumberValueInput>> abstractC46506w0M150479d = input.m150479d();
        AbstractC46506w0<List<DateValueInput>> abstractC46506w0M150480e = input.m150480e();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ShoppingSearchCriteriaInput(abstractC46506w0M150478c, abstractC46506w0M150479d, abstractC46506w0M150480e, companion.m146519c(C41063f.m123527n()), companion.m146519c(C41063f.m123527n()));
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void filtersApplied(ShoppingSearchCriteriaInput newSearchCriteria) throws Throwable {
        if (Intrinsics.m123810e(getSearchCriteria(), newSearchCriteria)) {
            FlightsNavigationSource flightsNavigationSource = this.navigationSource;
            if (flightsNavigationSource != null) {
                flightsNavigationSource.navigateUp();
                return;
            }
            return;
        }
        FlightsSearchHandler flightsSearchHandler = this.searchHandler;
        Number number = this.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        FlightsSearchHandler.doFlightSearchWithFilters$default(flightsSearchHandler, number.intValue(), null, null, replaceNullFiltersWithEmptyList(newSearchCriteria), null, null, 54, null);
        FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
        if (flightsNavigationSource2 != null) {
            flightsNavigationSource2.navigateFromSortAndFilterToResultsFiltersApplied();
        }
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public C78332b<Unit> getDoneClicked() {
        return this.doneClicked;
    }

    /* renamed from: getDynamicFooterProvider, reason: collision with other method in class */
    public Void m279989getDynamicFooterProvider() {
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public C78332b<Unit> getNavigationBackPressed() {
        return this.navigationBackPressed;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ProductShoppingCriteriaInput getProductShoppingSearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getProductShoppingSearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return SortAndFilterSharedUIViewModel.DefaultImpls.getPropertySearchCriteriaInput(this);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public ShoppingSearchCriteriaInput getSearchCriteria() {
        FlightsSearchHandler flightsSearchHandler = this.searchHandler;
        Number number = this.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = flightsSearchHandler.getSortAndFilterSearchCriteria(number.intValue());
        return sortAndFilterSearchCriteria == null ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : sortAndFilterSearchCriteria;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public ShoppingSortAndFilters getSortAndFilters() {
        FlightsSearchHandler flightsSearchHandler = this.searchHandler;
        Number number = this.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return flightsSearchHandler.getUniversalSortAndFilterData(number.intValue());
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public boolean isSortAndFilterSharedUIEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void navigateBack() {
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource != null) {
            flightsNavigationSource.navigateUp();
        }
    }

    public final void setLegNumber(int legNumber) {
        this.legNumberSetter = Integer.valueOf(legNumber);
        getTrackingProvider().createPageIdentity(legNumber);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void setNavigationSource(@NotNull NavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource instanceof FlightsNavigationSource ? (FlightsNavigationSource) navigationSource : null;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public void trackFilterPageLoad() {
        FlightsSortAndFilterTrackingProvider trackingProvider = getTrackingProvider();
        ShoppingSortAndFilters sortAndFilters = getSortAndFilters();
        trackingProvider.trackSortAndFilterPageLoad(sortAndFilters != null ? FilterExtensionsKt.getClientSideRevealAnalytics(sortAndFilters) : null);
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    public /* bridge */ /* synthetic */ InterfaceC6925j getDynamicFooterProvider() {
        return (InterfaceC6925j) m279989getDynamicFooterProvider();
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterSharedUIViewModel
    @NotNull
    public FlightsSortAndFilterTrackingProvider getTrackingProvider() {
        return this.trackingProvider;
    }
}
