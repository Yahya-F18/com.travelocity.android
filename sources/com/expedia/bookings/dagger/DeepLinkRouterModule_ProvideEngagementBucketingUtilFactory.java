package com.expedia.bookings.dagger;

import com.expedia.bookings.engagement.util.EngagementBucketingUtil;
import com.expedia.bookings.engagement.util.EngagementBucketingUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class DeepLinkRouterModule_ProvideEngagementBucketingUtilFactory implements InterfaceC86007c<EngagementBucketingUtil> {
    private final InterfaceC83974a<EngagementBucketingUtilImpl> implProvider;
    private final DeepLinkRouterModule module;

    public DeepLinkRouterModule_ProvideEngagementBucketingUtilFactory(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<EngagementBucketingUtilImpl> interfaceC83974a) {
        this.module = deepLinkRouterModule;
        this.implProvider = interfaceC83974a;
    }

    public static DeepLinkRouterModule_ProvideEngagementBucketingUtilFactory create(DeepLinkRouterModule deepLinkRouterModule, InterfaceC83974a<EngagementBucketingUtilImpl> interfaceC83974a) {
        return new DeepLinkRouterModule_ProvideEngagementBucketingUtilFactory(deepLinkRouterModule, interfaceC83974a);
    }

    public static EngagementBucketingUtil provideEngagementBucketingUtil(DeepLinkRouterModule deepLinkRouterModule, EngagementBucketingUtilImpl engagementBucketingUtilImpl) {
        return (EngagementBucketingUtil) C86010f.m270122e(deepLinkRouterModule.provideEngagementBucketingUtil(engagementBucketingUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public EngagementBucketingUtil get() {
        return provideEngagementBucketingUtil(this.module, this.implProvider.get());
    }
}
