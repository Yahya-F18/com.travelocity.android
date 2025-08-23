package com.expedia.profile.personalinfo;

import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.utils.UDSDialogBuilder;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LegacyProfileErrorHandler_Factory implements InterfaceC86007c<LegacyProfileErrorHandler> {
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<CoroutineHelper> coroutineHelperProvider;
    private final InterfaceC83974a<UDSDialogBuilder> dialogBuilderProvider;
    private final InterfaceC83974a<SDUIElementConsumer> elementConsumerProvider;
    private final InterfaceC83974a<FragmentManager> fragmentManagerProvider;
    private final InterfaceC83974a<AbstractC84087k0> ioCoroutineDispatcherProvider;
    private final InterfaceC83974a<ProfileErrorScreenBuilder> profileErrorScreenBuilderProvider;

    public LegacyProfileErrorHandler_Factory(InterfaceC83974a<UDSDialogBuilder> interfaceC83974a, InterfaceC83974a<FragmentManager> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<ProfileErrorScreenBuilder> interfaceC83974a6, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a7) {
        this.dialogBuilderProvider = interfaceC83974a;
        this.fragmentManagerProvider = interfaceC83974a2;
        this.coroutineHelperProvider = interfaceC83974a3;
        this.elementConsumerProvider = interfaceC83974a4;
        this.ioCoroutineDispatcherProvider = interfaceC83974a5;
        this.profileErrorScreenBuilderProvider = interfaceC83974a6;
        this.analyticsLoggerProvider = interfaceC83974a7;
    }

    public static LegacyProfileErrorHandler_Factory create(InterfaceC83974a<UDSDialogBuilder> interfaceC83974a, InterfaceC83974a<FragmentManager> interfaceC83974a2, InterfaceC83974a<CoroutineHelper> interfaceC83974a3, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a4, InterfaceC83974a<AbstractC84087k0> interfaceC83974a5, InterfaceC83974a<ProfileErrorScreenBuilder> interfaceC83974a6, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a7) {
        return new LegacyProfileErrorHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static LegacyProfileErrorHandler newInstance(UDSDialogBuilder uDSDialogBuilder, FragmentManager fragmentManager, CoroutineHelper coroutineHelper, SDUIElementConsumer sDUIElementConsumer, AbstractC84087k0 abstractC84087k0, ProfileErrorScreenBuilder profileErrorScreenBuilder, ProfileAnalyticsLogger profileAnalyticsLogger) {
        return new LegacyProfileErrorHandler(uDSDialogBuilder, fragmentManager, coroutineHelper, sDUIElementConsumer, abstractC84087k0, profileErrorScreenBuilder, profileAnalyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public LegacyProfileErrorHandler get() {
        return newInstance(this.dialogBuilderProvider.get(), this.fragmentManagerProvider.get(), this.coroutineHelperProvider.get(), this.elementConsumerProvider.get(), this.ioCoroutineDispatcherProvider.get(), this.profileErrorScreenBuilderProvider.get(), this.analyticsLoggerProvider.get());
    }
}
