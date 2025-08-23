package com.expedia.bookings.dagger;

import com.qualtrics.digital.Qualtrics;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SurveyModule_ProvideQualtricsFactory implements InterfaceC86007c<Qualtrics> {
    private final SurveyModule module;

    public SurveyModule_ProvideQualtricsFactory(SurveyModule surveyModule) {
        this.module = surveyModule;
    }

    public static SurveyModule_ProvideQualtricsFactory create(SurveyModule surveyModule) {
        return new SurveyModule_ProvideQualtricsFactory(surveyModule);
    }

    public static Qualtrics provideQualtrics(SurveyModule surveyModule) {
        return (Qualtrics) C86010f.m270122e(surveyModule.provideQualtrics());
    }

    @Override // xt3.InterfaceC83974a
    public Qualtrics get() {
        return provideQualtrics(this.module);
    }
}
