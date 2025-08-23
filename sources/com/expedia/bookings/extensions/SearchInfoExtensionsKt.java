package com.expedia.bookings.extensions;

import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.travelgraph.SearchInfo;
import com.expedia.bookings.data.travelgraph.TravelGraphHotelSearchInfo;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: SearchInfoExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\b"}, m122960d2 = {"toHotelSearchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "hotelId", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SearchInfoExtensionsKt {
    @NotNull
    public static final HotelSearchParams toHotelSearchParams(@NotNull SearchInfo searchInfo, String str) {
        Intrinsics.checkNotNullParameter(searchInfo, "<this>");
        return toHotelSearchParams(searchInfo, searchInfo.getStartDate(), searchInfo.getEndDate(), str);
    }

    @NotNull
    public static final HotelSearchParams toHotelSearchParams(@NotNull SearchInfo searchInfo, @NotNull LocalDate startDate, @NotNull LocalDate endDate, String str) {
        List<Integer> listM123527n;
        List<Integer> listM123527n2;
        TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants;
        TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants2;
        Intrinsics.checkNotNullParameter(searchInfo, "<this>");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        TravelGraphHotelSearchInfo.TravelGraphHotelRoom travelGraphHotelRoom = (TravelGraphHotelSearchInfo.TravelGraphHotelRoom) CollectionsKt.firstOrNull(searchInfo.getRooms());
        int numberOfAdults = (travelGraphHotelRoom == null || (roomOccupants2 = travelGraphHotelRoom.getRoomOccupants()) == null) ? 1 : roomOccupants2.getNumberOfAdults();
        TravelGraphHotelSearchInfo.TravelGraphHotelRoom travelGraphHotelRoom2 = (TravelGraphHotelSearchInfo.TravelGraphHotelRoom) CollectionsKt.firstOrNull(searchInfo.getRooms());
        if (travelGraphHotelRoom2 == null || (roomOccupants = travelGraphHotelRoom2.getRoomOccupants()) == null || (listM123527n = roomOccupants.getAgesOfChildren()) == null) {
            listM123527n = C41063f.m123527n();
        }
        List<Integer> list = listM123527n;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (searchInfo.getRooms().size() > 1) {
            int i14 = 0;
            for (Object obj : searchInfo.getRooms()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                TravelGraphHotelSearchInfo.TravelGraphHotelRoom travelGraphHotelRoom3 = (TravelGraphHotelSearchInfo.TravelGraphHotelRoom) obj;
                Integer numValueOf = Integer.valueOf(i15);
                TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants3 = travelGraphHotelRoom3.getRoomOccupants();
                linkedHashMap.put(numValueOf, Integer.valueOf(roomOccupants3 != null ? roomOccupants3.getNumberOfAdults() : 1));
                Integer numValueOf2 = Integer.valueOf(i15);
                TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants4 = travelGraphHotelRoom3.getRoomOccupants();
                if (roomOccupants4 == null || (listM123527n2 = roomOccupants4.getAgesOfChildren()) == null) {
                    listM123527n2 = C41063f.m123527n();
                }
                linkedHashMap2.put(numValueOf2, listM123527n2);
                i14 = i15;
            }
        }
        searchInfo.getDestination().hotelId = str;
        return new HotelSearchParams(searchInfo.getDestination(), startDate, endDate, numberOfAdults, list, false, linkedHashMap, linkedHashMap2, null, null, null, null, null, false, false, false, null, 130816, null);
    }
}
