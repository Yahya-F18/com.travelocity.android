package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.profile.utils.ProfileErrorHandler;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class GQLFragmentCollectorImpl_Factory implements InterfaceC86007c<GQLFragmentCollectorImpl> {
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<SDUIElementConsumer> elementConsumerProvider;
    private final InterfaceC83974a<ProfileErrorHandler> errorHandlerProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<ScreenLoaderFlowProvider> loaderFlowProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<FragmentsToElementsResolver> transformerProvider;

    public GQLFragmentCollectorImpl_Factory(InterfaceC83974a<SDUIElementConsumer> interfaceC83974a, InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a2, InterfaceC83974a<ProfileErrorHandler> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a7) {
        this.elementConsumerProvider = interfaceC83974a;
        this.transformerProvider = interfaceC83974a2;
        this.errorHandlerProvider = interfaceC83974a3;
        this.coroutineHelperProvider = interfaceC83974a4;
        this.ioCoroutineDispatcherProvider = interfaceC83974a5;
        this.mainCoroutineDispatcherProvider = interfaceC83974a6;
        this.loaderFlowProvider = interfaceC83974a7;
    }

    public static GQLFragmentCollectorImpl_Factory create(InterfaceC83974a<SDUIElementConsumer> interfaceC83974a, InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a2, InterfaceC83974a<ProfileErrorHandler> interfaceC83974a3, InterfaceC83974a<CoroutineHelper> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<AbstractC84087k0> interfaceC83974a6, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a7) {
        return new GQLFragmentCollectorImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static GQLFragmentCollectorImpl newInstance(SDUIElementConsumer sDUIElementConsumer, FragmentsToElementsResolver fragmentsToElementsResolver, ProfileErrorHandler profileErrorHandler, CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, ScreenLoaderFlowProvider screenLoaderFlowProvider) {
        return new GQLFragmentCollectorImpl(sDUIElementConsumer, fragmentsToElementsResolver, profileErrorHandler, coroutineHelper, abstractC84087k0, abstractC84087k02, screenLoaderFlowProvider);
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentCollectorImpl get() {
        return newInstance(this.elementConsumerProvider.get(), this.transformerProvider.get(), this.errorHandlerProvider.get(), this.coroutineHelperProvider.get(), this.ioCoroutineDispatcherProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.loaderFlowProvider.get());
    }
}
