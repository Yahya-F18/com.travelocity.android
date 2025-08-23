package com.expedia.shopping.repository.suggestions.datasource.network;

import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88525o;

/* compiled from: SearchSuggestionNetworkDataSource.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014Je\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/shopping/repository/suggestions/datasource/network/SearchSuggestionNetworkDataSource;", "Lcom/expedia/bookings/androidcommon/typeahead/repository/SearchSuggestionDataSource;", "Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;", "suggestionService", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;Lws3/y;Lws3/y;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "query", "lob", "Lws3/q;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getHotelSearchSuggestions", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "", "regionType", "", "isDestination", "typeaheadFeatures", CarConstants.KEY_LINE_OF_BUSINESS, "maxNumberOfResults", "packageType", "personalize", "getSearchSuggestions", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lws3/q;", "Lcom/expedia/shopping/repository/suggestions/datasource/network/SuggestionService;", "Lws3/y;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchSuggestionNetworkDataSource implements SearchSuggestionDataSource {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    @NotNull
    private final SuggestionService suggestionService;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public SearchSuggestionNetworkDataSource(@NotNull SuggestionService suggestionService, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(suggestionService, "suggestionService");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.suggestionService = suggestionService;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.abTestEvaluator = abTestEvaluator;
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource
    @NotNull
    public AbstractC80849q<Result<SuggestionV4Response>> getHotelSearchSuggestions(@NotNull String query, @NotNull String lob) {
        int i14;
        String str;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(lob, "lob");
        boolean z14 = true;
        if (this.tnLEvaluator.isVariantOne(TnLMVTValue.PACKAGES_SEARCH_TYPEAHEAD_REGIONS, true)) {
            i14 = 991;
            str = "ta_hierarchy|consistent_display|nearby_airport";
        } else {
            i14 = 511;
            str = "ta_hierarchy|google|consistent_display";
            z14 = false;
        }
        return getSearchSuggestions(query, i14, z14, str, lob, null, Intrinsics.m123810e(lob, Constants.PACKAGES_LOB_SURVEY) ? PackagesConstants.UDP_PAGE_ID : null, null);
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.repository.SearchSuggestionDataSource
    @NotNull
    public AbstractC80849q<Result<SuggestionV4Response>> getSearchSuggestions(@NotNull String query, int regionType, boolean isDestination, String typeaheadFeatures, final String lineOfBusiness, Integer maxNumberOfResults, String packageType, Boolean personalize) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<Result<SuggestionV4Response>> abstractC80849qObserveOn = this.suggestionService.suggestV4(query, regionType, isDestination, typeaheadFeatures, lineOfBusiness, maxNumberOfResults, packageType, null, null, personalize).map(new InterfaceC88525o() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.SearchSuggestionNetworkDataSource.getSearchSuggestions.1
            @Override // zs3.InterfaceC88525o
            public final Result<SuggestionV4Response> apply(SuggestionV4Response it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new Result.Success(it);
            }
        }).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.shopping.repository.suggestions.datasource.network.SearchSuggestionNetworkDataSource.getSearchSuggestions.2
            @Override // zs3.InterfaceC88525o
            public final Result<SuggestionV4Response> apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new Result.Error(lineOfBusiness + ".SUGGEST." + it.getClass().getSimpleName(), it, null, 4, null);
            }
        }).subscribeOn(this.subscribeOn).observeOn(this.observeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qObserveOn, "observeOn(...)");
        return abstractC80849qObserveOn;
    }
}
