package com.expedia.bookings.itin.car.pricingRewards;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarItinPricingRewardsToolbarViewModel_Factory implements InterfaceC86007c<CarItinPricingRewardsToolbarViewModel> {
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringsProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;

    public CarItinPricingRewardsToolbarViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<C78331a<Itin>> interfaceC83974a3) {
        this.stringsProvider = interfaceC83974a;
        this.tripsTrackingProvider = interfaceC83974a2;
        this.itinSubjectProvider = interfaceC83974a3;
    }

    public static CarItinPricingRewardsToolbarViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<ITripsTracking> interfaceC83974a2, InterfaceC83974a<C78331a<Itin>> interfaceC83974a3) {
        return new CarItinPricingRewardsToolbarViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CarItinPricingRewardsToolbarViewModel newInstance(StringSource stringSource, ITripsTracking iTripsTracking, C78331a<Itin> c78331a) {
        return new CarItinPricingRewardsToolbarViewModel(stringSource, iTripsTracking, c78331a);
    }

    @Override // xt3.InterfaceC83974a
    public CarItinPricingRewardsToolbarViewModel get() {
        return newInstance(this.stringsProvider.get(), this.tripsTrackingProvider.get(), this.itinSubjectProvider.get());
    }
}
