package com.expedia.bookings.dagger;

import com.expedia.profile.account.DebugActionHandler;
import com.expedia.profile.account.DebugActionHandlerNoOp;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AccountDebugModule_ProvideDebugActionHandlerFactory implements InterfaceC86007c<DebugActionHandler> {
    private final AccountDebugModule module;
    private final InterfaceC83974a<DebugActionHandlerNoOp> noOpProvider;

    public AccountDebugModule_ProvideDebugActionHandlerFactory(AccountDebugModule accountDebugModule, InterfaceC83974a<DebugActionHandlerNoOp> interfaceC83974a) {
        this.module = accountDebugModule;
        this.noOpProvider = interfaceC83974a;
    }

    public static AccountDebugModule_ProvideDebugActionHandlerFactory create(AccountDebugModule accountDebugModule, InterfaceC83974a<DebugActionHandlerNoOp> interfaceC83974a) {
        return new AccountDebugModule_ProvideDebugActionHandlerFactory(accountDebugModule, interfaceC83974a);
    }

    public static DebugActionHandler provideDebugActionHandler(AccountDebugModule accountDebugModule, DebugActionHandlerNoOp debugActionHandlerNoOp) {
        return (DebugActionHandler) C86010f.m270122e(accountDebugModule.provideDebugActionHandler(debugActionHandlerNoOp));
    }

    @Override // xt3.InterfaceC83974a
    public DebugActionHandler get() {
        return provideDebugActionHandler(this.module, this.noOpProvider.get());
    }
}
