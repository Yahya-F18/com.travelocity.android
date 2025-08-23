package com.expedia.bookings.androidcommon.download;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class DownloadPermissionHelper_Factory implements InterfaceC86007c<DownloadPermissionHelper> {
    private final InterfaceC83974a<Context> contextProvider;

    public DownloadPermissionHelper_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static DownloadPermissionHelper_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new DownloadPermissionHelper_Factory(interfaceC83974a);
    }

    public static DownloadPermissionHelper newInstance(Context context) {
        return new DownloadPermissionHelper(context);
    }

    @Override // xt3.InterfaceC83974a
    public DownloadPermissionHelper get() {
        return newInstance(this.contextProvider.get());
    }
}
