package com.expedia.profile.transformer;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class CustomContainerToItems_Factory implements InterfaceC86007c<CustomContainerToItems> {
    private final InterfaceC83974a<ElementsToEGCItemsResolver> resolverProvider;

    public CustomContainerToItems_Factory(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a) {
        this.resolverProvider = interfaceC83974a;
    }

    public static CustomContainerToItems_Factory create(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a) {
        return new CustomContainerToItems_Factory(interfaceC83974a);
    }

    public static CustomContainerToItems newInstance(ElementsToEGCItemsResolver elementsToEGCItemsResolver) {
        return new CustomContainerToItems(elementsToEGCItemsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public CustomContainerToItems get() {
        return newInstance(this.resolverProvider.get());
    }
}
