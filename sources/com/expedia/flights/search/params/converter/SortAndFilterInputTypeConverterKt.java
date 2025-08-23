package com.expedia.flights.search.params.converter;

import com.expedia.bookings.androidcommon.filters.viewmodel.ShoppingSortAndFilterValue;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightsAirportCodeFilterValueInput;
import md0.FlightsFlexibleChangePolicyBasedFilterValueInput;
import md0.FlightsPreferredAirlineFilterValueInput;
import md0.FlightsSearchFilterValuesInput;
import md0.FlightsSortOptionTypeInput;
import md0.FlightsStopBasedFilterValueInput;
import md0.FlightsStopInfoInput;
import md0.FlightsTimeBasedFilterValueInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p714wr.C80500ld;
import p714wr.FlightsSearchFilterValues;

/* compiled from: SortAndFilterInputTypeConverter.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u0002\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u0002\u0010\u000f\u001a\u0013\u0010\u0002\u001a\u00020\u000e*\u00020\u0010H\u0002¢\u0006\u0004\b\u0002\u0010\u0011\u001a\u0013\u0010\u0002\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0002\u0010\u0014\u001a\u0013\u0010\u0002\u001a\u00020\u0013*\u00020\u0015H\u0002¢\u0006\u0004\b\u0002\u0010\u0016\u001a\u0013\u0010\u0002\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0002\u0010\u0019\u001a\u0013\u0010\u0002\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u0002\u0010\u001c\u001a\u0013\u0010\u0002\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u0002\u0010\u001f\u001a\u0013\u0010\u0002\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\u0002\u0010\"¨\u0006#"}, m122960d2 = {"Lwr/ld;", "Lmd0/dc1;", "getInputType", "(Lwr/ld;)Lmd0/dc1;", "Lwr/nc;", "Lmd0/r91;", "(Lwr/nc;)Lmd0/r91;", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingSortAndFilterValue;", UrlParamsAndKeys.optionsParam, "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "(Ljava/util/List;)Lmd0/ge3;", "Lwr/nc$a;", "Lmd0/xz0;", "(Lwr/nc$a;)Lmd0/xz0;", "Lwr/nc$c;", "(Lwr/nc$c;)Lmd0/xz0;", "Lwr/nc$b;", "Lmd0/jd1;", "(Lwr/nc$b;)Lmd0/jd1;", "Lwr/nc$d;", "(Lwr/nc$d;)Lmd0/jd1;", "Lwr/nc$e;", "Lmd0/e41;", "(Lwr/nc$e;)Lmd0/e41;", "Lwr/nc$f;", "Lmd0/vc1;", "(Lwr/nc$f;)Lmd0/vc1;", "Lwr/nc$h;", "Lmd0/xc1;", "(Lwr/nc$h;)Lmd0/xc1;", "Lwr/nc$g;", "Lmd0/p81;", "(Lwr/nc$g;)Lmd0/p81;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SortAndFilterInputTypeConverterKt {
    @NotNull
    public static final FlightsSortOptionTypeInput getInputType(@NotNull C80500ld c80500ld) {
        Intrinsics.checkNotNullParameter(c80500ld, "<this>");
        throw null;
    }

    @NotNull
    public static final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput(@NotNull List<ShoppingSortAndFilterValue> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        List<ShoppingSortAndFilterValue> list = options;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ShoppingSortAndFilterValue shoppingSortAndFilterValue : list) {
            arrayList.add(new SelectedValueInput(shoppingSortAndFilterValue.getId(), shoppingSortAndFilterValue.getValue()));
        }
        return new ShoppingSearchCriteriaInput(null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(arrayList), 15, null);
    }

    @NotNull
    public static final FlightsSearchFilterValuesInput getInputType(@NotNull FlightsSearchFilterValues flightsSearchFilterValues) {
        Intrinsics.checkNotNullParameter(flightsSearchFilterValues, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        flightsSearchFilterValues.m254745a();
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(null);
        flightsSearchFilterValues.m254747c();
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(null);
        flightsSearchFilterValues.m254748d();
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(null);
        flightsSearchFilterValues.m254746b();
        AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(null);
        flightsSearchFilterValues.m254749e();
        AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(null);
        flightsSearchFilterValues.m254750f();
        AbstractC46506w0 abstractC46506w0M146519c6 = companion.m146519c(null);
        flightsSearchFilterValues.m254751g();
        return new FlightsSearchFilterValuesInput(null, abstractC46506w0M146519c, abstractC46506w0M146519c4, null, null, null, null, abstractC46506w0M146519c2, abstractC46506w0M146519c3, null, null, abstractC46506w0M146519c5, null, null, null, null, abstractC46506w0M146519c6, companion.m146519c(null), null, null, null, null, null, 8189561, null);
    }

    private static final FlightsAirportCodeFilterValueInput getInputType(FlightsSearchFilterValues.a aVar) {
        throw null;
    }

    private static final FlightsAirportCodeFilterValueInput getInputType(FlightsSearchFilterValues.c cVar) {
        throw null;
    }

    private static final FlightsTimeBasedFilterValueInput getInputType(FlightsSearchFilterValues.b bVar) {
        throw null;
    }

    private static final FlightsTimeBasedFilterValueInput getInputType(FlightsSearchFilterValues.d dVar) {
        throw null;
    }

    private static final FlightsFlexibleChangePolicyBasedFilterValueInput getInputType(FlightsSearchFilterValues.e eVar) {
        throw null;
    }

    private static final FlightsStopBasedFilterValueInput getInputType(FlightsSearchFilterValues.f fVar) {
        throw null;
    }

    private static final FlightsStopInfoInput getInputType(FlightsSearchFilterValues.h hVar) {
        throw null;
    }

    private static final FlightsPreferredAirlineFilterValueInput getInputType(FlightsSearchFilterValues.g gVar) {
        throw null;
    }
}
