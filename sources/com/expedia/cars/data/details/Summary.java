package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/cars/data/details/Summary;", "", "lineItems", "", "Lcom/expedia/cars/data/details/LineItem;", "notIncludedInTotal", "Lcom/expedia/cars/data/details/BreakupSection;", "title", "", "total", "<init>", "(Ljava/util/List;Lcom/expedia/cars/data/details/BreakupSection;Ljava/lang/String;Ljava/lang/String;)V", "getLineItems", "()Ljava/util/List;", "getNotIncludedInTotal", "()Lcom/expedia/cars/data/details/BreakupSection;", "getTitle", "()Ljava/lang/String;", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Summary {
    public static final int $stable = 8;

    @NotNull
    private final List<LineItem> lineItems;
    private final BreakupSection notIncludedInTotal;

    @NotNull
    private final String title;

    @NotNull
    private final String total;

    public Summary(@NotNull List<LineItem> lineItems, BreakupSection breakupSection, @NotNull String title, @NotNull String total) {
        Intrinsics.checkNotNullParameter(lineItems, "lineItems");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(total, "total");
        this.lineItems = lineItems;
        this.notIncludedInTotal = breakupSection;
        this.title = title;
        this.total = total;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Summary copy$default(Summary summary, List list, BreakupSection breakupSection, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = summary.lineItems;
        }
        if ((i14 & 2) != 0) {
            breakupSection = summary.notIncludedInTotal;
        }
        if ((i14 & 4) != 0) {
            str = summary.title;
        }
        if ((i14 & 8) != 0) {
            str2 = summary.total;
        }
        return summary.copy(list, breakupSection, str, str2);
    }

    @NotNull
    public final List<LineItem> component1() {
        return this.lineItems;
    }

    /* renamed from: component2, reason: from getter */
    public final BreakupSection getNotIncludedInTotal() {
        return this.notIncludedInTotal;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    @NotNull
    public final Summary copy(@NotNull List<LineItem> lineItems, BreakupSection notIncludedInTotal, @NotNull String title, @NotNull String total) {
        Intrinsics.checkNotNullParameter(lineItems, "lineItems");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(total, "total");
        return new Summary(lineItems, notIncludedInTotal, title, total);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Summary)) {
            return false;
        }
        Summary summary = (Summary) other;
        return Intrinsics.m123810e(this.lineItems, summary.lineItems) && Intrinsics.m123810e(this.notIncludedInTotal, summary.notIncludedInTotal) && Intrinsics.m123810e(this.title, summary.title) && Intrinsics.m123810e(this.total, summary.total);
    }

    @NotNull
    public final List<LineItem> getLineItems() {
        return this.lineItems;
    }

    public final BreakupSection getNotIncludedInTotal() {
        return this.notIncludedInTotal;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = this.lineItems.hashCode() * 31;
        BreakupSection breakupSection = this.notIncludedInTotal;
        return ((((iHashCode + (breakupSection == null ? 0 : breakupSection.hashCode())) * 31) + this.title.hashCode()) * 31) + this.total.hashCode();
    }

    @NotNull
    public String toString() {
        return "Summary(lineItems=" + this.lineItems + ", notIncludedInTotal=" + this.notIncludedInTotal + ", title=" + this.title + ", total=" + this.total + ")";
    }
}
