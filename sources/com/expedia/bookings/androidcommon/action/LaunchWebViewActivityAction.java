package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchWebViewActivityAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/LaunchWebViewActivityAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "title", "", "url", "anchor", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "getAnchor", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LaunchWebViewActivityAction implements NavigateFromStorefrontAction {
    public static final int $stable = 8;
    private final SDUIAnalytics analytics;
    private final String anchor;

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    public LaunchWebViewActivityAction(@NotNull String title, @NotNull String url, String str, SDUIAnalytics sDUIAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        this.title = title;
        this.url = url;
        this.anchor = str;
        this.analytics = sDUIAnalytics;
    }

    public static /* synthetic */ LaunchWebViewActivityAction copy$default(LaunchWebViewActivityAction launchWebViewActivityAction, String str, String str2, String str3, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = launchWebViewActivityAction.title;
        }
        if ((i14 & 2) != 0) {
            str2 = launchWebViewActivityAction.url;
        }
        if ((i14 & 4) != 0) {
            str3 = launchWebViewActivityAction.anchor;
        }
        if ((i14 & 8) != 0) {
            sDUIAnalytics = launchWebViewActivityAction.analytics;
        }
        return launchWebViewActivityAction.copy(str, str2, str3, sDUIAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAnchor() {
        return this.anchor;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final LaunchWebViewActivityAction copy(@NotNull String title, @NotNull String url, String anchor, SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        return new LaunchWebViewActivityAction(title, url, anchor, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchWebViewActivityAction)) {
            return false;
        }
        LaunchWebViewActivityAction launchWebViewActivityAction = (LaunchWebViewActivityAction) other;
        return Intrinsics.m123810e(this.title, launchWebViewActivityAction.title) && Intrinsics.m123810e(this.url, launchWebViewActivityAction.url) && Intrinsics.m123810e(this.anchor, launchWebViewActivityAction.anchor) && Intrinsics.m123810e(this.analytics, launchWebViewActivityAction.analytics);
    }

    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public final String getAnchor() {
        return this.anchor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.url.hashCode()) * 31;
        String str = this.anchor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode2 + (sDUIAnalytics != null ? sDUIAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LaunchWebViewActivityAction(title=" + this.title + ", url=" + this.url + ", anchor=" + this.anchor + ", analytics=" + this.analytics + ")";
    }
}
