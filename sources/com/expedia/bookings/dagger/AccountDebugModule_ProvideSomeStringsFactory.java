package com.expedia.bookings.dagger;

import java.util.Set;
import tm.UniversalProfileDashboardMessagingCard;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AccountDebugModule_ProvideSomeStringsFactory implements InterfaceC86007c<Set<UniversalProfileDashboardMessagingCard>> {
    private final AccountDebugModule module;

    public AccountDebugModule_ProvideSomeStringsFactory(AccountDebugModule accountDebugModule) {
        this.module = accountDebugModule;
    }

    public static AccountDebugModule_ProvideSomeStringsFactory create(AccountDebugModule accountDebugModule) {
        return new AccountDebugModule_ProvideSomeStringsFactory(accountDebugModule);
    }

    public static Set<UniversalProfileDashboardMessagingCard> provideSomeStrings(AccountDebugModule accountDebugModule) {
        return (Set) C86010f.m270122e(accountDebugModule.provideSomeStrings());
    }

    @Override // xt3.InterfaceC83974a
    public Set<UniversalProfileDashboardMessagingCard> get() {
        return provideSomeStrings(this.module);
    }
}
