package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.action.handlers.AccountDeleteFormActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DeleteAccountModule_ProvideDeleteAccountFormActionHandlerFactory implements InterfaceC86007c<ActionHandler> {
    private final InterfaceC83974a<AccountDeleteFormActionHandler> handlerProvider;
    private final DeleteAccountModule module;

    public DeleteAccountModule_ProvideDeleteAccountFormActionHandlerFactory(DeleteAccountModule deleteAccountModule, InterfaceC83974a<AccountDeleteFormActionHandler> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.handlerProvider = interfaceC83974a;
    }

    public static DeleteAccountModule_ProvideDeleteAccountFormActionHandlerFactory create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<AccountDeleteFormActionHandler> interfaceC83974a) {
        return new DeleteAccountModule_ProvideDeleteAccountFormActionHandlerFactory(deleteAccountModule, interfaceC83974a);
    }

    public static ActionHandler provideDeleteAccountFormActionHandler(DeleteAccountModule deleteAccountModule, AccountDeleteFormActionHandler accountDeleteFormActionHandler) {
        return (ActionHandler) C86010f.m270122e(deleteAccountModule.provideDeleteAccountFormActionHandler(accountDeleteFormActionHandler));
    }

    @Override // xt3.InterfaceC83974a
    public ActionHandler get() {
        return provideDeleteAccountFormActionHandler(this.module, this.handlerProvider.get());
    }
}
