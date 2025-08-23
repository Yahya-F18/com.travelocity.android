package com.expedia.util;

import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.utils.AppExposureInputs;
import com.expedia.bookings.androidcommon.utils.BexApiExposureInputsImpl;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ServerSideABTestBucketingUtil_Factory implements InterfaceC86007c<ServerSideABTestBucketingUtil> {
    private final InterfaceC83974a<ABOVCookieUtil> abovCookieUtilProvider;
    private final InterfaceC83974a<BexApiExposureInputsImpl> bexApiExposureInputsProvider;
    private final InterfaceC83974a<AppExposureInputs> exposureInputsProvider;

    public ServerSideABTestBucketingUtil_Factory(InterfaceC83974a<AppExposureInputs> interfaceC83974a, InterfaceC83974a<BexApiExposureInputsImpl> interfaceC83974a2, InterfaceC83974a<ABOVCookieUtil> interfaceC83974a3) {
        this.exposureInputsProvider = interfaceC83974a;
        this.bexApiExposureInputsProvider = interfaceC83974a2;
        this.abovCookieUtilProvider = interfaceC83974a3;
    }

    public static ServerSideABTestBucketingUtil_Factory create(InterfaceC83974a<AppExposureInputs> interfaceC83974a, InterfaceC83974a<BexApiExposureInputsImpl> interfaceC83974a2, InterfaceC83974a<ABOVCookieUtil> interfaceC83974a3) {
        return new ServerSideABTestBucketingUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ServerSideABTestBucketingUtil newInstance(AppExposureInputs appExposureInputs, BexApiExposureInputsImpl bexApiExposureInputsImpl, ABOVCookieUtil aBOVCookieUtil) {
        return new ServerSideABTestBucketingUtil(appExposureInputs, bexApiExposureInputsImpl, aBOVCookieUtil);
    }

    @Override // xt3.InterfaceC83974a
    public ServerSideABTestBucketingUtil get() {
        return newInstance(this.exposureInputsProvider.get(), this.bexApiExposureInputsProvider.get(), this.abovCookieUtilProvider.get());
    }
}
