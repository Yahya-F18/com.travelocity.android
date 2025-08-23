package com.expedia.bookings.dagger;

import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.survey.SurveyAdapter;
import com.qualtrics.digital.Qualtrics;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SurveyModule_ProvideQualtricsSurveyFactory implements InterfaceC86007c<QualtricsSurvey> {
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final SurveyModule module;
    private final InterfaceC83974a<Qualtrics> qualtricsProvider;
    private final InterfaceC83974a<SurveyAdapter> surveyAdapterProvider;

    public SurveyModule_ProvideQualtricsSurveyFactory(SurveyModule surveyModule, InterfaceC83974a<LocaleProvider> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<Qualtrics> interfaceC83974a3, InterfaceC83974a<SurveyAdapter> interfaceC83974a4) {
        this.module = surveyModule;
        this.localeProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.qualtricsProvider = interfaceC83974a3;
        this.surveyAdapterProvider = interfaceC83974a4;
    }

    public static SurveyModule_ProvideQualtricsSurveyFactory create(SurveyModule surveyModule, InterfaceC83974a<LocaleProvider> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<Qualtrics> interfaceC83974a3, InterfaceC83974a<SurveyAdapter> interfaceC83974a4) {
        return new SurveyModule_ProvideQualtricsSurveyFactory(surveyModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static QualtricsSurvey provideQualtricsSurvey(SurveyModule surveyModule, LocaleProvider localeProvider, DeviceUserAgentIdProvider deviceUserAgentIdProvider, Qualtrics qualtrics, SurveyAdapter surveyAdapter) {
        return (QualtricsSurvey) C86010f.m270122e(surveyModule.provideQualtricsSurvey(localeProvider, deviceUserAgentIdProvider, qualtrics, surveyAdapter));
    }

    @Override // xt3.InterfaceC83974a
    public QualtricsSurvey get() {
        return provideQualtricsSurvey(this.module, this.localeProvider.get(), this.duaidProvider.get(), this.qualtricsProvider.get(), this.surveyAdapterProvider.get());
    }
}
