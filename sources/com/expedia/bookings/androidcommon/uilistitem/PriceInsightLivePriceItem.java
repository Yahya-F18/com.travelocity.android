package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import java.util.List;
import jl2.PriceInsightLivePriceContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightLivePriceItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "", "", "Lcom/expedia/bookings/androidcommon/uilistitem/DisplayAnalytics;", "displayAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "onClickAnalytics", "Ljl2/q;", "livePriceContent", "<init>", "(Ljava/util/List;Ljava/util/List;Ljl2/q;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljl2/q;", "copy", "(Ljava/util/List;Ljava/util/List;Ljl2/q;)Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getDisplayAnalytics", "getOnClickAnalytics", "Ljl2/q;", "getLivePriceContent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PriceInsightLivePriceItem {
    public static final int $stable = 8;

    @NotNull
    private final List<DisplayAnalytics> displayAnalytics;

    @NotNull
    private final PriceInsightLivePriceContent livePriceContent;

    @NotNull
    private final List<SDUIAnalytics> onClickAnalytics;

    public PriceInsightLivePriceItem(@NotNull List<DisplayAnalytics> displayAnalytics, @NotNull List<SDUIAnalytics> onClickAnalytics, @NotNull PriceInsightLivePriceContent livePriceContent) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(onClickAnalytics, "onClickAnalytics");
        Intrinsics.checkNotNullParameter(livePriceContent, "livePriceContent");
        this.displayAnalytics = displayAnalytics;
        this.onClickAnalytics = onClickAnalytics;
        this.livePriceContent = livePriceContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceInsightLivePriceItem copy$default(PriceInsightLivePriceItem priceInsightLivePriceItem, List list, List list2, PriceInsightLivePriceContent priceInsightLivePriceContent, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = priceInsightLivePriceItem.displayAnalytics;
        }
        if ((i14 & 2) != 0) {
            list2 = priceInsightLivePriceItem.onClickAnalytics;
        }
        if ((i14 & 4) != 0) {
            priceInsightLivePriceContent = priceInsightLivePriceItem.livePriceContent;
        }
        return priceInsightLivePriceItem.copy(list, list2, priceInsightLivePriceContent);
    }

    @NotNull
    public final List<DisplayAnalytics> component1() {
        return this.displayAnalytics;
    }

    @NotNull
    public final List<SDUIAnalytics> component2() {
        return this.onClickAnalytics;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final PriceInsightLivePriceContent getLivePriceContent() {
        return this.livePriceContent;
    }

    @NotNull
    public final PriceInsightLivePriceItem copy(@NotNull List<DisplayAnalytics> displayAnalytics, @NotNull List<SDUIAnalytics> onClickAnalytics, @NotNull PriceInsightLivePriceContent livePriceContent) {
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(onClickAnalytics, "onClickAnalytics");
        Intrinsics.checkNotNullParameter(livePriceContent, "livePriceContent");
        return new PriceInsightLivePriceItem(displayAnalytics, onClickAnalytics, livePriceContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInsightLivePriceItem)) {
            return false;
        }
        PriceInsightLivePriceItem priceInsightLivePriceItem = (PriceInsightLivePriceItem) other;
        return Intrinsics.m123810e(this.displayAnalytics, priceInsightLivePriceItem.displayAnalytics) && Intrinsics.m123810e(this.onClickAnalytics, priceInsightLivePriceItem.onClickAnalytics) && Intrinsics.m123810e(this.livePriceContent, priceInsightLivePriceItem.livePriceContent);
    }

    @NotNull
    public final List<DisplayAnalytics> getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    @NotNull
    public final PriceInsightLivePriceContent getLivePriceContent() {
        return this.livePriceContent;
    }

    @NotNull
    public final List<SDUIAnalytics> getOnClickAnalytics() {
        return this.onClickAnalytics;
    }

    public int hashCode() {
        return (((this.displayAnalytics.hashCode() * 31) + this.onClickAnalytics.hashCode()) * 31) + this.livePriceContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceInsightLivePriceItem(displayAnalytics=" + this.displayAnalytics + ", onClickAnalytics=" + this.onClickAnalytics + ", livePriceContent=" + this.livePriceContent + ")";
    }
}
