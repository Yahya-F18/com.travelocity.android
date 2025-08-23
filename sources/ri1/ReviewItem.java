package ri1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsHeading;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsDataModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, m122960d2 = {"Lri1/e;", "", "", "author", TextNodeElement.JSON_PROPERTY_TEXT, "reviewedOn", "formattedActivityDate", "formattedSubmissionDate", "Lge/g4;", "overallScoreMessage", "userLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lge/g4;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Lge/g4;", "()Lge/g4;", "g", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ReviewItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String author;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String reviewedOn;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String formattedActivityDate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String formattedSubmissionDate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsHeading overallScoreMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String userLocation;

    public ReviewItem(String str, String str2, String str3, String str4, String str5, EgdsHeading egdsHeading, String str6) {
        this.author = str;
        this.text = str2;
        this.reviewedOn = str3;
        this.formattedActivityDate = str4;
        this.formattedSubmissionDate = str5;
        this.overallScoreMessage = egdsHeading;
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
    public final EgdsHeading getOverallScoreMessage() {
        return this.overallScoreMessage;
    }

    /* renamed from: e, reason: from getter */
    public final String getReviewedOn() {
        return this.reviewedOn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewItem)) {
            return false;
        }
        ReviewItem reviewItem = (ReviewItem) other;
        return Intrinsics.m123810e(this.author, reviewItem.author) && Intrinsics.m123810e(this.text, reviewItem.text) && Intrinsics.m123810e(this.reviewedOn, reviewItem.reviewedOn) && Intrinsics.m123810e(this.formattedActivityDate, reviewItem.formattedActivityDate) && Intrinsics.m123810e(this.formattedSubmissionDate, reviewItem.formattedSubmissionDate) && Intrinsics.m123810e(this.overallScoreMessage, reviewItem.overallScoreMessage) && Intrinsics.m123810e(this.userLocation, reviewItem.userLocation);
    }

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
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reviewedOn;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.formattedActivityDate;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.formattedSubmissionDate;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EgdsHeading egdsHeading = this.overallScoreMessage;
        int iHashCode6 = (iHashCode5 + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
        String str6 = this.userLocation;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReviewItem(author=" + this.author + ", text=" + this.text + ", reviewedOn=" + this.reviewedOn + ", formattedActivityDate=" + this.formattedActivityDate + ", formattedSubmissionDate=" + this.formattedSubmissionDate + ", overallScoreMessage=" + this.overallScoreMessage + ", userLocation=" + this.userLocation + ")";
    }
}
