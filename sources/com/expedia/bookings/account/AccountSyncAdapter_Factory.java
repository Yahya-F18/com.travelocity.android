package com.expedia.bookings.account;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.server.SignInResponseHandler;
import com.expedia.bookings.services.AccountSignInService;
import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccountSyncAdapter_Factory implements InterfaceC86007c<AccountSyncAdapter> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<SystemEventLogger> eventLoggerProvider;
    private final InterfaceC83974a<NonFatalLogger> loggerProvider;
    private final InterfaceC83974a<SignInResponseHandler> responseHandlerProvider;
    private final InterfaceC83974a<AccountSignInService> signInServiceProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public AccountSyncAdapter_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AccountSignInService> interfaceC83974a2, InterfaceC83974a<SignInResponseHandler> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<NonFatalLogger> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6) {
        this.contextProvider = interfaceC83974a;
        this.signInServiceProvider = interfaceC83974a2;
        this.responseHandlerProvider = interfaceC83974a3;
        this.userStateManagerProvider = interfaceC83974a4;
        this.loggerProvider = interfaceC83974a5;
        this.eventLoggerProvider = interfaceC83974a6;
    }

    public static AccountSyncAdapter_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<AccountSignInService> interfaceC83974a2, InterfaceC83974a<SignInResponseHandler> interfaceC83974a3, InterfaceC83974a<IUserStateManager> interfaceC83974a4, InterfaceC83974a<NonFatalLogger> interfaceC83974a5, InterfaceC83974a<SystemEventLogger> interfaceC83974a6) {
        return new AccountSyncAdapter_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static AccountSyncAdapter newInstance(Context context, AccountSignInService accountSignInService, SignInResponseHandler signInResponseHandler, IUserStateManager iUserStateManager, NonFatalLogger nonFatalLogger, SystemEventLogger systemEventLogger) {
        return new AccountSyncAdapter(context, accountSignInService, signInResponseHandler, iUserStateManager, nonFatalLogger, systemEventLogger);
    }

    @Override // xt3.InterfaceC83974a
    public AccountSyncAdapter get() {
        return newInstance(this.contextProvider.get(), this.signInServiceProvider.get(), this.responseHandlerProvider.get(), this.userStateManagerProvider.get(), this.loggerProvider.get(), this.eventLoggerProvider.get());
    }
}
