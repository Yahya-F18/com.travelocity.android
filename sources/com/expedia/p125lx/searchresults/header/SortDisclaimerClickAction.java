package com.expedia.p125lx.searchresults.header;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortDisclaimer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/searchresults/header/SortDisclaimerClickAction;", "", "linkUrl", "", "analytics", "Lcom/expedia/lx/searchresults/header/Analytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/lx/searchresults/header/Analytics;)V", "getLinkUrl", "()Ljava/lang/String;", "getAnalytics", "()Lcom/expedia/lx/searchresults/header/Analytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SortDisclaimerClickAction {
    public static final int $stable = 0;

    @NotNull
    private final Analytics analytics;
    private final String linkUrl;

    public SortDisclaimerClickAction(String str, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.linkUrl = str;
        this.analytics = analytics;
    }

    public static /* synthetic */ SortDisclaimerClickAction copy$default(SortDisclaimerClickAction sortDisclaimerClickAction, String str, Analytics analytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sortDisclaimerClickAction.linkUrl;
        }
        if ((i14 & 2) != 0) {
            analytics = sortDisclaimerClickAction.analytics;
        }
        return sortDisclaimerClickAction.copy(str, analytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SortDisclaimerClickAction copy(String linkUrl, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SortDisclaimerClickAction(linkUrl, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortDisclaimerClickAction)) {
            return false;
        }
        SortDisclaimerClickAction sortDisclaimerClickAction = (SortDisclaimerClickAction) other;
        return Intrinsics.m123810e(this.linkUrl, sortDisclaimerClickAction.linkUrl) && Intrinsics.m123810e(this.analytics, sortDisclaimerClickAction.analytics);
    }

    @NotNull
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public int hashCode() {
        String str = this.linkUrl;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SortDisclaimerClickAction(linkUrl=" + this.linkUrl + ", analytics=" + this.analytics + ")";
    }
}
