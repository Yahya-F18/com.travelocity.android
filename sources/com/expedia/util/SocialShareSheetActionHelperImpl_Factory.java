package com.expedia.util;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SocialShareSheetActionHelperImpl_Factory implements InterfaceC86007c<SocialShareSheetActionHelperImpl> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public SocialShareSheetActionHelperImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static SocialShareSheetActionHelperImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new SocialShareSheetActionHelperImpl_Factory(interfaceC83974a);
    }

    public static SocialShareSheetActionHelperImpl newInstance(TnLEvaluator tnLEvaluator) {
        return new SocialShareSheetActionHelperImpl(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public SocialShareSheetActionHelperImpl get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
