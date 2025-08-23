package com.expedia.bookings.notification;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AirLineCheckInIntervals_Factory implements InterfaceC86007c<AirLineCheckInIntervals> {
    private final InterfaceC83974a<AssetToMapUtil> assetToMapUtilProvider;

    public AirLineCheckInIntervals_Factory(InterfaceC83974a<AssetToMapUtil> interfaceC83974a) {
        this.assetToMapUtilProvider = interfaceC83974a;
    }

    public static AirLineCheckInIntervals_Factory create(InterfaceC83974a<AssetToMapUtil> interfaceC83974a) {
        return new AirLineCheckInIntervals_Factory(interfaceC83974a);
    }

    public static AirLineCheckInIntervals newInstance(AssetToMapUtil assetToMapUtil) {
        return new AirLineCheckInIntervals(assetToMapUtil);
    }

    @Override // xt3.InterfaceC83974a
    public AirLineCheckInIntervals get() {
        return newInstance(this.assetToMapUtilProvider.get());
    }
}
