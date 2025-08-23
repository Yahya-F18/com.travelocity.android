package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.survey.QualtricsInitializer;
import com.expedia.bookings.survey.SurveyAdapter;
import com.qualtrics.digital.Qualtrics;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SurveyModule_ProvideFeedbackSDKFactory implements InterfaceC86007c<SurveyAdapter> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final SurveyModule module;
    private final InterfaceC83974a<QualtricsInitializer> qualtricsInitializerProvider;
    private final InterfaceC83974a<Qualtrics> qualtricsProvider;

    public SurveyModule_ProvideFeedbackSDKFactory(SurveyModule surveyModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<Qualtrics> interfaceC83974a3, InterfaceC83974a<QualtricsInitializer> interfaceC83974a4) {
        this.module = surveyModule;
        this.contextProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.qualtricsProvider = interfaceC83974a3;
        this.qualtricsInitializerProvider = interfaceC83974a4;
    }

    public static SurveyModule_ProvideFeedbackSDKFactory create(SurveyModule surveyModule, InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<Qualtrics> interfaceC83974a3, InterfaceC83974a<QualtricsInitializer> interfaceC83974a4) {
        return new SurveyModule_ProvideFeedbackSDKFactory(surveyModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static SurveyAdapter provideFeedbackSDK(SurveyModule surveyModule, Context context, DeviceUserAgentIdProvider deviceUserAgentIdProvider, Qualtrics qualtrics, QualtricsInitializer qualtricsInitializer) {
        return (SurveyAdapter) C86010f.m270122e(surveyModule.provideFeedbackSDK(context, deviceUserAgentIdProvider, qualtrics, qualtricsInitializer));
    }

    @Override // xt3.InterfaceC83974a
    public SurveyAdapter get() {
        return provideFeedbackSDK(this.module, this.contextProvider.get(), this.duaidProvider.get(), this.qualtricsProvider.get(), this.qualtricsInitializerProvider.get());
    }
}
