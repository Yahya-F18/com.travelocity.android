package com.expedia.bookings.growth.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareScreenshotImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002J\"\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/ShareScreenshotImpl;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/ShareScreenshot;", "shareUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "<init>", "(Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;)V", "appsToSendJustText", "", "", "getShareIntentToShareScreenshotWithText", "Landroid/content/Intent;", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "uriScreenshot", "Landroid/net/Uri;", "getShareIntentImageAndText", "shareTxt", "title", "getIntentsToSendJustText", "", "(Ljava/lang/String;)[Landroid/content/Intent;", "getIntentToSendTextFotApp", "packageName", "showIntentWithText", "", "context", "Landroid/content/Context;", "lob", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ShareScreenshotImpl implements ShareScreenshot {

    @NotNull
    public static final String MESSENGER_PACKAGE_NAME = "com.facebook.orca";

    @NotNull
    public static final String SLACK_PACKAGE_NAME = "com.Slack";

    @NotNull
    private final List<String> appsToSendJustText;

    @NotNull
    private final IShareUtils shareUtil;
    public static final int $stable = 8;

    public ShareScreenshotImpl(@NotNull IShareUtils shareUtil) {
        Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
        this.shareUtil = shareUtil;
        this.appsToSendJustText = C41063f.m123530q(MESSENGER_PACKAGE_NAME, SLACK_PACKAGE_NAME);
    }

    private final Intent getIntentToSendTextFotApp(String packageName, String shareTxt) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", shareTxt);
        intent.setType("text/plain");
        intent.setPackage(packageName);
        return intent;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot
    @NotNull
    public Intent[] getIntentsToSendJustText(@NotNull String shareTxt) {
        Intrinsics.checkNotNullParameter(shareTxt, "shareTxt");
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.appsToSendJustText.iterator();
        while (it.hasNext()) {
            arrayList.add(getIntentToSendTextFotApp(it.next(), shareTxt));
        }
        return (Intent[]) arrayList.toArray(new Intent[0]);
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot
    @NotNull
    public Intent getShareIntentImageAndText(@NotNull Uri uriScreenshot, @NotNull String shareTxt, @NotNull String title) {
        Intrinsics.checkNotNullParameter(uriScreenshot, "uriScreenshot");
        Intrinsics.checkNotNullParameter(shareTxt, "shareTxt");
        Intrinsics.checkNotNullParameter(title, "title");
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriScreenshot);
        intent.putExtra("android.intent.extra.TEXT", shareTxt);
        intent.putExtra("android.intent.extra.TITLE", title);
        return intent;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot
    public Intent getShareIntentToShareScreenshotWithText(ShareParams shareParams, @NotNull Uri uriScreenshot) {
        Intrinsics.checkNotNullParameter(uriScreenshot, "uriScreenshot");
        if (shareParams == null) {
            return null;
        }
        String shareText = shareParams.getShareText();
        if (shareText == null) {
            shareText = "";
        }
        String title = shareParams.getTitle();
        if (title == null) {
            title = "";
        }
        Intent shareIntentImageAndText = getShareIntentImageAndText(uriScreenshot, shareText, title);
        String shareText2 = shareParams.getShareText();
        if (shareText2 == null) {
            shareText2 = "";
        }
        Intent[] intentsToSendJustText = getIntentsToSendJustText(shareText2);
        String title2 = shareParams.getTitle();
        Intent intentCreateChooser = Intent.createChooser(shareIntentImageAndText, title2 != null ? title2 : "");
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", intentsToSendJustText);
        return intentCreateChooser;
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.utils.ShareScreenshot
    public void showIntentWithText(@NotNull Context context, @NotNull ShareParams shareParams, String lob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intent growthShareIntent = this.shareUtil.getGrowthShareIntent(context, shareParams, lob);
        if (growthShareIntent != null) {
            context.startActivity(growthShareIntent);
        }
    }
}
