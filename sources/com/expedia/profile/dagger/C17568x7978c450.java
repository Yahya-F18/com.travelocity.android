package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.action.handlers.AccountDeleteFormActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.profile.dagger.DeleteAccountModule_ProvideDeleteAccountSDUISignOutActionHandlerFactory */
/* loaded from: classes6.dex */
public final class C17568x7978c450 implements InterfaceC86007c<ActionHandler> {
    private final InterfaceC83974a<AccountDeleteFormActionHandler> handlerProvider;
    private final DeleteAccountModule module;

    public C17568x7978c450(DeleteAccountModule deleteAccountModule, InterfaceC83974a<AccountDeleteFormActionHandler> interfaceC83974a) {
        this.module = deleteAccountModule;
        this.handlerProvider = interfaceC83974a;
    }

    public static C17568x7978c450 create(DeleteAccountModule deleteAccountModule, InterfaceC83974a<AccountDeleteFormActionHandler> interfaceC83974a) {
        return new C17568x7978c450(deleteAccountModule, interfaceC83974a);
    }

    public static ActionHandler provideDeleteAccountSDUISignOutActionHandler(DeleteAccountModule deleteAccountModule, AccountDeleteFormActionHandler accountDeleteFormActionHandler) {
        return (ActionHandler) C86010f.m270122e(deleteAccountModule.provideDeleteAccountSDUISignOutActionHandler(accountDeleteFormActionHandler));
    }

    @Override // xt3.InterfaceC83974a
    public ActionHandler get() {
        return provideDeleteAccountSDUISignOutActionHandler(this.module, this.handlerProvider.get());
    }
}
