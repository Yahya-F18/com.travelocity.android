package com.expedia.bookings.dagger;

import aw3.InterfaceC5595d0;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.itin.confirmation.common.WalletListener;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletRepo;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.result.EGResult;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideWalletListener$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10901xb3c7978c implements InterfaceC86007c<WalletListener> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<AbstractC84087k0> coroutineDispatcherProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<InterfaceC5595d0<EGResult<WalletResponse>>> flowProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<WalletRepo> walletRepoProvider;

    public C10901xb3c7978c(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<WalletRepo> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<CoroutineHelper> interfaceC83974a5, InterfaceC83974a<InterfaceC5595d0<EGResult<WalletResponse>>> interfaceC83974a6) {
        this.module = itinConfirmationScreenModule;
        this.repositoryProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
        this.walletRepoProvider = interfaceC83974a3;
        this.coroutineDispatcherProvider = interfaceC83974a4;
        this.coroutineHelperProvider = interfaceC83974a5;
        this.flowProvider = interfaceC83974a6;
    }

    public static C10901xb3c7978c create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<WalletRepo> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<CoroutineHelper> interfaceC83974a5, InterfaceC83974a<InterfaceC5595d0<EGResult<WalletResponse>>> interfaceC83974a6) {
        return new C10901xb3c7978c(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static WalletListener provideWalletListener$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationTracking itinConfirmationTracking, WalletRepo walletRepo, AbstractC84087k0 abstractC84087k0, CoroutineHelper coroutineHelper, InterfaceC5595d0<EGResult<WalletResponse>> interfaceC5595d0) {
        return (WalletListener) C86010f.m270122e(itinConfirmationScreenModule.provideWalletListener$trips_release(itinConfirmationRepository, itinConfirmationTracking, walletRepo, abstractC84087k0, coroutineHelper, interfaceC5595d0));
    }

    @Override // xt3.InterfaceC83974a
    public WalletListener get() {
        return provideWalletListener$trips_release(this.module, this.repositoryProvider.get(), this.confirmationTrackingProvider.get(), this.walletRepoProvider.get(), this.coroutineDispatcherProvider.get(), this.coroutineHelperProvider.get(), this.flowProvider.get());
    }
}
