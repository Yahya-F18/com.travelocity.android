package com.expedia.shopping.flights.search.p146vm;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import com.expedia.shopping.flights.search.flightSuggestion.FlightsSuggestionAdapter;
import com.expedia.shopping.flights.search.flightSuggestion.p143vm.FlightSuggestionAdapterViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuggestionFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/SuggestionFragmentViewModel;", "", "dependencySource", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "<init>", "(Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;)V", "getDependencySource", "()Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "originSuggestionAdapterViewModel", "Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionAdapterViewModel;", "getOriginSuggestionAdapterViewModel", "()Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionAdapterViewModel;", "originSuggestionAdapterViewModel$delegate", "Lkotlin/Lazy;", "destinationSuggestionAdapterViewModel", "getDestinationSuggestionAdapterViewModel", "destinationSuggestionAdapterViewModel$delegate", "getSearchBoxLabelText", "", "isOrigin", "", "getSearchSuggestionAdapter", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SuggestionFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final FlightSearchFragmentDependencySource dependencySource;

    /* renamed from: destinationSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy destinationSuggestionAdapterViewModel;

    /* renamed from: originSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy originSuggestionAdapterViewModel;

    public SuggestionFragmentViewModel(@NotNull FlightSearchFragmentDependencySource dependencySource) {
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        this.dependencySource = dependencySource;
        this.originSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SuggestionFragmentViewModel.originSuggestionAdapterViewModel_delegate$lambda$0(this.f55046d);
            }
        });
        this.destinationSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SuggestionFragmentViewModel.destinationSuggestionAdapterViewModel_delegate$lambda$1(this.f55047d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSuggestionAdapterViewModel destinationSuggestionAdapterViewModel_delegate$lambda$1(SuggestionFragmentViewModel suggestionFragmentViewModel) {
        return new FlightSuggestionAdapterViewModel(suggestionFragmentViewModel.dependencySource, true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSuggestionAdapterViewModel originSuggestionAdapterViewModel_delegate$lambda$0(SuggestionFragmentViewModel suggestionFragmentViewModel) {
        FlightSearchFragmentDependencySource flightSearchFragmentDependencySource = suggestionFragmentViewModel.dependencySource;
        return new FlightSuggestionAdapterViewModel(flightSearchFragmentDependencySource, false, flightSearchFragmentDependencySource.getLocationObservable());
    }

    @NotNull
    public final FlightSearchFragmentDependencySource getDependencySource() {
        return this.dependencySource;
    }

    @NotNull
    public final FlightSuggestionAdapterViewModel getDestinationSuggestionAdapterViewModel() {
        return (FlightSuggestionAdapterViewModel) this.destinationSuggestionAdapterViewModel.getValue();
    }

    @NotNull
    public final FlightSuggestionAdapterViewModel getOriginSuggestionAdapterViewModel() {
        return (FlightSuggestionAdapterViewModel) this.originSuggestionAdapterViewModel.getValue();
    }

    @NotNull
    public final String getSearchBoxLabelText(boolean isOrigin) {
        return this.dependencySource.getStringSource().fetch(isOrigin ? C10001R.string.fly_from_hint : C10001R.string.fly_to_hint);
    }

    @NotNull
    public final BaseSuggestionAdapter getSearchSuggestionAdapter(boolean isOrigin) {
        return isOrigin ? new FlightsSuggestionAdapter(getOriginSuggestionAdapterViewModel()) : new FlightsSuggestionAdapter(getDestinationSuggestionAdapterViewModel());
    }
}
