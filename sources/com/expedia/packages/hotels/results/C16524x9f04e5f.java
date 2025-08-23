package com.expedia.packages.hotels.results;

import com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.results.PackagesHotelFragmentModule_ProvideHotelThematicSearchCriteriaHandlerFactory */
/* loaded from: classes6.dex */
public final class C16524x9f04e5f implements InterfaceC86007c<IHotelThematicSearchCriteriaHandler> {
    private final PackagesHotelFragmentModule module;

    public C16524x9f04e5f(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        this.module = packagesHotelFragmentModule;
    }

    public static C16524x9f04e5f create(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return new C16524x9f04e5f(packagesHotelFragmentModule);
    }

    public static IHotelThematicSearchCriteriaHandler provideHotelThematicSearchCriteriaHandler(PackagesHotelFragmentModule packagesHotelFragmentModule) {
        return (IHotelThematicSearchCriteriaHandler) C86010f.m270122e(packagesHotelFragmentModule.provideHotelThematicSearchCriteriaHandler());
    }

    @Override // xt3.InterfaceC83974a
    public IHotelThematicSearchCriteriaHandler get() {
        return provideHotelThematicSearchCriteriaHandler(this.module);
    }
}
