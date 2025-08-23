package com.expedia.productdetails.presentation.toolbar;

import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.tnl.TnLEvaluator;
import vb2.InterfaceC77553f;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;
import zk2.InterfaceC87968d;

/* loaded from: classes6.dex */
public final class LodgingPriceAlertToolbarAction_Factory implements InterfaceC86007c<LodgingPriceAlertToolbarAction> {
    private final InterfaceC83974a<InterfaceC77553f> lodgingPriceAlertsActionHandlerProvider;
    private final InterfaceC83974a<LodgingPriceAlertsDataPersistence> lodgingPriceAlertsDataPersistenceProvider;
    private final InterfaceC83974a<InterfaceC87968d> permissionRequesterHandlerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public LodgingPriceAlertToolbarAction_Factory(InterfaceC83974a<LodgingPriceAlertsDataPersistence> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<InterfaceC77553f> interfaceC83974a3, InterfaceC83974a<InterfaceC87968d> interfaceC83974a4) {
        this.lodgingPriceAlertsDataPersistenceProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
        this.lodgingPriceAlertsActionHandlerProvider = interfaceC83974a3;
        this.permissionRequesterHandlerProvider = interfaceC83974a4;
    }

    public static LodgingPriceAlertToolbarAction_Factory create(InterfaceC83974a<LodgingPriceAlertsDataPersistence> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<InterfaceC77553f> interfaceC83974a3, InterfaceC83974a<InterfaceC87968d> interfaceC83974a4) {
        return new LodgingPriceAlertToolbarAction_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static LodgingPriceAlertToolbarAction newInstance(LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, TnLEvaluator tnLEvaluator, InterfaceC77553f interfaceC77553f, InterfaceC87968d interfaceC87968d) {
        return new LodgingPriceAlertToolbarAction(lodgingPriceAlertsDataPersistence, tnLEvaluator, interfaceC77553f, interfaceC87968d);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingPriceAlertToolbarAction get() {
        return newInstance(this.lodgingPriceAlertsDataPersistenceProvider.get(), this.tnLEvaluatorProvider.get(), this.lodgingPriceAlertsActionHandlerProvider.get(), this.permissionRequesterHandlerProvider.get());
    }
}
