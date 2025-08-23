package com.expedia.bookings.itin.confirmation.celebratoryheader;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CelebratoryHeaderViewModelImpl_Factory implements InterfaceC86007c<CelebratoryHeaderViewModelImpl> {
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public CelebratoryHeaderViewModelImpl_Factory(InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.featureConfigProvider = interfaceC83974a;
        this.repositoryProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static CelebratoryHeaderViewModelImpl_Factory create(InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new CelebratoryHeaderViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CelebratoryHeaderViewModelImpl newInstance(BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, ItinConfirmationRepository itinConfirmationRepository, StringSource stringSource) {
        return new CelebratoryHeaderViewModelImpl(baseFeatureConfigurationInterface, itinConfirmationRepository, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public CelebratoryHeaderViewModelImpl get() {
        return newInstance(this.featureConfigProvider.get(), this.repositoryProvider.get(), this.stringSourceProvider.get());
    }
}
