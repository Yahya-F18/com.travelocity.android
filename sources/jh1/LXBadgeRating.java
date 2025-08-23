package jh1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import li1.ReviewComments;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXCarouselDataModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u001b\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\u0010¨\u0006("}, m122960d2 = {"Ljh1/d;", "", "Lge/r7;", "badge", "Lge/c9;", "superlative", "", "total", "Lli1/n;", "reviewComments", "Ljh1/b;", "reviewLinkData", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Lge/r7;Lge/c9;Ljava/lang/String;Lli1/n;Ljh1/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/r7;", "()Lge/r7;", "b", "Lge/c9;", "d", "()Lge/c9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "Lli1/n;", "()Lli1/n;", "Ljh1/b;", "()Ljh1/b;", PhoneLaunchActivity.TAG, "getAccessibility", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jh1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXBadgeRating {

    /* renamed from: g */
    public static final int f140708g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge badge;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText superlative;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String total;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ReviewComments reviewComments;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final DetailLinkData reviewLinkData;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public LXBadgeRating(EgdsStandardBadge egdsStandardBadge, EgdsStylizedText egdsStylizedText, String str, ReviewComments reviewComments, DetailLinkData detailLinkData, String str2) {
        this.badge = egdsStandardBadge;
        this.superlative = egdsStylizedText;
        this.total = str;
        this.reviewComments = reviewComments;
        this.reviewLinkData = detailLinkData;
        this.accessibility = str2;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStandardBadge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final ReviewComments getReviewComments() {
        return this.reviewComments;
    }

    /* renamed from: c, reason: from getter */
    public final DetailLinkData getReviewLinkData() {
        return this.reviewLinkData;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsStylizedText getSuperlative() {
        return this.superlative;
    }

    /* renamed from: e, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXBadgeRating)) {
            return false;
        }
        LXBadgeRating lXBadgeRating = (LXBadgeRating) other;
        return Intrinsics.m123810e(this.badge, lXBadgeRating.badge) && Intrinsics.m123810e(this.superlative, lXBadgeRating.superlative) && Intrinsics.m123810e(this.total, lXBadgeRating.total) && Intrinsics.m123810e(this.reviewComments, lXBadgeRating.reviewComments) && Intrinsics.m123810e(this.reviewLinkData, lXBadgeRating.reviewLinkData) && Intrinsics.m123810e(this.accessibility, lXBadgeRating.accessibility);
    }

    public int hashCode() {
        EgdsStandardBadge egdsStandardBadge = this.badge;
        int iHashCode = (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode()) * 31;
        EgdsStylizedText egdsStylizedText = this.superlative;
        int iHashCode2 = (iHashCode + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode())) * 31;
        String str = this.total;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ReviewComments reviewComments = this.reviewComments;
        int iHashCode4 = (iHashCode3 + (reviewComments == null ? 0 : reviewComments.hashCode())) * 31;
        DetailLinkData detailLinkData = this.reviewLinkData;
        int iHashCode5 = (iHashCode4 + (detailLinkData == null ? 0 : detailLinkData.hashCode())) * 31;
        String str2 = this.accessibility;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXBadgeRating(badge=" + this.badge + ", superlative=" + this.superlative + ", total=" + this.total + ", reviewComments=" + this.reviewComments + ", reviewLinkData=" + this.reviewLinkData + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ LXBadgeRating(EgdsStandardBadge egdsStandardBadge, EgdsStylizedText egdsStylizedText, String str, ReviewComments reviewComments, DetailLinkData detailLinkData, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(egdsStandardBadge, egdsStylizedText, str, (i14 & 8) != 0 ? null : reviewComments, (i14 & 16) != 0 ? null : detailLinkData, str2);
    }
}
