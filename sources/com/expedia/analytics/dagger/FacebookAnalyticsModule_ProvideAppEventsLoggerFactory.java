package com.expedia.analytics.dagger;

import android.content.Context;
import xt3.InterfaceC83974a;
import yh3.C85472o;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FacebookAnalyticsModule_ProvideAppEventsLoggerFactory implements InterfaceC86007c<C85472o> {
    private final InterfaceC83974a<Context> contextProvider;
    private final FacebookAnalyticsModule module;

    public FacebookAnalyticsModule_ProvideAppEventsLoggerFactory(FacebookAnalyticsModule facebookAnalyticsModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = facebookAnalyticsModule;
        this.contextProvider = interfaceC83974a;
    }

    public static FacebookAnalyticsModule_ProvideAppEventsLoggerFactory create(FacebookAnalyticsModule facebookAnalyticsModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new FacebookAnalyticsModule_ProvideAppEventsLoggerFactory(facebookAnalyticsModule, interfaceC83974a);
    }

    public static C85472o provideAppEventsLogger(FacebookAnalyticsModule facebookAnalyticsModule, Context context) {
        return (C85472o) C86010f.m270122e(facebookAnalyticsModule.provideAppEventsLogger(context));
    }

    @Override // xt3.InterfaceC83974a
    public C85472o get() {
        return provideAppEventsLogger(this.module, this.contextProvider.get());
    }
}
