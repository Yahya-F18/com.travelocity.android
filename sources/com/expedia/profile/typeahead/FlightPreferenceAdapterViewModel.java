package com.expedia.profile.typeahead;

import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.utils.SuggestionV4Utils;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightPreferenceAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0014¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/typeahead/FlightPreferenceAdapterViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "suggestionService", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "suggestionV4Utils", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "appTestingStateSource", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "<init>", "(Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "getSuggestionService", "", "query", "", "getSuggestionHistoryFile", "getLineOfBusinessForGaia", "getNearbySortTypeForGaia", "isSuggestionOnOneCharEnabled", "", "shouldSaveSuggestionHierarchyChildInfo", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightPreferenceAdapterViewModel extends BaseSuggestionAdapterViewModel {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightPreferenceAdapterViewModel(@NotNull ISuggestionV4Services suggestionService, @NotNull StringSource stringSource, @NotNull ISuggestionV4Utils suggestionV4Utils, @NotNull IPOSInfoProvider posInfoProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull ABTestEvaluator abTestEvaluator) {
        super(suggestionService, null, false, stringSource, suggestionV4Utils, posInfoProvider, appTestingStateSource, true, false, abTestEvaluator, 256, null);
        Intrinsics.checkNotNullParameter(suggestionService, "suggestionService");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(suggestionV4Utils, "suggestionV4Utils");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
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
        getSuggestionsService().getAirports(query, false, 1, generateSuggestionServiceCallback(query));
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
