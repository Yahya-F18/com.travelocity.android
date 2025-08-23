package com.expedia.bookings.extensions;

import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.data.travelgraph.TravelGraphHotelSearchInfo;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphRoomListExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0002¨\u0006\u000e"}, m122960d2 = {"totalTravelers", "", "", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphHotelRoom;", "totalAdults", "travelersInFirstRoom", "adultsInFirstRoom", "childrenInFirstRoom", "totalChildren", "combinedChildList", "toTravelerParams", "Lcom/expedia/bookings/data/TravelerParams;", "roomToTravelerParams", PlaceTypes.ROOM, "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TravelGraphRoomListExtensionsKt {
    public static final int adultsInFirstRoom(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants;
        Intrinsics.checkNotNullParameter(list, "<this>");
        TravelGraphHotelSearchInfo.TravelGraphHotelRoom travelGraphHotelRoom = (TravelGraphHotelSearchInfo.TravelGraphHotelRoom) CollectionsKt.firstOrNull(list);
        if (travelGraphHotelRoom == null || (roomOccupants = travelGraphHotelRoom.getRoomOccupants()) == null) {
            return 1;
        }
        return roomOccupants.getNumberOfAdults();
    }

    @NotNull
    public static final List<Integer> childrenInFirstRoom(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants;
        List<Integer> agesOfChildren;
        Intrinsics.checkNotNullParameter(list, "<this>");
        TravelGraphHotelSearchInfo.TravelGraphHotelRoom travelGraphHotelRoom = (TravelGraphHotelSearchInfo.TravelGraphHotelRoom) CollectionsKt.firstOrNull(list);
        return (travelGraphHotelRoom == null || (roomOccupants = travelGraphHotelRoom.getRoomOccupants()) == null || (agesOfChildren = roomOccupants.getAgesOfChildren()) == null) ? C41063f.m123527n() : agesOfChildren;
    }

    @NotNull
    public static final List<Integer> combinedChildList(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        List<Integer> listM123527n;
        Intrinsics.checkNotNullParameter(list, "<this>");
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

    private static final TravelerParams roomToTravelerParams(TravelGraphHotelSearchInfo.TravelGraphHotelRoom travelGraphHotelRoom) {
        List<Integer> listM123527n;
        TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants = travelGraphHotelRoom.getRoomOccupants();
        int numberOfAdults = roomOccupants != null ? roomOccupants.getNumberOfAdults() : 1;
        TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants2 = travelGraphHotelRoom.getRoomOccupants();
        if (roomOccupants2 == null || (listM123527n = roomOccupants2.getAgesOfChildren()) == null) {
            listM123527n = C41063f.m123527n();
        }
        return new TravelerParams(numberOfAdults, listM123527n, C41063f.m123527n(), C41063f.m123527n());
    }

    @NotNull
    public static final List<TravelerParams> toTravelerParams(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(roomToTravelerParams((TravelGraphHotelSearchInfo.TravelGraphHotelRoom) it.next()));
        }
        return arrayList;
    }

    public static final int totalAdults(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        int numberOfAdults = 0;
        while (it.hasNext()) {
            TravelGraphHotelSearchInfo.TravelGraphTravelerDetails roomOccupants = ((TravelGraphHotelSearchInfo.TravelGraphHotelRoom) it.next()).getRoomOccupants();
            numberOfAdults += roomOccupants != null ? roomOccupants.getNumberOfAdults() : 0;
        }
        if (numberOfAdults < 1) {
            return 1;
        }
        return numberOfAdults;
    }

    public static final int totalChildren(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return combinedChildList(list).size();
    }

    public static final int totalTravelers(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return totalAdults(list) + totalChildren(list);
    }

    public static final int travelersInFirstRoom(@NotNull List<TravelGraphHotelSearchInfo.TravelGraphHotelRoom> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return adultsInFirstRoom(list) + childrenInFirstRoom(list).size();
    }
}
