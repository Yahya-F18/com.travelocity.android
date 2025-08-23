package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedUpComingCarouselClickAction.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/SavedUpComingCarouselClickAction;", "Lcom/expedia/bookings/androidcommon/action/NavigateFromStorefrontAction;", "uri", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "isCardClick", "", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)V", "getUri", "()Ljava/lang/String;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SavedUpComingCarouselClickAction implements NavigateFromStorefrontAction {
    public static final int $stable = 8;

    @NotNull
    private final SDUIAnalytics analytics;
    private final boolean isCardClick;

    @NotNull
    private final String uri;

    public SavedUpComingCarouselClickAction(@NotNull String uri, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.uri = uri;
        this.analytics = analytics;
        this.isCardClick = z14;
    }

    public static /* synthetic */ SavedUpComingCarouselClickAction copy$default(SavedUpComingCarouselClickAction savedUpComingCarouselClickAction, String str, SDUIAnalytics sDUIAnalytics, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = savedUpComingCarouselClickAction.uri;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = savedUpComingCarouselClickAction.analytics;
        }
        if ((i14 & 4) != 0) {
            z14 = savedUpComingCarouselClickAction.isCardClick;
        }
        return savedUpComingCarouselClickAction.copy(str, sDUIAnalytics, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsCardClick() {
        return this.isCardClick;
    }

    @NotNull
    public final SavedUpComingCarouselClickAction copy(@NotNull String uri, @NotNull SDUIAnalytics analytics, boolean isCardClick) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SavedUpComingCarouselClickAction(uri, analytics, isCardClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedUpComingCarouselClickAction)) {
            return false;
        }
        SavedUpComingCarouselClickAction savedUpComingCarouselClickAction = (SavedUpComingCarouselClickAction) other;
        return Intrinsics.m123810e(this.uri, savedUpComingCarouselClickAction.uri) && Intrinsics.m123810e(this.analytics, savedUpComingCarouselClickAction.analytics) && this.isCardClick == savedUpComingCarouselClickAction.isCardClick;
    }

    @NotNull
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        return (((this.uri.hashCode() * 31) + this.analytics.hashCode()) * 31) + Boolean.hashCode(this.isCardClick);
    }

    public final boolean isCardClick() {
        return this.isCardClick;
    }

    @NotNull
    public String toString() {
        return "SavedUpComingCarouselClickAction(uri=" + this.uri + ", analytics=" + this.analytics + ", isCardClick=" + this.isCardClick + ")";
    }

    public /* synthetic */ SavedUpComingCarouselClickAction(String str, SDUIAnalytics sDUIAnalytics, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sDUIAnalytics, (i14 & 4) != 0 ? false : z14);
    }
}
