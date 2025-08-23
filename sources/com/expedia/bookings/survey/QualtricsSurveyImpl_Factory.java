package com.expedia.bookings.survey;

import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.qualtrics.digital.Qualtrics;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class QualtricsSurveyImpl_Factory implements InterfaceC86007c<QualtricsSurveyImpl> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final InterfaceC83974a<Qualtrics> qualtricsProvider;
    private final InterfaceC83974a<SurveyAdapter> surveyProvider;

    public QualtricsSurveyImpl_Factory(InterfaceC83974a<LocaleProvider> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<Qualtrics> interfaceC83974a3, InterfaceC83974a<SurveyAdapter> interfaceC83974a4) {
        this.localeProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.qualtricsProvider = interfaceC83974a3;
        this.surveyProvider = interfaceC83974a4;
    }

    public static QualtricsSurveyImpl_Factory create(InterfaceC83974a<LocaleProvider> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<Qualtrics> interfaceC83974a3, InterfaceC83974a<SurveyAdapter> interfaceC83974a4) {
        return new QualtricsSurveyImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static QualtricsSurveyImpl newInstance(LocaleProvider localeProvider, DeviceUserAgentIdProvider deviceUserAgentIdProvider, Qualtrics qualtrics, SurveyAdapter surveyAdapter) {
        return new QualtricsSurveyImpl(localeProvider, deviceUserAgentIdProvider, qualtrics, surveyAdapter);
    }

    @Override // xt3.InterfaceC83974a
    public QualtricsSurveyImpl get() {
        return newInstance(this.localeProvider.get(), this.duaidProvider.get(), this.qualtricsProvider.get(), this.surveyProvider.get());
    }
}
