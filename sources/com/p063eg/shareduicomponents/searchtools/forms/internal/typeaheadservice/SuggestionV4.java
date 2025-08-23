package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import np3.InterfaceC55851c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import qp2.GooglePrediction;
import s00.SearchLocationItemWithLinkFragment;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001:\u0001dB¿\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b/\u00100J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010#J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\b=\u0010>Jà\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bA\u0010#J\u0010\u0010C\u001a\u00020BHÖ\u0001¢\u0006\u0004\bC\u0010DJ\u001a\u0010F\u001a\u00020\u000f2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bF\u0010GR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010H\u001a\u0004\bJ\u0010#R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010H\u001a\u0004\bK\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010H\u001a\u0004\bL\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010M\u001a\u0004\bN\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010O\u001a\u0004\bP\u0010*R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010Q\u001a\u0004\bR\u0010,R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010S\u001a\u0004\bT\u0010.R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010U\u001a\u0004\b\u0010\u00100R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010H\u001a\u0004\bV\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010H\u001a\u0004\bW\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010X\u001a\u0004\bY\u00104R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010Z\u001a\u0004\b[\u00106R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\\\u001a\u0004\b]\u00108R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010^\u001a\u0004\b_\u0010:R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010`\u001a\u0004\ba\u0010<R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010b\u001a\u0004\bc\u0010>¨\u0006e"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "", "", "gaiaId", "category", "type", "imageUrl", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "regionNames", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;", "essId", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "coordinates", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;", "hierarchyInfo", "", "isMinorAirport", "hotelId", "cityId", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterRefinement;", "filterRefinements", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;", "listingProps", "Lqp2/f;", "googlePrediction", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "filterValue", "Ls00/b0$c;", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/util/List;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;Lqp2/f;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;Ls00/b0$c;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "component6", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;", "component7", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "component8", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;", "component9", "()Ljava/lang/Boolean;", "component10", "component11", "component12", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "component13", "()Ljava/util/List;", "component14", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;", "component15", "()Lqp2/f;", "component16", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "component17", "()Ls00/b0$c;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;Ljava/util/List;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;Lqp2/f;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;Ls00/b0$c;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGaiaId", "getCategory", "getType", "getImageUrl", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "getRegionNames", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;", "getEssId", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "getCoordinates", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;", "getHierarchyInfo", "Ljava/lang/Boolean;", "getHotelId", "getCityId", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "getSearchDetail", "Ljava/util/List;", "getFilterRefinements", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;", "getListingProps", "Lqp2/f;", "getGooglePrediction", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "getFilterValue", "Ls00/b0$c;", "getLink", "Builder", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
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
    private final SearchLocationItemWithLinkFragment.Link link;

    @InterfaceC55851c("listingProps")
    private final ListingProps listingProps;

    @InterfaceC55851c("regionNames")
    private final RegionNames regionNames;

    @InterfaceC55851c("searchDetail")
    private final SearchDetail searchDetail;

    @InterfaceC55851c("type")
    @NotNull
    private final String type;

    /* compiled from: TypeAheadResponse.kt */
    @Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b#\u0010\u0007J\u0017\u0010%\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010\u0007J\u0017\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u001d\u0010-\u001a\u00020\u00002\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010BR\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010BR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010BR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010DR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010ER\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010FR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010GR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010BR\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010BR\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010HR\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010IR\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010JR\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010KR\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010LR\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010M¨\u0006N"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "", "<init>", "()V", "", "gaiaId", "setGaiaId", "(Ljava/lang/String;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "category", "setCategory", "type", "setType", "imageUrl", "setImageUrl", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "regionNames", "setRegionNames", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;", "essId", "setEssId", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "coordinates", "setCoordinates", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;", "hierarchyInfo", "setHierarchyInfo", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "", "isMinorAirport", "setIsMinorAirport", "(Ljava/lang/Boolean;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "hotelId", "setHotelId", "cityId", "setCityId", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", "setSearchDetail", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterRefinement;", "filterRefinements", "setFilterRefinements", "(Ljava/util/List;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;", "listingProps", "setListingProps", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lqp2/f;", "googlePrediction", "setGooglePrediction", "(Lqp2/f;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "filterValue", "setFilterValue", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Ls00/b0$c;", "link", "setLink", "(Ls00/b0$c;)Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4$Builder;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "build", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ljava/lang/String;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/RegionNames;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/EssId;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/HierarchyInfo;", "Ljava/lang/Boolean;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "Ljava/util/List;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/ListingProps;", "Lqp2/f;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterValue;", "Ls00/b0$c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Builder {
        public static final int $stable = 8;
        private String category;
        private String cityId;
        private Coordinates coordinates;
        private EssId essId;
        private List<FilterRefinement> filterRefinements;
        private FilterValue filterValue;
        private String gaiaId;
        private GooglePrediction googlePrediction;
        private HierarchyInfo hierarchyInfo;
        private String hotelId;
        private String imageUrl;
        private Boolean isMinorAirport;
        private SearchLocationItemWithLinkFragment.Link link;
        private ListingProps listingProps;
        private RegionNames regionNames;
        private SearchDetail searchDetail;

        @NotNull
        private String type = "";

        @NotNull
        public final SuggestionV4 build() {
            return new SuggestionV4(this.gaiaId, this.category, this.type, this.imageUrl, this.regionNames, this.essId, this.coordinates, this.hierarchyInfo, this.isMinorAirport, this.hotelId, this.cityId, this.searchDetail, this.filterRefinements, this.listingProps, this.googlePrediction, this.filterValue, this.link);
        }

        @NotNull
        public final Builder setCategory(String category) {
            this.category = category;
            return this;
        }

        @NotNull
        public final Builder setCityId(String cityId) {
            this.cityId = cityId;
            return this;
        }

        @NotNull
        public final Builder setCoordinates(Coordinates coordinates) {
            this.coordinates = coordinates;
            return this;
        }

        @NotNull
        public final Builder setEssId(EssId essId) {
            this.essId = essId;
            return this;
        }

        @NotNull
        public final Builder setFilterRefinements(List<FilterRefinement> filterRefinements) {
            this.filterRefinements = filterRefinements;
            return this;
        }

        @NotNull
        public final Builder setFilterValue(FilterValue filterValue) {
            this.filterValue = filterValue;
            return this;
        }

        @NotNull
        public final Builder setGaiaId(String gaiaId) {
            this.gaiaId = gaiaId;
            return this;
        }

        @NotNull
        public final Builder setGooglePrediction(GooglePrediction googlePrediction) {
            this.googlePrediction = googlePrediction;
            return this;
        }

        @NotNull
        public final Builder setHierarchyInfo(HierarchyInfo hierarchyInfo) {
            this.hierarchyInfo = hierarchyInfo;
            return this;
        }

        @NotNull
        public final Builder setHotelId(String hotelId) {
            this.hotelId = hotelId;
            return this;
        }

        @NotNull
        public final Builder setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        @NotNull
        public final Builder setIsMinorAirport(Boolean isMinorAirport) {
            this.isMinorAirport = isMinorAirport;
            return this;
        }

        @NotNull
        public final Builder setLink(SearchLocationItemWithLinkFragment.Link link) {
            this.link = link;
            return this;
        }

        @NotNull
        public final Builder setListingProps(ListingProps listingProps) {
            this.listingProps = listingProps;
            return this;
        }

        @NotNull
        public final Builder setRegionNames(RegionNames regionNames) {
            this.regionNames = regionNames;
            return this;
        }

        @NotNull
        public final Builder setSearchDetail(SearchDetail searchDetail) {
            this.searchDetail = searchDetail;
            return this;
        }

        @NotNull
        public final Builder setType(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            return this;
        }
    }

    public SuggestionV4(String str, String str2, @NotNull String type, String str3, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str4, String str5, SearchDetail searchDetail, List<FilterRefinement> list, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue, SearchLocationItemWithLinkFragment.Link cVar) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.gaiaId = str;
        this.category = str2;
        this.type = type;
        this.imageUrl = str3;
        this.regionNames = regionNames;
        this.essId = essId;
        this.coordinates = coordinates;
        this.hierarchyInfo = hierarchyInfo;
        this.isMinorAirport = bool;
        this.hotelId = str4;
        this.cityId = str5;
        this.searchDetail = searchDetail;
        this.filterRefinements = list;
        this.listingProps = listingProps;
        this.googlePrediction = googlePrediction;
        this.filterValue = filterValue;
        this.link = cVar;
    }

    public static /* synthetic */ SuggestionV4 copy$default(SuggestionV4 suggestionV4, String str, String str2, String str3, String str4, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str5, String str6, SearchDetail searchDetail, List list, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue, SearchLocationItemWithLinkFragment.Link cVar, int i14, Object obj) {
        SearchLocationItemWithLinkFragment.Link cVar2;
        FilterValue filterValue2;
        String str7;
        SuggestionV4 suggestionV42;
        GooglePrediction googlePrediction2;
        String str8;
        String str9;
        String str10;
        RegionNames regionNames2;
        EssId essId2;
        Coordinates coordinates2;
        HierarchyInfo hierarchyInfo2;
        Boolean bool2;
        String str11;
        String str12;
        SearchDetail searchDetail2;
        List list2;
        ListingProps listingProps2;
        String str13 = (i14 & 1) != 0 ? suggestionV4.gaiaId : str;
        String str14 = (i14 & 2) != 0 ? suggestionV4.category : str2;
        String str15 = (i14 & 4) != 0 ? suggestionV4.type : str3;
        String str16 = (i14 & 8) != 0 ? suggestionV4.imageUrl : str4;
        RegionNames regionNames3 = (i14 & 16) != 0 ? suggestionV4.regionNames : regionNames;
        EssId essId3 = (i14 & 32) != 0 ? suggestionV4.essId : essId;
        Coordinates coordinates3 = (i14 & 64) != 0 ? suggestionV4.coordinates : coordinates;
        HierarchyInfo hierarchyInfo3 = (i14 & 128) != 0 ? suggestionV4.hierarchyInfo : hierarchyInfo;
        Boolean bool3 = (i14 & 256) != 0 ? suggestionV4.isMinorAirport : bool;
        String str17 = (i14 & 512) != 0 ? suggestionV4.hotelId : str5;
        String str18 = (i14 & 1024) != 0 ? suggestionV4.cityId : str6;
        SearchDetail searchDetail3 = (i14 & 2048) != 0 ? suggestionV4.searchDetail : searchDetail;
        List list3 = (i14 & 4096) != 0 ? suggestionV4.filterRefinements : list;
        ListingProps listingProps3 = (i14 & Segment.SIZE) != 0 ? suggestionV4.listingProps : listingProps;
        String str19 = str13;
        GooglePrediction googlePrediction3 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? suggestionV4.googlePrediction : googlePrediction;
        FilterValue filterValue3 = (i14 & 32768) != 0 ? suggestionV4.filterValue : filterValue;
        if ((i14 & 65536) != 0) {
            filterValue2 = filterValue3;
            cVar2 = suggestionV4.link;
            googlePrediction2 = googlePrediction3;
            str8 = str14;
            str9 = str15;
            str10 = str16;
            regionNames2 = regionNames3;
            essId2 = essId3;
            coordinates2 = coordinates3;
            hierarchyInfo2 = hierarchyInfo3;
            bool2 = bool3;
            str11 = str17;
            str12 = str18;
            searchDetail2 = searchDetail3;
            list2 = list3;
            listingProps2 = listingProps3;
            str7 = str19;
            suggestionV42 = suggestionV4;
        } else {
            cVar2 = cVar;
            filterValue2 = filterValue3;
            str7 = str19;
            suggestionV42 = suggestionV4;
            googlePrediction2 = googlePrediction3;
            str8 = str14;
            str9 = str15;
            str10 = str16;
            regionNames2 = regionNames3;
            essId2 = essId3;
            coordinates2 = coordinates3;
            hierarchyInfo2 = hierarchyInfo3;
            bool2 = bool3;
            str11 = str17;
            str12 = str18;
            searchDetail2 = searchDetail3;
            list2 = list3;
            listingProps2 = listingProps3;
        }
        return suggestionV42.copy(str7, str8, str9, str10, regionNames2, essId2, coordinates2, hierarchyInfo2, bool2, str11, str12, searchDetail2, list2, listingProps2, googlePrediction2, filterValue2, cVar2);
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

    /* renamed from: component17, reason: from getter */
    public final SearchLocationItemWithLinkFragment.Link getLink() {
        return this.link;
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
    public final SuggestionV4 copy(String gaiaId, String category, @NotNull String type, String imageUrl, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean isMinorAirport, String hotelId, String cityId, SearchDetail searchDetail, List<FilterRefinement> filterRefinements, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue, SearchLocationItemWithLinkFragment.Link link) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new SuggestionV4(gaiaId, category, type, imageUrl, regionNames, essId, coordinates, hierarchyInfo, isMinorAirport, hotelId, cityId, searchDetail, filterRefinements, listingProps, googlePrediction, filterValue, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestionV4)) {
            return false;
        }
        SuggestionV4 suggestionV4 = (SuggestionV4) other;
        return Intrinsics.m123810e(this.gaiaId, suggestionV4.gaiaId) && Intrinsics.m123810e(this.category, suggestionV4.category) && Intrinsics.m123810e(this.type, suggestionV4.type) && Intrinsics.m123810e(this.imageUrl, suggestionV4.imageUrl) && Intrinsics.m123810e(this.regionNames, suggestionV4.regionNames) && Intrinsics.m123810e(this.essId, suggestionV4.essId) && Intrinsics.m123810e(this.coordinates, suggestionV4.coordinates) && Intrinsics.m123810e(this.hierarchyInfo, suggestionV4.hierarchyInfo) && Intrinsics.m123810e(this.isMinorAirport, suggestionV4.isMinorAirport) && Intrinsics.m123810e(this.hotelId, suggestionV4.hotelId) && Intrinsics.m123810e(this.cityId, suggestionV4.cityId) && Intrinsics.m123810e(this.searchDetail, suggestionV4.searchDetail) && Intrinsics.m123810e(this.filterRefinements, suggestionV4.filterRefinements) && Intrinsics.m123810e(this.listingProps, suggestionV4.listingProps) && Intrinsics.m123810e(this.googlePrediction, suggestionV4.googlePrediction) && Intrinsics.m123810e(this.filterValue, suggestionV4.filterValue) && Intrinsics.m123810e(this.link, suggestionV4.link);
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

    public final SearchLocationItemWithLinkFragment.Link getLink() {
        return this.link;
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

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.gaiaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str3 = this.imageUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        RegionNames regionNames = this.regionNames;
        int iHashCode4 = (iHashCode3 + (regionNames == null ? 0 : regionNames.hashCode())) * 31;
        EssId essId = this.essId;
        int iHashCode5 = (iHashCode4 + (essId == null ? 0 : essId.hashCode())) * 31;
        Coordinates coordinates = this.coordinates;
        int iHashCode6 = (iHashCode5 + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        HierarchyInfo hierarchyInfo = this.hierarchyInfo;
        int iHashCode7 = (iHashCode6 + (hierarchyInfo == null ? 0 : hierarchyInfo.hashCode())) * 31;
        Boolean bool = this.isMinorAirport;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.hotelId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cityId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        SearchDetail searchDetail = this.searchDetail;
        int iHashCode11 = (iHashCode10 + (searchDetail == null ? 0 : searchDetail.hashCode())) * 31;
        List<FilterRefinement> list = this.filterRefinements;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        ListingProps listingProps = this.listingProps;
        int iHashCode13 = (iHashCode12 + (listingProps == null ? 0 : listingProps.hashCode())) * 31;
        GooglePrediction googlePrediction = this.googlePrediction;
        int iHashCode14 = (iHashCode13 + (googlePrediction == null ? 0 : googlePrediction.hashCode())) * 31;
        FilterValue filterValue = this.filterValue;
        int iHashCode15 = (iHashCode14 + (filterValue == null ? 0 : filterValue.hashCode())) * 31;
        SearchLocationItemWithLinkFragment.Link cVar = this.link;
        return iHashCode15 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final Boolean isMinorAirport() {
        return this.isMinorAirport;
    }

    @NotNull
    public String toString() {
        return "SuggestionV4(gaiaId=" + this.gaiaId + ", category=" + this.category + ", type=" + this.type + ", imageUrl=" + this.imageUrl + ", regionNames=" + this.regionNames + ", essId=" + this.essId + ", coordinates=" + this.coordinates + ", hierarchyInfo=" + this.hierarchyInfo + ", isMinorAirport=" + this.isMinorAirport + ", hotelId=" + this.hotelId + ", cityId=" + this.cityId + ", searchDetail=" + this.searchDetail + ", filterRefinements=" + this.filterRefinements + ", listingProps=" + this.listingProps + ", googlePrediction=" + this.googlePrediction + ", filterValue=" + this.filterValue + ", link=" + this.link + ")";
    }

    public /* synthetic */ SuggestionV4(String str, String str2, String str3, String str4, RegionNames regionNames, EssId essId, Coordinates coordinates, HierarchyInfo hierarchyInfo, Boolean bool, String str5, String str6, SearchDetail searchDetail, List list, ListingProps listingProps, GooglePrediction googlePrediction, FilterValue filterValue, SearchLocationItemWithLinkFragment.Link cVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? null : str4, regionNames, essId, coordinates, hierarchyInfo, bool, str5, str6, searchDetail, list, (i14 & Segment.SIZE) != 0 ? null : listingProps, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : googlePrediction, (32768 & i14) != 0 ? null : filterValue, (i14 & 65536) != 0 ? null : cVar);
    }
}
