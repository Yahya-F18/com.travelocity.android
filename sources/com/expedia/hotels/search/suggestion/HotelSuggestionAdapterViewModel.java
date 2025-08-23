package com.expedia.hotels.search.suggestion;

import android.location.Location;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.utils.SuggestionV4Utils;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: HotelSuggestionAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b$\u0010\u001dJ\u000f\u0010%\u001a\u00020\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010&J\u000f\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H\u0014¢\u0006\u0004\b,\u0010+R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00104R$\u00106\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010&R(\u0010:\u001a\u0004\u0018\u0001092\b\u00105\u001a\u0004\u0018\u0001098\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R \u0010?\u001a\u00020>8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b?\u0010@\u0012\u0004\bC\u0010\u001f\u001a\u0004\bA\u0010B¨\u0006D"}, m122960d2 = {"Lcom/expedia/hotels/search/suggestion/HotelSuggestionAdapterViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionsService", "Lws3/q;", "Landroid/location/Location;", "locationObservable", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionV4Utils", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "searchSuggestionRepository", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "googlePlacesApiQueryParams", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "googleSuggestionTracking", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "<init>", "(Lcom/expedia/bookings/services/ISuggestionV4Services;Lws3/q;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "", "query", "", "callGoogleSuggestionsAPI", "(Ljava/lang/String;)V", "onDestroy", "()V", "", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel$Category;", "getCategoryOrder", "()Ljava/util/List;", "getSuggestionService", "getSuggestionHistoryFile", "()Ljava/lang/String;", "getLineOfBusinessForGaia", "getNearbySortTypeForGaia", "", "isSearchHistorySupported", "()Z", "shouldShowRawQueryInEnd", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "getGooglePlacesApiQueryParams", "()Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "getGoogleSuggestionTracking", "()Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "value", "lastSuggestionRequestId", "Ljava/lang/String;", "getLastSuggestionRequestId", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "selectedSearchSuggestion", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "getSelectedSearchSuggestion", "()Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class HotelSuggestionAdapterViewModel extends BaseSuggestionAdapterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final GooglePlacesApiQueryParams googlePlacesApiQueryParams;

    @NotNull
    private final IGoogleSuggestionTracking googleSuggestionTracking;

    @NotNull
    private String lastSuggestionRequestId;

    @NotNull
    private final SearchSuggestionRepository searchSuggestionRepository;
    private SearchSuggestion selectedSearchSuggestion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelSuggestionAdapterViewModel(@NotNull ISuggestionV4Services suggestionsService, AbstractC80849q<Location> abstractC80849q, @NotNull ISuggestionV4Utils suggestionV4Utils, @NotNull StringSource stringSource, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull GooglePlacesApiQueryParams googlePlacesApiQueryParams, @NotNull IGoogleSuggestionTracking googleSuggestionTracking, @NotNull IPOSInfoProvider posProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull ABTestEvaluator abTestEvaluator) {
        super(suggestionsService, abstractC80849q, true, stringSource, suggestionV4Utils, posProvider, appTestingStateSource, false, false, abTestEvaluator, 128, null);
        Intrinsics.checkNotNullParameter(suggestionsService, "suggestionsService");
        Intrinsics.checkNotNullParameter(suggestionV4Utils, "suggestionV4Utils");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(googlePlacesApiQueryParams, "googlePlacesApiQueryParams");
        Intrinsics.checkNotNullParameter(googleSuggestionTracking, "googleSuggestionTracking");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        this.searchSuggestionRepository = searchSuggestionRepository;
        this.googlePlacesApiQueryParams = googlePlacesApiQueryParams;
        this.googleSuggestionTracking = googleSuggestionTracking;
        this.abTestEvaluator = abTestEvaluator;
        this.lastSuggestionRequestId = "";
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = getSuggestionSelectedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(SearchSuggestion searchSuggestion) {
                HotelSuggestionAdapterViewModel.this.selectedSearchSuggestion = searchSuggestion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callGoogleSuggestionsAPI(String query) {
        this.searchSuggestionRepository.getGooglePlacesSuggestions(query, this.googlePlacesApiQueryParams).map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel.callGoogleSuggestionsAPI.1
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(Result<? extends SuggestionV4Response> suggestionResponse) {
                Intrinsics.checkNotNullParameter(suggestionResponse, "suggestionResponse");
                if (suggestionResponse instanceof Result.Success) {
                    return ((SuggestionV4Response) ((Result.Success) suggestionResponse).getData()).suggestions;
                }
                if (suggestionResponse instanceof Result.Error) {
                    return C41063f.m123527n();
                }
                if (suggestionResponse instanceof Result.Loading) {
                    return C41063f.m123527n();
                }
                throw new NoWhenBranchMatchedException();
            }
        }).subscribe(generateSuggestionServiceCallback(query));
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public List<BaseSuggestionAdapterViewModel.Category> getCategoryOrder() {
        return C41063f.m123530q(BaseSuggestionAdapterViewModel.Category.ESS, BaseSuggestionAdapterViewModel.Category.CURRENT_LOCATION, BaseSuggestionAdapterViewModel.Category.SEARCH_HISTORY_REMOTE, BaseSuggestionAdapterViewModel.Category.NEARBY, BaseSuggestionAdapterViewModel.Category.SEARCH_HISTORY_DEVICE);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final GooglePlacesApiQueryParams getGooglePlacesApiQueryParams() {
        return this.googlePlacesApiQueryParams;
    }

    @NotNull
    public final IGoogleSuggestionTracking getGoogleSuggestionTracking() {
        return this.googleSuggestionTracking;
    }

    @NotNull
    public final String getLastSuggestionRequestId() {
        return this.lastSuggestionRequestId;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getLineOfBusinessForGaia() {
        return HotelErrorTrackingConstantsKt.HOTELV2_LOB;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getNearbySortTypeForGaia() {
        return "distance";
    }

    public final SearchSuggestion getSelectedSearchSuggestion() {
        return this.selectedSearchSuggestion;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getSuggestionHistoryFile() {
        return SuggestionV4Utils.RECENT_HOTEL_SUGGESTIONS_FILE;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public void getSuggestionService(@NotNull final String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.searchSuggestionRepository.getHotelSearchSuggestions(query, getLineOfBusinessForGaia()).doOnNext(new InterfaceC88517g() { // from class: com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel.getSuggestionService.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Result<? extends SuggestionV4Response> suggestionResponse) {
                Intrinsics.checkNotNullParameter(suggestionResponse, "suggestionResponse");
                if (suggestionResponse instanceof Result.Success) {
                    Result.Success success = (Result.Success) suggestionResponse;
                    if (((SuggestionV4Response) success.getData()).returnCode == SuggestionV4Response.ReturnCode.GOOGLE_AUTOCOMPLETE) {
                        HotelSuggestionAdapterViewModel.this.getGoogleSuggestionTracking().trackGoogleSuggestHitOnSearchForm();
                        HotelSuggestionAdapterViewModel.this.callGoogleSuggestionsAPI(query);
                    }
                    HotelSuggestionAdapterViewModel hotelSuggestionAdapterViewModel = HotelSuggestionAdapterViewModel.this;
                    String str = ((SuggestionV4Response) success.getData()).requestId;
                    if (str == null) {
                        str = "";
                    }
                    hotelSuggestionAdapterViewModel.lastSuggestionRequestId = str;
                }
            }
        }).filter(new InterfaceC88527q() { // from class: com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel.getSuggestionService.2
            @Override // zs3.InterfaceC88527q
            public final boolean test(Result<? extends SuggestionV4Response> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return !(it instanceof Result.Loading);
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.hotels.search.suggestion.HotelSuggestionAdapterViewModel.getSuggestionService.3
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(Result<? extends SuggestionV4Response> suggestionResponse) {
                Intrinsics.checkNotNullParameter(suggestionResponse, "suggestionResponse");
                if (suggestionResponse instanceof Result.Success) {
                    return ((SuggestionV4Response) ((Result.Success) suggestionResponse).getData()).suggestions;
                }
                if (suggestionResponse instanceof Result.Error) {
                    return C41063f.m123527n();
                }
                if (suggestionResponse instanceof Result.Loading) {
                    return C41063f.m123527n();
                }
                throw new NoWhenBranchMatchedException();
            }
        }).subscribe(generateSuggestionServiceCallback(query));
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isSearchHistorySupported() {
        return true;
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean shouldShowRawQueryInEnd() {
        return true;
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }
}
