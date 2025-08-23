package com.expedia.profile.transformer;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HorizontalContainerToItems_Factory implements InterfaceC86007c<HorizontalContainerToItems> {
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<ElementsToEGCItemsResolver> resolverProvider;

    public HorizontalContainerToItems_Factory(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2) {
        this.resolverProvider = interfaceC83974a;
        this.fetchResourcesProvider = interfaceC83974a2;
    }

    public static HorizontalContainerToItems_Factory create(InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2) {
        return new HorizontalContainerToItems_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static HorizontalContainerToItems newInstance(ElementsToEGCItemsResolver elementsToEGCItemsResolver, IFetchResources iFetchResources) {
        return new HorizontalContainerToItems(elementsToEGCItemsResolver, iFetchResources);
    }

    @Override // xt3.InterfaceC83974a
    public HorizontalContainerToItems get() {
        return newInstance(this.resolverProvider.get(), this.fetchResourcesProvider.get());
    }
}
