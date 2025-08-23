package com.expedia.bookings.itin.scopes;

import androidx.view.InterfaceC4149x;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelTaxiScope_Factory implements InterfaceC86007c<HotelTaxiScope> {
    private final InterfaceC83974a<ItinIdentifier> identifierProvider;
    private final InterfaceC83974a<ItinRepoInterface> itinRepoProvider;
    private final InterfaceC83974a<InterfaceC4149x> lifecycleOwnerProvider;

    public HotelTaxiScope_Factory(InterfaceC83974a<ItinRepoInterface> interfaceC83974a, InterfaceC83974a<InterfaceC4149x> interfaceC83974a2, InterfaceC83974a<ItinIdentifier> interfaceC83974a3) {
        this.itinRepoProvider = interfaceC83974a;
        this.lifecycleOwnerProvider = interfaceC83974a2;
        this.identifierProvider = interfaceC83974a3;
    }

    public static HotelTaxiScope_Factory create(InterfaceC83974a<ItinRepoInterface> interfaceC83974a, InterfaceC83974a<InterfaceC4149x> interfaceC83974a2, InterfaceC83974a<ItinIdentifier> interfaceC83974a3) {
        return new HotelTaxiScope_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static HotelTaxiScope newInstance(ItinRepoInterface itinRepoInterface, InterfaceC4149x interfaceC4149x, ItinIdentifier itinIdentifier) {
        return new HotelTaxiScope(itinRepoInterface, interfaceC4149x, itinIdentifier);
    }

    @Override // xt3.InterfaceC83974a
    public HotelTaxiScope get() {
        return newInstance(this.itinRepoProvider.get(), this.lifecycleOwnerProvider.get(), this.identifierProvider.get());
    }
}
