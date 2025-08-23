package com.expedia.profile.transformer;

import com.expedia.bookings.data.sdui.transformer.FragmentsToElementsResolver;
import com.expedia.profile.utils.HeadingHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FormSectionToElementTransformer_Factory implements InterfaceC86007c<FormSectionToElementTransformer> {
    private final InterfaceC83974a<HeadingHelper> headingHelperProvider;
    private final InterfaceC83974a<FragmentsToElementsResolver> resolverProvider;

    public FormSectionToElementTransformer_Factory(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a, InterfaceC83974a<HeadingHelper> interfaceC83974a2) {
        this.resolverProvider = interfaceC83974a;
        this.headingHelperProvider = interfaceC83974a2;
    }

    public static FormSectionToElementTransformer_Factory create(InterfaceC83974a<FragmentsToElementsResolver> interfaceC83974a, InterfaceC83974a<HeadingHelper> interfaceC83974a2) {
        return new FormSectionToElementTransformer_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FormSectionToElementTransformer newInstance(FragmentsToElementsResolver fragmentsToElementsResolver, HeadingHelper headingHelper) {
        return new FormSectionToElementTransformer(fragmentsToElementsResolver, headingHelper);
    }

    @Override // xt3.InterfaceC83974a
    public FormSectionToElementTransformer get() {
        return newInstance(this.resolverProvider.get(), this.headingHelperProvider.get());
    }
}
