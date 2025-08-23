package gp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Airport;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Country;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.EssId;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.HierarchyInfo;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SearchDetail;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.DateFragment;
import okhttp3.internal.http2.Settings;
import org.jetbrains.annotations.NotNull;
import q00.SearchLocationQuery;
import qp2.GooglePrediction;
import s00.BasicImageFragment;
import s00.SearchLocationBasicItemFragment;
import s00.SearchLocationBasicTravelersFragment;
import s00.SearchLocationGraphicFragment;
import s00.SearchLocationItemFragment;
import s00.SearchLocationItemWithLinkFragment;
import s00.SearchLocationItemWithSubItemsFragment;
import s00.SearchLocationRecentSearchFragment;
import s00.SearchLocationTravelersByRoomFragment;

/* compiled from: SearchLocationToTypeaheadSuggestionsMapper.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u0004\u0018\u00010%*\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020(*\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010,\u001a\u00020+*\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lgp2/i;", "", "<init>", "()V", "Lq00/c$f;", "searchLocationResults", "", "lob", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PhoneLaunchActivity.TAG, "(Lq00/c$f;Ljava/lang/String;)Ljava/util/List;", "Lq00/c$d;", "items", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Ls00/b0;", "itemWithLink", "b", "(Ls00/b0;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ls00/l;", "basicItemFragment", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls00/l;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ls00/h0;", "itemWithSubItems", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls00/h0;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ls00/h0$b;", "subItems", "g", "(Ljava/util/List;)Ljava/util/List;", "Ls00/l0;", "recentSearchItem", "d", "(Ls00/l0;Ljava/lang/String;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ll10/e;", "", "h", "(Ll10/e;)Ljava/lang/Long;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Airport;", "i", "(Ls00/l;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Airport;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Country;", "j", "(Ls00/l;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Country;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gp2.i */
/* loaded from: classes2.dex */
public final class C30547i {
    /* renamed from: a */
    public final SuggestionV4 m91168a(SearchLocationBasicItemFragment basicItemFragment) {
        String sourceName;
        String string;
        String string2;
        SearchLocationGraphicFragment searchLocationGraphicFragment;
        BasicImageFragment basicImageFragment;
        String regionId = basicItemFragment.getRegionId();
        SearchLocationBasicItemFragment.AnalyticsInfo analyticsInfo = basicItemFragment.getAnalyticsInfo();
        String url = null;
        String category = analyticsInfo != null ? analyticsInfo.getCategory() : null;
        String geoType = basicItemFragment.getGeoType();
        if (geoType == null) {
            geoType = "";
        }
        SearchLocationBasicItemFragment.Graphic graphic = basicItemFragment.getGraphic();
        if (graphic != null && (searchLocationGraphicFragment = graphic.getSearchLocationGraphicFragment()) != null && (basicImageFragment = searchLocationGraphicFragment.getBasicImageFragment()) != null) {
            url = basicImageFragment.getUrl();
        }
        RegionNames regionNames = new RegionNames(basicItemFragment.getLocationFullName(), basicItemFragment.getLocationFullName(), basicItemFragment.getPrimaryText(), basicItemFragment.getPrimaryText(), basicItemFragment.getPrimaryText(), basicItemFragment.getSecondaryText());
        SearchLocationBasicItemFragment.AnalyticsInfo analyticsInfo2 = basicItemFragment.getAnalyticsInfo();
        if (analyticsInfo2 == null || (sourceName = analyticsInfo2.getSourceName()) == null) {
            sourceName = "";
        }
        String regionId2 = basicItemFragment.getRegionId();
        if (regionId2 == null) {
            regionId2 = "";
        }
        EssId essId = new EssId(sourceName, regionId2);
        String str = "";
        SearchLocationBasicItemFragment.Coordinates coordinates = basicItemFragment.getCoordinates();
        if (coordinates == null || (string = Double.valueOf(coordinates.getLatitude()).toString()) == null) {
            string = str;
        }
        SearchLocationBasicItemFragment.Coordinates coordinates2 = basicItemFragment.getCoordinates();
        if (coordinates2 != null && (string2 = Double.valueOf(coordinates2.getLongitude()).toString()) != null) {
            str = string2;
        }
        return new SuggestionV4(regionId, category, geoType, url, regionNames, essId, new Coordinates(string, str), new HierarchyInfo(m91176i(basicItemFragment), m91177j(basicItemFragment)), null, basicItemFragment.getPropertyId(), null, null, null, null, new GooglePrediction(basicItemFragment.getPrimaryText(), 0, String.valueOf(basicItemFragment.getRegionId()), String.valueOf(basicItemFragment.getRegionId()), C41063f.m123527n()), null, null, 65536, null);
    }

