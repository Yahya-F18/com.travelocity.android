package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import com.expedia.profile.transformer.action.AccountFormSubmitActionTransformer;
import com.expedia.profile.transformer.action.FormSubmitActionTransformer;
import com.expedia.profile.transformer.action.LinkActionTransformer;
import com.expedia.profile.transformer.action.ReloadActionTransformer;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideGQLActionTransformersFactory implements InterfaceC86007c<List<GQLActionTransformer>> {
    private final InterfaceC83974a<AccountFormSubmitActionTransformer> accountFormSubmitActionTransformerProvider;
    private final InterfaceC83974a<FormSubmitActionTransformer> formSubmitActionTransformerProvider;
    private final InterfaceC83974a<LinkActionTransformer> linkActionTransformerProvider;
    private final ProfileModule module;
    private final InterfaceC83974a<ReloadActionTransformer> reloadActionTransformerProvider;

    public ProfileModule_ProvideGQLActionTransformersFactory(ProfileModule profileModule, InterfaceC83974a<LinkActionTransformer> interfaceC83974a, InterfaceC83974a<FormSubmitActionTransformer> interfaceC83974a2, InterfaceC83974a<ReloadActionTransformer> interfaceC83974a3, InterfaceC83974a<AccountFormSubmitActionTransformer> interfaceC83974a4) {
        this.module = profileModule;
        this.linkActionTransformerProvider = interfaceC83974a;
        this.formSubmitActionTransformerProvider = interfaceC83974a2;
        this.reloadActionTransformerProvider = interfaceC83974a3;
        this.accountFormSubmitActionTransformerProvider = interfaceC83974a4;
    }

    public static ProfileModule_ProvideGQLActionTransformersFactory create(ProfileModule profileModule, InterfaceC83974a<LinkActionTransformer> interfaceC83974a, InterfaceC83974a<FormSubmitActionTransformer> interfaceC83974a2, InterfaceC83974a<ReloadActionTransformer> interfaceC83974a3, InterfaceC83974a<AccountFormSubmitActionTransformer> interfaceC83974a4) {
        return new ProfileModule_ProvideGQLActionTransformersFactory(profileModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static List<GQLActionTransformer> provideGQLActionTransformers(ProfileModule profileModule, LinkActionTransformer linkActionTransformer, FormSubmitActionTransformer formSubmitActionTransformer, ReloadActionTransformer reloadActionTransformer, AccountFormSubmitActionTransformer accountFormSubmitActionTransformer) {
        return (List) C86010f.m270122e(profileModule.provideGQLActionTransformers(linkActionTransformer, formSubmitActionTransformer, reloadActionTransformer, accountFormSubmitActionTransformer));
    }

    @Override // xt3.InterfaceC83974a
    public List<GQLActionTransformer> get() {
        return provideGQLActionTransformers(this.module, this.linkActionTransformerProvider.get(), this.formSubmitActionTransformerProvider.get(), this.reloadActionTransformerProvider.get(), this.accountFormSubmitActionTransformerProvider.get());
    }
}
