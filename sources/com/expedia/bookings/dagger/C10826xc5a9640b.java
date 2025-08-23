package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.bundle.BundleTitleViewModelImpl;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideBundleTitleViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10826xc5a9640b implements InterfaceC86007c<ProductTitleViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<BundleTitleViewModelImpl> viewModelProvider;

    public C10826xc5a9640b(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<BundleTitleViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10826xc5a9640b create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<BundleTitleViewModelImpl> interfaceC83974a) {
        return new C10826xc5a9640b(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ProductTitleViewModel provideBundleTitleViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, BundleTitleViewModelImpl bundleTitleViewModelImpl) {
        return (ProductTitleViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideBundleTitleViewModel$trips_release(bundleTitleViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProductTitleViewModel get() {
        return provideBundleTitleViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
