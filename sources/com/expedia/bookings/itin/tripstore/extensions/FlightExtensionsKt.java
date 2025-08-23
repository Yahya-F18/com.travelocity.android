package com.expedia.bookings.itin.tripstore.extensions;

import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinPackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\u0002\u001a\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¨\u0006\n"}, m122960d2 = {"getLegsWithIds", "", "Lcom/expedia/bookings/itin/tripstore/extensions/FlightLegsWithId;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "filterFlights", "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "flights", "fetchLegsWithId", "", "flightList", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightExtensionsKt {
    private static final List<FlightLegsWithId> fetchLegsWithId(List<ItinFlight> list) {
        ArrayList arrayList = new ArrayList();
        for (ItinFlight itinFlight : list) {
            String uniqueID = itinFlight.getUniqueID();
            ArrayList arrayList2 = new ArrayList();
            List<ItinLeg> legs = itinFlight.getLegs();
            if (legs != null) {
                Iterator<T> it = legs.iterator();
                while (it.hasNext()) {
                    arrayList2.add((ItinLeg) it.next());
                }
            }
            arrayList.add(new FlightLegsWithId(uniqueID, CollectionsKt.m123352q1(arrayList2)));
        }
        return arrayList;
    }

    private static final List<ItinFlight> filterFlights(List<ItinFlight> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ItinFlight) obj).getBookingStatus() == BookingStatus.BOOKED) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final List<FlightLegsWithId> getLegsWithIds(@NotNull Itin itin) {
        ItinPackage itinPackage;
        Intrinsics.checkNotNullParameter(itin, "<this>");
        List<ItinPackage> packages = itin.getPackages();
        List<ItinFlight> flights = (packages == null || (itinPackage = (ItinPackage) CollectionsKt.firstOrNull(packages)) == null) ? null : itinPackage.getFlights();
        if (flights == null) {
            flights = C41063f.m123527n();
        }
        List<ItinFlight> flights2 = itin.getFlights();
        if (flights2 == null) {
            flights2 = C41063f.m123527n();
        }
        return fetchLegsWithId(filterFlights(CollectionsKt.m123319V0(flights, flights2)));
    }
}
