package com.expedia.search.suggestion.viewModel;

import android.location.Location;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionRepository;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.bookings.data.sdui.search.TypeaheadInfo;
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
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: SearchSuggestionAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u000e\b\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010\u001dJ\u000f\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010(J\u000f\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020+H\u0014¢\u0006\u0004\b.\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R$\u00108\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010(R\u0016\u0010;\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lcom/expedia/search/suggestion/viewModel/SearchSuggestionAdapterViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionsService", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionV4Utils", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "searchSuggestionRepository", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "googlePlacesApiQueryParams", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "googleSuggestionTracking", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lws3/q;", "Landroid/location/Location;", "location", "<init>", "(Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lws3/q;)V", "", "query", "", "callGoogleSuggestionsAPI", "(Ljava/lang/String;)V", "", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel$Category;", "getCategoryOrder", "()Ljava/util/List;", "Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "info", "setParams", "(Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;)V", "getSuggestionService", "getSuggestionHistoryFile", "()Ljava/lang/String;", "getLineOfBusinessForGaia", "getNearbySortTypeForGaia", "", "isSearchHistorySupported", "()Z", "shouldShowRawQueryInEnd", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionRepository;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "getGooglePlacesApiQueryParams", "()Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/GooglePlacesApiQueryParams;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "getGoogleSuggestionTracking", "()Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "value", "lastSuggestionRequestId", "Ljava/lang/String;", "getLastSuggestionRequestId", "typeAheadInfo", "Lcom/expedia/bookings/data/sdui/search/TypeaheadInfo;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class SearchSuggestionAdapterViewModel extends BaseSuggestionAdapterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final GooglePlacesApiQueryParams googlePlacesApiQueryParams;

    @NotNull
    private final IGoogleSuggestionTracking googleSuggestionTracking;

    @NotNull
    private String lastSuggestionRequestId;

    @NotNull
    private final SearchSuggestionRepository searchSuggestionRepository;

    @NotNull
    private TypeaheadInfo typeAheadInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionAdapterViewModel(@NotNull ISuggestionV4Services suggestionsService, @NotNull ISuggestionV4Utils suggestionV4Utils, @NotNull StringSource stringSource, @NotNull SearchSuggestionRepository searchSuggestionRepository, @NotNull GooglePlacesApiQueryParams googlePlacesApiQueryParams, @NotNull IGoogleSuggestionTracking googleSuggestionTracking, @NotNull IPOSInfoProvider posProvider, @NotNull AppTestingStateSource appTestingStateSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull AbstractC80849q<Location> location) {
        super(suggestionsService, location, true, stringSource, suggestionV4Utils, posProvider, appTestingStateSource, false, false, abTestEvaluator, 128, null);
        Intrinsics.checkNotNullParameter(suggestionsService, "suggestionsService");
        Intrinsics.checkNotNullParameter(suggestionV4Utils, "suggestionV4Utils");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(searchSuggestionRepository, "searchSuggestionRepository");
        Intrinsics.checkNotNullParameter(googlePlacesApiQueryParams, "googlePlacesApiQueryParams");
        Intrinsics.checkNotNullParameter(googleSuggestionTracking, "googleSuggestionTracking");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(location, "location");
        this.searchSuggestionRepository = searchSuggestionRepository;
        this.googlePlacesApiQueryParams = googlePlacesApiQueryParams;
        this.googleSuggestionTracking = googleSuggestionTracking;
        this.abTestEvaluator = abTestEvaluator;
        this.lastSuggestionRequestId = "";
        this.typeAheadInfo = new TypeaheadInfo(null, false, HotelErrorTrackingConstantsKt.HOTELV2_LOB, null, null, true, 2047, "ta_hierarchy|google|consistent_display");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void callGoogleSuggestionsAPI(String query) {
        this.searchSuggestionRepository.getGooglePlacesSuggestions(query, this.googlePlacesApiQueryParams).map(new InterfaceC88525o() { // from class: com.expedia.search.suggestion.viewModel.SearchSuggestionAdapterViewModel.callGoogleSuggestionsAPI.1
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
        String lineOfBusiness = this.typeAheadInfo.getLineOfBusiness();
        return lineOfBusiness == null ? HotelErrorTrackingConstantsKt.HOTELV2_LOB : lineOfBusiness;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getNearbySortTypeForGaia() {
        return "distance";
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getSuggestionHistoryFile() {
        return SuggestionV4Utils.RECENT_HOTEL_SUGGESTIONS_FILE;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public void getSuggestionService(@NotNull final String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        InterfaceC80856x<List<SuggestionV4>> interfaceC80856xGenerateSuggestionServiceCallback = generateSuggestionServiceCallback(query);
        SearchSuggestionRepository searchSuggestionRepository = this.searchSuggestionRepository;
        Integer regionType = this.typeAheadInfo.getRegionType();
        searchSuggestionRepository.getSearchSuggestions(query, regionType != null ? regionType.intValue() : 511, this.typeAheadInfo.isDestination(), this.typeAheadInfo.getTypeaheadFeatures(), this.typeAheadInfo.getLineOfBusiness(), this.typeAheadInfo.getMaxNumberOfResults(), this.typeAheadInfo.getPackageType(), Boolean.valueOf(this.typeAheadInfo.getPersonalize())).doOnNext(new InterfaceC88517g() { // from class: com.expedia.search.suggestion.viewModel.SearchSuggestionAdapterViewModel.getSuggestionService.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Result<? extends SuggestionV4Response> suggestionResponse) {
                Intrinsics.checkNotNullParameter(suggestionResponse, "suggestionResponse");
                if (suggestionResponse instanceof Result.Success) {
                    Result.Success success = (Result.Success) suggestionResponse;
                    if (((SuggestionV4Response) success.getData()).returnCode == SuggestionV4Response.ReturnCode.GOOGLE_AUTOCOMPLETE) {
                        SearchSuggestionAdapterViewModel.this.getGoogleSuggestionTracking().trackGoogleSuggestHitOnSearchForm();
                        SearchSuggestionAdapterViewModel.this.callGoogleSuggestionsAPI(query);
                    }
                    SearchSuggestionAdapterViewModel searchSuggestionAdapterViewModel = SearchSuggestionAdapterViewModel.this;
                    String str = ((SuggestionV4Response) success.getData()).requestId;
                    if (str == null) {
                        str = "";
                    }
                    searchSuggestionAdapterViewModel.lastSuggestionRequestId = str;
                }
            }
        }).filter(new InterfaceC88527q() { // from class: com.expedia.search.suggestion.viewModel.SearchSuggestionAdapterViewModel.getSuggestionService.2
            @Override // zs3.InterfaceC88527q
            public final boolean test(Result<? extends SuggestionV4Response> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return !(it instanceof Result.Loading);
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.search.suggestion.viewModel.SearchSuggestionAdapterViewModel.getSuggestionService.3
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
        }).subscribe(interfaceC80856xGenerateSuggestionServiceCallback);
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isSearchHistorySupported() {
        return true;
    }

    public final void setParams(@NotNull TypeaheadInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.typeAheadInfo = info;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean shouldShowRawQueryInEnd() {
        return true;
    }
}
