package com.expedia.bookings.androidcommon.dagger;

import android.app.DownloadManager;
import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideDownloadManagerFactory implements InterfaceC86007c<DownloadManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServicesModule_ProvideDownloadManagerFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideDownloadManagerFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServicesModule_ProvideDownloadManagerFactory(interfaceC83974a);
    }

    public static DownloadManager provideDownloadManager(Context context) {
        return (DownloadManager) C86010f.m270122e(SystemServicesModule.INSTANCE.provideDownloadManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public DownloadManager get() {
        return provideDownloadManager(this.contextProvider.get());
    }
}
