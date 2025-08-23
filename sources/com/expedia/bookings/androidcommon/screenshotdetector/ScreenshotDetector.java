package com.expedia.bookings.androidcommon.screenshotdetector;

import android.content.ContentResolver;
import android.net.Uri;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenshotDetector.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "", "Landroid/content/ContentResolver;", "contentResolver", "", "startDetecting", "(Landroid/content/ContentResolver;)V", "stopDetecting", "()V", "Law3/s0;", "Landroid/net/Uri;", "getUriScreenshot", "()Law3/s0;", "uriScreenshot", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ScreenshotDetector {
    @NotNull
    InterfaceC5625s0<Uri> getUriScreenshot();

    void startDetecting(@NotNull ContentResolver contentResolver);

    void stopDetecting();
}
