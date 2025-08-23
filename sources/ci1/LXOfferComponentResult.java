package ci1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lci1/h;", "", "", "Lci1/p;", "offers", "Lci1/e;", "dateRange", "", "offerMessage", "<init>", "(Ljava/util/List;Lci1/e;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lci1/e;Ljava/lang/String;)Lci1/h;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "b", "Lci1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lci1/e;", "Ljava/lang/String;", "d", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.h, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXOfferComponentResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<Offers> offers;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final DateRange dateRange;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String offerMessage;

    public LXOfferComponentResult(List<Offers> list, DateRange dateRange, String str) {
        this.offers = list;
        this.dateRange = dateRange;
        this.offerMessage = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ LXOfferComponentResult m33650b(LXOfferComponentResult lXOfferComponentResult, List list, DateRange dateRange, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = lXOfferComponentResult.offers;
        }
        if ((i14 & 2) != 0) {
            dateRange = lXOfferComponentResult.dateRange;
        }
        if ((i14 & 4) != 0) {
            str = lXOfferComponentResult.offerMessage;
        }
        return lXOfferComponentResult.m33651a(list, dateRange, str);
    }

    @NotNull
    /* renamed from: a */
    public final LXOfferComponentResult m33651a(List<Offers> offers, DateRange dateRange, String offerMessage) {
        return new LXOfferComponentResult(offers, dateRange, offerMessage);
    }

    /* renamed from: c, reason: from getter */
    public final DateRange getDateRange() {
        return this.dateRange;
    }

    /* renamed from: d, reason: from getter */
    public final String getOfferMessage() {
        return this.offerMessage;
    }

    /* renamed from: e */
    public final List<Offers> m33654e() {
        return this.offers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXOfferComponentResult)) {
            return false;
        }
        LXOfferComponentResult lXOfferComponentResult = (LXOfferComponentResult) other;
        return Intrinsics.m123810e(this.offers, lXOfferComponentResult.offers) && Intrinsics.m123810e(this.dateRange, lXOfferComponentResult.dateRange) && Intrinsics.m123810e(this.offerMessage, lXOfferComponentResult.offerMessage);
    }

    public int hashCode() {
        List<Offers> list = this.offers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        DateRange dateRange = this.dateRange;
        int iHashCode2 = (iHashCode + (dateRange == null ? 0 : dateRange.hashCode())) * 31;
        String str = this.offerMessage;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LXOfferComponentResult(offers=" + this.offers + ", dateRange=" + this.dateRange + ", offerMessage=" + this.offerMessage + ")";
    }
}
