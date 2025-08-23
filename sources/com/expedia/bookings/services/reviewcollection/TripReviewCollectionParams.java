package com.expedia.bookings.services.reviewcollection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.d63;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripReviewCollectionParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", "", "", "includeCarousel", "includeSheet", "Lmd0/d63;", "ctaLocation", "<init>", "(ZZLmd0/d63;)V", "component1", "()Z", "component2", "component3", "()Lmd0/d63;", "copy", "(ZZLmd0/d63;)Lcom/expedia/bookings/services/reviewcollection/TripReviewCollectionParams;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getIncludeCarousel", "getIncludeSheet", "Lmd0/d63;", "getCtaLocation", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripReviewCollectionParams {

    @NotNull
    private final d63 ctaLocation;
    private final boolean includeCarousel;
    private final boolean includeSheet;

    public TripReviewCollectionParams(boolean z14, boolean z15, @NotNull d63 ctaLocation) {
        Intrinsics.checkNotNullParameter(ctaLocation, "ctaLocation");
        this.includeCarousel = z14;
        this.includeSheet = z15;
        this.ctaLocation = ctaLocation;
    }

    public static /* synthetic */ TripReviewCollectionParams copy$default(TripReviewCollectionParams tripReviewCollectionParams, boolean z14, boolean z15, d63 d63Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = tripReviewCollectionParams.includeCarousel;
        }
        if ((i14 & 2) != 0) {
            z15 = tripReviewCollectionParams.includeSheet;
        }
        if ((i14 & 4) != 0) {
            d63Var = tripReviewCollectionParams.ctaLocation;
        }
        return tripReviewCollectionParams.copy(z14, z15, d63Var);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIncludeCarousel() {
        return this.includeCarousel;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIncludeSheet() {
        return this.includeSheet;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final d63 getCtaLocation() {
        return this.ctaLocation;
    }

    @NotNull
    public final TripReviewCollectionParams copy(boolean includeCarousel, boolean includeSheet, @NotNull d63 ctaLocation) {
        Intrinsics.checkNotNullParameter(ctaLocation, "ctaLocation");
        return new TripReviewCollectionParams(includeCarousel, includeSheet, ctaLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripReviewCollectionParams)) {
            return false;
        }
        TripReviewCollectionParams tripReviewCollectionParams = (TripReviewCollectionParams) other;
        return this.includeCarousel == tripReviewCollectionParams.includeCarousel && this.includeSheet == tripReviewCollectionParams.includeSheet && this.ctaLocation == tripReviewCollectionParams.ctaLocation;
    }

    @NotNull
    public final d63 getCtaLocation() {
        return this.ctaLocation;
    }

    public final boolean getIncludeCarousel() {
        return this.includeCarousel;
    }

    public final boolean getIncludeSheet() {
        return this.includeSheet;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.includeCarousel) * 31) + Boolean.hashCode(this.includeSheet)) * 31) + this.ctaLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripReviewCollectionParams(includeCarousel=" + this.includeCarousel + ", includeSheet=" + this.includeSheet + ", ctaLocation=" + this.ctaLocation + ")";
    }

    public /* synthetic */ TripReviewCollectionParams(boolean z14, boolean z15, d63 d63Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, z15, (i14 & 4) != 0 ? d63.f189662h : d63Var);
    }
}
