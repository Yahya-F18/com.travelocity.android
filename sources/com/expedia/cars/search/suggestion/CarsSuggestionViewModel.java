package com.expedia.cars.search.suggestion;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.C13193R;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0014J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/search/suggestion/CarsSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "recentSearchInfo", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "getTitle", "", "bind", "", "getSubTitle", "", "getDisplayName", "suggestion", "Lcom/expedia/bookings/data/SuggestionV4;", "getShortName", "getIcon", "", "recentSearchesItemTitle", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarsSuggestionViewModel extends BaseSuggestionViewModel {
    public static final int $stable = 8;
    private RecentSearchInfo recentSearchInfo;

    @NotNull
    private final StringSource stringSource;

    public CarsSuggestionViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final String recentSearchesItemTitle(RecentSearchInfo recentSearchInfo) {
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2;
        boolean z14 = true;
        if (recentSearchInfo.isDropOffSame()) {
            String str = recentSearchInfo.getPickUpLocation().regionNames.shortName;
            if (str != null && !StringsKt.m130339n0(str)) {
                z14 = false;
            }
            anyAvailableName = z14 ? null : str;
            if (anyAvailableName != null) {
                return anyAvailableName;
            }
            String anyAvailableName = recentSearchInfo.getPickUpLocation().regionNames.getAnyAvailableName();
            Intrinsics.checkNotNullExpressionValue(anyAvailableName, "getAnyAvailableName(...)");
            return anyAvailableName;
        }
        StringSource stringSource = this.stringSource;
        int i14 = C13193R.string.car_recent_searches_title;
        String anyAvailableName2 = recentSearchInfo.getPickUpLocation().regionNames.shortName;
        if (anyAvailableName2 == null || StringsKt.m130339n0(anyAvailableName2)) {
            anyAvailableName2 = null;
        }
        if (anyAvailableName2 == null) {
            anyAvailableName2 = recentSearchInfo.getPickUpLocation().regionNames.getAnyAvailableName();
            Intrinsics.checkNotNullExpressionValue(anyAvailableName2, "getAnyAvailableName(...)");
        }
        SuggestionV4 dropOffLocation = recentSearchInfo.getDropOffLocation();
        String str2 = (dropOffLocation == null || (regionNames2 = dropOffLocation.regionNames) == null) ? null : regionNames2.shortName;
        if (str2 != null && !StringsKt.m130339n0(str2)) {
            z14 = false;
        }
        if (z14) {
            str2 = null;
        }
        if (str2 == null) {
            SuggestionV4 dropOffLocation2 = recentSearchInfo.getDropOffLocation();
            if (dropOffLocation2 != null && (regionNames = dropOffLocation2.regionNames) != null) {
                anyAvailableName = regionNames.getAnyAvailableName();
            }
            str2 = anyAvailableName == null ? "" : anyAvailableName;
        }
        return stringSource.fetchWithFormat(i14, anyAvailableName2, str2);
    }

    public final void bind(@NotNull RecentSearchInfo recentSearchInfo) {
        Intrinsics.checkNotNullParameter(recentSearchInfo, "recentSearchInfo");
        this.recentSearchInfo = recentSearchInfo;
        setSuggestion(recentSearchInfo.getPickUpLocation());
        getTitleObservable().onNext(getTitle());
        getSubtitleObservable().onNext(getSubTitle());
        getIconObservable().onNext(Integer.valueOf(getIcon()));
        getIconContentDescriptionObservable().onNext("");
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
    public int getIcon() {
        return getSuggestion().isHistoryItem() ? C18515R.drawable.icon__history : getSuggestion().isRecentSearchItem() ? C18515R.drawable.icon__history : getSuggestion().iconType == SuggestionV4.IconType.MAGNIFYING_GLASS_ICON ? C10001R.drawable.google_search : Intrinsics.m123810e(getSuggestion().type, "AIRPORT") ? C10001R.drawable.airport_suggest : super.getIcon();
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
        RecentSearchInfo recentSearchInfo = this.recentSearchInfo;
        if (recentSearchInfo == null || recentSearchInfo == null) {
            return "";
        }
        return LocaleBasedDateFormatUtils.localDateToEEEMMMd(recentSearchInfo.getPickupDate()) + ", " + recentSearchInfo.getPickUpTime() + " - " + LocaleBasedDateFormatUtils.localDateToEEEMMMd(recentSearchInfo.getDropOffDate()) + ", " + recentSearchInfo.getDropOffTime();
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public CharSequence getTitle() {
        RecentSearchInfo recentSearchInfo = this.recentSearchInfo;
        if (recentSearchInfo != null) {
            return recentSearchesItemTitle(recentSearchInfo);
        }
        if (!isChild(getSuggestion()) || !getSuggestion().isHistoryItem()) {
            return getDisplayName(getSuggestion());
        }
        String dashWithoutSpace = SuggestionStrUtils.formatDashWithoutSpace(getShortName(getSuggestion()));
        Intrinsics.m123812g(dashWithoutSpace);
        return dashWithoutSpace;
    }
}
