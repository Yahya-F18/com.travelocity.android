package com.expedia.legacy.search.p123vm;

import android.location.Location;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.utils.AppTestingStateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.suggestion.ISuggestionV4Utils;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.ISuggestionV4Services;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.SuggestionV4Utils;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PackageSuggestionAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0014¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010\u001bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/PackageSuggestionAdapterViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;", "suggestionUtils", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "suggestionServices", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;", "appTestingStateSource", "", Navigation.NAV_IS_DEST_KEY, "Lws3/q;", "Landroid/location/Location;", "locationObservable", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/suggestion/ISuggestionV4Utils;Lcom/expedia/bookings/services/ISuggestionV4Services;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/androidcommon/utils/AppTestingStateSource;ZLws3/q;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "", "query", "", "getSuggestionService", "(Ljava/lang/String;)V", "getSuggestionHistoryFile", "()Ljava/lang/String;", "getLineOfBusinessForGaia", "getNearbySortTypeForGaia", "", "quantity", "getCurrentLocationLabel", "(I)Ljava/lang/String;", "isMISForRealWorldEnabled", "()Z", "isSuggestionOnOneCharEnabled", "getPackageType", "Z", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class PackageSuggestionAdapterViewModel extends BaseSuggestionAdapterViewModel {
    public static final int $stable = 0;
    private final boolean isDest;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageSuggestionAdapterViewModel(@NotNull StringSource stringSource, @NotNull ISuggestionV4Utils suggestionUtils, @NotNull ISuggestionV4Services suggestionServices, @NotNull IPOSInfoProvider posInfoProvider, @NotNull AppTestingStateSource appTestingStateSource, boolean z14, AbstractC80849q<Location> abstractC80849q, @NotNull ABTestEvaluator abTestEvaluator) {
        super(suggestionServices, abstractC80849q, false, stringSource, suggestionUtils, posInfoProvider, appTestingStateSource, false, false, abTestEvaluator, 384, null);
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(suggestionUtils, "suggestionUtils");
        Intrinsics.checkNotNullParameter(suggestionServices, "suggestionServices");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        Intrinsics.checkNotNullParameter(appTestingStateSource, "appTestingStateSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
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
        return Constants.SERVICE_PACKAGES;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getNearbySortTypeForGaia() {
        return CarSuggestionAdapterViewModel.NEARBY_SORT_TYPE;
    }

    @NotNull
    public String getPackageType() {
        return "FH";
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    @NotNull
    public String getSuggestionHistoryFile() {
        return this.isDest ? SuggestionV4Utils.RECENT_PACKAGE_ARRIVAL_SUGGESTIONS_FILE : SuggestionV4Utils.RECENT_PACKAGE_DEPARTURE_SUGGESTIONS_FILE;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public void getSuggestionService(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        getSuggestionsService().suggestPackagesV4(query, this.isDest, generateSuggestionServiceCallback(query), getPackageType());
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isMISForRealWorldEnabled() {
        return true;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel
    public boolean isSuggestionOnOneCharEnabled() {
        return true;
    }
}
