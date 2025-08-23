package com.expedia.p125lx.infosite.cleanliness;

import com.expedia.bookings.data.hotels.CleanlinessAndSafetyPractices;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCleanlinessSummaryContent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryContent;", "", "heading", "", "detailRefText", "items", "", "Lcom/expedia/lx/infosite/cleanliness/LXCleanlinessSummaryItemContent;", "detailContent", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;)V", "getHeading", "()Ljava/lang/String;", "getDetailRefText", "getItems", "()Ljava/util/List;", "getDetailContent", "()Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LXCleanlinessSummaryContent {
    public static final int $stable = 8;
    private final CleanlinessAndSafetyPractices detailContent;

    @NotNull
    private final String detailRefText;

    @NotNull
    private final String heading;

    @NotNull
    private final List<LXCleanlinessSummaryItemContent> items;

    public LXCleanlinessSummaryContent(@NotNull String heading, @NotNull String detailRefText, @NotNull List<LXCleanlinessSummaryItemContent> items, CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(detailRefText, "detailRefText");
        Intrinsics.checkNotNullParameter(items, "items");
        this.heading = heading;
        this.detailRefText = detailRefText;
        this.items = items;
        this.detailContent = cleanlinessAndSafetyPractices;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LXCleanlinessSummaryContent copy$default(LXCleanlinessSummaryContent lXCleanlinessSummaryContent, String str, String str2, List list, CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXCleanlinessSummaryContent.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = lXCleanlinessSummaryContent.detailRefText;
        }
        if ((i14 & 4) != 0) {
            list = lXCleanlinessSummaryContent.items;
        }
        if ((i14 & 8) != 0) {
            cleanlinessAndSafetyPractices = lXCleanlinessSummaryContent.detailContent;
        }
        return lXCleanlinessSummaryContent.copy(str, str2, list, cleanlinessAndSafetyPractices);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDetailRefText() {
        return this.detailRefText;
    }

    @NotNull
    public final List<LXCleanlinessSummaryItemContent> component3() {
        return this.items;
    }

    /* renamed from: component4, reason: from getter */
    public final CleanlinessAndSafetyPractices getDetailContent() {
        return this.detailContent;
    }

    @NotNull
    public final LXCleanlinessSummaryContent copy(@NotNull String heading, @NotNull String detailRefText, @NotNull List<LXCleanlinessSummaryItemContent> items, CleanlinessAndSafetyPractices detailContent) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(detailRefText, "detailRefText");
        Intrinsics.checkNotNullParameter(items, "items");
        return new LXCleanlinessSummaryContent(heading, detailRefText, items, detailContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXCleanlinessSummaryContent)) {
            return false;
        }
        LXCleanlinessSummaryContent lXCleanlinessSummaryContent = (LXCleanlinessSummaryContent) other;
        return Intrinsics.m123810e(this.heading, lXCleanlinessSummaryContent.heading) && Intrinsics.m123810e(this.detailRefText, lXCleanlinessSummaryContent.detailRefText) && Intrinsics.m123810e(this.items, lXCleanlinessSummaryContent.items) && Intrinsics.m123810e(this.detailContent, lXCleanlinessSummaryContent.detailContent);
    }

    public final CleanlinessAndSafetyPractices getDetailContent() {
        return this.detailContent;
    }

    @NotNull
    public final String getDetailRefText() {
        return this.detailRefText;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<LXCleanlinessSummaryItemContent> getItems() {
        return this.items;
    }

    public int hashCode() {
        int iHashCode = ((((this.heading.hashCode() * 31) + this.detailRefText.hashCode()) * 31) + this.items.hashCode()) * 31;
        CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices = this.detailContent;
        return iHashCode + (cleanlinessAndSafetyPractices == null ? 0 : cleanlinessAndSafetyPractices.hashCode());
    }

    @NotNull
    public String toString() {
        return "LXCleanlinessSummaryContent(heading=" + this.heading + ", detailRefText=" + this.detailRefText + ", items=" + this.items + ", detailContent=" + this.detailContent + ")";
    }

    public /* synthetic */ LXCleanlinessSummaryContent(String str, String str2, List list, CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? C41063f.m123527n() : list, (i14 & 8) != 0 ? null : cleanlinessAndSafetyPractices);
    }
}
