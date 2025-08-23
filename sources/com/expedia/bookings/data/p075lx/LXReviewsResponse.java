package com.expedia.bookings.data.p075lx;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsResponse.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXReviewsResponse;", "", "comments", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/data/lx/LXReview;", "Lkotlin/collections/ArrayList;", "total", "", "error", "", "<init>", "(Ljava/util/ArrayList;ILjava/lang/String;)V", "getComments", "()Ljava/util/ArrayList;", "getTotal", "()I", "getError", "()Ljava/lang/String;", "hasErrors", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXReviewsResponse {

    @NotNull
    private final ArrayList<LXReview> comments;
    private final String error;
    private final int total;

    public LXReviewsResponse() {
        this(null, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LXReviewsResponse copy$default(LXReviewsResponse lXReviewsResponse, ArrayList arrayList, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            arrayList = lXReviewsResponse.comments;
        }
        if ((i15 & 2) != 0) {
            i14 = lXReviewsResponse.total;
        }
        if ((i15 & 4) != 0) {
            str = lXReviewsResponse.error;
        }
        return lXReviewsResponse.copy(arrayList, i14, str);
    }

    @NotNull
    public final ArrayList<LXReview> component1() {
        return this.comments;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component3, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final LXReviewsResponse copy(@NotNull ArrayList<LXReview> comments, int total, String error) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        return new LXReviewsResponse(comments, total, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewsResponse)) {
            return false;
        }
        LXReviewsResponse lXReviewsResponse = (LXReviewsResponse) other;
        return Intrinsics.m123810e(this.comments, lXReviewsResponse.comments) && this.total == lXReviewsResponse.total && Intrinsics.m123810e(this.error, lXReviewsResponse.error);
    }

    @NotNull
    public final ArrayList<LXReview> getComments() {
        return this.comments;
    }

    public final String getError() {
        return this.error;
    }

    public final int getTotal() {
        return this.total;
    }

    public final boolean hasErrors() {
        String str = this.error;
        return str != null && Intrinsics.m123810e(str, "No comments");
    }

    public int hashCode() {
        int iHashCode = ((this.comments.hashCode() * 31) + Integer.hashCode(this.total)) * 31;
        String str = this.error;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "LXReviewsResponse(comments=" + this.comments + ", total=" + this.total + ", error=" + this.error + ")";
    }

    public LXReviewsResponse(@NotNull ArrayList<LXReview> comments, int i14, String str) {
        Intrinsics.checkNotNullParameter(comments, "comments");
        this.comments = comments;
        this.total = i14;
        this.error = str;
    }

    public /* synthetic */ LXReviewsResponse(ArrayList arrayList, int i14, String str, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? new ArrayList() : arrayList, (i15 & 2) != 0 ? 0 : i14, (i15 & 4) != 0 ? null : str);
    }
}
