package com.expedia.profile.transformer;

import com.expedia.profile.utils.IconCreator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class MessagingCardTransformer_Factory implements InterfaceC86007c<MessagingCardTransformer> {
    private final InterfaceC83974a<IconCreator> iconCreatorProvider;

    public MessagingCardTransformer_Factory(InterfaceC83974a<IconCreator> interfaceC83974a) {
        this.iconCreatorProvider = interfaceC83974a;
    }

    public static MessagingCardTransformer_Factory create(InterfaceC83974a<IconCreator> interfaceC83974a) {
        return new MessagingCardTransformer_Factory(interfaceC83974a);
    }

    public static MessagingCardTransformer newInstance(IconCreator iconCreator) {
        return new MessagingCardTransformer(iconCreator);
    }

    @Override // xt3.InterfaceC83974a
    public MessagingCardTransformer get() {
        return newInstance(this.iconCreatorProvider.get());
    }
}
