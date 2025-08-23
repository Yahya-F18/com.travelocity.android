package com.expedia.profile.fragment;

import androidx.view.C4095g1;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.personalinfo.EventHandler;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class ProfileFragment_MembersInjector implements InterfaceC53110b<ProfileFragment> {
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public ProfileFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a2, InterfaceC83974a<EventHandler> interfaceC83974a3) {
        this.viewModelProvider = interfaceC83974a;
        this.analyticsLoggerProvider = interfaceC83974a2;
        this.eventHandlerProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<ProfileFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a2, InterfaceC83974a<EventHandler> interfaceC83974a3) {
        return new ProfileFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectAnalyticsLogger(ProfileFragment profileFragment, ProfileAnalyticsLogger profileAnalyticsLogger) {
        profileFragment.analyticsLogger = profileAnalyticsLogger;
    }

    public static void injectEventHandler(ProfileFragment profileFragment, EventHandler eventHandler) {
        profileFragment.eventHandler = eventHandler;
    }

    public static void injectViewModelProvider(ProfileFragment profileFragment, C4095g1.c cVar) {
        profileFragment.viewModelProvider = cVar;
    }

    public void injectMembers(ProfileFragment profileFragment) {
        injectViewModelProvider(profileFragment, this.viewModelProvider.get());
        injectAnalyticsLogger(profileFragment, this.analyticsLoggerProvider.get());
        injectEventHandler(profileFragment, this.eventHandlerProvider.get());
    }
}
