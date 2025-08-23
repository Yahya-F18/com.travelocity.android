package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070\fHÆ\u0003J\t\u0010:\u001a\u00020\u000eHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0019HÆ\u0003J©\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "", "sourceId", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSource;", "lob", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "title", "", "startTime", "Lorg/joda/time/DateTime;", "endTime", "thumbnailURLs", "", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;", "itineraryReceiptURL", "reviewSubmissionURL", "bookAgainURL", "ownerInfo", "Lcom/expedia/bookings/itin/tripstore/data/OwnerInfo;", "tripAssistance", "Lcom/expedia/bookings/itin/tripstore/data/TripAssistance;", "refundTracker", "Lcom/expedia/bookings/itin/tripstore/data/RefundTracker;", "originRegionId", "Lcom/expedia/bookings/itin/tripstore/data/RegionId;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSource;Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;Ljava/lang/String;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/OwnerInfo;Lcom/expedia/bookings/itin/tripstore/data/TripAssistance;Lcom/expedia/bookings/itin/tripstore/data/RefundTracker;Lcom/expedia/bookings/itin/tripstore/data/RegionId;)V", "getSourceId", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderProductSource;", "getLob", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "getTitle", "()Ljava/lang/String;", "getStartTime", "()Lorg/joda/time/DateTime;", "getEndTime", "getThumbnailURLs", "()Ljava/util/List;", "getBookingStatus", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;", "getItineraryReceiptURL", "getReviewSubmissionURL", "getBookAgainURL", "getOwnerInfo", "()Lcom/expedia/bookings/itin/tripstore/data/OwnerInfo;", "getTripAssistance", "()Lcom/expedia/bookings/itin/tripstore/data/TripAssistance;", "getRefundTracker", "()Lcom/expedia/bookings/itin/tripstore/data/RefundTracker;", "getOriginRegionId", "()Lcom/expedia/bookings/itin/tripstore/data/RegionId;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripFolderProduct {
    private final String bookAgainURL;

    @NotNull
    private final TripFolderState bookingStatus;

    @NotNull
    private final DateTime endTime;
    private final String itineraryReceiptURL;

    @NotNull
    private final TripFolderLOB lob;
    private final RegionId originRegionId;
    private final OwnerInfo ownerInfo;
    private final RefundTracker refundTracker;
    private final String reviewSubmissionURL;

    @NotNull
    private final TripFolderProductSource sourceId;

    @NotNull
    private final DateTime startTime;

    @NotNull
    private final List<String> thumbnailURLs;

    @NotNull
    private final String title;
    private final TripAssistance tripAssistance;

    public TripFolderProduct(@NotNull TripFolderProductSource sourceId, @NotNull TripFolderLOB lob, @NotNull String title, @NotNull DateTime startTime, @NotNull DateTime endTime, @NotNull List<String> thumbnailURLs, @NotNull TripFolderState bookingStatus, String str, String str2, String str3, OwnerInfo ownerInfo, TripAssistance tripAssistance, RefundTracker refundTracker, RegionId regionId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(thumbnailURLs, "thumbnailURLs");
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        this.sourceId = sourceId;
        this.lob = lob;
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.thumbnailURLs = thumbnailURLs;
        this.bookingStatus = bookingStatus;
        this.itineraryReceiptURL = str;
        this.reviewSubmissionURL = str2;
        this.bookAgainURL = str3;
        this.ownerInfo = ownerInfo;
        this.tripAssistance = tripAssistance;
        this.refundTracker = refundTracker;
        this.originRegionId = regionId;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripFolderProductSource getSourceId() {
        return this.sourceId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getBookAgainURL() {
        return this.bookAgainURL;
    }

    /* renamed from: component11, reason: from getter */
    public final OwnerInfo getOwnerInfo() {
        return this.ownerInfo;
    }

    /* renamed from: component12, reason: from getter */
    public final TripAssistance getTripAssistance() {
        return this.tripAssistance;
    }

    /* renamed from: component13, reason: from getter */
    public final RefundTracker getRefundTracker() {
        return this.refundTracker;
    }

    /* renamed from: component14, reason: from getter */
    public final RegionId getOriginRegionId() {
        return this.originRegionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TripFolderLOB getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final DateTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DateTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final List<String> component6() {
        return this.thumbnailURLs;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final TripFolderState getBookingStatus() {
        return this.bookingStatus;
    }

    /* renamed from: component8, reason: from getter */
    public final String getItineraryReceiptURL() {
        return this.itineraryReceiptURL;
    }

    /* renamed from: component9, reason: from getter */
    public final String getReviewSubmissionURL() {
        return this.reviewSubmissionURL;
    }

    @NotNull
    public final TripFolderProduct copy(@NotNull TripFolderProductSource sourceId, @NotNull TripFolderLOB lob, @NotNull String title, @NotNull DateTime startTime, @NotNull DateTime endTime, @NotNull List<String> thumbnailURLs, @NotNull TripFolderState bookingStatus, String itineraryReceiptURL, String reviewSubmissionURL, String bookAgainURL, OwnerInfo ownerInfo, TripAssistance tripAssistance, RefundTracker refundTracker, RegionId originRegionId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(thumbnailURLs, "thumbnailURLs");
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        return new TripFolderProduct(sourceId, lob, title, startTime, endTime, thumbnailURLs, bookingStatus, itineraryReceiptURL, reviewSubmissionURL, bookAgainURL, ownerInfo, tripAssistance, refundTracker, originRegionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripFolderProduct)) {
            return false;
        }
        TripFolderProduct tripFolderProduct = (TripFolderProduct) other;
        return Intrinsics.m123810e(this.sourceId, tripFolderProduct.sourceId) && this.lob == tripFolderProduct.lob && Intrinsics.m123810e(this.title, tripFolderProduct.title) && Intrinsics.m123810e(this.startTime, tripFolderProduct.startTime) && Intrinsics.m123810e(this.endTime, tripFolderProduct.endTime) && Intrinsics.m123810e(this.thumbnailURLs, tripFolderProduct.thumbnailURLs) && this.bookingStatus == tripFolderProduct.bookingStatus && Intrinsics.m123810e(this.itineraryReceiptURL, tripFolderProduct.itineraryReceiptURL) && Intrinsics.m123810e(this.reviewSubmissionURL, tripFolderProduct.reviewSubmissionURL) && Intrinsics.m123810e(this.bookAgainURL, tripFolderProduct.bookAgainURL) && Intrinsics.m123810e(this.ownerInfo, tripFolderProduct.ownerInfo) && Intrinsics.m123810e(this.tripAssistance, tripFolderProduct.tripAssistance) && Intrinsics.m123810e(this.refundTracker, tripFolderProduct.refundTracker) && Intrinsics.m123810e(this.originRegionId, tripFolderProduct.originRegionId);
    }

    public final String getBookAgainURL() {
        return this.bookAgainURL;
    }

    @NotNull
    public final TripFolderState getBookingStatus() {
        return this.bookingStatus;
    }

    @NotNull
    public final DateTime getEndTime() {
        return this.endTime;
    }

    public final String getItineraryReceiptURL() {
        return this.itineraryReceiptURL;
    }

    @NotNull
    public final TripFolderLOB getLob() {
        return this.lob;
    }

    public final RegionId getOriginRegionId() {
        return this.originRegionId;
    }

    public final OwnerInfo getOwnerInfo() {
        return this.ownerInfo;
    }

    public final RefundTracker getRefundTracker() {
        return this.refundTracker;
    }

    public final String getReviewSubmissionURL() {
        return this.reviewSubmissionURL;
    }

    @NotNull
    public final TripFolderProductSource getSourceId() {
        return this.sourceId;
    }

    @NotNull
    public final DateTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final List<String> getThumbnailURLs() {
        return this.thumbnailURLs;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final TripAssistance getTripAssistance() {
        return this.tripAssistance;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.sourceId.hashCode() * 31) + this.lob.hashCode()) * 31) + this.title.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.thumbnailURLs.hashCode()) * 31) + this.bookingStatus.hashCode()) * 31;
        String str = this.itineraryReceiptURL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reviewSubmissionURL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookAgainURL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OwnerInfo ownerInfo = this.ownerInfo;
        int iHashCode5 = (iHashCode4 + (ownerInfo == null ? 0 : ownerInfo.hashCode())) * 31;
        TripAssistance tripAssistance = this.tripAssistance;
        int iHashCode6 = (iHashCode5 + (tripAssistance == null ? 0 : tripAssistance.hashCode())) * 31;
        RefundTracker refundTracker = this.refundTracker;
        int iHashCode7 = (iHashCode6 + (refundTracker == null ? 0 : refundTracker.hashCode())) * 31;
        RegionId regionId = this.originRegionId;
        return iHashCode7 + (regionId != null ? regionId.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripFolderProduct(sourceId=" + this.sourceId + ", lob=" + this.lob + ", title=" + this.title + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", thumbnailURLs=" + this.thumbnailURLs + ", bookingStatus=" + this.bookingStatus + ", itineraryReceiptURL=" + this.itineraryReceiptURL + ", reviewSubmissionURL=" + this.reviewSubmissionURL + ", bookAgainURL=" + this.bookAgainURL + ", ownerInfo=" + this.ownerInfo + ", tripAssistance=" + this.tripAssistance + ", refundTracker=" + this.refundTracker + ", originRegionId=" + this.originRegionId + ")";
    }
}
