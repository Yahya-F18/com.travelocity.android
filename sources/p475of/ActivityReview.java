package p475of;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityReview.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\rR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u0012\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b\u001b\u0010\r¨\u0006#"}, m122960d2 = {"Lof/p0;", "Lma/m0;", "", "author", TextNodeElement.JSON_PROPERTY_TEXT, "reviewedOn", "formattedActivityDate", "formattedSubmissionDate", "overallRatingMessage", "userLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "getOverallRatingMessage$annotations", "()V", "j", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of.p0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityReview implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String author;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String reviewedOn;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String formattedActivityDate;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String formattedSubmissionDate;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String overallRatingMessage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String userLocation;

    public ActivityReview(String str, @NotNull String text, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.author = str;
        this.text = text;
        this.reviewedOn = str2;
        this.formattedActivityDate = str3;
        this.formattedSubmissionDate = str4;
        this.overallRatingMessage = str5;
        this.userLocation = str6;
    }

    /* renamed from: a, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: b, reason: from getter */
    public final String getFormattedActivityDate() {
        return this.formattedActivityDate;
    }

    /* renamed from: c, reason: from getter */
    public final String getFormattedSubmissionDate() {
        return this.formattedSubmissionDate;
    }

    /* renamed from: d, reason: from getter */
    public final String getOverallRatingMessage() {
        return this.overallRatingMessage;
    }

    /* renamed from: e, reason: from getter */
    public final String getReviewedOn() {
        return this.reviewedOn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityReview)) {
            return false;
        }
        ActivityReview activityReview = (ActivityReview) other;
        return Intrinsics.m123810e(this.author, activityReview.author) && Intrinsics.m123810e(this.text, activityReview.text) && Intrinsics.m123810e(this.reviewedOn, activityReview.reviewedOn) && Intrinsics.m123810e(this.formattedActivityDate, activityReview.formattedActivityDate) && Intrinsics.m123810e(this.formattedSubmissionDate, activityReview.formattedSubmissionDate) && Intrinsics.m123810e(this.overallRatingMessage, activityReview.overallRatingMessage) && Intrinsics.m123810e(this.userLocation, activityReview.userLocation);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: g, reason: from getter */
    public final String getUserLocation() {
        return this.userLocation;
    }

    public int hashCode() {
        String str = this.author;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31;
        String str2 = this.reviewedOn;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.formattedActivityDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.formattedSubmissionDate;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.overallRatingMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.userLocation;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivityReview(author=" + this.author + ", text=" + this.text + ", reviewedOn=" + this.reviewedOn + ", formattedActivityDate=" + this.formattedActivityDate + ", formattedSubmissionDate=" + this.formattedSubmissionDate + ", overallRatingMessage=" + this.overallRatingMessage + ", userLocation=" + this.userLocation + ")";
    }
}
