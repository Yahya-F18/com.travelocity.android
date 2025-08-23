package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.confirmation.p078lx.LxProductTitleViewModelImpl;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideLxProductTitleViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10890xfd92fbc8 implements InterfaceC86007c<ProductTitleViewModel> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<LxProductTitleViewModelImpl> viewModelProvider;

    public C10890xfd92fbc8(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LxProductTitleViewModelImpl> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.viewModelProvider = interfaceC83974a;
    }

    public static C10890xfd92fbc8 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<LxProductTitleViewModelImpl> interfaceC83974a) {
        return new C10890xfd92fbc8(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static ProductTitleViewModel provideLxProductTitleViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, LxProductTitleViewModelImpl lxProductTitleViewModelImpl) {
        return (ProductTitleViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideLxProductTitleViewModel$trips_release(lxProductTitleViewModelImpl));
    }

    @Override // xt3.InterfaceC83974a
    public ProductTitleViewModel get() {
        return provideLxProductTitleViewModel$trips_release(this.module, this.viewModelProvider.get());
    }
}
