package c02;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: CommonCardContentSizeConfig.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006$"}, m122960d2 = {"Lc02/g;", "", "Landroidx/compose/ui/Modifier;", "headingPadding", "detailsListPadding", "ratingPadding", "badgePricePadding", "Ll2/h;", "strikeOutPriceTopPadding", "priceWithBadgePadding", "priceWithoutBadgePadding", "cardPadding", "<init>", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/Modifier;", "d", "()Landroidx/compose/ui/Modifier;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "e", "F", "h", "()F", PhoneLaunchActivity.TAG, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ContentSizePadding {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier headingPadding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier detailsListPadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier ratingPadding;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier badgePricePadding;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float strikeOutPriceTopPadding;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier priceWithBadgePadding;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier priceWithoutBadgePadding;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier cardPadding;

    public /* synthetic */ ContentSizePadding(Modifier modifier, Modifier modifier2, Modifier modifier3, Modifier modifier4, float f14, Modifier modifier5, Modifier modifier6, Modifier modifier7, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, modifier2, modifier3, modifier4, f14, modifier5, modifier6, modifier7);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Modifier getBadgePricePadding() {
        return this.badgePricePadding;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Modifier getCardPadding() {
        return this.cardPadding;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Modifier getDetailsListPadding() {
        return this.detailsListPadding;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Modifier getHeadingPadding() {
        return this.headingPadding;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Modifier getPriceWithBadgePadding() {
        return this.priceWithBadgePadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentSizePadding)) {
            return false;
        }
        ContentSizePadding contentSizePadding = (ContentSizePadding) other;
        return Intrinsics.m123810e(this.headingPadding, contentSizePadding.headingPadding) && Intrinsics.m123810e(this.detailsListPadding, contentSizePadding.detailsListPadding) && Intrinsics.m123810e(this.ratingPadding, contentSizePadding.ratingPadding) && Intrinsics.m123810e(this.badgePricePadding, contentSizePadding.badgePricePadding) && C42759h.m134764r(this.strikeOutPriceTopPadding, contentSizePadding.strikeOutPriceTopPadding) && Intrinsics.m123810e(this.priceWithBadgePadding, contentSizePadding.priceWithBadgePadding) && Intrinsics.m123810e(this.priceWithoutBadgePadding, contentSizePadding.priceWithoutBadgePadding) && Intrinsics.m123810e(this.cardPadding, contentSizePadding.cardPadding);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Modifier getPriceWithoutBadgePadding() {
        return this.priceWithoutBadgePadding;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Modifier getRatingPadding() {
        return this.ratingPadding;
    }

    /* renamed from: h, reason: from getter */
    public final float getStrikeOutPriceTopPadding() {
        return this.strikeOutPriceTopPadding;
    }

    public int hashCode() {
        return (((((((((((((this.headingPadding.hashCode() * 31) + this.detailsListPadding.hashCode()) * 31) + this.ratingPadding.hashCode()) * 31) + this.badgePricePadding.hashCode()) * 31) + C42759h.m134765t(this.strikeOutPriceTopPadding)) * 31) + this.priceWithBadgePadding.hashCode()) * 31) + this.priceWithoutBadgePadding.hashCode()) * 31) + this.cardPadding.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContentSizePadding(headingPadding=" + this.headingPadding + ", detailsListPadding=" + this.detailsListPadding + ", ratingPadding=" + this.ratingPadding + ", badgePricePadding=" + this.badgePricePadding + ", strikeOutPriceTopPadding=" + C42759h.m134766u(this.strikeOutPriceTopPadding) + ", priceWithBadgePadding=" + this.priceWithBadgePadding + ", priceWithoutBadgePadding=" + this.priceWithoutBadgePadding + ", cardPadding=" + this.cardPadding + ")";
    }

    public ContentSizePadding(Modifier headingPadding, Modifier detailsListPadding, Modifier ratingPadding, Modifier badgePricePadding, float f14, Modifier priceWithBadgePadding, Modifier priceWithoutBadgePadding, Modifier cardPadding) {
        Intrinsics.checkNotNullParameter(headingPadding, "headingPadding");
        Intrinsics.checkNotNullParameter(detailsListPadding, "detailsListPadding");
        Intrinsics.checkNotNullParameter(ratingPadding, "ratingPadding");
        Intrinsics.checkNotNullParameter(badgePricePadding, "badgePricePadding");
        Intrinsics.checkNotNullParameter(priceWithBadgePadding, "priceWithBadgePadding");
        Intrinsics.checkNotNullParameter(priceWithoutBadgePadding, "priceWithoutBadgePadding");
        Intrinsics.checkNotNullParameter(cardPadding, "cardPadding");
        this.headingPadding = headingPadding;
        this.detailsListPadding = detailsListPadding;
        this.ratingPadding = ratingPadding;
        this.badgePricePadding = badgePricePadding;
        this.strikeOutPriceTopPadding = f14;
        this.priceWithBadgePadding = priceWithBadgePadding;
        this.priceWithoutBadgePadding = priceWithoutBadgePadding;
        this.cardPadding = cardPadding;
    }
}
