package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinPricingRewardsRouter;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationPricingRewardsLinkViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10865xdfc63736 implements InterfaceC86007c<Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel>> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinPricingRewardsRouter> pricingRewardsRouterProvider;
    private final InterfaceC83974a<SystemEvent> rewardsLinkAvailabilityEventProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateProvider;

    public C10865xdfc63736(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinPricingRewardsRouter> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<SystemEvent> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        this.module = itinConfirmationScreenModule;
        this.pricingRewardsRouterProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
        this.confirmationTrackingProvider = interfaceC83974a3;
        this.stringSourceProvider = interfaceC83974a4;
        this.rewardsLinkAvailabilityEventProvider = interfaceC83974a5;
        this.systemEventLoggerProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
    }

    public static C10865xdfc63736 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinPricingRewardsRouter> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a3, InterfaceC83974a<StringSource> interfaceC83974a4, InterfaceC83974a<SystemEvent> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7) {
        return new C10865xdfc63736(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    /* renamed from: provideItinConfirmationPricingRewardsLinkViewModelFactory$trips_release */
    public static Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> m40742x4649def6(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinPricingRewardsRouter itinPricingRewardsRouter, IBaseUserStateManager iBaseUserStateManager, ItinConfirmationTracking itinConfirmationTracking, StringSource stringSource, SystemEvent systemEvent, SystemEventLogger systemEventLogger, TnLEvaluator tnLEvaluator) {
        return (Function2) C86010f.m270122e(itinConfirmationScreenModule.m40731x4649def6(itinPricingRewardsRouter, iBaseUserStateManager, itinConfirmationTracking, stringSource, systemEvent, systemEventLogger, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> get() {
        return m40742x4649def6(this.module, this.pricingRewardsRouterProvider.get(), this.userStateProvider.get(), this.confirmationTrackingProvider.get(), this.stringSourceProvider.get(), this.rewardsLinkAvailabilityEventProvider.get(), this.systemEventLoggerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
