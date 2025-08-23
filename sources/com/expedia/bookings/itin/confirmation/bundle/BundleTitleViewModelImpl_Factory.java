package com.expedia.bookings.itin.confirmation.bundle;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BundleTitleViewModelImpl_Factory implements InterfaceC86007c<BundleTitleViewModelImpl> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public BundleTitleViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        this.repositoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.fetchResourcesProvider = interfaceC83974a3;
    }

    public static BundleTitleViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<IFetchResources> interfaceC83974a3) {
        return new BundleTitleViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static BundleTitleViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, StringSource stringSource, IFetchResources iFetchResources) {
        return new BundleTitleViewModelImpl(itinConfirmationRepository, stringSource, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public BundleTitleViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.stringSourceProvider.get(), this.fetchResourcesProvider.get());
    }
}
