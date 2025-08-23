package com.expedia.shopping.flights.search.flightSuggestion.p143vm;

import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.search.suggestion.FlightSuggestionVMProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSuggestionVMProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionVMProviderImpl;", "Lcom/expedia/bookings/androidcommon/search/suggestion/FlightSuggestionVMProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "provide", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightSuggestionVMProviderImpl implements FlightSuggestionVMProvider {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public FlightSuggestionVMProviderImpl(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.FlightSuggestionVMProvider
    @NotNull
    public BaseSuggestionViewModel provide() {
        return new FlightsSuggestionViewModel(this.stringSource);
    }
}
