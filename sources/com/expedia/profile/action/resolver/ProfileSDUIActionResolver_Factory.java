package com.expedia.profile.action.resolver;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileSDUIActionResolver_Factory implements InterfaceC86007c<ProfileSDUIActionResolver> {
    private final InterfaceC83974a<ProfileAnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<Map<Class<? extends SDUIAction>, InterfaceC83974a<ActionHandler>>> handlersMapProvider;

    public ProfileSDUIActionResolver_Factory(InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a, InterfaceC83974a<Map<Class<? extends SDUIAction>, InterfaceC83974a<ActionHandler>>> interfaceC83974a2) {
        this.analyticsLoggerProvider = interfaceC83974a;
        this.handlersMapProvider = interfaceC83974a2;
    }

    public static ProfileSDUIActionResolver_Factory create(InterfaceC83974a<ProfileAnalyticsLogger> interfaceC83974a, InterfaceC83974a<Map<Class<? extends SDUIAction>, InterfaceC83974a<ActionHandler>>> interfaceC83974a2) {
        return new ProfileSDUIActionResolver_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProfileSDUIActionResolver newInstance(ProfileAnalyticsLogger profileAnalyticsLogger, Map<Class<? extends SDUIAction>, InterfaceC83974a<ActionHandler>> map) {
        return new ProfileSDUIActionResolver(profileAnalyticsLogger, map);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileSDUIActionResolver get() {
        return newInstance(this.analyticsLoggerProvider.get(), this.handlersMapProvider.get());
    }
}
