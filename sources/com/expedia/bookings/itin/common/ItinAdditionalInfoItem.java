package com.expedia.bookings.itin.common;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinPricingAdditionInfoViewModelInterface.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ItinAdditionalInfoItem;", "", "heading", "", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getContent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinAdditionalInfoItem {
    public static final int $stable = 0;

    @NotNull
    private final String content;

    @NotNull
    private final String heading;

    public ItinAdditionalInfoItem(@NotNull String heading, @NotNull String content) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(content, "content");
        this.heading = heading;
        this.content = content;
    }

    public static /* synthetic */ ItinAdditionalInfoItem copy$default(ItinAdditionalInfoItem itinAdditionalInfoItem, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itinAdditionalInfoItem.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = itinAdditionalInfoItem.content;
        }
        return itinAdditionalInfoItem.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final ItinAdditionalInfoItem copy(@NotNull String heading, @NotNull String content) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(content, "content");
        return new ItinAdditionalInfoItem(heading, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinAdditionalInfoItem)) {
            return false;
        }
        ItinAdditionalInfoItem itinAdditionalInfoItem = (ItinAdditionalInfoItem) other;
        return Intrinsics.m123810e(this.heading, itinAdditionalInfoItem.heading) && Intrinsics.m123810e(this.content, itinAdditionalInfoItem.content);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public int hashCode() {
        return (this.heading.hashCode() * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "ItinAdditionalInfoItem(heading=" + this.heading + ", content=" + this.content + ")";
    }
}
