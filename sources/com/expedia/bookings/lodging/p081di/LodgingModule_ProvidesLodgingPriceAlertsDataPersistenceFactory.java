package com.expedia.bookings.lodging.p081di;

import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistenceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LodgingModule_ProvidesLodgingPriceAlertsDataPersistenceFactory implements InterfaceC86007c<LodgingPriceAlertsDataPersistence> {
    private final InterfaceC83974a<LodgingPriceAlertsDataPersistenceImpl> implProvider;
    private final LodgingModule module;

    public LodgingModule_ProvidesLodgingPriceAlertsDataPersistenceFactory(LodgingModule lodgingModule, InterfaceC83974a<LodgingPriceAlertsDataPersistenceImpl> interfaceC83974a) {
        this.module = lodgingModule;
        this.implProvider = interfaceC83974a;
    }

    public static LodgingModule_ProvidesLodgingPriceAlertsDataPersistenceFactory create(LodgingModule lodgingModule, InterfaceC83974a<LodgingPriceAlertsDataPersistenceImpl> interfaceC83974a) {
        return new LodgingModule_ProvidesLodgingPriceAlertsDataPersistenceFactory(lodgingModule, interfaceC83974a);
    }

    public static LodgingPriceAlertsDataPersistence providesLodgingPriceAlertsDataPersistence(LodgingModule lodgingModule, LodgingPriceAlertsDataPersistenceImpl lodgingPriceAlertsDataPersistenceImpl) {
        return (LodgingPriceAlertsDataPersistence) C86010f.m270122e(lodgingModule.providesLodgingPriceAlertsDataPersistence(lodgingPriceAlertsDataPersistenceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public LodgingPriceAlertsDataPersistence get() {
        return providesLodgingPriceAlertsDataPersistence(this.module, this.implProvider.get());
    }
}
