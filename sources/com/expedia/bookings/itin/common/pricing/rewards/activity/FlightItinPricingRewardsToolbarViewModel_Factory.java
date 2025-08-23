package com.expedia.bookings.itin.common.pricing.rewards.activity;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsToolbarViewModel_Factory implements InterfaceC86007c<FlightItinPricingRewardsToolbarViewModel> {
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<StringSource> stringProvider;

    public FlightItinPricingRewardsToolbarViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<C78331a<Itin>> interfaceC83974a2) {
        this.stringProvider = interfaceC83974a;
        this.itinSubjectProvider = interfaceC83974a2;
    }

    public static FlightItinPricingRewardsToolbarViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<C78331a<Itin>> interfaceC83974a2) {
        return new FlightItinPricingRewardsToolbarViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FlightItinPricingRewardsToolbarViewModel newInstance(StringSource stringSource, C78331a<Itin> c78331a) {
        return new FlightItinPricingRewardsToolbarViewModel(stringSource, c78331a);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsToolbarViewModel get() {
        return newInstance(this.stringProvider.get(), this.itinSubjectProvider.get());
    }
}
