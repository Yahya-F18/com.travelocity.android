package com.expedia.bookings.lodging.p081di;

import com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl;
import vb2.InterfaceC77553f;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LodgingModule_ProvidesLodgingPriceAlertsActionHandlerFactory implements InterfaceC86007c<InterfaceC77553f> {
    private final InterfaceC83974a<LodgingPriceAlertsActionHandlerImpl> implProvider;
    private final LodgingModule module;

    public LodgingModule_ProvidesLodgingPriceAlertsActionHandlerFactory(LodgingModule lodgingModule, InterfaceC83974a<LodgingPriceAlertsActionHandlerImpl> interfaceC83974a) {
        this.module = lodgingModule;
        this.implProvider = interfaceC83974a;
    }

    public static LodgingModule_ProvidesLodgingPriceAlertsActionHandlerFactory create(LodgingModule lodgingModule, InterfaceC83974a<LodgingPriceAlertsActionHandlerImpl> interfaceC83974a) {
        return new LodgingModule_ProvidesLodgingPriceAlertsActionHandlerFactory(lodgingModule, interfaceC83974a);
    }

    public static InterfaceC77553f providesLodgingPriceAlertsActionHandler(LodgingModule lodgingModule, LodgingPriceAlertsActionHandlerImpl lodgingPriceAlertsActionHandlerImpl) {
        return (InterfaceC77553f) C86010f.m270122e(lodgingModule.providesLodgingPriceAlertsActionHandler(lodgingPriceAlertsActionHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC77553f get() {
        return providesLodgingPriceAlertsActionHandler(this.module, this.implProvider.get());
    }
}
