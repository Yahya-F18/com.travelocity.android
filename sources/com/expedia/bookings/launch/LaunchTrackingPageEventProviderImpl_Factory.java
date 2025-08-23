package com.expedia.bookings.launch;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import com.expedia.bookings.launch.widget.LaunchListLogic;
import com.expedia.bookings.storefront.airattach.AirAttachCardFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchTrackingPageEventProviderImpl_Factory implements InterfaceC86007c<LaunchTrackingPageEventProviderImpl> {
    private final InterfaceC83974a<AirAttachCardFactory> attachCardFactoryProvider;
    private final InterfaceC83974a<BookedTripFilter> bookedTripFilterProvider;
    private final InterfaceC83974a<LaunchListLogic> launchListLogicProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public LaunchTrackingPageEventProviderImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<BookedTripFilter> interfaceC83974a2, InterfaceC83974a<LaunchListLogic> interfaceC83974a3, InterfaceC83974a<AirAttachCardFactory> interfaceC83974a4) {
        this.userStateManagerProvider = interfaceC83974a;
        this.bookedTripFilterProvider = interfaceC83974a2;
        this.launchListLogicProvider = interfaceC83974a3;
        this.attachCardFactoryProvider = interfaceC83974a4;
    }

    public static LaunchTrackingPageEventProviderImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<BookedTripFilter> interfaceC83974a2, InterfaceC83974a<LaunchListLogic> interfaceC83974a3, InterfaceC83974a<AirAttachCardFactory> interfaceC83974a4) {
        return new LaunchTrackingPageEventProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LaunchTrackingPageEventProviderImpl newInstance(IUserStateManager iUserStateManager, BookedTripFilter bookedTripFilter, LaunchListLogic launchListLogic, AirAttachCardFactory airAttachCardFactory) {
        return new LaunchTrackingPageEventProviderImpl(iUserStateManager, bookedTripFilter, launchListLogic, airAttachCardFactory);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchTrackingPageEventProviderImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.bookedTripFilterProvider.get(), this.launchListLogicProvider.get(), this.attachCardFactoryProvider.get());
    }
}
