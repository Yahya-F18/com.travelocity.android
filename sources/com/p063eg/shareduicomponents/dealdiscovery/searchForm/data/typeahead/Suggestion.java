package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTypeaheadResponse.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0017HÆ\u0003J¢\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010'\u001a\u0004\b\u000e\u0010&R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006B"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "", "gaiaId", "", "category", "type", "regionNames", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/RegionNames;", "essId", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/EssId;", "coordinates", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Coordinates;", "hierarchyInfo", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/HierarchyInfo;", "isMinorAirport", "", "cityId", "filterRefinements", "", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterRefinement;", "googlePrediction", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/GooglePrediction;", "filterValue", "Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/RegionNames;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/EssId;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Coordinates;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/HierarchyInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/GooglePrediction;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;)V", "getGaiaId", "()Ljava/lang/String;", "getCategory", "getType", "getRegionNames", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/RegionNames;", "getEssId", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/EssId;", "getCoordinates", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Coordinates;", "getHierarchyInfo", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/HierarchyInfo;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCityId", "getFilterRefinements", "()Ljava/util/List;", "getGooglePrediction", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/GooglePrediction;", "getFilterValue", "()Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/RegionNames;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/EssId;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Coordinates;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/HierarchyInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/GooglePrediction;Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/FilterValue;)Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/Suggestion;", "equals", "other", "hashCode", "", "toString", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class Suggestion {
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

    @InterfaceC55851c("isMinorAirport")
    private final Boolean isMinorAirport;

    @InterfaceC55851c("regionNames")
    private final RegionNames regionNames;

    @InterfaceC55851c("type")
    @NotNull
    private final String type;

    public Suggestion(String str, String str2, @NotNull String type, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str3, List<FilterRefinement> list, GooglePrediction googlePrediction, FilterValue filterValue) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.gaiaId = str;
        this.category = str2;
        this.type = type;
        this.regionNames = regionNames;
        this.essId = essId;
        this.coordinates = coordinates;
        this.hierarchyInfo = hierarchyInfo;
        this.isMinorAirport = bool;
        this.cityId = str3;
        this.filterRefinements = list;
        this.googlePrediction = googlePrediction;
        this.filterValue = filterValue;
    }

    public static /* synthetic */ Suggestion copy$default(Suggestion suggestion, String str, String str2, String str3, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str4, List list, GooglePrediction googlePrediction, FilterValue filterValue, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = suggestion.gaiaId;
        }
        if ((i14 & 2) != 0) {
            str2 = suggestion.category;
        }
        if ((i14 & 4) != 0) {
            str3 = suggestion.type;
        }
        if ((i14 & 8) != 0) {
            regionNames = suggestion.regionNames;
        }
        if ((i14 & 16) != 0) {
            essId = suggestion.essId;
        }
        if ((i14 & 32) != 0) {
            coordinates = suggestion.coordinates;
        }
        if ((i14 & 64) != 0) {
            hierarchyInfo = suggestion.hierarchyInfo;
        }
        if ((i14 & 128) != 0) {
            bool = suggestion.isMinorAirport;
        }
        if ((i14 & 256) != 0) {
            str4 = suggestion.cityId;
        }
        if ((i14 & 512) != 0) {
            list = suggestion.filterRefinements;
        }
        if ((i14 & 1024) != 0) {
            googlePrediction = suggestion.googlePrediction;
        }
        if ((i14 & 2048) != 0) {
            filterValue = suggestion.filterValue;
        }
        GooglePrediction googlePrediction2 = googlePrediction;
        FilterValue filterValue2 = filterValue;
        String str5 = str4;
        List list2 = list;
        HierarchyInfo hierarchyInfo2 = hierarchyInfo;
        Boolean bool2 = bool;
        EssId essId2 = essId;
        Coordinates coordinates2 = coordinates;
        return suggestion.copy(str, str2, str3, regionNames, essId2, coordinates2, hierarchyInfo2, bool2, str5, list2, googlePrediction2, filterValue2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final List<FilterRefinement> component10() {
        return this.filterRefinements;
    }

    /* renamed from: component11, reason: from getter */
    public final GooglePrediction getGooglePrediction() {
        return this.googlePrediction;
    }

    /* renamed from: component12, reason: from getter */
    public final FilterValue getFilterValue() {
        return this.filterValue;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final RegionNames getRegionNames() {
        return this.regionNames;
    }

    /* renamed from: component5, reason: from getter */
    public final EssId getEssId() {
        return this.essId;
    }

    /* renamed from: component6, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: component7, reason: from getter */
    public final HierarchyInfo getHierarchyInfo() {
        return this.hierarchyInfo;
    }

    /* renamed from: component8, reason: from getter */
    public final Boolean getIsMinorAirport() {
        return this.isMinorAirport;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCityId() {
        return this.cityId;
    }

    @NotNull
    public final Suggestion copy(String gaiaId, String category, @NotNull String type, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean isMinorAirport, String cityId, List<FilterRefinement> filterRefinements, GooglePrediction googlePrediction, FilterValue filterValue) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Suggestion(gaiaId, category, type, regionNames, essId, coordinates, hierarchyInfo, isMinorAirport, cityId, filterRefinements, googlePrediction, filterValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Suggestion)) {
            return false;
        }
        Suggestion suggestion = (Suggestion) other;
        return Intrinsics.m123810e(this.gaiaId, suggestion.gaiaId) && Intrinsics.m123810e(this.category, suggestion.category) && Intrinsics.m123810e(this.type, suggestion.type) && Intrinsics.m123810e(this.regionNames, suggestion.regionNames) && Intrinsics.m123810e(this.essId, suggestion.essId) && Intrinsics.m123810e(this.coordinates, suggestion.coordinates) && Intrinsics.m123810e(this.hierarchyInfo, suggestion.hierarchyInfo) && Intrinsics.m123810e(this.isMinorAirport, suggestion.isMinorAirport) && Intrinsics.m123810e(this.cityId, suggestion.cityId) && Intrinsics.m123810e(this.filterRefinements, suggestion.filterRefinements) && Intrinsics.m123810e(this.googlePrediction, suggestion.googlePrediction) && Intrinsics.m123810e(this.filterValue, suggestion.filterValue);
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

    public final RegionNames getRegionNames() {
        return this.regionNames;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.gaiaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        RegionNames regionNames = this.regionNames;
        int iHashCode3 = (iHashCode2 + (regionNames == null ? 0 : regionNames.hashCode())) * 31;
        EssId essId = this.essId;
        int iHashCode4 = (iHashCode3 + (essId == null ? 0 : essId.hashCode())) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode5 = (iHashCode4 + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        HierarchyInfo hierarchyInfo = this.hierarchyInfo;
        int iHashCode6 = (iHashCode5 + (hierarchyInfo == null ? 0 : hierarchyInfo.hashCode())) * 31;
        Boolean bool = this.isMinorAirport;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.cityId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<FilterRefinement> list = this.filterRefinements;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        GooglePrediction googlePrediction = this.googlePrediction;
        int iHashCode10 = (iHashCode9 + (googlePrediction == null ? 0 : googlePrediction.hashCode())) * 31;
        FilterValue filterValue = this.filterValue;
        return iHashCode10 + (filterValue != null ? filterValue.hashCode() : 0);
    }

    public final Boolean isMinorAirport() {
        return this.isMinorAirport;
    }

    @NotNull
    public String toString() {
        return "Suggestion(gaiaId=" + this.gaiaId + ", category=" + this.category + ", type=" + this.type + ", regionNames=" + this.regionNames + ", essId=" + this.essId + ", coordinates=" + this.coordinates + ", hierarchyInfo=" + this.hierarchyInfo + ", isMinorAirport=" + this.isMinorAirport + ", cityId=" + this.cityId + ", filterRefinements=" + this.filterRefinements + ", googlePrediction=" + this.googlePrediction + ", filterValue=" + this.filterValue + ")";
    }

    public /* synthetic */ Suggestion(String str, String str2, String str3, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str4, List list, GooglePrediction googlePrediction, FilterValue filterValue, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, regionNames, essId, coordinates, hierarchyInfo, bool, str4, list, (i14 & 1024) != 0 ? null : googlePrediction, (i14 & 2048) != 0 ? null : filterValue);
    }
}
