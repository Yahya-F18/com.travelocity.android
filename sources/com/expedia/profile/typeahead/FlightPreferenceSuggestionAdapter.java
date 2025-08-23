package com.expedia.profile.typeahead;

import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.FlightSuggestionVMProvider;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightPreferenceSuggestionAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "adapterViewModel", "Lcom/expedia/profile/typeahead/FlightPreferenceAdapterViewModel;", "viewModelProvider", "Lcom/expedia/bookings/androidcommon/search/suggestion/FlightSuggestionVMProvider;", "<init>", "(Lcom/expedia/profile/typeahead/FlightPreferenceAdapterViewModel;Lcom/expedia/bookings/androidcommon/search/suggestion/FlightSuggestionVMProvider;)V", "getSuggestionViewModel", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightPreferenceSuggestionAdapter extends BaseSuggestionAdapter {
    public static final int $stable = 8;

    @NotNull
    private final FlightSuggestionVMProvider viewModelProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightPreferenceSuggestionAdapter(@NotNull FlightPreferenceAdapterViewModel adapterViewModel, @NotNull FlightSuggestionVMProvider viewModelProvider) {
        super(adapterViewModel);
        Intrinsics.checkNotNullParameter(adapterViewModel, "adapterViewModel");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.viewModelProvider = viewModelProvider;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter
    @NotNull
    public BaseSuggestionViewModel getSuggestionViewModel() {
        return this.viewModelProvider.provide();
    }
}
