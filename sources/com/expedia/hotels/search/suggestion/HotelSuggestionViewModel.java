package com.expedia.hotels.search.suggestion;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.travelgraph.SearchInfo;
import com.expedia.bookings.extensions.TravelGraphRoomListExtensionsKt;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.hotels.C15181R;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/search/suggestion/HotelSuggestionViewModel;", "Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getTitle", "", "getSubTitle", "getIcon", "", "getMultiRoomSubTitle", "searchInfo", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "getStartDate", "getEndDate", "getNightsString", "", "getMultiRoomGuestsString", "getRoomsString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class HotelSuggestionViewModel extends BaseSuggestionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public HotelSuggestionViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    private final String getEndDate(SearchInfo searchInfo) {
        return LocaleBasedDateFormatUtils.localDateToMMMd(searchInfo.getEndDate());
    }

    private final String getMultiRoomGuestsString(SearchInfo searchInfo) {
        return this.stringSource.fetchQuantityString(C10001R.plurals.number_of_guests, TravelGraphRoomListExtensionsKt.totalTravelers(searchInfo.getRooms()), Integer.valueOf(TravelGraphRoomListExtensionsKt.totalTravelers(searchInfo.getRooms())));
    }

    private final String getMultiRoomSubTitle(SearchInfo searchInfo) {
        StringSource stringSource = this.stringSource;
        return stringSource.formatWithPhrase(stringSource.fetch(C15181R.string.suggestion_search_info_multiroom_dropdown_TEMPLATE), C41077t.m123590j(), C41077t.m123594n(TuplesKt.m122991a("startdate", getStartDate(searchInfo)), TuplesKt.m122991a("enddate", getEndDate(searchInfo)), TuplesKt.m122991a("nights", getNightsString(searchInfo)), TuplesKt.m122991a("guests", getMultiRoomGuestsString(searchInfo)), TuplesKt.m122991a(ShareLogConstants.ROOMS, getRoomsString(searchInfo)))).toString();
    }

    private final CharSequence getNightsString(SearchInfo searchInfo) {
        StringSource stringSource = this.stringSource;
        return stringSource.formatWithPhrase(stringSource.fetchQuantityString(C15181R.plurals.number_of_nights_TEMPLATE, searchInfo.totalStay(), new Object[0]), C41077t.m123590j(), C41076s.m123584f(TuplesKt.m122991a("night", String.valueOf(searchInfo.totalStay()))));
    }

    private final CharSequence getRoomsString(SearchInfo searchInfo) {
        StringSource stringSource = this.stringSource;
        return stringSource.formatWithPhrase(stringSource.fetchQuantityString(C10001R.plurals.number_of_room_TEMPLATE, searchInfo.getRooms().size(), new Object[0]), C41077t.m123590j(), C41076s.m123584f(TuplesKt.m122991a(PlaceTypes.ROOM, String.valueOf(searchInfo.getRooms().size()))));
    }

    private final String getStartDate(SearchInfo searchInfo) {
        return LocaleBasedDateFormatUtils.localDateToMMMd(searchInfo.getStartDate());
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    public int getIcon() {
        return getSuggestion().isHistoryItem() ? C18515R.drawable.icon__history : getSuggestion().isRecentSearchItem() ? C18515R.drawable.icon__history : getSuggestion().iconType == SuggestionV4.IconType.MAGNIFYING_GLASS_ICON ? C10001R.drawable.google_search : Intrinsics.m123810e(getSuggestion().type, "HOTEL") ? C10001R.drawable.hotel_suggest : Intrinsics.m123810e(getSuggestion().type, "AIRPORT") ? C10001R.drawable.airport_suggest : super.getIcon();
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getSubTitle() {
        if (getSearchInfo() == null) {
            return "";
        }
        SearchInfo searchInfo = getSearchInfo();
        Intrinsics.m123812g(searchInfo);
        return getMultiRoomSubTitle(searchInfo);
    }

    @Override // com.expedia.bookings.androidcommon.search.suggestion.BaseSuggestionViewModel
    @NotNull
    public String getTitle() {
        String str;
        StringSource stringSource = this.stringSource;
        SuggestionV4.RegionNames regionNames = getSuggestion().regionNames;
        if (regionNames == null || (str = regionNames.displayName) == null) {
            str = "";
        }
        return stringSource.stripHtml(str);
    }
}
