package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.data.hotels.ViewHolderData;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsResponse.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXReviewsSortAndFilter;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "heading", "", PillElement.JSON_PROPERTY_LABEL, UrlParamsAndKeys.optionsParam, "", "Lcom/expedia/bookings/data/lx/LXReviewsSortOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getHeading", "()Ljava/lang/String;", "getLabel", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXReviewsSortAndFilter implements ViewHolderData {
    private final String heading;
    private final String label;

    @NotNull
    private final List<LXReviewsSortOption> options;

    public LXReviewsSortAndFilter(String str, String str2, @NotNull List<LXReviewsSortOption> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.heading = str;
        this.label = str2;
        this.options = options;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LXReviewsSortAndFilter copy$default(LXReviewsSortAndFilter lXReviewsSortAndFilter, String str, String str2, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXReviewsSortAndFilter.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = lXReviewsSortAndFilter.label;
        }
        if ((i14 & 4) != 0) {
            list = lXReviewsSortAndFilter.options;
        }
        return lXReviewsSortAndFilter.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final List<LXReviewsSortOption> component3() {
        return this.options;
    }

    @NotNull
    public final LXReviewsSortAndFilter copy(String heading, String label, @NotNull List<LXReviewsSortOption> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new LXReviewsSortAndFilter(heading, label, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewsSortAndFilter)) {
            return false;
        }
        LXReviewsSortAndFilter lXReviewsSortAndFilter = (LXReviewsSortAndFilter) other;
        return Intrinsics.m123810e(this.heading, lXReviewsSortAndFilter.heading) && Intrinsics.m123810e(this.label, lXReviewsSortAndFilter.label) && Intrinsics.m123810e(this.options, lXReviewsSortAndFilter.options);
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final List<LXReviewsSortOption> getOptions() {
        return this.options;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.label;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXReviewsSortAndFilter(heading=" + this.heading + ", label=" + this.label + ", options=" + this.options + ")";
    }
}
