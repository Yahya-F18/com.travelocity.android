package com.expedia.flights.search.utils;

import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepData;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerType;
import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightTravelerParamUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007¨\u0006\b"}, m122960d2 = {"getFlightTravelerParams", "Lkotlin/Pair;", "", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", "toTravelerSelectionInfo", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightTravelerParamUtilKt {
    @NotNull
    public static final Pair<Integer, List<Integer>> getFlightTravelerParams(@NotNull Room room) {
        Intrinsics.checkNotNullParameter(room, "<this>");
        int adultsCount = room.getAdultsCount();
        return new Pair<>(Integer.valueOf(adultsCount), CollectionsKt.m123319V0(room.getChildrenAges(), room.getInfantAges()));
    }

    @NotNull
    public static final TravelerSelectionInfo toTravelerSelectionInfo(@NotNull FlightSearchParams flightSearchParams) {
        Intrinsics.checkNotNullParameter(flightSearchParams, "<this>");
        List<Integer> children = flightSearchParams.getChildren();
        ArrayList arrayList = new ArrayList();
        for (Object obj : children) {
            if (((Number) obj).intValue() >= 2) {
                arrayList.add(obj);
            }
        }
        List<Integer> children2 = flightSearchParams.getChildren();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : children2) {
            if (((Number) obj2).intValue() < 2) {
                arrayList2.add(obj2);
            }
        }
        return new TravelerSelectionInfo(C41063f.m123533t(new Room(C41063f.m123533t(new StepData(TravelerType.ADULT, flightSearchParams.getAdults(), null, 4, null), new StepData(TravelerType.CHILD, arrayList.size(), CollectionsKt.m123358t1(arrayList)), new StepData(TravelerType.INFANT, arrayList2.size(), CollectionsKt.m123358t1(arrayList2))))), !flightSearchParams.getInfantSeatingInLap(), false, 4, null);
    }
}
