package com.expedia.profile.transformer;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileActionDialogComponentTransformer_Factory implements InterfaceC86007c<ProfileActionDialogComponentTransformer> {
    private final InterfaceC83974a<ProfileButtonTransformer> buttonTransformerProvider;

    public ProfileActionDialogComponentTransformer_Factory(InterfaceC83974a<ProfileButtonTransformer> interfaceC83974a) {
        this.buttonTransformerProvider = interfaceC83974a;
    }

    public static ProfileActionDialogComponentTransformer_Factory create(InterfaceC83974a<ProfileButtonTransformer> interfaceC83974a) {
        return new ProfileActionDialogComponentTransformer_Factory(interfaceC83974a);
    }

    public static ProfileActionDialogComponentTransformer newInstance(ProfileButtonTransformer profileButtonTransformer) {
        return new ProfileActionDialogComponentTransformer(profileButtonTransformer);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileActionDialogComponentTransformer get() {
        return newInstance(this.buttonTransformerProvider.get());
    }
}
