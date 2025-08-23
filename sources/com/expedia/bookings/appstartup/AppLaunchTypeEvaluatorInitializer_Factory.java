package com.expedia.bookings.appstartup;

import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppLaunchTypeEvaluatorInitializer_Factory implements InterfaceC86007c<AppLaunchTypeEvaluatorInitializer> {
    private final InterfaceC83974a<AppLaunchTypeEvaluator> appLaunchTypeEvaluatorProvider;

    public AppLaunchTypeEvaluatorInitializer_Factory(InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a) {
        this.appLaunchTypeEvaluatorProvider = interfaceC83974a;
    }

    public static AppLaunchTypeEvaluatorInitializer_Factory create(InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a) {
        return new AppLaunchTypeEvaluatorInitializer_Factory(interfaceC83974a);
    }

    public static AppLaunchTypeEvaluatorInitializer newInstance(AppLaunchTypeEvaluator appLaunchTypeEvaluator) {
        return new AppLaunchTypeEvaluatorInitializer(appLaunchTypeEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public AppLaunchTypeEvaluatorInitializer get() {
        return newInstance(this.appLaunchTypeEvaluatorProvider.get());
    }
}
