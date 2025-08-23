package com.expedia.bookings.data.sdui.factory;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SDUITravelerSelectorFactoryImpl_Factory implements InterfaceC86007c<SDUITravelerSelectorFactoryImpl> {
    private final InterfaceC83974a<SDUIRoomFactory> roomFactoryProvider;
    private final InterfaceC83974a<SDUIStepInputConfigFactory> stepInputConfigFactoryProvider;

    public SDUITravelerSelectorFactoryImpl_Factory(InterfaceC83974a<SDUIRoomFactory> interfaceC83974a, InterfaceC83974a<SDUIStepInputConfigFactory> interfaceC83974a2) {
        this.roomFactoryProvider = interfaceC83974a;
        this.stepInputConfigFactoryProvider = interfaceC83974a2;
    }

    public static SDUITravelerSelectorFactoryImpl_Factory create(InterfaceC83974a<SDUIRoomFactory> interfaceC83974a, InterfaceC83974a<SDUIStepInputConfigFactory> interfaceC83974a2) {
        return new SDUITravelerSelectorFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUITravelerSelectorFactoryImpl newInstance(SDUIRoomFactory sDUIRoomFactory, SDUIStepInputConfigFactory sDUIStepInputConfigFactory) {
        return new SDUITravelerSelectorFactoryImpl(sDUIRoomFactory, sDUIStepInputConfigFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUITravelerSelectorFactoryImpl get() {
        return newInstance(this.roomFactoryProvider.get(), this.stepInputConfigFactoryProvider.get());
    }
}
