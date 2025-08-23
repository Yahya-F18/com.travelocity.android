package com.expedia.communications.p109vm;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import com.expedia.communications.util.OptionalContextInputSource;
import sz2.InterfaceC71247a;
import ur1.InterfaceC76256c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InboxViewModelImpl_Factory implements InterfaceC86007c<InboxViewModelImpl> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<InterfaceC76256c> clickProviderActionHandlerProvider;
    private final InterfaceC83974a<CommunicationCenterAppContextSource> communicationCenterAppContextSourceProvider;
    private final InterfaceC83974a<InterfaceC71247a> notificationPermissionRequesterProvider;
    private final InterfaceC83974a<OptionalContextInputSource> optionalContextInputSourceProvider;

    public InboxViewModelImpl_Factory(InterfaceC83974a<InterfaceC76256c> interfaceC83974a, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a2, InterfaceC83974a<OptionalContextInputSource> interfaceC83974a3, InterfaceC83974a<InterfaceC71247a> interfaceC83974a4, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6) {
        this.clickProviderActionHandlerProvider = interfaceC83974a;
        this.communicationCenterAppContextSourceProvider = interfaceC83974a2;
        this.optionalContextInputSourceProvider = interfaceC83974a3;
        this.notificationPermissionRequesterProvider = interfaceC83974a4;
        this.bucketingUtilProvider = interfaceC83974a5;
        this.buildConfigProvider = interfaceC83974a6;
    }

    public static InboxViewModelImpl_Factory create(InterfaceC83974a<InterfaceC76256c> interfaceC83974a, InterfaceC83974a<CommunicationCenterAppContextSource> interfaceC83974a2, InterfaceC83974a<OptionalContextInputSource> interfaceC83974a3, InterfaceC83974a<InterfaceC71247a> interfaceC83974a4, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a5, InterfaceC83974a<BuildConfigProvider> interfaceC83974a6) {
        return new InboxViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static InboxViewModelImpl newInstance(InterfaceC76256c interfaceC76256c, CommunicationCenterAppContextSource communicationCenterAppContextSource, OptionalContextInputSource optionalContextInputSource, InterfaceC71247a interfaceC71247a, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, BuildConfigProvider buildConfigProvider) {
        return new InboxViewModelImpl(interfaceC76256c, communicationCenterAppContextSource, optionalContextInputSource, interfaceC71247a, communicationCenterBucketingUtil, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public InboxViewModelImpl get() {
        return newInstance(this.clickProviderActionHandlerProvider.get(), this.communicationCenterAppContextSourceProvider.get(), this.optionalContextInputSourceProvider.get(), this.notificationPermissionRequesterProvider.get(), this.bucketingUtilProvider.get(), this.buildConfigProvider.get());
    }
}
