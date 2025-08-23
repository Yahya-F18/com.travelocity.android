package com.expedia.bookings.androidcommon.socialshare;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareParams.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "", "deeplinkURL", "", "title", "pageName", "shareText", "screenshotFile", "Ljava/io/File;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)V", "getDeeplinkURL", "()Ljava/lang/String;", "getTitle", "getPageName", "getShareText", "getScreenshotFile", "()Ljava/io/File;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ShareParams {
    public static final int $stable = 8;

    @NotNull
    private final String deeplinkURL;

    @NotNull
    private final String pageName;
    private final File screenshotFile;

    @NotNull
    private final String shareText;

    @NotNull
    private final String title;

    public ShareParams(@NotNull String deeplinkURL, @NotNull String title, @NotNull String pageName, @NotNull String shareText, File file) {
        Intrinsics.checkNotNullParameter(deeplinkURL, "deeplinkURL");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        this.deeplinkURL = deeplinkURL;
        this.title = title;
        this.pageName = pageName;
        this.shareText = shareText;
        this.screenshotFile = file;
    }

    public static /* synthetic */ ShareParams copy$default(ShareParams shareParams, String str, String str2, String str3, String str4, File file, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shareParams.deeplinkURL;
        }
        if ((i14 & 2) != 0) {
            str2 = shareParams.title;
        }
        if ((i14 & 4) != 0) {
            str3 = shareParams.pageName;
        }
        if ((i14 & 8) != 0) {
            str4 = shareParams.shareText;
        }
        if ((i14 & 16) != 0) {
            file = shareParams.screenshotFile;
        }
        File file2 = file;
        String str5 = str3;
        return shareParams.copy(str, str2, str5, str4, file2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDeeplinkURL() {
        return this.deeplinkURL;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getShareText() {
        return this.shareText;
    }

    /* renamed from: component5, reason: from getter */
    public final File getScreenshotFile() {
        return this.screenshotFile;
    }

    @NotNull
    public final ShareParams copy(@NotNull String deeplinkURL, @NotNull String title, @NotNull String pageName, @NotNull String shareText, File screenshotFile) {
        Intrinsics.checkNotNullParameter(deeplinkURL, "deeplinkURL");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        return new ShareParams(deeplinkURL, title, pageName, shareText, screenshotFile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareParams)) {
            return false;
        }
        ShareParams shareParams = (ShareParams) other;
        return Intrinsics.m123810e(this.deeplinkURL, shareParams.deeplinkURL) && Intrinsics.m123810e(this.title, shareParams.title) && Intrinsics.m123810e(this.pageName, shareParams.pageName) && Intrinsics.m123810e(this.shareText, shareParams.shareText) && Intrinsics.m123810e(this.screenshotFile, shareParams.screenshotFile);
    }

    @NotNull
    public final String getDeeplinkURL() {
        return this.deeplinkURL;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final File getScreenshotFile() {
        return this.screenshotFile;
    }

    @NotNull
    public final String getShareText() {
        return this.shareText;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.deeplinkURL.hashCode() * 31) + this.title.hashCode()) * 31) + this.pageName.hashCode()) * 31) + this.shareText.hashCode()) * 31;
        File file = this.screenshotFile;
        return iHashCode + (file == null ? 0 : file.hashCode());
    }

    @NotNull
    public String toString() {
        return "ShareParams(deeplinkURL=" + this.deeplinkURL + ", title=" + this.title + ", pageName=" + this.pageName + ", shareText=" + this.shareText + ", screenshotFile=" + this.screenshotFile + ")";
    }
}
