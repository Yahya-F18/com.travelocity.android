package g12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DipData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lg12/a;", "", "Lg12/e;", "dipInfoSummaryCard", "Lg12/f;", "dipPopularToDoCard", "<init>", "(Lg12/e;Lg12/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg12/e;", "()Lg12/e;", "b", "Lg12/f;", "()Lg12/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DipCardsTypes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DipInfoSummaryCard dipInfoSummaryCard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DipPopularToDoCard dipPopularToDoCard;

    public DipCardsTypes(DipInfoSummaryCard dipInfoSummaryCard, DipPopularToDoCard dipPopularToDoCard) {
        this.dipInfoSummaryCard = dipInfoSummaryCard;
        this.dipPopularToDoCard = dipPopularToDoCard;
    }

    /* renamed from: a, reason: from getter */
    public final DipInfoSummaryCard getDipInfoSummaryCard() {
        return this.dipInfoSummaryCard;
    }

    /* renamed from: b, reason: from getter */
    public final DipPopularToDoCard getDipPopularToDoCard() {
        return this.dipPopularToDoCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DipCardsTypes)) {
            return false;
        }
        DipCardsTypes dipCardsTypes = (DipCardsTypes) other;
        return Intrinsics.m123810e(this.dipInfoSummaryCard, dipCardsTypes.dipInfoSummaryCard) && Intrinsics.m123810e(this.dipPopularToDoCard, dipCardsTypes.dipPopularToDoCard);
    }

    public int hashCode() {
        DipInfoSummaryCard dipInfoSummaryCard = this.dipInfoSummaryCard;
        int iHashCode = (dipInfoSummaryCard == null ? 0 : dipInfoSummaryCard.hashCode()) * 31;
        DipPopularToDoCard dipPopularToDoCard = this.dipPopularToDoCard;
        return iHashCode + (dipPopularToDoCard != null ? dipPopularToDoCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DipCardsTypes(dipInfoSummaryCard=" + this.dipInfoSummaryCard + ", dipPopularToDoCard=" + this.dipPopularToDoCard + ")";
    }
}
