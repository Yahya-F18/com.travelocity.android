package com.expedia.bookings.androidcommon.download;

import android.content.Intent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileDownloadDispatcherImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcherImpl;", "Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcher;", "<init>", "()V", "fileDownloadListeners", "", "Lcom/expedia/bookings/androidcommon/download/FileDownloadListener;", "addListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "fileDownloadCallback", CancelUrlParams.intent, "Landroid/content/Intent;", "removeListener", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class FileDownloadDispatcherImpl implements FileDownloadDispatcher {
    public static final int $stable = 8;

    @NotNull
    private final List<FileDownloadListener> fileDownloadListeners = new ArrayList();

    @Override // com.expedia.bookings.androidcommon.download.FileDownloadDispatcher
    public void addListener(@NotNull FileDownloadListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fileDownloadListeners.add(listener);
    }

    @Override // com.expedia.bookings.androidcommon.download.FileDownloadDispatcher
    public void fileDownloadCallback(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Iterator<T> it = this.fileDownloadListeners.iterator();
        while (it.hasNext()) {
            ((FileDownloadListener) it.next()).fileDownloadStateReceived(intent);
        }
    }

    @Override // com.expedia.bookings.androidcommon.download.FileDownloadDispatcher
    public void removeListener(@NotNull FileDownloadListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fileDownloadListeners.remove(listener);
    }
}
