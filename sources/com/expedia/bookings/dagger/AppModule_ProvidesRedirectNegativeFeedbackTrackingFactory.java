package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.tracking.RedirectNegativeFeedbackTracking;
import com.expedia.bookings.tracking.RedirectNegativeFeedbackTrackingImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesRedirectNegativeFeedbackTrackingFactory implements InterfaceC86007c<RedirectNegativeFeedbackTracking> {
    private final InterfaceC83974a<RedirectNegativeFeedbackTrackingImpl> redirectNegativeFeedbackTrackingProvider;

    public AppModule_ProvidesRedirectNegativeFeedbackTrackingFactory(InterfaceC83974a<RedirectNegativeFeedbackTrackingImpl> interfaceC83974a) {
        this.redirectNegativeFeedbackTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesRedirectNegativeFeedbackTrackingFactory create(InterfaceC83974a<RedirectNegativeFeedbackTrackingImpl> interfaceC83974a) {
        return new AppModule_ProvidesRedirectNegativeFeedbackTrackingFactory(interfaceC83974a);
    }

    public static RedirectNegativeFeedbackTracking providesRedirectNegativeFeedbackTracking(RedirectNegativeFeedbackTrackingImpl redirectNegativeFeedbackTrackingImpl) {
        return (RedirectNegativeFeedbackTracking) C86010f.m270122e(AppModule.INSTANCE.providesRedirectNegativeFeedbackTracking(redirectNegativeFeedbackTrackingImpl));
    }

    @Override // xt3.InterfaceC83974a
    public RedirectNegativeFeedbackTracking get() {
        return providesRedirectNegativeFeedbackTracking(this.redirectNegativeFeedbackTrackingProvider.get());
    }
}
