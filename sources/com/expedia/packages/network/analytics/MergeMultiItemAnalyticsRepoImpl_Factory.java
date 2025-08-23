package com.expedia.packages.network.analytics;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class MergeMultiItemAnalyticsRepoImpl_Factory implements InterfaceC86007c<MergeMultiItemAnalyticsRepoImpl> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public MergeMultiItemAnalyticsRepoImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static MergeMultiItemAnalyticsRepoImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new MergeMultiItemAnalyticsRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static MergeMultiItemAnalyticsRepoImpl newInstance(C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return new MergeMultiItemAnalyticsRepoImpl(c43325c, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public MergeMultiItemAnalyticsRepoImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.contextInputProvider.get());
    }
}
