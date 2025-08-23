package com.expedia.communications.inbox;

import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterBucketingUtilImpl_Factory implements InterfaceC86007c<CommunicationCenterBucketingUtilImpl> {
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigurationProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CommunicationCenterBucketingUtilImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.featureConfigurationProvider = interfaceC83974a2;
    }

    public static CommunicationCenterBucketingUtilImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a2) {
        return new CommunicationCenterBucketingUtilImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CommunicationCenterBucketingUtilImpl newInstance(TnLEvaluator tnLEvaluator, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface) {
        return new CommunicationCenterBucketingUtilImpl(tnLEvaluator, baseFeatureConfigurationInterface);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterBucketingUtilImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.featureConfigurationProvider.get());
    }
}
