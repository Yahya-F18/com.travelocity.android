package h12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g12.DipInfoSummaryCard;
import g12.DipPopularToDoCard;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DipCardContent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lh12/a;", "", "Lg12/e;", "getThereOrVibesCard", "weatherCard", "Lg12/f;", "thingsToDoCard", "<init>", "(Lg12/e;Lg12/e;Lg12/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg12/e;", "()Lg12/e;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lg12/f;", "()Lg12/f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h12.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Cards {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DipInfoSummaryCard getThereOrVibesCard;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DipInfoSummaryCard weatherCard;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final DipPopularToDoCard thingsToDoCard;

    public Cards(DipInfoSummaryCard dipInfoSummaryCard, DipInfoSummaryCard dipInfoSummaryCard2, DipPopularToDoCard dipPopularToDoCard) {
        this.getThereOrVibesCard = dipInfoSummaryCard;
        this.weatherCard = dipInfoSummaryCard2;
        this.thingsToDoCard = dipPopularToDoCard;
    }

    /* renamed from: a, reason: from getter */
    public final DipInfoSummaryCard getGetThereOrVibesCard() {
        return this.getThereOrVibesCard;
    }

    /* renamed from: b, reason: from getter */
    public final DipPopularToDoCard getThingsToDoCard() {
        return this.thingsToDoCard;
    }

    /* renamed from: c, reason: from getter */
    public final DipInfoSummaryCard getWeatherCard() {
        return this.weatherCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cards)) {
            return false;
        }
        Cards cards = (Cards) other;
        return Intrinsics.m123810e(this.getThereOrVibesCard, cards.getThereOrVibesCard) && Intrinsics.m123810e(this.weatherCard, cards.weatherCard) && Intrinsics.m123810e(this.thingsToDoCard, cards.thingsToDoCard);
    }

    public int hashCode() {
        DipInfoSummaryCard dipInfoSummaryCard = this.getThereOrVibesCard;
        int iHashCode = (dipInfoSummaryCard == null ? 0 : dipInfoSummaryCard.hashCode()) * 31;
        DipInfoSummaryCard dipInfoSummaryCard2 = this.weatherCard;
        int iHashCode2 = (iHashCode + (dipInfoSummaryCard2 == null ? 0 : dipInfoSummaryCard2.hashCode())) * 31;
        DipPopularToDoCard dipPopularToDoCard = this.thingsToDoCard;
        return iHashCode2 + (dipPopularToDoCard != null ? dipPopularToDoCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Cards(getThereOrVibesCard=" + this.getThereOrVibesCard + ", weatherCard=" + this.weatherCard + ", thingsToDoCard=" + this.thingsToDoCard + ")";
    }
}
