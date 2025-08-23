package com.expedia.bookings.itin.confirmation.flight;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.flight.FlightProductTitleViewModelImpl;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.AirportInfo;
import com.expedia.bookings.itin.tripstore.data.BookingStatus;
import com.expedia.bookings.itin.tripstore.data.FlightType;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightProductTitleViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010\u001d\u001a\u00020\u00112\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002J\u0018\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/FlightProductTitleViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "titleTextSize", "", "getTitleTextSize", "()I", "setTitle", "Lkotlin/Function1;", "", "", "getSetTitle", "()Lkotlin/jvm/functions/Function1;", "setSetTitle", "(Lkotlin/jvm/functions/Function1;)V", "bindView", "setFlightDestinationTitle", Constants.PRODUCT_FLIGHT, "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "setOneWayTitle", "arrivalCity", "setRoundTripTitle", "setMultiDestinationTitle", "flightLegs", "", "Lcom/expedia/bookings/itin/tripstore/data/ItinLeg;", "setTitleWithString", "resource", "destinationString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightProductTitleViewModelImpl implements ProductTitleViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private Function1<? super String, Unit> setTitle;

    @NotNull
    private final StringSource stringSource;
    private final int titleTextSize;

    /* compiled from: FlightProductTitleViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightType.values().length];
            try {
                iArr[FlightType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightType.ROUND_TRIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlightType.MULTI_DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightProductTitleViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull StringSource stringSource, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.repository = repository;
        this.stringSource = stringSource;
        this.titleTextSize = fetchResources.dimenPixelSize(C9867R.dimen.confirmation_title_text_size);
        this.setTitle = new Function1() { // from class: p63.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightProductTitleViewModelImpl.setTitle$lambda$0((String) obj);
            }
        };
    }

    private final void setFlightDestinationTitle(ItinFlight flight) {
        ItinLeg itinLeg;
        AirportInfo arrivalAirport;
        List<ItinLeg> legs = flight != null ? flight.getLegs() : null;
        String city = (legs == null || (itinLeg = (ItinLeg) CollectionsKt.firstOrNull(legs)) == null || (arrivalAirport = itinLeg.getArrivalAirport()) == null) ? null : arrivalAirport.getCity();
        FlightType flightType = flight != null ? flight.getFlightType() : null;
        int i14 = flightType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[flightType.ordinal()];
        if (i14 == 1) {
            setOneWayTitle(city);
        } else if (i14 == 2) {
            setRoundTripTitle(city);
        } else {
            if (i14 != 3) {
                return;
            }
            setMultiDestinationTitle(legs);
        }
    }

    private final void setMultiDestinationTitle(List<ItinLeg> flightLegs) {
        if (flightLegs != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = flightLegs.iterator();
            while (it.hasNext()) {
                AirportInfo arrivalAirport = ((ItinLeg) it.next()).getArrivalAirport();
                String city = arrivalAirport != null ? arrivalAirport.getCity() : null;
                if (city != null) {
                    arrayList.add(city);
                }
            }
            String strE0 = CollectionsKt.m123302E0(arrayList, null, null, null, 0, null, null, 63, null);
            if (StringsKt.m130339n0(strE0)) {
                return;
            }
            setTitleWithString(C9867R.string.itin_confirmation_product_description_flight_to_TEMPLATE, strE0);
        }
    }

    private final void setOneWayTitle(String arrivalCity) {
        if (arrivalCity != null) {
            setTitleWithString(C9867R.string.itin_confirmation_product_description_flight_to_TEMPLATE, arrivalCity);
        }
    }

    private final void setRoundTripTitle(String arrivalCity) {
        if (arrivalCity != null) {
            setTitleWithString(C9867R.string.itin_confirmation_round_trip_flight_product_description_TEMPLATE, arrivalCity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setTitle$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    private final void setTitleWithString(int resource, String destinationString) {
        getSetTitle().invoke(this.stringSource.fetchWithPhrase(resource, C41076s.m123584f(TuplesKt.m122991a("destination", destinationString))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public void bindView() {
        Itin itin = this.repository.getItin();
        if (itin != null) {
            List<ItinFlight> flights = itin.getFlights();
            ItinFlight itinFlight = null;
            if (flights != null) {
                Iterator<T> it = flights.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((ItinFlight) next).getBookingStatus() == BookingStatus.BOOKED) {
                        itinFlight = next;
                        break;
                    }
                }
                itinFlight = itinFlight;
            }
            setFlightDestinationTitle(itinFlight);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    @NotNull
    public Function1<String, Unit> getSetTitle() {
        return this.setTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public int getTitleTextSize() {
        return this.titleTextSize;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public void setSetTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setTitle = function1;
    }
}
