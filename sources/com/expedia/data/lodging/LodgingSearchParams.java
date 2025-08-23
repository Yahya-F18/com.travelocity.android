package com.expedia.data.lodging;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.maps.api.Bounds;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.data.hotels.SearchOfferData;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LodgingSearchParams.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003qrsB»\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010R\u001a\u00020\nHÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\t\u0010T\u001a\u00020\rHÆ\u0003J\t\u0010U\u001a\u00020\u000fHÆ\u0003J\u0015\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011HÆ\u0003J\u001b\u0010W\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0011HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010#HÆ\u0003J½\u0002\u0010e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00112\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#HÆ\u0001J\u0006\u0010f\u001a\u00020\nJ\u0013\u0010g\u001a\u00020\r2\b\u0010h\u001a\u0004\u0018\u00010iHÖ\u0003J\t\u0010j\u001a\u00020\nHÖ\u0001J\t\u0010k\u001a\u00020\u0004HÖ\u0001J\u0016\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020\nR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R#\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00107\"\u0004\b9\u0010:R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00107R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u00107R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u00107R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u00107R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u00107R\u0013\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u00107R\u0013\u0010!\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u00107R\u0013\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\bL\u0010M¨\u0006t"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingSearchParams;", "Lcom/expedia/data/UniversalSearchParams;", "destination", "", "", "destinationDisplayNames", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "adults", "", "children", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "filterParams", "Lcom/expedia/data/UniversalFilterParams;", "adultRoomsMap", "", "childrenRoomsMap", "regionId", "selectedHotelId", "coordinates", "Lcom/expedia/data/lodging/LodgingSearchParams$LatLng;", "bounds", "Lcom/expedia/android/maps/api/Bounds;", "searchId", "privacyTrackingState", "searchOfferData", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", Constants.HERO_IMAGE_ID, "metaDistributionPartnersDetails", "tripAdvisorMarketingDetails", "searchEngineMarketingCodeId", "searchEngineMarketingDetail", "lodgingFlexibleSearchData", "Lcom/expedia/data/lodging/LodgingSearchParams$LodgingFlexibleSearchData;", "<init>", "(Ljava/util/List;Ljava/util/List;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;ZLcom/expedia/data/UniversalFilterParams;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/data/lodging/LodgingSearchParams$LatLng;Lcom/expedia/android/maps/api/Bounds;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/SearchOfferData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/data/lodging/LodgingSearchParams$LodgingFlexibleSearchData;)V", "getDestination", "()Ljava/util/List;", "getDestinationDisplayNames", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "getAdults", "()I", "getChildren", "getShopWithPoints", "()Z", "getFilterParams", "()Lcom/expedia/data/UniversalFilterParams;", "getAdultRoomsMap", "()Ljava/util/Map;", "getChildrenRoomsMap", "getRegionId", "()Ljava/lang/String;", "getSelectedHotelId", "setSelectedHotelId", "(Ljava/lang/String;)V", "getCoordinates", "()Lcom/expedia/data/lodging/LodgingSearchParams$LatLng;", "getBounds", "()Lcom/expedia/android/maps/api/Bounds;", "setBounds", "(Lcom/expedia/android/maps/api/Bounds;)V", "getSearchId", "getPrivacyTrackingState", "getSearchOfferData", "()Lcom/expedia/bookings/data/hotels/SearchOfferData;", "setSearchOfferData", "(Lcom/expedia/bookings/data/hotels/SearchOfferData;)V", "getHeroImageId", "getMetaDistributionPartnersDetails", "getTripAdvisorMarketingDetails", "getSearchEngineMarketingCodeId", "getSearchEngineMarketingDetail", "getLodgingFlexibleSearchData", "()Lcom/expedia/data/lodging/LodgingSearchParams$LodgingFlexibleSearchData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Builder", "LatLng", "LodgingFlexibleSearchData", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LodgingSearchParams extends UniversalSearchParams {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<LodgingSearchParams> CREATOR = new Creator();

    @NotNull
    private final Map<Integer, Integer> adultRoomsMap;
    private final int adults;
    private Bounds bounds;

    @NotNull
    private final List<Integer> children;

    @NotNull
    private final Map<Integer, List<Integer>> childrenRoomsMap;
    private final LatLng coordinates;

    @NotNull
    private final List<String> destination;

    @NotNull
    private final List<String> destinationDisplayNames;
    private final LocalDate endDate;

    @NotNull
    private final UniversalFilterParams filterParams;
    private final String heroImageId;
    private final LodgingFlexibleSearchData lodgingFlexibleSearchData;
    private final String metaDistributionPartnersDetails;
    private final String privacyTrackingState;
    private final String regionId;
    private final String searchEngineMarketingCodeId;
    private final String searchEngineMarketingDetail;
    private final String searchId;
    private SearchOfferData searchOfferData;
    private String selectedHotelId;
    private final boolean shopWithPoints;
    private final LocalDate startDate;
    private final String tripAdvisorMarketingDetails;

    /* compiled from: LodgingSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010&\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fJ \u0010\u0010\u001a\u00020\u00002\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b0\u000fJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\tJ\u0010\u0010(\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0010\u0010)\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010+\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\bJ\u0014\u0010\u0007\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0014\u0010\n\u001a\u00020\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\tJ\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\tJ\u0010\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\tJ\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\tJ\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\tJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%J\b\u0010-\u001a\u00020.H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\b0\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingSearchParams$Builder;", "Lcom/expedia/data/UniversalSearchParams$Builder;", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "destination", "", "", "destinationDisplayNames", "adults", "", "children", "adultRoomsMap", "", "childrenRoomsMap", "regionId", "selectedHotelId", "coordinates", "Lcom/expedia/data/lodging/LodgingSearchParams$LatLng;", "bounds", "Lcom/expedia/android/maps/api/Bounds;", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "searchId", "universalFilterParams", "Lcom/expedia/data/UniversalFilterParams;", "privacyTrackingState", "searchOfferData", "Lcom/expedia/bookings/data/hotels/SearchOfferData;", Constants.HERO_IMAGE_ID, "metaDistributionPartnersDetails", "tripAdvisorMarketingDetails", "searchEngineMarketingCodeId", "searchEngineMarketingDetail", "lodgingFlexibleSearchData", "Lcom/expedia/data/lodging/LodgingSearchParams$LodgingFlexibleSearchData;", "adultsRoomMap", "hotelId", "start", "end", "adultCount", "childCount", "displayNames", "build", "Lcom/expedia/data/lodging/LodgingSearchParams;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder extends UniversalSearchParams.Builder {
        public static final int $stable = 8;

        @NotNull
        private Map<Integer, Integer> adultRoomsMap;
        private int adults;
        private Bounds bounds;

        @NotNull
        private List<Integer> children;

        @NotNull
        private Map<Integer, ? extends List<Integer>> childrenRoomsMap;
        private LatLng coordinates;

        @NotNull
        private List<String> destination;

        @NotNull
        private List<String> destinationDisplayNames;
        private String heroImageId;
        private LodgingFlexibleSearchData lodgingFlexibleSearchData;
        private String metaDistributionPartnersDetails;
        private String privacyTrackingState;
        private String regionId;
        private String searchEngineMarketingCodeId;
        private String searchEngineMarketingDetail;
        private String searchId;
        private SearchOfferData searchOfferData;
        private String selectedHotelId;
        private boolean shopWithPoints;
        private String tripAdvisorMarketingDetails;

        @NotNull
        private UniversalFilterParams universalFilterParams;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        public final Builder adultCount(int adults) {
            this.adults = adults;
            return this;
        }

        @NotNull
        public final Builder adultsRoomMap(@NotNull Map<Integer, Integer> adultRoomsMap) {
            Intrinsics.checkNotNullParameter(adultRoomsMap, "adultRoomsMap");
            this.adultRoomsMap = adultRoomsMap;
            return this;
        }

        @NotNull
        public final Builder bounds(Bounds bounds) {
            this.bounds = bounds;
            return this;
        }

        @NotNull
        public final Builder childCount(@NotNull List<Integer> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.children = children;
            return this;
        }

        @NotNull
        public final Builder childrenRoomsMap(@NotNull Map<Integer, ? extends List<Integer>> childrenRoomsMap) {
            Intrinsics.checkNotNullParameter(childrenRoomsMap, "childrenRoomsMap");
            this.childrenRoomsMap = childrenRoomsMap;
            return this;
        }

        @NotNull
        public final Builder coordinates(@NotNull LatLng coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.coordinates = coordinates;
            return this;
        }

        @NotNull
        public final Builder destination(@NotNull List<String> destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
            return this;
        }

        @NotNull
        public final Builder destinationDisplayNames(@NotNull List<String> displayNames) {
            Intrinsics.checkNotNullParameter(displayNames, "displayNames");
            this.destinationDisplayNames = displayNames;
            return this;
        }

        @NotNull
        public final Builder end(LocalDate endDate) {
            setEndDate(endDate);
            return this;
        }

        @NotNull
        public final Builder heroImageId(String heroImageId) {
            this.heroImageId = heroImageId;
            return this;
        }

        @NotNull
        public final Builder lodgingFlexibleSearchData(@NotNull LodgingFlexibleSearchData lodgingFlexibleSearchData) {
            Intrinsics.checkNotNullParameter(lodgingFlexibleSearchData, "lodgingFlexibleSearchData");
            this.lodgingFlexibleSearchData = lodgingFlexibleSearchData;
            return this;
        }

        @NotNull
        public final Builder metaDistributionPartnersDetails(String metaDistributionPartnersDetails) {
            this.metaDistributionPartnersDetails = metaDistributionPartnersDetails;
            return this;
        }

        @NotNull
        public final Builder privacyTrackingState(String privacyTrackingState) {
            this.privacyTrackingState = privacyTrackingState;
            return this;
        }

        @NotNull
        public final Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        @NotNull
        public final Builder searchEngineMarketingCodeId(String searchEngineMarketingCodeId) {
            this.searchEngineMarketingCodeId = searchEngineMarketingCodeId;
            return this;
        }

        @NotNull
        public final Builder searchEngineMarketingDetail(String searchEngineMarketingDetail) {
            this.searchEngineMarketingDetail = searchEngineMarketingDetail;
            return this;
        }

        @NotNull
        public final Builder searchId(String searchId) {
            this.searchId = searchId;
            return this;
        }

        @NotNull
        public final Builder searchOfferData(SearchOfferData searchOfferData) {
            this.searchOfferData = searchOfferData;
            return this;
        }

        @NotNull
        public final Builder selectedHotelId(@NotNull String hotelId) {
            Intrinsics.checkNotNullParameter(hotelId, "hotelId");
            this.selectedHotelId = hotelId;
            return this;
        }

        @NotNull
        public final Builder shopWithPoints(boolean shopWithPoints) {
            this.shopWithPoints = shopWithPoints;
            return this;
        }

        @NotNull
        public final Builder start(LocalDate startDate) {
            setStartDate(startDate);
            return this;
        }

        @NotNull
        public final Builder tripAdvisorMarketingDetails(String tripAdvisorMarketingDetails) {
            this.tripAdvisorMarketingDetails = tripAdvisorMarketingDetails;
            return this;
        }

        @NotNull
        public final Builder universalFilterParams(UniversalFilterParams universalFilterParams) {
            if (universalFilterParams == null) {
                universalFilterParams = new UniversalFilterParams(null, null, null, null, 15, null);
            }
            this.universalFilterParams = universalFilterParams;
            return this;
        }

        public /* synthetic */ Builder(LocalDate localDate, LocalDate localDate2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : localDate, (i14 & 2) != 0 ? null : localDate2);
        }

        @Override // com.expedia.data.UniversalSearchParams.Builder
        @NotNull
        public LodgingSearchParams build() {
            List<String> list = this.destination;
            List<String> list2 = this.destinationDisplayNames;
            LocalDate startDate = getStartDate();
            LocalDate endDate = getEndDate();
            Map<Integer, Integer> map = this.adultRoomsMap;
            Map<Integer, ? extends List<Integer>> map2 = this.childrenRoomsMap;
            String str = this.regionId;
            String str2 = this.selectedHotelId;
            LatLng latLng = this.coordinates;
            Bounds bounds = this.bounds;
            boolean z14 = this.shopWithPoints;
            return new LodgingSearchParams(list, list2, startDate, endDate, this.adults, this.children, z14, this.universalFilterParams, map, map2, str, str2, latLng, bounds, this.searchId, this.privacyTrackingState, this.searchOfferData, this.heroImageId, this.metaDistributionPartnersDetails, this.tripAdvisorMarketingDetails, this.searchEngineMarketingCodeId, this.searchEngineMarketingDetail, this.lodgingFlexibleSearchData);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder(LocalDate localDate, LocalDate localDate2) {
            super(localDate, localDate2);
            this.destination = C41063f.m123527n();
            this.destinationDisplayNames = C41063f.m123527n();
            this.adults = 2;
            this.children = C41063f.m123527n();
            this.adultRoomsMap = C41077t.m123590j();
            this.childrenRoomsMap = C41077t.m123590j();
            this.universalFilterParams = new UniversalFilterParams(null, null, null, null, 15, null);
            this.searchOfferData = new SearchOfferData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: LodgingSearchParams.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<LodgingSearchParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LodgingSearchParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            LocalDate localDate2 = (LocalDate) parcel.readSerializable();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            boolean z14 = parcel.readInt() != 0;
            UniversalFilterParams universalFilterParamsCreateFromParcel = UniversalFilterParams.CREATOR.createFromParcel(parcel);
            int i17 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i17);
            for (int i18 = 0; i18 != i17; i18++) {
                linkedHashMap.put(Integer.valueOf(parcel.readInt()), Integer.valueOf(parcel.readInt()));
            }
            int i19 = parcel.readInt();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(i19);
            int i24 = 0;
            while (i24 != i19) {
                Integer numValueOf = Integer.valueOf(parcel.readInt());
                int i25 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i25);
                int i26 = i19;
                for (int i27 = 0; i27 != i25; i27++) {
                    arrayList2.add(Integer.valueOf(parcel.readInt()));
                }
                linkedHashMap2.put(numValueOf, arrayList2);
                i24++;
                i19 = i26;
            }
            return new LodgingSearchParams(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, localDate, localDate2, i14, arrayList, z14, universalFilterParamsCreateFromParcel, linkedHashMap, linkedHashMap2, parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : LatLng.CREATOR.createFromParcel(parcel), (Bounds) parcel.readParcelable(LodgingSearchParams.class.getClassLoader()), parcel.readString(), parcel.readString(), (SearchOfferData) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? LodgingFlexibleSearchData.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LodgingSearchParams[] newArray(int i14) {
            return new LodgingSearchParams[i14];
        }
    }

    /* compiled from: LodgingSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingSearchParams$LatLng;", "Landroid/os/Parcelable;", "lat", "", "long", "<init>", "(DD)V", "getLat", "()D", "getLong", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LatLng implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<LatLng> CREATOR = new Creator();
        private final double lat;
        private final double long;

        /* compiled from: LodgingSearchParams.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Creator implements Parcelable.Creator<LatLng> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LatLng createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new LatLng(parcel.readDouble(), parcel.readDouble());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LatLng[] newArray(int i14) {
                return new LatLng[i14];
            }
        }

        public LatLng(double d14, double d15) {
            this.lat = d14;
            this.long = d15;
        }

        public static /* synthetic */ LatLng copy$default(LatLng latLng, double d14, double d15, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                d14 = latLng.lat;
            }
            if ((i14 & 2) != 0) {
                d15 = latLng.long;
            }
            return latLng.copy(d14, d15);
        }

        /* renamed from: component1, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* renamed from: component2, reason: from getter */
        public final double getLong() {
            return this.long;
        }

        @NotNull
        public final LatLng copy(double lat, double d14) {
            return new LatLng(lat, d14);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LatLng)) {
                return false;
            }
            LatLng latLng = (LatLng) other;
            return Double.compare(this.lat, latLng.lat) == 0 && Double.compare(this.long, latLng.long) == 0;
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLong() {
            return this.long;
        }

        public int hashCode() {
            return (Double.hashCode(this.lat) * 31) + Double.hashCode(this.long);
        }

        @NotNull
        public String toString() {
            return "LatLng(lat=" + this.lat + ", long=" + this.long + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeDouble(this.lat);
            dest.writeDouble(this.long);
        }
    }

    /* compiled from: LodgingSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J6\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, m122960d2 = {"Lcom/expedia/data/lodging/LodgingSearchParams$LodgingFlexibleSearchData;", "Landroid/os/Parcelable;", "selectedFlexibleValue", "", "mustIncludeWeekend", "", "searchRanges", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getSelectedFlexibleValue", "()Ljava/lang/String;", "getMustIncludeWeekend", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSearchRanges", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/expedia/data/lodging/LodgingSearchParams$LodgingFlexibleSearchData;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LodgingFlexibleSearchData implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<LodgingFlexibleSearchData> CREATOR = new Creator();
        private final Boolean mustIncludeWeekend;

        @NotNull
        private final List<String> searchRanges;
        private final String selectedFlexibleValue;

        /* compiled from: LodgingSearchParams.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Creator implements Parcelable.Creator<LodgingFlexibleSearchData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LodgingFlexibleSearchData createFromParcel(Parcel parcel) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new LodgingFlexibleSearchData(string, boolValueOf, parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LodgingFlexibleSearchData[] newArray(int i14) {
                return new LodgingFlexibleSearchData[i14];
            }
        }

        public LodgingFlexibleSearchData(String str, Boolean bool, @NotNull List<String> searchRanges) {
            Intrinsics.checkNotNullParameter(searchRanges, "searchRanges");
            this.selectedFlexibleValue = str;
            this.mustIncludeWeekend = bool;
            this.searchRanges = searchRanges;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LodgingFlexibleSearchData copy$default(LodgingFlexibleSearchData lodgingFlexibleSearchData, String str, Boolean bool, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = lodgingFlexibleSearchData.selectedFlexibleValue;
            }
            if ((i14 & 2) != 0) {
                bool = lodgingFlexibleSearchData.mustIncludeWeekend;
            }
            if ((i14 & 4) != 0) {
                list = lodgingFlexibleSearchData.searchRanges;
            }
            return lodgingFlexibleSearchData.copy(str, bool, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getSelectedFlexibleValue() {
            return this.selectedFlexibleValue;
        }

        /* renamed from: component2, reason: from getter */
        public final Boolean getMustIncludeWeekend() {
            return this.mustIncludeWeekend;
        }

        @NotNull
        public final List<String> component3() {
            return this.searchRanges;
        }

        @NotNull
        public final LodgingFlexibleSearchData copy(String selectedFlexibleValue, Boolean mustIncludeWeekend, @NotNull List<String> searchRanges) {
            Intrinsics.checkNotNullParameter(searchRanges, "searchRanges");
            return new LodgingFlexibleSearchData(selectedFlexibleValue, mustIncludeWeekend, searchRanges);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LodgingFlexibleSearchData)) {
                return false;
            }
            LodgingFlexibleSearchData lodgingFlexibleSearchData = (LodgingFlexibleSearchData) other;
            return Intrinsics.m123810e(this.selectedFlexibleValue, lodgingFlexibleSearchData.selectedFlexibleValue) && Intrinsics.m123810e(this.mustIncludeWeekend, lodgingFlexibleSearchData.mustIncludeWeekend) && Intrinsics.m123810e(this.searchRanges, lodgingFlexibleSearchData.searchRanges);
        }

        public final Boolean getMustIncludeWeekend() {
            return this.mustIncludeWeekend;
        }

        @NotNull
        public final List<String> getSearchRanges() {
            return this.searchRanges;
        }

        public final String getSelectedFlexibleValue() {
            return this.selectedFlexibleValue;
        }

        public int hashCode() {
            String str = this.selectedFlexibleValue;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Boolean bool = this.mustIncludeWeekend;
            return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.searchRanges.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingFlexibleSearchData(selectedFlexibleValue=" + this.selectedFlexibleValue + ", mustIncludeWeekend=" + this.mustIncludeWeekend + ", searchRanges=" + this.searchRanges + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            int iBooleanValue;
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.selectedFlexibleValue);
            Boolean bool = this.mustIncludeWeekend;
            if (bool == null) {
                iBooleanValue = 0;
            } else {
                dest.writeInt(1);
                iBooleanValue = bool.booleanValue();
            }
            dest.writeInt(iBooleanValue);
            dest.writeStringList(this.searchRanges);
        }
    }

    public LodgingSearchParams() {
        this(null, null, null, null, 0, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
    }

    public static /* synthetic */ LodgingSearchParams copy$default(LodgingSearchParams lodgingSearchParams, List list, List list2, LocalDate localDate, LocalDate localDate2, int i14, List list3, boolean z14, UniversalFilterParams universalFilterParams, Map map, Map map2, String str, String str2, LatLng latLng, Bounds bounds, String str3, String str4, SearchOfferData searchOfferData, String str5, String str6, String str7, String str8, String str9, LodgingFlexibleSearchData lodgingFlexibleSearchData, int i15, Object obj) {
        LodgingFlexibleSearchData lodgingFlexibleSearchData2;
        String str10;
        List list4 = (i15 & 1) != 0 ? lodgingSearchParams.destination : list;
        List list5 = (i15 & 2) != 0 ? lodgingSearchParams.destinationDisplayNames : list2;
        LocalDate localDate3 = (i15 & 4) != 0 ? lodgingSearchParams.startDate : localDate;
        LocalDate localDate4 = (i15 & 8) != 0 ? lodgingSearchParams.endDate : localDate2;
        int i16 = (i15 & 16) != 0 ? lodgingSearchParams.adults : i14;
        List list6 = (i15 & 32) != 0 ? lodgingSearchParams.children : list3;
        boolean z15 = (i15 & 64) != 0 ? lodgingSearchParams.shopWithPoints : z14;
        UniversalFilterParams universalFilterParams2 = (i15 & 128) != 0 ? lodgingSearchParams.filterParams : universalFilterParams;
        Map map3 = (i15 & 256) != 0 ? lodgingSearchParams.adultRoomsMap : map;
        Map map4 = (i15 & 512) != 0 ? lodgingSearchParams.childrenRoomsMap : map2;
        String str11 = (i15 & 1024) != 0 ? lodgingSearchParams.regionId : str;
        String str12 = (i15 & 2048) != 0 ? lodgingSearchParams.selectedHotelId : str2;
        LatLng latLng2 = (i15 & 4096) != 0 ? lodgingSearchParams.coordinates : latLng;
        Bounds bounds2 = (i15 & Segment.SIZE) != 0 ? lodgingSearchParams.bounds : bounds;
        List list7 = list4;
        String str13 = (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingSearchParams.searchId : str3;
        String str14 = (i15 & 32768) != 0 ? lodgingSearchParams.privacyTrackingState : str4;
        SearchOfferData searchOfferData2 = (i15 & 65536) != 0 ? lodgingSearchParams.searchOfferData : searchOfferData;
        String str15 = (i15 & 131072) != 0 ? lodgingSearchParams.heroImageId : str5;
        String str16 = (i15 & 262144) != 0 ? lodgingSearchParams.metaDistributionPartnersDetails : str6;
        String str17 = (i15 & 524288) != 0 ? lodgingSearchParams.tripAdvisorMarketingDetails : str7;
        String str18 = (i15 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? lodgingSearchParams.searchEngineMarketingCodeId : str8;
        String str19 = (i15 & 2097152) != 0 ? lodgingSearchParams.searchEngineMarketingDetail : str9;
        if ((i15 & 4194304) != 0) {
            str10 = str19;
            lodgingFlexibleSearchData2 = lodgingSearchParams.lodgingFlexibleSearchData;
        } else {
            lodgingFlexibleSearchData2 = lodgingFlexibleSearchData;
            str10 = str19;
        }
        return lodgingSearchParams.copy(list7, list5, localDate3, localDate4, i16, list6, z15, universalFilterParams2, map3, map4, str11, str12, latLng2, bounds2, str13, str14, searchOfferData2, str15, str16, str17, str18, str10, lodgingFlexibleSearchData2);
    }

    @NotNull
    public final List<String> component1() {
        return this.destination;
    }

    @NotNull
    public final Map<Integer, List<Integer>> component10() {
        return this.childrenRoomsMap;
    }

    /* renamed from: component11, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: component12, reason: from getter */
    public final String getSelectedHotelId() {
        return this.selectedHotelId;
    }

    /* renamed from: component13, reason: from getter */
    public final LatLng getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: component14, reason: from getter */
    public final Bounds getBounds() {
        return this.bounds;
    }

    /* renamed from: component15, reason: from getter */
    public final String getSearchId() {
        return this.searchId;
    }

    /* renamed from: component16, reason: from getter */
    public final String getPrivacyTrackingState() {
        return this.privacyTrackingState;
    }

    /* renamed from: component17, reason: from getter */
    public final SearchOfferData getSearchOfferData() {
        return this.searchOfferData;
    }

    /* renamed from: component18, reason: from getter */
    public final String getHeroImageId() {
        return this.heroImageId;
    }

    /* renamed from: component19, reason: from getter */
    public final String getMetaDistributionPartnersDetails() {
        return this.metaDistributionPartnersDetails;
    }

    @NotNull
    public final List<String> component2() {
        return this.destinationDisplayNames;
    }

    /* renamed from: component20, reason: from getter */
    public final String getTripAdvisorMarketingDetails() {
        return this.tripAdvisorMarketingDetails;
    }

    /* renamed from: component21, reason: from getter */
    public final String getSearchEngineMarketingCodeId() {
        return this.searchEngineMarketingCodeId;
    }

    /* renamed from: component22, reason: from getter */
    public final String getSearchEngineMarketingDetail() {
        return this.searchEngineMarketingDetail;
    }

    /* renamed from: component23, reason: from getter */
    public final LodgingFlexibleSearchData getLodgingFlexibleSearchData() {
        return this.lodgingFlexibleSearchData;
    }

    /* renamed from: component3, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> component6() {
        return this.children;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final UniversalFilterParams getFilterParams() {
        return this.filterParams;
    }

    @NotNull
    public final Map<Integer, Integer> component9() {
        return this.adultRoomsMap;
    }

    @NotNull
    public final LodgingSearchParams copy(@NotNull List<String> destination, @NotNull List<String> destinationDisplayNames, LocalDate startDate, LocalDate endDate, int adults, @NotNull List<Integer> children, boolean shopWithPoints, @NotNull UniversalFilterParams filterParams, @NotNull Map<Integer, Integer> adultRoomsMap, @NotNull Map<Integer, ? extends List<Integer>> childrenRoomsMap, String regionId, String selectedHotelId, LatLng coordinates, Bounds bounds, String searchId, String privacyTrackingState, SearchOfferData searchOfferData, String heroImageId, String metaDistributionPartnersDetails, String tripAdvisorMarketingDetails, String searchEngineMarketingCodeId, String searchEngineMarketingDetail, LodgingFlexibleSearchData lodgingFlexibleSearchData) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(destinationDisplayNames, "destinationDisplayNames");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        Intrinsics.checkNotNullParameter(adultRoomsMap, "adultRoomsMap");
        Intrinsics.checkNotNullParameter(childrenRoomsMap, "childrenRoomsMap");
        return new LodgingSearchParams(destination, destinationDisplayNames, startDate, endDate, adults, children, shopWithPoints, filterParams, adultRoomsMap, childrenRoomsMap, regionId, selectedHotelId, coordinates, bounds, searchId, privacyTrackingState, searchOfferData, heroImageId, metaDistributionPartnersDetails, tripAdvisorMarketingDetails, searchEngineMarketingCodeId, searchEngineMarketingDetail, lodgingFlexibleSearchData);
    }

    @Override // com.expedia.data.UniversalSearchParams, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingSearchParams)) {
            return false;
        }
        LodgingSearchParams lodgingSearchParams = (LodgingSearchParams) other;
        return Intrinsics.m123810e(this.destination, lodgingSearchParams.destination) && Intrinsics.m123810e(this.destinationDisplayNames, lodgingSearchParams.destinationDisplayNames) && Intrinsics.m123810e(this.startDate, lodgingSearchParams.startDate) && Intrinsics.m123810e(this.endDate, lodgingSearchParams.endDate) && this.adults == lodgingSearchParams.adults && Intrinsics.m123810e(this.children, lodgingSearchParams.children) && this.shopWithPoints == lodgingSearchParams.shopWithPoints && Intrinsics.m123810e(this.filterParams, lodgingSearchParams.filterParams) && Intrinsics.m123810e(this.adultRoomsMap, lodgingSearchParams.adultRoomsMap) && Intrinsics.m123810e(this.childrenRoomsMap, lodgingSearchParams.childrenRoomsMap) && Intrinsics.m123810e(this.regionId, lodgingSearchParams.regionId) && Intrinsics.m123810e(this.selectedHotelId, lodgingSearchParams.selectedHotelId) && Intrinsics.m123810e(this.coordinates, lodgingSearchParams.coordinates) && Intrinsics.m123810e(this.bounds, lodgingSearchParams.bounds) && Intrinsics.m123810e(this.searchId, lodgingSearchParams.searchId) && Intrinsics.m123810e(this.privacyTrackingState, lodgingSearchParams.privacyTrackingState) && Intrinsics.m123810e(this.searchOfferData, lodgingSearchParams.searchOfferData) && Intrinsics.m123810e(this.heroImageId, lodgingSearchParams.heroImageId) && Intrinsics.m123810e(this.metaDistributionPartnersDetails, lodgingSearchParams.metaDistributionPartnersDetails) && Intrinsics.m123810e(this.tripAdvisorMarketingDetails, lodgingSearchParams.tripAdvisorMarketingDetails) && Intrinsics.m123810e(this.searchEngineMarketingCodeId, lodgingSearchParams.searchEngineMarketingCodeId) && Intrinsics.m123810e(this.searchEngineMarketingDetail, lodgingSearchParams.searchEngineMarketingDetail) && Intrinsics.m123810e(this.lodgingFlexibleSearchData, lodgingSearchParams.lodgingFlexibleSearchData);
    }

    @NotNull
    public final Map<Integer, Integer> getAdultRoomsMap() {
        return this.adultRoomsMap;
    }

    @Override // com.expedia.data.UniversalSearchParams
    public int getAdults() {
        return this.adults;
    }

    public final Bounds getBounds() {
        return this.bounds;
    }

    @Override // com.expedia.data.UniversalSearchParams
    @NotNull
    public List<Integer> getChildren() {
        return this.children;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getChildrenRoomsMap() {
        return this.childrenRoomsMap;
    }

    public final LatLng getCoordinates() {
        return this.coordinates;
    }

    @Override // com.expedia.data.UniversalSearchParams
    @NotNull
    public List<String> getDestination() {
        return this.destination;
    }

    @Override // com.expedia.data.UniversalSearchParams
    @NotNull
    public List<String> getDestinationDisplayNames() {
        return this.destinationDisplayNames;
    }

    @Override // com.expedia.data.UniversalSearchParams
    public LocalDate getEndDate() {
        return this.endDate;
    }

    @Override // com.expedia.data.UniversalSearchParams
    @NotNull
    public UniversalFilterParams getFilterParams() {
        return this.filterParams;
    }

    public final String getHeroImageId() {
        return this.heroImageId;
    }

    public final LodgingFlexibleSearchData getLodgingFlexibleSearchData() {
        return this.lodgingFlexibleSearchData;
    }

    public final String getMetaDistributionPartnersDetails() {
        return this.metaDistributionPartnersDetails;
    }

    public final String getPrivacyTrackingState() {
        return this.privacyTrackingState;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getSearchEngineMarketingCodeId() {
        return this.searchEngineMarketingCodeId;
    }

    public final String getSearchEngineMarketingDetail() {
        return this.searchEngineMarketingDetail;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final SearchOfferData getSearchOfferData() {
        return this.searchOfferData;
    }

    public final String getSelectedHotelId() {
        return this.selectedHotelId;
    }

    @Override // com.expedia.data.UniversalSearchParams
    public boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    @Override // com.expedia.data.UniversalSearchParams
    public LocalDate getStartDate() {
        return this.startDate;
    }

    public final String getTripAdvisorMarketingDetails() {
        return this.tripAdvisorMarketingDetails;
    }

    public int hashCode() {
        int iHashCode = ((this.destination.hashCode() * 31) + this.destinationDisplayNames.hashCode()) * 31;
        LocalDate localDate = this.startDate;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.endDate;
        int iHashCode3 = (((((((((((((iHashCode2 + (localDate2 == null ? 0 : localDate2.hashCode())) * 31) + Integer.hashCode(this.adults)) * 31) + this.children.hashCode()) * 31) + Boolean.hashCode(this.shopWithPoints)) * 31) + this.filterParams.hashCode()) * 31) + this.adultRoomsMap.hashCode()) * 31) + this.childrenRoomsMap.hashCode()) * 31;
        String str = this.regionId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.selectedHotelId;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LatLng latLng = this.coordinates;
        int iHashCode6 = (iHashCode5 + (latLng == null ? 0 : latLng.hashCode())) * 31;
        Bounds bounds = this.bounds;
        int iHashCode7 = (iHashCode6 + (bounds == null ? 0 : bounds.hashCode())) * 31;
        String str3 = this.searchId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.privacyTrackingState;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SearchOfferData searchOfferData = this.searchOfferData;
        int iHashCode10 = (iHashCode9 + (searchOfferData == null ? 0 : searchOfferData.hashCode())) * 31;
        String str5 = this.heroImageId;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.metaDistributionPartnersDetails;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.tripAdvisorMarketingDetails;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.searchEngineMarketingCodeId;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.searchEngineMarketingDetail;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        LodgingFlexibleSearchData lodgingFlexibleSearchData = this.lodgingFlexibleSearchData;
        return iHashCode15 + (lodgingFlexibleSearchData != null ? lodgingFlexibleSearchData.hashCode() : 0);
    }

    public final void setBounds(Bounds bounds) {
        this.bounds = bounds;
    }

    public final void setSearchOfferData(SearchOfferData searchOfferData) {
        this.searchOfferData = searchOfferData;
    }

    public final void setSelectedHotelId(String str) {
        this.selectedHotelId = str;
    }

    @NotNull
    public String toString() {
        return "LodgingSearchParams(destination=" + this.destination + ", destinationDisplayNames=" + this.destinationDisplayNames + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", adults=" + this.adults + ", children=" + this.children + ", shopWithPoints=" + this.shopWithPoints + ", filterParams=" + this.filterParams + ", adultRoomsMap=" + this.adultRoomsMap + ", childrenRoomsMap=" + this.childrenRoomsMap + ", regionId=" + this.regionId + ", selectedHotelId=" + this.selectedHotelId + ", coordinates=" + this.coordinates + ", bounds=" + this.bounds + ", searchId=" + this.searchId + ", privacyTrackingState=" + this.privacyTrackingState + ", searchOfferData=" + this.searchOfferData + ", heroImageId=" + this.heroImageId + ", metaDistributionPartnersDetails=" + this.metaDistributionPartnersDetails + ", tripAdvisorMarketingDetails=" + this.tripAdvisorMarketingDetails + ", searchEngineMarketingCodeId=" + this.searchEngineMarketingCodeId + ", searchEngineMarketingDetail=" + this.searchEngineMarketingDetail + ", lodgingFlexibleSearchData=" + this.lodgingFlexibleSearchData + ")";
    }

    @Override // com.expedia.data.UniversalSearchParams, android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.destination);
        dest.writeStringList(this.destinationDisplayNames);
        dest.writeSerializable(this.startDate);
        dest.writeSerializable(this.endDate);
        dest.writeInt(this.adults);
        List<Integer> list = this.children;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
        dest.writeInt(this.shopWithPoints ? 1 : 0);
        this.filterParams.writeToParcel(dest, flags);
        Map<Integer, Integer> map = this.adultRoomsMap;
        dest.writeInt(map.size());
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            dest.writeInt(entry.getKey().intValue());
            dest.writeInt(entry.getValue().intValue());
        }
        Map<Integer, List<Integer>> map2 = this.childrenRoomsMap;
        dest.writeInt(map2.size());
        for (Map.Entry<Integer, List<Integer>> entry2 : map2.entrySet()) {
            dest.writeInt(entry2.getKey().intValue());
            List<Integer> value = entry2.getValue();
            dest.writeInt(value.size());
            Iterator<Integer> it4 = value.iterator();
            while (it4.hasNext()) {
                dest.writeInt(it4.next().intValue());
            }
        }
        dest.writeString(this.regionId);
        dest.writeString(this.selectedHotelId);
        LatLng latLng = this.coordinates;
        if (latLng == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            latLng.writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.bounds, flags);
        dest.writeString(this.searchId);
        dest.writeString(this.privacyTrackingState);
        dest.writeSerializable(this.searchOfferData);
        dest.writeString(this.heroImageId);
        dest.writeString(this.metaDistributionPartnersDetails);
        dest.writeString(this.tripAdvisorMarketingDetails);
        dest.writeString(this.searchEngineMarketingCodeId);
        dest.writeString(this.searchEngineMarketingDetail);
        LodgingFlexibleSearchData lodgingFlexibleSearchData = this.lodgingFlexibleSearchData;
        if (lodgingFlexibleSearchData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lodgingFlexibleSearchData.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ LodgingSearchParams(List list, List list2, LocalDate localDate, LocalDate localDate2, int i14, List list3, boolean z14, UniversalFilterParams universalFilterParams, Map map, Map map2, String str, String str2, LatLng latLng, Bounds bounds, String str3, String str4, SearchOfferData searchOfferData, String str5, String str6, String str7, String str8, String str9, LodgingFlexibleSearchData lodgingFlexibleSearchData, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? C41063f.m123527n() : list, (i15 & 2) != 0 ? C41063f.m123527n() : list2, (i15 & 4) != 0 ? null : localDate, (i15 & 8) != 0 ? null : localDate2, (i15 & 16) != 0 ? 2 : i14, (i15 & 32) != 0 ? C41063f.m123527n() : list3, (i15 & 64) != 0 ? false : z14, (i15 & 128) != 0 ? new UniversalFilterParams(null, null, null, null, 15, null) : universalFilterParams, (i15 & 256) != 0 ? C41077t.m123590j() : map, (i15 & 512) != 0 ? C41077t.m123590j() : map2, (i15 & 1024) != 0 ? null : str, (i15 & 2048) != 0 ? null : str2, (i15 & 4096) != 0 ? null : latLng, (i15 & Segment.SIZE) != 0 ? null : bounds, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str3, (i15 & 32768) != 0 ? null : str4, (i15 & 65536) != 0 ? null : searchOfferData, (i15 & 131072) != 0 ? null : str5, (i15 & 262144) != 0 ? null : str6, (i15 & 524288) != 0 ? null : str7, (i15 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : str8, (i15 & 2097152) != 0 ? null : str9, (i15 & 4194304) != 0 ? null : lodgingFlexibleSearchData);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LodgingSearchParams(@NotNull List<String> destination, @NotNull List<String> destinationDisplayNames, LocalDate localDate, LocalDate localDate2, int i14, @NotNull List<Integer> children, boolean z14, @NotNull UniversalFilterParams filterParams, @NotNull Map<Integer, Integer> adultRoomsMap, @NotNull Map<Integer, ? extends List<Integer>> childrenRoomsMap, String str, String str2, LatLng latLng, Bounds bounds, String str3, String str4, SearchOfferData searchOfferData, String str5, String str6, String str7, String str8, String str9, LodgingFlexibleSearchData lodgingFlexibleSearchData) {
        super(null, null, null, null, 0, null, false, null, SuggestionResultType.REGION, null);
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(destinationDisplayNames, "destinationDisplayNames");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        Intrinsics.checkNotNullParameter(adultRoomsMap, "adultRoomsMap");
        Intrinsics.checkNotNullParameter(childrenRoomsMap, "childrenRoomsMap");
        this.destination = destination;
        this.destinationDisplayNames = destinationDisplayNames;
        this.startDate = localDate;
        this.endDate = localDate2;
        this.adults = i14;
        this.children = children;
        this.shopWithPoints = z14;
        this.filterParams = filterParams;
        this.adultRoomsMap = adultRoomsMap;
        this.childrenRoomsMap = childrenRoomsMap;
        this.regionId = str;
        this.selectedHotelId = str2;
        this.coordinates = latLng;
        this.bounds = bounds;
        this.searchId = str3;
        this.privacyTrackingState = str4;
        this.searchOfferData = searchOfferData;
        this.heroImageId = str5;
        this.metaDistributionPartnersDetails = str6;
        this.tripAdvisorMarketingDetails = str7;
        this.searchEngineMarketingCodeId = str8;
        this.searchEngineMarketingDetail = str9;
        this.lodgingFlexibleSearchData = lodgingFlexibleSearchData;
    }
}
