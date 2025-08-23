package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import com.expedia.profile.transformer.action.RewardProgramFormActionTransformer;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMModule_ProvideRewardProgramFormActionTransformerFactory implements InterfaceC86007c<GQLActionTransformer> {
    private final InterfaceC83974a<RewardProgramFormActionTransformer> implProvider;
    private final FFMModule module;

    public FFMModule_ProvideRewardProgramFormActionTransformerFactory(FFMModule fFMModule, InterfaceC83974a<RewardProgramFormActionTransformer> interfaceC83974a) {
        this.module = fFMModule;
        this.implProvider = interfaceC83974a;
    }

    public static FFMModule_ProvideRewardProgramFormActionTransformerFactory create(FFMModule fFMModule, InterfaceC83974a<RewardProgramFormActionTransformer> interfaceC83974a) {
        return new FFMModule_ProvideRewardProgramFormActionTransformerFactory(fFMModule, interfaceC83974a);
    }

    public static GQLActionTransformer provideRewardProgramFormActionTransformer(FFMModule fFMModule, RewardProgramFormActionTransformer rewardProgramFormActionTransformer) {
        return (GQLActionTransformer) C86010f.m270122e(fFMModule.provideRewardProgramFormActionTransformer(rewardProgramFormActionTransformer));
    }

    @Override // xt3.InterfaceC83974a
    public GQLActionTransformer get() {
        return provideRewardProgramFormActionTransformer(this.module, this.implProvider.get());
    }
}
