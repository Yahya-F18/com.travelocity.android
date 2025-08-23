package com.expedia.bookings.dagger;

import com.expedia.bookings.sdui.livePrice.TripsItemPriceCacheImpl;
import md0.TripItemInput;
import o33.InterfaceC56960g;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DbModule_BindsTripsItemPriceCacheFactory implements InterfaceC86007c<InterfaceC56960g<TripItemInput>> {
    private final InterfaceC83974a<TripsItemPriceCacheImpl> implProvider;

    public DbModule_BindsTripsItemPriceCacheFactory(InterfaceC83974a<TripsItemPriceCacheImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static InterfaceC56960g<TripItemInput> bindsTripsItemPriceCache(TripsItemPriceCacheImpl tripsItemPriceCacheImpl) {
        return (InterfaceC56960g) C86010f.m270122e(DbModule.INSTANCE.bindsTripsItemPriceCache(tripsItemPriceCacheImpl));
    }

    public static DbModule_BindsTripsItemPriceCacheFactory create(InterfaceC83974a<TripsItemPriceCacheImpl> interfaceC83974a) {
        return new DbModule_BindsTripsItemPriceCacheFactory(interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC56960g<TripItemInput> get() {
        return bindsTripsItemPriceCache(this.implProvider.get());
    }
}
