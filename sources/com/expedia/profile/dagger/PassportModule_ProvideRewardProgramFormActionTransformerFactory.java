package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import com.expedia.profile.transformer.action.PassportFormActionTransformer;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PassportModule_ProvideRewardProgramFormActionTransformerFactory implements InterfaceC86007c<GQLActionTransformer> {
    private final InterfaceC83974a<PassportFormActionTransformer> implProvider;
    private final PassportModule module;

    public PassportModule_ProvideRewardProgramFormActionTransformerFactory(PassportModule passportModule, InterfaceC83974a<PassportFormActionTransformer> interfaceC83974a) {
        this.module = passportModule;
        this.implProvider = interfaceC83974a;
    }

    public static PassportModule_ProvideRewardProgramFormActionTransformerFactory create(PassportModule passportModule, InterfaceC83974a<PassportFormActionTransformer> interfaceC83974a) {
        return new PassportModule_ProvideRewardProgramFormActionTransformerFactory(passportModule, interfaceC83974a);
    }

    public static GQLActionTransformer provideRewardProgramFormActionTransformer(PassportModule passportModule, PassportFormActionTransformer passportFormActionTransformer) {
        return (GQLActionTransformer) C86010f.m270122e(passportModule.provideRewardProgramFormActionTransformer(passportFormActionTransformer));
    }

    @Override // xt3.InterfaceC83974a
    public GQLActionTransformer get() {
        return provideRewardProgramFormActionTransformer(this.module, this.implProvider.get());
    }
}
