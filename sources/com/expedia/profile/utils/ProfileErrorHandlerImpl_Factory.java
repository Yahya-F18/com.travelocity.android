package com.expedia.profile.utils;

import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.personalinfo.ProfileErrorScreenBuilder;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileErrorHandlerImpl_Factory implements InterfaceC86007c<ProfileErrorHandlerImpl> {
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<SDUIElementConsumer> elementConsumerProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<NetworkDialogFlowProvider> networkDialogFlowProvider;
    private final InterfaceC83974a<ProfileErrorScreenBuilder> profileErrorScreenBuilderProvider;

    public ProfileErrorHandlerImpl_Factory(InterfaceC83974a<CoroutineHelper> interfaceC83974a, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<ProfileErrorScreenBuilder> interfaceC83974a5, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a6, InterfaceC83974a<NetworkDialogFlowProvider> interfaceC83974a7) {
        this.coroutineHelperProvider = interfaceC83974a;
        this.elementConsumerProvider = interfaceC83974a2;
        this.ioCoroutineDispatcherProvider = interfaceC83974a3;
        this.mainCoroutineDispatcherProvider = interfaceC83974a4;
        this.profileErrorScreenBuilderProvider = interfaceC83974a5;
        this.analyticsLoggerProvider = interfaceC83974a6;
        this.networkDialogFlowProvider = interfaceC83974a7;
    }

    public static ProfileErrorHandlerImpl_Factory create(InterfaceC83974a<CoroutineHelper> interfaceC83974a, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a2, InterfaceC83974a<AbstractC84087k0> interfaceC83974a3, InterfaceC83974a<AbstractC84087k0> interfaceC83974a4, InterfaceC83974a<ProfileErrorScreenBuilder> interfaceC83974a5, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a6, InterfaceC83974a<NetworkDialogFlowProvider> interfaceC83974a7) {
        return new ProfileErrorHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static ProfileErrorHandlerImpl newInstance(CoroutineHelper coroutineHelper, SDUIElementConsumer sDUIElementConsumer, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, ProfileErrorScreenBuilder profileErrorScreenBuilder, ProfileAnalyticsLogger profileAnalyticsLogger, NetworkDialogFlowProvider networkDialogFlowProvider) {
        return new ProfileErrorHandlerImpl(coroutineHelper, sDUIElementConsumer, abstractC84087k0, abstractC84087k02, profileErrorScreenBuilder, profileAnalyticsLogger, networkDialogFlowProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileErrorHandlerImpl get() {
        return newInstance(this.coroutineHelperProvider.get(), this.elementConsumerProvider.get(), this.ioCoroutineDispatcherProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.profileErrorScreenBuilderProvider.get(), this.analyticsLoggerProvider.get(), this.networkDialogFlowProvider.get());
    }
}
