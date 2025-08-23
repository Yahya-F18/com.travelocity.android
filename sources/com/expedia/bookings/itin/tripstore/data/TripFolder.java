package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0012\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0012¢\u0006\u0004\b \u0010!J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010?\u001a\u00020@H\u0016J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\bHÆ\u0003J\t\u0010E\u001a\u00020\nHÆ\u0003J\t\u0010F\u001a\u00020\nHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010H\u001a\u00020\u000eHÆ\u0003J\t\u0010I\u001a\u00020\u0010HÆ\u0003J\u0011\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u0011\u0010O\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0012HÆ\u0003J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0012HÆ\u0003J×\u0001\u0010Q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00122\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00122\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0012HÆ\u0001J\t\u0010R\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u001c\u0010\f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010*\"\u0004\b-\u0010.R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012¢\u0006\b\n\u0000\u001a\u0004\b7\u00104R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u00104R\u0019\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b;\u00104¨\u0006S"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "", "tripFolderType", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderType;", "tripFolderId", "", "title", "tripFolderLevelOfDetail", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLevelOfDetail;", "startTime", "Lorg/joda/time/DateTime;", "endTime", "lastUpdatedTime", "localizedDateRange", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLocalizedDateRange;", "bookingStatus", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;", "heroImages", "", "Lcom/expedia/bookings/itin/tripstore/data/HeroImage;", "lobs", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "products", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderProduct;", "tripDetails", "Lcom/expedia/bookings/itin/tripstore/data/ItinDetailsResponse;", "destination", "Lcom/expedia/bookings/itin/tripstore/data/Destination;", "attachCards", "Lcom/expedia/bookings/itin/tripstore/data/AttachCard;", "abtestExposures", "Lcom/expedia/bookings/itin/tripstore/data/AbTestExposure;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderType;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/TripFolderLevelOfDetail;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Lcom/expedia/bookings/itin/tripstore/data/TripFolderLocalizedDateRange;Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/Destination;Ljava/util/List;Ljava/util/List;)V", "getTripFolderType", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderType;", "getTripFolderId", "()Ljava/lang/String;", "getTitle", "getTripFolderLevelOfDetail", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderLevelOfDetail;", "getStartTime", "()Lorg/joda/time/DateTime;", "getEndTime", "getLastUpdatedTime", "setLastUpdatedTime", "(Lorg/joda/time/DateTime;)V", "getLocalizedDateRange", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderLocalizedDateRange;", "getBookingStatus", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderState;", "getHeroImages", "()Ljava/util/List;", "getLobs", "getProducts", "getTripDetails", "getDestination", "()Lcom/expedia/bookings/itin/tripstore/data/Destination;", "getAttachCards", "getAbtestExposures", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripFolder {
    private final List<AbTestExposure> abtestExposures;
    private final List<AttachCard> attachCards;

    @NotNull
    private final TripFolderState bookingStatus;
    private final Destination destination;

    @NotNull
    private final DateTime endTime;
    private final List<HeroImage> heroImages;
    private DateTime lastUpdatedTime;

    @NotNull
    private final List<TripFolderLOB> lobs;

    @NotNull
    private final TripFolderLocalizedDateRange localizedDateRange;

    @NotNull
    private final List<TripFolderProduct> products;

    @NotNull
    private final DateTime startTime;

    @NotNull
    private final String title;

    @NotNull
    private final List<ItinDetailsResponse> tripDetails;

    @NotNull
    private final String tripFolderId;

    @NotNull
    private final TripFolderLevelOfDetail tripFolderLevelOfDetail;

    @NotNull
    private final TripFolderType tripFolderType;

    /* JADX WARN: Multi-variable type inference failed */
    public TripFolder(@NotNull TripFolderType tripFolderType, @NotNull String tripFolderId, @NotNull String title, @NotNull TripFolderLevelOfDetail tripFolderLevelOfDetail, @NotNull DateTime startTime, @NotNull DateTime endTime, DateTime dateTime, @NotNull TripFolderLocalizedDateRange localizedDateRange, @NotNull TripFolderState bookingStatus, List<HeroImage> list, @NotNull List<? extends TripFolderLOB> lobs, @NotNull List<TripFolderProduct> products, @NotNull List<ItinDetailsResponse> tripDetails, Destination destination, List<AttachCard> list2, List<AbTestExposure> list3) {
        Intrinsics.checkNotNullParameter(tripFolderType, "tripFolderType");
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tripFolderLevelOfDetail, "tripFolderLevelOfDetail");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(localizedDateRange, "localizedDateRange");
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        Intrinsics.checkNotNullParameter(lobs, "lobs");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(tripDetails, "tripDetails");
        this.tripFolderType = tripFolderType;
        this.tripFolderId = tripFolderId;
        this.title = title;
        this.tripFolderLevelOfDetail = tripFolderLevelOfDetail;
        this.startTime = startTime;
        this.endTime = endTime;
        this.lastUpdatedTime = dateTime;
        this.localizedDateRange = localizedDateRange;
        this.bookingStatus = bookingStatus;
        this.heroImages = list;
        this.lobs = lobs;
        this.products = products;
        this.tripDetails = tripDetails;
        this.destination = destination;
        this.attachCards = list2;
        this.abtestExposures = list3;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripFolderType getTripFolderType() {
        return this.tripFolderType;
    }

    public final List<HeroImage> component10() {
        return this.heroImages;
    }

    @NotNull
    public final List<TripFolderLOB> component11() {
        return this.lobs;
    }

    @NotNull
    public final List<TripFolderProduct> component12() {
        return this.products;
    }

    @NotNull
    public final List<ItinDetailsResponse> component13() {
        return this.tripDetails;
    }

    /* renamed from: component14, reason: from getter */
    public final Destination getDestination() {
        return this.destination;
    }

    public final List<AttachCard> component15() {
        return this.attachCards;
    }

    public final List<AbTestExposure> component16() {
        return this.abtestExposures;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTripFolderId() {
        return this.tripFolderId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final TripFolderLevelOfDetail getTripFolderLevelOfDetail() {
        return this.tripFolderLevelOfDetail;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DateTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final DateTime getEndTime() {
        return this.endTime;
    }

    /* renamed from: component7, reason: from getter */
    public final DateTime getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final TripFolderLocalizedDateRange getLocalizedDateRange() {
        return this.localizedDateRange;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final TripFolderState getBookingStatus() {
        return this.bookingStatus;
    }

    @NotNull
    public final TripFolder copy(@NotNull TripFolderType tripFolderType, @NotNull String tripFolderId, @NotNull String title, @NotNull TripFolderLevelOfDetail tripFolderLevelOfDetail, @NotNull DateTime startTime, @NotNull DateTime endTime, DateTime lastUpdatedTime, @NotNull TripFolderLocalizedDateRange localizedDateRange, @NotNull TripFolderState bookingStatus, List<HeroImage> heroImages, @NotNull List<? extends TripFolderLOB> lobs, @NotNull List<TripFolderProduct> products, @NotNull List<ItinDetailsResponse> tripDetails, Destination destination, List<AttachCard> attachCards, List<AbTestExposure> abtestExposures) {
        Intrinsics.checkNotNullParameter(tripFolderType, "tripFolderType");
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tripFolderLevelOfDetail, "tripFolderLevelOfDetail");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(localizedDateRange, "localizedDateRange");
        Intrinsics.checkNotNullParameter(bookingStatus, "bookingStatus");
        Intrinsics.checkNotNullParameter(lobs, "lobs");
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(tripDetails, "tripDetails");
        return new TripFolder(tripFolderType, tripFolderId, title, tripFolderLevelOfDetail, startTime, endTime, lastUpdatedTime, localizedDateRange, bookingStatus, heroImages, lobs, products, tripDetails, destination, attachCards, abtestExposures);
    }

    public boolean equals(Object other) {
        if (!(other instanceof TripFolder)) {
            return false;
        }
        TripFolder tripFolder = (TripFolder) other;
        return Intrinsics.m123810e(this.tripFolderId, tripFolder.tripFolderId) && Intrinsics.m123810e(this.title, tripFolder.title) && this.tripFolderLevelOfDetail == tripFolder.tripFolderLevelOfDetail && Intrinsics.m123810e(this.startTime, tripFolder.startTime) && Intrinsics.m123810e(this.endTime, tripFolder.endTime) && this.bookingStatus == tripFolder.bookingStatus && Intrinsics.m123810e(this.heroImages, tripFolder.heroImages) && Intrinsics.m123810e(this.lobs, tripFolder.lobs);
    }

    public final List<AbTestExposure> getAbtestExposures() {
        return this.abtestExposures;
    }

    public final List<AttachCard> getAttachCards() {
        return this.attachCards;
    }

    @NotNull
    public final TripFolderState getBookingStatus() {
        return this.bookingStatus;
    }

    public final Destination getDestination() {
        return this.destination;
    }

    @NotNull
    public final DateTime getEndTime() {
        return this.endTime;
    }

    public final List<HeroImage> getHeroImages() {
        return this.heroImages;
    }

    public final DateTime getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    @NotNull
    public final List<TripFolderLOB> getLobs() {
        return this.lobs;
    }

    @NotNull
    public final TripFolderLocalizedDateRange getLocalizedDateRange() {
        return this.localizedDateRange;
    }

    @NotNull
    public final List<TripFolderProduct> getProducts() {
        return this.products;
    }

    @NotNull
    public final DateTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<ItinDetailsResponse> getTripDetails() {
        return this.tripDetails;
    }

    @NotNull
    public final String getTripFolderId() {
        return this.tripFolderId;
    }

    @NotNull
    public final TripFolderLevelOfDetail getTripFolderLevelOfDetail() {
        return this.tripFolderLevelOfDetail;
    }

    @NotNull
    public final TripFolderType getTripFolderType() {
        return this.tripFolderType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.tripFolderId.hashCode() * 31) + this.title.hashCode()) * 31) + this.tripFolderLevelOfDetail.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.bookingStatus.hashCode()) * 31;
        List<HeroImage> list = this.heroImages;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.lobs.hashCode();
    }

    public final void setLastUpdatedTime(DateTime dateTime) {
        this.lastUpdatedTime = dateTime;
    }

    @NotNull
    public String toString() {
        return "TripFolder(tripFolderType=" + this.tripFolderType + ", tripFolderId=" + this.tripFolderId + ", title=" + this.title + ", tripFolderLevelOfDetail=" + this.tripFolderLevelOfDetail + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", lastUpdatedTime=" + this.lastUpdatedTime + ", localizedDateRange=" + this.localizedDateRange + ", bookingStatus=" + this.bookingStatus + ", heroImages=" + this.heroImages + ", lobs=" + this.lobs + ", products=" + this.products + ", tripDetails=" + this.tripDetails + ", destination=" + this.destination + ", attachCards=" + this.attachCards + ", abtestExposures=" + this.abtestExposures + ")";
    }
}
