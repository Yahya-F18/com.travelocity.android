package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardGuestRating;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Laf2/l;", "", "Laf2/j;", "lodgingCardPhraseIcon", "Laf2/i;", "lodgingCardPhraseText", "Laf2/k;", "lodgingCardPhraseLink", "Loy/g2$f;", "lodgingCardActionableIcon", "<init>", "(Laf2/j;Laf2/i;Laf2/k;Loy/g2$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Laf2/j;", "b", "()Laf2/j;", "Laf2/i;", "d", "()Laf2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Laf2/k;", "()Laf2/k;", "Loy/g2$f;", "()Loy/g2$f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingCardPhraseParts {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final LodgingCardPhraseIcon lodgingCardPhraseIcon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LodgingCardPhrase lodgingCardPhraseText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final LodgingCardPhraseLink lodgingCardPhraseLink;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LodgingCardGuestRating.OnShoppingActionableIcon lodgingCardActionableIcon;

    public LodgingCardPhraseParts() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final LodgingCardGuestRating.OnShoppingActionableIcon getLodgingCardActionableIcon() {
        return this.lodgingCardActionableIcon;
    }

    /* renamed from: b, reason: from getter */
    public final LodgingCardPhraseIcon getLodgingCardPhraseIcon() {
        return this.lodgingCardPhraseIcon;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingCardPhraseLink getLodgingCardPhraseLink() {
        return this.lodgingCardPhraseLink;
    }

    /* renamed from: d, reason: from getter */
    public final LodgingCardPhrase getLodgingCardPhraseText() {
        return this.lodgingCardPhraseText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardPhraseParts)) {
            return false;
        }
        LodgingCardPhraseParts lodgingCardPhraseParts = (LodgingCardPhraseParts) other;
        return Intrinsics.m123810e(this.lodgingCardPhraseIcon, lodgingCardPhraseParts.lodgingCardPhraseIcon) && Intrinsics.m123810e(this.lodgingCardPhraseText, lodgingCardPhraseParts.lodgingCardPhraseText) && Intrinsics.m123810e(this.lodgingCardPhraseLink, lodgingCardPhraseParts.lodgingCardPhraseLink) && Intrinsics.m123810e(this.lodgingCardActionableIcon, lodgingCardPhraseParts.lodgingCardActionableIcon);
    }

    public int hashCode() {
        LodgingCardPhraseIcon lodgingCardPhraseIcon = this.lodgingCardPhraseIcon;
        int iHashCode = (lodgingCardPhraseIcon == null ? 0 : lodgingCardPhraseIcon.hashCode()) * 31;
        LodgingCardPhrase lodgingCardPhrase = this.lodgingCardPhraseText;
        int iHashCode2 = (iHashCode + (lodgingCardPhrase == null ? 0 : lodgingCardPhrase.hashCode())) * 31;
        LodgingCardPhraseLink lodgingCardPhraseLink = this.lodgingCardPhraseLink;
        int iHashCode3 = (iHashCode2 + (lodgingCardPhraseLink == null ? 0 : lodgingCardPhraseLink.hashCode())) * 31;
        LodgingCardGuestRating.OnShoppingActionableIcon fVar = this.lodgingCardActionableIcon;
        return iHashCode3 + (fVar != null ? fVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingCardPhraseParts(lodgingCardPhraseIcon=" + this.lodgingCardPhraseIcon + ", lodgingCardPhraseText=" + this.lodgingCardPhraseText + ", lodgingCardPhraseLink=" + this.lodgingCardPhraseLink + ", lodgingCardActionableIcon=" + this.lodgingCardActionableIcon + ")";
    }

    public LodgingCardPhraseParts(LodgingCardPhraseIcon lodgingCardPhraseIcon, LodgingCardPhrase lodgingCardPhrase, LodgingCardPhraseLink lodgingCardPhraseLink, LodgingCardGuestRating.OnShoppingActionableIcon fVar) {
        this.lodgingCardPhraseIcon = lodgingCardPhraseIcon;
        this.lodgingCardPhraseText = lodgingCardPhrase;
        this.lodgingCardPhraseLink = lodgingCardPhraseLink;
        this.lodgingCardActionableIcon = fVar;
    }

    public /* synthetic */ LodgingCardPhraseParts(LodgingCardPhraseIcon lodgingCardPhraseIcon, LodgingCardPhrase lodgingCardPhrase, LodgingCardPhraseLink lodgingCardPhraseLink, LodgingCardGuestRating.OnShoppingActionableIcon fVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : lodgingCardPhraseIcon, (i14 & 2) != 0 ? null : lodgingCardPhrase, (i14 & 4) != 0 ? null : lodgingCardPhraseLink, (i14 & 8) != 0 ? null : fVar);
    }
}
