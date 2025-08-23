package com.expedia.profile.transformer;

import com.expedia.profile.utils.DrawableResIdHolderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class MessagingCardToEGC_Factory implements InterfaceC86007c<MessagingCardToEGC> {
    private final InterfaceC83974a<DrawableResIdHolderFactory> resFactoryProvider;

    public MessagingCardToEGC_Factory(InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a) {
        this.resFactoryProvider = interfaceC83974a;
    }

    public static MessagingCardToEGC_Factory create(InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a) {
        return new MessagingCardToEGC_Factory(interfaceC83974a);
    }

    public static MessagingCardToEGC newInstance(DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new MessagingCardToEGC(drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public MessagingCardToEGC get() {
        return newInstance(this.resFactoryProvider.get());
    }
}
