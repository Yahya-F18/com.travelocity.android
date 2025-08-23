package com.expedia.hotels.infosite.etp;

import com.expedia.hotels.infosite.etp.p118vm.ETPContainerViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class ETPBottomSheetFragment_MembersInjector implements InterfaceC53110b<ETPBottomSheetFragment> {
    private final InterfaceC83974a<ETPContainerViewModel> p0Provider;

    public ETPBottomSheetFragment_MembersInjector(InterfaceC83974a<ETPContainerViewModel> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static InterfaceC53110b<ETPBottomSheetFragment> create(InterfaceC83974a<ETPContainerViewModel> interfaceC83974a) {
        return new ETPBottomSheetFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectSetEtpContainerViewModel(ETPBottomSheetFragment eTPBottomSheetFragment, ETPContainerViewModel eTPContainerViewModel) {
        eTPBottomSheetFragment.setEtpContainerViewModel(eTPContainerViewModel);
    }

    public void injectMembers(ETPBottomSheetFragment eTPBottomSheetFragment) {
        injectSetEtpContainerViewModel(eTPBottomSheetFragment, this.p0Provider.get());
    }
}
