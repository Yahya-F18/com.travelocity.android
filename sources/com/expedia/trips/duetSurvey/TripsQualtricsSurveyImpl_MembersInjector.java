package com.expedia.trips.duetSurvey;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class TripsQualtricsSurveyImpl_MembersInjector implements InterfaceC53110b<TripsQualtricsSurveyImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripsQualtricsSurveyImpl_MembersInjector(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.buildConfigProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<TripsQualtricsSurveyImpl> create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new TripsQualtricsSurveyImpl_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectBuildConfigProvider(TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl, BuildConfigProvider buildConfigProvider) {
        tripsQualtricsSurveyImpl.buildConfigProvider = buildConfigProvider;
    }

    public static void injectUserState(TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl, UserState userState) {
        tripsQualtricsSurveyImpl.userState = userState;
    }

    public void injectMembers(TripsQualtricsSurveyImpl tripsQualtricsSurveyImpl) {
        injectBuildConfigProvider(tripsQualtricsSurveyImpl, this.buildConfigProvider.get());
        injectUserState(tripsQualtricsSurveyImpl, this.userStateProvider.get());
    }
}
