package com.expedia.bookingservicing.changeBooking.flight.p097di;

import com.expedia.analytics.tracking.data.UISPrimeData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ChangeYourFlightModule_ProvidePageIdentityFactory implements InterfaceC86007c<UISPrimeData.PageIdentity> {

    public static final class InstanceHolder {
        private static final ChangeYourFlightModule_ProvidePageIdentityFactory INSTANCE = new ChangeYourFlightModule_ProvidePageIdentityFactory();

        private InstanceHolder() {
        }
    }

    public static ChangeYourFlightModule_ProvidePageIdentityFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UISPrimeData.PageIdentity providePageIdentity() {
        return (UISPrimeData.PageIdentity) C86010f.m270122e(ChangeYourFlightModule.INSTANCE.providePageIdentity());
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeData.PageIdentity get() {
        return providePageIdentity();
    }
}
