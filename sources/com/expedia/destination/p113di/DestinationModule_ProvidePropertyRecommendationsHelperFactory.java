package com.expedia.destination.p113di;

import com.expedia.destination.utils.PropertyRecommendationsHelper;
import com.expedia.destination.utils.PropertyRecommendationsHelperImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class DestinationModule_ProvidePropertyRecommendationsHelperFactory implements InterfaceC86007c<PropertyRecommendationsHelper> {
    private final InterfaceC83974a<PropertyRecommendationsHelperImpl> implProvider;

    public DestinationModule_ProvidePropertyRecommendationsHelperFactory(InterfaceC83974a<PropertyRecommendationsHelperImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static DestinationModule_ProvidePropertyRecommendationsHelperFactory create(InterfaceC83974a<PropertyRecommendationsHelperImpl> interfaceC83974a) {
        return new DestinationModule_ProvidePropertyRecommendationsHelperFactory(interfaceC83974a);
    }

    public static PropertyRecommendationsHelper providePropertyRecommendationsHelper(PropertyRecommendationsHelperImpl propertyRecommendationsHelperImpl) {
        return (PropertyRecommendationsHelper) C86010f.m270122e(DestinationModule.INSTANCE.providePropertyRecommendationsHelper(propertyRecommendationsHelperImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PropertyRecommendationsHelper get() {
        return providePropertyRecommendationsHelper(this.implProvider.get());
    }
}
