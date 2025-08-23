package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.common.SpacingViewModel;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideConfirmationSpacingViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10836x9069cbc3 implements InterfaceC86007c<Function1<Integer, SpacingViewModel>> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final ItinConfirmationScreenModule module;

    public C10836x9069cbc3(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.fetchResourcesProvider = interfaceC83974a;
    }

    public static C10836x9069cbc3 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new C10836x9069cbc3(itinConfirmationScreenModule, interfaceC83974a);
    }

    public static Function1<Integer, SpacingViewModel> provideConfirmationSpacingViewModelFactory$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, IFetchResources iFetchResources) {
        return (Function1) C86010f.m270122e(itinConfirmationScreenModule.provideConfirmationSpacingViewModelFactory$trips_release(iFetchResources));
    }

    @Override // xt3.InterfaceC83974a
    public Function1<Integer, SpacingViewModel> get() {
        return provideConfirmationSpacingViewModelFactory$trips_release(this.module, this.fetchResourcesProvider.get());
    }
}
