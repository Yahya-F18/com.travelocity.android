package com.expedia.bookings.itin.tracking;

import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.itin.confirmation.tracking.PurchaseTracking;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationTrackingImpl_Factory implements InterfaceC86007c<ItinConfirmationTrackingImpl> {
    private final InterfaceC83974a<CESCTrackingUtil> cescTrackingUtilProvider;
    private final InterfaceC83974a<Boolean> enableUISPrimeEventsForNativeConfirmationProvider;
    private final InterfaceC83974a<PurchaseTracking> itinAppsFlyerTrackingProvider;
    private final InterfaceC83974a<PurchaseTracking> itinBranchTrackingProvider;
    private final InterfaceC83974a<PurchaseTracking> itinCarnivalTrackingProvider;
    private final InterfaceC83974a<ItinConfirmationType> itinConfirmationTypeProvider;
    private final InterfaceC83974a<PurchaseTracking> itinFacebookTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UISPrimeTracking> uisPrimeTrackingProvider;

    public ItinConfirmationTrackingImpl_Factory(InterfaceC83974a<PurchaseTracking> interfaceC83974a, InterfaceC83974a<PurchaseTracking> interfaceC83974a2, InterfaceC83974a<PurchaseTracking> interfaceC83974a3, InterfaceC83974a<PurchaseTracking> interfaceC83974a4, InterfaceC83974a<ItinConfirmationType> interfaceC83974a5, InterfaceC83974a<Boolean> interfaceC83974a6, InterfaceC83974a<CESCTrackingUtil> interfaceC83974a7, InterfaceC83974a<UISPrimeTracking> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        this.itinBranchTrackingProvider = interfaceC83974a;
        this.itinFacebookTrackingProvider = interfaceC83974a2;
        this.itinCarnivalTrackingProvider = interfaceC83974a3;
        this.itinAppsFlyerTrackingProvider = interfaceC83974a4;
        this.itinConfirmationTypeProvider = interfaceC83974a5;
        this.enableUISPrimeEventsForNativeConfirmationProvider = interfaceC83974a6;
        this.cescTrackingUtilProvider = interfaceC83974a7;
        this.uisPrimeTrackingProvider = interfaceC83974a8;
        this.tnLEvaluatorProvider = interfaceC83974a9;
    }

    public static ItinConfirmationTrackingImpl_Factory create(InterfaceC83974a<PurchaseTracking> interfaceC83974a, InterfaceC83974a<PurchaseTracking> interfaceC83974a2, InterfaceC83974a<PurchaseTracking> interfaceC83974a3, InterfaceC83974a<PurchaseTracking> interfaceC83974a4, InterfaceC83974a<ItinConfirmationType> interfaceC83974a5, InterfaceC83974a<Boolean> interfaceC83974a6, InterfaceC83974a<CESCTrackingUtil> interfaceC83974a7, InterfaceC83974a<UISPrimeTracking> interfaceC83974a8, InterfaceC83974a<TnLEvaluator> interfaceC83974a9) {
        return new ItinConfirmationTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    public static ItinConfirmationTrackingImpl newInstance(PurchaseTracking purchaseTracking, PurchaseTracking purchaseTracking2, PurchaseTracking purchaseTracking3, PurchaseTracking purchaseTracking4, ItinConfirmationType itinConfirmationType, boolean z14, CESCTrackingUtil cESCTrackingUtil, UISPrimeTracking uISPrimeTracking, TnLEvaluator tnLEvaluator) {
        return new ItinConfirmationTrackingImpl(purchaseTracking, purchaseTracking2, purchaseTracking3, purchaseTracking4, itinConfirmationType, z14, cESCTrackingUtil, uISPrimeTracking, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationTrackingImpl get() {
        return newInstance(this.itinBranchTrackingProvider.get(), this.itinFacebookTrackingProvider.get(), this.itinCarnivalTrackingProvider.get(), this.itinAppsFlyerTrackingProvider.get(), this.itinConfirmationTypeProvider.get(), this.enableUISPrimeEventsForNativeConfirmationProvider.get().booleanValue(), this.cescTrackingUtilProvider.get(), this.uisPrimeTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
