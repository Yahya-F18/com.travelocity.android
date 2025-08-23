package com.expedia.bookings.androidcommon.action;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPostPurchaseAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction;", "", "<init>", "()V", "OnCardClick", "Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction$OnCardClick;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class InsurtechPostPurchaseCardInteraction {
    public static final int $stable = 0;

    /* compiled from: InsurtechPostPurchaseAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction$OnCardClick;", "Lcom/expedia/bookings/androidcommon/action/InsurtechPostPurchaseCardInteraction;", "link", "", "clickAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getLink", "()Ljava/lang/String;", "getClickAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnCardClick extends InsurtechPostPurchaseCardInteraction {
        public static final int $stable = 8;
        private final SDUIAnalytics clickAnalytics;

        @NotNull
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnCardClick(@NotNull String link, SDUIAnalytics sDUIAnalytics) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.link = link;
            this.clickAnalytics = sDUIAnalytics;
        }

        public final SDUIAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        public final String getLink() {
            return this.link;
        }
    }

    public /* synthetic */ InsurtechPostPurchaseCardInteraction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private InsurtechPostPurchaseCardInteraction() {
    }
}
