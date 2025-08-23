package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.BaseHotelFilterOptions;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.Days;
import org.joda.time.LocalDate;
import p497oy.TrackingInfo;

/* compiled from: HotelSearchParams.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b_\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0092\u0001BÙ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r\u0012\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010&J\u008b\u0002\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r2\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\b\u0002\u00106\u001a\u00020\u00072\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u0000¢\u0006\u0004\b;\u0010)R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010A\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010H\u001a\u0004\bI\u0010&\"\u0004\bJ\u0010KR.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR4\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010L\u001a\u0004\bQ\u0010N\"\u0004\bR\u0010PR$\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010!R$\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010X\u001a\u0004\b\\\u0010Z\"\u0004\b]\u0010!R$\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010X\u001a\u0004\b^\u0010Z\"\u0004\b_\u0010!R$\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010X\u001a\u0004\b`\u0010Z\"\u0004\ba\u0010!R\"\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010H\u001a\u0004\bb\u0010&\"\u0004\bc\u0010KR\"\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010H\u001a\u0004\bd\u0010&\"\u0004\be\u0010KR\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010H\u001a\u0004\bf\u0010&\"\u0004\bg\u0010KR$\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010X\u001a\u0004\bh\u0010Z\"\u0004\bi\u0010!R\"\u0010+\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010H\u001a\u0004\bj\u0010&\"\u0004\bk\u0010KR$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010H\u001a\u0004\bq\u0010&\"\u0004\br\u0010KR\"\u0010/\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010H\u001a\u0004\b/\u0010&\"\u0004\bs\u0010KR$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b5\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R+\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u0089\u0001\u001a\u00020\u00118\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010X\u001a\u0005\b\u008a\u0001\u0010ZR'\u00106\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b6\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R&\u00107\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b7\u0010X\u001a\u0005\b\u0090\u0001\u0010Z\"\u0005\b\u0091\u0001\u0010!¨\u0006\u0093\u0001"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/data/BaseSearchParams;", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "Lorg/joda/time/LocalDate;", "checkIn", "checkOut", "", "adults", "", "children", "", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "", "multiRoomAdults", "multiRoomChildren", "marketingChannelTypeCode", "", "metaDistributionPartnersDetails", "tripAdvisorMarketingDetails", "searchEngineMarketingCodeId", "searchEngineMarketingDetail", "includeSortAndFilterSignals", Constants.HOTEL_SEARCH_FLAG_SHOW_FILTER_NOTIFICATION, "showCloseIconOnToolbar", Constants.HERO_IMAGE_ID, "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;ILjava/util/List;ZLjava/util/Map;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;)V", "", "clearPinnedHotelId", "()V", "id", "setSuggestionGaiaId", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "getSortOrder", "()Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "isExactSearch", "()Z", "other", "equalIgnoringFilter", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Z", "isDatelessSearch", "forPackage", "Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "filterOptions", "updateSearchDestination", "isDatelessSearchAllowed", "Lmd0/ge3;", "filterCriteria", "Loy/tb;", "adTrackingInfo", "Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "hotelFlexibleSearchData", "startIndex", "searchId", "copy", "(Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/lang/String;ILjava/util/List;ZLjava/util/Map;Ljava/util/Map;Ljava/lang/Integer;ZZLcom/expedia/bookings/data/hotels/HotelFilterOptions;ZZLmd0/ge3;Loy/tb;Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;ILjava/lang/String;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "newParams", "isUpdatedWith", "Lcom/expedia/bookings/data/SuggestionV4;", "getSuggestion", "()Lcom/expedia/bookings/data/SuggestionV4;", "setSuggestion", "(Lcom/expedia/bookings/data/SuggestionV4;)V", "Lorg/joda/time/LocalDate;", "getCheckIn", "()Lorg/joda/time/LocalDate;", "setCheckIn", "(Lorg/joda/time/LocalDate;)V", "getCheckOut", "setCheckOut", "Z", "getShopWithPoints", "setShopWithPoints", "(Z)V", "Ljava/util/Map;", "getMultiRoomAdults", "()Ljava/util/Map;", "setMultiRoomAdults", "(Ljava/util/Map;)V", "getMultiRoomChildren", "setMultiRoomChildren", "Ljava/lang/Integer;", "getMarketingChannelTypeCode", "()Ljava/lang/Integer;", "setMarketingChannelTypeCode", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getMetaDistributionPartnersDetails", "()Ljava/lang/String;", "setMetaDistributionPartnersDetails", "getTripAdvisorMarketingDetails", "setTripAdvisorMarketingDetails", "getSearchEngineMarketingCodeId", "setSearchEngineMarketingCodeId", "getSearchEngineMarketingDetail", "setSearchEngineMarketingDetail", "getIncludeSortAndFilterSignals", "setIncludeSortAndFilterSignals", "getShowFilterNotification", "setShowFilterNotification", "getShowCloseIconOnToolbar", "setShowCloseIconOnToolbar", "getHeroImageId", "setHeroImageId", "getForPackage", "setForPackage", "Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "getFilterOptions", "()Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "setFilterOptions", "(Lcom/expedia/bookings/data/hotels/HotelFilterOptions;)V", "getUpdateSearchDestination", "setUpdateSearchDestination", "setDatelessSearchAllowed", "Lmd0/ge3;", "getFilterCriteria", "()Lmd0/ge3;", "setFilterCriteria", "(Lmd0/ge3;)V", "Loy/tb;", "getAdTrackingInfo", "()Loy/tb;", "setAdTrackingInfo", "(Loy/tb;)V", "Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "getHotelFlexibleSearchData", "()Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "setHotelFlexibleSearchData", "(Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;)V", "turnPriceAlerts", "Ljava/lang/Boolean;", "getTurnPriceAlerts", "()Ljava/lang/Boolean;", "setTurnPriceAlerts", "(Ljava/lang/Boolean;)V", "guestString", "getGuestString", "I", "getStartIndex", "()I", "setStartIndex", "(I)V", "getSearchId", "setSearchId", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public class HotelSearchParams extends BaseSearchParams {
    private TrackingInfo adTrackingInfo;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private ShoppingSearchCriteriaInput filterCriteria;
    private HotelFilterOptions filterOptions;
    private boolean forPackage;

    @NotNull
    private final String guestString;
    private String heroImageId;
    private HotelFlexibleSearchData hotelFlexibleSearchData;
    private boolean includeSortAndFilterSignals;
    private boolean isDatelessSearchAllowed;
    private Integer marketingChannelTypeCode;
    private String metaDistributionPartnersDetails;

    @NotNull
    private Map<Integer, Integer> multiRoomAdults;

    @NotNull
    private Map<Integer, ? extends List<Integer>> multiRoomChildren;
    private String searchEngineMarketingCodeId;
    private String searchEngineMarketingDetail;
    private String searchId;
    private boolean shopWithPoints;
    private boolean showCloseIconOnToolbar;
    private boolean showFilterNotification;
    private int startIndex;

    @NotNull
    private SuggestionV4 suggestion;
    private String tripAdvisorMarketingDetails;
    private Boolean turnPriceAlerts;
    private boolean updateSearchDestination;

    /* compiled from: HotelSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001c\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010&J\u001b\u0010)\u001a\u00020\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d¢\u0006\u0004\b)\u0010\u001fJ\u001b\u0010+\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b+\u0010\u001fJ\u001b\u0010-\u001a\u00020\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b-\u0010\u001fJ\u001b\u0010/\u001a\u00020\u00002\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b/\u0010\u001fJ\u001b\u00101\u001a\u00020\u00002\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b1\u0010\u001fJ\u001b\u00103\u001a\u00020\u00002\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b3\u0010\u001fJ\u001b\u00105\u001a\u00020\u00002\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b5\u0010\u001fJ\u001b\u00107\u001a\u00020\u00002\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b7\u0010\u001fJ\u001b\u00109\u001a\u00020\u00002\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b9\u0010\u001fJ\u001b\u0010;\u001a\u00020\u00002\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b;\u0010\u001fJ\u001b\u0010=\u001a\u00020\u00002\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b=\u0010\u001fJ\u001b\u0010?\u001a\u00020\u00002\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b?\u0010\u001fJ\u001b\u0010A\u001a\u00020\u00002\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\bA\u0010\u001fJ\u001b\u0010C\u001a\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\bC\u0010\u001fJ\u001b\u0010E\u001a\u00020\u00002\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\bE\u0010\u001fJ\u001b\u0010G\u001a\u00020\u00002\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\bG\u0010\u001fJ\u001b\u0010I\u001a\u00020\u00002\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\bI\u0010\u001fJ\u0015\u0010K\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u0018¢\u0006\u0004\bK\u0010\u001aJ\u0015\u0010M\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u0018¢\u0006\u0004\bM\u0010\u001aJ\u0015\u0010O\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0018¢\u0006\u0004\bO\u0010\u001aJ\u0015\u0010Q\u001a\u00020\u00002\u0006\u0010P\u001a\u00020\n¢\u0006\u0004\bQ\u0010&J\u0015\u0010S\u001a\u00020\u00002\u0006\u0010R\u001a\u00020\n¢\u0006\u0004\bS\u0010&J\u0017\u0010V\u001a\u00020\u00002\b\u0010U\u001a\u0004\u0018\u00010T¢\u0006\u0004\bV\u0010WJ%\u0010[\u001a\u00020\u00002\u0016\u0010Z\u001a\u0012\u0012\u0004\u0012\u00020\u00180Xj\b\u0012\u0004\u0012\u00020\u0018`Y¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00002\b\u0010]\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\ba\u0010\u001aJ\u0017\u0010b\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bb\u0010\u001aJ\u0017\u0010c\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bc\u0010\u001aJ\u0017\u0010d\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bd\u0010\u001aJ\u0017\u0010e\u001a\u00020\u00002\b\u0010e\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\be\u0010\u001aJ\u0015\u0010g\u001a\u00020\u00002\u0006\u0010f\u001a\u00020\n¢\u0006\u0004\bg\u0010&J!\u0010i\u001a\u00020\u00002\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020h¢\u0006\u0004\bi\u0010jJ\u0015\u0010m\u001a\u00020\u00002\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u0015\u0010q\u001a\u00020\u00002\u0006\u0010p\u001a\u00020o¢\u0006\u0004\bq\u0010rJ'\u0010s\u001a\u00020\u00002\u0018\u0010s\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001d0h¢\u0006\u0004\bs\u0010jJ\u0015\u0010u\u001a\u00020\u00002\u0006\u0010u\u001a\u00020t¢\u0006\u0004\bu\u0010vJ\u0015\u0010x\u001a\u00020\u00002\u0006\u0010w\u001a\u00020\n¢\u0006\u0004\bx\u0010&J\u001b\u0010y\u001a\u00020\u00002\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\by\u0010\u001fJ\u001b\u0010z\u001a\u00020\u00002\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\bz\u0010\u001fJ\u0015\u0010{\u001a\u00020\u00002\u0006\u0010{\u001a\u00020\u0018¢\u0006\u0004\b{\u0010\u001aJ\u001b\u0010|\u001a\u00020\u00002\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b|\u0010\u001fJ\u0015\u0010}\u001a\u00020\u00002\u0006\u0010}\u001a\u00020\u0018¢\u0006\u0004\b}\u0010\u001aJ\u001b\u0010~\u001a\u00020\u00002\f\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b~\u0010\u001fJ\u001b\u0010\u007f\u001a\u00020\u00002\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0004\b\u007f\u0010\u001fJ\u001e\u0010\u0080\u0001\u001a\u00020\u00002\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0005\b\u0080\u0001\u0010\u001fJ\u0018\u0010\u0081\u0001\u001a\u00020\u00002\u0007\u0010\u0081\u0001\u001a\u00020\u0018¢\u0006\u0005\b\u0081\u0001\u0010\u001aJ\u001e\u0010\u0083\u0001\u001a\u00020\u00002\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0005\b\u0083\u0001\u0010\u001fJ\u001e\u0010\u0084\u0001\u001a\u00020\u00002\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d¢\u0006\u0005\b\u0084\u0001\u0010\u001fJ\u0018\u0010\u0086\u0001\u001a\u00020\u00002\u0007\u0010\u0085\u0001\u001a\u00020\n¢\u0006\u0005\b\u0086\u0001\u0010&J%\u0010\u008a\u0001\u001a\u00020\u00002\b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\t\b\u0002\u0010\u0089\u0001\u001a\u00020\n¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u008e\u0001\u0010\fJ\u0011\u0010\u008f\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u008f\u0001\u0010\fJ\u0011\u0010\u0090\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0090\u0001\u0010\fJ\u0011\u0010\u0091\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0091\u0001\u0010\fJ\u0011\u0010\u0092\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0092\u0001\u0010\fR\u0019\u0010\u0093\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0017\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010\u0094\u0001R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b(\u0010\u0095\u0001R\u0017\u0010P\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010\u0094\u0001R\u0019\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010\u0096\u0001R'\u0010Z\u001a\u0012\u0012\u0004\u0012\u00020\u00180Xj\b\u0012\u0004\u0012\u00020\u0018`Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010\u0097\u0001R\u0017\u0010g\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bg\u0010\u0094\u0001R\u0019\u0010^\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010\u0098\u0001R\u0019\u0010a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u0099\u0001R\u0019\u0010b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bb\u0010\u0099\u0001R\u0019\u0010c\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bc\u0010\u0099\u0001R\u0019\u0010d\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bd\u0010\u0099\u0001R\u0019\u0010e\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010\u0099\u0001R#\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u009a\u0001R)\u0010s\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u001d0h8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bs\u0010\u009a\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u0010\u009d\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010x\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010\u0094\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010\u0099\u0001R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010\u0099\u0001R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001c\u0010\u0099\u0001R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010\u0095\u0001R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001e\u0010\u0095\u0001R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u0095\u0001R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b.\u0010\u0095\u0001R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010\u0095\u0001R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b2\u0010\u0095\u0001R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010\u0095\u0001R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010\u0095\u0001R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b8\u0010\u0095\u0001R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010\u0095\u0001R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010\u0095\u0001R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010\u0095\u0001R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b@\u0010\u0095\u0001R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0095\u0001R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010\u0095\u0001R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010\u0095\u0001R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bH\u0010\u0095\u0001R\u0019\u0010J\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bJ\u0010\u0099\u0001R\u0019\u0010L\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010\u0099\u0001R\u0019\u0010N\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bN\u0010\u0099\u0001R\u0017\u0010R\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0094\u0001R\u001f\u0010y\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\by\u0010\u0095\u0001R\u001f\u0010z\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010\u0095\u0001R\u0019\u0010{\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010\u0099\u0001R\u001f\u0010|\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010\u0095\u0001R\u0019\u0010}\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010\u0099\u0001R\u001f\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010\u0095\u0001R\u001f\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0095\u0001R!\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0095\u0001R\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0099\u0001R!\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0095\u0001R!\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0095\u0001R\u0019\u0010¡\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0094\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010¢\u0001¨\u0006£\u0001"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "", "maxStay", "maxStartRange", "<init>", "(II)V", "", "checkValidDestination", "()V", "", "invalidDestination", "()Z", "hasValidGaiaOrHotelId", "hasValidCoordinate", "hasRegionName", "isCurrentLocationType", "Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "buildFilterOptions", "()Lcom/expedia/bookings/data/hotels/HotelFilterOptions;", "Lcom/expedia/bookings/data/SuggestionV4;", "city", "destination", "(Lcom/expedia/bookings/data/SuggestionV4;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "", Constants.HOTEL_FILTER_HOTEL_NAME, "(Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "chainId", "groupId", "", "lodgingTypes", "(Ljava/util/List;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "flexData", "flexibilityData", "(Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "pkg", "forPackage", "(Z)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", ShoppingDeeplinkValues.PARAMS_SHOP_WITH_POINTS, "starRatings", "starRatingsDeeplink", "propertyGroupType", "propertyTypeGroupDeeplink", "roomsSpacesGroup", "roomsSpacesGroupDeeplink", "freeCancellationGroup", "freeCancellationGroupDeeplink", "amenitiesFacilitiesGroup", "amenitiesFacilitiesGroupDeeplink", "propertyReviewsGroup", "propertyReviewsGroupDeeplink", "houseRulesGroup", "houseRulesGroupDeeplink", "propertiesGoodForGroup", "propertiesGoodForGroupDeeplink", "neighborhoodGroup", "neighborhoodGroupDeeplink", "locationGroup", "locationGroupDeeplink", "nearbyActivitiesGroup", "nearbyActivitiesGroupDeeplink", "premierHostGroup", "premierHostGroupDeeplink", "safetyGroup", "safetyGroupDeeplink", "accessibilityFeaturesGroup", "accessibilityFeaturesGroupDeeplink", "bookingOptionsGroup", "bookingOptionsGroupDeeplink", "discountsGroup", "discountsGroupDeeplink", "virtualTourGroup", "virtualTourGroupDeeplink", "pricingGroup", "pricingGroupDeeplink", "bedroomCountGt", "bedroomCountGtDeeplink", "usBathroomCountGt", "usBathroomCountGtDeeplink", "vipOnly", "vipOnlyDeeplink", Constants.HOTEL_SEARCH_FLAG_SHOW_FILTER_NOTIFICATION, "showFilterNotificationDeeplink", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "userSort", "userSortDeeplink", "(Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", Constants.HOTEL_FILTER_AMENITIES_KEY, "amenitiesDeeplink", "(Ljava/util/HashSet;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "marketingChannelTypeCode", "(Ljava/lang/Integer;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "value", "metaDistributionPartnersDetails", "tripAdvisorMarketingDetails", "searchEngineMarketingCodeId", "searchEngineMarketingDetail", Constants.HERO_IMAGE_ID, "isDatelessAllowed", "isDatelessSearchAllowed", "", "multiRoomAdults", "(Ljava/util/Map;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "Lmd0/ge3;", "filterOptions", "filterCriteria", "(Lmd0/ge3;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "Lmd0/t93;", "input", "selection", "(Lmd0/t93;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "multiRoomChildren", "Loy/tb;", Constants.TRACKING_INFO, "(Loy/tb;)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "includeSignals", "includeSortAndFilterSignals", "priceRange", Constants.HOTEL_FILTER_MEAL_PLAN_KEY, "guestRating", Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "stayOptionsGroup", "rewards", Constants.HOTEL_FILTER_ACCESSIBILITY, Constants.HOTEL_FILTER_TRAVELER_TYPE, Constants.HOTEL_FILTER_SORT_KEY, "propertyBrand", "hotelBrand", Constants.HOTEL_FILTER_BEDROOM, "shouldTurnOn", "turnPriceAlerts", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "keepSortFilter", UrlParamsAndKeys.originKey, "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;Z)Lcom/expedia/bookings/data/hotels/HotelSearchParams$Builder;", "build", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "areRequiredParamsFilled", "hasOriginAndDestination", "isOriginSameAsDestination", "hasValidDateDuration", "isWithinDateRange", "isPackage", "Z", "Ljava/util/List;", "Lcom/expedia/bookings/data/BaseHotelFilterOptions$SortType;", "Ljava/util/HashSet;", "Ljava/lang/Integer;", "Ljava/lang/String;", "Ljava/util/Map;", "filterCriteriaInput", "Lmd0/ge3;", "adTrackingInfo", "Loy/tb;", "hotelFlexibleSearchData", "Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "showCloseIconOnToolbar", "Ljava/lang/Boolean;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Builder extends BaseSearchParams.Builder {
        private List<String> accessibility;

        @NotNull
        private List<String> accessibilityFeaturesGroup;
        private TrackingInfo adTrackingInfo;

        @NotNull
        private HashSet<String> amenities;

        @NotNull
        private List<String> amenitiesFacilitiesGroup;
        private String bedroomCountGt;
        private List<String> bedroomFilter;

        @NotNull
        private List<String> bookingOptionsGroup;
        private String chainId;

        @NotNull
        private List<String> discountsGroup;
        private ShoppingSearchCriteriaInput filterCriteriaInput;

        @NotNull
        private List<String> freeCancellationGroup;
        private String groupId;
        private String guestRating;
        private String heroImageId;
        private List<String> hotelBrand;
        private HotelFlexibleSearchData hotelFlexibleSearchData;
        private String hotelName;

        @NotNull
        private List<String> houseRulesGroup;
        private boolean includeSortAndFilterSignals;
        private boolean isDatelessSearchAllowed;
        private boolean isPackage;

        @NotNull
        private List<String> locationGroup;

        @NotNull
        private List<String> lodgingTypes;
        private Integer marketingChannelTypeCode;
        private List<String> mealPlan;
        private String metaDistributionPartnersDetails;

        @NotNull
        private Map<Integer, Integer> multiRoomAdults;

        @NotNull
        private Map<Integer, ? extends List<Integer>> multiRoomChildren;

        @NotNull
        private List<String> nearbyActivitiesGroup;

        @NotNull
        private List<String> neighborhoodGroup;
        private List<String> paymentType;

        @NotNull
        private List<String> premierHostGroup;
        private List<String> priceRange;
        private String pricingGroup;

        @NotNull
        private List<String> propertiesGoodForGroup;

        @NotNull
        private List<String> propertyGroupType;

        @NotNull
        private List<String> propertyReviewsGroup;
        private List<String> rewards;

        @NotNull
        private List<String> roomsSpacesGroup;

        @NotNull
        private List<String> safetyGroup;
        private String searchEngineMarketingCodeId;
        private String searchEngineMarketingDetail;
        private boolean shopWithPoints;
        private boolean showCloseIconOnToolbar;
        private boolean showFilterNotification;
        private String sort;

        @NotNull
        private List<Integer> starRatings;
        private String stayOptionsGroup;
        private List<String> travelerType;
        private String tripAdvisorMarketingDetails;
        private Boolean turnPriceAlerts;
        private String usBathroomCountGt;
        private BaseHotelFilterOptions.SortType userSort;
        private boolean vipOnly;

        @NotNull
        private List<String> virtualTourGroup;

        public Builder(int i14, int i15) {
            super(i14, i15);
            this.starRatings = C41063f.m123527n();
            this.amenities = new HashSet<>();
            this.multiRoomAdults = C41077t.m123590j();
            this.multiRoomChildren = C41077t.m123590j();
            this.propertyGroupType = C41063f.m123527n();
            this.lodgingTypes = C41063f.m123527n();
            this.roomsSpacesGroup = C41063f.m123527n();
            this.freeCancellationGroup = C41063f.m123527n();
            this.amenitiesFacilitiesGroup = C41063f.m123527n();
            this.propertyReviewsGroup = C41063f.m123527n();
            this.houseRulesGroup = C41063f.m123527n();
            this.propertiesGoodForGroup = C41063f.m123527n();
            this.neighborhoodGroup = C41063f.m123527n();
            this.locationGroup = C41063f.m123527n();
            this.nearbyActivitiesGroup = C41063f.m123527n();
            this.premierHostGroup = C41063f.m123527n();
            this.safetyGroup = C41063f.m123527n();
            this.accessibilityFeaturesGroup = C41063f.m123527n();
            this.bookingOptionsGroup = C41063f.m123527n();
            this.discountsGroup = C41063f.m123527n();
            this.virtualTourGroup = C41063f.m123527n();
        }

        private final HotelFilterOptions buildFilterOptions() {
            HotelFilterOptions hotelFilterOptions = new HotelFilterOptions();
            hotelFilterOptions.setFilterStarRatings(this.starRatings);
            hotelFilterOptions.setFilterVipOnly(this.vipOnly);
            hotelFilterOptions.setUserSort(this.userSort);
            hotelFilterOptions.setAmenities(this.amenities);
            hotelFilterOptions.setHotelName(this.hotelName);
            hotelFilterOptions.setChainId(this.chainId);
            hotelFilterOptions.setLodgingTypes(this.lodgingTypes);
            hotelFilterOptions.setGroupId(this.groupId);
            hotelFilterOptions.setPropertyTypeGroup(this.propertyGroupType);
            hotelFilterOptions.setRoomsSpacesGroup(this.roomsSpacesGroup);
            hotelFilterOptions.setFreeCancellationGroup(this.freeCancellationGroup);
            hotelFilterOptions.setAmenitiesFacilitiesGroup(this.amenitiesFacilitiesGroup);
            hotelFilterOptions.setPropertyReviewsGroup(this.propertyReviewsGroup);
            hotelFilterOptions.setHouseRulesGroup(this.houseRulesGroup);
            hotelFilterOptions.setPropertiesGoodForGroup(this.propertiesGoodForGroup);
            hotelFilterOptions.setNeighborhoodGroup(this.neighborhoodGroup);
            hotelFilterOptions.setLocationGroup(this.locationGroup);
            hotelFilterOptions.setNearbyActivitiesGroup(this.nearbyActivitiesGroup);
            hotelFilterOptions.setPremierHostGroup(this.premierHostGroup);
            hotelFilterOptions.setSafetyGroup(this.safetyGroup);
            hotelFilterOptions.setAccessibilityFeaturesGroup(this.accessibilityFeaturesGroup);
            hotelFilterOptions.setBookingOptionsGroup(this.bookingOptionsGroup);
            hotelFilterOptions.setDiscountsGroup(this.discountsGroup);
            hotelFilterOptions.setVirtualTourGroup(this.virtualTourGroup);
            hotelFilterOptions.setPricingGroup(this.pricingGroup);
            hotelFilterOptions.setBedroomCountGt(this.bedroomCountGt);
            hotelFilterOptions.setUsBathroomCountGt(this.usBathroomCountGt);
            hotelFilterOptions.setPriceRange(this.priceRange);
            hotelFilterOptions.setMealPlan(this.mealPlan);
            hotelFilterOptions.setGuestRating(this.guestRating);
            hotelFilterOptions.setPaymentType(this.paymentType);
            hotelFilterOptions.setStayOptionsGroup(this.stayOptionsGroup);
            hotelFilterOptions.setRewards(this.rewards);
            hotelFilterOptions.setAccessibility(this.accessibility);
            hotelFilterOptions.setTravelerType(this.travelerType);
            hotelFilterOptions.setSort(this.sort);
            hotelFilterOptions.setHotelBrand(this.hotelBrand);
            hotelFilterOptions.setBedroomFilter(this.bedroomFilter);
            return hotelFilterOptions;
        }

        private final void checkValidDestination() throws IllegalArgumentException {
            if (invalidDestination()) {
                throw new IllegalArgumentException("Destination is null");
            }
            if (!hasValidGaiaOrHotelId() && !hasValidCoordinate() && !hasRegionName() && !isCurrentLocationType()) {
                throw new IllegalArgumentException("GaiaId, Coordinates, RegionName, or CurrentLocationType must be set");
            }
        }

        public static /* synthetic */ Builder from$default(Builder builder, HotelSearchParams hotelSearchParams, boolean z14, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                z14 = true;
            }
            return builder.from(hotelSearchParams, z14);
        }

        private final boolean hasRegionName() {
            SuggestionV4.RegionNames regionNames;
            SuggestionV4.RegionNames regionNames2;
            SuggestionV4.RegionNames regionNames3;
            SuggestionV4 destinationLocation = getDestinationLocation();
            String str = null;
            String str2 = (destinationLocation == null || (regionNames3 = destinationLocation.regionNames) == null) ? null : regionNames3.displayName;
            if (str2 != null && !StringsKt.m130339n0(str2)) {
                return true;
            }
            SuggestionV4 destinationLocation2 = getDestinationLocation();
            String str3 = (destinationLocation2 == null || (regionNames2 = destinationLocation2.regionNames) == null) ? null : regionNames2.shortName;
            if (str3 != null && !StringsKt.m130339n0(str3)) {
                return true;
            }
            SuggestionV4 destinationLocation3 = getDestinationLocation();
            if (destinationLocation3 != null && (regionNames = destinationLocation3.regionNames) != null) {
                str = regionNames.fullName;
            }
            return (str == null || StringsKt.m130339n0(str)) ? false : true;
        }

        private final boolean hasValidCoordinate() {
            SuggestionV4.LatLng latLng;
            SuggestionV4.LatLng latLng2;
            SuggestionV4 destinationLocation = getDestinationLocation();
            Double dValueOf = null;
            if ((destinationLocation != null ? destinationLocation.coordinates : null) == null) {
                return false;
            }
            SuggestionV4 destinationLocation2 = getDestinationLocation();
            if (!Intrinsics.m123807b((destinationLocation2 == null || (latLng2 = destinationLocation2.coordinates) == null) ? null : Double.valueOf(latLng2.lat), MapConstants.DEFAULT_COORDINATE)) {
                return true;
            }
            SuggestionV4 destinationLocation3 = getDestinationLocation();
            if (destinationLocation3 != null && (latLng = destinationLocation3.coordinates) != null) {
                dValueOf = Double.valueOf(latLng.lng);
            }
            return !Intrinsics.m123807b(dValueOf, MapConstants.DEFAULT_COORDINATE);
        }

        private final boolean hasValidGaiaOrHotelId() {
            SuggestionV4 destinationLocation = getDestinationLocation();
            String str = destinationLocation != null ? destinationLocation.gaiaId : null;
            if (str != null && !StringsKt.m130339n0(str)) {
                return true;
            }
            SuggestionV4 destinationLocation2 = getDestinationLocation();
            String str2 = destinationLocation2 != null ? destinationLocation2.hotelId : null;
            if (str2 != null && !StringsKt.m130339n0(str2)) {
                return true;
            }
            SuggestionV4 destinationLocation3 = getDestinationLocation();
            String str3 = destinationLocation3 != null ? destinationLocation3.filteredHotelId : null;
            return (str3 == null || StringsKt.m130339n0(str3)) ? false : true;
        }

        private final boolean invalidDestination() {
            return getDestinationLocation() == null;
        }

        private final boolean isCurrentLocationType() {
            SuggestionV4 destinationLocation = getDestinationLocation();
            return Intrinsics.m123810e(destinationLocation != null ? destinationLocation.type : null, "MY_LOCATION");
        }

        @NotNull
        public final Builder accessibility(@NotNull List<String> accessibility) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            this.accessibility = accessibility;
            return this;
        }

        @NotNull
        public final Builder accessibilityFeaturesGroupDeeplink(@NotNull List<String> accessibilityFeaturesGroup) {
            Intrinsics.checkNotNullParameter(accessibilityFeaturesGroup, "accessibilityFeaturesGroup");
            this.accessibilityFeaturesGroup = accessibilityFeaturesGroup;
            return this;
        }

        @NotNull
        public final Builder amenitiesDeeplink(@NotNull HashSet<String> amenities) {
            Intrinsics.checkNotNullParameter(amenities, "amenities");
            this.amenities = amenities;
            return this;
        }

        @NotNull
        public final Builder amenitiesFacilitiesGroupDeeplink(@NotNull List<String> amenitiesFacilitiesGroup) {
            Intrinsics.checkNotNullParameter(amenitiesFacilitiesGroup, "amenitiesFacilitiesGroup");
            this.amenitiesFacilitiesGroup = amenitiesFacilitiesGroup;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean areRequiredParamsFilled() {
            if (hasDestinationLocation()) {
                if (this.isDatelessSearchAllowed ? (getStartDate() == null && getEndDate() == null) || !(getStartDate() == null || getEndDate() == null) : hasStartAndEndDates()) {
                    return true;
                }
            }
            return false;
        }

        @NotNull
        public final Builder bedroomCountGtDeeplink(@NotNull String bedroomCountGt) {
            Intrinsics.checkNotNullParameter(bedroomCountGt, "bedroomCountGt");
            this.bedroomCountGt = bedroomCountGt;
            return this;
        }

        @NotNull
        public final Builder bedroomFilter(@NotNull List<String> bedroomFilter) {
            Intrinsics.checkNotNullParameter(bedroomFilter, "bedroomFilter");
            this.bedroomFilter = bedroomFilter;
            return this;
        }

        @NotNull
        public final Builder bookingOptionsGroupDeeplink(@NotNull List<String> bookingOptionsGroup) {
            Intrinsics.checkNotNullParameter(bookingOptionsGroup, "bookingOptionsGroup");
            this.bookingOptionsGroup = bookingOptionsGroup;
            return this;
        }

        @NotNull
        public final Builder chainId(String chainId) {
            this.chainId = chainId;
            return this;
        }

        @NotNull
        public final Builder discountsGroupDeeplink(@NotNull List<String> discountsGroup) {
            Intrinsics.checkNotNullParameter(discountsGroup, "discountsGroup");
            this.discountsGroup = discountsGroup;
            return this;
        }

        @NotNull
        public final Builder filterCriteria(@NotNull ShoppingSearchCriteriaInput filterOptions) {
            Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
            this.filterCriteriaInput = filterOptions;
            return this;
        }

        @NotNull
        public final Builder flexibilityData(HotelFlexibleSearchData flexData) {
            this.hotelFlexibleSearchData = flexData;
            return this;
        }

        @NotNull
        public final Builder forPackage(boolean pkg) {
            this.isPackage = pkg;
            return this;
        }

        @NotNull
        public final Builder freeCancellationGroupDeeplink(@NotNull List<String> freeCancellationGroup) {
            Intrinsics.checkNotNullParameter(freeCancellationGroup, "freeCancellationGroup");
            this.freeCancellationGroup = freeCancellationGroup;
            return this;
        }

        @NotNull
        public final Builder from(@NotNull HotelSearchParams params, boolean keepSortFilter) {
            Intrinsics.checkNotNullParameter(params, "params");
            destination(params.getSuggestion());
            startDate(params.getCheckIn());
            endDate(params.getCheckOut());
            adults(params.getAdults());
            children(params.getChildren());
            forPackage(params.getForPackage());
            shopWithPoints(params.getShopWithPoints());
            multiRoomAdults(params.getMultiRoomAdults());
            multiRoomChildren(params.getMultiRoomChildren());
            includeSortAndFilterSignals(params.getIncludeSortAndFilterSignals());
            flexibilityData(params.getHotelFlexibleSearchData());
            TrackingInfo adTrackingInfo = params.getAdTrackingInfo();
            if (adTrackingInfo != null) {
                trackingInfo(adTrackingInfo);
            }
            params.getSuggestion().groupId = this.groupId;
            if (keepSortFilter) {
                HotelFilterOptions filterOptions = params.getFilterOptions();
                if (filterOptions != null) {
                    starRatingsDeeplink(filterOptions.getFilterStarRatings());
                    propertyTypeGroupDeeplink(filterOptions.getPropertyTypeGroup());
                    vipOnlyDeeplink(filterOptions.getFilterVipOnly());
                    amenitiesDeeplink(filterOptions.getAmenities());
                    BaseHotelFilterOptions.SortType userSort = filterOptions.getUserSort();
                    if (userSort != null) {
                        userSortDeeplink(userSort);
                    }
                    lodgingTypes(filterOptions.getLodgingTypes());
                    chainId(filterOptions.getChainId());
                }
                ShoppingSearchCriteriaInput filterCriteria = params.getFilterCriteria();
                if (filterCriteria != null) {
                    filterCriteria(filterCriteria);
                }
            }
            marketingChannelTypeCode(params.getMarketingChannelTypeCode());
            isDatelessSearchAllowed(params.getIsDatelessSearchAllowed());
            return this;
        }

        @NotNull
        public final Builder groupId(String groupId) {
            this.groupId = groupId;
            return this;
        }

        @NotNull
        public final Builder guestRating(@NotNull String guestRating) {
            Intrinsics.checkNotNullParameter(guestRating, "guestRating");
            this.guestRating = guestRating;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean hasOriginAndDestination() {
            return hasDestinationLocation();
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean hasValidDateDuration() {
            return (this.isDatelessSearchAllowed && !hasStartAndEndDates()) || Days.daysBetween(getStartDate(), getEndDate()).getDays() <= getMaxStay();
        }

        @NotNull
        public final Builder heroImageId(String heroImageId) {
            this.heroImageId = heroImageId;
            return this;
        }

        @NotNull
        public final Builder hotelBrand(@NotNull List<String> propertyBrand) {
            Intrinsics.checkNotNullParameter(propertyBrand, "propertyBrand");
            this.hotelBrand = propertyBrand;
            return this;
        }

        @NotNull
        public final Builder hotelName(String hotelName) {
            this.hotelName = hotelName;
            return this;
        }

        @NotNull
        public final Builder houseRulesGroupDeeplink(@NotNull List<String> houseRulesGroup) {
            Intrinsics.checkNotNullParameter(houseRulesGroup, "houseRulesGroup");
            this.houseRulesGroup = houseRulesGroup;
            return this;
        }

        @NotNull
        public final Builder includeSortAndFilterSignals(boolean includeSignals) {
            this.includeSortAndFilterSignals = includeSignals;
            return this;
        }

        @NotNull
        public final Builder isDatelessSearchAllowed(boolean isDatelessAllowed) {
            this.isDatelessSearchAllowed = isDatelessAllowed;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean isOriginSameAsDestination() {
            return false;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        public boolean isWithinDateRange() {
            return (this.isDatelessSearchAllowed && !hasStartAndEndDates()) || Days.daysBetween(LocalDate.now(), getEndDate()).getDays() <= getMaxStartRange() + 1;
        }

        @NotNull
        public final Builder locationGroupDeeplink(@NotNull List<String> locationGroup) {
            Intrinsics.checkNotNullParameter(locationGroup, "locationGroup");
            this.locationGroup = locationGroup;
            return this;
        }

        @NotNull
        public final Builder lodgingTypes(@NotNull List<String> lodgingTypes) {
            Intrinsics.checkNotNullParameter(lodgingTypes, "lodgingTypes");
            this.lodgingTypes = lodgingTypes;
            return this;
        }

        @NotNull
        public final Builder marketingChannelTypeCode(Integer code) {
            this.marketingChannelTypeCode = code;
            return this;
        }

        @NotNull
        public final Builder mealPlan(@NotNull List<String> mealPlan) {
            Intrinsics.checkNotNullParameter(mealPlan, "mealPlan");
            this.mealPlan = mealPlan;
            return this;
        }

        @NotNull
        public final Builder metaDistributionPartnersDetails(String value) {
            this.metaDistributionPartnersDetails = value;
            return this;
        }

        @NotNull
        public final Builder multiRoomAdults(@NotNull Map<Integer, Integer> multiRoomAdults) {
            Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
            this.multiRoomAdults = multiRoomAdults;
            return this;
        }

        @NotNull
        public final Builder multiRoomChildren(@NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren) {
            Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
            this.multiRoomChildren = multiRoomChildren;
            return this;
        }

        @NotNull
        public final Builder nearbyActivitiesGroupDeeplink(@NotNull List<String> nearbyActivitiesGroup) {
            Intrinsics.checkNotNullParameter(nearbyActivitiesGroup, "nearbyActivitiesGroup");
            this.nearbyActivitiesGroup = nearbyActivitiesGroup;
            return this;
        }

        @NotNull
        public final Builder neighborhoodGroupDeeplink(@NotNull List<String> neighborhoodGroup) {
            Intrinsics.checkNotNullParameter(neighborhoodGroup, "neighborhoodGroup");
            this.neighborhoodGroup = neighborhoodGroup;
            return this;
        }

        @NotNull
        public final Builder paymentType(@NotNull List<String> paymentType) {
            Intrinsics.checkNotNullParameter(paymentType, "paymentType");
            this.paymentType = paymentType;
            return this;
        }

        @NotNull
        public final Builder premierHostGroupDeeplink(@NotNull List<String> premierHostGroup) {
            Intrinsics.checkNotNullParameter(premierHostGroup, "premierHostGroup");
            this.premierHostGroup = premierHostGroup;
            return this;
        }

        @NotNull
        public final Builder priceRange(@NotNull List<String> priceRange) {
            Intrinsics.checkNotNullParameter(priceRange, "priceRange");
            this.priceRange = priceRange;
            return this;
        }

        @NotNull
        public final Builder pricingGroupDeeplink(@NotNull String pricingGroup) {
            Intrinsics.checkNotNullParameter(pricingGroup, "pricingGroup");
            this.pricingGroup = pricingGroup;
            return this;
        }

        @NotNull
        public final Builder propertiesGoodForGroupDeeplink(@NotNull List<String> propertiesGoodForGroup) {
            Intrinsics.checkNotNullParameter(propertiesGoodForGroup, "propertiesGoodForGroup");
            this.propertiesGoodForGroup = propertiesGoodForGroup;
            return this;
        }

        @NotNull
        public final Builder propertyReviewsGroupDeeplink(@NotNull List<String> propertyReviewsGroup) {
            Intrinsics.checkNotNullParameter(propertyReviewsGroup, "propertyReviewsGroup");
            this.propertyReviewsGroup = propertyReviewsGroup;
            return this;
        }

        @NotNull
        public final Builder propertyTypeGroupDeeplink(@NotNull List<String> propertyGroupType) {
            Intrinsics.checkNotNullParameter(propertyGroupType, "propertyGroupType");
            this.propertyGroupType = propertyGroupType;
            return this;
        }

        @NotNull
        public final Builder rewards(@NotNull List<String> rewards) {
            Intrinsics.checkNotNullParameter(rewards, "rewards");
            this.rewards = rewards;
            return this;
        }

        @NotNull
        public final Builder roomsSpacesGroupDeeplink(@NotNull List<String> roomsSpacesGroup) {
            Intrinsics.checkNotNullParameter(roomsSpacesGroup, "roomsSpacesGroup");
            this.roomsSpacesGroup = roomsSpacesGroup;
            return this;
        }

        @NotNull
        public final Builder safetyGroupDeeplink(@NotNull List<String> safetyGroup) {
            Intrinsics.checkNotNullParameter(safetyGroup, "safetyGroup");
            this.safetyGroup = safetyGroup;
            return this;
        }

        @NotNull
        public final Builder searchEngineMarketingCodeId(String value) {
            this.searchEngineMarketingCodeId = value;
            return this;
        }

        @NotNull
        public final Builder searchEngineMarketingDetail(String value) {
            this.searchEngineMarketingDetail = value;
            return this;
        }

        @NotNull
        public final Builder selection(@NotNull SelectedValueInput input) {
            List arrayList;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
            AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
            List<SelectedValueInput> listM146515a;
            Intrinsics.checkNotNullParameter(input, "input");
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = this.filterCriteriaInput;
            if (shoppingSearchCriteriaInput2 == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInput2.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null || (arrayList = CollectionsKt.m123358t1(listM146515a)) == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(input);
            AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(CollectionsKt.m123352q1(arrayList));
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput3 = this.filterCriteriaInput;
            if (shoppingSearchCriteriaInput3 == null || (shoppingSearchCriteriaInput = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput3, null, null, null, null, abstractC46506w0M146519c, 15, null)) == null) {
                shoppingSearchCriteriaInput = new ShoppingSearchCriteriaInput(null, null, null, null, abstractC46506w0M146519c, 15, null);
            }
            this.filterCriteriaInput = shoppingSearchCriteriaInput;
            return this;
        }

        @NotNull
        public final Builder shopWithPoints(boolean shopWithPoints) {
            this.shopWithPoints = shopWithPoints;
            return this;
        }

        @NotNull
        public final Builder showFilterNotificationDeeplink(boolean showFilterNotification) {
            this.showFilterNotification = showFilterNotification;
            return this;
        }

        @NotNull
        public final Builder sort(@NotNull String sort) {
            Intrinsics.checkNotNullParameter(sort, "sort");
            this.sort = sort;
            return this;
        }

        @NotNull
        public final Builder starRatingsDeeplink(@NotNull List<Integer> starRatings) {
            Intrinsics.checkNotNullParameter(starRatings, "starRatings");
            this.starRatings = starRatings;
            return this;
        }

        @NotNull
        public final Builder stayOptionsGroup(@NotNull String stayOptionsGroup) {
            Intrinsics.checkNotNullParameter(stayOptionsGroup, "stayOptionsGroup");
            this.stayOptionsGroup = stayOptionsGroup;
            return this;
        }

        @NotNull
        public final Builder trackingInfo(@NotNull TrackingInfo trackingInfo) {
            Intrinsics.checkNotNullParameter(trackingInfo, "trackingInfo");
            this.adTrackingInfo = trackingInfo;
            return this;
        }

        @NotNull
        public final Builder travelerType(@NotNull List<String> travelerType) {
            Intrinsics.checkNotNullParameter(travelerType, "travelerType");
            this.travelerType = travelerType;
            return this;
        }

        @NotNull
        public final Builder tripAdvisorMarketingDetails(String value) {
            this.tripAdvisorMarketingDetails = value;
            return this;
        }

        @NotNull
        public final Builder turnPriceAlerts(boolean shouldTurnOn) {
            this.turnPriceAlerts = Boolean.valueOf(shouldTurnOn);
            return this;
        }

        @NotNull
        public final Builder usBathroomCountGtDeeplink(@NotNull String usBathroomCountGt) {
            Intrinsics.checkNotNullParameter(usBathroomCountGt, "usBathroomCountGt");
            this.usBathroomCountGt = usBathroomCountGt;
            return this;
        }

        @NotNull
        public final Builder userSortDeeplink(BaseHotelFilterOptions.SortType userSort) {
            this.userSort = userSort;
            return this;
        }

        @NotNull
        public final Builder vipOnlyDeeplink(boolean vipOnly) {
            this.vipOnly = vipOnly;
            return this;
        }

        @NotNull
        public final Builder virtualTourGroupDeeplink(@NotNull List<String> virtualTourGroup) {
            Intrinsics.checkNotNullParameter(virtualTourGroup, "virtualTourGroup");
            this.virtualTourGroup = virtualTourGroup;
            return this;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @NotNull
        public HotelSearchParams build() throws IllegalArgumentException {
            checkValidDestination();
            SuggestionV4 destinationLocation = getDestinationLocation();
            Intrinsics.m123812g(destinationLocation);
            Integer num = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            boolean z14 = false;
            boolean z15 = false;
            HotelSearchParams hotelSearchParams = new HotelSearchParams(destinationLocation, getStartDate(), getEndDate(), getAdults(), getChildren(), this.shopWithPoints, this.multiRoomAdults, this.multiRoomChildren, num, str, str2, str3, str4, z14, z15, this.showCloseIconOnToolbar, this.heroImageId, 32512, null);
            hotelSearchParams.setForPackage(this.isPackage);
            hotelSearchParams.setFilterCriteria(this.filterCriteriaInput);
            hotelSearchParams.setFilterOptions(buildFilterOptions());
            hotelSearchParams.setMarketingChannelTypeCode(this.marketingChannelTypeCode);
            hotelSearchParams.setMetaDistributionPartnersDetails(this.metaDistributionPartnersDetails);
            hotelSearchParams.setTripAdvisorMarketingDetails(this.tripAdvisorMarketingDetails);
            hotelSearchParams.setSearchEngineMarketingCodeId(this.searchEngineMarketingCodeId);
            hotelSearchParams.setSearchEngineMarketingDetail(this.searchEngineMarketingDetail);
            hotelSearchParams.setDatelessSearchAllowed(this.isDatelessSearchAllowed);
            hotelSearchParams.setAdTrackingInfo(this.adTrackingInfo);
            hotelSearchParams.setIncludeSortAndFilterSignals(this.includeSortAndFilterSignals);
            hotelSearchParams.setHotelFlexibleSearchData(this.hotelFlexibleSearchData);
            hotelSearchParams.getSuggestion().groupId = this.groupId;
            hotelSearchParams.setShowFilterNotification(this.showFilterNotification);
            hotelSearchParams.setTurnPriceAlerts(this.turnPriceAlerts);
            return hotelSearchParams;
        }

        @Override // com.expedia.bookings.data.BaseSearchParams.Builder
        @NotNull
        public Builder destination(SuggestionV4 city) {
            setDestinationLocation(city != null ? city.copy() : null);
            return this;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ HotelSearchParams(com.expedia.bookings.data.SuggestionV4 r21, org.joda.time.LocalDate r22, org.joda.time.LocalDate r23, int r24, java.util.List r25, boolean r26, java.util.Map r27, java.util.Map r28, java.lang.Integer r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, boolean r34, boolean r35, boolean r36, java.lang.String r37, int r38, kotlin.jvm.internal.DefaultConstructorMarker r39) {
        /*
            r20 = this;
            r0 = r38
            r1 = r0 & 64
            if (r1 == 0) goto Lc
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r9 = r1
            goto Le
        Lc:
            r9 = r27
        Le:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L18
            java.util.Map r1 = kotlin.collections.C41077t.m123590j()
            r10 = r1
            goto L1a
        L18:
            r10 = r28
        L1a:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 0
            if (r1 == 0) goto L21
            r11 = r2
            goto L23
        L21:
            r11 = r29
        L23:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L29
            r12 = r2
            goto L2b
        L29:
            r12 = r30
        L2b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L31
            r13 = r2
            goto L33
        L31:
            r13 = r31
        L33:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L39
            r14 = r2
            goto L3b
        L39:
            r14 = r32
        L3b:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L41
            r15 = r2
            goto L43
        L41:
            r15 = r33
        L43:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            r3 = 0
            if (r1 == 0) goto L4b
            r16 = r3
            goto L4d
        L4b:
            r16 = r34
        L4d:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L54
            r17 = r3
            goto L56
        L54:
            r17 = r35
        L56:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L5f
            r18 = r3
            goto L61
        L5f:
            r18 = r36
        L61:
            r1 = 65536(0x10000, float:9.18355E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L77
            r19 = r2
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r2 = r20
            goto L87
        L77:
            r19 = r37
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
        L87:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.data.hotels.HotelSearchParams.<init>(com.expedia.bookings.data.SuggestionV4, org.joda.time.LocalDate, org.joda.time.LocalDate, int, java.util.List, boolean, java.util.Map, java.util.Map, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ HotelSearchParams copy$default(HotelSearchParams hotelSearchParams, SuggestionV4 suggestionV4, LocalDate localDate, LocalDate localDate2, String str, int i14, List list, boolean z14, Map map, Map map2, Integer num, boolean z15, boolean z16, HotelFilterOptions hotelFilterOptions, boolean z17, boolean z18, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, TrackingInfo trackingInfo, HotelFlexibleSearchData hotelFlexibleSearchData, int i15, String str2, int i16, Object obj) {
        String str3;
        int i17;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        SuggestionV4 suggestionV42 = (i16 & 1) != 0 ? hotelSearchParams.suggestion : suggestionV4;
        LocalDate localDate3 = (i16 & 2) != 0 ? hotelSearchParams.checkIn : localDate;
        LocalDate localDate4 = (i16 & 4) != 0 ? hotelSearchParams.checkOut : localDate2;
        String str4 = (i16 & 8) != 0 ? hotelSearchParams.heroImageId : str;
        int adults = (i16 & 16) != 0 ? hotelSearchParams.getAdults() : i14;
        List children = (i16 & 32) != 0 ? hotelSearchParams.getChildren() : list;
        boolean z19 = (i16 & 64) != 0 ? hotelSearchParams.shopWithPoints : z14;
        Map map3 = (i16 & 128) != 0 ? hotelSearchParams.multiRoomAdults : map;
        Map map4 = (i16 & 256) != 0 ? hotelSearchParams.multiRoomChildren : map2;
        Integer num2 = (i16 & 512) != 0 ? hotelSearchParams.marketingChannelTypeCode : num;
        boolean z24 = (i16 & 1024) != 0 ? hotelSearchParams.includeSortAndFilterSignals : z15;
        boolean z25 = (i16 & 2048) != 0 ? hotelSearchParams.forPackage : z16;
        HotelFilterOptions hotelFilterOptions2 = (i16 & 4096) != 0 ? hotelSearchParams.filterOptions : hotelFilterOptions;
        boolean z26 = (i16 & Segment.SIZE) != 0 ? hotelSearchParams.updateSearchDestination : z17;
        SuggestionV4 suggestionV43 = suggestionV42;
        boolean z27 = (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? hotelSearchParams.isDatelessSearchAllowed : z18;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = (i16 & 32768) != 0 ? hotelSearchParams.filterCriteria : shoppingSearchCriteriaInput;
        TrackingInfo trackingInfo2 = (i16 & 65536) != 0 ? hotelSearchParams.adTrackingInfo : trackingInfo;
        HotelFlexibleSearchData hotelFlexibleSearchData2 = (i16 & 131072) != 0 ? hotelSearchParams.hotelFlexibleSearchData : hotelFlexibleSearchData;
        int i18 = (i16 & 262144) != 0 ? hotelSearchParams.startIndex : i15;
        if ((i16 & 524288) != 0) {
            i17 = i18;
            str3 = hotelSearchParams.searchId;
        } else {
            str3 = str2;
            i17 = i18;
        }
        return hotelSearchParams.copy(suggestionV43, localDate3, localDate4, str4, adults, children, z19, map3, map4, num2, z24, z25, hotelFilterOptions2, z26, z27, shoppingSearchCriteriaInput2, trackingInfo2, hotelFlexibleSearchData2, i17, str3);
    }

    public final void clearPinnedHotelId() {
        this.suggestion.hotelId = null;
    }

    @NotNull
    public final HotelSearchParams copy(@NotNull SuggestionV4 suggestion, LocalDate checkIn, LocalDate checkOut, String heroImageId, int adults, @NotNull List<Integer> children, boolean shopWithPoints, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren, Integer marketingChannelTypeCode, boolean includeSortAndFilterSignals, boolean forPackage, HotelFilterOptions filterOptions, boolean updateSearchDestination, boolean isDatelessSearchAllowed, ShoppingSearchCriteriaInput filterCriteria, TrackingInfo adTrackingInfo, HotelFlexibleSearchData hotelFlexibleSearchData, int startIndex, String searchId) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        HotelSearchParams hotelSearchParams = new HotelSearchParams(suggestion, checkIn, checkOut, adults, children, shopWithPoints, multiRoomAdults, multiRoomChildren, marketingChannelTypeCode, null, null, null, null, includeSortAndFilterSignals, false, false, heroImageId, 56832, null);
        hotelSearchParams.forPackage = forPackage;
        hotelSearchParams.filterOptions = filterOptions;
        hotelSearchParams.updateSearchDestination = updateSearchDestination;
        hotelSearchParams.isDatelessSearchAllowed = isDatelessSearchAllowed;
        hotelSearchParams.filterCriteria = filterCriteria;
        hotelSearchParams.adTrackingInfo = adTrackingInfo;
        hotelSearchParams.hotelFlexibleSearchData = hotelFlexibleSearchData;
        hotelSearchParams.startIndex = startIndex;
        hotelSearchParams.searchId = searchId;
        return hotelSearchParams;
    }

    public final boolean equalIgnoringFilter(HotelSearchParams other) {
        return other != null && Intrinsics.m123810e(this.suggestion, other.suggestion) && Intrinsics.m123810e(this.checkIn, other.checkIn) && Intrinsics.m123810e(this.checkOut, other.checkOut) && getAdults() == other.getAdults() && Intrinsics.m123810e(getChildren(), other.getChildren()) && this.shopWithPoints == other.shopWithPoints && Intrinsics.m123810e(this.multiRoomAdults, other.multiRoomAdults) && Intrinsics.m123810e(this.multiRoomChildren, other.multiRoomChildren) && Intrinsics.m123810e(this.filterCriteria, other.filterCriteria);
    }

    public final TrackingInfo getAdTrackingInfo() {
        return this.adTrackingInfo;
    }

    public final LocalDate getCheckIn() {
        return this.checkIn;
    }

    public final LocalDate getCheckOut() {
        return this.checkOut;
    }

    public final ShoppingSearchCriteriaInput getFilterCriteria() {
        return this.filterCriteria;
    }

    public final HotelFilterOptions getFilterOptions() {
        return this.filterOptions;
    }

    public final boolean getForPackage() {
        return this.forPackage;
    }

    @NotNull
    public final String getGuestString() {
        return this.guestString;
    }

    public final String getHeroImageId() {
        return this.heroImageId;
    }

    public final HotelFlexibleSearchData getHotelFlexibleSearchData() {
        return this.hotelFlexibleSearchData;
    }

    public final boolean getIncludeSortAndFilterSignals() {
        return this.includeSortAndFilterSignals;
    }

    public final Integer getMarketingChannelTypeCode() {
        return this.marketingChannelTypeCode;
    }

    public final String getMetaDistributionPartnersDetails() {
        return this.metaDistributionPartnersDetails;
    }

    @NotNull
    public final Map<Integer, Integer> getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getMultiRoomChildren() {
        return this.multiRoomChildren;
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

    public final boolean getShopWithPoints() {
        return this.shopWithPoints;
    }

    public final boolean getShowCloseIconOnToolbar() {
        return this.showCloseIconOnToolbar;
    }

    public final boolean getShowFilterNotification() {
        return this.showFilterNotification;
    }

    @NotNull
    public final BaseHotelFilterOptions.SortType getSortOrder() {
        HotelFilterOptions hotelFilterOptions = this.filterOptions;
        if ((hotelFilterOptions != null ? hotelFilterOptions.getUserSort() : null) == null) {
            return this.suggestion.isCurrentLocationSearch() ? BaseHotelFilterOptions.SortType.DISTANCE : BaseHotelFilterOptions.SortType.EXPERT_PICKS;
        }
        HotelFilterOptions hotelFilterOptions2 = this.filterOptions;
        BaseHotelFilterOptions.SortType userSort = hotelFilterOptions2 != null ? hotelFilterOptions2.getUserSort() : null;
        Intrinsics.m123812g(userSort);
        return userSort;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    @NotNull
    public final SuggestionV4 getSuggestion() {
        return this.suggestion;
    }

    public final String getTripAdvisorMarketingDetails() {
        return this.tripAdvisorMarketingDetails;
    }

    public final Boolean getTurnPriceAlerts() {
        return this.turnPriceAlerts;
    }

    public final boolean getUpdateSearchDestination() {
        return this.updateSearchDestination;
    }

    public final boolean isDatelessSearch() {
        return this.checkIn == null && this.checkOut == null;
    }

    /* renamed from: isDatelessSearchAllowed, reason: from getter */
    public final boolean getIsDatelessSearchAllowed() {
        return this.isDatelessSearchAllowed;
    }

    public final boolean isExactSearch() {
        String selectedFlexibleValue;
        HotelFlexibleSearchData hotelFlexibleSearchData = this.hotelFlexibleSearchData;
        return hotelFlexibleSearchData == null || (selectedFlexibleValue = hotelFlexibleSearchData.getSelectedFlexibleValue()) == null || StringsKt.m130339n0(selectedFlexibleValue) || Intrinsics.m123810e(selectedFlexibleValue, "0_DAY");
    }

    public final boolean isUpdatedWith(@NotNull HotelSearchParams newParams) {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        if (!Intrinsics.m123810e(this.checkIn, newParams.checkIn) || !Intrinsics.m123810e(this.checkOut, newParams.checkOut)) {
            return true;
        }
        Map<Integer, ? extends List<Integer>> map = this.multiRoomChildren;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, ? extends List<Integer>> entry : map.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map<Integer, ? extends List<Integer>> map2 = newParams.multiRoomChildren;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<Integer, ? extends List<Integer>> entry2 : map2.entrySet()) {
            if (!entry2.getValue().isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (!Intrinsics.m123810e(linkedHashMap, linkedHashMap2) || !Intrinsics.m123810e(this.multiRoomAdults, newParams.multiRoomAdults) || this.shopWithPoints != newParams.shopWithPoints) {
            return true;
        }
        HotelFilterOptions hotelFilterOptions = this.filterOptions;
        List<String> houseRulesGroup = hotelFilterOptions != null ? hotelFilterOptions.getHouseRulesGroup() : null;
        HotelFilterOptions hotelFilterOptions2 = newParams.filterOptions;
        return (Intrinsics.m123810e(houseRulesGroup, hotelFilterOptions2 != null ? hotelFilterOptions2.getHouseRulesGroup() : null) && Intrinsics.m123810e(this.filterCriteria, newParams.filterCriteria)) ? false : true;
    }

    public final void setAdTrackingInfo(TrackingInfo trackingInfo) {
        this.adTrackingInfo = trackingInfo;
    }

    public final void setCheckIn(LocalDate localDate) {
        this.checkIn = localDate;
    }

    public final void setCheckOut(LocalDate localDate) {
        this.checkOut = localDate;
    }

    public final void setDatelessSearchAllowed(boolean z14) {
        this.isDatelessSearchAllowed = z14;
    }

    public final void setFilterCriteria(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        this.filterCriteria = shoppingSearchCriteriaInput;
    }

    public final void setFilterOptions(HotelFilterOptions hotelFilterOptions) {
        this.filterOptions = hotelFilterOptions;
    }

    public final void setForPackage(boolean z14) {
        this.forPackage = z14;
    }

    public final void setHeroImageId(String str) {
        this.heroImageId = str;
    }

    public final void setHotelFlexibleSearchData(HotelFlexibleSearchData hotelFlexibleSearchData) {
        this.hotelFlexibleSearchData = hotelFlexibleSearchData;
    }

    public final void setIncludeSortAndFilterSignals(boolean z14) {
        this.includeSortAndFilterSignals = z14;
    }

    public final void setMarketingChannelTypeCode(Integer num) {
        this.marketingChannelTypeCode = num;
    }

    public final void setMetaDistributionPartnersDetails(String str) {
        this.metaDistributionPartnersDetails = str;
    }

    public final void setMultiRoomAdults(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiRoomAdults = map;
    }

    public final void setMultiRoomChildren(@NotNull Map<Integer, ? extends List<Integer>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiRoomChildren = map;
    }

    public final void setSearchEngineMarketingCodeId(String str) {
        this.searchEngineMarketingCodeId = str;
    }

    public final void setSearchEngineMarketingDetail(String str) {
        this.searchEngineMarketingDetail = str;
    }

    public final void setSearchId(String str) {
        this.searchId = str;
    }

    public final void setShopWithPoints(boolean z14) {
        this.shopWithPoints = z14;
    }

    public final void setShowCloseIconOnToolbar(boolean z14) {
        this.showCloseIconOnToolbar = z14;
    }

    public final void setShowFilterNotification(boolean z14) {
        this.showFilterNotification = z14;
    }

    public final void setStartIndex(int i14) {
        this.startIndex = i14;
    }

    public final void setSuggestion(@NotNull SuggestionV4 suggestionV4) {
        Intrinsics.checkNotNullParameter(suggestionV4, "<set-?>");
        this.suggestion = suggestionV4;
    }

    public final void setSuggestionGaiaId(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.suggestion.gaiaId = id4;
    }

    public final void setTripAdvisorMarketingDetails(String str) {
        this.tripAdvisorMarketingDetails = str;
    }

    public final void setTurnPriceAlerts(Boolean bool) {
        this.turnPriceAlerts = bool;
    }

    public final void setUpdateSearchDestination(boolean z14) {
        this.updateSearchDestination = z14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelSearchParams(@NotNull SuggestionV4 suggestion, LocalDate localDate, LocalDate localDate2, int i14, @NotNull List<Integer> children, boolean z14, @NotNull Map<Integer, Integer> multiRoomAdults, @NotNull Map<Integer, ? extends List<Integer>> multiRoomChildren, Integer num, String str, String str2, String str3, String str4, boolean z15, boolean z16, boolean z17, String str5) {
        super(suggestion, null, i14, children, localDate, localDate2);
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(multiRoomAdults, "multiRoomAdults");
        Intrinsics.checkNotNullParameter(multiRoomChildren, "multiRoomChildren");
        this.suggestion = suggestion;
        this.checkIn = localDate;
        this.checkOut = localDate2;
        this.shopWithPoints = z14;
        this.multiRoomAdults = multiRoomAdults;
        this.multiRoomChildren = multiRoomChildren;
        this.marketingChannelTypeCode = num;
        this.metaDistributionPartnersDetails = str;
        this.tripAdvisorMarketingDetails = str2;
        this.searchEngineMarketingCodeId = str3;
        this.searchEngineMarketingDetail = str4;
        this.includeSortAndFilterSignals = z15;
        this.showFilterNotification = z16;
        this.showCloseIconOnToolbar = z17;
        this.heroImageId = str5;
        this.guestString = CollectionsKt.m123302E0(CollectionsKt.m123319V0(C41062e.m123518e(Integer.valueOf(i14)), children), ",", null, null, 0, null, null, 62, null);
    }
}
