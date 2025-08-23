package com.expedia.profile.transformer;

import com.expedia.profile.utils.HeadingHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HeadingTransformer_Factory implements InterfaceC86007c<HeadingTransformer> {
    private final InterfaceC83974a<HeadingHelper> headingHelperProvider;

    public HeadingTransformer_Factory(InterfaceC83974a<HeadingHelper> interfaceC83974a) {
        this.headingHelperProvider = interfaceC83974a;
    }

    public static HeadingTransformer_Factory create(InterfaceC83974a<HeadingHelper> interfaceC83974a) {
        return new HeadingTransformer_Factory(interfaceC83974a);
    }

    public static HeadingTransformer newInstance(HeadingHelper headingHelper) {
        return new HeadingTransformer(headingHelper);
    }

    @Override // xt3.InterfaceC83974a
    public HeadingTransformer get() {
        return newInstance(this.headingHelperProvider.get());
    }
}
