package com.expedia.bookings.androidcommon.download;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FileDownloadDispatcherImpl_Factory implements InterfaceC86007c<FileDownloadDispatcherImpl> {

    public static final class InstanceHolder {
        private static final FileDownloadDispatcherImpl_Factory INSTANCE = new FileDownloadDispatcherImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static FileDownloadDispatcherImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FileDownloadDispatcherImpl newInstance() {
        return new FileDownloadDispatcherImpl();
    }

    @Override // xt3.InterfaceC83974a
    public FileDownloadDispatcherImpl get() {
        return newInstance();
    }
}
