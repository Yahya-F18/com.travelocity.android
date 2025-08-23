package rh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p587rx.PriceDisplayMessageWithTrigger;

/* compiled from: TripSummaryCardComponent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lrh2/a;", "", "Lrx/ka$a;", "leadPrice", "strikePrice", "informationPrice", "", "Loy/n7;", "priceMessaging", "<init>", "(Lrx/ka$a;Lrx/ka$a;Lrx/ka$a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrx/ka$a;", "b", "()Lrx/ka$a;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rh2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PriceDisplayMessageWithTrigger.LineItem leadPrice;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceDisplayMessageWithTrigger.LineItem strikePrice;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PriceDisplayMessageWithTrigger.LineItem informationPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LodgingEnrichedMessage> priceMessaging;

    public PriceData(PriceDisplayMessageWithTrigger.LineItem lineItem, PriceDisplayMessageWithTrigger.LineItem lineItem2, PriceDisplayMessageWithTrigger.LineItem lineItem3, @NotNull List<LodgingEnrichedMessage> priceMessaging) {
        Intrinsics.checkNotNullParameter(priceMessaging, "priceMessaging");
        this.leadPrice = lineItem;
        this.strikePrice = lineItem2;
        this.informationPrice = lineItem3;
        this.priceMessaging = priceMessaging;
    }

    /* renamed from: a, reason: from getter */
    public final PriceDisplayMessageWithTrigger.LineItem getInformationPrice() {
        return this.informationPrice;
    }

    /* renamed from: b, reason: from getter */
    public final PriceDisplayMessageWithTrigger.LineItem getLeadPrice() {
        return this.leadPrice;
    }

    @NotNull
    /* renamed from: c */
    public final List<LodgingEnrichedMessage> m204730c() {
        return this.priceMessaging;
    }

    /* renamed from: d, reason: from getter */
    public final PriceDisplayMessageWithTrigger.LineItem getStrikePrice() {
        return this.strikePrice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceData)) {
            return false;
        }
        PriceData priceData = (PriceData) other;
        return Intrinsics.m123810e(this.leadPrice, priceData.leadPrice) && Intrinsics.m123810e(this.strikePrice, priceData.strikePrice) && Intrinsics.m123810e(this.informationPrice, priceData.informationPrice) && Intrinsics.m123810e(this.priceMessaging, priceData.priceMessaging);
    }

    public int hashCode() {
        PriceDisplayMessageWithTrigger.LineItem lineItem = this.leadPrice;
        int iHashCode = (lineItem == null ? 0 : lineItem.hashCode()) * 31;
        PriceDisplayMessageWithTrigger.LineItem lineItem2 = this.strikePrice;
        int iHashCode2 = (iHashCode + (lineItem2 == null ? 0 : lineItem2.hashCode())) * 31;
        PriceDisplayMessageWithTrigger.LineItem lineItem3 = this.informationPrice;
        return ((iHashCode2 + (lineItem3 != null ? lineItem3.hashCode() : 0)) * 31) + this.priceMessaging.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceData(leadPrice=" + this.leadPrice + ", strikePrice=" + this.strikePrice + ", informationPrice=" + this.informationPrice + ", priceMessaging=" + this.priceMessaging + ")";
    }
}
