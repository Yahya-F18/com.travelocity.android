package com.expedia.profile.transformer;

import com.expedia.profile.utils.HeadingHelper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HeadingToEGCTransformer_Factory implements InterfaceC86007c<HeadingToEGCTransformer> {
    private final InterfaceC83974a<HeadingHelper> headingHelperProvider;

    public HeadingToEGCTransformer_Factory(InterfaceC83974a<HeadingHelper> interfaceC83974a) {
        this.headingHelperProvider = interfaceC83974a;
    }

    public static HeadingToEGCTransformer_Factory create(InterfaceC83974a<HeadingHelper> interfaceC83974a) {
        return new HeadingToEGCTransformer_Factory(interfaceC83974a);
    }

    public static HeadingToEGCTransformer newInstance(HeadingHelper headingHelper) {
        return new HeadingToEGCTransformer(headingHelper);
    }

    @Override // xt3.InterfaceC83974a
    public HeadingToEGCTransformer get() {
        return newInstance(this.headingHelperProvider.get());
    }
}
