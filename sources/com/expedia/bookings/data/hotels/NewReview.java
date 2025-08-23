package com.expedia.bookings.data.hotels;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jw\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\"¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/NewReview;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "hotelId", "", "reviewId", "rating", "Lcom/expedia/bookings/data/hotels/ReviewerRating;", "author", "submissionDate", TextNodeElement.JSON_PROPERTY_TEXT, "stayDuration", "translationInfo", "Lcom/expedia/bookings/data/hotels/TranslationInfo;", "isTranslated", "", "translatedText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/ReviewerRating;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/hotels/TranslationInfo;ZLjava/lang/String;)V", "getHotelId", "()Ljava/lang/String;", "getReviewId", "getRating", "()Lcom/expedia/bookings/data/hotels/ReviewerRating;", "getAuthor", "getSubmissionDate", "getText", "getStayDuration", "getTranslationInfo", "()Lcom/expedia/bookings/data/hotels/TranslationInfo;", "()Z", "setTranslated", "(Z)V", "getTranslatedText", "setTranslatedText", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class NewReview implements ViewHolderData {
    private final String author;

    @NotNull
    private final String hotelId;
    private boolean isTranslated;

    @NotNull
    private final ReviewerRating rating;

    @NotNull
    private final String reviewId;
    private final String stayDuration;
    private final String submissionDate;

    @NotNull
    private final String text;
    private String translatedText;
    private final TranslationInfo translationInfo;

    public NewReview(@NotNull String hotelId, @NotNull String reviewId, @NotNull ReviewerRating rating, String str, String str2, @NotNull String text, String str3, TranslationInfo translationInfo, boolean z14, String str4) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(text, "text");
        this.hotelId = hotelId;
        this.reviewId = reviewId;
        this.rating = rating;
        this.author = str;
        this.submissionDate = str2;
        this.text = text;
        this.stayDuration = str3;
        this.translationInfo = translationInfo;
        this.isTranslated = z14;
        this.translatedText = str4;
    }

    public static /* synthetic */ NewReview copy$default(NewReview newReview, String str, String str2, ReviewerRating reviewerRating, String str3, String str4, String str5, String str6, TranslationInfo translationInfo, boolean z14, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = newReview.hotelId;
        }
        if ((i14 & 2) != 0) {
            str2 = newReview.reviewId;
        }
        if ((i14 & 4) != 0) {
            reviewerRating = newReview.rating;
        }
        if ((i14 & 8) != 0) {
            str3 = newReview.author;
        }
        if ((i14 & 16) != 0) {
            str4 = newReview.submissionDate;
        }
        if ((i14 & 32) != 0) {
            str5 = newReview.text;
        }
        if ((i14 & 64) != 0) {
            str6 = newReview.stayDuration;
        }
        if ((i14 & 128) != 0) {
            translationInfo = newReview.translationInfo;
        }
        if ((i14 & 256) != 0) {
            z14 = newReview.isTranslated;
        }
        if ((i14 & 512) != 0) {
            str7 = newReview.translatedText;
        }
        boolean z15 = z14;
        String str8 = str7;
        String str9 = str6;
        TranslationInfo translationInfo2 = translationInfo;
        String str10 = str4;
        String str11 = str5;
        return newReview.copy(str, str2, reviewerRating, str3, str10, str11, str9, translationInfo2, z15, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHotelId() {
        return this.hotelId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getTranslatedText() {
        return this.translatedText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReviewId() {
        return this.reviewId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ReviewerRating getRating() {
        return this.rating;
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

    /* renamed from: component7, reason: from getter */
    public final String getStayDuration() {
        return this.stayDuration;
    }

    /* renamed from: component8, reason: from getter */
    public final TranslationInfo getTranslationInfo() {
        return this.translationInfo;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsTranslated() {
        return this.isTranslated;
    }

    @NotNull
    public final NewReview copy(@NotNull String hotelId, @NotNull String reviewId, @NotNull ReviewerRating rating, String author, String submissionDate, @NotNull String text, String stayDuration, TranslationInfo translationInfo, boolean isTranslated, String translatedText) {
        Intrinsics.checkNotNullParameter(hotelId, "hotelId");
        Intrinsics.checkNotNullParameter(reviewId, "reviewId");
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(text, "text");
        return new NewReview(hotelId, reviewId, rating, author, submissionDate, text, stayDuration, translationInfo, isTranslated, translatedText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewReview)) {
            return false;
        }
        NewReview newReview = (NewReview) other;
        return Intrinsics.m123810e(this.hotelId, newReview.hotelId) && Intrinsics.m123810e(this.reviewId, newReview.reviewId) && Intrinsics.m123810e(this.rating, newReview.rating) && Intrinsics.m123810e(this.author, newReview.author) && Intrinsics.m123810e(this.submissionDate, newReview.submissionDate) && Intrinsics.m123810e(this.text, newReview.text) && Intrinsics.m123810e(this.stayDuration, newReview.stayDuration) && Intrinsics.m123810e(this.translationInfo, newReview.translationInfo) && this.isTranslated == newReview.isTranslated && Intrinsics.m123810e(this.translatedText, newReview.translatedText);
    }

    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final ReviewerRating getRating() {
        return this.rating;
    }

    @NotNull
    public final String getReviewId() {
        return this.reviewId;
    }

    public final String getStayDuration() {
        return this.stayDuration;
    }

    public final String getSubmissionDate() {
        return this.submissionDate;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final String getTranslatedText() {
        return this.translatedText;
    }

    public final TranslationInfo getTranslationInfo() {
        return this.translationInfo;
    }

    public int hashCode() {
        int iHashCode = ((((this.hotelId.hashCode() * 31) + this.reviewId.hashCode()) * 31) + this.rating.hashCode()) * 31;
        String str = this.author;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.submissionDate;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.text.hashCode()) * 31;
        String str3 = this.stayDuration;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TranslationInfo translationInfo = this.translationInfo;
        int iHashCode5 = (((iHashCode4 + (translationInfo == null ? 0 : translationInfo.hashCode())) * 31) + Boolean.hashCode(this.isTranslated)) * 31;
        String str4 = this.translatedText;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean isTranslated() {
        return this.isTranslated;
    }

    public final void setTranslated(boolean z14) {
        this.isTranslated = z14;
    }

    public final void setTranslatedText(String str) {
        this.translatedText = str;
    }

    @NotNull
    public String toString() {
        return "NewReview(hotelId=" + this.hotelId + ", reviewId=" + this.reviewId + ", rating=" + this.rating + ", author=" + this.author + ", submissionDate=" + this.submissionDate + ", text=" + this.text + ", stayDuration=" + this.stayDuration + ", translationInfo=" + this.translationInfo + ", isTranslated=" + this.isTranslated + ", translatedText=" + this.translatedText + ")";
    }

    public /* synthetic */ NewReview(String str, String str2, ReviewerRating reviewerRating, String str3, String str4, String str5, String str6, TranslationInfo translationInfo, boolean z14, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, reviewerRating, str3, str4, str5, str6, translationInfo, (i14 & 256) != 0 ? false : z14, (i14 & 512) != 0 ? null : str7);
    }
}
