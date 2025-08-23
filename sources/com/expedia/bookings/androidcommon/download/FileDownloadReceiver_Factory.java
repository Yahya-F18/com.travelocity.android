package com.expedia.bookings.androidcommon.download;

import android.content.Context;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class FileDownloadReceiver_Factory implements InterfaceC86007c<FileDownloadReceiver> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EntryPointTracker> entryPointTrackerProvider;
    private final InterfaceC83974a<FileDownloadDispatcher> fileDownloadDispatcherProvider;
    private final InterfaceC83974a<BroadCastReceiverUtil> receiverUtilProvider;

    public FileDownloadReceiver_Factory(InterfaceC83974a<FileDownloadDispatcher> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a3, InterfaceC83974a<EntryPointTracker> interfaceC83974a4) {
        this.fileDownloadDispatcherProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.receiverUtilProvider = interfaceC83974a3;
        this.entryPointTrackerProvider = interfaceC83974a4;
    }

    public static FileDownloadReceiver_Factory create(InterfaceC83974a<FileDownloadDispatcher> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<BroadCastReceiverUtil> interfaceC83974a3, InterfaceC83974a<EntryPointTracker> interfaceC83974a4) {
        return new FileDownloadReceiver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static FileDownloadReceiver newInstance(FileDownloadDispatcher fileDownloadDispatcher, Context context, BroadCastReceiverUtil broadCastReceiverUtil, EntryPointTracker entryPointTracker) {
        return new FileDownloadReceiver(fileDownloadDispatcher, context, broadCastReceiverUtil, entryPointTracker);
    }

    @Override // xt3.InterfaceC83974a
    public FileDownloadReceiver get() {
        return newInstance(this.fileDownloadDispatcherProvider.get(), this.contextProvider.get(), this.receiverUtilProvider.get(), this.entryPointTrackerProvider.get());
    }
}
