package com.expedia.bookings.itin.utils.navigation;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinCruise;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.ItinProduct;
import com.expedia.bookings.itin.tripstore.data.ItinRail;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinProductFinder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinProductFinder;", "", "<init>", "()V", "getProductType", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "uniqueId", "", "getItinProduct", "Lcom/expedia/bookings/itin/tripstore/data/ItinProduct;", "getProducts", "Lkotlin/sequences/Sequence;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinProductFinder {
    public static final int $stable = 0;

    public final ItinProduct getItinProduct(@NotNull Itin itin, @NotNull String uniqueId) {
        ItinProduct next;
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Iterator<ItinProduct> it = getProducts(itin).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(next.getUniqueID(), uniqueId)) {
                break;
            }
        }
        return next;
    }

    public final TripProducts getProductType(@NotNull Itin itin, @NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (uniqueId.length() == 0) {
            return null;
        }
        ItinProduct itinProduct = getItinProduct(itin, uniqueId);
        if (itinProduct instanceof ItinHotel) {
            return TripProducts.HOTEL;
        }
        if (itinProduct instanceof ItinFlight) {
            return TripProducts.FLIGHT;
        }
        if (itinProduct instanceof ItinLx) {
            return TripProducts.f48576LX;
        }
        if (itinProduct instanceof ItinCar) {
            return TripProducts.CAR;
        }
        if (itinProduct instanceof ItinCruise) {
            return TripProducts.CRUISE;
        }
        if (itinProduct instanceof ItinRail) {
            return TripProducts.RAIL;
        }
        return null;
    }

    @NotNull
    public final Sequence<ItinProduct> getProducts(@NotNull Itin itin) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        return SequencesKt___SequencesKt.m130124D(SequencesKt___SequencesKt.m130124D(SequencesKt___SequencesKt.m130124D(SequencesKt___SequencesKt.m130124D(SequencesKt___SequencesKt.m130124D(CollectionsKt.m123333h0(itin.getAllFlights()), itin.getAllHotels()), itin.getAllActivities()), itin.getAllCars()), itin.getAllCruise()), itin.getAllRails());
    }
}
