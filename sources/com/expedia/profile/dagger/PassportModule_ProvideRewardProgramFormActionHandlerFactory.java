package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.action.handlers.PassportFormActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvideRewardProgramFormActionHandlerFactory implements InterfaceC86007c<ActionHandler> {
    private final InterfaceC83974a<PassportFormActionHandler> handlerProvider;
    private final PassportModule module;

    public PassportModule_ProvideRewardProgramFormActionHandlerFactory(PassportModule passportModule, InterfaceC83974a<PassportFormActionHandler> interfaceC83974a) {
        this.module = passportModule;
        this.handlerProvider = interfaceC83974a;
    }

    public static PassportModule_ProvideRewardProgramFormActionHandlerFactory create(PassportModule passportModule, InterfaceC83974a<PassportFormActionHandler> interfaceC83974a) {
        return new PassportModule_ProvideRewardProgramFormActionHandlerFactory(passportModule, interfaceC83974a);
    }

    public static ActionHandler provideRewardProgramFormActionHandler(PassportModule passportModule, PassportFormActionHandler passportFormActionHandler) {
        return (ActionHandler) C86010f.m270122e(passportModule.provideRewardProgramFormActionHandler(passportFormActionHandler));
    }

    @Override // xt3.InterfaceC83974a
    public ActionHandler get() {
        return provideRewardProgramFormActionHandler(this.module, this.handlerProvider.get());
    }
}
