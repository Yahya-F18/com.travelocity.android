package fj1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityTile;
import s30.TripsSaveItem;

/* compiled from: ActivitySearchResult.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b\u001f\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b-\u00108¨\u00069"}, m122960d2 = {"Lfj1/b;", "", "", "activityId", "Lge/g4;", "activityHeading", "Lke/c2;", "activityGallery", "Lwk/p8$d;", "cardBadges", "Lfj1/h;", "activityDuration", "Lfj1/m;", "reviewSummary", "Lfj1/l;", "leadTicketPrice", "Ls30/zj;", "tripsSaveItem", "Lwk/p8$h;", "features", "<init>", "(Ljava/lang/String;Lge/g4;Lke/c2;Lwk/p8$d;Lfj1/h;Lfj1/m;Lfj1/l;Ls30/zj;Lwk/p8$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lge/g4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/g4;", "Lke/c2;", "()Lke/c2;", "Lwk/p8$d;", "e", "()Lwk/p8$d;", "Lfj1/h;", "()Lfj1/h;", PhoneLaunchActivity.TAG, "Lfj1/m;", "h", "()Lfj1/m;", "g", "Lfj1/l;", "()Lfj1/l;", "Ls30/zj;", "i", "()Ls30/zj;", "Lwk/p8$h;", "()Lwk/p8$h;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ActivityCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsHeading activityHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Image activityGallery;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityTile.CardBadges cardBadges;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Duration activityDuration;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ReviewSummary reviewSummary;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final LeadTicketPrice leadTicketPrice;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsSaveItem tripsSaveItem;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityTile.Features features;

    public ActivityCard(@NotNull String activityId, EgdsHeading egdsHeading, Image image, ActivityTile.CardBadges cardBadges, Duration duration, ReviewSummary reviewSummary, @NotNull LeadTicketPrice leadTicketPrice, TripsSaveItem tripsSaveItem, @NotNull ActivityTile.Features features) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(leadTicketPrice, "leadTicketPrice");
        Intrinsics.checkNotNullParameter(features, "features");
        this.activityId = activityId;
        this.activityHeading = egdsHeading;
        this.activityGallery = image;
        this.cardBadges = cardBadges;
        this.activityDuration = duration;
        this.reviewSummary = reviewSummary;
        this.leadTicketPrice = leadTicketPrice;
        this.tripsSaveItem = tripsSaveItem;
        this.features = features;
    }

    /* renamed from: a, reason: from getter */
    public final Duration getActivityDuration() {
        return this.activityDuration;
    }

    /* renamed from: b, reason: from getter */
    public final Image getActivityGallery() {
        return this.activityGallery;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsHeading getActivityHeading() {
        return this.activityHeading;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    /* renamed from: e, reason: from getter */
    public final ActivityTile.CardBadges getCardBadges() {
        return this.cardBadges;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityCard)) {
            return false;
        }
        ActivityCard activityCard = (ActivityCard) other;
        return Intrinsics.m123810e(this.activityId, activityCard.activityId) && Intrinsics.m123810e(this.activityHeading, activityCard.activityHeading) && Intrinsics.m123810e(this.activityGallery, activityCard.activityGallery) && Intrinsics.m123810e(this.cardBadges, activityCard.cardBadges) && Intrinsics.m123810e(this.activityDuration, activityCard.activityDuration) && Intrinsics.m123810e(this.reviewSummary, activityCard.reviewSummary) && Intrinsics.m123810e(this.leadTicketPrice, activityCard.leadTicketPrice) && Intrinsics.m123810e(this.tripsSaveItem, activityCard.tripsSaveItem) && Intrinsics.m123810e(this.features, activityCard.features);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ActivityTile.Features getFeatures() {
        return this.features;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final LeadTicketPrice getLeadTicketPrice() {
        return this.leadTicketPrice;
    }

    /* renamed from: h, reason: from getter */
    public final ReviewSummary getReviewSummary() {
        return this.reviewSummary;
    }

    public int hashCode() {
        int iHashCode = this.activityId.hashCode() * 31;
        EgdsHeading egdsHeading = this.activityHeading;
        int iHashCode2 = (iHashCode + (egdsHeading == null ? 0 : egdsHeading.hashCode())) * 31;
        Image image = this.activityGallery;
        int iHashCode3 = (iHashCode2 + (image == null ? 0 : image.hashCode())) * 31;
        ActivityTile.CardBadges cardBadges = this.cardBadges;
        int iHashCode4 = (iHashCode3 + (cardBadges == null ? 0 : cardBadges.hashCode())) * 31;
        Duration duration = this.activityDuration;
        int iHashCode5 = (iHashCode4 + (duration == null ? 0 : duration.hashCode())) * 31;
        ReviewSummary reviewSummary = this.reviewSummary;
        int iHashCode6 = (((iHashCode5 + (reviewSummary == null ? 0 : reviewSummary.hashCode())) * 31) + this.leadTicketPrice.hashCode()) * 31;
        TripsSaveItem tripsSaveItem = this.tripsSaveItem;
        return ((iHashCode6 + (tripsSaveItem != null ? tripsSaveItem.hashCode() : 0)) * 31) + this.features.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final TripsSaveItem getTripsSaveItem() {
        return this.tripsSaveItem;
    }

    @NotNull
    public String toString() {
        return "ActivityCard(activityId=" + this.activityId + ", activityHeading=" + this.activityHeading + ", activityGallery=" + this.activityGallery + ", cardBadges=" + this.cardBadges + ", activityDuration=" + this.activityDuration + ", reviewSummary=" + this.reviewSummary + ", leadTicketPrice=" + this.leadTicketPrice + ", tripsSaveItem=" + this.tripsSaveItem + ", features=" + this.features + ")";
    }
}
