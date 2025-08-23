package com.expedia.profile.transformer;

import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SectionContainerTransformer_Factory implements InterfaceC86007c<SectionContainerTransformer> {
    private final InterfaceC83974a<ElementsToEGCItemsResolver> elementsToItemsResolverProvider;
    private final InterfaceC83974a<EGCTypographyItemFactory> typographyFactoryProvider;

    public SectionContainerTransformer_Factory(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a2) {
        this.typographyFactoryProvider = interfaceC83974a;
        this.elementsToItemsResolverProvider = interfaceC83974a2;
    }

    public static SectionContainerTransformer_Factory create(InterfaceC83974a<EGCTypographyItemFactory> interfaceC83974a, InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a2) {
        return new SectionContainerTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SectionContainerTransformer newInstance(EGCTypographyItemFactory eGCTypographyItemFactory, ElementsToEGCItemsResolver elementsToEGCItemsResolver) {
        return new SectionContainerTransformer(eGCTypographyItemFactory, elementsToEGCItemsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public SectionContainerTransformer get() {
        return newInstance(this.typographyFactoryProvider.get(), this.elementsToItemsResolverProvider.get());
    }
}
