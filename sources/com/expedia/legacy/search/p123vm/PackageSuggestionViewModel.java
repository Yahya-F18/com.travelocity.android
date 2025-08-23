package com.expedia.legacy.search.p123vm;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.utils.StrUtils;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/PackageSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "isOrigin", "", "<init>", "(Z)V", "getTitle", "", "getSubTitle", "getIcon", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageSuggestionViewModel extends BaseSuggestionViewModel {
    public static final int $stable = 0;
    private final boolean isOrigin;

    public PackageSuggestionViewModel(boolean z14) {
        this.isOrigin = z14;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    public int getIcon() {
        return getSuggestion().isHistoryItem() ? C18515R.drawable.icon__history : getSuggestion().isRecentSearchItem() ? C18515R.drawable.icon__history : getSuggestion().iconType == SuggestionV4.IconType.MAGNIFYING_GLASS_ICON ? C10001R.drawable.google_search : Intrinsics.m123810e(getSuggestion().type, "AIRPORT") ? C10001R.drawable.airport_suggest : Intrinsics.m123810e(getSuggestion().type, "HOTEL") ? C18515R.drawable.icon__lob_hotels : Intrinsics.m123810e(getSuggestion().type, "POI") ? C18515R.drawable.icon__place : C18515R.drawable.icon__place;
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getSubTitle() {
        return this.isOrigin ? StrUtils.formatCityStateName(getDisplayName(getSuggestion())) : "";
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getTitle() {
        SuggestionV4.HierarchyInfo hierarchyInfo = getSuggestion().hierarchyInfo;
        boolean z14 = hierarchyInfo != null ? hierarchyInfo.isChild : false;
        boolean zIsHistoryItem = getSuggestion().isHistoryItem();
        String displayName = getDisplayName(getSuggestion());
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        String shortName = getSuggestion().regionNames.shortName;
        Intrinsics.checkNotNullExpressionValue(shortName, "shortName");
        String strStripHtml = htmlCompat.stripHtml(shortName);
        if (this.isOrigin) {
            if (z14 && zIsHistoryItem) {
                displayName = strStripHtml;
            }
            String airportName = SuggestionStrUtils.formatAirportName(displayName);
            Intrinsics.checkNotNullExpressionValue(airportName, "formatAirportName(...)");
            return airportName;
        }
        if (!z14 || !zIsHistoryItem) {
            return displayName;
        }
        String dashWithoutSpace = SuggestionStrUtils.formatDashWithoutSpace(strStripHtml);
        Intrinsics.checkNotNullExpressionValue(dashWithoutSpace, "formatDashWithoutSpace(...)");
        return dashWithoutSpace;
    }
}
