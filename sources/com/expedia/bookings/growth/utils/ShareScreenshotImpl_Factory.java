package com.expedia.bookings.growth.utils;

import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ShareScreenshotImpl_Factory implements InterfaceC86007c<ShareScreenshotImpl> {
    private final InterfaceC83974a<IShareUtils> shareUtilProvider;

    public ShareScreenshotImpl_Factory(InterfaceC83974a<IShareUtils> interfaceC83974a) {
        this.shareUtilProvider = interfaceC83974a;
    }

    public static ShareScreenshotImpl_Factory create(InterfaceC83974a<IShareUtils> interfaceC83974a) {
        return new ShareScreenshotImpl_Factory(interfaceC83974a);
    }

    public static ShareScreenshotImpl newInstance(IShareUtils iShareUtils) {
        return new ShareScreenshotImpl(iShareUtils);
    }

    @Override // xt3.InterfaceC83974a
    public ShareScreenshotImpl get() {
        return newInstance(this.shareUtilProvider.get());
    }
}
