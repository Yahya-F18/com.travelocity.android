package com.expedia.bookings.dagger;

import aw3.InterfaceC5595d0;
import com.expedia.bookings.itin.confirmation.common.wallet.WalletResponse;
import com.expedia.bookings.platformfeatures.result.EGResult;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationScreenModule_ProvidesWalletFlowFactory implements InterfaceC86007c<InterfaceC5595d0<EGResult<WalletResponse>>> {
    private final ItinConfirmationScreenModule module;

    public ItinConfirmationScreenModule_ProvidesWalletFlowFactory(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static ItinConfirmationScreenModule_ProvidesWalletFlowFactory create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new ItinConfirmationScreenModule_ProvidesWalletFlowFactory(itinConfirmationScreenModule);
    }

    public static InterfaceC5595d0<EGResult<WalletResponse>> providesWalletFlow(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (InterfaceC5595d0) C86010f.m270122e(itinConfirmationScreenModule.providesWalletFlow());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC5595d0<EGResult<WalletResponse>> get() {
        return providesWalletFlow(this.module);
    }
}
