package com.expedia.bookings.data.hotels;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HeaderData;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "heading", "", "headingAccessibilityText", "moreInfo", "Lcom/expedia/bookings/data/hotels/MoreInfo;", "progressBars", "", "Lcom/expedia/bookings/data/hotels/ProgressBarData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/MoreInfo;Ljava/util/List;)V", "getHeading", "()Ljava/lang/String;", "getHeadingAccessibilityText", "getMoreInfo", "()Lcom/expedia/bookings/data/hotels/MoreInfo;", "getProgressBars", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HeaderData implements ViewHolderData {
    private final String heading;
    private final String headingAccessibilityText;

    @NotNull
    private final MoreInfo moreInfo;
    private final List<ProgressBarData> progressBars;

    public HeaderData(String str, String str2, @NotNull MoreInfo moreInfo, List<ProgressBarData> list) {
        Intrinsics.checkNotNullParameter(moreInfo, "moreInfo");
        this.heading = str;
        this.headingAccessibilityText = str2;
        this.moreInfo = moreInfo;
        this.progressBars = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HeaderData copy$default(HeaderData headerData, String str, String str2, MoreInfo moreInfo, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = headerData.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = headerData.headingAccessibilityText;
        }
        if ((i14 & 4) != 0) {
            moreInfo = headerData.moreInfo;
        }
        if ((i14 & 8) != 0) {
            list = headerData.progressBars;
        }
        return headerData.copy(str, str2, moreInfo, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadingAccessibilityText() {
        return this.headingAccessibilityText;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final MoreInfo getMoreInfo() {
        return this.moreInfo;
    }

    public final List<ProgressBarData> component4() {
        return this.progressBars;
    }

    @NotNull
    public final HeaderData copy(String heading, String headingAccessibilityText, @NotNull MoreInfo moreInfo, List<ProgressBarData> progressBars) {
        Intrinsics.checkNotNullParameter(moreInfo, "moreInfo");
        return new HeaderData(heading, headingAccessibilityText, moreInfo, progressBars);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderData)) {
            return false;
        }
        HeaderData headerData = (HeaderData) other;
        return Intrinsics.m123810e(this.heading, headerData.heading) && Intrinsics.m123810e(this.headingAccessibilityText, headerData.headingAccessibilityText) && Intrinsics.m123810e(this.moreInfo, headerData.moreInfo) && Intrinsics.m123810e(this.progressBars, headerData.progressBars);
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getHeadingAccessibilityText() {
        return this.headingAccessibilityText;
    }

    @NotNull
    public final MoreInfo getMoreInfo() {
        return this.moreInfo;
    }

    public final List<ProgressBarData> getProgressBars() {
        return this.progressBars;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headingAccessibilityText;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.moreInfo.hashCode()) * 31;
        List<ProgressBarData> list = this.progressBars;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HeaderData(heading=" + this.heading + ", headingAccessibilityText=" + this.headingAccessibilityText + ", moreInfo=" + this.moreInfo + ", progressBars=" + this.progressBars + ")";
    }
}
