package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsComposableElement.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bS\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010;\u001a\u00020:HÖ\u0001¢\u0006\u0004\b;\u0010<J\u001a\u0010@\u001a\u00020?2\b\u0010>\u001a\u0004\u0018\u00010=HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u00109R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bG\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bK\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bN\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bR\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bU\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bY\u0010d\u001a\u0004\bI\u0010eR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\\\u0010j\u001a\u0004\bk\u0010lR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b_\u0010m\u001a\u0004\bf\u0010nR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bE\u0010qR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bo\u0010tR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bb\u0010u\u001a\u0004\br\u0010vR\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\bB\u0010yR\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\bh\u0010z\u001a\u0004\b{\u0010|R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b{\u0010}\u001a\u0004\bP\u0010~R\u001b\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\u000e\n\u0004\bk\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0082\u0001\u001a\u0005\bw\u0010\u0083\u0001R\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\u000f\n\u0005\bD\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0005\bW\u0010\u0089\u0001R\u001d\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001d\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0092\u0001"}, m122960d2 = {"Ls30/g5;", "Lma/m0;", "", "__typename", "Ls30/e4;", "tripsCarouselContainer", "Ls30/n5;", "tripsContentCard", "Ls30/ba;", "tripsFittedImageCard", "Ls30/ka;", "tripsFlightPathMapCard", "Ls30/fb;", "tripsFullBleedImageCard", "Ls30/lc;", "tripsIllustrationCard", "Ls30/bd;", "tripsImageTopCard", "Ls30/ae;", "tripsMapCard", "Ls30/aj;", "tripsPricePresentation", "Ls30/d3;", "tripsButton", "Ls30/qm;", "tripsSlimCard", "Ls30/cp;", "tripsValidatedInput", "Ls30/pc;", "tripsImageSlimCard", "Ls30/u2;", "tripsAvatarGroup", "Ls30/me;", "tripsMediaGallery", "Ls30/wi;", "tripsPriceAlertSwitchCard", "Ls30/x1;", "tripItemContextualCardsPrimer", "Ls30/rm;", "tripsSlimCardContainer", "Ls30/k5;", "tripsContainerDivider", "Ls30/jq;", "tripsWishlistPrimer", "Ls30/dj;", "tripsReviewsCarouselPrimer", "Ls30/u;", "eventRecommendationPrimer", "Ls30/b9;", "tripsEducationCardPrimer", "Ls30/a;", "babyQuipRecommendationPrimer", "Ls30/v1;", "tripCustomerSupportPrimer", "<init>", "(Ljava/lang/String;Ls30/e4;Ls30/n5;Ls30/ba;Ls30/ka;Ls30/fb;Ls30/lc;Ls30/bd;Ls30/ae;Ls30/aj;Ls30/d3;Ls30/qm;Ls30/cp;Ls30/pc;Ls30/u2;Ls30/me;Ls30/wi;Ls30/x1;Ls30/rm;Ls30/k5;Ls30/jq;Ls30/dj;Ls30/u;Ls30/b9;Ls30/a;Ls30/v1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "z", "e", "Ls30/e4;", "g", "()Ls30/e4;", PhoneLaunchActivity.TAG, "Ls30/n5;", "i", "()Ls30/n5;", "Ls30/ba;", "k", "()Ls30/ba;", "h", "Ls30/ka;", "l", "()Ls30/ka;", "Ls30/fb;", "m", "()Ls30/fb;", "j", "Ls30/lc;", "n", "()Ls30/lc;", "Ls30/bd;", "p", "()Ls30/bd;", "Ls30/ae;", "q", "()Ls30/ae;", "Ls30/aj;", "t", "()Ls30/aj;", "Ls30/d3;", "()Ls30/d3;", "o", "Ls30/qm;", Defaults.ABLY_VERSION_PARAM, "()Ls30/qm;", "Ls30/cp;", "x", "()Ls30/cp;", "Ls30/pc;", "()Ls30/pc;", "r", "Ls30/u2;", "()Ls30/u2;", "s", "Ls30/me;", "()Ls30/me;", "Ls30/wi;", "()Ls30/wi;", "u", "Ls30/x1;", "()Ls30/x1;", "Ls30/rm;", "w", "()Ls30/rm;", "Ls30/k5;", "()Ls30/k5;", "Ls30/jq;", "y", "()Ls30/jq;", "Ls30/dj;", "()Ls30/dj;", "Ls30/u;", "b", "()Ls30/u;", "A", "Ls30/b9;", "()Ls30/b9;", "B", "Ls30/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/a;", "C", "Ls30/v1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/v1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.g5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsComposableElement implements InterfaceC46486m0 {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final TripsEducationCardPrimer tripsEducationCardPrimer;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final BabyQuipRecommendationPrimer babyQuipRecommendationPrimer;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final TripCustomerSupportPrimer tripCustomerSupportPrimer;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsCarouselContainer tripsCarouselContainer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsContentCard tripsContentCard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsFittedImageCard tripsFittedImageCard;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsFlightPathMapCard tripsFlightPathMapCard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TripsFullBleedImageCard tripsFullBleedImageCard;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TripsIllustrationCard tripsIllustrationCard;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsImageTopCard tripsImageTopCard;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TripsMapCard tripsMapCard;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripsPricePresentation tripsPricePresentation;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TripsButton tripsButton;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TripsSlimCard tripsSlimCard;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final TripsValidatedInput tripsValidatedInput;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final TripsImageSlimCard tripsImageSlimCard;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final TripsAvatarGroup tripsAvatarGroup;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final TripsMediaGallery tripsMediaGallery;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final TripsPriceAlertSwitchCard tripsPriceAlertSwitchCard;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final TripItemContextualCardsPrimer tripItemContextualCardsPrimer;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final TripsSlimCardContainer tripsSlimCardContainer;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final TripsContainerDivider tripsContainerDivider;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final TripsWishlistPrimer tripsWishlistPrimer;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final EventRecommendationPrimer eventRecommendationPrimer;

    public TripsComposableElement(@NotNull String __typename, TripsCarouselContainer c67288e4, TripsContentCard c67538n5, TripsFittedImageCard c67211ba, TripsFlightPathMapCard c67461ka, TripsFullBleedImageCard c67323fb, TripsIllustrationCard c67491lc, TripsImageTopCard c67214bd, TripsMapCard c67187ae, TripsPricePresentation c67192aj, TripsButton c67260d3, TripsSlimCard c67636qm, TripsValidatedInput c67254cp, TripsImageSlimCard c67599pc, TripsAvatarGroup c67724u2, TripsMediaGallery c67520me, TripsPriceAlertSwitchCard c67794wi, TripItemContextualCardsPrimer tripItemContextualCardsPrimer, TripsSlimCardContainer c67663rm, TripsContainerDivider tripsContainerDivider, TripsWishlistPrimer tripsWishlistPrimer, TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer, EventRecommendationPrimer eventRecommendationPrimer, TripsEducationCardPrimer tripsEducationCardPrimer, BabyQuipRecommendationPrimer babyQuipRecommendationPrimer, TripCustomerSupportPrimer tripCustomerSupportPrimer) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsCarouselContainer = c67288e4;
        this.tripsContentCard = c67538n5;
        this.tripsFittedImageCard = c67211ba;
        this.tripsFlightPathMapCard = c67461ka;
        this.tripsFullBleedImageCard = c67323fb;
        this.tripsIllustrationCard = c67491lc;
        this.tripsImageTopCard = c67214bd;
        this.tripsMapCard = c67187ae;
        this.tripsPricePresentation = c67192aj;
        this.tripsButton = c67260d3;
        this.tripsSlimCard = c67636qm;
        this.tripsValidatedInput = c67254cp;
        this.tripsImageSlimCard = c67599pc;
        this.tripsAvatarGroup = c67724u2;
        this.tripsMediaGallery = c67520me;
        this.tripsPriceAlertSwitchCard = c67794wi;
        this.tripItemContextualCardsPrimer = tripItemContextualCardsPrimer;
        this.tripsSlimCardContainer = c67663rm;
        this.tripsContainerDivider = tripsContainerDivider;
        this.tripsWishlistPrimer = tripsWishlistPrimer;
        this.tripsReviewsCarouselPrimer = tripsReviewsCarouselPrimer;
        this.eventRecommendationPrimer = eventRecommendationPrimer;
        this.tripsEducationCardPrimer = tripsEducationCardPrimer;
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
    public final TripCustomerSupportPrimer getTripCustomerSupportPrimer() {
        return this.tripCustomerSupportPrimer;
    }

    /* renamed from: d, reason: from getter */
    public final TripItemContextualCardsPrimer getTripItemContextualCardsPrimer() {
        return this.tripItemContextualCardsPrimer;
    }

    /* renamed from: e, reason: from getter */
    public final TripsAvatarGroup getTripsAvatarGroup() {
        return this.tripsAvatarGroup;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsComposableElement)) {
            return false;
        }
        TripsComposableElement tripsComposableElement = (TripsComposableElement) other;
        return Intrinsics.m123810e(this.__typename, tripsComposableElement.__typename) && Intrinsics.m123810e(this.tripsCarouselContainer, tripsComposableElement.tripsCarouselContainer) && Intrinsics.m123810e(this.tripsContentCard, tripsComposableElement.tripsContentCard) && Intrinsics.m123810e(this.tripsFittedImageCard, tripsComposableElement.tripsFittedImageCard) && Intrinsics.m123810e(this.tripsFlightPathMapCard, tripsComposableElement.tripsFlightPathMapCard) && Intrinsics.m123810e(this.tripsFullBleedImageCard, tripsComposableElement.tripsFullBleedImageCard) && Intrinsics.m123810e(this.tripsIllustrationCard, tripsComposableElement.tripsIllustrationCard) && Intrinsics.m123810e(this.tripsImageTopCard, tripsComposableElement.tripsImageTopCard) && Intrinsics.m123810e(this.tripsMapCard, tripsComposableElement.tripsMapCard) && Intrinsics.m123810e(this.tripsPricePresentation, tripsComposableElement.tripsPricePresentation) && Intrinsics.m123810e(this.tripsButton, tripsComposableElement.tripsButton) && Intrinsics.m123810e(this.tripsSlimCard, tripsComposableElement.tripsSlimCard) && Intrinsics.m123810e(this.tripsValidatedInput, tripsComposableElement.tripsValidatedInput) && Intrinsics.m123810e(this.tripsImageSlimCard, tripsComposableElement.tripsImageSlimCard) && Intrinsics.m123810e(this.tripsAvatarGroup, tripsComposableElement.tripsAvatarGroup) && Intrinsics.m123810e(this.tripsMediaGallery, tripsComposableElement.tripsMediaGallery) && Intrinsics.m123810e(this.tripsPriceAlertSwitchCard, tripsComposableElement.tripsPriceAlertSwitchCard) && Intrinsics.m123810e(this.tripItemContextualCardsPrimer, tripsComposableElement.tripItemContextualCardsPrimer) && Intrinsics.m123810e(this.tripsSlimCardContainer, tripsComposableElement.tripsSlimCardContainer) && Intrinsics.m123810e(this.tripsContainerDivider, tripsComposableElement.tripsContainerDivider) && Intrinsics.m123810e(this.tripsWishlistPrimer, tripsComposableElement.tripsWishlistPrimer) && Intrinsics.m123810e(this.tripsReviewsCarouselPrimer, tripsComposableElement.tripsReviewsCarouselPrimer) && Intrinsics.m123810e(this.eventRecommendationPrimer, tripsComposableElement.eventRecommendationPrimer) && Intrinsics.m123810e(this.tripsEducationCardPrimer, tripsComposableElement.tripsEducationCardPrimer) && Intrinsics.m123810e(this.babyQuipRecommendationPrimer, tripsComposableElement.babyQuipRecommendationPrimer) && Intrinsics.m123810e(this.tripCustomerSupportPrimer, tripsComposableElement.tripCustomerSupportPrimer);
    }

    /* renamed from: f, reason: from getter */
    public final TripsButton getTripsButton() {
        return this.tripsButton;
    }

    /* renamed from: g, reason: from getter */
    public final TripsCarouselContainer getTripsCarouselContainer() {
        return this.tripsCarouselContainer;
    }

    /* renamed from: h, reason: from getter */
    public final TripsContainerDivider getTripsContainerDivider() {
        return this.tripsContainerDivider;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsCarouselContainer c67288e4 = this.tripsCarouselContainer;
        int iHashCode2 = (iHashCode + (c67288e4 == null ? 0 : c67288e4.hashCode())) * 31;
        TripsContentCard c67538n5 = this.tripsContentCard;
        int iHashCode3 = (iHashCode2 + (c67538n5 == null ? 0 : c67538n5.hashCode())) * 31;
        TripsFittedImageCard c67211ba = this.tripsFittedImageCard;
        int iHashCode4 = (iHashCode3 + (c67211ba == null ? 0 : c67211ba.hashCode())) * 31;
        TripsFlightPathMapCard c67461ka = this.tripsFlightPathMapCard;
        int iHashCode5 = (iHashCode4 + (c67461ka == null ? 0 : c67461ka.hashCode())) * 31;
        TripsFullBleedImageCard c67323fb = this.tripsFullBleedImageCard;
        int iHashCode6 = (iHashCode5 + (c67323fb == null ? 0 : c67323fb.hashCode())) * 31;
        TripsIllustrationCard c67491lc = this.tripsIllustrationCard;
        int iHashCode7 = (iHashCode6 + (c67491lc == null ? 0 : c67491lc.hashCode())) * 31;
        TripsImageTopCard c67214bd = this.tripsImageTopCard;
        int iHashCode8 = (iHashCode7 + (c67214bd == null ? 0 : c67214bd.hashCode())) * 31;
        TripsMapCard c67187ae = this.tripsMapCard;
        int iHashCode9 = (iHashCode8 + (c67187ae == null ? 0 : c67187ae.hashCode())) * 31;
        TripsPricePresentation c67192aj = this.tripsPricePresentation;
        int iHashCode10 = (iHashCode9 + (c67192aj == null ? 0 : c67192aj.hashCode())) * 31;
        TripsButton c67260d3 = this.tripsButton;
        int iHashCode11 = (iHashCode10 + (c67260d3 == null ? 0 : c67260d3.hashCode())) * 31;
        TripsSlimCard c67636qm = this.tripsSlimCard;
        int iHashCode12 = (iHashCode11 + (c67636qm == null ? 0 : c67636qm.hashCode())) * 31;
        TripsValidatedInput c67254cp = this.tripsValidatedInput;
        int iHashCode13 = (iHashCode12 + (c67254cp == null ? 0 : c67254cp.hashCode())) * 31;
        TripsImageSlimCard c67599pc = this.tripsImageSlimCard;
        int iHashCode14 = (iHashCode13 + (c67599pc == null ? 0 : c67599pc.hashCode())) * 31;
        TripsAvatarGroup c67724u2 = this.tripsAvatarGroup;
        int iHashCode15 = (iHashCode14 + (c67724u2 == null ? 0 : c67724u2.hashCode())) * 31;
        TripsMediaGallery c67520me = this.tripsMediaGallery;
        int iHashCode16 = (iHashCode15 + (c67520me == null ? 0 : c67520me.hashCode())) * 31;
        TripsPriceAlertSwitchCard c67794wi = this.tripsPriceAlertSwitchCard;
        int iHashCode17 = (iHashCode16 + (c67794wi == null ? 0 : c67794wi.hashCode())) * 31;
        TripItemContextualCardsPrimer tripItemContextualCardsPrimer = this.tripItemContextualCardsPrimer;
        int iHashCode18 = (iHashCode17 + (tripItemContextualCardsPrimer == null ? 0 : tripItemContextualCardsPrimer.hashCode())) * 31;
        TripsSlimCardContainer c67663rm = this.tripsSlimCardContainer;
        int iHashCode19 = (iHashCode18 + (c67663rm == null ? 0 : c67663rm.hashCode())) * 31;
        TripsContainerDivider tripsContainerDivider = this.tripsContainerDivider;
        int iHashCode20 = (iHashCode19 + (tripsContainerDivider == null ? 0 : tripsContainerDivider.hashCode())) * 31;
        TripsWishlistPrimer tripsWishlistPrimer = this.tripsWishlistPrimer;
        int iHashCode21 = (iHashCode20 + (tripsWishlistPrimer == null ? 0 : tripsWishlistPrimer.hashCode())) * 31;
        TripsReviewsCarouselPrimer tripsReviewsCarouselPrimer = this.tripsReviewsCarouselPrimer;
        int iHashCode22 = (iHashCode21 + (tripsReviewsCarouselPrimer == null ? 0 : tripsReviewsCarouselPrimer.hashCode())) * 31;
        EventRecommendationPrimer eventRecommendationPrimer = this.eventRecommendationPrimer;
        int iHashCode23 = (iHashCode22 + (eventRecommendationPrimer == null ? 0 : eventRecommendationPrimer.hashCode())) * 31;
        TripsEducationCardPrimer tripsEducationCardPrimer = this.tripsEducationCardPrimer;
        int iHashCode24 = (iHashCode23 + (tripsEducationCardPrimer == null ? 0 : tripsEducationCardPrimer.hashCode())) * 31;
        BabyQuipRecommendationPrimer babyQuipRecommendationPrimer = this.babyQuipRecommendationPrimer;
        int iHashCode25 = (iHashCode24 + (babyQuipRecommendationPrimer == null ? 0 : babyQuipRecommendationPrimer.hashCode())) * 31;
        TripCustomerSupportPrimer tripCustomerSupportPrimer = this.tripCustomerSupportPrimer;
        return iHashCode25 + (tripCustomerSupportPrimer != null ? tripCustomerSupportPrimer.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TripsContentCard getTripsContentCard() {
        return this.tripsContentCard;
    }

    /* renamed from: j, reason: from getter */
    public final TripsEducationCardPrimer getTripsEducationCardPrimer() {
        return this.tripsEducationCardPrimer;
    }

    /* renamed from: k, reason: from getter */
    public final TripsFittedImageCard getTripsFittedImageCard() {
        return this.tripsFittedImageCard;
    }

    /* renamed from: l, reason: from getter */
    public final TripsFlightPathMapCard getTripsFlightPathMapCard() {
        return this.tripsFlightPathMapCard;
    }

    /* renamed from: m, reason: from getter */
    public final TripsFullBleedImageCard getTripsFullBleedImageCard() {
        return this.tripsFullBleedImageCard;
    }

    /* renamed from: n, reason: from getter */
    public final TripsIllustrationCard getTripsIllustrationCard() {
        return this.tripsIllustrationCard;
    }

    /* renamed from: o, reason: from getter */
    public final TripsImageSlimCard getTripsImageSlimCard() {
        return this.tripsImageSlimCard;
    }

    /* renamed from: p, reason: from getter */
    public final TripsImageTopCard getTripsImageTopCard() {
        return this.tripsImageTopCard;
    }

    /* renamed from: q, reason: from getter */
    public final TripsMapCard getTripsMapCard() {
        return this.tripsMapCard;
    }

    /* renamed from: r, reason: from getter */
    public final TripsMediaGallery getTripsMediaGallery() {
        return this.tripsMediaGallery;
    }

    /* renamed from: s, reason: from getter */
    public final TripsPriceAlertSwitchCard getTripsPriceAlertSwitchCard() {
        return this.tripsPriceAlertSwitchCard;
    }

    /* renamed from: t, reason: from getter */
    public final TripsPricePresentation getTripsPricePresentation() {
        return this.tripsPricePresentation;
    }

    @NotNull
    public String toString() {
        return "TripsComposableElement(__typename=" + this.__typename + ", tripsCarouselContainer=" + this.tripsCarouselContainer + ", tripsContentCard=" + this.tripsContentCard + ", tripsFittedImageCard=" + this.tripsFittedImageCard + ", tripsFlightPathMapCard=" + this.tripsFlightPathMapCard + ", tripsFullBleedImageCard=" + this.tripsFullBleedImageCard + ", tripsIllustrationCard=" + this.tripsIllustrationCard + ", tripsImageTopCard=" + this.tripsImageTopCard + ", tripsMapCard=" + this.tripsMapCard + ", tripsPricePresentation=" + this.tripsPricePresentation + ", tripsButton=" + this.tripsButton + ", tripsSlimCard=" + this.tripsSlimCard + ", tripsValidatedInput=" + this.tripsValidatedInput + ", tripsImageSlimCard=" + this.tripsImageSlimCard + ", tripsAvatarGroup=" + this.tripsAvatarGroup + ", tripsMediaGallery=" + this.tripsMediaGallery + ", tripsPriceAlertSwitchCard=" + this.tripsPriceAlertSwitchCard + ", tripItemContextualCardsPrimer=" + this.tripItemContextualCardsPrimer + ", tripsSlimCardContainer=" + this.tripsSlimCardContainer + ", tripsContainerDivider=" + this.tripsContainerDivider + ", tripsWishlistPrimer=" + this.tripsWishlistPrimer + ", tripsReviewsCarouselPrimer=" + this.tripsReviewsCarouselPrimer + ", eventRecommendationPrimer=" + this.eventRecommendationPrimer + ", tripsEducationCardPrimer=" + this.tripsEducationCardPrimer + ", babyQuipRecommendationPrimer=" + this.babyQuipRecommendationPrimer + ", tripCustomerSupportPrimer=" + this.tripCustomerSupportPrimer + ")";
    }

    /* renamed from: u, reason: from getter */
    public final TripsReviewsCarouselPrimer getTripsReviewsCarouselPrimer() {
        return this.tripsReviewsCarouselPrimer;
    }

    /* renamed from: v, reason: from getter */
    public final TripsSlimCard getTripsSlimCard() {
        return this.tripsSlimCard;
    }

    /* renamed from: w, reason: from getter */
    public final TripsSlimCardContainer getTripsSlimCardContainer() {
        return this.tripsSlimCardContainer;
    }

    /* renamed from: x, reason: from getter */
    public final TripsValidatedInput getTripsValidatedInput() {
        return this.tripsValidatedInput;
    }

    /* renamed from: y, reason: from getter */
    public final TripsWishlistPrimer getTripsWishlistPrimer() {
        return this.tripsWishlistPrimer;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }
}
