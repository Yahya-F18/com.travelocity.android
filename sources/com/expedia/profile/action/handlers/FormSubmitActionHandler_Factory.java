package com.expedia.profile.action.handlers;

import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.utils.AnalyticsHolder;
import com.expedia.profile.utils.InputHolder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormSubmitActionHandler_Factory implements InterfaceC86007c<FormSubmitActionHandler> {
    private final InterfaceC83974a<AnalyticsHolder> analyticsHolderProvider;
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<GQLFragmentCollector> fragmentCollectorProvider;
    private final InterfaceC83974a<GQLFragmentSubmitSource> fragmentSourceProvider;
    private final InterfaceC83974a<InputHolder> inputHolderProvider;

    public FormSubmitActionHandler_Factory(InterfaceC83974a<InputHolder> interfaceC83974a, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a2, InterfaceC83974a<GQLFragmentSubmitSource> interfaceC83974a3, InterfaceC83974a<AnalyticsHolder> interfaceC83974a4, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a5) {
        this.inputHolderProvider = interfaceC83974a;
        this.fragmentCollectorProvider = interfaceC83974a2;
        this.fragmentSourceProvider = interfaceC83974a3;
        this.analyticsHolderProvider = interfaceC83974a4;
        this.analyticsLoggerProvider = interfaceC83974a5;
    }

    public static FormSubmitActionHandler_Factory create(InterfaceC83974a<InputHolder> interfaceC83974a, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a2, InterfaceC83974a<GQLFragmentSubmitSource> interfaceC83974a3, InterfaceC83974a<AnalyticsHolder> interfaceC83974a4, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a5) {
        return new FormSubmitActionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FormSubmitActionHandler newInstance(InputHolder inputHolder, GQLFragmentCollector gQLFragmentCollector, GQLFragmentSubmitSource gQLFragmentSubmitSource, AnalyticsHolder analyticsHolder, ProfileAnalyticsLogger profileAnalyticsLogger) {
        return new FormSubmitActionHandler(inputHolder, gQLFragmentCollector, gQLFragmentSubmitSource, analyticsHolder, profileAnalyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public FormSubmitActionHandler get() {
        return newInstance(this.inputHolderProvider.get(), this.fragmentCollectorProvider.get(), this.fragmentSourceProvider.get(), this.analyticsHolderProvider.get(), this.analyticsLoggerProvider.get());
    }
}
