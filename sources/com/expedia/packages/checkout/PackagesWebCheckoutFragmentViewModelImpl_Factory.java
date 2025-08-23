package com.expedia.packages.checkout;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesWebCheckoutFragmentViewModelImpl_Factory implements InterfaceC86007c<PackagesWebCheckoutFragmentViewModelImpl> {
    private final InterfaceC83974a<PackagesWebCheckoutViewViewModel> webCkoViewVMProvider;

    public PackagesWebCheckoutFragmentViewModelImpl_Factory(InterfaceC83974a<PackagesWebCheckoutViewViewModel> interfaceC83974a) {
        this.webCkoViewVMProvider = interfaceC83974a;
    }

    public static PackagesWebCheckoutFragmentViewModelImpl_Factory create(InterfaceC83974a<PackagesWebCheckoutViewViewModel> interfaceC83974a) {
        return new PackagesWebCheckoutFragmentViewModelImpl_Factory(interfaceC83974a);
    }

    public static PackagesWebCheckoutFragmentViewModelImpl newInstance(PackagesWebCheckoutViewViewModel packagesWebCheckoutViewViewModel) {
        return new PackagesWebCheckoutFragmentViewModelImpl(packagesWebCheckoutViewViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesWebCheckoutFragmentViewModelImpl get() {
        return newInstance(this.webCkoViewVMProvider.get());
    }
}
