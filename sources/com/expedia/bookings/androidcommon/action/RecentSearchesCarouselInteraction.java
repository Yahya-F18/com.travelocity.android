package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchesCarouselAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction;", "", "<init>", "()V", "OnCardClick", "OnCloseIconClick", "Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction$OnCardClick;", "Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction$OnCloseIconClick;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class RecentSearchesCarouselInteraction {
    public static final int $stable = 0;

    /* compiled from: RecentSearchesCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction$OnCardClick;", "Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction;", "url", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getUrl", "()Ljava/lang/String;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnCardClick extends RecentSearchesCarouselInteraction {
        public static final int $stable = 8;

        @NotNull
        private final SDUIAnalytics analytics;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCardClick(@NotNull String url, @NotNull SDUIAnalytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.url = url;
            this.analytics = analytics;
        }

        @NotNull
        public final SDUIAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: RecentSearchesCarouselAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction$OnCloseIconClick;", "Lcom/expedia/bookings/androidcommon/action/RecentSearchesCarouselInteraction;", "searchId", "", "<init>", "(Ljava/lang/String;)V", "getSearchId", "()Ljava/lang/String;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnCloseIconClick extends RecentSearchesCarouselInteraction {
        public static final int $stable = 0;
        private final String searchId;

        public OnCloseIconClick(String str) {
            super(null);
            this.searchId = str;
        }

        public final String getSearchId() {
            return this.searchId;
        }
    }

    public /* synthetic */ RecentSearchesCarouselInteraction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RecentSearchesCarouselInteraction() {
    }
}
