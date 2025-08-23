package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.flights.FlightSearchParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.AbstractC46506w0;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsTravelerDetailsInput;
import md0.PrimaryFlightCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import md0.td1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightCreateSearchCriteria.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightCreateSearchCriteria;", "", "<init>", "()V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchParams", "Lmd0/ge3;", "filters", "Lmd0/uy0;", "createSearchCriteriaInput", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lmd0/ge3;)Lmd0/uy0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightCreateSearchCriteria {

    @NotNull
    public static final FlightCreateSearchCriteria INSTANCE = new FlightCreateSearchCriteria();

    /* compiled from: FlightCreateSearchCriteria.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[td1.values().length];
            try {
                iArr[td1.f201453g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[td1.f201454h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[td1.f201455i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[td1.f201456j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[td1.f201457k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FlightCreateSearchCriteria() {
    }

    private static final List<TravelerDetailsInput> createSearchCriteriaInput$getTravelerDetailsInput(FlightSearchParams flightSearchParams) {
        ArrayList arrayList = new ArrayList();
        for (FlightsTravelerDetailsInput flightsTravelerDetailsInput : FlightSearchParamsBexExtensionsKt.getBexTravelerDetails(flightSearchParams)) {
            List<Integer> listM146515a = flightsTravelerDetailsInput.m156148a().m146515a();
            if (listM146515a != null) {
                Iterator<T> it = listM146515a.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TravelerDetailsInput(new AbstractC46506w0.Present(Integer.valueOf(((Number) it.next()).intValue())), m40852xc9b531a(flightsTravelerDetailsInput)));
                }
            } else {
                Iterator<Integer> it4 = C41123b.m123986x(flightsTravelerDetailsInput.getCount(), 1).iterator();
                while (it4.hasNext()) {
                    ((IntIterator) it4).nextInt();
                    arrayList.add(new TravelerDetailsInput(null, m40852xc9b531a(flightsTravelerDetailsInput), 1, null));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: createSearchCriteriaInput$getTravelerDetailsInput$lambda$2$convertToTravelerDetailsType */
    private static final fp3 m40852xc9b531a(FlightsTravelerDetailsInput flightsTravelerDetailsInput) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[flightsTravelerDetailsInput.getTravelerType().ordinal()];
        if (i14 == 1) {
            return fp3.f191230g;
        }
        if (i14 == 2) {
            return fp3.f191231h;
        }
        if (i14 == 3) {
            return fp3.f191232i;
        }
        if (i14 == 4) {
            return fp3.f191233j;
        }
        if (i14 == 5) {
            return fp3.f191234k;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final FlightSearchCriteriaInput createSearchCriteriaInput(@NotNull FlightSearchParams searchParams, ShoppingSearchCriteriaInput filters) {
        ud1 tripType;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        List<FlightsJourneyCriteriaInput> bexJourneyCriteria = FlightSearchParamsBexExtensionsKt.toBexJourneyCriteria(searchParams);
        AbstractC46506w0.Present present = new AbstractC46506w0.Present(searchParams.getSearchPreferences());
        List<TravelerDetailsInput> listCreateSearchCriteriaInput$getTravelerDetailsInput = createSearchCriteriaInput$getTravelerDetailsInput(searchParams);
        FlightSearchParams.TripType tripType2 = searchParams.getTripType();
        if (tripType2 == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202152j;
        }
        return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(bexJourneyCriteria, present, listCreateSearchCriteriaInput$getTravelerDetailsInput, tripType), new AbstractC46506w0.Present(filters));
    }
}
