package com.expedia.bookings.launch.widget;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.sharedui.SharedUIInitiator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchListLogic_Factory implements InterfaceC86007c<LaunchListLogic> {
    private final InterfaceC83974a<ABTestEvaluator> abTestEvaluatorProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigurationProvider;
    private final InterfaceC83974a<FeatureSource> featureSourceProvider;
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SharedUIInitiator> sharedUIInitiatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public LaunchListLogic_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a4, InterfaceC83974a<LocaleProvider> interfaceC83974a5, InterfaceC83974a<FeatureSource> interfaceC83974a6, InterfaceC83974a<SharedUIInitiator> interfaceC83974a7) {
        this.userStateManagerProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.abTestEvaluatorProvider = interfaceC83974a3;
        this.featureConfigurationProvider = interfaceC83974a4;
        this.localeProvider = interfaceC83974a5;
        this.featureSourceProvider = interfaceC83974a6;
        this.sharedUIInitiatorProvider = interfaceC83974a7;
    }

    public static LaunchListLogic_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<ABTestEvaluator> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a4, InterfaceC83974a<LocaleProvider> interfaceC83974a5, InterfaceC83974a<FeatureSource> interfaceC83974a6, InterfaceC83974a<SharedUIInitiator> interfaceC83974a7) {
        return new LaunchListLogic_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static LaunchListLogic newInstance(IUserStateManager iUserStateManager, PointOfSaleSource pointOfSaleSource, ABTestEvaluator aBTestEvaluator, BaseFeatureConfiguration baseFeatureConfiguration, LocaleProvider localeProvider, FeatureSource featureSource, SharedUIInitiator sharedUIInitiator) {
        return new LaunchListLogic(iUserStateManager, pointOfSaleSource, aBTestEvaluator, baseFeatureConfiguration, localeProvider, featureSource, sharedUIInitiator);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchListLogic get() {
        return newInstance(this.userStateManagerProvider.get(), this.pointOfSaleSourceProvider.get(), this.abTestEvaluatorProvider.get(), this.featureConfigurationProvider.get(), this.localeProvider.get(), this.featureSourceProvider.get(), this.sharedUIInitiatorProvider.get());
    }
}
