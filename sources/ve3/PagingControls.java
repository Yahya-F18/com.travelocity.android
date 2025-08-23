package ve3;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamVideoGestureAccessibilityData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lve3/g;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "previousAccessibility", "previousDisabledAccessibility", "nextAccessibility", "nextDisabledAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "one-graph_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ve3.g, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class PagingControls {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previousAccessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String previousDisabledAccessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nextAccessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nextDisabledAccessibility;

    public PagingControls(@NotNull String accessibility, @NotNull String previousAccessibility, @NotNull String previousDisabledAccessibility, @NotNull String nextAccessibility, @NotNull String nextDisabledAccessibility) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(previousAccessibility, "previousAccessibility");
        Intrinsics.checkNotNullParameter(previousDisabledAccessibility, "previousDisabledAccessibility");
        Intrinsics.checkNotNullParameter(nextAccessibility, "nextAccessibility");
        Intrinsics.checkNotNullParameter(nextDisabledAccessibility, "nextDisabledAccessibility");
        this.accessibility = accessibility;
        this.previousAccessibility = previousAccessibility;
        this.previousDisabledAccessibility = previousDisabledAccessibility;
        this.nextAccessibility = nextAccessibility;
        this.nextDisabledAccessibility = nextDisabledAccessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getNextAccessibility() {
        return this.nextAccessibility;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getNextDisabledAccessibility() {
        return this.nextDisabledAccessibility;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPreviousAccessibility() {
        return this.previousAccessibility;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPreviousDisabledAccessibility() {
        return this.previousDisabledAccessibility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PagingControls)) {
            return false;
        }
        PagingControls pagingControls = (PagingControls) other;
        return Intrinsics.m123810e(this.accessibility, pagingControls.accessibility) && Intrinsics.m123810e(this.previousAccessibility, pagingControls.previousAccessibility) && Intrinsics.m123810e(this.previousDisabledAccessibility, pagingControls.previousDisabledAccessibility) && Intrinsics.m123810e(this.nextAccessibility, pagingControls.nextAccessibility) && Intrinsics.m123810e(this.nextDisabledAccessibility, pagingControls.nextDisabledAccessibility);
    }

    public int hashCode() {
        return (((((((this.accessibility.hashCode() * 31) + this.previousAccessibility.hashCode()) * 31) + this.previousDisabledAccessibility.hashCode()) * 31) + this.nextAccessibility.hashCode()) * 31) + this.nextDisabledAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "PagingControls(accessibility=" + this.accessibility + ", previousAccessibility=" + this.previousAccessibility + ", previousDisabledAccessibility=" + this.previousDisabledAccessibility + ", nextAccessibility=" + this.nextAccessibility + ", nextDisabledAccessibility=" + this.nextDisabledAccessibility + ")";
    }
}
