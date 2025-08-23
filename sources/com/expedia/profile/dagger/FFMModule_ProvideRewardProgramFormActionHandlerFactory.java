package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.action.handlers.RewardProgramFormActionHandler;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideRewardProgramFormActionHandlerFactory implements InterfaceC86007c<ActionHandler> {
    private final InterfaceC83974a<RewardProgramFormActionHandler> handlerProvider;
    private final FFMModule module;

    public FFMModule_ProvideRewardProgramFormActionHandlerFactory(FFMModule fFMModule, InterfaceC83974a<RewardProgramFormActionHandler> interfaceC83974a) {
        this.module = fFMModule;
        this.handlerProvider = interfaceC83974a;
    }

    public static FFMModule_ProvideRewardProgramFormActionHandlerFactory create(FFMModule fFMModule, InterfaceC83974a<RewardProgramFormActionHandler> interfaceC83974a) {
        return new FFMModule_ProvideRewardProgramFormActionHandlerFactory(fFMModule, interfaceC83974a);
    }

    public static ActionHandler provideRewardProgramFormActionHandler(FFMModule fFMModule, RewardProgramFormActionHandler rewardProgramFormActionHandler) {
        return (ActionHandler) C86010f.m270122e(fFMModule.provideRewardProgramFormActionHandler(rewardProgramFormActionHandler));
    }

    @Override // xt3.InterfaceC83974a
    public ActionHandler get() {
        return provideRewardProgramFormActionHandler(this.module, this.handlerProvider.get());
    }
}