    /* renamed from: b */
    public final SuggestionV4 m91169b(SearchLocationItemWithLinkFragment itemWithLink) {
        return SuggestionV4.copy$default(m91168a(itemWithLink.getItem().getSearchLocationBasicItemFragment()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, itemWithLink.getLink(), Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    /* renamed from: c */
    public final SuggestionV4 m91170c(SearchLocationItemWithSubItemsFragment itemWithSubItems) {
        return m91168a(itemWithSubItems.getItem().getSearchLocationBasicItemFragment());
    }

    /* renamed from: d */
    public final SuggestionV4 m91171d(SearchLocationRecentSearchFragment recentSearchItem, String lob) {
        SearchLocationRecentSearchFragment.End end;
        DateFragment dateFragment;
        Long lM91175h;
        SearchLocationRecentSearchFragment.End end2;
        DateFragment dateFragment2;
        SearchLocationRecentSearchFragment.Start start;
        DateFragment dateFragment3;
        SearchLocationRecentSearchFragment.End end3;
        DateFragment dateFragment4;
        Long lM91175h2;
        SearchLocationRecentSearchFragment.End end4;
        DateFragment dateFragment5;
        SearchLocationRecentSearchFragment.Start start2;
        DateFragment dateFragment6;
        SuggestionV4 suggestionV4M91168a = m91168a(recentSearchItem.getItem().getSearchLocationBasicItemFragment());
        SearchLocationRecentSearchFragment.Travelers travelers = recentSearchItem.getTravelers();
        Long lM91175h3 = null;
        long jLongValue = 0;
        if ((travelers != null ? travelers.getOnSearchLocationBasicTravelers() : null) != null) {
            SearchLocationBasicTravelersFragment searchLocationBasicTravelersFragment = recentSearchItem.getTravelers().getOnSearchLocationBasicTravelers().getSearchLocationBasicTravelersFragment();
            SearchLocationRecentSearchFragment.DateRange dateRange = recentSearchItem.getDateRange();
            List listM123518e = C41062e.m123518e(Integer.valueOf(searchLocationBasicTravelersFragment.getAdults()));
            List<Integer> listM210022b = searchLocationBasicTravelersFragment.m210022b();
            List listM123518e2 = C41062e.m123518e(Integer.valueOf(listM210022b != null ? listM210022b.size() : 0));
            List listM123518e3 = searchLocationBasicTravelersFragment.m210022b() != null ? C41062e.m123518e(searchLocationBasicTravelersFragment.m210022b()) : null;
            int adults = searchLocationBasicTravelersFragment.getAdults();
            List<Integer> listM210022b2 = searchLocationBasicTravelersFragment.m210022b();
            Integer numValueOf = Integer.valueOf(adults + (listM210022b2 != null ? listM210022b2.size() : 0));
            Long lM91175h4 = (dateRange == null || (start2 = dateRange.getStart()) == null || (dateFragment6 = start2.getDateFragment()) == null) ? null : m91175h(dateFragment6);
            if (dateRange != null && (end4 = dateRange.getEnd()) != null && (dateFragment5 = end4.getDateFragment()) != null) {
                lM91175h3 = m91175h(dateFragment5);
            }
            Long l14 = lM91175h3;
            if (dateRange != null && (end3 = dateRange.getEnd()) != null && (dateFragment4 = end3.getDateFragment()) != null && (lM91175h2 = m91175h(dateFragment4)) != null) {
                jLongValue = lM91175h2.longValue();
            }
            return SuggestionV4.copy$default(suggestionV4M91168a, null, null, null, null, null, null, null, null, null, null, null, new SearchDetail(listM123518e, listM123518e2, null, listM123518e3, numValueOf, 0, lob, lM91175h4, l14, jLongValue), null, null, null, null, null, 129023, null);
        }
        SearchLocationRecentSearchFragment.Travelers travelers2 = recentSearchItem.getTravelers();
        if ((travelers2 != null ? travelers2.getOnSearchLocationTravelersByRoom() : null) == null) {
            return suggestionV4M91168a;
        }
        SearchLocationTravelersByRoomFragment searchLocationTravelersByRoomFragment = recentSearchItem.getTravelers().getOnSearchLocationTravelersByRoom().getSearchLocationTravelersByRoomFragment();
        SearchLocationRecentSearchFragment.DateRange dateRange2 = recentSearchItem.getDateRange();
        List<SearchLocationTravelersByRoomFragment.Room> listM210043a = searchLocationTravelersByRoomFragment.m210043a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM210043a, 10));
        Iterator<T> it = listM210043a.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((SearchLocationTravelersByRoomFragment.Room) it.next()).getSearchLocationBasicTravelersFragment().getAdults()));
        }
        List<SearchLocationTravelersByRoomFragment.Room> listM210043a2 = searchLocationTravelersByRoomFragment.m210043a();
        Long lM91175h5 = null;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM210043a2, 10));
        Iterator<T> it4 = listM210043a2.iterator();
        while (it4.hasNext()) {
            List<Integer> listM210022b3 = ((SearchLocationTravelersByRoomFragment.Room) it4.next()).getSearchLocationBasicTravelersFragment().m210022b();
            arrayList2.add(Integer.valueOf(listM210022b3 != null ? listM210022b3.size() : 0));
        }
        List<SearchLocationTravelersByRoomFragment.Room> listM210043a3 = searchLocationTravelersByRoomFragment.m210043a();
        long jLongValue2 = 0;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM210043a3, 10));
        Iterator<T> it5 = listM210043a3.iterator();
        while (it5.hasNext()) {
            List<Integer> listM210022b4 = ((SearchLocationTravelersByRoomFragment.Room) it5.next()).getSearchLocationBasicTravelersFragment().m210022b();
            if (listM210022b4 == null) {
                listM210022b4 = C41063f.m123527n();
            }
            arrayList3.add(listM210022b4);
        }
        List<SearchLocationTravelersByRoomFragment.Room> listM210043a4 = searchLocationTravelersByRoomFragment.m210043a();
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM210043a4, 10));
        for (SearchLocationTravelersByRoomFragment.Room room : listM210043a4) {
            int adults2 = room.getSearchLocationBasicTravelersFragment().getAdults();
            List<Integer> listM210022b5 = room.getSearchLocationBasicTravelersFragment().m210022b();
            arrayList4.add(Integer.valueOf(adults2 + (listM210022b5 != null ? listM210022b5.size() : 0)));
        }
        Integer numValueOf2 = Integer.valueOf(CollectionsKt.m123334h1(arrayList4));
        Integer numValueOf3 = Integer.valueOf(searchLocationTravelersByRoomFragment.m210043a().size());
        Long lM91175h6 = (dateRange2 == null || (start = dateRange2.getStart()) == null || (dateFragment3 = start.getDateFragment()) == null) ? null : m91175h(dateFragment3);
        if (dateRange2 != null && (end2 = dateRange2.getEnd()) != null && (dateFragment2 = end2.getDateFragment()) != null) {
            lM91175h5 = m91175h(dateFragment2);
        }
        if (dateRange2 != null && (end = dateRange2.getEnd()) != null && (dateFragment = end.getDateFragment()) != null && (lM91175h = m91175h(dateFragment)) != null) {
            jLongValue2 = lM91175h.longValue();
        }
        return SuggestionV4.copy$default(suggestionV4M91168a, null, null, null, null, null, null, null, null, null, null, null, new SearchDetail(arrayList, arrayList2, null, arrayList3, numValueOf2, numValueOf3, lob, lM91175h6, lM91175h5, jLongValue2), null, null, null, null, null, 129023, null);
    }

    /* renamed from: e */
    public final List<SuggestionV4> m91172e(List<SearchLocationQuery.Item> items, String lob) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            SearchLocationItemFragment searchLocationItemFragment = ((SearchLocationQuery.Item) it.next()).getSearchLocationItemFragment();
            if (searchLocationItemFragment.getSearchLocationBasicItemFragment() != null) {
                arrayList.add(m91168a(searchLocationItemFragment.getSearchLocationBasicItemFragment()));
            } else if (searchLocationItemFragment.getSearchLocationItemWithSubItemsFragment() != null) {
                arrayList.add(m91170c(searchLocationItemFragment.getSearchLocationItemWithSubItemsFragment()));
                arrayList.addAll(m91174g(searchLocationItemFragment.getSearchLocationItemWithSubItemsFragment().m209937b()));
            } else if (searchLocationItemFragment.getSearchLocationRecentSearchFragment() != null) {
                arrayList.add(m91171d(searchLocationItemFragment.getSearchLocationRecentSearchFragment(), lob));
            } else if (searchLocationItemFragment.getSearchLocationItemWithLinkFragment() != null) {
                arrayList.add(m91169b(searchLocationItemFragment.getSearchLocationItemWithLinkFragment()));
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public final List<SuggestionV4> m91173f(@NotNull SearchLocationQuery.SearchLocation searchLocationResults, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(searchLocationResults, "searchLocationResults");
        Intrinsics.checkNotNullParameter(lob, "lob");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = searchLocationResults.m192559d().iterator();
        while (it.hasNext()) {
            arrayList.addAll(m91172e(((SearchLocationQuery.ItemsGroup) it.next()).m192554a(), lob));
        }
        return arrayList;
    }

    /* renamed from: g */
    public final List<SuggestionV4> m91174g(List<SearchLocationItemWithSubItemsFragment.SubItem> subItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = subItems.iterator();
        while (it.hasNext()) {
            arrayList.add(m91168a(((SearchLocationItemWithSubItemsFragment.SubItem) it.next()).getSearchLocationBasicItemFragment()));
        }
        return arrayList;
    }

    /* renamed from: h */
    public final Long m91175h(DateFragment dateFragment) {
        if (dateFragment == null) {
            return null;
        }
        return Long.valueOf(LocalDate.of(dateFragment.getYear(), dateFragment.getMonth(), dateFragment.getDay()).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli());
    }

    /* renamed from: i */
    public final Airport m91176i(SearchLocationBasicItemFragment searchLocationBasicItemFragment) {
        String airportCode = searchLocationBasicItemFragment.getAirportCode();
        if (airportCode == null) {
            airportCode = "";
        }
        return new Airport(airportCode, "", null, "");
    }

    /* renamed from: j */
    public final Country m91177j(SearchLocationBasicItemFragment searchLocationBasicItemFragment) {
        return new Country("", "", "");
    }
}
