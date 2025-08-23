package com.expedia.bookings.androidcommon.download;

import android.content.Intent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileDownloadDispatcher.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/download/FileDownloadDispatcher;", "", "addListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/expedia/bookings/androidcommon/download/FileDownloadListener;", "fileDownloadCallback", CancelUrlParams.intent, "Landroid/content/Intent;", "removeListener", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface FileDownloadDispatcher {
    void addListener(@NotNull FileDownloadListener listener);

    void fileDownloadCallback(@NotNull Intent intent);

    void removeListener(@NotNull FileDownloadListener listener);
}
