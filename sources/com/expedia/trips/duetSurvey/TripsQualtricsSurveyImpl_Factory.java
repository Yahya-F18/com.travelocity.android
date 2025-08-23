package com.expedia.trips.duetSurvey;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsSurvey;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsQualtricsSurveyImpl_Factory implements InterfaceC86007c<TripsQualtricsSurveyImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<QualtricsSurvey> surveyProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripsQualtricsSurveyImpl_Factory(InterfaceC83974a<QualtricsSurvey> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3) {
        this.surveyProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
        this.userStateProvider = interfaceC83974a3;
    }

    public static TripsQualtricsSurveyImpl_Factory create(InterfaceC83974a<QualtricsSurvey> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3) {
        return new TripsQualtricsSurveyImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsQualtricsSurveyImpl newInstance(QualtricsSurvey qualtricsSurvey) {
        return new TripsQualtricsSurveyImpl(qualtricsSurvey);
    }

    @Override // xt3.InterfaceC83974a
    public TripsQualtricsSurveyImpl get() {
        TripsQualtricsSurveyImpl tripsQualtricsSurveyImplNewInstance = newInstance(this.surveyProvider.get());
        TripsQualtricsSurveyImpl_MembersInjector.injectBuildConfigProvider(tripsQualtricsSurveyImplNewInstance, this.buildConfigProvider.get());
        TripsQualtricsSurveyImpl_MembersInjector.injectUserState(tripsQualtricsSurveyImplNewInstance, this.userStateProvider.get());
        return tripsQualtricsSurveyImplNewInstance;
    }
}
