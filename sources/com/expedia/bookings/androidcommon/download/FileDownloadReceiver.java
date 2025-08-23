package com.expedia.bookings.androidcommon.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.expedia.bookings.androidcommon.startup.EntryPoint;
import com.expedia.bookings.androidcommon.startup.EntryPointTracker;
import com.expedia.bookings.utils.BroadCastReceiverUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileDownloadReceiver.kt */
@Metadata(m122959d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\r\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/download/FileDownloadReceiver;", "", "fileDownloadDispatcher", "Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcher;", "context", "Landroid/content/Context;", "receiverUtil", "Lcom/expedia/bookings/utils/BroadCastReceiverUtil;", "entryPointTracker", "Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;", "<init>", "(Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcher;Landroid/content/Context;Lcom/expedia/bookings/utils/BroadCastReceiverUtil;Lcom/expedia/bookings/androidcommon/startup/EntryPointTracker;)V", "broadcastReceiver", "com/expedia/bookings/androidcommon/download/FileDownloadReceiver$broadcastReceiver$1", "Lcom/expedia/bookings/androidcommon/download/FileDownloadReceiver$broadcastReceiver$1;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FileDownloadReceiver {
    public static final int $stable = 8;

    @NotNull
    private final FileDownloadReceiver$broadcastReceiver$1 broadcastReceiver;

    @NotNull
    private final EntryPointTracker entryPointTracker;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.content.BroadcastReceiver, com.expedia.bookings.androidcommon.download.FileDownloadReceiver$broadcastReceiver$1] */
    public FileDownloadReceiver(@NotNull final FileDownloadDispatcher fileDownloadDispatcher, @NotNull Context context, @NotNull BroadCastReceiverUtil receiverUtil, @NotNull EntryPointTracker entryPointTracker) {
        Intrinsics.checkNotNullParameter(fileDownloadDispatcher, "fileDownloadDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiverUtil, "receiverUtil");
        Intrinsics.checkNotNullParameter(entryPointTracker, "entryPointTracker");
        this.entryPointTracker = entryPointTracker;
        ?? r54 = new BroadcastReceiver() { // from class: com.expedia.bookings.androidcommon.download.FileDownloadReceiver$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.this$0.entryPointTracker.record(new EntryPoint.BroadcastReceiver("FileDownloadReceiver", intent));
                fileDownloadDispatcher.fileDownloadCallback(intent);
            }
        };
        this.broadcastReceiver = r54;
        receiverUtil.registerReceiver(context, r54, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
    }
}
