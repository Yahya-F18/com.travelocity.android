package com.expedia.bookings.androidcommon.socialshare.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareScreenshot.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH&J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\nH&¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "", "getShareIntentToShareScreenshotWithText", "Landroid/content/Intent;", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "uriScreenshot", "Landroid/net/Uri;", "getShareIntentImageAndText", "shareTxt", "", "title", "getIntentsToSendJustText", "", "(Ljava/lang/String;)[Landroid/content/Intent;", "showIntentWithText", "", "context", "Landroid/content/Context;", "lob", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ShareScreenshot {

    /* compiled from: ShareScreenshot.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void showIntentWithText$default(ShareScreenshot shareScreenshot, Context context, ShareParams shareParams, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showIntentWithText");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            shareScreenshot.showIntentWithText(context, shareParams, str);
        }
    }

    @NotNull
    Intent[] getIntentsToSendJustText(@NotNull String shareTxt);

    @NotNull
    Intent getShareIntentImageAndText(@NotNull Uri uriScreenshot, @NotNull String shareTxt, @NotNull String title);

    Intent getShareIntentToShareScreenshotWithText(ShareParams shareParams, @NotNull Uri uriScreenshot);

    void showIntentWithText(@NotNull Context context, @NotNull ShareParams shareParams, String lob);
}
