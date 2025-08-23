package com.expedia.bookings.data.travelgraph;

import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.travelgraph.TravelGraphHotelSearchInfo;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.Days;
import org.joda.time.LocalDate;

/* compiled from: SearchInfo.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001(BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010!\u001a\u00020\u000fJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u000fJ\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "", "destination", "Lcom/expedia/bookings/data/SuggestionV4;", "startDate", "Lorg/joda/time/LocalDate;", "endDate", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphHotelRoom;", "hotelInfo", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;", "rating", "", "numOfReview", "", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Ljava/util/List;Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;Ljava/lang/Double;Ljava/lang/Integer;)V", "getDestination", "()Lcom/expedia/bookings/data/SuggestionV4;", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "getRooms", "()Ljava/util/List;", "getHotelInfo", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;", "getRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getNumOfReview", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "totalStay", "isValid", "", "regionNameToDisplay", "", "totalAdults", "agesOfChildren", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SearchInfo {

    @NotNull
    private final SuggestionV4 destination;

    @NotNull
    private final LocalDate endDate;
    private final TravelGraphHotelInfo hotelInfo;
    private final Integer numOfReview;
    private final Double rating;

    @NotNull
    private final List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> rooms;

    @NotNull
    private final LocalDate startDate;

    /* compiled from: SearchInfo.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\t\u001a\u00020\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0015\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/SearchInfo$Builder;", "", "<init>", "()V", "destination", "Lcom/expedia/bookings/data/SuggestionV4;", "startDate", "Lorg/joda/time/LocalDate;", "endDate", ShareLogConstants.ROOMS, "", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphHotelRoom;", "hotelInfo", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;", "rating", "", "Ljava/lang/Double;", "numOfReview", "", "Ljava/lang/Integer;", "location", "date", "(Ljava/lang/Double;)Lcom/expedia/bookings/data/travelgraph/SearchInfo$Builder;", "(Ljava/lang/Integer;)Lcom/expedia/bookings/data/travelgraph/SearchInfo$Builder;", "build", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        private SuggestionV4 destination;
        private LocalDate endDate;
        private TravelGraphHotelInfo hotelInfo;
        private LocalDate startDate;

        @NotNull
        private List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> rooms = C41063f.m123527n();
        private Double rating = Double.valueOf(MapConstants.DEFAULT_COORDINATE);
        private Integer numOfReview = 0;

        public final SearchInfo build() {
            LocalDate localDate;
            LocalDate localDate2;
            SuggestionV4 suggestionV4 = this.destination;
            if (suggestionV4 == null || (localDate = this.startDate) == null || (localDate2 = this.endDate) == null) {
                return null;
            }
            return new SearchInfo(suggestionV4, localDate, localDate2, this.rooms, this.hotelInfo, this.rating, this.numOfReview);
        }

        @NotNull
        public final Builder destination(SuggestionV4 location) {
            this.destination = location != null ? location.copy() : null;
            return this;
        }

        @NotNull
        public final Builder endDate(LocalDate date) {
            this.endDate = date;
            return this;
        }

        @NotNull
        public final Builder hotelInfo(TravelGraphHotelInfo hotelInfo) {
            this.hotelInfo = hotelInfo;
            return this;
        }

        @NotNull
        public final Builder numOfReview(Integer numOfReview) {
            this.numOfReview = numOfReview;
            return this;
        }

        @NotNull
        public final Builder rating(Double rating) {
            this.rating = rating;
            return this;
        }

        @NotNull
        public final Builder rooms(List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> rooms) {
            if (rooms == null) {
                rooms = C41063f.m123527n();
            }
            this.rooms = rooms;
            return this;
        }

        @NotNull
        public final Builder startDate(LocalDate date) {
            this.startDate = date;
            return this;
        }
    }

    public SearchInfo(@NotNull SuggestionV4 destination, @NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> rooms, TravelGraphHotelInfo travelGraphHotelInfo, Double d14, Integer num) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rooms = rooms;
        this.hotelInfo = travelGraphHotelInfo;
        this.rating = d14;
        this.numOfReview = num;
    }

    @NotNull
    public final List<Integer> agesOfChildren() {
        List<Integer> listM123527n;
        List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list = this.rooms;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants = ((TravelGraphHotelSearchInfo.TravelGraphHotelRoom) it.next()).getRoomOccupants();
            if (roomOccupants == null || (listM123527n = roomOccupants.getAgesOfChildren()) == null) {
                listM123527n = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, listM123527n);
        }
        return arrayList;
    }

    @NotNull
    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    @NotNull
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final TravelGraphHotelInfo getHotelInfo() {
        return this.hotelInfo;
    }

    public final Integer getNumOfReview() {
        return this.numOfReview;
    }

    public final Double getRating() {
        return this.rating;
    }

    @NotNull
    public final List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> getRooms() {
        return this.rooms;
    }

    @NotNull
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public final boolean isValid() {
        String str;
        String str2;
        LocalDate localDateNow = LocalDate.now(DateTimeZone.UTC);
        return (this.startDate.isBefore(localDateNow) || this.endDate.isBefore(localDateNow) || this.endDate.isBefore(this.startDate) || (str = this.destination.regionNames.displayName) == null || str.length() == 0 || (str2 = this.destination.regionNames.shortName) == null || str2.length() == 0) ? false : true;
    }

    @NotNull
    public final String regionNameToDisplay() {
        String regionNameToDisplay;
        SuggestionV4.RegionNames regionNames = this.destination.regionNames;
        return (regionNames == null || (regionNameToDisplay = regionNames.getRegionNameToDisplay()) == null) ? "" : regionNameToDisplay;
    }

    public final int totalAdults() {
        Iterator<T> it = this.rooms.iterator();
        int numberOfAdults = 0;
        while (it.hasNext()) {
            TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants = ((TravelGraphHotelSearchInfo.TravelGraphHotelRoom) it.next()).getRoomOccupants();
            numberOfAdults += roomOccupants != null ? roomOccupants.getNumberOfAdults() : 0;
        }
        return numberOfAdults;
    }

    public final int totalStay() {
        return Days.daysBetween(this.startDate, this.endDate).getDays();
    }

    public /* synthetic */ SearchInfo(SuggestionV4 suggestionV4, LocalDate localDate, LocalDate localDate2, List list, TravelGraphHotelInfo travelGraphHotelInfo, Double d14, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(suggestionV4, localDate, localDate2, (i14 & 8) != 0 ? C41063f.m123527n() : list, travelGraphHotelInfo, d14, num);
    }
}
