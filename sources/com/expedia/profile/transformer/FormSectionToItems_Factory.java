package com.expedia.profile.transformer;

import com.expedia.profile.utils.HeadingHelper;
import com.expedia.profile.utils.RequiredTextHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormSectionToItems_Factory implements InterfaceC86007c<FormSectionToItems> {
    private final InterfaceC83974a<ElementsToEGCItemsResolver> elementsResolverProvider;
    private final InterfaceC83974a<HeadingHelper> headingHelperProvider;
    private final InterfaceC83974a<RequiredTextHelper> requiredTextHelperProvider;

    public FormSectionToItems_Factory(InterfaceC83974a<HeadingHelper> interfaceC83974a, InterfaceC83974a<RequiredTextHelper> interfaceC83974a2, InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a3) {
        this.headingHelperProvider = interfaceC83974a;
        this.requiredTextHelperProvider = interfaceC83974a2;
        this.elementsResolverProvider = interfaceC83974a3;
    }

    public static FormSectionToItems_Factory create(InterfaceC83974a<HeadingHelper> interfaceC83974a, InterfaceC83974a<RequiredTextHelper> interfaceC83974a2, InterfaceC83974a<ElementsToEGCItemsResolver> interfaceC83974a3) {
        return new FormSectionToItems_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FormSectionToItems newInstance(HeadingHelper headingHelper, RequiredTextHelper requiredTextHelper, ElementsToEGCItemsResolver elementsToEGCItemsResolver) {
        return new FormSectionToItems(headingHelper, requiredTextHelper, elementsToEGCItemsResolver);
    }

    @Override // xt3.InterfaceC83974a
    public FormSectionToItems get() {
        return newInstance(this.headingHelperProvider.get(), this.requiredTextHelperProvider.get(), this.elementsResolverProvider.get());
    }
}
