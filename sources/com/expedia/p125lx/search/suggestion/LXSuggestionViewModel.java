package com.expedia.p125lx.search.suggestion;

import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.utils.SuggestionStrUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/search/suggestion/LXSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getTitle", "", "getSubTitle", "getDisplayName", "suggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "getShortName", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXSuggestionViewModel extends BaseSuggestionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public LXSuggestionViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getDisplayName(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        StringSource stringSource = this.stringSource;
        String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        return stringSource.stripHtml(displayNameOrAnyAvailable);
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getShortName(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        StringSource stringSource = this.stringSource;
        String shortName = suggestion.regionNames.shortName;
        Intrinsics.checkNotNullExpressionValue(shortName, "shortName");
        return stringSource.stripHtml(shortName);
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getSubTitle() {
        if (getSuggestion().iconType == SuggestionV4.IconType.CURRENT_LOCATION_ICON) {
            return "";
        }
        String airportName = SuggestionStrUtils.formatAirportName(getShortName(getSuggestion()));
        Intrinsics.checkNotNullExpressionValue(airportName, "formatAirportName(...)");
        return airportName;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getTitle() {
        String cityName = SuggestionStrUtils.formatCityName(getDisplayName(getSuggestion()));
        Intrinsics.checkNotNullExpressionValue(cityName, "formatCityName(...)");
        return cityName;
    }
}
