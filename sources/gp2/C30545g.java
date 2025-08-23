package gp2;

import android.content.res.Resources;
import ap2.C5052g;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterCategoryValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterRefinement;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.FilterValue;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.ListingProps;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SearchDetail;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import ef3.EGDSTeamTypeaheadCustomList;
import java.util.Iterator;
import java.util.List;
import jp2.TypeaheadConfigurationV4;
import kotlin.C27808y1;
import kotlin.InterfaceC27760k;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.SearchLocationItemsGroup;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import q00.SearchLocationQuery;

/* compiled from: SearchLocationManager.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0011J!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0004\b\u001a\u0010\u0018J-\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b)\u0010*J)\u0010-\u001a\u00020(2\u0006\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010*J1\u0010.\u001a\u00020(2\u0006\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020(2\u0006\u0010+\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b0\u00101J+\u00106\u001a\u0004\u0018\u00010\f2\u0006\u00103\u001a\u0002022\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u00107J7\u0010<\u001a\u00020\f2\u0006\u00105\u001a\u0002042\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020(H\u0002¢\u0006\u0004\b<\u0010=J'\u0010>\u001a\u00020\f2\u0006\u00105\u001a\u0002042\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010AR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010BR\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010DR(\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010S¨\u0006U"}, m122960d2 = {"Lgp2/g;", "", "Ljp2/b;", "config", "Lfp2/y1;", "stringComposer", "Lgp2/b;", "searchLocationContextWrapper", "<init>", "(Ljp2/b;Lfp2/y1;Lgp2/b;)V", "Lq00/c$f;", "searchLocationResults", "", "dateFormat", "", "Lfp2/e0;", "h", "(Lq00/c$f;Ljava/lang/String;)Ljava/util/List;", "lob", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "i", "searchLocationItemGroupsList", "Lef3/d;", "d", "(Ljava/util/List;)Ljava/util/List;", "typeaheadCustomList", "e", "Lfp2/k;", "searchLocationBasicItem", "Lkotlin/Pair;", "", "g", "(Lfp2/k;Ljava/lang/String;)Lkotlin/Pair;", "suggestionV4", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", PhoneLaunchActivity.TAG, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lfp2/k;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", TextNodeElement.JSON_PROPERTY_TEXT, "subText", "suggestion", "", "k", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)Z", "primaryText", "secondaryText", "m", "j", "(Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/lang/String;)Z", "l", "(Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lfp2/k;)Z", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "regionNames", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;)Ljava/lang/String;", "startDate", "endDate", "nights", "withoutRoom", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;Ljava/lang/String;IZ)Ljava/lang/String;", "b", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljp2/b;", "Lfp2/y1;", "Lgp2/b;", "Lap2/g;", "Lap2/g;", "dateUtils", "Ljava/util/List;", "getSearchLocationSuggestions", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "searchLocationSuggestions", "Lgp2/i;", "Lgp2/i;", "searchLocationToTypeaheadSuggestionsMapper", "Lgp2/h;", "Lgp2/h;", "searchLocationResponseToSearchLocationItemsMapper", "Lgp2/f;", "Lgp2/f;", "searchLocationItemToTypeaheadItemMapper", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gp2.g */
/* loaded from: classes2.dex */
public final class C30545g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TypeaheadConfigurationV4 config;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C27808y1 stringComposer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C30540b searchLocationContextWrapper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<SuggestionV4> searchLocationSuggestions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C30547i searchLocationToTypeaheadSuggestionsMapper;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C30546h searchLocationResponseToSearchLocationItemsMapper;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C30544f searchLocationItemToTypeaheadItemMapper;

    public C30545g(@NotNull TypeaheadConfigurationV4 config, @NotNull C27808y1 stringComposer, @NotNull C30540b searchLocationContextWrapper) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(stringComposer, "stringComposer");
        Intrinsics.checkNotNullParameter(searchLocationContextWrapper, "searchLocationContextWrapper");
        this.config = config;
        this.stringComposer = stringComposer;
        this.searchLocationContextWrapper = searchLocationContextWrapper;
        this.dateUtils = new C5052g();
        this.searchLocationSuggestions = C41063f.m123527n();
        this.searchLocationToTypeaheadSuggestionsMapper = new C30547i();
        this.searchLocationResponseToSearchLocationItemsMapper = new C30546h(null, config.getIsFullDetailsRecentSearchesReformatOn(), searchLocationContextWrapper, 1, null);
        this.searchLocationItemToTypeaheadItemMapper = new C30544f();
    }

    /* renamed from: a */
    public final String m91139a(SearchDetail searchDetail, String startDate, String endDate, int nights, boolean withoutRoom) throws Resources.NotFoundException {
        if (searchDetail.getTotalTravelerCount() == null || !withoutRoom) {
            if (searchDetail.getTotalTravelerCount() == null || searchDetail.getRoomCount() == null) {
                return this.searchLocationContextWrapper.m91107a(startDate, endDate);
            }
            return this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_multirooms_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("nights", this.searchLocationContextWrapper.m91110d(nights)), TuplesKt.m122991a("travelers", this.searchLocationContextWrapper.m91113g(searchDetail.getTotalTravelerCount().intValue())), TuplesKt.m122991a(ShareLogConstants.ROOMS, this.searchLocationContextWrapper.m91111e(searchDetail.getRoomCount().intValue()))));
        }
        return this.searchLocationContextWrapper.m91107a(startDate, endDate) + " | " + this.searchLocationContextWrapper.m91110d(nights) + " | " + this.searchLocationContextWrapper.m91113g(searchDetail.getTotalTravelerCount().intValue());
    }

    /* renamed from: b */
    public final String m91140b(SearchDetail searchDetail, String startDate, String endDate) {
        Integer totalTravelerCount = searchDetail.getTotalTravelerCount();
        String strM91113g = totalTravelerCount != null ? this.searchLocationContextWrapper.m91113g(totalTravelerCount.intValue()) : null;
        Integer roomCount = searchDetail.getRoomCount();
        String strM91111e = roomCount != null ? this.searchLocationContextWrapper.m91111e(roomCount.intValue()) : null;
        return (strM91113g == null || strM91113g.length() == 0 || strM91111e == null || strM91111e.length() == 0) ? (strM91113g == null || strM91113g.length() == 0) ? this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_date_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate))) : this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_date_travelers_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("travelers", strM91113g.toString()))) : this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_date_travelers_rooms_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("travelers", strM91113g.toString()), TuplesKt.m122991a(ShareLogConstants.ROOMS, strM91111e.toString())));
    }

    /* renamed from: c */
    public final String m91141c(RegionNames regionNames, SearchDetail searchDetail, String dateFormat) {
        if (searchDetail == null) {
            String secondaryDisplayName = regionNames.getSecondaryDisplayName();
            if (secondaryDisplayName == null || secondaryDisplayName.length() == 0) {
                return null;
            }
            return secondaryDisplayName;
        }
        Triple<String, String, Integer> tripleM23925d = this.dateUtils.m23925d(searchDetail.getStartDate(), searchDetail.getEndDate(), dateFormat);
        String strM122985a = tripleM23925d.m122985a();
        String strM122986b = tripleM23925d.m122986b();
        int iIntValue = tripleM23925d.m122987c().intValue();
        Integer roomCount = searchDetail.getRoomCount();
        int iIntValue2 = roomCount != null ? roomCount.intValue() : 0;
        boolean z14 = this.config.getIsBasicTravelerSelector() || iIntValue2 == 0;
        if (strM122985a != null && strM122986b != null) {
            return this.config.getIsFullDetailsRecentSearchesReformatOn() ? m91140b(searchDetail, strM122985a, strM122986b) : m91139a(searchDetail, strM122985a, strM122986b, iIntValue, z14);
        }
        if (searchDetail.getTotalTravelerCount() != null && z14) {
            return this.searchLocationContextWrapper.m91113g(searchDetail.getTotalTravelerCount().intValue());
        }
        if (searchDetail.getTotalTravelerCount() == null || iIntValue2 <= 0) {
            return null;
        }
        return this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_multirooms_dateless_TEMPL), C41077t.m123594n(TuplesKt.m122991a("travelers", this.searchLocationContextWrapper.m91113g(searchDetail.getTotalTravelerCount().intValue())), TuplesKt.m122991a(ShareLogConstants.ROOMS, this.searchLocationContextWrapper.m91111e(iIntValue2))));
    }

    @NotNull
    /* renamed from: d */
    public final List<EGDSTeamTypeaheadCustomList> m91142d(@NotNull List<SearchLocationItemsGroup> searchLocationItemGroupsList) {
        Intrinsics.checkNotNullParameter(searchLocationItemGroupsList, "searchLocationItemGroupsList");
        return this.searchLocationItemToTypeaheadItemMapper.m91136h(searchLocationItemGroupsList);
    }

    @NotNull
    /* renamed from: e */
    public final List<SearchLocationItemsGroup> m91143e(@NotNull List<EGDSTeamTypeaheadCustomList> typeaheadCustomList) {
        Intrinsics.checkNotNullParameter(typeaheadCustomList, "typeaheadCustomList");
        return this.searchLocationItemToTypeaheadItemMapper.m91131c(typeaheadCustomList);
    }

    /* renamed from: f */
    public final FilterValue m91144f(@NotNull SuggestionV4 suggestionV4, @NotNull InterfaceC27760k searchLocationBasicItem) {
        FilterRefinement filterRefinement;
        List<FilterValue> arrayOfValues;
        Object next;
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        Intrinsics.checkNotNullParameter(searchLocationBasicItem, "searchLocationBasicItem");
        List<FilterRefinement> filterRefinements = suggestionV4.getFilterRefinements();
        Object obj = null;
        if (filterRefinements != null) {
            Iterator<T> it = filterRefinements.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((FilterRefinement) next).getCategory().getExternalId(), FilterCategoryValue.POPULAR_FILTER.getId())) {
                    break;
                }
            }
            filterRefinement = (FilterRefinement) next;
        } else {
            filterRefinement = null;
        }
        if (filterRefinement == null || (arrayOfValues = filterRefinement.getArrayOfValues()) == null) {
            return null;
        }
        Iterator<T> it4 = arrayOfValues.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next2 = it4.next();
            if (Intrinsics.m123810e(((FilterValue) next2).getDisplayName(), searchLocationBasicItem.getSubtext())) {
                obj = next2;
                break;
            }
        }
        return (FilterValue) obj;
    }

    @NotNull
    /* renamed from: g */
    public final Pair<SuggestionV4, Integer> m91145g(@NotNull InterfaceC27760k searchLocationBasicItem, @NotNull String dateFormat) {
        SuggestionV4 suggestionV4Copy$default;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(searchLocationBasicItem, "searchLocationBasicItem");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        String text = searchLocationBasicItem.getText();
        String subtext = searchLocationBasicItem.getSubtext();
        Iterator<T> it = this.searchLocationSuggestions.iterator();
        while (true) {
            suggestionV4Copy$default = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            SuggestionV4 suggestionV4 = (SuggestionV4) next;
            if (m91151m(text, subtext, suggestionV4) || m91148j(text, subtext, suggestionV4, dateFormat) || m91150l(text, suggestionV4, searchLocationBasicItem)) {
                break;
            }
        }
        SuggestionV4 suggestionV42 = (SuggestionV4) next;
        Integer numValueOf = suggestionV42 != null ? Integer.valueOf(this.searchLocationSuggestions.indexOf(suggestionV42)) : null;
        if (suggestionV42 == null) {
            Iterator<T> it4 = this.searchLocationSuggestions.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (m91149k(text, subtext, (SuggestionV4) next2)) {
                    break;
                }
            }
            SuggestionV4 suggestionV43 = (SuggestionV4) next2;
            if (suggestionV43 != null) {
                numValueOf = Integer.valueOf(this.searchLocationSuggestions.indexOf(suggestionV43));
            }
            if (suggestionV43 != null) {
                ListingProps listingProps = suggestionV43.getListingProps();
                RegionNames regionNames = new RegionNames(text, listingProps != null ? listingProps.getListingId() : null, null, null, text, subtext);
                ListingProps listingProps2 = suggestionV43.getListingProps();
                suggestionV4Copy$default = SuggestionV4.copy$default(suggestionV43, null, null, null, null, regionNames, null, null, null, null, listingProps2 != null ? listingProps2.getExpediaId() : null, null, null, null, null, null, null, null, 130543, null);
            }
            suggestionV42 = suggestionV4Copy$default;
        }
        if (suggestionV42 == null) {
            suggestionV42 = new SuggestionV4("", null, "", null, new RegionNames(text, text, text, null, text, subtext), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, 122888, null);
        }
        return new Pair<>(suggestionV42, numValueOf);
    }

    @NotNull
    /* renamed from: h */
    public final List<SearchLocationItemsGroup> m91146h(@NotNull SearchLocationQuery.SearchLocation searchLocationResults, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(searchLocationResults, "searchLocationResults");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        return this.searchLocationResponseToSearchLocationItemsMapper.m91163k(searchLocationResults, dateFormat);
    }

    @NotNull
    /* renamed from: i */
    public final List<SuggestionV4> m91147i(@NotNull SearchLocationQuery.SearchLocation searchLocationResults, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(searchLocationResults, "searchLocationResults");
        Intrinsics.checkNotNullParameter(lob, "lob");
        return this.searchLocationToTypeaheadSuggestionsMapper.m91173f(searchLocationResults, lob);
    }

    /* renamed from: j */
    public final boolean m91148j(String primaryText, String secondaryText, SuggestionV4 suggestion, String dateFormat) {
        RegionNames regionNames = suggestion.getRegionNames();
        if (Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null)) {
            return Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName()) || Intrinsics.m123810e(secondaryText, m91141c(suggestion.getRegionNames(), suggestion.getSearchDetail(), dateFormat));
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m91149k(String text, String subText, SuggestionV4 suggestion) {
        ListingProps listingProps = suggestion.getListingProps();
        return Intrinsics.m123810e(text, listingProps != null ? listingProps.getHeadline() : null) && Intrinsics.m123810e(subText, suggestion.getListingProps().getBaseLocation());
    }

    /* renamed from: l */
    public final boolean m91150l(String primaryText, SuggestionV4 suggestion, InterfaceC27760k searchLocationBasicItem) {
        FilterValue filterValueM91144f = m91144f(suggestion, searchLocationBasicItem);
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && filterValueM91144f != null;
    }

    /* renamed from: m */
    public final boolean m91151m(String primaryText, String secondaryText, SuggestionV4 suggestion) {
        RegionNames regionNames = suggestion.getRegionNames();
        return Intrinsics.m123810e(primaryText, regionNames != null ? regionNames.getPrimaryDisplayName() : null) && Intrinsics.m123810e(secondaryText, suggestion.getRegionNames().getSecondaryDisplayName());
    }

    /* renamed from: n */
    public final void m91152n(@NotNull List<SuggestionV4> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.searchLocationSuggestions = list;
    }
}
