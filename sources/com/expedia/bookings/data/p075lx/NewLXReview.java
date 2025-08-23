package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.data.hotels.ViewHolderData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsResponse.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JW\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/NewLXReview;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "userLocation", "", "activityDate", "ratingMessage", "author", "submissionDate", TextNodeElement.JSON_PROPERTY_TEXT, "reviewedOn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserLocation", "()Ljava/lang/String;", "getActivityDate", "getRatingMessage", "getAuthor", "getSubmissionDate", "getText", "getReviewedOn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class NewLXReview implements ViewHolderData {
    private final String activityDate;
    private final String author;

    @NotNull
    private final String ratingMessage;

    @NotNull
    private final String reviewedOn;
    private final String submissionDate;

    @NotNull
    private final String text;
    private final String userLocation;

    public NewLXReview(String str, String str2, @NotNull String ratingMessage, String str3, String str4, @NotNull String text, @NotNull String reviewedOn) {
        Intrinsics.checkNotNullParameter(ratingMessage, "ratingMessage");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(reviewedOn, "reviewedOn");
        this.userLocation = str;
        this.activityDate = str2;
        this.ratingMessage = ratingMessage;
        this.author = str3;
        this.submissionDate = str4;
        this.text = text;
        this.reviewedOn = reviewedOn;
    }

    public static /* synthetic */ NewLXReview copy$default(NewLXReview newLXReview, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = newLXReview.userLocation;
        }
        if ((i14 & 2) != 0) {
            str2 = newLXReview.activityDate;
        }
        if ((i14 & 4) != 0) {
            str3 = newLXReview.ratingMessage;
        }
        if ((i14 & 8) != 0) {
            str4 = newLXReview.author;
        }
        if ((i14 & 16) != 0) {
            str5 = newLXReview.submissionDate;
        }
        if ((i14 & 32) != 0) {
            str6 = newLXReview.text;
        }
        if ((i14 & 64) != 0) {
            str7 = newLXReview.reviewedOn;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return newLXReview.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserLocation() {
        return this.userLocation;
    }

    /* renamed from: component2, reason: from getter */
    public final String getActivityDate() {
        return this.activityDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRatingMessage() {
        return this.ratingMessage;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSubmissionDate() {
        return this.submissionDate;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getReviewedOn() {
        return this.reviewedOn;
    }

    @NotNull
    public final NewLXReview copy(String userLocation, String activityDate, @NotNull String ratingMessage, String author, String submissionDate, @NotNull String text, @NotNull String reviewedOn) {
        Intrinsics.checkNotNullParameter(ratingMessage, "ratingMessage");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(reviewedOn, "reviewedOn");
        return new NewLXReview(userLocation, activityDate, ratingMessage, author, submissionDate, text, reviewedOn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewLXReview)) {
            return false;
        }
        NewLXReview newLXReview = (NewLXReview) other;
        return Intrinsics.m123810e(this.userLocation, newLXReview.userLocation) && Intrinsics.m123810e(this.activityDate, newLXReview.activityDate) && Intrinsics.m123810e(this.ratingMessage, newLXReview.ratingMessage) && Intrinsics.m123810e(this.author, newLXReview.author) && Intrinsics.m123810e(this.submissionDate, newLXReview.submissionDate) && Intrinsics.m123810e(this.text, newLXReview.text) && Intrinsics.m123810e(this.reviewedOn, newLXReview.reviewedOn);
    }

    public final String getActivityDate() {
        return this.activityDate;
    }

    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final String getRatingMessage() {
        return this.ratingMessage;
    }

    @NotNull
    public final String getReviewedOn() {
        return this.reviewedOn;
    }

    public final String getSubmissionDate() {
        return this.submissionDate;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getUserLocation() {
        return this.userLocation;
    }

    public int hashCode() {
        String str = this.userLocation;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activityDate;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.ratingMessage.hashCode()) * 31;
        String str3 = this.author;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.submissionDate;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.text.hashCode()) * 31) + this.reviewedOn.hashCode();
    }

    @NotNull
    public String toString() {
        return "NewLXReview(userLocation=" + this.userLocation + ", activityDate=" + this.activityDate + ", ratingMessage=" + this.ratingMessage + ", author=" + this.author + ", submissionDate=" + this.submissionDate + ", text=" + this.text + ", reviewedOn=" + this.reviewedOn + ")";
    }
}
