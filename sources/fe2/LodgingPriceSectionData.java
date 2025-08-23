package fe2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import ed2.LodgingBadgeData;
import ge.EgdsStandardBadge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingPriceSection;

/* compiled from: LodgingPriceSectionData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lfe2/a;", "", "Led2/a;", "badge", "Lge/r7;", "standardBadge", "Lcom/eg/shareduicomponents/pricesummary/c;", "priceSummary", "Loy/v8$q;", "priceSummaryV2", "<init>", "(Led2/a;Lge/r7;Lcom/eg/shareduicomponents/pricesummary/c;Loy/v8$q;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Led2/a;Lge/r7;Lcom/eg/shareduicomponents/pricesummary/c;Loy/v8$q;)Lfe2/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Led2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Led2/a;", "b", "Lge/r7;", PhoneLaunchActivity.TAG, "()Lge/r7;", "Lcom/eg/shareduicomponents/pricesummary/c;", "d", "()Lcom/eg/shareduicomponents/pricesummary/c;", "Loy/v8$q;", "e", "()Loy/v8$q;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPriceSectionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final LodgingBadgeData badge;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge standardBadge;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PriceSummaryData priceSummary;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LodgingPriceSection.PriceSummary priceSummaryV2;

    public LodgingPriceSectionData(LodgingBadgeData lodgingBadgeData, EgdsStandardBadge egdsStandardBadge, PriceSummaryData priceSummaryData, LodgingPriceSection.PriceSummary priceSummary) {
        this.badge = lodgingBadgeData;
        this.standardBadge = egdsStandardBadge;
        this.priceSummary = priceSummaryData;
        this.priceSummaryV2 = priceSummary;
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingPriceSectionData m80302b(LodgingPriceSectionData lodgingPriceSectionData, LodgingBadgeData lodgingBadgeData, EgdsStandardBadge egdsStandardBadge, PriceSummaryData priceSummaryData, LodgingPriceSection.PriceSummary priceSummary, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            lodgingBadgeData = lodgingPriceSectionData.badge;
        }
        if ((i14 & 2) != 0) {
            egdsStandardBadge = lodgingPriceSectionData.standardBadge;
        }
        if ((i14 & 4) != 0) {
            priceSummaryData = lodgingPriceSectionData.priceSummary;
        }
        if ((i14 & 8) != 0) {
            priceSummary = lodgingPriceSectionData.priceSummaryV2;
        }
        return lodgingPriceSectionData.m80303a(lodgingBadgeData, egdsStandardBadge, priceSummaryData, priceSummary);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingPriceSectionData m80303a(LodgingBadgeData badge, EgdsStandardBadge standardBadge, PriceSummaryData priceSummary, LodgingPriceSection.PriceSummary priceSummaryV2) {
        return new LodgingPriceSectionData(badge, standardBadge, priceSummary, priceSummaryV2);
    }

    /* renamed from: c, reason: from getter */
    public final LodgingBadgeData getBadge() {
        return this.badge;
    }

    /* renamed from: d, reason: from getter */
    public final PriceSummaryData getPriceSummary() {
        return this.priceSummary;
    }

    /* renamed from: e, reason: from getter */
    public final LodgingPriceSection.PriceSummary getPriceSummaryV2() {
        return this.priceSummaryV2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPriceSectionData)) {
            return false;
        }
        LodgingPriceSectionData lodgingPriceSectionData = (LodgingPriceSectionData) other;
        return Intrinsics.m123810e(this.badge, lodgingPriceSectionData.badge) && Intrinsics.m123810e(this.standardBadge, lodgingPriceSectionData.standardBadge) && Intrinsics.m123810e(this.priceSummary, lodgingPriceSectionData.priceSummary) && Intrinsics.m123810e(this.priceSummaryV2, lodgingPriceSectionData.priceSummaryV2);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsStandardBadge getStandardBadge() {
        return this.standardBadge;
    }

    public int hashCode() {
        LodgingBadgeData lodgingBadgeData = this.badge;
        int iHashCode = (lodgingBadgeData == null ? 0 : lodgingBadgeData.hashCode()) * 31;
        EgdsStandardBadge egdsStandardBadge = this.standardBadge;
        int iHashCode2 = (iHashCode + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode())) * 31;
        PriceSummaryData priceSummaryData = this.priceSummary;
        int iHashCode3 = (iHashCode2 + (priceSummaryData == null ? 0 : priceSummaryData.hashCode())) * 31;
        LodgingPriceSection.PriceSummary priceSummary = this.priceSummaryV2;
        return iHashCode3 + (priceSummary != null ? priceSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingPriceSectionData(badge=" + this.badge + ", standardBadge=" + this.standardBadge + ", priceSummary=" + this.priceSummary + ", priceSummaryV2=" + this.priceSummaryV2 + ")";
    }
}
