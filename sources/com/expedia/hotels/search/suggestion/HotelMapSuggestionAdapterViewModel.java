package com.expedia.hotels.search.suggestion;

import android.location.Location;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.tracking.GoogleSuggestionTracking;
import com.expedia.hotels.tracking.HotelTracking;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: HotelMapSuggestionAdapterViewModel.kt */
@HotelScope
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0014¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020$H\u0014¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020$H\u0014¢\u0006\u0004\b)\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/hotels/search/suggestion/HotelMapSuggestionAdapterViewModel;", "Lcom/expedia/hotels/search/suggestion/HotelSuggestionAdapterViewModel;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionsService", "Lws3/q;", "Landroid/location/Location;", "locationObservable", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionV4Utils", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "searchSuggestionRepository", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "googlePlacesApiQueryParams", "Lcom/expedia/hotels/tracking/GoogleSuggestionTracking;", "googleSuggestionTracking", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/hotels/tracking/HotelTracking;", "hotelTracking", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "<init>", "(Lcom/expedia/bookings/services/ISuggestionV4Services;Lws3/q;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;Lcom/expedia/hotels/tracking/GoogleSuggestionTracking;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/hotels/tracking/HotelTracking;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel$Category;", "getCategoryOrder", "()Ljava/util/List;", "", "query", "", "getSuggestionService", "(Ljava/lang/String;)V", "", "isSearchHistorySupported", "()Z", "areLabelsEnabled", "isSuggestionOnOneCharEnabled", "shouldSaveSuggestionHierarchyChildInfo", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "Lcom/expedia/hotels/tracking/HotelTracking;", "getHotelTracking", "()Lcom/expedia/hotels/tracking/HotelTracking;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelMapSuggestionAdapterViewModel extends HotelSuggestionAdapterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final HotelTracking hotelTracking;

    @NotNull
    private final SearchSuggestionRepository searchSuggestionRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelMapSuggestionAdapterViewModel(@NotNull ISuggestionV4Services suggestionsService, AbstractC80849q<Location> abstractC80849q, @NotNull ISuggestionV4Utils suggestionV4Utils, @NotNull StringSource stringSource, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull GooglePlacesApiQueryParams googlePlacesApiQueryParams, @NotNull GoogleSuggestionTracking googleSuggestionTracking, @NotNull IPOSInfoProvider posProvider, @NotNull HotelTracking hotelTracking, @NotNull AppTestingStateSource appTestingStateSource, @NotNull ABTestEvaluator abTestEvaluator) {
        super(suggestionsService, abstractC80849q, suggestionV4Utils, stringSource, searchSuggestionRepository, googlePlacesApiQueryParams, googleSuggestionTracking, posProvider, appTestingStateSource, abTestEvaluator);
        Intrinsics.checkNotNullParameter(suggestionsService, "suggestionsService");
        Intrinsics.checkNotNullParameter(suggestionV4Utils, "suggestionV4Utils");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(googlePlacesApiQueryParams, "googlePlacesApiQueryParams");
        Intrinsics.checkNotNullParameter(googleSuggestionTracking, "googleSuggestionTracking");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        this.searchSuggestionRepository = searchSuggestionRepository;
        this.hotelTracking = hotelTracking;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean areLabelsEnabled() {
        return false;
    }

    @Override // com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel, com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public List<BaseSuggestionAdapterViewModel.Category> getCategoryOrder() {
        return C41063f.m123530q(BaseSuggestionAdapterViewModel.Category.ESS, BaseSuggestionAdapterViewModel.Category.DETAIL_MAP_SELECTED_LOCATION);
    }

    @NotNull
    public final HotelTracking getHotelTracking() {
        return this.hotelTracking;
    }

    @Override // com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel, com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public void getSuggestionService(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.searchSuggestionRepository.getGooglePlacesSuggestions(query, getGooglePlacesApiQueryParams()).map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.suggestion.HotelMapSuggestionAdapterViewModel.getSuggestionService.1
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(Result<? extends SuggestionV4Response> suggestionResponse) {
                Intrinsics.checkNotNullParameter(suggestionResponse, "suggestionResponse");
                if (suggestionResponse instanceof Result.Success) {
                    return ((SuggestionV4Response) ((Result.Success) suggestionResponse).getData()).suggestions;
                }
                if (suggestionResponse instanceof Result.Error) {
                    HotelMapSuggestionAdapterViewModel.this.getHotelTracking().trackFindPOIError(((Result.Error) suggestionResponse).getErrorCode());
                    return C41063f.m123527n();
                }
                if (suggestionResponse instanceof Result.Loading) {
                    return C41063f.m123527n();
                }
                throw new NoWhenBranchMatchedException();
            }
        }).subscribe(generateSuggestionServiceCallback(query));
    }

    @Override // com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel, com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isSearchHistorySupported() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isSuggestionOnOneCharEnabled() {
        return false;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean shouldSaveSuggestionHierarchyChildInfo() {
        return false;
    }
}
