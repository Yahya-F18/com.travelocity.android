package com.expedia.bookings.dagger;

import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TSApolloModule_ProvidePageHeaderValueFactory implements InterfaceC86007c<String> {
    private final TSApolloModule module;

    public TSApolloModule_ProvidePageHeaderValueFactory(TSApolloModule tSApolloModule) {
        this.module = tSApolloModule;
    }

    public static TSApolloModule_ProvidePageHeaderValueFactory create(TSApolloModule tSApolloModule) {
        return new TSApolloModule_ProvidePageHeaderValueFactory(tSApolloModule);
    }

    public static String providePageHeaderValue(TSApolloModule tSApolloModule) {
        return (String) C86010f.m270122e(tSApolloModule.providePageHeaderValue());
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return providePageHeaderValue(this.module);
    }
}
