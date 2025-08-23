package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelTravelerParamsUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0010\u0010\u0005\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0010\u0010\u0006\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\"\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\"\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\f¨\u0006\r"}, m122960d2 = {"toMultiRoomAdults", "", "", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "toTravelersCount", "toAdultCount", "toChildrenCount", "toMultiRoomChildren", "toMultiRoomChildrenAndInfants", "toTravelerSelectorInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelTravelerParamsUtilsKt {
    public static final int toAdultCount(@NotNull List<Room> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        int adultsCount = 0;
        while (it.hasNext()) {
            adultsCount += ((Room) it.next()).getAdultsCount();
        }
        return adultsCount;
    }

    @NotNull
    public static final List<Integer> toChildrenCount(@NotNull List<Room> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((Room) it.next()).getChildrenAges());
        }
        return CollectionsKt.m123352q1(arrayList);
    }

    @NotNull
    public static final Map<Integer, Integer> toMultiRoomAdults(@NotNull List<Room> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Room> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(TuplesKt.m122991a(Integer.valueOf(i15), Integer.valueOf(((Room) obj).getAdultsCount())));
            i14 = i15;
        }
        return C41077t.m123602v(arrayList);
    }

    @NotNull
    public static final Map<Integer, List<Integer>> toMultiRoomChildren(@NotNull List<Room> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Room> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(TuplesKt.m122991a(Integer.valueOf(i15), ((Room) obj).getChildrenAges()));
            i14 = i15;
        }
        return C41077t.m123602v(arrayList);
    }

    @NotNull
    public static final Map<Integer, List<Integer>> toMultiRoomChildrenAndInfants(@NotNull List<Room> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Room> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            Room room = (Room) obj;
            arrayList.add(TuplesKt.m122991a(Integer.valueOf(i15), CollectionsKt.m123319V0(room.getChildrenAges(), room.getInfantAges())));
            i14 = i15;
        }
        return C41077t.m123602v(arrayList);
    }

    @NotNull
    public static final TravelerSelectionInfo toTravelerSelectorInfo(@NotNull HotelSearchParams hotelSearchParams) {
        List arrayList;
        Intrinsics.checkNotNullParameter(hotelSearchParams, "<this>");
        TravelerSelectionInfo travelerSelectionInfo = new TravelerSelectionInfo(null, false, false, 7, null);
        int size = hotelSearchParams.getMultiRoomAdults().size();
        travelerSelectionInfo.setRooms(new ArrayList());
        if (size > 0) {
            int i14 = 1;
            if (1 <= size) {
                while (true) {
                    TravelerType travelerType = TravelerType.ADULT;
                    Integer num = hotelSearchParams.getMultiRoomAdults().get(Integer.valueOf(i14));
                    StepData stepData = new StepData(travelerType, num != null ? num.intValue() : 0, null, 4, null);
                    TravelerType travelerType2 = TravelerType.CHILD;
                    List<Integer> list = hotelSearchParams.getMultiRoomChildren().get(Integer.valueOf(i14));
                    int size2 = list != null ? list.size() : 0;
                    List<Integer> list2 = hotelSearchParams.getMultiRoomChildren().get(Integer.valueOf(i14));
                    if (list2 == null || (arrayList = CollectionsKt.m123358t1(list2)) == null) {
                        arrayList = new ArrayList();
                    }
                    StepData stepData2 = new StepData(travelerType2, size2, arrayList);
                    List<Room> rooms = travelerSelectionInfo.getRooms();
                    if (rooms != null) {
                        rooms.add(new Room(C41063f.m123530q(stepData, stepData2)));
                    }
                    if (i14 == size) {
                        break;
                    }
                    i14++;
                }
            }
        } else {
            StepData stepData3 = new StepData(TravelerType.ADULT, hotelSearchParams.getAdults(), null, 4, null);
            StepData stepData4 = new StepData(TravelerType.CHILD, hotelSearchParams.getChildren().size(), CollectionsKt.m123358t1(hotelSearchParams.getChildren()));
            List<Room> rooms2 = travelerSelectionInfo.getRooms();
            if (rooms2 != null) {
                rooms2.add(new Room(C41063f.m123530q(stepData3, stepData4)));
            }
        }
        return travelerSelectionInfo;
    }

    public static final int toTravelersCount(@NotNull List<Room> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        int totalTravelersInRoom = 0;
        while (it.hasNext()) {
            totalTravelersInRoom += ((Room) it.next()).getTotalTravelersInRoom();
        }
        return totalTravelersInRoom;
    }
}
