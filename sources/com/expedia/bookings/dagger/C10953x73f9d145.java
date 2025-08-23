package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.common.SpacingViewModel;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideTripFolderSpacingViewModelFactory$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10953x73f9d145 implements InterfaceC86007c<Function1<Integer, SpacingViewModel>> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final ItinScreenModule module;

    public C10953x73f9d145(ItinScreenModule itinScreenModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        this.module = itinScreenModule;
        this.fetchResourcesProvider = interfaceC83974a;
    }

    public static C10953x73f9d145 create(ItinScreenModule itinScreenModule, InterfaceC83974a<IFetchResources> interfaceC83974a) {
        return new C10953x73f9d145(itinScreenModule, interfaceC83974a);
    }

    /* renamed from: provideTripFolderSpacingViewModelFactory$project_travelocityRelease */
    public static Function1<Integer, SpacingViewModel> m40778xb18e7f1c(ItinScreenModule itinScreenModule, IFetchResources iFetchResources) {
        return (Function1) C86010f.m270122e(itinScreenModule.m40762xb18e7f1c(iFetchResources));
    }

    @Override // xt3.InterfaceC83974a
    public Function1<Integer, SpacingViewModel> get() {
        return m40778xb18e7f1c(this.module, this.fetchResourcesProvider.get());
    }
}
