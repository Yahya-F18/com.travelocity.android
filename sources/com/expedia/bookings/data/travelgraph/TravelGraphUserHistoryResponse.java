package com.expedia.bookings.data.travelgraph;

import com.expedia.bookings.data.travelgraph.TravelGraphHotelSearchInfo;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.p063eg.clickstream.serde.Key;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41067j;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphUserHistoryResponse.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004&'()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0012J\u0014\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0011J\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0011H\u0002J\u0018\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "", "<init>", "()V", Key.METADATA, "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphMetadata;", "getMetadata", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphMetadata;", "setMetadata", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphMetadata;)V", GrowthMobileProviderImpl.MESSAGE, "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "results", "", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResult;", "getResults", "()Ljava/util/List;", "setResults", "(Ljava/util/List;)V", "getSearchHistoryResultFor", "travelGraphLOB", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemLOB;", "getSearchHistoryDetailResultFor", "getCombinedHotelSearchHistoryResult", "filterOutItemMatchWithUpcomingTrip", "", "upcomingTripInfoList", "Lcom/expedia/bookings/data/travelgraph/UpcomingTripInfo;", "travelGraphItemMatchAnyTripInfo", "", "travelGraphItem", "Lcom/expedia/bookings/data/travelgraph/TravelGraphItem;", "travelGraphItemContainRegionId", "regionId", "TravelGraphMetadata", "TravelGraphUserContext", "TravelGraphItemLOB", "TravelGraphItemType", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TravelGraphUserHistoryResponse {
    private String message;
    private TravelGraphMetadata metadata;

    @NotNull
    private List<TravelGraphUserHistoryResult> results = C41063f.m123527n();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TravelGraphUserHistoryResponse.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemLOB;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphItemLOB {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TravelGraphItemLOB[] $VALUES;
        public static final TravelGraphItemLOB HOTEL = new TravelGraphItemLOB("HOTEL", 0);
        public static final TravelGraphItemLOB FLIGHT = new TravelGraphItemLOB(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 1);

        private static final /* synthetic */ TravelGraphItemLOB[] $values() {
            return new TravelGraphItemLOB[]{HOTEL, FLIGHT};
        }

        static {
            TravelGraphItemLOB[] travelGraphItemLOBArr$values = $values();
            $VALUES = travelGraphItemLOBArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(travelGraphItemLOBArr$values);
        }

        private TravelGraphItemLOB(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<TravelGraphItemLOB> getEntries() {
            return $ENTRIES;
        }

        public static TravelGraphItemLOB valueOf(String str) {
            return (TravelGraphItemLOB) Enum.valueOf(TravelGraphItemLOB.class, str);
        }

        public static TravelGraphItemLOB[] values() {
            return (TravelGraphItemLOB[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TravelGraphUserHistoryResponse.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphItemType;", "", "<init>", "(Ljava/lang/String;I)V", "SEARCH", "DETAIL", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphItemType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TravelGraphItemType[] $VALUES;
        public static final TravelGraphItemType SEARCH = new TravelGraphItemType("SEARCH", 0);
        public static final TravelGraphItemType DETAIL = new TravelGraphItemType("DETAIL", 1);

        private static final /* synthetic */ TravelGraphItemType[] $values() {
            return new TravelGraphItemType[]{SEARCH, DETAIL};
        }

        static {
            TravelGraphItemType[] travelGraphItemTypeArr$values = $values();
            $VALUES = travelGraphItemTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(travelGraphItemTypeArr$values);
        }

        private TravelGraphItemType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<TravelGraphItemType> getEntries() {
            return $ENTRIES;
        }

        public static TravelGraphItemType valueOf(String str) {
            return (TravelGraphItemType) Enum.valueOf(TravelGraphItemType.class, str);
        }

        public static TravelGraphItemType[] values() {
            return (TravelGraphItemType[]) $VALUES.clone();
        }
    }

    /* compiled from: TravelGraphUserHistoryResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphMetadata;", "", "<init>", "()V", "transactionGUID", "", "getTransactionGUID", "()Ljava/lang/String;", "setTransactionGUID", "(Ljava/lang/String;)V", "userContext", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphUserContext;", "getUserContext", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphUserContext;", "setUserContext", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphUserContext;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphMetadata {
        private String transactionGUID;
        private TravelGraphUserContext userContext;

        public final String getTransactionGUID() {
            return this.transactionGUID;
        }

        public final TravelGraphUserContext getUserContext() {
            return this.userContext;
        }

        public final void setTransactionGUID(String str) {
            this.transactionGUID = str;
        }

        public final void setUserContext(TravelGraphUserContext travelGraphUserContext) {
            this.userContext = travelGraphUserContext;
        }
    }

    /* compiled from: TravelGraphUserHistoryResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse$TravelGraphUserContext;", "", "<init>", "()V", "expUserId", "", "getExpUserId", "()Ljava/lang/String;", "setExpUserId", "(Ljava/lang/String;)V", "guid", "getGuid", "setGuid", "siteId", "getSiteId", "setSiteId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGraphUserContext {
        private String expUserId;
        private String guid;
        private String siteId;

        public final String getExpUserId() {
            return this.expUserId;
        }

        public final String getGuid() {
            return this.guid;
        }

        public final String getSiteId() {
            return this.siteId;
        }

        public final void setExpUserId(String str) {
            this.expUserId = str;
        }

        public final void setGuid(String str) {
            this.guid = str;
        }

        public final void setSiteId(String str) {
            this.siteId = str;
        }
    }

    private final boolean travelGraphItemContainRegionId(TravelGraphItem travelGraphItem, String regionId) {
        List<TravelGraphHotelSearchInfo.TravelGraphSearchRegion> allRegions;
        TravelGraphHotelSearchInfo.TravelGraphSearchRegion searchRegion;
        TravelGraphHotelSearchInfo searchInfo = travelGraphItem.getSearchInfo();
        if (Intrinsics.m123810e(regionId, (searchInfo == null || (searchRegion = searchInfo.getSearchRegion()) == null) ? null : searchRegion.getId())) {
            return true;
        }
        TravelGraphHotelSearchInfo searchInfo2 = travelGraphItem.getSearchInfo();
        if (searchInfo2 == null || (allRegions = searchInfo2.getAllRegions()) == null) {
            return false;
        }
        List<TravelGraphHotelSearchInfo.TravelGraphSearchRegion> list = allRegions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(regionId, ((TravelGraphHotelSearchInfo.TravelGraphSearchRegion) it.next()).getId())) {
                return true;
            }
        }
        return false;
    }

    private final boolean travelGraphItemMatchAnyTripInfo(TravelGraphItem travelGraphItem, List<UpcomingTripInfo> upcomingTripInfoList) {
        List<UpcomingTripInfo> list = upcomingTripInfoList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (UpcomingTripInfo upcomingTripInfo : list) {
            if (travelGraphItemContainRegionId(travelGraphItem, upcomingTripInfo.getGaiaId()) && Intrinsics.m123810e(upcomingTripInfo.getStartDate().toLocalDate(), travelGraphItem.getStartLocalDate()) && Intrinsics.m123810e(upcomingTripInfo.getEndDate().toLocalDate(), travelGraphItem.getEndLocalDate())) {
                return true;
            }
        }
        return false;
    }

    public final void filterOutItemMatchWithUpcomingTrip(@NotNull List<UpcomingTripInfo> upcomingTripInfoList) {
        Intrinsics.checkNotNullParameter(upcomingTripInfoList, "upcomingTripInfoList");
        if (upcomingTripInfoList.isEmpty()) {
            return;
        }
        for (TravelGraphUserHistoryResult travelGraphUserHistoryResult : this.results) {
            List<TravelGraphItem> items = travelGraphUserHistoryResult.getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (!travelGraphItemMatchAnyTripInfo((TravelGraphItem) obj, upcomingTripInfoList)) {
                    arrayList.add(obj);
                }
            }
            travelGraphUserHistoryResult.setItems(arrayList);
        }
    }

    @NotNull
    public final TravelGraphUserHistoryResult getCombinedHotelSearchHistoryResult() {
        TravelGraphItemLOB travelGraphItemLOB = TravelGraphItemLOB.HOTEL;
        TravelGraphUserHistoryResult searchHistoryDetailResultFor = getSearchHistoryDetailResultFor(travelGraphItemLOB);
        TravelGraphUserHistoryResult searchHistoryResultFor = getSearchHistoryResultFor(travelGraphItemLOB);
        TravelGraphUserHistoryResult travelGraphUserHistoryResult = new TravelGraphUserHistoryResult();
        travelGraphUserHistoryResult.setProduct(travelGraphItemLOB);
        ArrayList arrayList = new ArrayList();
        if (searchHistoryDetailResultFor != null) {
            arrayList.addAll(searchHistoryDetailResultFor.getItems());
        }
        if (searchHistoryResultFor != null) {
            arrayList.addAll(searchHistoryResultFor.getItems());
            if (arrayList.size() > 1) {
                C41067j.m123543D(arrayList, new Comparator() { // from class: com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse$getCombinedHotelSearchHistoryResult$$inlined$sortByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t14, T t15) {
                        return C20691b.m60631d(((TravelGraphItem) t15).getLastViewedDateUTCTimestamp(), ((TravelGraphItem) t14).getLastViewedDateUTCTimestamp());
                    }
                });
            }
        }
        travelGraphUserHistoryResult.setItems(arrayList);
        return travelGraphUserHistoryResult;
    }

    public final String getMessage() {
        return this.message;
    }

    public final TravelGraphMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final List<TravelGraphUserHistoryResult> getResults() {
        return this.results;
    }

    public final TravelGraphUserHistoryResult getSearchHistoryDetailResultFor(@NotNull TravelGraphItemLOB travelGraphLOB) {
        Object next;
        Intrinsics.checkNotNullParameter(travelGraphLOB, "travelGraphLOB");
        Iterator<T> it = this.results.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TravelGraphUserHistoryResult travelGraphUserHistoryResult = (TravelGraphUserHistoryResult) next;
            if (travelGraphUserHistoryResult.getProduct() == travelGraphLOB && travelGraphUserHistoryResult.getAction() == TravelGraphItemType.DETAIL) {
                break;
            }
        }
        return (TravelGraphUserHistoryResult) next;
    }

    public final TravelGraphUserHistoryResult getSearchHistoryResultFor(@NotNull TravelGraphItemLOB travelGraphLOB) {
        Object next;
        Intrinsics.checkNotNullParameter(travelGraphLOB, "travelGraphLOB");
        Iterator<T> it = this.results.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TravelGraphUserHistoryResult travelGraphUserHistoryResult = (TravelGraphUserHistoryResult) next;
            if (travelGraphUserHistoryResult.getProduct() == travelGraphLOB && travelGraphUserHistoryResult.getAction() == TravelGraphItemType.SEARCH) {
                break;
            }
        }
        return (TravelGraphUserHistoryResult) next;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMetadata(TravelGraphMetadata travelGraphMetadata) {
        this.metadata = travelGraphMetadata;
    }

    public final void setResults(@NotNull List<TravelGraphUserHistoryResult> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.results = list;
    }
}
