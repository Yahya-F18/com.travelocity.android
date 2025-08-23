package com.expedia.shopping.flights.search.flightSuggestion.p143vm;

import android.location.Location;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.utils.SuggestionV4Utils;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.cars.utils.Navigation;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: FlightSuggestionAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionAdapterViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "flightSearchFragmentDependencySource", "", Navigation.NAV_IS_DEST_KEY, "Lws3/q;", "Landroid/location/Location;", "locationObservable", "<init>", "(Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;ZLws3/q;)V", "", "query", "", "getSuggestionService", "(Ljava/lang/String;)V", "getSuggestionHistoryFile", "()Ljava/lang/String;", "getLineOfBusinessForGaia", "getNearbySortTypeForGaia", "isSuggestionOnOneCharEnabled", "()Z", "shouldSaveSuggestionHierarchyChildInfo", "", "quantity", "getCurrentLocationLabel", "(I)Ljava/lang/String;", "Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightSuggestionAdapterViewModel extends BaseSuggestionAdapterViewModel {
    public static final int $stable = 0;
    private final boolean isDest;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightSuggestionAdapterViewModel(@NotNull FlightSearchFragmentDependencySource flightSearchFragmentDependencySource, boolean z14, AbstractC80849q<Location> abstractC80849q) {
        super(flightSearchFragmentDependencySource.getSuggestionServices(), abstractC80849q, false, flightSearchFragmentDependencySource.getStringSource(), flightSearchFragmentDependencySource.getSuggestionUtils(), flightSearchFragmentDependencySource.getPosInfoProvider(), flightSearchFragmentDependencySource.getAppTestingStateSource(), true, false, flightSearchFragmentDependencySource.getAbTestEvaluator(), 256, null);
        Intrinsics.checkNotNullParameter(flightSearchFragmentDependencySource, "flightSearchFragmentDependencySource");
        this.isDest = z14;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getCurrentLocationLabel(int quantity) {
        return getStringSource().fetchQuantityString(C10001R.plurals.flight_search_suggestion_label_airport_near, quantity, new Object[0]);
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getLineOfBusinessForGaia() {
        return "flights";
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getNearbySortTypeForGaia() {
        return CarSuggestionAdapterViewModel.NEARBY_SORT_TYPE;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getSuggestionHistoryFile() {
        return SuggestionV4Utils.RECENT_AIRPORT_SUGGESTIONS_FILE;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public void getSuggestionService(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        getSuggestionsService().getAirports(query, this.isDest, 95, generateSuggestionServiceCallback(query));
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isSuggestionOnOneCharEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean shouldSaveSuggestionHierarchyChildInfo() {
        return true;
    }
}
