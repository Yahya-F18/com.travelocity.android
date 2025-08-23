package com.expedia.bookings.androidcommon.chatbot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchChatBotArgs.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/chatbot/LaunchChatBotArgs;", "", "url", "", "title", "pageName", "trackingPageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getPageName", "getTrackingPageName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LaunchChatBotArgs {
    public static final int $stable = 0;

    @NotNull
    private final String pageName;

    @NotNull
    private final String title;
    private final String trackingPageName;

    @NotNull
    private final String url;

    public LaunchChatBotArgs(@NotNull String url, @NotNull String title, @NotNull String pageName, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.url = url;
        this.title = title;
        this.pageName = pageName;
        this.trackingPageName = str;
    }

    public static /* synthetic */ LaunchChatBotArgs copy$default(LaunchChatBotArgs launchChatBotArgs, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = launchChatBotArgs.url;
        }
        if ((i14 & 2) != 0) {
            str2 = launchChatBotArgs.title;
        }
        if ((i14 & 4) != 0) {
            str3 = launchChatBotArgs.pageName;
        }
        if ((i14 & 8) != 0) {
            str4 = launchChatBotArgs.trackingPageName;
        }
        return launchChatBotArgs.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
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

    /* renamed from: component4, reason: from getter */
    public final String getTrackingPageName() {
        return this.trackingPageName;
    }

    @NotNull
    public final LaunchChatBotArgs copy(@NotNull String url, @NotNull String title, @NotNull String pageName, String trackingPageName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new LaunchChatBotArgs(url, title, pageName, trackingPageName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchChatBotArgs)) {
            return false;
        }
        LaunchChatBotArgs launchChatBotArgs = (LaunchChatBotArgs) other;
        return Intrinsics.m123810e(this.url, launchChatBotArgs.url) && Intrinsics.m123810e(this.title, launchChatBotArgs.title) && Intrinsics.m123810e(this.pageName, launchChatBotArgs.pageName) && Intrinsics.m123810e(this.trackingPageName, launchChatBotArgs.trackingPageName);
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final String getTrackingPageName() {
        return this.trackingPageName;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.pageName.hashCode()) * 31;
        String str = this.trackingPageName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "LaunchChatBotArgs(url=" + this.url + ", title=" + this.title + ", pageName=" + this.pageName + ", trackingPageName=" + this.trackingPageName + ")";
    }
}
