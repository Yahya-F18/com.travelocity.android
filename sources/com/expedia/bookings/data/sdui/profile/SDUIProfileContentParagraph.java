package com.expedia.bookings.data.sdui.profile;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileContentParagraph;", "", "heading", "", "secondaryHeadings", "", "textItems", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileContentTextItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getHeading", "()Ljava/lang/String;", "getSecondaryHeadings", "()Ljava/util/List;", "getTextItems", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIProfileContentParagraph {
    private final String heading;

    @NotNull
    private final List<String> secondaryHeadings;

    @NotNull
    private final List<SDUIProfileContentTextItem> textItems;

    public SDUIProfileContentParagraph(String str, @NotNull List<String> secondaryHeadings, @NotNull List<SDUIProfileContentTextItem> textItems) {
        Intrinsics.checkNotNullParameter(secondaryHeadings, "secondaryHeadings");
        Intrinsics.checkNotNullParameter(textItems, "textItems");
        this.heading = str;
        this.secondaryHeadings = secondaryHeadings;
        this.textItems = textItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIProfileContentParagraph copy$default(SDUIProfileContentParagraph sDUIProfileContentParagraph, String str, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIProfileContentParagraph.heading;
        }
        if ((i14 & 2) != 0) {
            list = sDUIProfileContentParagraph.secondaryHeadings;
        }
        if ((i14 & 4) != 0) {
            list2 = sDUIProfileContentParagraph.textItems;
        }
        return sDUIProfileContentParagraph.copy(str, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<String> component2() {
        return this.secondaryHeadings;
    }

    @NotNull
    public final List<SDUIProfileContentTextItem> component3() {
        return this.textItems;
    }

    @NotNull
    public final SDUIProfileContentParagraph copy(String heading, @NotNull List<String> secondaryHeadings, @NotNull List<SDUIProfileContentTextItem> textItems) {
        Intrinsics.checkNotNullParameter(secondaryHeadings, "secondaryHeadings");
        Intrinsics.checkNotNullParameter(textItems, "textItems");
        return new SDUIProfileContentParagraph(heading, secondaryHeadings, textItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIProfileContentParagraph)) {
            return false;
        }
        SDUIProfileContentParagraph sDUIProfileContentParagraph = (SDUIProfileContentParagraph) other;
        return Intrinsics.m123810e(this.heading, sDUIProfileContentParagraph.heading) && Intrinsics.m123810e(this.secondaryHeadings, sDUIProfileContentParagraph.secondaryHeadings) && Intrinsics.m123810e(this.textItems, sDUIProfileContentParagraph.textItems);
    }

    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final List<String> getSecondaryHeadings() {
        return this.secondaryHeadings;
    }

    @NotNull
    public final List<SDUIProfileContentTextItem> getTextItems() {
        return this.textItems;
    }

    public int hashCode() {
        String str = this.heading;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.secondaryHeadings.hashCode()) * 31) + this.textItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIProfileContentParagraph(heading=" + this.heading + ", secondaryHeadings=" + this.secondaryHeadings + ", textItems=" + this.textItems + ")";
    }
}
