package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import java.util.List;
import jl2.AbstractC37071a;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b)\u0010\u0014R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010\u0017¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "", "Ljl2/a;", "content", "", "displayIndex", "", "Lcom/expedia/bookings/androidcommon/uilistitem/DisplayAnalytics;", "displayAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "onClickAnalytics", "Lcom/expedia/bookings/androidcommon/uilistitem/Action;", "action", "<init>", "(Ljl2/a;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/Action;)V", "component1", "()Ljl2/a;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/util/List;", "component4", "component5", "()Lcom/expedia/bookings/androidcommon/uilistitem/Action;", "copy", "(Ljl2/a;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/Action;)Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljl2/a;", "getContent", "Ljava/lang/Integer;", "getDisplayIndex", "Ljava/util/List;", "getDisplayAnalytics", "getOnClickAnalytics", "Lcom/expedia/bookings/androidcommon/uilistitem/Action;", "getAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class InsightCardContentItem {
    public static final int $stable = 8;

    @NotNull
    private final Action action;

    @NotNull
    private final AbstractC37071a content;

    @NotNull
    private final List<DisplayAnalytics> displayAnalytics;
    private final Integer displayIndex;

    @NotNull
    private final List<SDUIAnalytics> onClickAnalytics;

    public InsightCardContentItem(@NotNull AbstractC37071a content, Integer num, @NotNull List<DisplayAnalytics> displayAnalytics, @NotNull List<SDUIAnalytics> onClickAnalytics, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(onClickAnalytics, "onClickAnalytics");
        Intrinsics.checkNotNullParameter(action, "action");
        this.content = content;
        this.displayIndex = num;
        this.displayAnalytics = displayAnalytics;
        this.onClickAnalytics = onClickAnalytics;
        this.action = action;
    }

    public static /* synthetic */ InsightCardContentItem copy$default(InsightCardContentItem insightCardContentItem, AbstractC37071a abstractC37071a, Integer num, List list, List list2, Action action, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC37071a = insightCardContentItem.content;
        }
        if ((i14 & 2) != 0) {
            num = insightCardContentItem.displayIndex;
        }
        if ((i14 & 4) != 0) {
            list = insightCardContentItem.displayAnalytics;
        }
        if ((i14 & 8) != 0) {
            list2 = insightCardContentItem.onClickAnalytics;
        }
        if ((i14 & 16) != 0) {
            action = insightCardContentItem.action;
        }
        Action action2 = action;
        List list3 = list;
        return insightCardContentItem.copy(abstractC37071a, num, list3, list2, action2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AbstractC37071a getContent() {
        return this.content;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getDisplayIndex() {
        return this.displayIndex;
    }

    @NotNull
    public final List<DisplayAnalytics> component3() {
        return this.displayAnalytics;
    }

    @NotNull
    public final List<SDUIAnalytics> component4() {
        return this.onClickAnalytics;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final InsightCardContentItem copy(@NotNull AbstractC37071a content, Integer displayIndex, @NotNull List<DisplayAnalytics> displayAnalytics, @NotNull List<SDUIAnalytics> onClickAnalytics, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(onClickAnalytics, "onClickAnalytics");
        Intrinsics.checkNotNullParameter(action, "action");
        return new InsightCardContentItem(content, displayIndex, displayAnalytics, onClickAnalytics, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsightCardContentItem)) {
            return false;
        }
        InsightCardContentItem insightCardContentItem = (InsightCardContentItem) other;
        return Intrinsics.m123810e(this.content, insightCardContentItem.content) && Intrinsics.m123810e(this.displayIndex, insightCardContentItem.displayIndex) && Intrinsics.m123810e(this.displayAnalytics, insightCardContentItem.displayAnalytics) && Intrinsics.m123810e(this.onClickAnalytics, insightCardContentItem.onClickAnalytics) && Intrinsics.m123810e(this.action, insightCardContentItem.action);
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final AbstractC37071a getContent() {
        return this.content;
    }

    @NotNull
    public final List<DisplayAnalytics> getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    public final Integer getDisplayIndex() {
        return this.displayIndex;
    }

    @NotNull
    public final List<SDUIAnalytics> getOnClickAnalytics() {
        return this.onClickAnalytics;
    }

    public int hashCode() {
        int iHashCode = this.content.hashCode() * 31;
        Integer num = this.displayIndex;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.displayAnalytics.hashCode()) * 31) + this.onClickAnalytics.hashCode()) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsightCardContentItem(content=" + this.content + ", displayIndex=" + this.displayIndex + ", displayAnalytics=" + this.displayAnalytics + ", onClickAnalytics=" + this.onClickAnalytics + ", action=" + this.action + ")";
    }

    public /* synthetic */ InsightCardContentItem(AbstractC37071a abstractC37071a, Integer num, List list, List list2, Action action, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC37071a, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? C41063f.m123527n() : list2, action);
    }
}
