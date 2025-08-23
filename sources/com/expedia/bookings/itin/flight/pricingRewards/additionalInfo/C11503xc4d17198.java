package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import vt3.C78331a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl_Factory */
/* loaded from: classes4.dex */
public final class C11503xc4d17198 implements InterfaceC86007c<FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl> {
    private final InterfaceC83974a<IDialogLauncher> dialogLauncherProvider;
    private final InterfaceC83974a<C78331a<Itin>> itinSubjectProvider;
    private final InterfaceC83974a<ITripsTracking> tripsTrackingProvider;

    public C11503xc4d17198(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<IDialogLauncher> interfaceC83974a2, InterfaceC83974a<ITripsTracking> interfaceC83974a3) {
        this.itinSubjectProvider = interfaceC83974a;
        this.dialogLauncherProvider = interfaceC83974a2;
        this.tripsTrackingProvider = interfaceC83974a3;
    }

    public static C11503xc4d17198 create(InterfaceC83974a<C78331a<Itin>> interfaceC83974a, InterfaceC83974a<IDialogLauncher> interfaceC83974a2, InterfaceC83974a<ITripsTracking> interfaceC83974a3) {
        return new C11503xc4d17198(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl newInstance(C78331a<Itin> c78331a, IDialogLauncher iDialogLauncher, ITripsTracking iTripsTracking) {
        return new FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl(c78331a, iDialogLauncher, iTripsTracking);
    }

    @Override // xt3.InterfaceC83974a
    public FlightItinPricingRewardsAdditionalInfoWidgetViewModelImpl get() {
        return newInstance(this.itinSubjectProvider.get(), this.dialogLauncherProvider.get(), this.tripsTrackingProvider.get());
    }
}
