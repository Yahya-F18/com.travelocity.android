package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o30.SavedUpcomingTripCarouselQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: MergedStateFlowHolder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;", "", "Lo30/f$h;", "savedUpcomingTripItem", "Ld00/e$h;", "reviewCollectionCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;", "insurtechProductCollectionCarouselItem", "<init>", "(Lo30/f$h;Ld00/e$h;Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;)V", "component1", "()Lo30/f$h;", "component2", "()Ld00/e$h;", "component3", "()Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;", "copy", "(Lo30/f$h;Ld00/e$h;Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;)Lcom/expedia/bookings/launch/UpcomingSavedTripsAndReviewCollection;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lo30/f$h;", "getSavedUpcomingTripItem", "Ld00/e$h;", "getReviewCollectionCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;", "getInsurtechProductCollectionCarouselItem", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UpcomingSavedTripsAndReviewCollection {
    public static final int $stable = 8;
    private final InsuranceProductCollectionCarousel insurtechProductCollectionCarouselItem;
    private final TripsReviewCollectionQuery.TripsReviewCollection reviewCollectionCarouselItem;
    private final SavedUpcomingTripCarouselQuery.TripsCollection savedUpcomingTripItem;

    public UpcomingSavedTripsAndReviewCollection(SavedUpcomingTripCarouselQuery.TripsCollection tripsCollection, TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, InsuranceProductCollectionCarousel insuranceProductCollectionCarousel) {
        this.savedUpcomingTripItem = tripsCollection;
        this.reviewCollectionCarouselItem = tripsReviewCollection;
        this.insurtechProductCollectionCarouselItem = insuranceProductCollectionCarousel;
    }

    public static /* synthetic */ UpcomingSavedTripsAndReviewCollection copy$default(UpcomingSavedTripsAndReviewCollection upcomingSavedTripsAndReviewCollection, SavedUpcomingTripCarouselQuery.TripsCollection tripsCollection, TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection, InsuranceProductCollectionCarousel insuranceProductCollectionCarousel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsCollection = upcomingSavedTripsAndReviewCollection.savedUpcomingTripItem;
        }
        if ((i14 & 2) != 0) {
            tripsReviewCollection = upcomingSavedTripsAndReviewCollection.reviewCollectionCarouselItem;
        }
        if ((i14 & 4) != 0) {
            insuranceProductCollectionCarousel = upcomingSavedTripsAndReviewCollection.insurtechProductCollectionCarouselItem;
        }
        return upcomingSavedTripsAndReviewCollection.copy(tripsCollection, tripsReviewCollection, insuranceProductCollectionCarousel);
    }

    /* renamed from: component1, reason: from getter */
    public final SavedUpcomingTripCarouselQuery.TripsCollection getSavedUpcomingTripItem() {
        return this.savedUpcomingTripItem;
    }

    /* renamed from: component2, reason: from getter */
    public final TripsReviewCollectionQuery.TripsReviewCollection getReviewCollectionCarouselItem() {
        return this.reviewCollectionCarouselItem;
    }

    /* renamed from: component3, reason: from getter */
    public final InsuranceProductCollectionCarousel getInsurtechProductCollectionCarouselItem() {
        return this.insurtechProductCollectionCarouselItem;
    }

    @NotNull
    public final UpcomingSavedTripsAndReviewCollection copy(SavedUpcomingTripCarouselQuery.TripsCollection savedUpcomingTripItem, TripsReviewCollectionQuery.TripsReviewCollection reviewCollectionCarouselItem, InsuranceProductCollectionCarousel insurtechProductCollectionCarouselItem) {
        return new UpcomingSavedTripsAndReviewCollection(savedUpcomingTripItem, reviewCollectionCarouselItem, insurtechProductCollectionCarouselItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpcomingSavedTripsAndReviewCollection)) {
            return false;
        }
        UpcomingSavedTripsAndReviewCollection upcomingSavedTripsAndReviewCollection = (UpcomingSavedTripsAndReviewCollection) other;
        return Intrinsics.m123810e(this.savedUpcomingTripItem, upcomingSavedTripsAndReviewCollection.savedUpcomingTripItem) && Intrinsics.m123810e(this.reviewCollectionCarouselItem, upcomingSavedTripsAndReviewCollection.reviewCollectionCarouselItem) && Intrinsics.m123810e(this.insurtechProductCollectionCarouselItem, upcomingSavedTripsAndReviewCollection.insurtechProductCollectionCarouselItem);
    }

    public final InsuranceProductCollectionCarousel getInsurtechProductCollectionCarouselItem() {
        return this.insurtechProductCollectionCarouselItem;
    }

    public final TripsReviewCollectionQuery.TripsReviewCollection getReviewCollectionCarouselItem() {
        return this.reviewCollectionCarouselItem;
    }

    public final SavedUpcomingTripCarouselQuery.TripsCollection getSavedUpcomingTripItem() {
        return this.savedUpcomingTripItem;
    }

    public int hashCode() {
        SavedUpcomingTripCarouselQuery.TripsCollection tripsCollection = this.savedUpcomingTripItem;
        int iHashCode = (tripsCollection == null ? 0 : tripsCollection.hashCode()) * 31;
        TripsReviewCollectionQuery.TripsReviewCollection tripsReviewCollection = this.reviewCollectionCarouselItem;
        int iHashCode2 = (iHashCode + (tripsReviewCollection == null ? 0 : tripsReviewCollection.hashCode())) * 31;
        InsuranceProductCollectionCarousel insuranceProductCollectionCarousel = this.insurtechProductCollectionCarouselItem;
        return iHashCode2 + (insuranceProductCollectionCarousel != null ? insuranceProductCollectionCarousel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpcomingSavedTripsAndReviewCollection(savedUpcomingTripItem=" + this.savedUpcomingTripItem + ", reviewCollectionCarouselItem=" + this.reviewCollectionCarouselItem + ", insurtechProductCollectionCarouselItem=" + this.insurtechProductCollectionCarouselItem + ")";
    }
}
