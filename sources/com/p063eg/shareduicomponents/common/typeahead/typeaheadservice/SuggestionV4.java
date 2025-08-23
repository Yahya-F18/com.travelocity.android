package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePrediction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Settings;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u001dHÆ\u0003JÔ\u0001\u0010K\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0002\u0010LJ\u0013\u0010M\u001a\u00020\u00102\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020PHÖ\u0001J\t\u0010Q\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010.\u001a\u0004\b\u000f\u0010-R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006R"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "", "gaiaId", "", "category", "type", "imageUrl", "regionNames", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/RegionNames;", "essId", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/EssId;", "coordinates", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "hierarchyInfo", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/HierarchyInfo;", "isMinorAirport", "", "hotelId", "cityId", "searchDetail", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;", "filterRefinements", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterRefinement;", "listingProps", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/ListingProps;", "googlePrediction", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePrediction;", "filterValue", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/EssId;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/HierarchyInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;Ljava/util/List;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/ListingProps;Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePrediction;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;)V", "getGaiaId", "()Ljava/lang/String;", "getCategory", "getType", "getImageUrl", "getRegionNames", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/RegionNames;", "getEssId", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/EssId;", "getCoordinates", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "getHierarchyInfo", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/HierarchyInfo;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHotelId", "getCityId", "getSearchDetail", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;", "getFilterRefinements", "()Ljava/util/List;", "getListingProps", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/ListingProps;", "getGooglePrediction", "()Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePrediction;", "getFilterValue", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/EssId;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/HierarchyInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SearchDetail;Ljava/util/List;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/ListingProps;Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePrediction;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/FilterValue;)Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "equals", "other", "hashCode", "", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class SuggestionV4 {
    public static final int $stable = 8;

    @InterfaceC55851c("category")
    private final String category;

    @InterfaceC55851c("cityId")
    private final String cityId;

    @InterfaceC55851c("coordinates")
    private final Coordinates coordinates;

    @InterfaceC55851c("essId")
    private final EssId essId;

    @InterfaceC55851c("filterRefinements")
    private final List<FilterRefinement> filterRefinements;
    private final FilterValue filterValue;

    @InterfaceC55851c("gaiaId")
    private final String gaiaId;
    private final GooglePrediction googlePrediction;

    @InterfaceC55851c("hierarchyInfo")
    private final HierarchyInfo hierarchyInfo;

    @InterfaceC55851c("hotelId")
    private final String hotelId;

    @InterfaceC55851c("imageUrl")
    private final String imageUrl;

    @InterfaceC55851c("isMinorAirport")
    private final Boolean isMinorAirport;

    @InterfaceC55851c("listingProps")
    private final ListingProps listingProps;

    @InterfaceC55851c("regionNames")
    private final RegionNames regionNames;

    @InterfaceC55851c("searchDetail")
    private final SearchDetail searchDetail;

    @InterfaceC55851c("type")
    private final String type;

    public SuggestionV4() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Settings.DEFAULT_INITIAL_WINDOW_SIZE, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCityId() {
        return this.cityId;
    }

    /* renamed from: component12, reason: from getter */
    public final SearchDetail getSearchDetail() {
        return this.searchDetail;
    }

    public final List<FilterRefinement> component13() {
        return this.filterRefinements;
    }

    /* renamed from: component14, reason: from getter */
    public final ListingProps getListingProps() {
        return this.listingProps;
    }

    /* renamed from: component15, reason: from getter */
    public final GooglePrediction getGooglePrediction() {
        return this.googlePrediction;
    }

    /* renamed from: component16, reason: from getter */
    public final FilterValue getFilterValue() {
        return this.filterValue;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final RegionNames getRegionNames() {
        return this.regionNames;
    }

    /* renamed from: component6, reason: from getter */
    public final EssId getEssId() {
        return this.essId;
    }

    /* renamed from: component7, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: component8, reason: from getter */
    public final HierarchyInfo getHierarchyInfo() {
        return this.hierarchyInfo;
    }

    /* renamed from: component9, reason: from getter */
    public final Boolean getIsMinorAirport() {
        return this.isMinorAirport;
    }

    @NotNull
    public final SuggestionV4 copy(String gaiaId, String category, String type, String imageUrl, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean isMinorAirport, String hotelId, String cityId, SearchDetail searchDetail, List<FilterRefinement> filterRefinements, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue) {
        return new SuggestionV4(gaiaId, category, type, imageUrl, regionNames, essId, coordinates, hierarchyInfo, isMinorAirport, hotelId, cityId, searchDetail, filterRefinements, listingProps, googlePrediction, filterValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionV4)) {
            return false;
        }
        SuggestionV4 suggestionV4 = (SuggestionV4) other;
        return Intrinsics.m123810e(this.gaiaId, suggestionV4.gaiaId) && Intrinsics.m123810e(this.category, suggestionV4.category) && Intrinsics.m123810e(this.type, suggestionV4.type) && Intrinsics.m123810e(this.imageUrl, suggestionV4.imageUrl) && Intrinsics.m123810e(this.regionNames, suggestionV4.regionNames) && Intrinsics.m123810e(this.essId, suggestionV4.essId) && Intrinsics.m123810e(this.coordinates, suggestionV4.coordinates) && Intrinsics.m123810e(this.hierarchyInfo, suggestionV4.hierarchyInfo) && Intrinsics.m123810e(this.isMinorAirport, suggestionV4.isMinorAirport) && Intrinsics.m123810e(this.hotelId, suggestionV4.hotelId) && Intrinsics.m123810e(this.cityId, suggestionV4.cityId) && Intrinsics.m123810e(this.searchDetail, suggestionV4.searchDetail) && Intrinsics.m123810e(this.filterRefinements, suggestionV4.filterRefinements) && Intrinsics.m123810e(this.listingProps, suggestionV4.listingProps) && Intrinsics.m123810e(this.googlePrediction, suggestionV4.googlePrediction) && Intrinsics.m123810e(this.filterValue, suggestionV4.filterValue);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCityId() {
        return this.cityId;
    }

    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    public final EssId getEssId() {
        return this.essId;
    }

    public final List<FilterRefinement> getFilterRefinements() {
        return this.filterRefinements;
    }

    public final FilterValue getFilterValue() {
        return this.filterValue;
    }

    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final GooglePrediction getGooglePrediction() {
        return this.googlePrediction;
    }

    public final HierarchyInfo getHierarchyInfo() {
        return this.hierarchyInfo;
    }

    public final String getHotelId() {
        return this.hotelId;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final ListingProps getListingProps() {
        return this.listingProps;
    }

    public final RegionNames getRegionNames() {
        return this.regionNames;
    }

    public final SearchDetail getSearchDetail() {
        return this.searchDetail;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.gaiaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        RegionNames regionNames = this.regionNames;
        int iHashCode5 = (iHashCode4 + (regionNames == null ? 0 : regionNames.hashCode())) * 31;
        EssId essId = this.essId;
        int iHashCode6 = (iHashCode5 + (essId == null ? 0 : essId.hashCode())) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode7 = (iHashCode6 + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        HierarchyInfo hierarchyInfo = this.hierarchyInfo;
        int iHashCode8 = (iHashCode7 + (hierarchyInfo == null ? 0 : hierarchyInfo.hashCode())) * 31;
        Boolean bool = this.isMinorAirport;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.hotelId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cityId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SearchDetail searchDetail = this.searchDetail;
        int iHashCode12 = (iHashCode11 + (searchDetail == null ? 0 : searchDetail.hashCode())) * 31;
        List<FilterRefinement> list = this.filterRefinements;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        ListingProps listingProps = this.listingProps;
        int iHashCode14 = (iHashCode13 + (listingProps == null ? 0 : listingProps.hashCode())) * 31;
        GooglePrediction googlePrediction = this.googlePrediction;
        int iHashCode15 = (iHashCode14 + (googlePrediction == null ? 0 : googlePrediction.hashCode())) * 31;
        FilterValue filterValue = this.filterValue;
        return iHashCode15 + (filterValue != null ? filterValue.hashCode() : 0);
    }

    public final Boolean isMinorAirport() {
        return this.isMinorAirport;
    }

    @NotNull
    public String toString() {
        return "SuggestionV4(gaiaId=" + this.gaiaId + ", category=" + this.category + ", type=" + this.type + ", imageUrl=" + this.imageUrl + ", regionNames=" + this.regionNames + ", essId=" + this.essId + ", coordinates=" + this.coordinates + ", hierarchyInfo=" + this.hierarchyInfo + ", isMinorAirport=" + this.isMinorAirport + ", hotelId=" + this.hotelId + ", cityId=" + this.cityId + ", searchDetail=" + this.searchDetail + ", filterRefinements=" + this.filterRefinements + ", listingProps=" + this.listingProps + ", googlePrediction=" + this.googlePrediction + ", filterValue=" + this.filterValue + ")";
    }

    public SuggestionV4(String str, String str2, String str3, String str4, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str5, String str6, SearchDetail searchDetail, List<FilterRefinement> list, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue) {
        this.gaiaId = str;
        this.category = str2;
        this.type = str3;
        this.imageUrl = str4;
        this.regionNames = regionNames;
        this.essId = essId;
        this.coordinates = coordinates;
        this.hierarchyInfo = hierarchyInfo;
        this.isMinorAirport = bool;
        this.hotelId = str5;
        this.cityId = str6;
        this.searchDetail = searchDetail;
        this.filterRefinements = list;
        this.listingProps = listingProps;
        this.googlePrediction = googlePrediction;
        this.filterValue = filterValue;
    }

    public /* synthetic */ SuggestionV4(String str, String str2, String str3, String str4, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str5, String str6, SearchDetail searchDetail, List list, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : regionNames, (i14 & 32) != 0 ? null : essId, (i14 & 64) != 0 ? null : coordinates, (i14 & 128) != 0 ? null : hierarchyInfo, (i14 & 256) != 0 ? null : bool, (i14 & 512) != 0 ? null : str5, (i14 & 1024) != 0 ? null : str6, (i14 & 2048) != 0 ? null : searchDetail, (i14 & 4096) != 0 ? null : list, (i14 & Segment.SIZE) != 0 ? null : listingProps, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : googlePrediction, (i14 & 32768) != 0 ? null : filterValue);
    }
}
