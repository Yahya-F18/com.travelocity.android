package com.expedia.util;

import com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RouterBucketingUtil_Factory implements InterfaceC86007c<RouterBucketingUtil> {
    private final InterfaceC83974a<AppLaunchTypeEvaluator> appLaunchTypeEvaluatorProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public RouterBucketingUtil_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a2) {
        this.tnLEvaluatorProvider = interfaceC83974a;
        this.appLaunchTypeEvaluatorProvider = interfaceC83974a2;
    }

    public static RouterBucketingUtil_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<AppLaunchTypeEvaluator> interfaceC83974a2) {
        return new RouterBucketingUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RouterBucketingUtil newInstance(TnLEvaluator tnLEvaluator, AppLaunchTypeEvaluator appLaunchTypeEvaluator) {
        return new RouterBucketingUtil(tnLEvaluator, appLaunchTypeEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public RouterBucketingUtil get() {
        return newInstance(this.tnLEvaluatorProvider.get(), this.appLaunchTypeEvaluatorProvider.get());
    }
}
