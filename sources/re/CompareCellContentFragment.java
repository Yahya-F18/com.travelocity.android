package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconRating;
import ge.EgdsStandardBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardGuestRating;
import p497oy.LodgingCardGuestRatingSection;
import p497oy.LodgingCardRating;
import p497oy.LodgingPriceSection;

/* compiled from: CompareCellContentFragment.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\"\u00100\u001a\u0004\b-\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b*\u0010<¨\u0006="}, m122960d2 = {"Lre/uh;", "Lma/m0;", "", "__typename", "Lge/i4;", "egdsIconRating", "Lge/r7;", "egdsStandardBadge", "Loy/g2;", "lodgingCardGuestRating", "Loy/q2;", "lodgingCardGuestRatingSection", "Loy/v8;", "lodgingPriceSection", "Lre/ej;", "compareTextItemsFragment", "Lre/oi;", "comparePhraseFragment", "Loy/u6;", "lodgingCardRating", "<init>", "(Ljava/lang/String;Lge/i4;Lge/r7;Loy/g2;Loy/q2;Loy/v8;Lre/ej;Lre/oi;Loy/u6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "Lge/i4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/i4;", PhoneLaunchActivity.TAG, "Lge/r7;", "()Lge/r7;", "g", "Loy/g2;", "()Loy/g2;", "h", "Loy/q2;", "()Loy/q2;", "Loy/v8;", "()Loy/v8;", "j", "Lre/ej;", "b", "()Lre/ej;", "k", "Lre/oi;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/oi;", "l", "Loy/u6;", "()Loy/u6;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.uh, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CompareCellContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsIconRating egdsIconRating;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge egdsStandardBadge;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final LodgingCardGuestRating lodgingCardGuestRating;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final LodgingCardGuestRatingSection lodgingCardGuestRatingSection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LodgingPriceSection lodgingPriceSection;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final CompareTextItemsFragment compareTextItemsFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final ComparePhraseFragment comparePhraseFragment;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final LodgingCardRating lodgingCardRating;

    public CompareCellContentFragment(@NotNull String __typename, EgdsIconRating egdsIconRating, EgdsStandardBadge egdsStandardBadge, LodgingCardGuestRating lodgingCardGuestRating, LodgingCardGuestRatingSection lodgingCardGuestRatingSection, LodgingPriceSection lodgingPriceSection, CompareTextItemsFragment compareTextItemsFragment, ComparePhraseFragment comparePhraseFragment, LodgingCardRating lodgingCardRating) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsIconRating = egdsIconRating;
        this.egdsStandardBadge = egdsStandardBadge;
        this.lodgingCardGuestRating = lodgingCardGuestRating;
        this.lodgingCardGuestRatingSection = lodgingCardGuestRatingSection;
        this.lodgingPriceSection = lodgingPriceSection;
        this.compareTextItemsFragment = compareTextItemsFragment;
        this.comparePhraseFragment = comparePhraseFragment;
        this.lodgingCardRating = lodgingCardRating;
    }

    /* renamed from: a, reason: from getter */
    public final ComparePhraseFragment getComparePhraseFragment() {
        return this.comparePhraseFragment;
    }

    /* renamed from: b, reason: from getter */
    public final CompareTextItemsFragment getCompareTextItemsFragment() {
        return this.compareTextItemsFragment;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsIconRating getEgdsIconRating() {
        return this.egdsIconRating;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsStandardBadge getEgdsStandardBadge() {
        return this.egdsStandardBadge;
    }

    /* renamed from: e, reason: from getter */
    public final LodgingCardGuestRating getLodgingCardGuestRating() {
        return this.lodgingCardGuestRating;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareCellContentFragment)) {
            return false;
        }
        CompareCellContentFragment compareCellContentFragment = (CompareCellContentFragment) other;
        return Intrinsics.m123810e(this.__typename, compareCellContentFragment.__typename) && Intrinsics.m123810e(this.egdsIconRating, compareCellContentFragment.egdsIconRating) && Intrinsics.m123810e(this.egdsStandardBadge, compareCellContentFragment.egdsStandardBadge) && Intrinsics.m123810e(this.lodgingCardGuestRating, compareCellContentFragment.lodgingCardGuestRating) && Intrinsics.m123810e(this.lodgingCardGuestRatingSection, compareCellContentFragment.lodgingCardGuestRatingSection) && Intrinsics.m123810e(this.lodgingPriceSection, compareCellContentFragment.lodgingPriceSection) && Intrinsics.m123810e(this.compareTextItemsFragment, compareCellContentFragment.compareTextItemsFragment) && Intrinsics.m123810e(this.comparePhraseFragment, compareCellContentFragment.comparePhraseFragment) && Intrinsics.m123810e(this.lodgingCardRating, compareCellContentFragment.lodgingCardRating);
    }

    /* renamed from: f, reason: from getter */
    public final LodgingCardGuestRatingSection getLodgingCardGuestRatingSection() {
        return this.lodgingCardGuestRatingSection;
    }

    /* renamed from: g, reason: from getter */
    public final LodgingCardRating getLodgingCardRating() {
        return this.lodgingCardRating;
    }

    /* renamed from: h, reason: from getter */
    public final LodgingPriceSection getLodgingPriceSection() {
        return this.lodgingPriceSection;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsIconRating egdsIconRating = this.egdsIconRating;
        int iHashCode2 = (iHashCode + (egdsIconRating == null ? 0 : egdsIconRating.hashCode())) * 31;
        EgdsStandardBadge egdsStandardBadge = this.egdsStandardBadge;
        int iHashCode3 = (iHashCode2 + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode())) * 31;
        LodgingCardGuestRating lodgingCardGuestRating = this.lodgingCardGuestRating;
        int iHashCode4 = (iHashCode3 + (lodgingCardGuestRating == null ? 0 : lodgingCardGuestRating.hashCode())) * 31;
        LodgingCardGuestRatingSection lodgingCardGuestRatingSection = this.lodgingCardGuestRatingSection;
        int iHashCode5 = (iHashCode4 + (lodgingCardGuestRatingSection == null ? 0 : lodgingCardGuestRatingSection.hashCode())) * 31;
        LodgingPriceSection lodgingPriceSection = this.lodgingPriceSection;
        int iHashCode6 = (iHashCode5 + (lodgingPriceSection == null ? 0 : lodgingPriceSection.hashCode())) * 31;
        CompareTextItemsFragment compareTextItemsFragment = this.compareTextItemsFragment;
        int iHashCode7 = (iHashCode6 + (compareTextItemsFragment == null ? 0 : compareTextItemsFragment.hashCode())) * 31;
        ComparePhraseFragment comparePhraseFragment = this.comparePhraseFragment;
        int iHashCode8 = (iHashCode7 + (comparePhraseFragment == null ? 0 : comparePhraseFragment.hashCode())) * 31;
        LodgingCardRating lodgingCardRating = this.lodgingCardRating;
        return iHashCode8 + (lodgingCardRating != null ? lodgingCardRating.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "CompareCellContentFragment(__typename=" + this.__typename + ", egdsIconRating=" + this.egdsIconRating + ", egdsStandardBadge=" + this.egdsStandardBadge + ", lodgingCardGuestRating=" + this.lodgingCardGuestRating + ", lodgingCardGuestRatingSection=" + this.lodgingCardGuestRatingSection + ", lodgingPriceSection=" + this.lodgingPriceSection + ", compareTextItemsFragment=" + this.compareTextItemsFragment + ", comparePhraseFragment=" + this.comparePhraseFragment + ", lodgingCardRating=" + this.lodgingCardRating + ")";
    }
}
