package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsComposableElementOrContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b5\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b4\u0010:R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b;\u0010DR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b=\u0010I\u001a\u0004\bB\u0010JR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bK\u0010MR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bG\u0010N\u001a\u0004\bO\u0010PR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\b8\u0010SR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b0\u0010T\u001a\u0004\bE\u0010UR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bQ\u0010XR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b.\u0010_¨\u0006`"}, m122960d2 = {"Ls30/i5;", "Lma/m0;", "", "__typename", "Ls30/x1;", "tripItemContextualCardsPrimer", "Ls30/u;", "eventRecommendationPrimer", "Ls30/k5;", "tripsContainerDivider", "Ls30/ul;", "tripsSectionContainer", "Ls30/cb;", "tripsFormContainer", "Ls30/fa;", "tripsFlexContainer", "Ls30/rm;", "tripsSlimCardContainer", "Ls30/pc;", "tripsImageSlimCard", "Ls30/qm;", "tripsSlimCard", "Ls30/g0;", "lodgingUpgradesPrimer", "Ls30/b9;", "tripsEducationCardPrimer", "Ls30/dj;", "tripsReviewsCarouselPrimer", "Ls30/jq;", "tripsWishlistPrimer", "Ls30/a;", "babyQuipRecommendationPrimer", "Ls30/v1;", "tripCustomerSupportPrimer", "<init>", "(Ljava/lang/String;Ls30/x1;Ls30/u;Ls30/k5;Ls30/ul;Ls30/cb;Ls30/fa;Ls30/rm;Ls30/pc;Ls30/qm;Ls30/g0;Ls30/b9;Ls30/dj;Ls30/jq;Ls30/a;Ls30/v1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "p", "e", "Ls30/x1;", "()Ls30/x1;", PhoneLaunchActivity.TAG, "Ls30/u;", "b", "()Ls30/u;", "g", "Ls30/k5;", "()Ls30/k5;", "h", "Ls30/ul;", "l", "()Ls30/ul;", "i", "Ls30/cb;", "()Ls30/cb;", "j", "Ls30/fa;", "()Ls30/fa;", "k", "Ls30/rm;", "n", "()Ls30/rm;", "Ls30/pc;", "()Ls30/pc;", "m", "Ls30/qm;", "()Ls30/qm;", "Ls30/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/g0;", "o", "Ls30/b9;", "()Ls30/b9;", "Ls30/dj;", "()Ls30/dj;", "q", "Ls30/jq;", "()Ls30/jq;", "r", "Ls30/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/a;", "s", "Ls30/v1;", "()Ls30/v1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.i5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsComposableElementOrContainer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripItemContextualCardsPrimer tripItemContextualCardsPrimer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EventRecommendationPrimer eventRecommendationPrimer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsContainerDivider tripsContainerDivider;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsSectionContainer tripsSectionContainer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripsFormContainer tripsFormContainer;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsFlexContainer tripsFlexContainer;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsSlimCardContainer tripsSlimCardContainer;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TripsImageSlimCard tripsImageSlimCard;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripsSlimCard tripsSlimCard;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final LodgingUpgradesPrimer lodgingUpgradesPrimer;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TripsEducationCardPrimer tripsEducationCardPrimer;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final TripsWishlistPrimer tripsWishlistPrimer;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final BabyQuipRecommendationPrimer babyQuipRecommendationPrimer;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final TripCustomerSupportPrimer tripCustomerSupportPrimer;

    public TripsComposableElementOrContainer(@NotNull String __typename, TripItemContextualCardsPrimer tripItemContextualCardsPrimer, EventRecommendationPrimer eventRecommendationPrimer, TripsContainerDivider tripsContainerDivider, TripsSectionContainer tripsSectionContainer, TripsFormContainer tripsFormContainer, TripsFlexContainer tripsFlexContainer, TripsSlimCardContainer tripsSlimCardContainer, TripsImageSlimCard tripsImageSlimCard, TripsSlimCard tripsSlimCard, LodgingUpgradesPrimer lodgingUpgradesPrimer, TripsEducationCardPrimer tripsEducationCardPrimer, TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer, TripsWishlistPrimer tripsWishlistPrimer, BabyQuipRecommendationPrimer babyQuipRecommendationPrimer, TripCustomerSupportPrimer tripCustomerSupportPrimer) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripItemContextualCardsPrimer = tripItemContextualCardsPrimer;
        this.eventRecommendationPrimer = eventRecommendationPrimer;
        this.tripsContainerDivider = tripsContainerDivider;
        this.tripsSectionContainer = tripsSectionContainer;
        this.tripsFormContainer = tripsFormContainer;
        this.tripsFlexContainer = tripsFlexContainer;
        this.tripsSlimCardContainer = tripsSlimCardContainer;
        this.tripsImageSlimCard = tripsImageSlimCard;
        this.tripsSlimCard = tripsSlimCard;
        this.lodgingUpgradesPrimer = lodgingUpgradesPrimer;
        this.tripsEducationCardPrimer = tripsEducationCardPrimer;
        this.tripsReviewsCarouselPrimer = tripsReviewsCarouselPrimer;
        this.tripsWishlistPrimer = tripsWishlistPrimer;
        this.babyQuipRecommendationPrimer = babyQuipRecommendationPrimer;
        this.tripCustomerSupportPrimer = tripCustomerSupportPrimer;
    }

    /* renamed from: a, reason: from getter */
    public final BabyQuipRecommendationPrimer getBabyQuipRecommendationPrimer() {
        return this.babyQuipRecommendationPrimer;
    }

    /* renamed from: b, reason: from getter */
    public final EventRecommendationPrimer getEventRecommendationPrimer() {
        return this.eventRecommendationPrimer;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingUpgradesPrimer getLodgingUpgradesPrimer() {
        return this.lodgingUpgradesPrimer;
    }

    /* renamed from: d, reason: from getter */
    public final TripCustomerSupportPrimer getTripCustomerSupportPrimer() {
        return this.tripCustomerSupportPrimer;
    }

    /* renamed from: e, reason: from getter */
    public final TripItemContextualCardsPrimer getTripItemContextualCardsPrimer() {
        return this.tripItemContextualCardsPrimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsComposableElementOrContainer)) {
            return false;
        }
        TripsComposableElementOrContainer tripsComposableElementOrContainer = (TripsComposableElementOrContainer) other;
        return Intrinsics.m123810e(this.__typename, tripsComposableElementOrContainer.__typename) && Intrinsics.m123810e(this.tripItemContextualCardsPrimer, tripsComposableElementOrContainer.tripItemContextualCardsPrimer) && Intrinsics.m123810e(this.eventRecommendationPrimer, tripsComposableElementOrContainer.eventRecommendationPrimer) && Intrinsics.m123810e(this.tripsContainerDivider, tripsComposableElementOrContainer.tripsContainerDivider) && Intrinsics.m123810e(this.tripsSectionContainer, tripsComposableElementOrContainer.tripsSectionContainer) && Intrinsics.m123810e(this.tripsFormContainer, tripsComposableElementOrContainer.tripsFormContainer) && Intrinsics.m123810e(this.tripsFlexContainer, tripsComposableElementOrContainer.tripsFlexContainer) && Intrinsics.m123810e(this.tripsSlimCardContainer, tripsComposableElementOrContainer.tripsSlimCardContainer) && Intrinsics.m123810e(this.tripsImageSlimCard, tripsComposableElementOrContainer.tripsImageSlimCard) && Intrinsics.m123810e(this.tripsSlimCard, tripsComposableElementOrContainer.tripsSlimCard) && Intrinsics.m123810e(this.lodgingUpgradesPrimer, tripsComposableElementOrContainer.lodgingUpgradesPrimer) && Intrinsics.m123810e(this.tripsEducationCardPrimer, tripsComposableElementOrContainer.tripsEducationCardPrimer) && Intrinsics.m123810e(this.tripsReviewsCarouselPrimer, tripsComposableElementOrContainer.tripsReviewsCarouselPrimer) && Intrinsics.m123810e(this.tripsWishlistPrimer, tripsComposableElementOrContainer.tripsWishlistPrimer) && Intrinsics.m123810e(this.babyQuipRecommendationPrimer, tripsComposableElementOrContainer.babyQuipRecommendationPrimer) && Intrinsics.m123810e(this.tripCustomerSupportPrimer, tripsComposableElementOrContainer.tripCustomerSupportPrimer);
    }

    /* renamed from: f, reason: from getter */
    public final TripsContainerDivider getTripsContainerDivider() {
        return this.tripsContainerDivider;
    }

    /* renamed from: g, reason: from getter */
    public final TripsEducationCardPrimer getTripsEducationCardPrimer() {
        return this.tripsEducationCardPrimer;
    }

    /* renamed from: h, reason: from getter */
    public final TripsFlexContainer getTripsFlexContainer() {
        return this.tripsFlexContainer;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripItemContextualCardsPrimer tripItemContextualCardsPrimer = this.tripItemContextualCardsPrimer;
        int iHashCode2 = (iHashCode + (tripItemContextualCardsPrimer == null ? 0 : tripItemContextualCardsPrimer.hashCode())) * 31;
        EventRecommendationPrimer eventRecommendationPrimer = this.eventRecommendationPrimer;
        int iHashCode3 = (iHashCode2 + (eventRecommendationPrimer == null ? 0 : eventRecommendationPrimer.hashCode())) * 31;
        TripsContainerDivider tripsContainerDivider = this.tripsContainerDivider;
        int iHashCode4 = (iHashCode3 + (tripsContainerDivider == null ? 0 : tripsContainerDivider.hashCode())) * 31;
        TripsSectionContainer tripsSectionContainer = this.tripsSectionContainer;
        int iHashCode5 = (iHashCode4 + (tripsSectionContainer == null ? 0 : tripsSectionContainer.hashCode())) * 31;
        TripsFormContainer tripsFormContainer = this.tripsFormContainer;
        int iHashCode6 = (iHashCode5 + (tripsFormContainer == null ? 0 : tripsFormContainer.hashCode())) * 31;
        TripsFlexContainer tripsFlexContainer = this.tripsFlexContainer;
        int iHashCode7 = (iHashCode6 + (tripsFlexContainer == null ? 0 : tripsFlexContainer.hashCode())) * 31;
        TripsSlimCardContainer tripsSlimCardContainer = this.tripsSlimCardContainer;
        int iHashCode8 = (iHashCode7 + (tripsSlimCardContainer == null ? 0 : tripsSlimCardContainer.hashCode())) * 31;
        TripsImageSlimCard tripsImageSlimCard = this.tripsImageSlimCard;
        int iHashCode9 = (iHashCode8 + (tripsImageSlimCard == null ? 0 : tripsImageSlimCard.hashCode())) * 31;
        TripsSlimCard tripsSlimCard = this.tripsSlimCard;
        int iHashCode10 = (iHashCode9 + (tripsSlimCard == null ? 0 : tripsSlimCard.hashCode())) * 31;
        LodgingUpgradesPrimer lodgingUpgradesPrimer = this.lodgingUpgradesPrimer;
        int iHashCode11 = (iHashCode10 + (lodgingUpgradesPrimer == null ? 0 : lodgingUpgradesPrimer.hashCode())) * 31;
        TripsEducationCardPrimer tripsEducationCardPrimer = this.tripsEducationCardPrimer;
        int iHashCode12 = (iHashCode11 + (tripsEducationCardPrimer == null ? 0 : tripsEducationCardPrimer.hashCode())) * 31;
        TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer = this.tripsReviewsCarouselPrimer;
        int iHashCode13 = (iHashCode12 + (tripsReviewsCarouselPrimer == null ? 0 : tripsReviewsCarouselPrimer.hashCode())) * 31;
        TripsWishlistPrimer tripsWishlistPrimer = this.tripsWishlistPrimer;
        int iHashCode14 = (iHashCode13 + (tripsWishlistPrimer == null ? 0 : tripsWishlistPrimer.hashCode())) * 31;
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimer = this.babyQuipRecommendationPrimer;
        int iHashCode15 = (iHashCode14 + (babyQuipRecommendationPrimer == null ? 0 : babyQuipRecommendationPrimer.hashCode())) * 31;
        TripCustomerSupportPrimer tripCustomerSupportPrimer = this.tripCustomerSupportPrimer;
        return iHashCode15 + (tripCustomerSupportPrimer != null ? tripCustomerSupportPrimer.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TripsFormContainer getTripsFormContainer() {
        return this.tripsFormContainer;
    }

    /* renamed from: j, reason: from getter */
    public final TripsImageSlimCard getTripsImageSlimCard() {
        return this.tripsImageSlimCard;
    }

    /* renamed from: k, reason: from getter */
    public final TripsReviewsCarouselPrimer getTripsReviewsCarouselPrimer() {
        return this.tripsReviewsCarouselPrimer;
    }

    /* renamed from: l, reason: from getter */
    public final TripsSectionContainer getTripsSectionContainer() {
        return this.tripsSectionContainer;
    }

    /* renamed from: m, reason: from getter */
    public final TripsSlimCard getTripsSlimCard() {
        return this.tripsSlimCard;
    }

    /* renamed from: n, reason: from getter */
    public final TripsSlimCardContainer getTripsSlimCardContainer() {
        return this.tripsSlimCardContainer;
    }

    /* renamed from: o, reason: from getter */
    public final TripsWishlistPrimer getTripsWishlistPrimer() {
        return this.tripsWishlistPrimer;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "TripsComposableElementOrContainer(__typename=" + this.__typename + ", tripItemContextualCardsPrimer=" + this.tripItemContextualCardsPrimer + ", eventRecommendationPrimer=" + this.eventRecommendationPrimer + ", tripsContainerDivider=" + this.tripsContainerDivider + ", tripsSectionContainer=" + this.tripsSectionContainer + ", tripsFormContainer=" + this.tripsFormContainer + ", tripsFlexContainer=" + this.tripsFlexContainer + ", tripsSlimCardContainer=" + this.tripsSlimCardContainer + ", tripsImageSlimCard=" + this.tripsImageSlimCard + ", tripsSlimCard=" + this.tripsSlimCard + ", lodgingUpgradesPrimer=" + this.lodgingUpgradesPrimer + ", tripsEducationCardPrimer=" + this.tripsEducationCardPrimer + ", tripsReviewsCarouselPrimer=" + this.tripsReviewsCarouselPrimer + ", tripsWishlistPrimer=" + this.tripsWishlistPrimer + ", babyQuipRecommendationPrimer=" + this.babyQuipRecommendationPrimer + ", tripCustomerSupportPrimer=" + this.tripCustomerSupportPrimer + ")";
    }
}
