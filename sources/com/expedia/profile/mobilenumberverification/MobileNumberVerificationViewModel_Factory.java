package com.expedia.profile.mobilenumberverification;

import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class MobileNumberVerificationViewModel_Factory implements InterfaceC86007c<MobileNumberVerificationViewModel> {
    private final InterfaceC83974a<InterfaceC77835d> signalProvider;

    public MobileNumberVerificationViewModel_Factory(InterfaceC83974a<InterfaceC77835d> interfaceC83974a) {
        this.signalProvider = interfaceC83974a;
    }

    public static MobileNumberVerificationViewModel_Factory create(InterfaceC83974a<InterfaceC77835d> interfaceC83974a) {
        return new MobileNumberVerificationViewModel_Factory(interfaceC83974a);
    }

    public static MobileNumberVerificationViewModel newInstance(InterfaceC77835d interfaceC77835d) {
        return new MobileNumberVerificationViewModel(interfaceC77835d);
    }

    @Override // xt3.InterfaceC83974a
    public MobileNumberVerificationViewModel get() {
        return newInstance(this.signalProvider.get());
    }
}
