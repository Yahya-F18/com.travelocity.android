package com.expedia.bookings.data.hotels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewSummary.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010%\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010(\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R\u001a\u0010+\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/ReviewSummary;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "hotelId", "getHotelId", "setHotelId", "cleanlinessMessage", "getCleanlinessMessage", "setCleanlinessMessage", "totalReviewCnt", "", "getTotalReviewCnt", "()I", "setTotalReviewCnt", "(I)V", "reviewDisclaimer", "getReviewDisclaimer", "setReviewDisclaimer", "reviewDisclaimerUrl", "getReviewDisclaimerUrl", "setReviewDisclaimerUrl", "avgOverallRating", "", "getAvgOverallRating", "()F", "setAvgOverallRating", "(F)V", "cleanliness", "getCleanliness", "setCleanliness", "serviceAndStaff", "getServiceAndStaff", "setServiceAndStaff", "hotelCondition", "getHotelCondition", "setHotelCondition", "roomComfort", "getRoomComfort", "setRoomComfort", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ReviewSummary {
    private float avgOverallRating;
    private float cleanliness;
    private float hotelCondition;
    private String reviewDisclaimer;
    private String reviewDisclaimerUrl;
    private float roomComfort;
    private float serviceAndStaff;
    private int totalReviewCnt;

    @NotNull
    private String id = "";

    @NotNull
    private String hotelId = "";

    @NotNull
    private String cleanlinessMessage = "";

    public final float getAvgOverallRating() {
        return this.avgOverallRating;
    }

    public final float getCleanliness() {
        return this.cleanliness;
    }

    @NotNull
    public final String getCleanlinessMessage() {
        return this.cleanlinessMessage;
    }

    public final float getHotelCondition() {
        return this.hotelCondition;
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getReviewDisclaimer() {
        return this.reviewDisclaimer;
    }

    public final String getReviewDisclaimerUrl() {
        return this.reviewDisclaimerUrl;
    }

    public final float getRoomComfort() {
        return this.roomComfort;
    }

    public final float getServiceAndStaff() {
        return this.serviceAndStaff;
    }

    public final int getTotalReviewCnt() {
        return this.totalReviewCnt;
    }

    public final void setAvgOverallRating(float f14) {
        this.avgOverallRating = f14;
    }

    public final void setCleanliness(float f14) {
        this.cleanliness = f14;
    }

    public final void setCleanlinessMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cleanlinessMessage = str;
    }

    public final void setHotelCondition(float f14) {
        this.hotelCondition = f14;
    }

    public final void setHotelId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hotelId = str;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setReviewDisclaimer(String str) {
        this.reviewDisclaimer = str;
    }

    public final void setReviewDisclaimerUrl(String str) {
        this.reviewDisclaimerUrl = str;
    }

    public final void setRoomComfort(float f14) {
        this.roomComfort = f14;
    }

    public final void setServiceAndStaff(float f14) {
        this.serviceAndStaff = f14;
    }

    public final void setTotalReviewCnt(int i14) {
        this.totalReviewCnt = i14;
    }
}
