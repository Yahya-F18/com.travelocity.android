package com.expedia.bookings.androidcommon.download;

import android.content.Intent;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileDownloadListener.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/download/FileDownloadListener;", "", "addListener", "", "fileDownloadStateReceived", CancelUrlParams.intent, "Landroid/content/Intent;", "removeListener", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface FileDownloadListener {
    void addListener();

    void fileDownloadStateReceived(@NotNull Intent intent);

    void removeListener();
}
