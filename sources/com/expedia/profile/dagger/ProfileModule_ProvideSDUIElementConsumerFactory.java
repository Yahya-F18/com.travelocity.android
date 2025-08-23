package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.profile.personalinfo.SDUIElementConsumerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideSDUIElementConsumerFactory implements InterfaceC86007c<SDUIElementConsumer> {
    private final InterfaceC83974a<SDUIElementConsumerImpl> consumerProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideSDUIElementConsumerFactory(ProfileModule profileModule, InterfaceC83974a<SDUIElementConsumerImpl> interfaceC83974a) {
        this.module = profileModule;
        this.consumerProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideSDUIElementConsumerFactory create(ProfileModule profileModule, InterfaceC83974a<SDUIElementConsumerImpl> interfaceC83974a) {
        return new ProfileModule_ProvideSDUIElementConsumerFactory(profileModule, interfaceC83974a);
    }

    public static SDUIElementConsumer provideSDUIElementConsumer(ProfileModule profileModule, SDUIElementConsumerImpl sDUIElementConsumerImpl) {
        return (SDUIElementConsumer) C86010f.m270122e(profileModule.provideSDUIElementConsumer(sDUIElementConsumerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public SDUIElementConsumer get() {
        return provideSDUIElementConsumer(this.module, this.consumerProvider.get());
    }
}
