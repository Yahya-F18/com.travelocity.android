package xy1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p709wm.DestinationTravelGuideRecommendationQuery;

/* compiled from: DestinationTravelGuideRecommendationData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)¨\u0006*"}, m122960d2 = {"Lxy1/f0;", "", "", "heading", "", "Lwm/i$h;", "cards", "Lwm/i$d;", "bottomLink", "Lxy1/d;", "button", "badge", "backgroundImage", "Ldn/k2;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Lwm/i$d;Lxy1/d;Ljava/lang/String;Ljava/lang/String;Ldn/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ljava/util/List;", "e", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwm/i$d;", "()Lwm/i$d;", "d", "Lxy1/d;", "()Lxy1/d;", "g", "Ldn/k2;", "()Ldn/k2;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xy1.f0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DestinationTravelGuideRecommendationData {

    /* renamed from: h */
    public static final int f347601h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DestinationTravelGuideRecommendationQuery.Card> cards;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DestinationTravelGuideRecommendationQuery.BottomLink bottomLink;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DestinationTravelGuideRecommendationButton button;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String badge;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String backgroundImage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics impressionAnalytics;

    public DestinationTravelGuideRecommendationData(@NotNull String heading, @NotNull List<DestinationTravelGuideRecommendationQuery.Card> cards, DestinationTravelGuideRecommendationQuery.BottomLink bottomLink, DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton, String str, String str2, DestinationRecommendationAnalytics destinationRecommendationAnalytics) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.heading = heading;
        this.cards = cards;
        this.bottomLink = bottomLink;
        this.button = destinationTravelGuideRecommendationButton;
        this.badge = str;
        this.backgroundImage = str2;
        this.impressionAnalytics = destinationRecommendationAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* renamed from: b, reason: from getter */
    public final String getBadge() {
        return this.badge;
    }

    /* renamed from: c, reason: from getter */
    public final DestinationTravelGuideRecommendationQuery.BottomLink getBottomLink() {
        return this.bottomLink;
    }

    /* renamed from: d, reason: from getter */
    public final DestinationTravelGuideRecommendationButton getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: e */
    public final List<DestinationTravelGuideRecommendationQuery.Card> m265510e() {
        return this.cards;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTravelGuideRecommendationData)) {
            return false;
        }
        DestinationTravelGuideRecommendationData destinationTravelGuideRecommendationData = (DestinationTravelGuideRecommendationData) other;
        return Intrinsics.m123810e(this.heading, destinationTravelGuideRecommendationData.heading) && Intrinsics.m123810e(this.cards, destinationTravelGuideRecommendationData.cards) && Intrinsics.m123810e(this.bottomLink, destinationTravelGuideRecommendationData.bottomLink) && Intrinsics.m123810e(this.button, destinationTravelGuideRecommendationData.button) && Intrinsics.m123810e(this.badge, destinationTravelGuideRecommendationData.badge) && Intrinsics.m123810e(this.backgroundImage, destinationTravelGuideRecommendationData.backgroundImage) && Intrinsics.m123810e(this.impressionAnalytics, destinationTravelGuideRecommendationData.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: g, reason: from getter */
    public final DestinationRecommendationAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((this.heading.hashCode() * 31) + this.cards.hashCode()) * 31;
        DestinationTravelGuideRecommendationQuery.BottomLink bottomLink = this.bottomLink;
        int iHashCode2 = (iHashCode + (bottomLink == null ? 0 : bottomLink.hashCode())) * 31;
        DestinationTravelGuideRecommendationButton destinationTravelGuideRecommendationButton = this.button;
        int iHashCode3 = (iHashCode2 + (destinationTravelGuideRecommendationButton == null ? 0 : destinationTravelGuideRecommendationButton.hashCode())) * 31;
        String str = this.badge;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundImage;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.impressionAnalytics;
        return iHashCode5 + (destinationRecommendationAnalytics != null ? destinationRecommendationAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DestinationTravelGuideRecommendationData(heading=" + this.heading + ", cards=" + this.cards + ", bottomLink=" + this.bottomLink + ", button=" + this.button + ", badge=" + this.badge + ", backgroundImage=" + this.backgroundImage + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
