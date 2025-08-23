package com.expedia.hotels.infosite.etp.p118vm;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ETPContainerViewModel_Factory implements InterfaceC86007c<ETPContainerViewModel> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<IFetchResources> resourcesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ETPContainerViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4) {
        this.stringSourceProvider = interfaceC83974a;
        this.resourcesProvider = interfaceC83974a2;
        this.abTestEvaluatorProvider = interfaceC83974a3;
        this.featureSourceProvider = interfaceC83974a4;
    }

    public static ETPContainerViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<FeatureSource> interfaceC83974a4) {
        return new ETPContainerViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ETPContainerViewModel newInstance(StringSource stringSource, IFetchResources iFetchResources, ABTestEvaluator aBTestEvaluator, FeatureSource featureSource) {
        return new ETPContainerViewModel(stringSource, iFetchResources, aBTestEvaluator, featureSource);
    }

    @Override // xt3.InterfaceC83974a
    public ETPContainerViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.resourcesProvider.get(), this.abTestEvaluatorProvider.get(), this.featureSourceProvider.get());
    }
}
